fun main() {
    val original = listOf(64, 34, 25, 12, 22, 11, 829, 0, 364, 33, 2000, 90)
    println("元のリスト: $original")
    println()

    val bubbleResult = original.toMutableList()
    bubbleSort(bubbleResult)
    println("バブルソート結果: $bubbleResult")

    val quickResult = quickSort(original)
    println("クイックソート結果: $quickResult")
}

// バブルソート
// 隣り合う要素を比べて、逆順なら入れ替える。これをひたすら繰り返す。
// 選んだ理由：動きが目で追いやすくて、ソートの仕組みを理解するのに一番わかりやすいと思ったから。
// 計算量：O(n²)
fun bubbleSort(list: MutableList<Int>) {
    val n = list.size
    for (i in 0 until n - 1) {
        for (j in 0 until n - i - 1) {
            if (list[j] > list[j + 1]) {
                val temp = list[j]
                list[j] = list[j + 1]
                list[j + 1] = temp
            }
        }
    }
}

// クイックソート
// ピボットを決めて、小さい・同じ・大きいの3つに分けて再帰的にソートする。
// 選んだ理由：実際の現場でもよく使われているし、分割統治法の考え方が面白いと感じたから。
// 計算量：平均 O(n log n)、最悪 O(n²)
fun quickSort(list: List<Int>): List<Int> {
    if (list.size <= 1) return list

    val pivot = list[list.size / 2]
    val less = list.filter { it < pivot }
    val equal = list.filter { it == pivot }
    val greater = list.filter { it > pivot }

    return quickSort(less) + equal + quickSort(greater)
}
