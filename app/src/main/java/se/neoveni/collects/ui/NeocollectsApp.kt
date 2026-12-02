package se.neoveni.collects.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import se.neoveni.collects.R
import se.neoveni.collects.ui.navigation.CatalogueRoute
import se.neoveni.collects.ui.navigation.CollectionRoute
import se.neoveni.collects.ui.navigation.START_ROUTE
import se.neoveni.collects.ui.navigation.ScannerRoute
import se.neoveni.collects.ui.navigation.SearchRoute
import se.neoveni.collects.ui.navigation.TOP_LEVEL_DESTINATIONS
import se.neoveni.collects.ui.search.SearchScreen
import se.neoveni.collects.ui.theme.NeocollectsTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NeocollectsApp() {
    val backStack = rememberNavBackStack(START_ROUTE)
    val current = backStack.last()
    val currentDestination = TOP_LEVEL_DESTINATIONS.first { it.route == current }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(currentDestination.label) },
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
            NavigationBar {
                TOP_LEVEL_DESTINATIONS.forEach { destination ->
                    val isSelected = destination.route == current
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { backStack.navigateToTopLevel(destination.route) },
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
        },
    ) { innerPadding ->
        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            modifier = Modifier.padding(innerPadding),
            entryProvider = entryProvider {
                entry<CollectionRoute> { PlaceholderScreen("Collection") }
                entry<CatalogueRoute> { PlaceholderScreen("Catalogue") }
                entry<ScannerRoute> { PlaceholderScreen("Scanner") }
                entry<SearchRoute> { SearchScreen() }
            },
        )
    }
}

/**
 * Change d'onglet : l'onglet de départ reste en bas de la pile, donc « retour »
 * depuis un autre onglet ramène à Collection, puis quitte l'app.
 */
private fun NavBackStack<NavKey>.navigateToTopLevel(route: NavKey) {
    if (last() == route) return
    while (size > 1) removeAt(lastIndex)
    if (route != START_ROUTE) add(route)
}

@Composable
private fun PlaceholderScreen(label: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun NeocollectsAppPreview() {
    NeocollectsTheme(dynamicColor = false) {
        NeocollectsApp()
    }
}
