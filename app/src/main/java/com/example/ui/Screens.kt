package com.example.ui

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.*
import com.example.ui.theme.*
import com.example.viewmodel.FilaViewModel

@Composable
fun Modifier.frostedGlass(
    shape: androidx.compose.ui.graphics.Shape = RoundedCornerShape(24.dp),
    borderWidth: androidx.compose.ui.unit.Dp = 1.dp
): Modifier {
    val isDark = isSystemInDarkTheme()
    val bgColor = if (isDark) {
        Color(0xFF131E31).copy(alpha = 0.55f)
    } else {
        Color.White.copy(alpha = 0.45f)
    }
    val borderColor = if (isDark) {
        Color.White.copy(alpha = 0.15f)
    } else {
        Color.White.copy(alpha = 0.65f)
    }
    return this
        .clip(shape)
        .background(bgColor)
        .border(borderWidth, borderColor, shape)
}

@Composable
fun MainAppContainer(viewModel: FilaViewModel) {
    val currentScreen = viewModel.currentScreen
    val lang = viewModel.currentLanguage
    val cartCount by viewModel.cartItems.collectAsStateWithLifecycle()
    val isDark = isSystemInDarkTheme()

    val bgBrush = remember(isDark) {
        if (isDark) {
            Brush.verticalGradient(
                colors = listOf(
                    Color(0xFF030D1E),
                    Color(0xFF07142A),
                    Color(0xFF040A14)
                )
            )
        } else {
            Brush.verticalGradient(
                colors = listOf(
                    Color(0xFFF2F5F9),
                    Color(0xFFFFFFFF),
                    Color(0xFFE8EFF7)
                )
            )
        }
    }

    Scaffold(
        topBar = {
            FilaPremiumHeader(
                viewModel = viewModel,
                lang = lang,
                cartSize = cartCount.sumOf { it.quantity }
            )
        },
        bottomBar = {
            FilaNavigationBar(
                currentScreen = currentScreen,
                onNavigate = { viewModel.navigateTo(it) },
                lang = lang
            )
        },
        containerColor = if (isDark) Color(0xFF030D1E) else Color(0xFFF2F5F9)
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(bgBrush)
                .padding(innerPadding)
        ) {
            when (currentScreen) {
                "HOME" -> HomeScreen(viewModel = viewModel, lang = lang)
                "SHOP" -> ShopScreen(viewModel = viewModel, lang = lang)
                "SHOP_DETAIL" -> ProductDetailScreen(viewModel = viewModel, lang = lang)
                "CLUB" -> MemberClubScreen(viewModel = viewModel, lang = lang)
                "SEOUL" -> SeoulCultureScreen(viewModel = viewModel, lang = lang)
                "COMMUNITY" -> CommunityScreen(viewModel = viewModel, lang = lang)
                "PERFORMANCE" -> PerformanceScreen(viewModel = viewModel, lang = lang)
                "ASSISTANT" -> StyleAssistantScreen(viewModel = viewModel, lang = lang)
                "LOCATOR" -> StoreLocatorScreen(viewModel = viewModel, lang = lang)
                "CART" -> CheckoutScreen(viewModel = viewModel, lang = lang)
                "CHECKOUT_SUCCESS" -> CheckoutSuccessScreen(viewModel = viewModel, lang = lang)
                "ADMIN" -> AdminDashboardScreen(viewModel = viewModel, lang = lang)
            }
        }
    }
}

