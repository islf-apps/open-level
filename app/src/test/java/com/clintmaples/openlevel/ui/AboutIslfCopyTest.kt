package com.clintmaples.openlevel.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class AboutIslfCopyTest {
    @Test
    fun aboutCardUsesTheRequiredCopyAndLinks() {
        assertEquals("About", AboutIslfCopy.BUTTON)
        assertEquals("About the ISLF", AboutIslfCopy.TITLE)
        assertEquals("Close", AboutIslfCopy.CLOSE)
        assertEquals("Information Security Leadership Foundation (ISLF)", AboutIslfCopy.ORG_NAME)
        assertEquals("islf.foundation", AboutIslfCopy.HOME_LABEL)
        assertEquals("https://islf.foundation", AboutIslfCopy.HOME_URL)
        assertEquals("donation page", AboutIslfCopy.DONATE_LABEL)
        assertEquals("https://islf.foundation/donate/", AboutIslfCopy.DONATE_URL)
        assertEquals(
            "Published by the Information Security Leadership Foundation (ISLF), a 501(c)(3) tax-exempt nonprofit. Learn more at islf.foundation.",
            AboutIslfCopy.PARAGRAPH_1,
        )
        assertEquals(
            "This app is completely free with no paid features. If you'd like to support our mission, you can make a voluntary, tax-deductible charitable donation on our donation page.",
            AboutIslfCopy.PARAGRAPH_2,
        )
    }
}
