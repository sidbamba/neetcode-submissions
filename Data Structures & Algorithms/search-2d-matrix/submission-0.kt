class Solution {
    fun searchMatrix(matrix: Array<IntArray>, target: Int): Boolean {
    val row = matrix.size
    val column = matrix[0].size
    val totalElement = row * column
    var s = 0
    var e = totalElement - 1

    while (s <= e) {
        val mid = s + (e - s)/2
        val rowIndex = mid / column
        val columnIndex = mid % column

        if (matrix[rowIndex][columnIndex] == target) return true
        else if (matrix[rowIndex][columnIndex] < target) {
            s = mid + 1
        } else {
            e = mid - 1
        }
    }
    return false
}
}
