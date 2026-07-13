package com.example.data

import android.content.Context
import android.util.Log
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

// --- Gemini API Request/Response Models for Moshi ---

@JsonClass(generateAdapter = true)
data class GeminiPart(
    @Json(name = "text") val text: String
)

@JsonClass(generateAdapter = true)
data class GeminiContent(
    @Json(name = "parts") val parts: List<GeminiPart>
)

@JsonClass(generateAdapter = true)
data class GeminiRequest(
    @Json(name = "contents") val contents: List<GeminiContent>,
    @Json(name = "systemInstruction") val systemInstruction: GeminiContent? = null
)

@JsonClass(generateAdapter = true)
data class GeminiCandidate(
    @Json(name = "content") val content: GeminiContent?
)

@JsonClass(generateAdapter = true)
data class GeminiResponse(
    @Json(name = "candidates") val candidates: List<GeminiCandidate>?
)

// --- Retrofit API Service ---
interface GeminiService {
    @POST("v1beta/models/gemini-3.5-flash:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GeminiRequest
    ): GeminiResponse
}

// --- FilaRepository Implementation ---
class FilaRepository(context: Context) {
    private val db = AppDatabase.getDatabase(context)
    private val cartDao = db.cartDao()
    private val favoriteDao = db.favoriteDao()
    private val chatDao = db.chatDao()
    private val communityDao = db.communityDao()

    // Database Flows
    val cartItems: Flow<List<CartItem>> = cartDao.getCartItems().flowOn(Dispatchers.IO)
    val favoriteItems: Flow<List<FavoriteItem>> = favoriteDao.getFavoriteItems().flowOn(Dispatchers.IO)
    val chatMessages: Flow<List<ChatMessage>> = chatDao.getChatMessages().flowOn(Dispatchers.IO)
    val communityPosts: Flow<List<CommunityPost>> = communityDao.getCommunityPosts().flowOn(Dispatchers.IO)

    // Retrofit Initialization for Gemini
    private val moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://generativelanguage.googleapis.com/")
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    private val geminiService = retrofit.create(GeminiService::class.java)

    // Pre-populate lookbook community posts if empty
    suspend fun prePopulateIfEmpty() = withContext(Dispatchers.IO) {
        val currentPosts = communityPosts.first()
        if (currentPosts.isEmpty()) {
            val defaults = listOf(
                CommunityPost(
                    id = "post_seoul_01",
                    authorName = "Minji Kim (@minji_seoul)",
                    authorAvatar = "MJ",
                    city = "Seoul",
                    imageUrl = "",
                    caption = "Styling the new FILA Seoul Street Tech Jacket. The oversized fit and techwear nylon details are perfect for street hunting in Hongdae. 🔥 #FILAWorld #SeoulStreetWear",
                    likesCount = 342,
                    isLiked = false
                ),
                CommunityPost(
                    id = "post_milan_02",
                    authorName = "Alessandro Rossi (@alessandro_milan)",
                    authorAvatar = "AR",
                    city = "Milan",
                    imageUrl = "",
                    caption = "Retro-sport elegance at Milan Fashion Week. Rocking the premium Milano Heritage Tennis Polo paired with relaxed tailored linen pants. Retro court vibes meet Italian tailoring. 🇮🇹🎾 #FILA_Heritage #MilanoVibes",
                    likesCount = 289,
                    isLiked = false
                ),
                CommunityPost(
                    id = "post_tokyo_03",
                    authorName = "Haruto Sato (@haruto_tokyo)",
                    authorAvatar = "HS",
                    city = "Tokyo",
                    imageUrl = "",
                    caption = "Disruptor II Premium Luxe styling in Shibuya. Styled with retro high-socks, relaxed cargo shorts and utility harness. The classic saw-tooth sole has unmatched presence. 🇯🇵👟 #FILADisruptor #TokyoStyle",
                    likesCount = 451,
                    isLiked = false
                ),
                CommunityPost(
                    id = "post_nyc_04",
                    authorName = "Jordan Brooks (@jordan_nyc)",
                    authorAvatar = "JB",
                    city = "New York",
                    imageUrl = "",
                    caption = "Early morning run over the Brooklyn Bridge with the Carbon Veloce Pro-1. Truly exceptional energy return and speed. FILA performance engineering at its finest! 🇺🇸🏃‍♂️ #FILA_Active #NYC_RunClub",
                    likesCount = 198,
                    isLiked = false
                )
            )
            communityDao.insertAllPosts(defaults)
        }
    }

