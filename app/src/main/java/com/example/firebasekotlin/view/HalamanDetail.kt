package com.example.firebasekotlin.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.firebasekotlin.modeldata.Siswa
import com.example.firebasekotlin.view.route.DestinasiDetail
import com.example.firebasekotlin.viewmodel.DetailViewModel
import com.example.firebasekotlin.viewmodel.PenyediaViewModel
import com.example.firebasekotlin.viewmodel.StatusUIDetail
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailSiswaScreen(
    navigateToEditItem: (Long) -> Unit,
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    val uiState = viewModel.statusUIDetail

    Scaffold(
        topBar = {
            SiswaTopAppBar(
                title = stringResource(DestinasiDetail.titleRes),
                canNavigateBack = true,
                navigateUp = navigateBack
            )
        },
        floatingActionButton = {
            if (uiState is StatusUIDetail.Success && uiState.satusiswa != null) {
                FloatingActionButton(
                    onClick = { navigateToEditItem(uiState.satusiswa.id) },
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.padding(dimensionResource(id = /* TODO: R.dimen.padding_large */ android.R.dimen.app_icon_size))
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = /* TODO: stringResource edit */ "Edit"
                    )
                }
            }
        },
        modifier = modifier
    ) { innerPadding ->
        BodyDetailDataSiswa(
            statusUIDetail = uiState,
            onDelete = {
                coroutineScope.launch {
                    viewModel.hapusSatuSiswa()
                    navigateBack()
                }
            },
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        )
    }
}

@Composable
private fun BodyDetailDataSiswa(
    statusUIDetail: StatusUIDetail,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    var deleteConfirmationRequired by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = modifier.padding(dimensionResource(id = /* TODO: padding_medium */ android.R.dimen.app_icon_size)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(id = /* TODO: padding_medium */ android.R.dimen.app_icon_size))
    ) {
        when (statusUIDetail) {
            is StatusUIDetail.Loading -> Text(text = "Memuat...")
            is StatusUIDetail.Error -> Text(text = "Gagal memuat data")
            is StatusUIDetail.Success -> {
                statusUIDetail.satusiswa?.let { siswa ->
                    DetailDataSiswa(
                        siswa = siswa,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        OutlinedButton(
            onClick = { deleteConfirmationRequired = true },
            shape = MaterialTheme.shapes.small,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(/* TODO: R.string.delete */ "Hapus")
        }

        if (deleteConfirmationRequired) {
            KonfirmasiHapusDialog(
                onDeleteConfirm = {
                    deleteConfirmationRequired = false
                    onDelete()
                },
                onDeleteCancel = { deleteConfirmationRequired = false }
            )
        }
    }
}

@Composable
fun DetailDataSiswa(
    siswa: Siswa,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(id = /* TODO: padding_medium */ android.R.dimen.app_icon_size)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(id = /* TODO: padding_medium */ android.R.dimen.app_icon_size))
        ) {
            BarisDetailData(labelResID = /* TODO: R.string.nama */ "Nama", itemDetail = siswa.nama)
            BarisDetailData(labelResID = /* TODO: R.string.alamat */ "Alamat", itemDetail = siswa.alamat)
            BarisDetailData(labelResID = /* TODO: R.string.telpon */ "Telpon", itemDetail = siswa.telpon)
        }
    }
}

@Composable
private fun BarisDetailData(
    labelResID: String,
    itemDetail: String,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier.fillMaxWidth()) {
        Text(text = labelResID)
        Spacer(modifier = Modifier.weight(1f))
        Text(text = itemDetail, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun KonfirmasiHapusDialog(
    onDeleteConfirm: () -> Unit,
    onDeleteCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    AlertDialog(
        onDismissRequest = { /* TODO */ },
        title = { Text("Perhatian") },
        text = { Text("Apakah anda yakin ingin menghapus data?") },
        modifier = modifier,
        dismissButton = {
            TextButton(onClick = onDeleteCancel) {
                Text("Tidak")
            }
        },
        confirmButton = {
            TextButton(onClick = onDeleteConfirm) {
                Text("Ya")
            }
        }
    )
}
