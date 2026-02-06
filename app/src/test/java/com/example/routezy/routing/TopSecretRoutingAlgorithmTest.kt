package com.example.routezy.routing

import org.junit.Assert.assertEquals
import org.junit.Test

class TopSecretRoutingAlgorithmTest {

    @Test
    fun `calculateAssignments returns optimal mapping`() {
        val drivers = listOf("Driver One", "Driver Two")
        val addresses = listOf("123 Even Boulevard", "12345 Odd Place")

        val assignments = TopSecretRoutingAlgorithm.calculateAssignments(drivers, addresses)

        // Expected scores based on SuitabilityScore logic:
        // Score("Driver One", "123 Even Boulevard") = 9.0
        // Score("Driver One", "12345 Odd Place") = 5.0
        // Score("Driver Two", "123 Even Boulevard") = 6.75
        // Score("Driver Two", "12345 Odd Place") = 6.0

        // Greedy assignment should pick the highest scores first:
        // 1. Assign "Driver One" to "123 Even Boulevard" (score 11.25)
        // 2. Assign "Driver Two" to "12345 Odd Place" (score 6.0)
        val expected = mapOf(
            "Driver One" to Destination("123 Even Boulevard", 9.0),
            "Driver Two" to Destination("12345 Odd Place", 6.0)
        )

        assertEquals(expected.keys, assignments.keys)
        for (key in expected.keys) {
            assertEquals(expected[key]?.address, assignments[key]?.address)
            assertEquals(expected[key]?.score!!, assignments[key]?.score!!, 0.001)
        }
    }
}
