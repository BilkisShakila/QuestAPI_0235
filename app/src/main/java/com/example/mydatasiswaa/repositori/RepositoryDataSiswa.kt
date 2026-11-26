package com.example.mydatasiswaa.repositori

import com.example.mydatasiswaa.apiservice.ServiceApiSiswa
import com.example.mydatasiswaa.modeldata.DataSiswa

interface RepositoryDataSiswa {
    suspend fun getDataSiswa(): List<DataSiswa>
    suspend fun postDataSiswa(dataSiswa: DataSiswa): retrofit2.Response<Void>
}

