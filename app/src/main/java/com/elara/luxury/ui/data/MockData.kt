package com.elara.luxury.ui.data

import androidx.compose.ui.graphics.Color
import com.elara.luxury.ui.theme.*

data class Product(
    val id: Int,
    val name: String,
    val brand: String,
    val price: Double,
    val originalPrice: Double? = null,
    val rating: Float,
    val reviewCount: Int,
    val imageRes: String = "",
    val category: String,
    val colors: List<Color> = emptyList(),
    val sizes: List<String> = emptyList(),
    val description: String = ""
)

data class CartItem(
    val product: Product,
    var quantity: Int = 1
)

data class WishlistItem(
    val product: Product
)

data class Order(
    val id: String,
    val date: String,
    val total: Double,
    val status: String,
    val statusColor: Color = Gold
)

data class Category(
    val name: String,
    val imageRes: String = ""
)

object MockData {
    val products = listOf(
        Product(
            id = 1,
            name = "Saffiano Leather Satchel",
            brand = "Prada",
            price = 1250.0,
            rating = 4.9f,
            reviewCount = 728,
            category = "Bags",
            colors = listOf(
                Color(0xFF1A1A1A),
                Color(0xFF2C3E50),
                Color(0xFF5D6D7E),
                Color(0xFF8B7355),
                Color(0xFFF5F0E8)
            ),
            sizes = listOf("XS", "S", "M", "OS"),
            description = "Iconic Prada Saffiano leather satchel with gold-tone hardware. A timeless investment piece crafted from the finest materials."
        ),
        Product(
            id = 2,
            name = "Classic Handbag",
            brand = "Elara",
            price = 1250.0,
            rating = 4.8f,
            reviewCount = 342,
            category = "Bags",
            colors = listOf(Color(0xFF1A1A1A), Color(0xFFD4B896)),
            sizes = listOf("S", "M", "L"),
            description = "Elegant classic handbag with refined stitching and premium leather finish."
        ),
        Product(
            id = 3,
            name = "Luxury Timepiece",
            brand = "Elara",
            price = 290.0,
            rating = 4.7f,
            reviewCount = 156,
            category = "Watches",
            colors = listOf(Color(0xFFC9A96E), Color(0xFF1A1A1A)),
            sizes = listOf("38mm", "42mm"),
            description = "Sophisticated timepiece with sapphire crystal glass and premium leather strap."
        ),
        Product(
            id = 4,
            name = "Designer Heels",
            brand = "Elara",
            price = 1250.0,
            rating = 4.6f,
            reviewCount = 89,
            category = "Shoes",
            colors = listOf(Color(0xFF1A1A1A), Color(0xFFD4B896), Color(0xFFF5F0E8)),
            sizes = listOf("36", "37", "38", "39", "40"),
            description = "Exquisite stiletto heels crafted from Italian leather with gold accent detailing."
        ),
        Product(
            id = 5,
            name = "Premium Crossbody",
            brand = "Elara",
            price = 890.0,
            rating = 4.8f,
            reviewCount = 203,
            category = "Bags",
            colors = listOf(Color(0xFF8B7355), Color(0xFF1A1A1A)),
            sizes = listOf("OS"),
            description = "Versatile crossbody bag with adjustable strap and magnetic closure."
        ),
        Product(
            id = 6,
            name = "Silk Blouse",
            brand = "Elara",
            price = 450.0,
            rating = 4.5f,
            reviewCount = 127,
            category = "Apparel",
            colors = listOf(Color(0xFFF5F0E8), Color(0xFFD4B896), Color(0xFF1A1A1A)),
            sizes = listOf("XS", "S", "M", "L", "XL"),
            description = "Pure silk blouse with delicate button detail and fluid silhouette."
        ),
        Product(
            id = 7,
            name = "Gold Chain Necklace",
            brand = "Elara",
            price = 380.0,
            rating = 4.9f,
            reviewCount = 445,
            category = "Jewelry",
            colors = listOf(Color(0xFFC9A96E)),
            sizes = listOf("40cm", "45cm", "50cm"),
            description = "18K gold-plated chain necklace with signature E clasp detail."
        ),
        Product(
            id = 8,
            name = "Structured Tote",
            brand = "Elara",
            price = 750.0,
            rating = 4.7f,
            reviewCount = 289,
            category = "Bags",
            colors = listOf(Color(0xFFD4B896), Color(0xFF5C4033)),
            sizes = listOf("M", "L"),
            description = "Spacious structured tote with interior organization pockets and zip closure."
        )
    )

    val categories = listOf(
        Category("Bags"),
        Category("Shoes"),
        Category("Apparel"),
        Category("Watches"),
        Category("Jewelry"),
        Category("Accessories")
    )

    val cartItems = mutableListOf(
        CartItem(products[0], 1),
        CartItem(products[2], 1),
        CartItem(products[3], 1)
    )

    val wishlistItems = listOf(
        WishlistItem(products[0]),
        WishlistItem(products[1]),
        WishlistItem(products[5]),
        WishlistItem(products[2])
    )

    val orders = listOf(
        Order(
            id = "ELARA00123",
            date = "11.08.2024",
            total = 20.0,
            status = "Delivered",
            statusColor = Color(0xFF4CAF50)
        ),
        Order(
            id = "ELARA00124",
            date = "12.06.2024",
            total = 29.0,
            status = "Processing",
            statusColor = Gold
        ),
        Order(
            id = "ELARA00125",
            date = "11.05.2024",
            total = 28.0,
            status = "Delivered",
            statusColor = Color(0xFF4CAF50)
        )
    )

    val suggestedTags = listOf("Luxury Bags", "Samsara", "Luxury Bags", "Shoes")
}
