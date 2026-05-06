package com.example.rooyajelassi.ui

import android.widget.Toast
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Sailing
import androidx.compose.material.icons.filled.TravelExplore
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.IconButton
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rooyajelassi.R
import com.example.rooyajelassi.ui.theme.YourAppTheme

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class, ExperimentalMaterial3Api::class)
@Composable
fun CategorySelectionScreen(
    onIslamicSelected: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val activity = LocalActivity.current
    val windowSize = activity?.let { calculateWindowSizeClass(it) }
    val columns = if (windowSize?.widthSizeClass == WindowWidthSizeClass.Expanded) 3 else 2
    val comingSoon = stringResource(R.string.category_coming_soon)

    val categories = listOf(
        CategoryItem(R.string.category_roman, "12", Icons.Filled.AccountBalance) { Toast.makeText(context, comingSoon, Toast.LENGTH_SHORT).show() },
        CategoryItem(R.string.category_islamic, "10", Icons.Filled.History) { onIslamicSelected() },
        CategoryItem(R.string.category_punic, "6", Icons.Filled.Sailing) { Toast.makeText(context, comingSoon, Toast.LENGTH_SHORT).show() },
        CategoryItem(R.string.category_modern, "8", Icons.Filled.TravelExplore) { Toast.makeText(context, comingSoon, Toast.LENGTH_SHORT).show() },
        CategoryItem(R.string.category_natural, "5", Icons.Filled.Public) { Toast.makeText(context, comingSoon, Toast.LENGTH_SHORT).show() },
        CategoryItem(R.string.category_cities, "10", Icons.Filled.LocationCity) { Toast.makeText(context, comingSoon, Toast.LENGTH_SHORT).show() }
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.category_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.AccountBalance, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(columns),
            contentPadding = PaddingValues(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(categories) { item -> CategoryCard(item) }
        }
    }
}

private data class CategoryItem(
    val titleRes: Int,
    val count: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val onClick: () -> Unit
)

@Composable
private fun CategoryCard(item: CategoryItem) {
    Card(onClick = item.onClick) {
        androidx.compose.foundation.layout.Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(imageVector = item.icon, contentDescription = null)
            Text(text = stringResource(item.titleRes), style = MaterialTheme.typography.titleMedium)
            Text(text = stringResource(R.string.category_questions, item.count), style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Preview(showBackground = true, name = "Category")
@Composable
fun CategoryPreview() {
    YourAppTheme {
        CategorySelectionScreen(onIslamicSelected = {}, onBack = {})
    }
}