    // --- Cart Actions ---
    suspend fun addToCart(product: Product, size: String, color: String) = withContext(Dispatchers.IO) {
        val id = "${product.id}_${size}_${color.replace("#", "")}"
        val existing = cartDao.getCartItems().first().find { it.id == id }
        if (existing != null) {
            cartDao.updateCartItem(existing.copy(quantity = existing.quantity + 1))
        } else {
            cartDao.insertCartItem(
                CartItem(
                    id = id,
                    productId = product.id,
                    productName = product.name,
                    productPrice = product.price,
                    size = size,
                    color = color,
                    quantity = 1
                )
            )
        }
    }

    suspend fun updateCartQuantity(id: String, quantity: Int) = withContext(Dispatchers.IO) {
        if (quantity <= 0) {
            cartDao.deleteCartItem(id)
        } else {
            val existing = cartDao.getCartItems().first().find { it.id == id }
            if (existing != null) {
                cartDao.updateCartItem(existing.copy(quantity = quantity))
            }
        }
    }

    suspend fun removeCartItem(id: String) = withContext(Dispatchers.IO) {
        cartDao.deleteCartItem(id)
    }

    suspend fun clearCart() = withContext(Dispatchers.IO) {
        cartDao.clearCart()
    }

    // --- Favorite Actions ---
    suspend fun toggleFavorite(productId: String) = withContext(Dispatchers.IO) {
        val isFav = favoriteDao.isFavorite(productId)
        if (isFav) {
            favoriteDao.removeFavorite(productId)
        } else {
            favoriteDao.addFavorite(FavoriteItem(productId))
        }
    }

    // --- Chat Actions ---
    suspend fun sendMessage(text: String, isUser: Boolean) = withContext(Dispatchers.IO) {
        chatDao.insertMessage(ChatMessage(text = text, isUser = isUser))
    }

    suspend fun clearChat() = withContext(Dispatchers.IO) {
        chatDao.clearChat()
    }

    // --- Community Actions ---
    suspend fun insertPost(author: String, city: String, caption: String) = withContext(Dispatchers.IO) {
        val newPost = CommunityPost(
            id = "post_${System.currentTimeMillis()}",
            authorName = "$author (@$author)",
            authorAvatar = author.take(2).uppercase(),
            city = city,
            imageUrl = "",
            caption = caption,
            likesCount = 1,
            isLiked = true
        )
        communityDao.insertPost(newPost)
    }

    suspend fun toggleLikePost(postId: String) = withContext(Dispatchers.IO) {
        val post = communityDao.getCommunityPosts().first().find { it.id == postId }
        if (post != null) {
            val nextLiked = !post.isLiked
            val nextCount = if (nextLiked) post.likesCount + 1 else post.likesCount - 1
            communityDao.updateLike(postId, nextLiked, nextCount)
        }
    }

    // --- AI Style Assistant (Gemini API Integration) ---
    suspend fun askStyleAssistant(query: String, languageCode: String): String = withContext(Dispatchers.IO) {
        // Save the user's message first
        sendMessage(query, isUser = true)

        val apiKey = com.example.BuildConfig.GEMINI_API_KEY
        Log.d("FilaRepository", "Gemini API Key: $apiKey")

        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            // Local fallback if key is placeholder or empty
            val reply = getLocalStylingResponse(query, languageCode)
            sendMessage(reply, isUser = false)
            return@withContext reply
        }

