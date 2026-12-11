package com.example.studentmarketplace.data

enum class Category(val label: String) {
    BOOKS("كتب"),
    TOOLS("أدوات جامعية"),
    ELECTRONICS("إلكترونيات"),
    OTHER("أخرى")
}

data class Product(
    val id: Int,
    val title: String,
    val price: Int,
    val university: String,
    val condition: String,          // "جديد" أو "مستعمل"
    val category: Category,
    val daysAgo: Int,
    val description: String,
    val seller: String = "Ahmed Mohamed",
    val rating: Double = 4.8,
    val reviews: Int = 12,
    val favorite: Boolean = false,
    val imageRes: Int = 0,
    val bigImageRes: Int = 0
)

data class ChatMessage(val text: String, val mine: Boolean, val time: String, val imageRes: Int = 0)

data class AppNotification(val title: String, val body: String, val time: String, val type: Int)