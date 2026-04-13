package com.example.paymentapphugin.di

import android.content.Context
import androidx.lifecycle.SavedStateHandle
import com.example.paymentapphugin.data.repository.PaymentAppRepositoryImpl
import com.example.paymentapphugin.domain.model.PaymentAppRequest
import com.example.paymentapphugin.domain.repository.PaymentAppRepository
import com.example.paymentapphugin.domain.usecase.ProcessPaymentUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun providePaymentAppRepository(
        @ApplicationContext context: Context,
    ): PaymentAppRepository = PaymentAppRepositoryImpl(context)

    @Provides
    @Singleton
    fun provideProcessPaymentUseCase(repository: PaymentAppRepository): ProcessPaymentUseCase = ProcessPaymentUseCase(repository)
}
