package com.example.shoppingapp.data





import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient

import io.github.jan.supabase.storage.Storage
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseClientProvider {

    val client: SupabaseClient = createSupabaseClient(
        supabaseUrl = "https://qieltyirchscfsfuadta.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InFpZWx0eWlyY2hzY2ZzZnVhZHRhIiwicm9sZSI6ImFub24iLCJpYXQiOjE3Njk3NDQyMzgsImV4cCI6MjA4NTMyMDIzOH0.n01218in0MN8XbWtGMZeoIFneLDHvx0zIseJPxlDLaY"
    ) {

        install(Storage)
        install(Postgrest)
    }
}
