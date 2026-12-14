package com.moduxi.monexi.di.module

import android.content.Context
import com.moduxi.monexi.data.local.MonexiDatabase
import com.moduxi.monexi.data.local.dao.AccountDao
import com.moduxi.monexi.data.local.dao.CategoryDao
import com.moduxi.monexi.data.local.dao.CreditCardDao
import com.moduxi.monexi.data.local.dao.PaymentMethodDao
import com.moduxi.monexi.data.local.dao.RecurringTransactionDao
import com.moduxi.monexi.data.local.dao.TransactionDao
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(context: Context): MonexiDatabase =
        MonexiDatabase.getInstance(context)

    @Provides fun provideCategoryDao(db: MonexiDatabase): CategoryDao = db.categoryDao()
    @Provides fun providePaymentMethodDao(db: MonexiDatabase): PaymentMethodDao = db.paymentMethodDao()
    @Provides fun provideTransactionDao(db: MonexiDatabase): TransactionDao = db.transactionDao()
    @Provides fun provideAccountDao(db: MonexiDatabase): AccountDao = db.accountDao()
    @Provides fun provideCreditCardDao(db: MonexiDatabase): CreditCardDao = db.creditCardDao()
    @Provides fun provideRecurringTransactionDao(db: MonexiDatabase): RecurringTransactionDao = db.recurringTransactionDao()
}
