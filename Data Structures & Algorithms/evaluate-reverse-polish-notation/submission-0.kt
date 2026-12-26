class Solution {
    fun evalRPN(tokens: Array<String>): Int {
    val stack = ArrayDeque<Int>()
    for (token in tokens) {
        if (token == "+" || token == "-" || token =="*" || token == "/") {
            val x = stack.removeLast()
            val y = stack.removeLast()
            val result = stack.addLast(evaluteExpression(x,y,token))
        } else {
            stack.addLast(token.toInt())
        }
    }
    return stack.last()
}

fun evaluteExpression(x: Int, y: Int , token : String): Int {
    return when(token) {
        "+" -> x + y
        "-" -> y - x
        "*" -> x*y
        "/" -> y/x
        else -> 0
    }
}
}
