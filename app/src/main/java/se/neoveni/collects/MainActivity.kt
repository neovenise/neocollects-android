package se.neoveni.collects

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import se.neoveni.collects.ui.NeocollectsApp
import se.neoveni.collects.ui.theme.NeocollectsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NeocollectsTheme {
                NeocollectsApp()
            }
        }
    }
}
