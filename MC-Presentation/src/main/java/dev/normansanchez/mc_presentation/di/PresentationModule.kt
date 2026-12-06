package dev.normansanchez.mc_presentation.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.normansanchez.mc_domain.callback.HandleCallbackUseCase
import dev.normansanchez.mc_domain.callback.HandleCallbackUseCaseContract

/**
 * Binds the use cases the presentation layer needs.
 *
 * Navigation installers are not bound here: each feature registers its own
 * in its `navigation` package.
 */
@Module
@InstallIn(SingletonComponent::class)
interface PresentationModule {

    @Binds
    fun bindHandleCallbackUseCase(useCase: HandleCallbackUseCase): HandleCallbackUseCaseContract
}
