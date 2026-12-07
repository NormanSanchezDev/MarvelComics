package dev.normansanchez.mc_data.characters

import android.content.Context
import androidx.room.Room
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dev.normansanchez.mc_domain.characters.CharactersRepository
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import java.time.Clock
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class CharactersDataModule {
    @Binds abstract fun repository(implementation: CachedCharactersRepository): CharactersRepository

    companion object {
        @Provides @Singleton fun database(@ApplicationContext context: Context): CharactersDatabase =
            Room.databaseBuilder(context, CharactersDatabase::class.java, "characters.db").build()

        @Provides fun local(database: CharactersDatabase) = database.characters()
        @Provides fun clock(): Clock = Clock.systemUTC()
        @Provides @Singleton fun remote(client: OkHttpClient): CharactersRemoteDataSource = Retrofit.Builder()
            .baseUrl("https://akabab.github.io/superhero-api/api/")
            .client(client)
            .build().create(CharactersRemoteDataSource::class.java)
    }
}
