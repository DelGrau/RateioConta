package br.edu.utfpr.delgrau.rateioconta.data.local

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver
import br.edu.utfpr.delgrau.rateioconta.data.local.dao.DespesaDao
import br.edu.utfpr.delgrau.rateioconta.data.local.dao.EventoDao
import br.edu.utfpr.delgrau.rateioconta.data.local.dao.EventoPessoaDao
import br.edu.utfpr.delgrau.rateioconta.data.local.dao.PessoaDao
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.Despesa
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.Evento
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.EventoPessoa
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.Pessoa
import kotlinx.coroutines.Dispatchers

@Database(
    entities = [
        Pessoa::class,
        Evento::class,
        EventoPessoa::class,
        Despesa::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun pessoaDao(): PessoaDao
    abstract fun eventoDao(): EventoDao
    abstract fun eventoPessoaDao(): EventoPessoaDao
    abstract fun despesaDao(): DespesaDao

    companion object {
        private const val DATABASE_NAME = "rateio_conta.db"

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder<AppDatabase>(
                    context = context.applicationContext,
                    name = DATABASE_NAME
                )
                    .setDriver(AndroidSQLiteDriver())
                    .setQueryCoroutineContext(Dispatchers.IO)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
