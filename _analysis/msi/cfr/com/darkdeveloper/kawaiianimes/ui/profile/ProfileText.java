/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileLibraryStats;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00ca\u0001\f\b\t\u0012\b\b\n\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileText;", "", "<init>", "()V", "summary", "", "library", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibraryStats;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ProfileText {
    public static final ProfileText INSTANCE = new ProfileText();
    @JvmField
    private static int $stable;

    private ProfileText() {
    }

    public static String summary(ProfileLibraryStats library) {
        ProfileLibraryStats profileLibraryStats;
        Intrinsics.checkNotNullParameter((Object)library, (String)"library");
        return library.getUniqueAnimeCount() + " " + (library.getUniqueAnimeCount() == 1 ? "anime \u00fanico" : "animes \u00fanicos") + " en tus listas \u00b7 " + profileLibraryStats.getApproximateDuration() + " vistos";
    }
}

