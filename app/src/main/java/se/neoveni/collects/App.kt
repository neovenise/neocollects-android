package se.neoveni.collects

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CropFree
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

/** Bottom bar tabs. Each tab is also its own Navigation 3 key. */
@Serializable
enum class Tab(@param:StringRes val label: Int, @param:StringRes val title: Int, val icon: ImageVector) : NavKey {
    Collection(R.string.tab_collection, R.string.title_collection, Icons.Filled.Style),
    Catalogue(R.string.tab_catalogue, R.string.tab_catalogue, Icons.AutoMirrored.Filled.LibraryBooks),
    Scanner(R.string.tab_scanner, R.string.tab_scanner, Icons.Filled.CropFree),
    Search(R.string.tab_search, R.string.tab_search, Icons.Filled.Search),
}

@Serializable
data object Profile : NavKey

@Composable
fun App() {
    // Navigation 3: the back stack is a list we own; the screen shown is the last key.
    val backStack = rememberNavBackStack(Tab.Collection)
    val current = backStack.last()

    Scaffold(
        contentWindowInsets = WindowInsets(0), // each screen's own Scaffold handles the insets
        bottomBar = {
            if (current is Tab) {
                NavigationBar {
                    Tab.entries.forEach { tab ->
                        NavigationBarItem(
                            selected = current == tab,
                            onClick = {
                                // Collection stays at the root, so back from any tab returns to it.
                                backStack.removeAll { it != Tab.Collection }
                                if (tab != Tab.Collection) backStack.add(tab)
                            },
                            icon = { Icon(tab.icon, contentDescription = null) },
                            label = { Text(stringResource(tab.label)) },
                        )
                    }
                }
            }
        },
    ) { padding ->
        NavDisplay(
            backStack = backStack,
            modifier = Modifier.padding(padding).consumeWindowInsets(padding),
            entryProvider = entryProvider {
                entry<Tab> { tab -> TabScreen(tab, onProfileClick = { backStack.add(Profile) }) }
                entry<Profile> { ProfileScreen(onBack = { backStack.removeLastOrNull() }) }
            },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TabScreen(tab: Tab, onProfileClick: () -> Unit) {
    // The large title collapses into a small top bar when the content scrolls.
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            LargeTopAppBar(
                title = { Text(stringResource(tab.title)) },
                actions = {
                    IconButton(onClick = onProfileClick) {
                        Icon(Icons.Filled.AccountCircle, contentDescription = stringResource(R.string.title_profile))
                    }
                },
                scrollBehavior = scrollBehavior,
            )
        },
    ) { padding ->
        when (tab) {
            Tab.Collection -> CollectionGrid(padding)
            else -> Text(stringResource(R.string.coming_soon), Modifier.padding(padding).padding(horizontal = 16.dp))
        }
    }
}

/** Number of placeholder cards shown until the collection is stored for real. */
private const val PLACEHOLDER_CARD_COUNT = 12

/** Grid of card-shaped placeholders, in the real card ratio (63 × 88 mm). */
@Composable
private fun CollectionGrid(padding: PaddingValues) {
    val cardCount = PLACEHOLDER_CARD_COUNT

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 104.dp),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = padding.calculateTopPadding(),
            bottom = padding.calculateBottomPadding() + 16.dp,
        ),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Text(pluralStringResource(R.plurals.card_count, cardCount, cardCount))
        }
        items(cardCount) { index ->
            Card(Modifier.aspectRatio(63f / 88f)) {
                Column(
                    Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Icon(Icons.Filled.Style, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(
                        "#${index + 1}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ProfileScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.title_profile)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.back))
                    }
                },
            )
        },
    ) { padding ->
        Text(stringResource(R.string.coming_soon), Modifier.padding(padding).padding(horizontal = 16.dp))
    }
}
