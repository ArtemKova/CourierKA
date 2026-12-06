package com.ka.courierka.di

import android.content.Context
import com.example.data.data.AppDataBase
import com.example.data.data.OrderListDao
import com.example.data.data.OrderListRepositoryImpl
import com.example.data.domain.OrderListRepository
import com.ka.courierka.data.repository.ForgotPassRepositoryImpl
import com.ka.courierka.data.repository.LoginRepositoryImpl
import com.ka.courierka.data.repository.NewOrderRepositoryImpl
import com.ka.courierka.data.repository.RegistrationRepositoryImpl
import com.ka.courierka.domain.repository.ForgotPassRepository
import com.ka.courierka.domain.repository.LoginRepository
import com.ka.courierka.domain.repository.NewOrderRepository
import com.ka.courierka.domain.repository.RegistrationRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface DataModule {

    @Binds
    @Singleton
    fun bindLoginRepositoryImpl(
        impl: LoginRepositoryImpl
    ): LoginRepository

    @Binds
    @Singleton
    fun bindForgotPassRepositoryImpl(
        impl: ForgotPassRepositoryImpl
    ): ForgotPassRepository

    @Binds
    @Singleton
    fun bindRegistrationRepositoryImpl(
        impl: RegistrationRepositoryImpl
    ): RegistrationRepository

    @Binds
    @Singleton
    fun bindNewOrderRepositoryImpl(
        impl: NewOrderRepositoryImpl
    ): NewOrderRepository


    companion object {
        @Provides
        @Singleton
        fun provideDb(@ApplicationContext context: Context): AppDataBase {
            return AppDataBase.getInstance(context)
        }

        @Provides
        @Singleton
        fun provideOrderListDao(appDataBase: AppDataBase): OrderListDao {
            return appDataBase.orderListDao()
        }

        @Provides
        @Singleton
        fun provideOrderListRepository(orderListDao: OrderListDao): OrderListRepository {
            return OrderListRepositoryImpl(orderListDao)
        }
    }
}