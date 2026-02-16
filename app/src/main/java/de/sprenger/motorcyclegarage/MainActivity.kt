package de.sprenger.motorcyclegarage

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import de.sprenger.motorcyclegarage.data.database.MotorcycleDatabase
import de.sprenger.motorcyclegarage.data.repository.MotorcycleRepository
import de.sprenger.motorcyclegarage.data.viewmodel.MotorcycleViewModel
import de.sprenger.motorcyclegarage.data.viewmodel.ViewModelFactory
import de.sprenger.motorcyclegarage.ui.components.MainScreen
import de.sprenger.motorcyclegarage.ui.theme.MotorcycleGarageTheme

class MainActivity : ComponentActivity() {
    private lateinit var motorcycleViewModel: MotorcycleViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = Room.databaseBuilder(
            applicationContext,
            MotorcycleDatabase::class.java, "motorcycle_database"
        ).build()

        val repository = MotorcycleRepository(database.motorcycleDao())
        motorcycleViewModel = ViewModelProvider(
            this,
            ViewModelFactory(repository)
        )[MotorcycleViewModel::class.java]

        enableEdgeToEdge()
        setContent {
            MotorcycleGarageTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen(viewModel = motorcycleViewModel)
                }
            }
        }
    }

}