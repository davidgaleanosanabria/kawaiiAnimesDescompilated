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
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeSort;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001BE\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003\u00a2\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowseChoices;", "", "sorts", "", "Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;", "types", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "statuses", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "years", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getSorts", "()Ljava/util/List;", "getTypes", "getStatuses", "getYears", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class BrowseChoices {
    private final List<AnimeSort> sorts;
    private final List<AnimeType> types;
    private final List<AnimeStatus> statuses;
    private final List<String> years;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public BrowseChoices(List<? extends AnimeSort> sorts, List<? extends AnimeType> types, List<? extends AnimeStatus> statuses, List<String> years) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(sorts, (String)"sorts");
        Intrinsics.checkNotNullParameter(types, (String)"types");
        Intrinsics.checkNotNullParameter(statuses, (String)"statuses");
        Intrinsics.checkNotNullParameter(years, (String)"years");
        this.sorts = var1_1;
        this.types = var2_2;
        this.statuses = var3_3;
        this.years = years;
    }

    public final List<AnimeSort> getSorts() {
        return this.sorts;
    }

    public final List<AnimeType> getTypes() {
        return this.types;
    }

    public final List<AnimeStatus> getStatuses() {
        return this.statuses;
    }

    public final List<String> getYears() {
        return this.years;
    }
}

