package ni.edu.uam.pruebasunitarias

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ni.edu.uam.pruebasunitarias.ui.theme.PruebasUnitariasTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            PruebasUnitariasTheme {

                PantallaCalculadora()

            }
        }
    }
}