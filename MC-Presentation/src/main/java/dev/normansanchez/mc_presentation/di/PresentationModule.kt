package dev.normansanchez.mc_presentation.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet
import dev.normansanchez.mc_domain.callback.HandleCallbackUseCase
import dev.normansanchez.mc_domain.callback.HandleCallbackUseCaseContract
import dev.normansanchez.mc_navigation.MCNavEntryInstaller
import dev.normansanchez.mc_presentation.features.signin.SignInNavEntryInstaller
import dev.normansanchez.mc_presentation.features.welcome.WelcomeNavEntryInstaller

/**
 * Binds use cases and adds every feature's [MCNavEntryInstaller] to the set the host reads.
 *
 * A new feature only adds one `@Binds @IntoSet` function here.
 */
@Module
@InstallIn(SingletonComponent::class)
interface PresentationModule {

    @Binds
    fun bindHandleCallbackUseCase(useCase: HandleCallbackUseCase): HandleCallbackUseCaseContract

    @Binds
    @IntoSet
    fun bindWelcomeInstaller(installer: WelcomeNavEntryInstaller): MCNavEntryInstaller

    @Binds
    @IntoSet
    fun bindSignInInstaller(installer: SignInNavEntryInstaller): MCNavEntryInstaller
}
