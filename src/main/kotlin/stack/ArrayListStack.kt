package org.example.stack

import org.example.list.CustomList
import org.example.list.CustomArrayList

class ArrayListStack(startSize: Int = 10) : Stack, CustomList by CustomArrayList(startSize) {

    override val isEmpty: Boolean
        get() = size == 0

    override fun push(value: Int) {
        addFirst(value)
    }

    override fun peek(): Int {
        if (isEmpty) {
            throw NoSuchElementException("Empty Stack")
        }
        return get(0)
    }

    override fun pop(): Int {
        if (isEmpty) {
            throw NoSuchElementException("Empty Stack")
        }
        val value = get(0)
        remove(value)
        return value
    }
}