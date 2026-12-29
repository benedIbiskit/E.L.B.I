package com.example.elbi

import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import org.junit.Assert.*
import org.junit.Test

class MenuTest {
    @Test fun menuHasFiveDistinctDestinationsWithTitlesAndIcons() {
        val file = File("src/main/res/menu/bottom_nav_menu.xml")
        val doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file)
        val items = doc.getElementsByTagName("item")
        val ids = mutableSetOf<String>()
        assertEquals(5, items.length)
        for (index in 0 until items.length) {
            val attributes = items.item(index).attributes
            assertTrue(attributes.getNamedItem("android:title").nodeValue.isNotBlank())
            assertTrue(attributes.getNamedItem("android:icon").nodeValue.isNotBlank())
            assertTrue(ids.add(attributes.getNamedItem("android:id").nodeValue))
        }
    }
}
