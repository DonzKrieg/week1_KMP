package org.chevalierlabsas.kashier.home.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.chevalierlabsas.kashier.home.presentation.components.SaveButton
import org.chevalierlabsas.kashier.home.presentation.components.SearchBar
import org.chevalierlabsas.kashier.home.presentation.components.SelectedItemChip
import org.chevalierlabsas.kashier.home.presentation.components.ProductListItem
import org.chevalierlabsas.kashier.home.presentation.components.SectionDivider
import org.chevalierlabsas.kashier.home.domain.Item
import org.jetbrains.compose.ui.tooling.preview.Preview
import androidx.compose.material3.ExperimentalMaterial3Api

val dummyItems = listOf(
    Item(1, 1, "Telur 0.5 KG", 12000.0),
    Item(2, 1, "Jeruk Mandarin 1 KG", 30000.0),
    Item(3, 1, "Alpukat 250 GR", 50000.0),
    Item(4, 1, "Teh Celup 25 PCS", 15500.0),
    Item(5, 1, "Kepiting Laut 2 KG", 120000.0)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Kashier", fontWeight = FontWeight.Bold) }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Total Harga",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Rp. 250.000.000.000,00", // Hardcode dulu sesuai mockup
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            item {
                SaveButton(
                    modifier = Modifier.fillMaxWidth(),
                    onSave = {}
                )
            }

            item {
                Text(
                    text = "Barang terpilih",
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SelectedItemChip(text = "Telur 0.5 KG", onRemove = {})
                        SelectedItemChip(text = "Jeruk Mandarin 1 KG", onRemove = {})
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SelectedItemChip(text = "Alpukat 250 GR", onRemove = {})
                        SelectedItemChip(text = "Teh Celup 25 PCS", onRemove = {})
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SelectedItemChip(text = "Kepiting Laut 2 KG", onRemove = {})
                    }
                }
            }

            item {
                SectionDivider(
                    text = "Semua barang",
                    onToggle = {}
                )
            }

            item {
                SearchBar(
                    modifier = Modifier.fillMaxWidth()
                )
            }

            items(dummyItems) { item ->
                ProductListItem(
                    name = item.name,
                    price = item.price,
                    onAdd = {},
                    onEdit = {}
                )
            }

            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    MaterialTheme {
        HomeScreen()
    }
}