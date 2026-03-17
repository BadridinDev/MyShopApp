package com.elara.luxury.ui.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
fun ProfileScreen(
    navController: NavController,
    onBack: () -> Unit,
    onOrderHistory: () -> Unit,
    onSettings: () -> Unit,
    onLogout: () -> Unit,
    onWishlistClick: () -> Unit,
    onPlaceOrder: () -> Unit,
    viewModel: ProfileViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        containerColor = CreamLight,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Profile",
                        style = MaterialTheme.typography.headlineMedium,
                        color = CharcoalBlack
                    )
                },
                actions = {
                    Icon(
                        imageVector = Icons.Outlined.Edit,
                        contentDescription = "Edit",
                        tint = CharcoalBlack,
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .clickable { }
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CreamLight)
            )
        },
        bottomBar = { ElaraBottomNavigation(navController) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            // Avatar section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(GoldLight),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = uiState.avatarInitials,
                        style = MaterialTheme.typography.headlineMedium,
                        color = White,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = uiState.name,
                    style = MaterialTheme.typography.headlineSmall,
                    color = CharcoalBlack,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = uiState.handle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MediumGray
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Menu items
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                ProfileMenuItem(
                    icon = Icons.Outlined.ShoppingBag,
                    label = "Orders",
                    onClick = onOrderHistory
                )
                ProfileMenuItem(
                    icon = Icons.Outlined.LocationOn,
                    label = "Address",
                    onClick = {}
                )
                ProfileMenuItem(
                    icon = Icons.Outlined.CreditCard,
                    label = "Payments",
                    onClick = onPlaceOrder
                )
                ProfileMenuItem(
                    icon = Icons.Outlined.FavoriteBorder,
                    label = "Wishlist",
                    onClick = onWishlistClick
                )
                ProfileMenuItem(
                    icon = Icons.Outlined.Settings,
                    label = "Settings",
                    onClick = onSettings
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Divider(
                modifier = Modifier.padding(horizontal = 20.dp),
                color = BorderGray
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Logout
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onLogout() }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Logout,
                    contentDescription = "Logout",
                    tint = ErrorRed,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = "Logout",
                    style = MaterialTheme.typography.bodyLarge,
                    color = ErrorRed,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun ProfileMenuItem(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(White)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = MediumGray,
                modifier = Modifier.size(22.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
                color = CharcoalBlack,
                fontWeight = FontWeight.Medium
            )
        }
        Icon(
            imageVector = Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = LightGray,
            modifier = Modifier.size(20.dp)
        )
    }
    Spacer(modifier = Modifier.height(2.dp))
}
