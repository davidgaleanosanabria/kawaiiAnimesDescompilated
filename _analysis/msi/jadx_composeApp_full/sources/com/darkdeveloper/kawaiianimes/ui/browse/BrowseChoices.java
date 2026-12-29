package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowsePickers.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/BrowseChoices.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001BE\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eÊ\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowseChoices;", "", "sorts", "", "Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;", "types", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "statuses", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "years", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getSorts", "()Ljava/util/List;", "getTypes", "getStatuses", "getYears", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class BrowseChoices {
    private final List<AnimeSort> sorts;
    private final List<AnimeType> types;
    private final List<AnimeStatus> statuses;
    private final List<String> years;

    @JvmField
    private static int $stable;

    /* JADX WARN: Multi-variable type inference failed */
    public BrowseChoices(List<? extends AnimeSort> list, List<? extends AnimeType> list2, List<? extends AnimeStatus> list3, List<String> list4) {
        Intrinsics.checkNotNullParameter(list, "sorts");
        Intrinsics.checkNotNullParameter(list2, "types");
        Intrinsics.checkNotNullParameter(list3, "statuses");
        Intrinsics.checkNotNullParameter(list4, "years");
        this.sorts = list;
        this.types = list2;
        this.statuses = list3;
        this.years = list4;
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
