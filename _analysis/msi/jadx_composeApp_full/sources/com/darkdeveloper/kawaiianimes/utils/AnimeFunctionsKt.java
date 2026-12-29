package com.darkdeveloper.kawaiianimes.utils;

import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimeFunctions.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/utils/AnimeFunctionsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"getTypeAnime", "", "type", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "getStatusAnime", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "KawaiiAnimesKMP:composeApp"})
public final class AnimeFunctionsKt {

    /* JADX INFO: compiled from: AnimeFunctions.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/utils/AnimeFunctionsKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AnimeType.values().length];
            try {
                iArr[AnimeType.TV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimeType.MOVIE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnimeType.SPECIAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AnimeType.OVA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AnimeType.ONA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AnimeType.UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AnimeStatus.values().length];
            try {
                iArr2[AnimeStatus.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[AnimeStatus.AIRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[AnimeStatus.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String getTypeAnime(AnimeType type) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return "ANIME";
            case 2:
                return "PELÍCULA";
            case 3:
                return "ESPECIAL";
            case 4:
                return "OVA";
            case 5:
                return "ONA";
            case 6:
                return type.getValue();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String getStatusAnime(AnimeStatus status) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(status, "status");
        switch (WhenMappings.$EnumSwitchMapping$1[status.ordinal()]) {
            case 1:
                return "Finalizado";
            case 2:
                return "En Emisión";
            case 3:
                return "En Pausa";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
