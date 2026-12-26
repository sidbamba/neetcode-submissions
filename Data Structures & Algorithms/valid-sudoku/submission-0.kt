class Solution {
    fun isValidSudoku(board: Array<CharArray>): Boolean {
        val row = Array(9) { HashSet<Char>() }
        val column = Array(9) { HashSet<Char>() }
        val boxes = Array(9) { HashSet<Char>() }

        for (r in 0 until 9) {
            for (c in 0 until 9) {
                val value = board[r][c]

                if (value == '.') continue

                val boxIndex = (r / 3) * 3 + (c / 3)

                if (value in row[r] || value in column[c] || value in boxes[boxIndex]) {
                    return false
                }

                row[r].add(value)
                column[c].add(value)
                boxes[boxIndex].add(value)
            }
        }
        return true
    }
}
