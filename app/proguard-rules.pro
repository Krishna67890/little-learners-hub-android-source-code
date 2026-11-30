# ProGuard / R8 Optimization & Keep Rules for Little Learners Hub

# Retain source file attribute and line numbers for Play Console stack traces
-renamesourcefileattribute SourceFile
-keepattributes SourceFile,LineNumberTable,Signature,InnerClasses,EnclosingMethod,*Annotation*

# Kotlin Serialization Keep Rules
-keepattributes *Annotation*,ElementValuePairs
-keepclassmembers class * {
    @kotlinx.serialization.SerialName <fields>;
}
-keepclassmembers class * {
    *** Companion;
}
-keepclasseswithmembers class * {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,allowobfuscation,allowshrinking class * implements kotlinx.serialization.KSerializer

# Navigation Compose Type-Safe Route Definitions
-keep class com.example.littlelearners.ui.navigation.** { *; }

# Data Models used across ViewModels & JSON state
-keep class com.example.littlelearners.data.** { *; }

# ViewModel Constructors initialized via reflection in Compose
-keepclassmembers class * extends androidx.lifecycle.ViewModel {
    <init>(...);
}
