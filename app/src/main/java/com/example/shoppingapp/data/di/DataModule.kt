//package com.example.shoppingapp.data.di
//
//import com.google.android.gms.auth.api.Auth
//import com.google.firebase.Firebase
//import com.google.firebase.auth.FirebaseAuth
//import dagger.Module
//import dagger.Provides
//import dagger.hilt.InstallIn
//import dagger.hilt.components.SingletonComponent
//import io.github.jan.supabase.SupabaseClient
//import io.github.jan.supabase.createSupabaseClient
//import io.github.jan.supabase.postgrest.Postgrest
//import io.github.jan.supabase.storage.Storage
//import javax.inject.Singleton
//
//@Module
//@InstallIn(SingletonComponent ::class)
//object DataModule {
//
//    @Singleton
//    @Provides
//    fun provideFirebaseAuth() :FirebaseAuth{
//
//        return FirebaseAuth.getInstance()
//
//    }
//    @Singleton
//    @Provides
//    fun provideSupabaseClient(): SupabaseClient {
//        return createSupabaseClient(
//            supabaseUrl = "https://qieltyirchscfsfuadta.supabase.co",
//            supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InFpZWx0eWlyY2hzY2ZzZnVhZHRhIiwicm9sZSI6ImFub24iLCJpYXQiOjE3Njk3NDQyMzgsImV4cCI6MjA4NTMyMDIzOH0.n01218in0MN8XbWtGMZeoIFneLDHvx0zIseJPxlDLaY"
//        ) {
//
//            install(Storage)
//            install(Postgrest)
//        }
//    }
//
//
//}
package com.example.shoppingapp.data.di

import android.content.Context
import com.example.shoppingapp.data.repo.RepoImpl
import com.example.shoppingapp.domain.models.repo.Repo
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.serializer.KotlinXSerializer
import io.github.jan.supabase.storage.Storage
import kotlinx.serialization.json.Json
import javax.inject.Singleton

//@Module
//@InstallIn(SingletonComponent::class)
//object DataModule {
//
//    @Singleton
//    @Provides
//    fun provideFirebaseAuth(): FirebaseAuth {
//        return FirebaseAuth.getInstance()
//    }
//
//    @Singleton
//    @Provides
//    fun provideSupabaseClient(): SupabaseClient {
//        return createSupabaseClient(
//            supabaseUrl = "https://qieltyirchscfsfuadta.supabase.co",
//            supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InFpZWx0eWlyY2hzY2ZzZnVhZHRhIiwicm9sZSI6ImFub24iLCJpYXQiOjE3Njk3NDQyMzgsImV4cCI6MjA4NTMyMDIzOH0.n01218in0MN8XbWtGMZeoIFneLDHvx0zIseJPxlDLaY"
//        ) {
//            install(Storage)
//            install(Postgrest)
//        }
//    }
//
//    // ── ADD THIS: Provide Repo binding so Hilt knows RepoImpl implements Repo ──
//    @Singleton
//    @Provides
//    fun provideRepo(
//        firebaseAuth: FirebaseAuth,
//        supabaseClient: SupabaseClient,
//        @ApplicationContext context: Context   // <-- inject Context here
//    ): Repo {
//        return RepoImpl(firebaseAuth, supabaseClient, context)
//    }
//}

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Singleton
    @Provides
    fun provideFirebaseAuth(): FirebaseAuth {
        return FirebaseAuth.getInstance()
    }

    @Singleton
    @Provides
    fun provideSupabaseClient(): SupabaseClient {
        return createSupabaseClient(
            supabaseUrl = "https://qieltyirchscfsfuadta.supabase.co",
            supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InFpZWx0eWlyY2hzY2ZzZnVhZHRhIiwicm9sZSI6ImFub24iLCJpYXQiOjE3Njk3NDQyMzgsImV4cCI6MjA4NTMyMDIzOH0.n01218in0MN8XbWtGMZeoIFneLDHvx0zIseJPxlDLaY"
        ) {
            defaultSerializer = KotlinXSerializer(Json {
                coerceInputValues = true   // null in DB → use Kotlin default value
                ignoreUnknownKeys = true   // extra DB columns won't crash the app
                isLenient = true           // tolerates minor JSON formatting issues
            })
            install(Storage)
            install(Postgrest)
        }
    }

    @Singleton
    @Provides
    fun provideRepo(
        firebaseAuth: FirebaseAuth,
        supabaseClient: SupabaseClient,
        @ApplicationContext context: Context
    ): Repo {
        return RepoImpl(firebaseAuth, supabaseClient, context)
    }
}