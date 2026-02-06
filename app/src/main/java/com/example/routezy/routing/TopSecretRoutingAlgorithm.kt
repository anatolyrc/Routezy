package com.example.routezy.routing

class TopSecretRoutingAlgorithm {
    companion object {
        fun calculateAssignments(drivers: List<String>, addresses: List<String>): Map<String, Destination> {
            val allScores = mutableListOf<Triple<String, String, Double>>()

            // calculate scores for all combinations of driver and address
            for (driver in drivers) {
                for (address in addresses) {
                    val score = SuitabilityScore.calculateScore(address, driver)
                    allScores.add(Triple(driver, address, score))
                }
            }

            // sort by highest score first
            allScores.sortByDescending { it.third }

            val assignments = mutableMapOf<String, Destination>()
            val assignedDrivers = mutableSetOf<String>()
            val assignedAddresses = mutableSetOf<String>()

            // create list of assignments in a greedy fashion: highest scoring combination not already assigned
            // assumption: there are no two drivers with the same name
            for ((driver, address, score) in allScores) {
                if (driver !in assignedDrivers && address !in assignedAddresses) {
                    assignments[driver] = Destination(address, score)
                    assignedDrivers.add(driver)
                    assignedAddresses.add(address)
                }
            }

            return assignments
        }
    }
}
