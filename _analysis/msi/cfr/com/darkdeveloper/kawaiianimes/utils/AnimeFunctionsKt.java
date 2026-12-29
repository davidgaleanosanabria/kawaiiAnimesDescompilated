/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.utils;

import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"getTypeAnime", "", "type", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "getStatusAnime", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "KawaiiAnimesKMP:composeApp"})
public final class AnimeFunctionsKt {
    public static final String getTypeAnime(AnimeType type) {
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1: {
                return "ANIME";
            }
            case 2: {
                return "PEL\u00cdCULA";
            }
            case 3: {
                return "ESPECIAL";
            }
            case 4: {
                return "OVA";
            }
            case 5: {
                return "ONA";
            }
            case 6: {
                AnimeType animeType;
                return animeType.getValue();
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String getStatusAnime(AnimeStatus status) {
        AnimeStatus animeStatus;
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        switch (WhenMappings.$EnumSwitchMapping$1[animeStatus.ordinal()]) {
            case 1: {
                return "Finalizado";
            }
            case 2: {
                return "En Emisi\u00f3n";
            }
            case 3: {
                return "En Pausa";
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] nArray = new int[AnimeType.values().length];
            try {
                nArray[AnimeType.TV.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeType.MOVIE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeType.SPECIAL.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeType.OVA.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeType.ONA.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeType.UNKNOWN.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
            nArray = new int[AnimeStatus.values().length];
            try {
                nArray[AnimeStatus.FINISHED.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeStatus.AIRING.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeStatus.PAUSED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$1 = nArray;
        }
    }
}

