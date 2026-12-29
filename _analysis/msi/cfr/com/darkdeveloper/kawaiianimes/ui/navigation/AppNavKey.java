/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.navigation3.runtime.NavKey
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KClass
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.SealedClassSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.internal.ObjectSerializer
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.navigation3.runtime.NavKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeDetailKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeDetailKey$;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeListKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeListKey$;
import com.darkdeveloper.kawaiianimes.ui.navigation.CalendarKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.DebugKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.DownloadsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.EpisodesKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.EpisodesKey$;
import com.darkdeveloper.kawaiianimes.ui.navigation.GenreResultsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.GenreResultsKey$;
import com.darkdeveloper.kawaiianimes.ui.navigation.HomeKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.KawaiiPointsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.LanguageSelectionKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.LanguageSelectionKey$;
import com.darkdeveloper.kawaiianimes.ui.navigation.LoginKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.NotificationsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.PasswordRecoveryKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.PlayerKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.PlayerKey$;
import com.darkdeveloper.kawaiianimes.ui.navigation.ProfileListKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.ProfileListKey$;
import com.darkdeveloper.kawaiianimes.ui.navigation.RegisterKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.SettingsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.SplashKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.TvDashboardKey;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ObjectSerializer;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bw\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002\u0082\u0001\u0013\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u00ca\u0001\u0002\b\u0017\u00a8\u0006\u0016\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey;", "Landroidx/navigation3/runtime/NavKey;", "Companion", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AnimeDetailKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AnimeListKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/CalendarKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/DebugKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadsKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/EpisodesKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/GenreResultsKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/HomeKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/KawaiiPointsKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/LoginKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/NotificationsKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/PasswordRecoveryKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/ProfileListKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/RegisterKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/SettingsKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/SplashKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/TvDashboardKey;", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;"})
public sealed interface AppNavKey
extends NavKey
permits AnimeDetailKey, AnimeListKey, CalendarKey, DebugKey, DownloadsKey, EpisodesKey, GenreResultsKey, HomeKey, KawaiiPointsKey, LanguageSelectionKey, LoginKey, NotificationsKey, PasswordRecoveryKey, PlayerKey, ProfileListKey, RegisterKey, SettingsKey, SplashKey, TvDashboardKey {
    public static final Companion Companion = com.darkdeveloper.kawaiianimes.ui.navigation.AppNavKey$Companion.$$INSTANCE;

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;

        private Companion() {
        }

        public final KSerializer<AppNavKey> serializer() {
            KClass[] kClassArray = new KClass[19];
            KClass[] kClassArray2 = kClassArray;
            kClassArray[0] = Reflection.getOrCreateKotlinClass(AnimeDetailKey.class);
            kClassArray2[1] = Reflection.getOrCreateKotlinClass(AnimeListKey.class);
            kClassArray2[2] = Reflection.getOrCreateKotlinClass(CalendarKey.class);
            kClassArray2[3] = Reflection.getOrCreateKotlinClass(DebugKey.class);
            kClassArray2[4] = Reflection.getOrCreateKotlinClass(DownloadsKey.class);
            kClassArray2[5] = Reflection.getOrCreateKotlinClass(EpisodesKey.class);
            kClassArray2[6] = Reflection.getOrCreateKotlinClass(GenreResultsKey.class);
            kClassArray2[7] = Reflection.getOrCreateKotlinClass(HomeKey.class);
            kClassArray2[8] = Reflection.getOrCreateKotlinClass(KawaiiPointsKey.class);
            kClassArray2[9] = Reflection.getOrCreateKotlinClass(LanguageSelectionKey.class);
            kClassArray2[10] = Reflection.getOrCreateKotlinClass(LoginKey.class);
            kClassArray2[11] = Reflection.getOrCreateKotlinClass(NotificationsKey.class);
            kClassArray2[12] = Reflection.getOrCreateKotlinClass(PasswordRecoveryKey.class);
            kClassArray2[13] = Reflection.getOrCreateKotlinClass(PlayerKey.class);
            kClassArray2[14] = Reflection.getOrCreateKotlinClass(ProfileListKey.class);
            kClassArray2[15] = Reflection.getOrCreateKotlinClass(RegisterKey.class);
            kClassArray2[16] = Reflection.getOrCreateKotlinClass(SettingsKey.class);
            kClassArray2[17] = Reflection.getOrCreateKotlinClass(SplashKey.class);
            kClassArray2[18] = Reflection.getOrCreateKotlinClass(TvDashboardKey.class);
            KClass[] kClassArray3 = kClassArray2;
            KSerializer[] kSerializerArray = new KSerializer[19];
            kClassArray2 = kSerializerArray;
            kSerializerArray[0] = AnimeDetailKey$.serializer.INSTANCE;
            kClassArray2[1] = AnimeListKey$.serializer.INSTANCE;
            kClassArray2[2] = new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.CalendarKey", (Object)CalendarKey.INSTANCE, new Annotation[0]);
            kClassArray2[3] = new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.DebugKey", (Object)DebugKey.INSTANCE, new Annotation[0]);
            kClassArray2[4] = new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.DownloadsKey", (Object)DownloadsKey.INSTANCE, new Annotation[0]);
            kClassArray2[5] = EpisodesKey$.serializer.INSTANCE;
            kClassArray2[6] = GenreResultsKey$.serializer.INSTANCE;
            kClassArray2[7] = new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.HomeKey", (Object)HomeKey.INSTANCE, new Annotation[0]);
            kClassArray2[8] = new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.KawaiiPointsKey", (Object)KawaiiPointsKey.INSTANCE, new Annotation[0]);
            kClassArray2[9] = LanguageSelectionKey$.serializer.INSTANCE;
            kClassArray2[10] = new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.LoginKey", (Object)LoginKey.INSTANCE, new Annotation[0]);
            kClassArray2[11] = new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.NotificationsKey", (Object)NotificationsKey.INSTANCE, new Annotation[0]);
            kClassArray2[12] = new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.PasswordRecoveryKey", (Object)PasswordRecoveryKey.INSTANCE, new Annotation[0]);
            kClassArray2[13] = PlayerKey$.serializer.INSTANCE;
            kClassArray2[14] = ProfileListKey$.serializer.INSTANCE;
            kClassArray2[15] = new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.RegisterKey", (Object)RegisterKey.INSTANCE, new Annotation[0]);
            kClassArray2[16] = new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.SettingsKey", (Object)SettingsKey.INSTANCE, new Annotation[0]);
            kClassArray2[17] = new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.SplashKey", (Object)SplashKey.INSTANCE, new Annotation[0]);
            kClassArray2[18] = new ObjectSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.TvDashboardKey", (Object)TvDashboardKey.INSTANCE, new Annotation[0]);
            return (KSerializer)new SealedClassSerializer("com.darkdeveloper.kawaiianimes.ui.navigation.AppNavKey", Reflection.getOrCreateKotlinClass(AppNavKey.class), kClassArray3, (KSerializer[])kClassArray2, new Annotation[0]);
        }

        static {
            $$INSTANCE = new Companion();
        }
    }
}

