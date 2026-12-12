package counter.unit

import counter.Counter
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import io.kotest.assertions.throwables.shouldThrow

class CounterTest : FunSpec({
    test("increment and reset") {
        val counter = Counter()
        counter.increment()
        counter.count shouldBe 1
        counter.reset()
        counter.count shouldBe 0
    }

    test("increment at the maximum is rejected without changing state") {
        val counter = Counter()
        repeat(3) { counter.increment() }
        shouldThrow<IllegalStateException> { counter.increment() }
        counter.count shouldBe 3
    }
})
