package com.elara.luxury.ui.categories

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.elara.luxury.ui.navigation.ElaraBottomNavigation
import com.elara.luxury.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(
    navController: NavController,
    onBack: () -> Unit,
    onProductClick: (Int) -> Unit,
    viewModel: CategoriesViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        containerColor = CreamLight,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Categories",
                        style = MaterialTheme.typography.headlineMedium,
                        color = CharcoalBlack
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = CharcoalBlack
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CreamLight)
            )
        },
        bottomBar = { ElaraBottomNavigation(navController) }
    ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 12.dp)
        ) {
            items(uiState.categories) { category ->
                CategoryCard(
                    name = category.name,
                    icon = getCategoryIcon(category.name),
                    onClick = { }
                )
            }
        }
    }
}

fun getCategoryIcon(name: String): ImageVector {
    return when (name) {
        "Bags" -> Icons.Outlined.ShoppingBag
        "Shoes" -> Icons.Outlined.Checkroom
        "Apparel" -> Icons.Outlined.Checkroom
        "Watches" -> Icons.Outlined.Watch
        "Jewelry" -> Icons.Outlined.Diamond
        "Accessories" -> Icons.Outlined.Category
        else -> Icons.Outlined.Category
    }
}

@Composable
fun CategoryCard(
    name: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            // Background image placeholder
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(CreamLight),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Gold.copy(alpha = 0.3f),
                    modifier = Modifier.size(64.dp)
                )
            }

            // Label at bottom
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .background(White.copy(alpha = 0.9f))
                    .padding(12.dp)
            ) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleMedium,
                    color = CharcoalBlack,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
