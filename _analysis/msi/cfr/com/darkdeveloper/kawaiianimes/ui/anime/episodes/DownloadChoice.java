/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadChoice;", "", "language", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "count", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;I)V", "getLanguage", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "getCount", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DownloadChoice {
    private final AnimeLanguage language;
    private final int count;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public DownloadChoice(AnimeLanguage language, int count) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)language), (String)"language");
        this.language = var1_1;
        this.count = var2_2;
    }

    public final AnimeLanguage getLanguage() {
        return this.language;
    }

    public final int getCount() {
        return this.count;
    }

    private AnimeLanguage component1() {
        return this.language;
    }

    private int component2() {
        return this.count;
    }

    /*
     * WARNING - void declaration
     */
    private static DownloadChoice copy(AnimeLanguage language, int count) {
        void var1_1;
        AnimeLanguage animeLanguage;
        Intrinsics.checkNotNullParameter((Object)((Object)language), (String)"language");
        return new DownloadChoice(animeLanguage, (int)var1_1);
    }

    private static /* synthetic */ DownloadChoice copy$default$183d7a40(DownloadChoice object, AnimeLanguage animeLanguage, int n, int n2) {
        if ((n2 & 1) != 0) {
            animeLanguage = object.language;
        }
        if ((n2 & 2) != 0) {
            n = object.count;
        }
        int n3 = n;
        object = animeLanguage;
        Intrinsics.checkNotNullParameter((Object)object, (String)"language");
        return new DownloadChoice((AnimeLanguage)((Object)object), n3);
    }

    public final String toString() {
        return "DownloadChoice(language=" + this.language + ", count=" + this.count + ")";
    }

    public final int hashCode() {
        int n = this.language.hashCode();
        n = n * 31 + Integer.hashCode(this.count);
        return n;
    }

    public final boolean equals(Object other) {
        DownloadChoice downloadChoice;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadChoice)) {
            return false;
        }
        downloadChoice = downloadChoice;
        if (this.language != downloadChoice.language) {
            return false;
        }
        return this.count == downloadChoice.count;
    }
}

