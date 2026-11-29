package com.example.littlelearners.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Route {
    @Serializable data object Home : Route
    @Serializable data object ClassSelection : Route
    @Serializable data object Alphabet : Route
    @Serializable data object Numbers : Route
    @Serializable data object LanguageAcademy : Route
    @Serializable data object AnimalSafari : Route
    @Serializable data object DiscoveryWorlds : Route
    @Serializable data object ArtStudio : Route
    @Serializable data object VoiceAcademy : Route
    @Serializable data object ShapesColors : Route
    @Serializable data object Rhymes : Route
    @Serializable data object Songs : Route
    @Serializable data object GeneralKnowledge : Route
    @Serializable data object Stories : Route
    @Serializable data object Games : Route
    @Serializable data object Rewards : Route
    @Serializable data object FirstStd : Route
    @Serializable data object SecondStd : Route
    @Serializable data object ThirdStd : Route
    @Serializable data object AboutUs : Route
    @Serializable data object HindiBarakhadi : Route
    @Serializable data object MarathiBarakhadi : Route
}
