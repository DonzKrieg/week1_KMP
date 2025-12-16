package org.chevalierlabsas.kashier.home.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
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
import kashier.composeapp.generated.resources.Res
import kashier.composeapp.generated.resources.add_item_fab_label
import kashier.composeapp.generated.resources.app_name
import org.chevalierlabsas.kashier.home.DummyDataSource
import org.chevalierlabsas.kashier.home.presentation.components.ItemCard
import org.chevalierlabsas.kashier.home.presentation.components.TotalPriceHeader
import org.jetbrains.compose.resources.stringResource
import kotlin.collections.minusAssign
import kotlin.collections.remove
import androidx.compose.ui.platform.LocalFocusManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {

    val allItems = remember { DummyDataSource().getData() }
    var filteredItems by remember { mutableStateOf(allItems) }
    var searchQuery by remember { mutableStateOf("") }
    var totalPrice by remember { mutableStateOf(0.00) }
    val selectedItems = remember { mutableStateListOf<Item>() }
    var showSelectedItem by remember { mutableStateOf(true) }
    var showAllItem by remember { mutableStateOf(true) }
    val focusManager = LocalFocusManager.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(Res.string.app_name))
                },
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { TODO("Add Item.") },
                containerColor = MaterialTheme.colorScheme.tertiary,
                text = { Text(text = stringResource(Res.string.add_item_fab_label)) },
                icon = { Icon(Icons.Filled.Add, contentDescription = stringResource(Res.string.add_item_fab_label)) }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            contentPadding = paddingValues, // Tambahkan paddingValues kedalam contentPadding.
        ) {
            item {
                TotalPriceHeader(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    totalPrice = totalPrice
                )
            }
            item {
                SaveButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    onSave = { TODO("Save data.") },
                    enabled = selectedItems.isNotEmpty() && totalPrice > 0.00
                )
            }
            item {
                SectionDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    text = "Barang Terpilih",
                    isExpanded = showSelectedItem && selectedItems.isNotEmpty(),
                    onToggle = { isExpanded ->
                        showSelectedItem = isExpanded
                    }
                )
            }
            item {
                AnimatedVisibility(
                    visible = showSelectedItem,
                    enter = expandVertically(),
                    exit = shrinkVertically()
                ) {
                    FlowRow(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        content = {
                            selectedItems.map { item ->
                                SelectedItemChip(
                                    onRemove = {
                                        selectedItems.remove(item)
                                        totalPrice -= item.price
                                    },
                                    item = item,
                                    modifier = Modifier.padding(horizontal = 4.dp)
                                )
                            }
                        }
                    )
                }
            }
            item {
                SectionDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    text = "Semua Barang",
                    isExpanded = showAllItem,
                    onToggle = { isExpanded ->
                        showAllItem = isExpanded
                    }
                )
            }
            item {
                SearchBar(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    query = searchQuery,
                    onQueryChange = { newText ->
                        searchQuery = newText
                        if (newText.isEmpty()) {
                            filteredItems = allItems
                        }
                    },
                    onSearch = {
                        filteredItems = if (searchQuery.isBlank()) {
                            allItems
                        } else {
                            allItems.filter {
                                it.name.contains(searchQuery, ignoreCase = true)
                            }
                        }
                        focusManager.clearFocus()
                    }
                )
            }
            items(DummyDataSource().getData()) { item ->
                AnimatedVisibility(
                    visible = showAllItem,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    ProductListItem(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                        name = item.name,
                        price = item.price,
                        onEdit = {},
                        onAdd = {
                            selectedItems.add(item)
                            totalPrice += item.price
                        }
                    )
                }
            }
        }

    }

}

@Preview
@Composable
fun HomeScreenPreview() {
    HomeScreen()
}