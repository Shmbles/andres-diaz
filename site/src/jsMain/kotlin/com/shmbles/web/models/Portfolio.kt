package com.shmbles.web.models

import com.shmbles.web.util.Res

enum class Portfolio(
    val image: String,
    val title: String,
    val description: String
) {
    One(
        image = Res.Image.first_project,
        title = "ToDo Compose",
        description = "Mobile App"
    )
}