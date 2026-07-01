package com.example.ifsclookup

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ifsclookup.ui.IfscLookupApp
import com.example.ifsclookup.ui.IfscLookupViewModel
import com.example.ifsclookup.ui.IfscLookupViewModelFactory
import com.example.ifsclookup.ui.theme.IfscLookupTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repository = (application as IfscLookupApplication).repository

        setContent {
            IfscLookupTheme {
                val viewModel: IfscLookupViewModel = viewModel(
                    factory = IfscLookupViewModelFactory(repository)
                )
                IfscLookupApp(viewModel = viewModel)
            }
        }
    }
}
