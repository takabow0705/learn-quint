package counter.modelbased

import counter.Counter
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import kotlinx.serialization.json.*
import java.io.File

private fun JsonElement.asItfInt(): Int =
    when (this) {
        is JsonObject -> getValue("#bigint").jsonPrimitive.content.toInt()
        is JsonPrimitive -> content.toInt()
        else -> error("Unexpected ITF integer: $this")
    }

class CounterTraceTest : FunSpec({
    test("replay Quint ITF traces against the implementation") {
        val traceDir = File(requireNotNull(System.getProperty("traceDir")))
        val files = traceDir.listFiles { file ->
            file.isFile && file.name.endsWith(".itf.json")
        }.orEmpty().sortedBy { it.name }
        check(files.isNotEmpty()) { "No generated ITF traces in $traceDir" }

        for (file in files) {
            val states = Json.parseToJsonElement(file.readText())
                .jsonObject.getValue("states").jsonArray
            check(states.size > 1) { "Trace must contain at least one transition: $file" }
            val counter = Counter()
            counter.count shouldBe states.first().jsonObject.getValue("count").asItfInt()

            for (state in states.drop(1)) {
                val obj = state.jsonObject
                val action = obj.getValue("mbt::actionTaken").jsonPrimitive.content
                    .substringAfterLast("::").substringAfterLast(".")
                when (action) {
                    "increment" -> counter.increment()
                    "reset" -> counter.reset()
                    else -> error("Unknown Quint action: $action in $file")
                }
                counter.count shouldBe obj.getValue("count").asItfInt()
            }
        }
    }
})
