class MinStack() {
    val stack = kotlin.collections.ArrayDeque<Int>()
    val minStack = kotlin.collections.ArrayDeque<Int>()

    fun push(`val`: Int) {
        stack.addLast(`val`)
        val currentMin : Int = if (minStack.isEmpty()) {
           `val`
        } else {
            minOf(`val`, minStack.last())
        }
        minStack.addLast(currentMin)
    }

    fun pop() {
        if(stack.isEmpty()) {
            return
        }
        stack.removeLast()
        minStack.removeLast()
    }

    fun top(): Int {
        return stack.last()
    }

    fun getMin(): Int {
        if (minStack.isEmpty()) return 0
        else return minStack.last()
    }
}
