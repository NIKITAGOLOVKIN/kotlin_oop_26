package org.example.list

open class SingleLinkedList : CustomList {

    class Node(value: Int) {
        var value: Int = value
        var next: Node? = null
    }

    var head: Node? = null
    var currentSize = 0


    override val size: Int
        get() = currentSize

    override fun add(element: Int) {
        val newNode = Node(element)
        if (head == null) {
            head = newNode
        }
        else {
            var current = head
            while (current?.next != null) {
                current = current.next
            }
            current?.next = newNode
        }

        currentSize++
    }

    override operator fun set(index: Int, value: Int) {
        if (index < 0 || index >= currentSize) {
            throw IndexOutOfBoundsException("Index: $index, Size: $currentSize")
        }

        var current = head
        for (i in 0 until index) {
            current = current?.next
        }

        current?.value = value
    }

    override fun addFirst(element: Int) {
        val newNode = Node(element)
        newNode.next = head
        head = newNode
        currentSize++
    }

    override operator fun get(index: Int): Int {
        if (index < 0 || index >= currentSize) {
            throw IndexOutOfBoundsException("Index: $index, Size: $currentSize")
        }

        var current = head
        for (i in 0 until index) {
            current = current?.next
        }

        return current?.value ?: throw IndexOutOfBoundsException("Index: $index")

    }

    override fun indexOf(element: Int): Int {
        var current = head
        for (i in 0 until currentSize) {
            if (current?.value == element) {
                return i
            }
            current = current?.next
        }

        return -1
    }

    override fun remove(element: Int): Boolean {
        if (head?.value == element) {
            head = head?.next
            currentSize--
            return true
        }
        var current = head
        while (current != null && current.next != null) {
            if (current.next?.value == element) {
                current.next = current.next?.next
                currentSize--
                return true
            }

            current = current.next
        }

        return false
    }

    override fun iterator(): Iterator<Int> {
        return object : Iterator<Int> {
            var current = head

            override fun hasNext(): Boolean {
                return current != null
            }

            override fun next(): Int {
                if (hasNext()) {
                    val value = current?.value
                    current = current?.next
                    return value ?: throw IndexOutOfBoundsException()
                }
                else {
                    throw NoSuchElementException()
                }
            }
        }
    }

    companion object {
        fun singleLinkedListOf(vararg items: Int) =
            items.fold(SingleLinkedList()) { list, item ->
                list.also{ it.add(item) }
            }
    }
}