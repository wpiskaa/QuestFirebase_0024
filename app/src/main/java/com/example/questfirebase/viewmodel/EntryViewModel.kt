package com.example.questfirebase.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.questfirebase.modeldata.DetailSiswa
import com.example.questfirebase.modeldata.UIStateSiswa
import com.example.questfirebase.modeldata.toDataSiswa
import com.example.questfirebase.repositori.RepositorySiswa

class EntryViewModel(private val repositorySiswa: RepositorySiswa) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validasiInput(detailSiswa)
        )
    }

    suspend fun addSiswa() {
        if (validasiInput()) {
            try {
                repositorySiswa.postDataSiswa(uiStateSiswa.detailSiswa.toDataSiswa())
            } catch (e: Exception) {
                Log.e("EntryViewModel", "Gagal addSiswa", e)
            }
        }
    }
}
