package com.miravolabs.notesapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment

@Composable
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
fun LoadingIndicator(){
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        ContainedLoadingIndicator()
    }
}