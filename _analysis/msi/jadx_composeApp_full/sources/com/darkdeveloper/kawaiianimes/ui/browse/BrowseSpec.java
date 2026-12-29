package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimeBrowser.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/BrowseSpec.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowseSpec;", "", "emptyText", "", "noMatchText", "defaultSort", "Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;", "advancedFilters", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;Z)V", "getEmptyText", "()Ljava/lang/String;", "getNoMatchText", "getDefaultSort", "()Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;", "getAdvancedFilters", "()Z", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class BrowseSpec {
    private final String emptyText;
    private final String noMatchText;
    private final AnimeSort defaultSort;
    private final boolean advancedFilters;

    @JvmField
    public static final int $stable = 0;

    public BrowseSpec(String emptyText, String noMatchText, AnimeSort defaultSort, boolean advancedFilters) {
        Intrinsics.checkNotNullParameter(emptyText, "emptyText");
        Intrinsics.checkNotNullParameter(noMatchText, "noMatchText");
        Intrinsics.checkNotNullParameter(defaultSort, "defaultSort");
        this.emptyText = emptyText;
        this.noMatchText = noMatchText;
        this.defaultSort = defaultSort;
        this.advancedFilters = advancedFilters;
    }

    public final String getEmptyText() {
        return this.emptyText;
    }

    public final String getNoMatchText() {
        return this.noMatchText;
    }

    public /* synthetic */ BrowseSpec(String str, String str2, AnimeSort animeSort, boolean z, int i) {
        this(str, str2, AnimeSort.NameAsc, true);
    }

    public final AnimeSort getDefaultSort() {
        return this.defaultSort;
    }

    public final boolean getAdvancedFilters() {
        return this.advancedFilters;
    }
}
