package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// --- Pre-loaded Static Product Model for E-Commerce ---
data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val category: String,
    val description: String,
    val gender: String, // "Men", "Women", "Kids"
    val sport: String,  // "Tennis", "Running", "Basketball", "Golf", "Lifestyle"
    val sizes: List<String> = listOf("US 7", "US 8", "US 9", "US 10", "US 11"),
    val colors: List<String> = listOf("#002040", "#E31B23", "#FFFFFF"), // Navy, Red, White
    val rating: Float = 4.7f,
    val reviewsCount: Int = 128,
    val materials: String = "Premium Full-Grain Leather, breathable engineered mesh, lightweight Phylon midsole.",
    val sustainability: String = "Crafted using 30% recycled plastics and responsibly sourced materials.",
    val isLimited: Boolean = false,
    val isTrend: Boolean = false
)

// --- Room Entities for Local Persistence ---

@Entity(tableName = "cart_items")
data class CartItem(
    @PrimaryKey val id: String, // format: productId_size_color
    val productId: String,
    val productName: String,
    val productPrice: Double,
    val size: String,
    val color: String,
    val quantity: Int
)

@Entity(tableName = "favorite_items")
data class FavoriteItem(
    @PrimaryKey val productId: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "chat_messages")
data class ChatMessage(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "community_posts")
data class CommunityPost(
    @PrimaryKey val id: String,
    val authorName: String,
    val authorAvatar: String,
    val city: String,
    val imageUrl: String, // empty if using default vector, or custom URL
    val caption: String,
    val likesCount: Int,
    val isLiked: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

// --- Helper List of Flagship FILA Products ---
object ProductCatalog {
    val products = listOf(
        Product(
            id = "fila_disruptor",
            name = "Disruptor II Premium Luxe",
            price = 95.00,
            category = "Shoes",
            description = "The iconic chunky sneaker that defined a generation. Featuring the signature saw-tooth outsole and supreme cushioning, remastered with modern luxury detailing.",
            gender = "Women",
            sport = "Lifestyle",
            sizes = listOf("US 6", "US 7", "US 8", "US 9"),
            isTrend = true
        ),
        Product(
            id = "fila_tennis_polo",
            name = "Milano Heritage Tennis Polo",
            price = 75.00,
            category = "Apparel",
            description = "Channeling FILA's timeless Italian court heritage. Made from premium double-knit piqué cotton with retro bi-color stripes on the rib-knit collar.",
            gender = "Men",
            sport = "Tennis"
        ),
        Product(
            id = "fila_carbon_run",
            name = "Carbon Veloce Pro-1",
            price = 160.00,
            category = "Shoes",
            description = "Engineered for record-breaking speed. Features a full-length curved carbon fiber plate embedded in dual-density nitrogen-infused supercritical foam.",
            gender = "Men",
            sport = "Running",
            isLimited = true,
            isTrend = true
        ),
        Product(
            id = "fila_seoul_windbreaker",
            name = "Seoul Street Tech Jacket",
            price = 145.00,
            category = "Apparel",
            description = "Inspired by the high-tech, neon-lit streets of Seoul. Oversized fit with water-resistant nylon shell, toggle adjustments, and reflective piping.",
            gender = "Women",
            sport = "Lifestyle",
            isLimited = true,
            isTrend = true
        ),
        Product(
            id = "fila_teratach",
            name = "Teratach 600 Low",
            price = 110.00,
            category = "Shoes",
            description = "A tribute to court performance and street culture. Sleek silhouette inspired by 90s basketball archives with superior leather overlays and ankle support.",
            gender = "Men",
            sport = "Basketball"
        ),
        Product(
            id = "fila_golf_sweater",
            name = "Cortina Knit Golf Sweater",
            price = 125.00,
            category = "Apparel",
            description = "Fusing Alpine style with high-performance golf activewear. Engineered with temperature-regulating merino wool and stretch spandex panels.",
            gender = "Men",
            sport = "Golf"
        ),
        Product(
            id = "fila_pleated_skirt",
            name = "Grand Slam Pleated Skirt",
            price = 60.00,
            category = "Activewear",
            description = "Classic tennis elegance redesigned. Features sweat-wicking stretch performance knit fabric with built-in compression shorts and card pocket.",
            gender = "Women",
            sport = "Tennis"
        ),
        Product(
            id = "fila_ray_kids",
            name = "Ray Tracer Kids Retro",
            price = 55.00,
            category = "Shoes",
            description = "A colorful, scaled-down version of the adult trail-runner classic. Engineered with high-traction outsoles and lightweight breathable materials.",
            gender = "Kids",
            sport = "Lifestyle"
        )
    )

    fun getProductById(id: String): Product? = products.find { it.id == id }
}
