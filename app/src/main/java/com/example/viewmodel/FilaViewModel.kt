package com.example.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Locale

class FilaViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = FilaRepository(application)

    // UI States observed reactively from Room
    val cartItems: StateFlow<List<CartItem>> = repository.cartItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteItems: StateFlow<List<FavoriteItem>> = repository.favoriteItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val chatMessages: StateFlow<List<ChatMessage>> = repository.chatMessages
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val communityPosts: StateFlow<List<CommunityPost>> = repository.communityPosts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // --- Synchronous UI Navigation & Language Preferences ---
    var currentLanguage by mutableStateOf("EN")
        private set

    var currentScreen by mutableStateOf("HOME")
        private set

    var selectedProduct by mutableStateOf<Product?>(null)

    var assistantLoading by mutableStateOf(false)
        private set

    // Selected sport category on Performance screen
    var selectedSport by mutableStateOf("Tennis")

    // Membership point simulation
    var membershipPoints by mutableStateOf(1420)
        private set

    // Checkout states
    var checkoutSuccess by mutableStateOf(false)
    var selectedPaymentMethod by mutableStateOf("Apple Pay")
    var savedAddress by mutableStateOf("120 Rodeo Dr, Beverly Hills, CA 90210")

    // AR Try-on simulation state
    var arActive by mutableStateOf(false)
    var arSuccessMessage by mutableStateOf<String?>(null)

    init {
        // Automatic Region and Language Detection
        detectUserLocale()

        viewModelScope.launch {
            // Populate database with lookbook posts if first-time launching
            repository.prePopulateIfEmpty()
        }
    }

    private fun detectUserLocale() {
        val locale = Locale.getDefault().language.uppercase()
        currentLanguage = when {
            locale.contains("KO") -> "KO"
            locale.contains("IT") -> "IT"
            else -> "EN"
        }
    }

    fun setLanguage(lang: String) {
        currentLanguage = lang
    }

    fun navigateTo(screen: String) {
        currentScreen = screen
        // Clear selected product or overlay state upon main screen transition
        if (screen != "SHOP_DETAIL") {
            selectedProduct = null
        }
    }

    // --- Cart Actions ---
    fun addToCart(product: Product, size: String, color: String) {
        viewModelScope.launch {
            repository.addToCart(product, size, color)
        }
    }

    fun updateCartQuantity(id: String, quantity: Int) {
        viewModelScope.launch {
            repository.updateCartQuantity(id, quantity)
        }
    }

    fun removeCartItem(id: String) {
        viewModelScope.launch {
            repository.removeCartItem(id)
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            repository.clearCart()
        }
    }

    // --- Favorite Actions ---
    fun toggleFavorite(productId: String) {
        viewModelScope.launch {
            repository.toggleFavorite(productId)
        }
    }

    // --- AI Style Assistant Action ---
    fun askAssistant(query: String) {
        if (query.trim().isEmpty() || assistantLoading) return
        viewModelScope.launch {
            assistantLoading = true
            repository.askStyleAssistant(query, currentLanguage)
            assistantLoading = false
        }
    }

    fun clearChat() {
        viewModelScope.launch {
            repository.clearChat()
        }
    }

    // --- Community Actions ---
    fun createCommunityPost(author: String, city: String, caption: String) {
        viewModelScope.launch {
            repository.insertPost(author, city, caption)
        }
    }

    fun toggleLikePost(postId: String) {
        viewModelScope.launch {
            repository.toggleLikePost(postId)
        }
    }

    // --- Checkout Simulation ---
    fun completeCheckout() {
        viewModelScope.launch {
            // Increase member club points by the purchase value
            val totalSpent = cartItems.value.sumOf { it.productPrice * it.quantity }
            membershipPoints += (totalSpent * 10).toInt() // 10 points per dollar
            clearCart()
            checkoutSuccess = true
            currentScreen = "CHECKOUT_SUCCESS"
        }
    }

    // Get current membership level based on points
    fun getMembershipLevel(): String {
        return when {
            membershipPoints >= 3000 -> "FILA ICON"
            membershipPoints >= 1000 -> "FILA ACTIVE"
            else -> "FILA START"
        }
    }

    // Try-on shoe simulator via camera trigger
    fun toggleArTryOn(productName: String) {
        arActive = !arActive
        if (arActive) {
            arSuccessMessage = "AR Camera Initialized: Calibrating FILA 3D mesh projection for $productName..."
        } else {
            arSuccessMessage = null
        }
    }
}