// --- TOP HEADER BRAND BAR ---
@Composable
fun FilaPremiumHeader(
    viewModel: FilaViewModel,
    lang: String,
    cartSize: Int
) {
    val isDark = isSystemInDarkTheme()
    Surface(
        color = if (isDark) Color(0xFF071120).copy(alpha = 0.85f) else Color(0xFF002040).copy(alpha = 0.9f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Brand Logo Graphic
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { viewModel.navigateTo("HOME") }
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(FilaRed, RoundedCornerShape(6.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "F",
                        color = Color.White,
                        fontWeight = FontWeight.Black,
                        fontSize = 20.sp,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                        fontFamily = FontFamily.SansSerif
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column(horizontalAlignment = Alignment.Start) {
                    Text(
                        text = "FILA",
                        color = Color.White,
                        fontWeight = FontWeight.Black,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                        fontSize = 22.sp,
                        letterSpacing = (-1).sp,
                        lineHeight = 22.sp
                    )
                    Text(
                        text = "WORLD HERITAGE",
                        color = Color.White.copy(alpha = 0.6f),
                        fontWeight = FontWeight.Bold,
                        fontSize = 6.5.sp,
                        letterSpacing = 1.5.sp
                    )
                }
            }

            // Language Selector Buttons + Action Items
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Language buttons
                listOf("EN", "KO", "IT").forEach { l ->
                    val active = lang == l
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(if (active) FilaRed else Color.Transparent)
                            .clickable { viewModel.setLanguage(l) }
                            .padding(horizontal = 6.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = l,
                            color = if (active) Color.White else SlateGray,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Cart Icon with Badge
                IconButton(
                    onClick = { viewModel.navigateTo("CART") },
                    modifier = Modifier.testTag("header_cart_button")
                ) {
                    Box {
                        Icon(
                            imageVector = Icons.Default.ShoppingCart,
                            contentDescription = "Cart",
                            tint = Color.White
                        )
                        if (cartSize > 0) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .offset(x = 6.dp, y = (-6).dp)
                                    .size(16.dp)
                                    .background(FilaRed, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = cartSize.toString(),
                                    color = Color.White,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // Admin Dashboard trigger
                IconButton(
                    onClick = { viewModel.navigateTo("ADMIN") },
                    modifier = Modifier.testTag("header_admin_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Leaderboard,
                        contentDescription = "Admin Dashboard",
                        tint = if (viewModel.currentScreen == "ADMIN") FilaRed else Color.White
                    )
                }
            }
        }
    }
}

// --- BOTTOM NAVIGATION BAR ---
@Composable
fun FilaNavigationBar(
    currentScreen: String,
    onNavigate: (String) -> Unit,
    lang: String
) {
    NavigationBar(
        containerColor = FilaNavy,
        contentColor = Color.White,
        tonalElevation = 8.dp,
        modifier = Modifier.navigationBarsPadding()
    ) {
        val navItems = listOf(
            Triple("HOME", Icons.Default.Home, "home"),
            Triple("SHOP", Icons.Default.ShoppingBag, "shop"),
            Triple("CLUB", Icons.Default.Badge, "club"),
            Triple("SEOUL", Icons.Default.Article, "seoul_hub"),
            Triple("COMMUNITY", Icons.Default.People, "community"),
            Triple("PERFORMANCE", Icons.Default.SportsBasketball, "performance"),
            Triple("ASSISTANT", Icons.AutoMirrored.Filled.Chat, "assistant"),
            Triple("LOCATOR", Icons.Default.Place, "locator")
        )

        navItems.forEach { (screen, icon, locKey) ->
            val active = currentScreen == screen || (screen == "SHOP" && currentScreen == "SHOP_DETAIL")
            NavigationBarItem(
                selected = active,
                onClick = { onNavigate(screen) },
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = Localization.get(locKey, lang),
                        tint = if (active) Color.White else SlateGray
                    )
                },
                label = {
                    Text(
                        text = Localization.get(locKey, lang),
                        fontSize = 9.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (active) Color.White else SlateGray,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = FilaRed
                ),
                modifier = Modifier.testTag("nav_item_${screen.lowercase()}")
            )
        }
    }
}

// --- 1. HOME EXPERIENCE SCREEN ---
@Composable
fun HomeScreen(viewModel: FilaViewModel, lang: String) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Hero Section Campaign Drop Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
        ) {
            // Campagin background image
            val campaignImageRes = remember {
                try {
                    R.drawable.img_fila_campaign_1783954196722
                } catch (e: Exception) {
                    R.drawable.ic_launcher_background
                }
            }
            Image(
                painter = painterResource(id = campaignImageRes),
                contentDescription = "FILA Campaign Hero",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // High-contrast translucent overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.85f))
                        )
                    )
            )

            // Campaign details card inside banner
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(20.dp)
            ) {
                Box(
                    modifier = Modifier
                        .background(FilaRed, RoundedCornerShape(2.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "2026 FALL LIMITED",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "FILA HERITAGE WORLD",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 2.sp
                )
                Text(
                    text = Localization.get("tagline", lang),
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Light
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { viewModel.navigateTo("SHOP") },
                    colors = ButtonDefaults.buttonColors(containerColor = FilaWhite),
                    shape = RoundedCornerShape(4.dp),
                    modifier = Modifier.testTag("explore_collection_button")
                ) {
                    Text(
                        text = "EXPLORE DROPS",
                        color = FilaNavy,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Personalised Recommendations Section
        Text(
            text = "✨ " + Localization.get("your_fila_style", lang),
            fontWeight = FontWeight.Black,
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Text(
            text = "AI-powered curation based on your performance profile",
            fontSize = 11.sp,
            color = SlateGray,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 12.dp)
        )

        // Personalized Card Grid
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ProductCatalog.products.filter { it.isTrend }.forEach { prod ->
                HomeTrendCard(product = prod, onSelect = {
                    viewModel.selectedProduct = prod
                    viewModel.navigateTo("SHOP_DETAIL")
                })
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Trending Section heading
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = Localization.get("trending", lang),
                fontWeight = FontWeight.Black,
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "See All",
                fontSize = 12.sp,
                color = FilaRed,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { viewModel.navigateTo("SHOP") }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Trending Catalog Row
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(ProductCatalog.products) { prod ->
                HomeCatalogItemCard(product = prod, onSelect = {
                    viewModel.selectedProduct = prod
                    viewModel.navigateTo("SHOP_DETAIL")
                })
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Biella Italian Origins Heritage Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(FilaNavy)
                .padding(24.dp)
        ) {
            Column {
                Text(
                    text = "BIELLA 1911",
                    color = FilaRed,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "THE ITALIAN COURT LEGACY",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "From alpine origins in Northern Italy to international sporting triumph. We celebrate generations of tennis masters, running champions, and athletic speed breakers.",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Composable
fun HomeTrendCard(product: Product, onSelect: () -> Unit) {
    val isDark = isSystemInDarkTheme()
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        modifier = Modifier
            .width(220.dp)
            .frostedGlass(RoundedCornerShape(24.dp))
            .clickable { onSelect() }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(if (isDark) Color.White.copy(alpha = 0.05f) else Color.Black.copy(alpha = 0.03f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                // Vector shoe design silhouette
                Icon(
                    imageVector = Icons.Default.DirectionsRun,
                    contentDescription = null,
                    tint = FilaRed,
                    modifier = Modifier.size(48.dp)
                )
                if (product.isLimited) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp)
                            .background(FilaRed, RoundedCornerShape(4.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text("LIMITED", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = product.name,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "$${product.price} USD",
                color = FilaRed,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = product.sport + " Curation",
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                fontSize = 11.sp
            )
        }
    }
}

@Composable
fun HomeCatalogItemCard(product: Product, onSelect: () -> Unit) {
    val isDark = isSystemInDarkTheme()
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        modifier = Modifier
            .width(150.dp)
            .frostedGlass(RoundedCornerShape(20.dp))
            .clickable { onSelect() }
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .background(IceBlue.copy(alpha = if (isDark) 0.15f else 0.60f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (product.category == "Shoes") Icons.Default.Icecream else Icons.Default.Checkroom,
                    contentDescription = null,
                    tint = if (isDark) Color.White else FilaNavy,
                    modifier = Modifier.size(36.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = product.name,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "$${product.price} USD",
                color = if (isDark) Color.White else FilaNavy,
                fontWeight = FontWeight.Black,
                fontSize = 11.sp
            )
        }
    }
}


// --- 2. FILA SHOP SCREEN ---
@Composable
fun ShopScreen(viewModel: FilaViewModel, lang: String) {
    var selectedCategory by remember { mutableStateOf("Men") }
    var selectedFilterSport by remember { mutableStateOf("All") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Luxury Segment Tab Selector
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("Men", "Women", "Kids").forEach { cat ->
                val active = selectedCategory == cat
                Button(
                    onClick = { selectedCategory = cat },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (active) FilaNavy else LightGray,
                        contentColor = if (active) Color.White else SlateGray
                    ),
                    shape = RoundedCornerShape(6.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("shop_cat_$cat")
                ) {
                    Text(
                        text = Localization.get("category_" + cat.lowercase(), lang),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Subcategory scroll row (Tennis, Running, Lifestyle, Golf)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(start = 16.dp, end = 16.dp, bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("All", "Tennis", "Running", "Basketball", "Golf", "Lifestyle").forEach { filter ->
                val active = selectedFilterSport == filter
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (active) FilaRed else Color.Transparent)
                        .border(
                            1.dp,
                            if (active) FilaRed else SlateGray.copy(alpha = 0.5f),
                            RoundedCornerShape(20.dp)
                        )
                        .clickable { selectedFilterSport = filter }
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = filter,
                        color = if (active) Color.White else MaterialTheme.colorScheme.onBackground,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Filter products list
        val filteredProducts = ProductCatalog.products.filter {
            it.gender == selectedCategory && (selectedFilterSport == "All" || it.sport == selectedFilterSport)
        }

        if (filteredProducts.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.Inbox,
                        contentDescription = null,
                        tint = SlateGray,
                        modifier = Modifier.size(60.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "No collection drops matching filters.",
                        color = SlateGray,
                        fontSize = 13.sp
                    )
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(filteredProducts) { product ->
                    ProductGridCard(
                        product = product,
                        viewModel = viewModel,
                        lang = lang,
                        onSelect = {
                            viewModel.selectedProduct = product
                            viewModel.navigateTo("SHOP_DETAIL")
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ProductGridCard(
    product: Product,
    viewModel: FilaViewModel,
    lang: String,
    onSelect: () -> Unit
) {
    val favorites by viewModel.favoriteItems.collectAsStateWithLifecycle()
    val isFav = favorites.any { it.productId == product.id }
    val isDark = isSystemInDarkTheme()

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        modifier = Modifier
            .fillMaxWidth()
            .frostedGlass(RoundedCornerShape(20.dp))
            .clickable { onSelect() }
            .testTag("product_card_${product.id}")
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .background(if (isDark) Color(0xFF0F2039).copy(alpha = 0.5f) else IceBlue),
                contentAlignment = Alignment.Center
            ) {
                // Interactive 3D vector styling representation
                Icon(
                    imageVector = if (product.category == "Shoes") Icons.Default.ShoppingBag else Icons.Default.Checkroom,
                    contentDescription = null,
                    tint = if (isDark) Color.White else FilaNavy,
                    modifier = Modifier.size(56.dp)
                )

                if (product.isLimited) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(8.dp)
                            .background(FilaRed, RoundedCornerShape(4.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text("LIMITED", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                    }
                }

                // Favorite button overlay
                IconButton(
                    onClick = { viewModel.toggleFavorite(product.id) },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(4.dp)
                        .testTag("fav_btn_${product.id}")
                ) {
                    Icon(
                        imageVector = if (isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (isFav) FilaRed else (if (isDark) Color.White else FilaNavy)
                    )
                }
            }

            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = product.sport.uppercase() + " " + product.category.uppercase(),
                    color = if (isDark) Color.White.copy(alpha = 0.5f) else SlateGray,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = product.name,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "$${product.price} USD",
                    color = if (isDark) Color.White else FilaNavy,
                    fontWeight = FontWeight.Black,
                    fontSize = 13.sp
                )
            }
        }
    }
}

// --- 2b. PRODUCT DETAIL VIEW WITH AR AND SIZE RECOMMENDER ---
@Composable
fun ProductDetailScreen(viewModel: FilaViewModel, lang: String) {
    val product = viewModel.selectedProduct ?: return
    val favorites by viewModel.favoriteItems.collectAsStateWithLifecycle()
    val isFav = favorites.any { it.productId == product.id }

    var selectedSize by remember { mutableStateOf(product.sizes.first()) }
    var selectedColor by remember { mutableStateOf(product.colors.first()) }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Back navigation header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { viewModel.navigateTo("SHOP") }) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = Localization.get("details", lang),
                fontWeight = FontWeight.Black,
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        // Product Large Image Holder
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .background(IceBlue),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (product.category == "Shoes") Icons.Default.DirectionsRun else Icons.Default.Checkroom,
                contentDescription = null,
                tint = FilaNavy,
                modifier = Modifier.size(100.dp)
            )

            // Limited drop sign
            if (product.isLimited) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(16.dp)
                        .background(FilaRed)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text("LIMITED EDITION DROP", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }

            // AR badge overlay
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(FilaNavy)
                    .clickable { viewModel.toggleArTryOn(product.name) }
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CameraAlt, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(Localization.get("try_on", lang), color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        // Product AR live camera overlay simulation
        if (viewModel.arActive) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.Black)
                    .padding(20.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "👀 FILA AR VIRTUAL LENS",
                            color = NeonRed,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                        IconButton(
                            onClick = { viewModel.arActive = false },
                            modifier = Modifier.size(24.dp)
                        ) {
                            Icon(Icons.Default.Close, contentDescription = "Close AR", tint = Color.White)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = Localization.get("ar_guide", lang),
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 11.sp,
                        lineHeight = 16.sp
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    // Green scanning line simulator
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .border(1.dp, Color.Green.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                            .drawBehind {
                                val scanLineY = (size.height / 2)
                                drawLine(
                                    color = Color.Green,
                                    start = Offset(0f, scanLineY),
                                    end = Offset(size.width, scanLineY),
                                    strokeWidth = 2.dp.toPx()
                                )
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "SNEAKER MESH ATTACHED",
                            color = Color.Green,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 1.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = viewModel.arSuccessMessage ?: "",
                        color = Color.White.copy(alpha = 0.6f),
                        fontSize = 10.sp
                    )
                }
            }
        }

        // Product text particulars
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = product.sport.uppercase() + " / " + product.category.uppercase(),
                    color = FilaRed,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 12.sp,
                    letterSpacing = 1.sp
                )

                // Rating
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "${product.rating}", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = product.name,
                fontWeight = FontWeight.Black,
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "$${product.price} USD",
                color = FilaNavy,
                fontWeight = FontWeight.Black,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = product.description,
                color = SlateGray,
                fontSize = 13.sp,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            // AI Size Recommendation widget
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(IceBlue)
                    .border(1.dp, FilaNavy.copy(alpha = 0.1f), RoundedCornerShape(8.dp))
                    .padding(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Psychology,
                        contentDescription = "AI Size",
                        tint = FilaRed,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "AI SIZE RECOMMENDER",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = FilaNavy,
                            letterSpacing = 1.sp
                        )
                        Text(
                            text = "Fits true-to-size. For a standard snug athletic lock, select your normal ${product.sizes.getOrNull(1) ?: "US 9"}.",
                            fontSize = 11.sp,
                            color = FilaNavy.copy(alpha = 0.8f),
                            lineHeight = 15.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Size Selection Label
            Text(
                text = Localization.get("size", lang),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                product.sizes.forEach { size ->
                    val active = selectedSize == size
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (active) FilaNavy else LightGray)
                            .clickable { selectedSize = size }
                            .padding(horizontal = 14.dp, vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = size,
                            color = if (active) Color.White else FilaNavy,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Color Selection Label
            Text(
                text = Localization.get("color", lang),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                product.colors.forEach { hex ->
                    val active = selectedColor == hex
                    val colorObj = try { Color(android.graphics.Color.parseColor(hex)) } catch (e: Exception) { Color.Gray }
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(colorObj)
                            .border(
                                width = if (active) 3.dp else 1.dp,
                                color = if (active) FilaRed else SlateGray.copy(alpha = 0.3f),
                                shape = CircleShape
                            )
                            .clickable { selectedColor = hex }
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // More Information details (Materials & Sustainability)
            Text(
                text = Localization.get("materials", lang),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = product.materials,
                color = SlateGray,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = Localization.get("sustainability", lang),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = product.sustainability,
                color = SlateGray,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            // ADD TO CART BUTTON
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Favorite toggle
                Button(
                    onClick = { viewModel.toggleFavorite(product.id) },
                    colors = ButtonDefaults.buttonColors(containerColor = LightGray),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(50.dp)
                ) {
                    Icon(
                        imageVector = if (isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = FilaRed
                    )
                }

                // Add to Cart Main Action
                Button(
                    onClick = {
                        viewModel.addToCart(product, selectedSize, selectedColor)
                        Toast.makeText(context, "Added to cart successfully!", Toast.LENGTH_SHORT).show()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = FilaRed),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("add_to_cart_action")
                ) {
                    Text(
                        text = Localization.get("add_to_cart", lang).uppercase(),
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 14.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}


// --- 3. FILA MEMBER CLUB SCREEN ---
@Composable
fun MemberClubScreen(viewModel: FilaViewModel, lang: String) {
    val level = viewModel.getMembershipLevel()
    val points = viewModel.membershipPoints

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Text(
            text = "🏆 FILA MEMBER CLUB",
            fontWeight = FontWeight.Black,
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = "Welcome back. Unlock elite sportswear privileges.",
            fontSize = 12.sp,
            color = SlateGray
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Premium Luxury Membership Card Graphic (Glassmorphism look with Fila styling)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF0F2B5C).copy(alpha = 0.4f),
                            Color(0xFFE31B23).copy(alpha = 0.15f),
                            Color(0xFF002040).copy(alpha = 0.6f)
                        )
                    )
                )
                .frostedGlass(RoundedCornerShape(24.dp), borderWidth = 1.5.dp)
                .padding(24.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "FILA WORLD",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            letterSpacing = 2.sp
                        )
                        Text(
                            text = Localization.get("member_card", lang),
                            color = Color.White.copy(alpha = 0.5f),
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // NFC chip logo graphic
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(GoldAccent.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
                            .border(1.dp, GoldAccent, RoundedCornerShape(4.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Nfc, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(20.dp))
                    }
                }

                // Middle Card Number
                Text(
                    text = "4201  8839  9923  1420",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = 1.sp
                )

                // Bottom row details
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column {
                        Text(
                            text = "MEMBER",
                            color = Color.White.copy(alpha = 0.4f),
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "TOM @ AHYX",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    Box(
                        modifier = Modifier
                            .background(
                                when (level) {
                                    "FILA ICON" -> GoldAccent
                                    "FILA ACTIVE" -> FilaRed
                                    else -> SlateGray
                                },
                                RoundedCornerShape(4.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = level,
                            color = Color.White,
                            fontWeight = FontWeight.Black,
                            fontSize = 10.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Level details & Progress meter
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, LightGray)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = Localization.get("points", lang) + ":",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 14.dp.value.sp
                    )
                    Text(
                        text = "$points PTS",
                        fontWeight = FontWeight.Black,
                        color = FilaRed,
                        fontSize = 18.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Custom points bar drawing
                val maxPoints = 3000f
                val progressFraction = (points / maxPoints).coerceIn(0f, 1f)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(CircleShape)
                        .background(LightGray)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(progressFraction)
                            .background(FilaNavy)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("START (0 pts)", fontSize = 10.sp, color = SlateGray)
                    Text("ACTIVE (1,000 pts)", fontSize = 10.sp, color = SlateGray, fontWeight = FontWeight.Bold)
                    Text("ICON (3,000 pts)", fontSize = 10.sp, color = SlateGray)
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Exclusive Benefits list
        Text(
            text = "🎁 CLUB PRIVILEGES",
            fontWeight = FontWeight.Black,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

        listOf(
            Triple(Icons.Default.CardGiftcard, Localization.get("exclusive_drops", lang), "Early notification and first-priority reservation access for all Korean seasonal drops & brand collaborations."),
            Triple(Icons.Default.SupportAgent, Localization.get("stylist_consult", lang), "Free personalized 1:1 online styling consultation with official FILA Seoul fashion directors."),
            Triple(Icons.Default.ConfirmationNumber, "VIP Event Invitations", "Guaranteed invites to local flagship sports challenges, Biella archive launch parties, and tennis club open events.")
        ).forEach { (icon, title, desc) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(FilaNavy.copy(alpha = 0.05f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = icon, contentDescription = null, tint = FilaNavy, modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text(text = desc, color = SlateGray, fontSize = 11.sp, lineHeight = 16.sp)
                }
            }
            HorizontalDivider(color = LightGray, thickness = 1.dp, modifier = Modifier.padding(vertical = 4.dp))
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}


// --- 4. SEOUL CULTURE HUB (EDITORIAL EXPERIENCE) ---
@Composable
fun SeoulCultureScreen(viewModel: FilaViewModel, lang: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
    ) {
        // High quality magazine styled header
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "SEOUL CULTURE HUB",
                fontWeight = FontWeight.Black,
                fontSize = 22.sp,
                color = FilaNavy,
                letterSpacing = 2.sp
            )
            Text(
                text = "The intersection of sports heritage and Seoul street techwear.",
                fontSize = 12.sp,
                color = SlateGray
            )
        }

        // Editorial Photo Hero section
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(12.dp))
        ) {
            val cultureImageRes = remember {
                try {
                    R.drawable.img_fila_seoul_culture_1783954214523
                } catch (e: Exception) {
                    R.drawable.ic_launcher_background
                }
            }
            Image(
                painter = painterResource(id = cultureImageRes),
                contentDescription = "Seoul Street Style",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(20.dp)
            ) {
                Box(
                    modifier = Modifier
                        .background(FilaRed, RoundedCornerShape(2.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text("SEOUL EXCLUSIVE", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = Localization.get("seoul_mag_title", lang),
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Black
                )
            }
        }

        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = Localization.get("magazine_tag", lang),
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Seoul's high-octane street style represents the progressive future of sportswear. Young fashion directors are fusing performance details—mesh membranes, reflective pipelines, toggle adjusters—with classic Italian sportswear outlines.",
                color = SlateGray,
                fontSize = 13.sp,
                lineHeight = 21.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Athlete collaboration article segment
            Text(
                text = "⚡ ATHLETE FOCUS: COURT DOMINANCE",
                color = FilaRed,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 12.sp,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Exclusive interview with Korea's rising Tennis stars on how they fuse traditional Biella white apparel with high-tech street vibes off the court.",
                color = SlateGray,
                fontSize = 13.sp,
                lineHeight = 19.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { viewModel.navigateTo("SHOP") },
                colors = ButtonDefaults.buttonColors(containerColor = FilaNavy),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = Localization.get("read_more", lang).uppercase(), color = Color.White, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}


// --- 5. FILA COMMUNITY SECTION (STREET REPORT & OUT_FIT SHARE) ---
@Composable
fun CommunityScreen(viewModel: FilaViewModel, lang: String) {
    val posts by viewModel.communityPosts.collectAsStateWithLifecycle()
    val scrollState = rememberScrollState()

    var showPostForm by remember { mutableStateOf(false) }
    var authorName by remember { mutableStateOf("") }
    var citySelection by remember { mutableStateOf("Seoul") }
    var userCaption by remember { mutableStateOf("") }

    val cities = listOf("Seoul", "London", "New York", "Tokyo", "Milan", "Paris")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Feed Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = Localization.get("street_report", lang).uppercase(),
                    fontWeight = FontWeight.Black,
                    fontSize = 18.sp,
                    color = FilaNavy
                )
                Text(
                    text = "How the world wears FILA.",
                    fontSize = 11.sp,
                    color = SlateGray
                )
            }

            Button(
                onClick = { showPostForm = !showPostForm },
                colors = ButtonDefaults.buttonColors(containerColor = FilaRed),
                shape = RoundedCornerShape(20.dp)
            ) {
                Icon(
                    imageVector = if (showPostForm) Icons.Default.Close else Icons.Default.Add,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = Localization.get("share_look", lang), fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Post creation Form
        if (showPostForm) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 2.dp,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, LightGray)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "UPLOAD LOOK", fontWeight = FontWeight.Black, fontSize = 12.sp, color = FilaRed)
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = authorName,
                        onValueChange = { authorName = it },
                        label = { Text("Your Name") },
                        placeholder = { Text("e.g. tom_ahyx") },
                        modifier = Modifier.fillMaxWidth().testTag("community_author_input")
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // City selector
                    Text(text = "Select City:", fontSize = 11.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 4.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        cities.forEach { c ->
                            val selected = citySelection == c
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (selected) FilaNavy else LightGray)
                                    .clickable { citySelection = c }
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(text = c, color = if (selected) Color.White else FilaNavy, fontSize = 10.sp)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = userCaption,
                        onValueChange = { userCaption = it },
                        label = { Text("Caption") },
                        placeholder = { Text("Tell the world how you styled your FILA...") },
                        modifier = Modifier.fillMaxWidth().testTag("community_caption_input")
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            if (authorName.isNotBlank() && userCaption.isNotBlank()) {
                                viewModel.createCommunityPost(authorName, citySelection, userCaption)
                                authorName = ""
                                userCaption = ""
                                showPostForm = false
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = FilaNavy),
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.fillMaxWidth().testTag("community_post_submit")
                    ) {
                        Text(text = Localization.get("post_now", lang).uppercase(), color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Community Feed List
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(posts) { post ->
                CommunityPostCard(post = post, onLike = { viewModel.toggleLikePost(post.id) }, lang = lang)
            }
        }
    }
}

@Composable
fun CommunityPostCard(post: CommunityPost, onLike: () -> Unit, lang: String) {
    val isDark = isSystemInDarkTheme()
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        modifier = Modifier
            .fillMaxWidth()
            .frostedGlass(RoundedCornerShape(20.dp))
    ) {
        Column {
            // Author info top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(FilaNavy, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = post.authorAvatar,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(text = post.authorName, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Place, contentDescription = null, tint = FilaRed, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(text = post.city, color = SlateGray, fontSize = 11.sp)
                    }
                }
            }

            // Styled Visual placeholder layout instead of empty image
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(
                        Brush.linearGradient(
                            colors = if (isDark) listOf(Color(0xFF0F1E33), Color(0xFF132845)) else listOf(FilaNavy.copy(alpha = 0.05f), IceBlue)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.PhotoCamera, contentDescription = null, tint = if (isDark) Color.White.copy(alpha = 0.3f) else FilaNavy.copy(alpha = 0.2f), modifier = Modifier.size(48.dp))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "FILA STREET SNAP @ " + post.city.uppercase(),
                        color = if (isDark) Color.White.copy(alpha = 0.5f) else FilaNavy.copy(alpha = 0.5f),
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        letterSpacing = 1.sp
                    )
                }
            }

            // Caption and actions
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = post.caption,
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { onLike() }, modifier = Modifier.size(24.dp)) {
                        Icon(
                            imageVector = if (post.isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Like",
                            tint = if (post.isLiked) FilaRed else SlateGray
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "${post.likesCount} " + Localization.get("likes", lang),
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}


// --- 6. SPORTS PERFORMANCE SCREEN ---
@Composable
fun PerformanceScreen(viewModel: FilaViewModel, lang: String) {
    val sports = listOf("Tennis", "Running", "Basketball", "Golf")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "⚡ SPORTS PERFORMANCE",
                fontWeight = FontWeight.Black,
                fontSize = 20.sp,
                color = FilaNavy
            )
            Text(
                text = "Elite athletic coordination and performance trackers.",
                fontSize = 12.sp,
                color = SlateGray
            )
        }

        // Sport Segment bar selector
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            sports.forEach { sport ->
                val active = viewModel.selectedSport == sport
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (active) FilaNavy else LightGray)
                        .clickable { viewModel.selectedSport = sport }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = Localization.get(sport.lowercase(), lang),
                        color = if (active) Color.White else FilaNavy,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp
                    )
                }
            }
        }

        // Subcategory Content dependent on sport selected
        Column(modifier = Modifier.padding(16.dp)) {
            when (viewModel.selectedSport) {
                "Running" -> {
                    PerformanceCard(
                        title = "Carbon Veloce Training Plan",
                        tag = "EXPERT MARATHON",
                        desc = "Built for our elite carbon-plate runners. 8-week structured stamina program crafted by Seoul performance coaches.",
                        progress = "Week 3 / 8 Active",
                        accent = FilaRed
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    PerformanceCard(
                        title = "Han River Speed Challenge",
                        tag = "COMMUNITY CHALLENGE",
                        desc = "Join 12,000+ runners in Seoul. Complete a 10K under 45 minutes to unlock the limited Carbon-Red digital badge and 500 Club points.",
                        progress = "Ends in 4 days",
                        accent = NeonRed
                    )
                }
                "Tennis" -> {
                    PerformanceCard(
                        title = "Milano Court Finder",
                        tag = "COURT LOCATOR",
                        desc = "Explore nearby clay & grass tennis courts. Instantly check court conditions, booking links, and partner matches.",
                        progress = "3 courts found near you",
                        accent = FilaNavy
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    PerformanceCard(
                        title = "Racquet & Apparel Synergy",
                        tag = "EQUIPMENT PAIRING",
                        desc = "Learn how the Grand Slam Court shoe pairs with weighted graphite racquets to maximize torsional court stability.",
                        progress = "Ready to Read",
                        accent = GoldAccent
                    )
                }
                "Basketball" -> {
                    PerformanceCard(
                        title = "Shibuya Community Hoopfest",
                        tag = "TOURNAMENT EVENTS",
                        desc = "The official FILA Tokyo basketball tournament. Gather your 3-on-3 squad and compete for cash rewards and custom sneakers.",
                        progress = "Registrations Open",
                        accent = FilaRed
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    PerformanceCard(
                        title = "Teratach High Court Cushioning",
                        tag = "SNEAKER ARCHITECTURE",
                        desc = "Deconstruction of the high-rebound polymer cell midsole designed for elite basketball jumpers.",
                        progress = "Deconstruction Video Available",
                        accent = SlateGray
                    )
                }
                "Golf" -> {
                    PerformanceCard(
                        title = "Cortina Alpine Golf Course Guide",
                        tag = "LIFESTYLE",
                        desc = "A journey through the scenic mountain fairways of Northern Italy. Optimal temperature and layering guides for golf enthusiasts.",
                        progress = "6-minute read",
                        accent = GoldAccent
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    PerformanceCard(
                        title = "Moisture Control Technology",
                        tag = "ACTIVEWEAR ENGINEERING",
                        desc = "Technical brief on FILA's dynamic sweat-repellant stretch piqué fabric for optimal swing flexibility.",
                        progress = "Technical Guide",
                        accent = FilaNavy
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Composable
fun PerformanceCard(
    title: String,
    tag: String,
    desc: String,
    progress: String,
    accent: Color
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, LightGray),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier
                    .background(accent.copy(alpha = 0.1f), RoundedCornerShape(2.dp))
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                Text(text = tag, color = accent, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, fontWeight = FontWeight.Black, fontSize = 16.sp, color = FilaNavy)
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = desc, color = SlateGray, fontSize = 12.sp, lineHeight = 18.sp)
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = progress, fontWeight = FontWeight.Bold, fontSize = 11.sp, color = SlateGray)
                Icon(Icons.Default.ArrowForward, contentDescription = null, tint = FilaRed, modifier = Modifier.size(16.dp))
            }
        }
    }
}


// --- 7. AI FILA STYLE ASSISTANT CHAT SCREEN ---
@Composable
fun StyleAssistantScreen(viewModel: FilaViewModel, lang: String) {
    val messages by viewModel.chatMessages.collectAsStateWithLifecycle()
    var inputQuery by remember { mutableStateOf("") }
    val listState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Assistant introduction top banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(FilaNavy)
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(FilaRed, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Psychology, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp))
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "FILA WORLD STYLIST AI",
                        color = Color.White,
                        fontWeight = FontWeight.Black,
                        fontSize = 14.sp,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "Powered by Gemini 3.5 Flash",
                        color = Color.White.copy(alpha = 0.6f),
                        fontSize = 10.sp
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                IconButton(onClick = { viewModel.clearChat() }) {
                    Icon(Icons.Default.Delete, contentDescription = "Clear Chat", tint = Color.White.copy(alpha = 0.5f))
                }
            }
        }

        // Chat message viewport
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            if (messages.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ChatBubbleOutline,
                        contentDescription = null,
                        tint = SlateGray.copy(alpha = 0.5f),
                        modifier = Modifier.size(56.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = Localization.get("assistant_welcome", lang),
                        color = SlateGray,
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center,
                        lineHeight = 18.sp
                    )
                }
            } else {
                val listScrollState = rememberScrollState()
                LaunchedEffect(messages.size) {
                    listScrollState.animateScrollTo(listScrollState.maxValue)
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(listScrollState),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    messages.forEach { msg ->
                        ChatBubble(message = msg)
                    }

                    if (viewModel.assistantLoading) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(16.dp), color = FilaRed, strokeWidth = 2.dp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "FILA Stylist is typing...", color = SlateGray, fontSize = 11.sp)
                        }
                    }
                }
            }
        }

        // Automated quick suggestions buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 12.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val suggestions = when (lang) {
                "KO" -> listOf("신발 추천해줘", "서울 길거리 패션", "테니스 코디 세트")
                "IT" -> listOf("Consiglia scarpe", "Stile strada Seoul", "Outfit tennis")
                else -> listOf("Recommend shoes", "Seoul street style", "Tennis outfit set")
            }

            suggestions.forEach { suggestion ->
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(LightGray)
                        .clickable {
                            inputQuery = suggestion
                            viewModel.askAssistant(suggestion)
                            inputQuery = ""
                        }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(text = suggestion, color = FilaNavy, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        // Message input dock
        Surface(
            modifier = Modifier.fillMaxWidth(),
            tonalElevation = 8.dp,
            color = MaterialTheme.colorScheme.surface
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = inputQuery,
                    onValueChange = { inputQuery = it },
                    placeholder = { Text(Localization.get("type_message", lang)) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = KeyboardActions(onSend = {
                        if (inputQuery.isNotBlank()) {
                            viewModel.askAssistant(inputQuery)
                            inputQuery = ""
                        }
                    }),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("assistant_text_input")
                )

                IconButton(
                    onClick = {
                        if (inputQuery.isNotBlank()) {
                            viewModel.askAssistant(inputQuery)
                            inputQuery = ""
                        }
                    },
                    modifier = Modifier
                        .background(FilaRed, CircleShape)
                        .testTag("assistant_send_button")
                ) {
                    Icon(Icons.Default.Send, contentDescription = "Send", tint = Color.White)
                }
            }
        }
    }
}

@Composable
fun ChatBubble(message: ChatMessage) {
    val isUser = message.isUser
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = if (isUser) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.82f)
                .clip(
                    RoundedCornerShape(
                        topStart = 12.dp,
                        topEnd = 12.dp,
                        bottomStart = if (isUser) 12.dp else 2.dp,
                        bottomEnd = if (isUser) 2.dp else 12.dp
                    )
                )
                .background(if (isUser) FilaNavy else LightGray)
                .padding(12.dp)
        ) {
            Column {
                Text(
                    text = if (isUser) "YOU" else "FILA ASSISTANT",
                    fontWeight = FontWeight.Black,
                    fontSize = 8.sp,
                    color = if (isUser) FilaRed else FilaNavy,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = message.text,
                    color = if (isUser) Color.White else FilaNavy,
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )
            }
        }
    }
}


// --- 8. STORE LOCATOR SCREEN ---
@Composable
fun StoreLocatorScreen(viewModel: FilaViewModel, lang: String) {
    var selectedCity by remember { mutableStateOf("Seoul") }

    val storesMap = mapOf(
        "Seoul" to Triple("Seoul Hongdae Flagship", "Mapo-gu, Seoul. 10:00 - 22:00", "Seoul exclusive tech windbreakers"),
        "Milan" to Triple("Milan Corso Buenos Aires", "Milan, Italy. 10:00 - 20:00", "Biella tennis archive polo collections"),
        "New York" to Triple("NYC SoHo Flagship Store", "Broadway, NY. 11:00 - 21:00", "New York streetwear collaborative drops"),
        "Tokyo" to Triple("Shibuya Tokyo Hub", "Shibuya-ku, Tokyo. 11:00 - 21:00", "Tokyo custom trail-runner drops"),
        "Paris" to Triple("Paris Le Marais Concept", "Rue de Rivoli, Paris. 10:00 - 19:00", "High fashion accessories drops")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Text(
            text = "🗺️ " + Localization.get("store_finder", lang).uppercase(),
            fontWeight = FontWeight.Black,
            fontSize = 20.sp,
            color = FilaNavy
        )
        Text(
            text = Localization.get("nearby_flagships", lang),
            fontSize = 12.sp,
            color = SlateGray
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Simulated high-fidelity map card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(IceBlue)
                .border(1.dp, FilaNavy.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
        ) {
            // Draw schematic map grids using Custom Canvas
            Canvas(modifier = Modifier.fillMaxSize()) {
                val gridColor = FilaNavy.copy(alpha = 0.08f)
                val lineSpacing = 40.dp.toPx()
                var x = 0f
                while (x < size.width) {
                    drawLine(gridColor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1.dp.toPx())
                    x += lineSpacing
                }
                var y = 0f
                while (y < size.height) {
                    drawLine(gridColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1.dp.toPx())
                    y += lineSpacing
                }

                // Draw map routes
                val routePath = Path().apply {
                    moveTo(100f, 150f)
                    lineTo(size.width * 0.4f, size.height * 0.3f)
                    lineTo(size.width * 0.7f, size.height * 0.7f)
                    lineTo(size.width - 100f, 200f)
                }
                drawPath(routePath, color = FilaRed.copy(alpha = 0.3f), style = Stroke(width = 4.dp.toPx()))

                // Draw simulated locator pins
                drawCircle(color = FilaRed, radius = 8.dp.toPx(), center = Offset(size.width * 0.4f, size.height * 0.3f))
                drawCircle(color = Color.White, radius = 4.dp.toPx(), center = Offset(size.width * 0.4f, size.height * 0.3f))

                drawCircle(color = FilaNavy, radius = 6.dp.toPx(), center = Offset(150f, 300f))
                drawCircle(color = FilaNavy, radius = 6.dp.toPx(), center = Offset(size.width - 200f, 250f))
            }

            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .background(FilaNavy, RoundedCornerShape(4.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(text = "FILA WORLD MAP", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Cities selector row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            storesMap.keys.forEach { city ->
                val active = selectedCity == city
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (active) FilaNavy else LightGray)
                        .clickable { selectedCity = city }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(text = city, color = if (active) Color.White else FilaNavy, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Specific Flagship Location Info card
        val selectedInfo = storesMap[selectedCity]
        if (selectedInfo != null) {
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, LightGray)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = selectedCity.uppercase() + " FLAGSHIP", color = FilaRed, fontWeight = FontWeight.ExtraBold, fontSize = 10.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = selectedInfo.first, fontWeight = FontWeight.Black, fontSize = 18.sp, color = FilaNavy)
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.AccessTime, contentDescription = null, tint = SlateGray, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = selectedInfo.second, color = SlateGray, fontSize = 12.sp)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = LightGray)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = "🎁 EXCLUSIVE REGIONAL DROP:", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                    Text(text = selectedInfo.third, color = SlateGray, fontSize = 12.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}


// --- 9. CHECKOUT AND CART EXPERIENCES ---
@Composable
fun CheckoutScreen(viewModel: FilaViewModel, lang: String) {
    val cart by viewModel.cartItems.collectAsStateWithLifecycle()
    val scrollState = rememberScrollState()

    val subtotal = cart.sumOf { it.productPrice * it.quantity }
    val tax = subtotal * 0.08
    val shipping = if (subtotal > 150) 0.0 else 15.0
    val total = subtotal + tax + shipping

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Text(
            text = "🛒 " + Localization.get("cart", lang).uppercase() + " & " + Localization.get("checkout", lang).uppercase(),
            fontWeight = FontWeight.Black,
            fontSize = 20.sp,
            color = FilaNavy
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (cart.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = SlateGray, modifier = Modifier.size(48.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Your cart is empty.", color = SlateGray, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = { viewModel.navigateTo("SHOP") },
                        colors = ButtonDefaults.buttonColors(containerColor = FilaNavy)
                    ) {
                        Text("SHOP DROPS", color = Color.White)
                    }
                }
            }
        } else {
            // Cart items List
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                cart.forEach { item ->
                    Card(
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, LightGray)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .background(IceBlue, RoundedCornerShape(4.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.ShoppingBag, contentDescription = null, tint = FilaNavy)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = item.productName, fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 1)
                                Text(text = "Size: ${item.size} | Color: ${item.color}", color = SlateGray, fontSize = 11.sp)
                                Text(text = "$${item.productPrice} USD", color = FilaRed, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                            Spacer(modifier = Modifier.width(12.dp))

                            // Quantity selectors (+ / -)
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                IconButton(
                                    onClick = { viewModel.updateCartQuantity(item.id, item.quantity - 1) },
                                    modifier = Modifier.size(24.dp)
                                ) {
                                    Icon(Icons.Default.Remove, contentDescription = "Decrease", modifier = Modifier.size(16.dp))
                                }
                                Text(text = item.quantity.toString(), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                IconButton(
                                    onClick = { viewModel.updateCartQuantity(item.id, item.quantity + 1) },
                                    modifier = Modifier.size(24.dp)
                                ) {
                                    Icon(Icons.Default.Add, contentDescription = "Increase", modifier = Modifier.size(16.dp))
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Order summaries
            Text(text = Localization.get("order_summary", lang), fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Card(
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, LightGray)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Subtotal", color = SlateGray, fontSize = 12.sp)
                        Text("$${"%.2f".format(subtotal)} USD", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Tax (8%)", color = SlateGray, fontSize = 12.sp)
                        Text("$${"%.2f".format(tax)} USD", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Shipping", color = SlateGray, fontSize = 12.sp)
                        Text(if (shipping == 0.0) "FREE" else "$${"%.2f".format(shipping)} USD", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    HorizontalDivider(color = LightGray)
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Total Amount", fontWeight = FontWeight.Black, color = FilaNavy, fontSize = 14.sp)
                        Text("$${"%.2f".format(total)} USD", fontWeight = FontWeight.Black, color = FilaRed, fontSize = 16.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Delivery Address Text Field
            Text(text = Localization.get("delivery_address", lang), fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = viewModel.savedAddress,
                onValueChange = { viewModel.savedAddress = it },
                modifier = Modifier.fillMaxWidth().testTag("checkout_address_input")
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Payment choices (Apple Pay / Google Pay / Toss Pay for Korean)
            Text(text = Localization.get("payment_method", lang), fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            listOf("Apple Pay", "Google Pay", "Toss Pay (Korea)", "Credit Card").forEach { method ->
                val active = viewModel.selectedPaymentMethod == method
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.selectedPaymentMethod = method }
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = active,
                        onClick = { viewModel.selectedPaymentMethod = method },
                        colors = RadioButtonDefaults.colors(selectedColor = FilaRed)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = method, fontWeight = if (active) FontWeight.Bold else FontWeight.Normal, fontSize = 13.sp)
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // COMPLETE CHECKOUT BUTTON
            Button(
                onClick = { viewModel.completeCheckout() },
                colors = ButtonDefaults.buttonColors(containerColor = FilaRed),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("checkout_complete_button")
            ) {
                Text(text = Localization.get("complete_order", lang).uppercase(), color = Color.White, fontWeight = FontWeight.Black, fontSize = 14.sp)
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

// --- 9b. CHECKOUT SUCCESS SPLASH SCREEN ---
@Composable
fun CheckoutSuccessScreen(viewModel: FilaViewModel, lang: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(FilaNavy),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(24.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(FilaRed, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.DoneAll, contentDescription = null, tint = Color.White, modifier = Modifier.size(48.dp))
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = Localization.get("purchase_success", lang),
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = Localization.get("thank_you", lang),
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 13.sp,
                textAlign = TextAlign.Center,
                lineHeight = 18.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Tracking ID: FILA-992384-KRIT",
                color = FilaRed,
                fontFamily = FontFamily.Monospace,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = {
                    viewModel.checkoutSuccess = false
                    viewModel.navigateTo("HOME")
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier.fillMaxWidth().testTag("checkout_success_done")
            ) {
                Text(text = "BACK TO HOME", color = FilaNavy, fontWeight = FontWeight.Bold)
            }
        }
    }
}


// --- 10. ADMIN DASHBOARD SCREEN ---
@Composable
fun AdminDashboardScreen(viewModel: FilaViewModel, lang: String) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Text(
            text = "⚙️ " + Localization.get("admin_dashboard", lang).uppercase(),
            fontWeight = FontWeight.Black,
            fontSize = 20.sp,
            color = FilaNavy
        )
        Text(
            text = "Real-time analytics and inventory control.",
            fontSize = 12.sp,
            color = SlateGray
        )

        Spacer(modifier = Modifier.height(20.dp))

        // High-level analytical counters grid
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            listOf(
                "Sales" to "$12,420",
                "Members" to "2,840",
                "Growth" to "+14.8%"
            ).forEach { (label, value) ->
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, LightGray)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(text = label, color = SlateGray, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = value, color = FilaNavy, fontWeight = FontWeight.Black, fontSize = 16.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Custom canvas line graph representing sales trends
        Text(
            text = "📈 WEEKLY SALES VELOCITY",
            fontWeight = FontWeight.Black,
            fontSize = 12.sp,
            color = FilaNavy,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = FilaNavy),
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        ) {
            Box(modifier = Modifier.padding(20.dp)) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val linePath = Path().apply {
                        moveTo(0f, size.height * 0.8f)
                        lineTo(size.width * 0.2f, size.height * 0.75f)
                        lineTo(size.width * 0.4f, size.height * 0.4f)
                        lineTo(size.width * 0.6f, size.height * 0.5f)
                        lineTo(size.width * 0.8f, size.height * 0.15f)
                        lineTo(size.width, size.height * 0.2f)
                    }

                    // Draw grid axes
                    drawLine(
                        color = Color.White.copy(alpha = 0.15f),
                        start = Offset(0f, size.height),
                        end = Offset(size.width, size.height),
                        strokeWidth = 2.dp.toPx()
                    )

                    // Draw line trend
                    drawPath(
                        path = linePath,
                        color = FilaRed,
                        style = Stroke(width = 3.dp.toPx())
                    )

                    // Draw nodes
                    val nodes = listOf(
                        Offset(0f, size.height * 0.8f),
                        Offset(size.width * 0.2f, size.height * 0.75f),
                        Offset(size.width * 0.4f, size.height * 0.4f),
                        Offset(size.width * 0.6f, size.height * 0.5f),
                        Offset(size.width * 0.8f, size.height * 0.15f),
                        Offset(size.width, size.height * 0.2f)
                    )
                    nodes.forEach { node ->
                        drawCircle(color = Color.White, radius = 4.dp.toPx(), center = node)
                        drawCircle(color = FilaRed, radius = 2.dp.toPx(), center = node)
                    }
                }

                // Chart labels
                Text(
                    text = "Mon",
                    color = Color.White.copy(alpha = 0.5f),
                    fontSize = 8.sp,
                    modifier = Modifier.align(Alignment.BottomStart)
                )
                Text(
                    text = "Sun",
                    color = Color.White.copy(alpha = 0.5f),
                    fontSize = 8.sp,
                    modifier = Modifier.align(Alignment.BottomEnd)
                )
                Text(
                    text = "$12.4K PEAK SALES",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp,
                    modifier = Modifier.align(Alignment.TopCenter)
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Inventory Stock levels list
        Text(
            text = "📦 DROPS INVENTORY LEVELS",
            fontWeight = FontWeight.Black,
            fontSize = 12.sp,
            color = FilaNavy,
            letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        listOf(
            "Disruptor II Premium Luxe" to "28 units in stock (REPLENISH)",
            "Seoul Street Tech Jacket" to "4 units in stock (LOW STOCK)",
            "Milano Heritage Tennis Polo" to "142 units in stock (OPTIMAL)",
            "Carbon Veloce Pro-1" to "9 units in stock (HIGH VELOCITY)"
        ).forEach { (prodName, status) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = prodName, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text(
                        text = status,
                        fontSize = 11.sp,
                        color = if (status.contains("LOW")) FilaRed else SlateGray,
                        fontWeight = if (status.contains("LOW")) FontWeight.Bold else FontWeight.Normal
                    )
                }

                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(
                            if (status.contains("LOW")) FilaRed
                            else if (status.contains("REPLENISH")) GoldAccent
                            else Color.Green
                        )
                )
            }
            HorizontalDivider(color = LightGray)
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}
