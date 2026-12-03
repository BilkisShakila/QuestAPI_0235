package com.example.mydatasiswaa.viewmodel.provider

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mydatasiswaa.repositori.AplikasiDataSiswa
import com.example.mydatasiswaa.viewmodel.DetailViewModel
import com.example.mydatasiswaa.viewmodel.EditViewModel
import com.example.mydatasiswaa.viewmodel.EntryViewModel
import com.example.mydatasiswaa.viewmodel.HomeViewModel

fun CreationExtras.aplikasiDataSiswa(): AplikasiDataSiswa = (
        this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiDataSiswa
        )

