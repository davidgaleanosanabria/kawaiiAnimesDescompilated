package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.navigation3.runtime.NavKey;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ObjectSerializer;

/* JADX INFO: compiled from: NavKeys.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey.class */
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bw\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002\u0082\u0001\u0013\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015Ê\u0001\u0002\b\u0017¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey;", "Landroidx/navigation3/runtime/NavKey;", "Companion", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AnimeDetailKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AnimeListKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/CalendarKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/DebugKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadsKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/EpisodesKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/GenreResultsKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/HomeKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/KawaiiPointsKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/LoginKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/NotificationsKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/PasswordRecoveryKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/ProfileListKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/RegisterKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/SettingsKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/SplashKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/TvDashboardKey;", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;"})
public interface AppNavKey extends NavKey {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: NavKeys.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KSerializer<AppNavKey> serializer() {
            return new SealedClassSerializer<>("com.darkdeveloper.kawaiianimes.ui.navigation.AppNavKey", Reflection.getOrCreateKotlinClass(AppNavKey.class), new KClass[]{Reflection.getOrCreateKotlinClass(AnimeDetailKey.class), Reflection.getOrCreateKotlinClass(AnimeListKey.class), Reflection.getOrCreateKotlinClass(CalendarKey.class), Reflection.getOrCreateKotlinClass(DebugKey.class), Reflection.getOrCreateKotlinClass(DownloadsKey.class), Reflection.getOrCreateKotlinClass(EpisodesKey.class), Reflection.getOrCreateKotlinClass(GenreResultsKey.class), Reflection.getOrCreateKotlinClass(HomeKey.class), Reflection.getOrCreateKotlinClass(KawaiiPointsKey.class), Reflection.getOrCreateKotlinClass(LanguageSelectionKey.class), Reflection.getOrCreateKotlinClass(LoginKey.class), Reflection.getOrCreateKotlinClass(NotificationsKey.class), Reflection.getOrCreateKotlinClass(PasswordRecoveryKey.class), Reflection.getOrCreateKotlinClass(PlayerKey.class), Reflection.getOrCreateKotlinClass(ProfileListKey.class), Reflection.getOrCreateKotlinClass(RegisterKey.class), Reflection.getOrCreateKotlinClass(SettingsKey.class), Reflection.getOrCreateKotlinClass(SplashKey.class), Reflection.getOrCreateKotlinClass(TvDashboardKey.class)}, new KSerializer[]{AnimeDetailKey$$serializer.INSTANCE, AnimeListKey$$serializer.INSTANCE, new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.CalendarKey", CalendarKey.INSTANCE, new Annotation[0]), new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.DebugKey", DebugKey.INSTANCE, new Annotation[0]), new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.DownloadsKey", DownloadsKey.INSTANCE, new Annotation[0]), EpisodesKey$$serializer.INSTANCE, GenreResultsKey$$serializer.INSTANCE, new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.HomeKey", HomeKey.INSTANCE, new Annotation[0]), new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.KawaiiPointsKey", KawaiiPointsKey.INSTANCE, new Annotation[0]), LanguageSelectionKey$$serializer.INSTANCE, new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.LoginKey", LoginKey.INSTANCE, new Annotation[0]), new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.NotificationsKey", NotificationsKey.INSTANCE, new Annotation[0]), new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.PasswordRecoveryKey", PasswordRecoveryKey.INSTANCE, new Annotation[0]), PlayerKey$$serializer.INSTANCE, ProfileListKey$$serializer.INSTANCE, new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.RegisterKey", RegisterKey.INSTANCE, new Annotation[0]), new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.SettingsKey", SettingsKey.INSTANCE, new Annotation[0]), new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.SplashKey", SplashKey.INSTANCE, new Annotation[0]), new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.TvDashboardKey", TvDashboardKey.INSTANCE, new Annotation[0])}, new Annotation[0]);
        }
    }
}
