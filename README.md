# Shopping_app
A full-featured Android shopping application built with Jetpack Compose and Clean Architecture, featuring real-time data from Supabase and authentication via Firebase.

✨ Features

🔐 User Authentication (Sign Up / Login via Firebase Auth)
🏠 Home Screen with Flash Sale, Suggested Products & Categories
🛒 Shopping Cart with total price calculation
❤️ Wishlist / Favourites
📦 Product Detail Screen with size & quantity selection
🗂️ Browse by Categories
🔍 Search Bar with popular keyword suggestions
💳 Checkout & Shipping Screen
👤 Profile Screen with photo upload
🧾 My Orders Screen
🏬 Meesho Mall Screen


🏗️ Tech Stack
LayerTechnologyLanguageKotlin 2.1.0UIJetpack Compose + Material 3ArchitectureClean Architecture (Data / Domain / Presentation)DIHiltBackendSupabase (PostgreSQL)AuthFirebase AuthenticationNetworkingKtorImage LoadingCoilNavigationJetpack Navigation Compose (Type-Safe)AsyncKotlin Coroutines + FlowSerializationkotlinx.serializationStorageSupabase Storage (profile images)

🏛️ Architecture
The app follows Clean Architecture with 3 layers:
presentation/     → Compose UI, ViewModels, Navigation
domain/           → Models, Repository Interface, UseCases  
data/             → RepoImpl, Supabase & Firebase calls
Data flow:
UI → ViewModel → UseCase → Repository Interface → RepoImpl → Supabase/Firebase
State is managed using StateFlow and exposed as ResultState<T> sealed class (Loading / Success / Error).
