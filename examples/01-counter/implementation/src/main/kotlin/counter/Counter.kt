package counter

class Counter {
    var count: Int = 0
        private set

    fun increment() {
        check(count < 3) { "Counter is already at its maximum" }
        count++
    }

    fun reset() {
        count = 0
    }
}
