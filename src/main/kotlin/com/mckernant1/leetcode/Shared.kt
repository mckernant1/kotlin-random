package com.mckernant1.leetcode

class ListNode(var `val`: Int) {
    var next: ListNode? = null

    override fun toString(): String {
        var cur: ListNode? = this
        var str = ""
        while (cur != null) {
            str += cur.`val`
            cur = cur.next
        }
        return str
    }
}
