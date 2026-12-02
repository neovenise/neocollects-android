package se.neoveni.collects.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.automirrored.outlined.LibraryBooks
import androidx.compose.material.icons.filled.CropFree
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.CropFree
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.Search
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

// Clés de navigation : sérialisables pour que la pile survive à la rotation et à la mort du process.
@Serializable data object CollectionRoute : NavKey
@Serializable data object CatalogueRoute : NavKey
@Serializable data object ScannerRoute : NavKey
@Serializable data object SearchRoute : NavKey

/** Un onglet de la barre de navigation du bas. */
data class TopLevelDestination(
    val route: NavKey,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
)

val TOP_LEVEL_DESTINATIONS = listOf(
    TopLevelDestination(CollectionRoute, "Collection", Icons.Filled.Layers, Icons.Outlined.Layers),
    TopLevelDestination(
        CatalogueRoute,
        "Catalogue",
        Icons.AutoMirrored.Filled.LibraryBooks,
        Icons.AutoMirrored.Outlined.LibraryBooks,
    ),
    TopLevelDestination(ScannerRoute, "Scanner", Icons.Filled.CropFree, Icons.Outlined.CropFree),
    TopLevelDestination(SearchRoute, "Recherche", Icons.Filled.Search, Icons.Outlined.Search),
)

/** Onglet de départ : il reste toujours en bas de la pile, comme le veut le pattern Android. */
val START_ROUTE: NavKey = CollectionRoute
