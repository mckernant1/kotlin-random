package com.mckernant1.leetcode

fun main() {
    println(longestCommonPrefix(arrayOf("flower","flow","flight")))
    println(longestCommonPrefix(arrayOf("dog","racecar","car")))
}
// Can avoid the new string creating and just loop through the first string in the array
private fun longestCommonPrefix(strs: Array<String>): String {
    var sb = ""
    var counter = 0

    while (true) {
        val chatAtCounter = strs.getOrNull(0)?.getOrNull(counter) ?: return sb
        for (str in strs) {
            if (counter >= str.length) {
                return sb
            }
            if (chatAtCounter != str[counter]) {
                return sb
            }
        }
        sb += strs[0][counter]
        ++counter
    }
}
