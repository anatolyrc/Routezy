package com.example.routezy.routing

import kotlin.math.min

class SuitabilityScore {
    companion object {
        fun calculateScore(streetAddress: String, driverName: String): Double {
            val streetName = getTrimmedStreetName(streetAddress)

            val streetNameLength = streetName.length
            val driverNameLength = driverName.length

            val lowerDriverName = driverName.lowercase()
            val numVowels = lowerDriverName.count { it in VOWELS }
            val numConsonants = lowerDriverName.count { it.isLetter() && it !in VOWELS }

            // if the street name length is even, score is number of vowels times 1.5
            // otherwise score is number of consonants times 1
            val baseScore = if (streetNameLength % 2 == 0) {
                numVowels * 1.5
            } else {
                numConsonants.toDouble()
            }

            // if the street name length and driver name length have a common factor, increase score by 50%
            return if (hasCommonFactor(streetNameLength, driverNameLength)) {
                baseScore * 1.5
            } else {
                baseScore
            }
        }

        internal fun getTrimmedStreetName(streetAddress: String): String {
            // requirement said to use the street name, so strip off leading building/house number
            var streetName = streetAddress.trimStart { it.isDigit() }.trim()

            // now trim off the secondary address designation (apt, suite, etc.)
            // we're assuming a normalized street address, but this is still a very simple-minded implementation that only handles a limited number of cases
            val streetComponents = streetName.split(' ')
            if (streetComponents.size > 2 &&
                streetComponents[streetComponents.size - 2].lowercase().trimEnd('.') in STREET_SUFFIXES) {
                streetName = streetComponents.subList(0, streetComponents.size - 2).joinToString(" ")
            }

            return streetName;
        }

        private fun hasCommonFactor(term1: Int, term2: Int): Boolean {
            if (term1 < 2 || term2 < 2) {
                return false
            }
            for (i in 2..min(term1, term2)) {
                if (term1 % i == 0 && term2 % i == 0) {
                    return true
                }
            }
            return false
        }

        private const val VOWELS = "aeiou"
        private val STREET_SUFFIXES = arrayOf("apt", "suite", "ste", "fl", "bldg")
    }
}