        val systemPrompt = """
            You are the FILA World AI Fashion & Style Assistant. 
            You are an expert in FILA history, sports performance, premium Italian court aesthetics, and cutting-edge Korean street fashion.
            Your response must align with the current language preference: $languageCode (EN, KO, or IT).
            Respond with premium, fashion-advisor authority. Combine streetwear culture knowledge with professional athletics lifestyle tips.
            Recommend specific FILA items such as the Disruptor II sneaker, Milano Heritage Polo, Carbon Veloce Runner, Seoul Street Tech Jacket, or Teratach sneakers.
            Keep your responses stylish, elegant, concise, and inspiring. Add aesthetic emojis appropriately.
        """.trimIndent()

        val requestBody = GeminiRequest(
            contents = listOf(
                GeminiContent(
                    parts = listOf(
                        GeminiPart(text = query)
                    )
                )
            ),
            systemInstruction = GeminiContent(
                parts = listOf(
                    GeminiPart(text = systemPrompt)
                )
            )
        )

        try {
            val response = geminiService.generateContent(apiKey, requestBody)
            val responseText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
            if (!responseText.isNullOrEmpty()) {
                sendMessage(responseText, isUser = false)
                return@withContext responseText
            } else {
                val fallback = getLocalStylingResponse(query, languageCode)
                sendMessage(fallback, isUser = false)
                return@withContext fallback
            }
        } catch (e: Exception) {
            Log.e("FilaRepository", "Gemini API call failed", e)
            val fallback = getLocalStylingResponse(query, languageCode)
            sendMessage(fallback, isUser = false)
            return@withContext fallback
        }
    }

    // High-quality local styling mock assistant response when offline or key is missing
    private fun getLocalStylingResponse(query: String, languageCode: String): String {
        val q = query.lowercase()
        return when (languageCode.uppercase()) {
            "KO" -> {
                if (q.contains("신발") || q.contains("슈즈") || q.contains("운동화") || q.contains("shoes")) {
                    "👟 **FILA 스타일 어드바이저의 추천:**\n\n현재 서울 스트리트 씬에서 가장 핫한 신발은 단연 **Disruptor II Premium Luxe**입니다! 청키한 솔과 특유의 톱니바퀴 아웃솔이 시그니처이며, 오버사이즈 카고 팬츠나 루즈핏 데님과 매치했을 때 가장 훌륭한 스트리트 실루엣을 완성합니다.\n\n퍼포먼스를 원하신다면 탄소 섬유 플레이트가 적용된 고성능 레이싱화 **Carbon Veloce Pro-1**을 추천드립니다."
                } else if (q.contains("테니스") || q.contains("tennis") || q.contains("코트")) {
                    "🎾 **FILA 클래식 테니스 제안:**\n\nFILA의 이탈리아 비엘라 오리진을 기념하는 **Milano Heritage Tennis Polo**와 하이웨이스트 **Grand Slam Pleated Skirt**를 매칭해 보세요.\n\n클래식한 코트 감성과 현대적인 기능성 스트레치 원단이 결합되어 실전뿐 아니라 라이프스타일 웨어로도 완벽한 테니스 코어 룩을 선보입니다."
                } else if (q.contains("서울") || q.contains("seoul") || q.contains("스트리트")) {
                    "🌆 **서울 스트리트 스타일 가이드:**\n\n홍대와 성수동의 퓨처리즘 스트리트 분위기를 연출하고 싶다면 **Seoul Street Tech Jacket**을 베이스로 코디해 보세요. 바람막이의 반사 파이핑 디테일과 오버핏 디테일이 테크웨어 무드를 고조시킵니다.\n\n이너로는 심플한 로고 티셔츠, 하의로는 카고 가먼츠, 발끝에는 **Teratach 600 Low** 스니커즈를 신어 서울 힙스터 룩을 완벽히 정복해 보세요!"
                } else {
                    "✨ **안녕하세요! FILA WORLD 스타일 어드바이저입니다.**\n\nFILA의 이탈리아 헤리티지와 서울의 미래지향적 길거리 패션을 융합한 스타일링을 제안해 드립니다. '신발 추천', '서울 스트릿 룩', '테니스 패션' 등 원하시는 스타일에 대해 편하게 질문해 주세요!"
                }
            }
            "IT" -> {
                if (q.contains("scarpe") || q.contains("sneaker") || q.contains("shoes")) {
                    "👟 **Consiglio dello Stylist FILA:**\n\nL'icona dello streetwear globale è senza dubbio la **Disruptor II Premium Luxe**! Con la sua suola seghettata unica, si abbina perfettamente a jeans cargo rilassati e felpe oversize per una silhouette streetwear impareggiabile.\n\nSe cerchi la massima performance, ti consigliamo la nostra scarpa da corsa con piastra in carbonio **Carbon Veloce Pro-1**."
                } else if (q.contains("tennis") || q.contains("campo")) {
                    "🎾 **Eleganza Tennis FILA:**\n\nPer un look sofisticato ispirato alle nostre origini a Biella, indossa la **Milano Heritage Tennis Polo** insieme alla gonna **Grand Slam Pleated Skirt**.\n\nQuesta combinazione unisce l'eleganza classica del tennis italiano a tessuti performanti, perfetta sia in campo che per il tempo libero."
                } else if (q.contains("seoul") || q.contains("streetwear") || q.contains("strada")) {
                    "🌆 **Stile Seoul Streetwear:**\n\nSperimenta l'energia futuristica di Seoul con la **Seoul Street Tech Jacket**. Questa giacca a vento riflettente oversized è l'essenza dell'urban techwear.\n\nAbbinala con pantaloncini cargo e le sneaker **Teratach 600 Low** per un look urban di grande impatto."
                } else {
                    "✨ **Benvenuto nel FILA WORLD Style Assistant!**\n\nSono qui per guidarti nell'unione tra la prestigiosa tradizione italiana e la cultura streetwear di Seoul. Chiedimi consigli su scarpe, look da tennis, streetwear di Seoul o tendenze invernali!"
                }
            }
            else -> {
                // Default English
                if (q.contains("shoes") || q.contains("sneaker") || q.contains("disruptor") || q.contains("footwear")) {
                    "👟 **FILA Stylist Recommendation:**\n\nThe absolute icon of modern streetwear is the **Disruptor II Premium Luxe**. Its chunky platform profile and saw-tooth sole provide unmatched confidence. Style it with oversized cargo pants or high-socks and a tennis skirt for a clean streetwear look.\n\nFor performance-driven athletic needs, choose the **Carbon Veloce Pro-1**, built with a carbon-fiber plate and supercritical foam for elite energy return."
                } else if (q.contains("tennis") || q.contains("court")) {
                    "🎾 **Premium Court Styling:**\n\nNothing speaks heritage like our **Milano Heritage Tennis Polo** combined with the **Grand Slam Pleated Skirt**. Inspired by FILA's roots in Biella, Italy, this look pairs classic vintage bi-color stripes with modern sweat-wicking materials.\n\nComplete the look with crisp white tennis crew socks and the sleek **Teratach 600 Low** sneakers."
                } else if (q.contains("seoul") || q.contains("streetwear") || q.contains("trend")) {
                    "🌆 **Seoul Street Tech Look:**\n\nTo nail the futuristic, cyber-urban fashion of Seoul, base your outfit around the **Seoul Street Tech Jacket**. Its reflective piping and oversized structural adjustments capture the spirit of Seongsu-dong.\n\nPair it with utility technical joggers and the **Disruptor II Premium Luxe** to rock a premium Seoul streetwear silhouette!"
                } else {
                    "✨ **Greetings! I am your FILA WORLD AI Style Assistant.**\n\nI specialize in styling FILA's rich Italian sports heritage, Seoul's progressive streetwear culture, and athletic performance gear. Feel free to ask me:\n- *'Recommend some shoes'* \n- *'What should I wear for Seoul street fashion?'* \n- *'Build me a premium tennis outfit'*!"
                }
            }
        }
    }
}
