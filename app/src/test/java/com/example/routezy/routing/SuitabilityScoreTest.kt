package com.example.routezy.routing

import org.junit.Assert.assertEquals
import org.junit.Test

class SuitabilityScoreTest {

    @Test
    fun `score for even street length - vowels count - common factors`() {
        // "Osinski Manors" -> length 14 (even)
        // "Everardo Welch" -> vowels: E, e, a, o, e (5)
        // Base score = 5 * 1.5 = 7.5
        // Street length 14, Driver length 14 -> common factor 2 -> 7.5 * 1.5 = 11.25
        val score = SuitabilityScore.calculateScore("215 Osinski Manors", "Everardo Welch")
        assertEquals(11.25, score, 0.001)
    }

    @Test
    fun `score for even street length - vowels count - no common factors`() {
        // "Osinski Manors" -> length 14 (even)
        // "Kaiser Sose" -> vowels: a, i, e, o, e (5)
        // Base score = 5 * 1.5 = 7.5
        // Street length 14, Driver length 11 -> common factor 1 -> 7.5
        val score = SuitabilityScore.calculateScore("215 Osinski Manors", "Kaiser Sose")
        assertEquals(7.5, score, 0.001)
    }

    @Test
    fun `score for odd street length - consonants count - common factors`() {
        // "Aufderhar River" -> length 15 (odd)
        // "Ellis Wisozk" -> consonants: l, l, s, W, s, z, k (7)
        // Base score = 7 * 1 = 7.0
        // Street length 15, Driver length 12 -> common factor 3 -> 7.0 * 1.5 = 10.5
        val score = SuitabilityScore.calculateScore("8725 Aufderhar River Suite 859", "Ellis Wisozk")
        assertEquals(10.5, score, 0.001)
    }

    @Test
    fun `score for odd street length - consonants count - no common factors `() {
        // "Kathlyn Ferry" -> length 13 (odd)
        // "Orval Mayert" -> consonants: r, v, l, M, y, r, t (7)
        // Base score = 7 * 1 = 7.0
        // Street length 13, Driver length 12 -> common factor 1 -> 7.0
        val score = SuitabilityScore.calculateScore("7127 Kathlyn Ferry", "Orval Mayert")
        assertEquals(7.0, score, 0.001)
    }

    @Test
    fun `getTrimmedStreetName strips numbers and secondary address designations`() {
        assertEquals("Osinski Manors", SuitabilityScore.getTrimmedStreetName("215 Osinski Manors"))
        assertEquals("Marvin Stravenue", SuitabilityScore.getTrimmedStreetName("9856 Marvin Stravenue"))
        assertEquals("Volkman Garden", SuitabilityScore.getTrimmedStreetName("63187 Volkman Garden Suite 447"))
        assertEquals("Volkman Garden", SuitabilityScore.getTrimmedStreetName("63187 Volkman Garden Ste 447"))
        assertEquals("Shanna Light", SuitabilityScore.getTrimmedStreetName("79035 Shanna Light Apt. 322"))
        assertEquals("Adolf Island", SuitabilityScore.getTrimmedStreetName("1797 Adolf Island Apt. 744"))
        assertEquals("Adolf Island", SuitabilityScore.getTrimmedStreetName("1797 Adolf Island Apt. E"))
        assertEquals("Adolf Island", SuitabilityScore.getTrimmedStreetName("1797 Adolf Island Bldg 1"))
        assertEquals("Adolf Island", SuitabilityScore.getTrimmedStreetName("1797 Adolf Island Fl 6"))
    }
}
