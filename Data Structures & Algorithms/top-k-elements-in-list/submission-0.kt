class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        // first make a map with key as number and value as freq
        val map = HashMap<Int,Int>()

        for (num in nums) {
            map[num] = map.getOrDefault(num, 0) + 1 // maps will be like {1:1, 2:2 , 3: 3}
        }

        val bucket = Array(nums.size + 1) {mutableListOf<Int>()}
        for((num,count) in map){
            bucket[count].add(num) // [[],[1],[2],[3],[],[],[]]
        }

        val result = mutableListOf<Int>()
        for (i in bucket.size - 1 downTo 0) {
            for (num in bucket[i]) {
                result.add(num)
                if (result.size == k) {
                    return result.toIntArray()
                }
            }
        } 
        return result.toIntArray()
    }
}
