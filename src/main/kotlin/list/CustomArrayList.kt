package org.example.list

class CustomArrayList(startSize: Int): CustomList {
    var inner = IntArray(startSize)
    var currentSize = 0

    override operator fun get(index: Int): Int {
        if (index < 0 || index >= currentSize) {
            throw IndexOutOfBoundsException("Index: $index, Size: $currentSize")
        }
        return inner[index]
    }

    override operator fun set(index: Int, value: Int) {
        if (index < 0 || index >= currentSize) {
            throw IndexOutOfBoundsException("Index: $index, Size: $currentSize")
        }
        inner[index] = value
    }

    override val size: Int
        get() = currentSize

    override fun add(element: Int) {
        if (currentSize == inner.size) {
            resize(inner.size * 2)
        }
        inner[currentSize] = element
        currentSize++
    }

    override fun addFirst(element: Int) {
        if (currentSize == inner.size) {
            resize(inner.size * 2)
        }
        for (i in currentSize - 1 downTo 0) {
            inner[i + 1] = inner[i]
        }
        inner[0] = element
        currentSize++
    }

    private fun resize(newSize: Int) {
        val newArray = IntArray(newSize)
        for (i in 0 until currentSize) {
            newArray[i] = inner[i]
        }
        inner = newArray
    }

    override fun indexOf(element: Int): Int {
        for (i in 0 until currentSize) {
            if (inner[i] == element) {
                return i
            }
        }
        return -1
    }

    override fun remove(element: Int): Boolean {
        for (i in 0 until currentSize) {
            if (inner[i] == element) {
                for (j in i until currentSize - 1) {
                    inner[j] = inner[j + 1]
                }
                currentSize--
                return true
            }
        }
        return false
    }

    override fun iterator(): Iterator<Int> {
        return object : Iterator<Int> {
            var index = 0

            override fun hasNext(): Boolean {
                return index < currentSize
            }

            override fun next(): Int {
                if (hasNext()) {
                    return inner[index++]
                }
                else {
                    throw NoSuchElementException()
                }
            }
        }
    }

    companion object {
        fun customArrayListOf(vararg items: Int) =
            items.fold(CustomArrayList(items.size)) { list, item ->
                list.also { it.add(item) }
            }
    }
}