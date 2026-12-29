/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListAnimes;", "", "<init>", "()V", "from", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "item", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "subtitle", "", "type", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ProfileListAnimes {
    public static final ProfileListAnimes INSTANCE = new ProfileListAnimes();
    @JvmField
    private static int $stable;

    private ProfileListAnimes() {
    }

    public static Anime from(ProfileAnimeItem item) {
        ProfileAnimeItem profileAnimeItem;
        Intrinsics.checkNotNullParameter((Object)item, (String)"item");
        return new Anime(item.getAnimeId(), item.getName(), item.getNameAlternative(), null, item.getPoster(), null, null, item.getType(), AnimeStatus.FINISHED, CollectionsKt.emptyList(), null, 0.0, null, 0, null, null, CollectionsKt.emptyList(), 0L, item.getUpdatedAt(), profileAnimeItem.getEpisodeCount());
    }

    public static String subtitle(ProfileListType type) {
        ProfileListType profileListType;
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        switch (WhenMappings.$EnumSwitchMapping$0[profileListType.ordinal()]) {
            case 1: {
                return "Los animes que m\u00e1s quieres";
            }
            case 2: {
                return "Lo que est\u00e1s viendo ahora";
            }
            case 3: {
                return "Lo que ya terminaste";
            }
            case 4: {
                return "Para cuando tengas tiempo";
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ProfileListType.values().length];
            try {
                nArray[ProfileListType.FAVORITES.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileListType.WATCHING.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileListType.COMPLETED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileListType.WATCH_LATER.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

