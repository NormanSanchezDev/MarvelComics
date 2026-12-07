package dev.normansanchez.mc_presentation.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dev.normansanchez.mc_core.localizable.AndroidLocalizable
import dev.normansanchez.mc_core.localizable.Localizable
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object LocalizationModule {

    @Provides
    @Singleton
    fun provideLocalizable(@ApplicationContext context: Context): Localizable =
        AndroidLocalizable(context)
}