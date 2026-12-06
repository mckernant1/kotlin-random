package com.mckernant1.leetcode

fun main() {

}

private fun mergeTwoLists(list1: ListNode, list2: ListNode): ListNode? {

    val newList = ListNode(-1)
    var newCrawler = newList

    var list1Crawler: ListNode? = list1
    var list2Crawler: ListNode? = list2

    while (list1Crawler != null || list2Crawler != null) {
        val list1Val = list1Crawler?.`val` ?: Int.MAX_VALUE
        val list2Val = list2Crawler?.`val` ?: Int.MAX_VALUE
        if (list1Val < list2Val) {
            newCrawler.next = ListNode(list1Val)
            list1Crawler = list1Crawler?.next
        } else {
            newCrawler.next = ListNode(list2Val)
            list2Crawler = list2Crawler?.next
        }
        newCrawler = newCrawler.next!!
    }

    return  newList.next
}

