package org.example.stack

import org.example.list.SingleLinkedList

class SingleLinkedStack : SingleLinkedList(), Stack {

    override val isEmpty: Boolean
        get() = currentSize == 0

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