class Solution {
    fun isValid(s: String): Boolean {
    val stack = kotlin.collections.ArrayDeque<Char>()
    for (c in s) {
        when(c) {
            '(' -> stack.addLast(')')
            '{' -> stack.addLast('}')
            '[' -> stack.addLast(']')
            else -> {
                val expected = stack.removeLastOrNull()
                if (expected != c) {
                    return false
                }
            }
        }
    }
    return stack.isEmpty()
}
}
