package se.neoveni.collects.ui.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.automirrored.outlined.LibraryBooks
import androidx.compose.material.icons.filled.CropFree
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.CropFree
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import se.neoveni.collects.R
import se.neoveni.collects.ui.search.SearchScreen
import se.neoveni.collects.ui.theme.NeocollectsTheme

enum class Destination(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
) {
    Collection("Collection", Icons.Filled.Layers, Icons.Outlined.Layers),
    Catalogue(
        "Catalogue",
        Icons.AutoMirrored.Filled.LibraryBooks,
        Icons.AutoMirrored.Outlined.LibraryBooks,
    ),
    Scanner("Scanner", Icons.Filled.CropFree, Icons.Outlined.CropFree),
    Search("Recherche", Icons.Filled.Search, Icons.Outlined.Search),
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    var current by rememberSaveable { mutableStateOf(Destination.Collection) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(current.label) },
                actions = {
                    IconButton(onClick = { /* TODO: ouvrir le compte */ }) {
                        Icon(
                            painter = painterResource(R.drawable.account_circle_24),
                            contentDescription = "Compte",
                            modifier = Modifier.size(32.dp),
                        )
                    }
                },
            )
        },
        bottomBar = {
            BottomNavBar(selected = current, onSelect = { current = it })
        },
    ) { innerPadding ->
        val contentModifier = Modifier.padding(innerPadding)
        when (current) {
            Destination.Search -> SearchScreen(contentModifier)
            else -> Box(
                modifier = contentModifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = current.label,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun BottomNavBar(
    selected: Destination,
    onSelect: (Destination) -> Unit,
) {
    NavigationBar {
        Destination.entries.forEach { destination ->
            val isSelected = destination == selected
            NavigationBarItem(
                selected = isSelected,
                onClick = { onSelect(destination) },
                icon = {
                    Icon(
                        imageVector = if (isSelected) destination.selectedIcon else destination.unselectedIcon,
                        contentDescription = null,
                    )
                },
                label = { Text(destination.label) },
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    NeocollectsTheme(dynamicColor = false) {
        HomeScreen()
    }
}
