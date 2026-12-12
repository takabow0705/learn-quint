package counter.property

import counter.Counter
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import io.kotest.property.Arb
import io.kotest.property.arbitrary.boolean
import io.kotest.property.arbitrary.list
import io.kotest.property.checkAll

class CounterPropertyTest : FunSpec({
    test("arbitrary sequences of increment and reset preserve bounds") {
        checkAll(Arb.list(Arb.boolean(), 0..100)) { operations ->
            val counter = Counter()
            operations.forEach { increment ->
                if (increment && counter.count < 3) counter.increment()
                if (!increment) counter.reset()
                (counter.count in 0..3) shouldBe true
            }
        }
    }
})
