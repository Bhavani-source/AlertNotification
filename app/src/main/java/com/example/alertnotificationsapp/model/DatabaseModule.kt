package com.example.alertnotificationsapp.model

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context) :AppDatabase{
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java ,
            "fraud_alerts_db",
        ).build()
    }

    @Provides
    fun provideFraudAlertDao(database: AppDatabase) : FraudAlertDao{
        return database.fraudAlertDao()
    }
}