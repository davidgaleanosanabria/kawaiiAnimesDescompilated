/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeSort;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowseSpec;", "", "emptyText", "", "noMatchText", "defaultSort", "Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;", "advancedFilters", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;Z)V", "getEmptyText", "()Ljava/lang/String;", "getNoMatchText", "getDefaultSort", "()Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;", "getAdvancedFilters", "()Z", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class BrowseSpec {
    private final String emptyText;
    private final String noMatchText;
    private final AnimeSort defaultSort;
    private final boolean advancedFilters;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public BrowseSpec(String emptyText, String noMatchText, AnimeSort defaultSort, boolean advancedFilters) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)emptyText, (String)"emptyText");
        Intrinsics.checkNotNullParameter((Object)noMatchText, (String)"noMatchText");
        Intrinsics.checkNotNullParameter((Object)((Object)defaultSort), (String)"defaultSort");
        this.emptyText = var1_1;
        this.noMatchText = var2_2;
        this.defaultSort = var3_3;
        this.advancedFilters = advancedFilters;
    }

    public /* synthetic */ BrowseSpec(String string2, String string3, AnimeSort animeSort, boolean bl, int n) {
        animeSort = AnimeSort.NameAsc;
        this(string2, string3, animeSort, true);
    }

    public final String getEmptyText() {
        return this.emptyText;
    }

    public final String getNoMatchText() {
        return this.noMatchText;
    }

    public final AnimeSort getDefaultSort() {
        return this.defaultSort;
    }

    public final boolean getAdvancedFilters() {
        return this.advancedFilters;
    }
}

