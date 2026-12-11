# Keep Kotlinx Serialization generated serializers & DTOs
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt

-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class id.biojelan.app.data.remote.**$$serializer { *; }
-keepclassmembers class id.biojelan.app.data.remote.** {
    *** Companion;
}
-keepclasseswithmembers class id.biojelan.app.data.remote.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep class id.biojelan.app.data.local.AlertItem** { *; }

# Keep Koin ViewModels & factories instantiated reflectively if any
-keep class id.biojelan.app.ui.**ViewModel { *; }

# Keep Coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-dontwarn kotlinx.coroutines.**

# OkHttp / Ktor
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn io.ktor.**
