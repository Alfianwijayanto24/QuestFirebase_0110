package com.example.firebasekotlin.REPOSITORI

import android.app.Application
import com.example.myfirebase.repositori.FirebaseRepositorySiswa
import com.example.myfirebase.repositori.RepositorySiswa

interface ContainerApp {
    val repositorySiswa: RepositorySiswa
}

class DefaultContainerApp : ContainerApp {
    override val repositorySiswa: RepositorySiswa by lazy {
        FirebaseRepositorySiswa()
    }
}

class AplikasiDataSiswa : Application() {
    lateinit var container: ContainerApp
    override fun onCreate() {
        super.onCreate()
        this.container = DefaultContainerApp()
    }
}
