package com.tempelat.template.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.example.jade.data.datastore.dataStore
import com.tempelat.template.data.repositories.RepositoryImpl_DS
import com.tempelat.template.domain.repositories.Repository_DS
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
    fun provideDataStore(
        @ApplicationContext context: Context
    ): DataStore<Preferences> = context.dataStore

    @Provides
    @Singleton
    fun provideRepository_DS(impl: RepositoryImpl_DS): Repository_DS = impl
}