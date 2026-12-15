package br.edu.utfpr.delgrau.rateioconta

import android.app.Application
import br.edu.utfpr.delgrau.rateioconta.data.local.AppDatabase
import br.edu.utfpr.delgrau.rateioconta.data.repository.RateioRepository

class RateioContaApplication : Application() {

    val database: AppDatabase by lazy {
        AppDatabase.getInstance(this)
    }

    val repository: RateioRepository by lazy {
        RateioRepository(database)
    }
}
