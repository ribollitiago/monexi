package com.moduxi.monexi.di.module

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.moduxi.monexi.presentation.auth.login.LoginViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap
import com.moduxi.monexi.presentation.auth.forgotpassword.ForgotPasswordViewModel
import com.moduxi.monexi.presentation.auth.register.RegisterViewModel
import com.moduxi.monexi.presentation.extract.ExtractViewModel
import com.moduxi.monexi.presentation.home.HomeViewModel
import com.moduxi.monexi.presentation.onboarding.OnboardingViewModel
import com.moduxi.monexi.presentation.settings.accounts.archived.ArchivedBankAccountViewModel
import com.moduxi.monexi.presentation.settings.accounts.BankAccountViewModel
import com.moduxi.monexi.presentation.settings.categories.archived.ArchivedCategoriesViewModel
import com.moduxi.monexi.presentation.settings.categories.CategoriesViewModel
import com.moduxi.monexi.presentation.settings.credit.archived.ArchivedCreditCardViewModel
import com.moduxi.monexi.presentation.settings.credit.CreditCardViewModel
import com.moduxi.monexi.presentation.settings.recurring.RecurringTransactionsViewModel
import com.moduxi.monexi.presentation.settings.SettingsViewModel
import com.moduxi.monexi.presentation.settings.accounts.edit.EditBankAccountViewModel
import com.moduxi.monexi.presentation.settings.accounts.statement.BankAccountStatementViewModel
import com.moduxi.monexi.presentation.settings.categories.edit.EditCategoriesViewModel
import com.moduxi.monexi.presentation.settings.credit.bills.CreditCardBillsViewModel
import com.moduxi.monexi.presentation.settings.credit.edit.EditCreditCardViewModel
import com.moduxi.monexi.presentation.transaction.TransactionViewModel
import com.moduxi.monexi.MainViewModel
import com.moduxi.monexi.di.viewmodel.SavedStateViewModelFactory
import com.moduxi.monexi.di.viewmodel.ViewModelFactory
import com.moduxi.monexi.di.viewmodel.ViewModelKey
import com.moduxi.monexi.presentation.settings.report.ReportIssueViewModel

@Module
abstract class ViewModelModule {

    @Binds
    abstract fun bindViewModelFactory(factory: ViewModelFactory): ViewModelProvider.Factory

    @Binds
    @IntoMap
    @ViewModelKey(LoginViewModel::class)
    abstract fun bindLoginViewModel(viewModel: LoginViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ForgotPasswordViewModel::class)
    abstract fun bindForgotPasswordViewModel(viewModel: ForgotPasswordViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(RegisterViewModel::class)
    abstract fun bindRegisterViewModel(viewModel: RegisterViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ExtractViewModel::class)
    abstract fun bindExtractViewModel(viewModel: ExtractViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(HomeViewModel::class)
    abstract fun bindHomeViewModel(viewModel: HomeViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(OnboardingViewModel::class)
    abstract fun bindOnboardingViewModel(viewModel: OnboardingViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ArchivedBankAccountViewModel::class)
    abstract fun bindArchivedBankAccountViewModel(viewModel: ArchivedBankAccountViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(BankAccountViewModel::class)
    abstract fun bindBankAccountViewModel(viewModel: BankAccountViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ArchivedCategoriesViewModel::class)
    abstract fun bindArchivedCategoriesViewModel(viewModel: ArchivedCategoriesViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(CategoriesViewModel::class)
    abstract fun bindCategoriesViewModel(viewModel: CategoriesViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ArchivedCreditCardViewModel::class)
    abstract fun bindArchivedCreditCardViewModel(viewModel: ArchivedCreditCardViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(CreditCardViewModel::class)
    abstract fun bindCreditCardViewModel(viewModel: CreditCardViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(RecurringTransactionsViewModel::class)
    abstract fun bindRecurringTransactionsViewModel(viewModel: RecurringTransactionsViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(SettingsViewModel::class)
    abstract fun bindSettingsViewModel(viewModel: SettingsViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(EditBankAccountViewModel::class)
    abstract fun bindEditBankAccountViewModelFactory(factory: EditBankAccountViewModel.Factory): SavedStateViewModelFactory

    @Binds
    @IntoMap
    @ViewModelKey(BankAccountStatementViewModel::class)
    abstract fun bindBankAccountStatementViewModelFactory(factory: BankAccountStatementViewModel.Factory): SavedStateViewModelFactory

    @Binds
    @IntoMap
    @ViewModelKey(EditCategoriesViewModel::class)
    abstract fun bindEditCategoriesViewModelFactory(factory: EditCategoriesViewModel.Factory): SavedStateViewModelFactory

    @Binds
    @IntoMap
    @ViewModelKey(CreditCardBillsViewModel::class)
    abstract fun bindCreditCardBillsViewModelFactory(factory: CreditCardBillsViewModel.Factory): SavedStateViewModelFactory

    @Binds
    @IntoMap
    @ViewModelKey(EditCreditCardViewModel::class)
    abstract fun bindEditCreditCardViewModelFactory(factory: EditCreditCardViewModel.Factory): SavedStateViewModelFactory

    @Binds
    @IntoMap
    @ViewModelKey(TransactionViewModel::class)
    abstract fun bindTransactionViewModelFactory(factory: TransactionViewModel.Factory): SavedStateViewModelFactory

    @Binds
    @IntoMap
    @ViewModelKey(MainViewModel::class)
    abstract fun bindMainViewModel(viewModel: MainViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ReportIssueViewModel::class)
    abstract fun bindReportIssueViewModel(viewModel: ReportIssueViewModel): ViewModel
}
