package com.example.techfix.data.local

object SampleTasks {

    val tasks = listOf(

        TaskEntity(
            clientName = "ABC Technologies",
            address = "100 Example Street, Ottawa",
            description = "Repair office network connection",
            latitude = 45.4215,
            longitude = -75.6972
        ),

        TaskEntity(
            clientName = "Global Solutions",
            address = "200 Sample Avenue, Ottawa",
            description = "Install and configure new computers",
            latitude = 45.4112,
            longitude = -75.6810
        ),

        TaskEntity(
            clientName = "Smart Business Ltd",
            address = "300 Demo Road, Ottawa",
            description = "Troubleshoot printer connectivity",
            latitude = 45.4300,
            longitude = -75.7100
        )
    )
}