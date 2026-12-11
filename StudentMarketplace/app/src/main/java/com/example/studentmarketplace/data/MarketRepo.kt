package com.example.studentmarketplace.data

import com.example.studentmarketplace.R
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

object MarketRepo {

    val products = mutableStateListOf(
        Product(1, "Calculus Early Transcendentals", 150, "Cairo University", "مستعمل", Category.BOOKS, 2,
            "الكتاب في حالة جيدة، به بعض العلامات البسيطة. مناسب لطلاب السنة الأولى.",
            favorite = true, imageRes = R.drawable.calculus, bigImageRes = R.drawable.calculus_big),
        Product(2, "Scientific Calculator", 450, "GUC", "مستعمل", Category.TOOLS, 5,
            "آلة حاسبة علمية بحالة ممتازة، البطارية جديدة.", "Sara Essam", 4.6, 8,
            favorite = true, imageRes = R.drawable.calculator, bigImageRes = R.drawable.calculator_big),
        Product(3, "Introduction to Programming", 120, "AUC", "مستعمل", Category.BOOKS, 3,
            "كتاب مقدمة في البرمجة، حالة جيدة جدًا.",
            favorite = true, imageRes = R.drawable.calculator, bigImageRes = R.drawable.calculator_big),
        Product(4, "Biology Textbook", 100, "GUC", "مستعمل", Category.BOOKS, 4,
            "كتاب أحياء للسنة الأولى.", imageRes = R.drawable.biology),
        Product(5, "Data Structures & Algorithms", 200, "Cairo University", "مستعمل", Category.BOOKS, 1,
            "كتاب هياكل البيانات والخوارزميات مع حلول.", imageRes = R.drawable.datastruct),
        Product(6, "Notebook - 200 pages", 50, "Cairo University", "جديد", Category.OTHER, 6,
            "كراسة ٢٠٠ ورقة جديدة لم تُستخدم.", favorite = true, imageRes = R.drawable.notebook),
        Product(7, "Backpack", 300, "GUC", "مستعمل", Category.OTHER, 7,
            "شنطة ظهر بحالة ممتازة.", favorite = true, imageRes = R.drawable.backpack),
        Product(8, "USB Flash Drive 64GB", 180, "AUC", "جديد", Category.ELECTRONICS, 2,
            "فلاشة ٦٤ جيجا جديدة بالكرتونة.")
    )

    val messages = mutableStateListOf(
        ChatMessage("مرحباً.. هل ما زال الكتاب متاح؟", true, "9:15 AM"),
        ChatMessage("نعم، متاح حالياً", false, "9:17 AM"),
        ChatMessage("هل يمكن أن تعطيني صور إضافية؟", true, "9:18 AM"),
        ChatMessage("", false, "9:19 AM", R.drawable.chat_photo),
        ChatMessage("ممتاز، متاح.. أريد شراءه", true, "9:20 AM")
    )

    val notifications = listOf(
        AppNotification("تم الإبلاغ عن منتجك", "تم الإبلاغ عن منتجك بسبب مخالفة.", "منذ 10 دقائق", 0),
        AppNotification("رسالة جديدة", "Ahmed Mohamed أرسل لك رسالة جديدة", "منذ 20 دقيقة", 1),
        AppNotification("تم حفظ منتج في المفضلة", "تم حفظ منتجك في المفضلة", "منذ ساعة", 2),
        AppNotification("تم نشر منتجك", "تم نشر منتجك بنجاح.", "منذ 3 ساعات", 3)
    )

    // ---------- الفلاتر ----------
    var query by mutableStateOf("")
    var filterCategory by mutableStateOf<Category?>(null)
    var minPrice by mutableStateOf<Int?>(null)
    var maxPrice by mutableStateOf<Int?>(null)
    var onlyNew by mutableStateOf(false)
    var onlyUsed by mutableStateOf(false)

    fun clearFilters() {
        query = ""
        filterCategory = null
        minPrice = null
        maxPrice = null
        onlyNew = false
        onlyUsed = false
    }

    fun filtered(): List<Product> {
        val min = minPrice
        val max = maxPrice
        val cat = filterCategory
        return products.filter { p ->
            (query.isBlank() || p.title.contains(query, ignoreCase = true)) &&
                    (cat == null || p.category == cat) &&
                    (min == null || p.price >= min) &&
                    (max == null || p.price <= max) &&
                    !(onlyNew && !onlyUsed && p.condition != "جديد") &&
                    !(onlyUsed && !onlyNew && p.condition != "مستعمل")
        }
    }

    fun toggleFavorite(id: Int) {
        val i = products.indexOfFirst { it.id == id }
        if (i >= 0) products[i] = products[i].copy(favorite = !products[i].favorite)
    }

    fun addProduct(title: String, price: Int, category: Category, condition: String) {
        val newId = (products.maxOfOrNull { it.id } ?: 0) + 1
        products.add(
            0,
            Product(newId, title, price, "Cairo University", condition, category, 0, "منتج مضاف حديثاً.")
        )
    }

    fun sendMessage(text: String) {
        messages.add(ChatMessage(text, true, "الآن"))
    }
}