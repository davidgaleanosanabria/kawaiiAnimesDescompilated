package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchMemory.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SavedSearch.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/search/SavedSearch;", "", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchZone;", "focusKey", "", "filterIndex", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchZone;Ljava/lang/String;I)V", "getZone", "()Lcom/darkdeveloper/kawaiianimes/ui/search/SearchZone;", "getFocusKey", "()Ljava/lang/String;", "getFilterIndex", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SavedSearch {
    private final SearchZone zone;
    private final String focusKey;
    private final int filterIndex;

    @JvmField
    private static int $stable;

    private SearchZone component1() {
        return this.zone;
    }

    private String component2() {
        return this.focusKey;
    }

    private int component3() {
        return this.filterIndex;
    }

    private static SavedSearch copy(SearchZone zone, String focusKey, int filterIndex) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        return new SavedSearch(zone, focusKey, filterIndex);
    }

    public final String toString() {
        return "SavedSearch(zone=" + this.zone + ", focusKey=" + this.focusKey + ", filterIndex=" + this.filterIndex + ")";
    }

    public final int hashCode() {
        return (((this.zone.hashCode() * 31) + (this.focusKey == null ? 0 : this.focusKey.hashCode())) * 31) + Integer.hashCode(this.filterIndex);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedSearch)) {
            return false;
        }
        SavedSearch savedSearch = (SavedSearch) other;
        return this.zone == savedSearch.zone && Intrinsics.areEqual(this.focusKey, savedSearch.focusKey) && this.filterIndex == savedSearch.filterIndex;
    }

    public SavedSearch(SearchZone zone, String focusKey, int filterIndex) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        this.zone = zone;
        this.focusKey = focusKey;
        this.filterIndex = filterIndex;
    }

    public final SearchZone getZone() {
        return this.zone;
    }

    public final String getFocusKey() {
        return this.focusKey;
    }

    public final int getFilterIndex() {
        return this.filterIndex;
    }

    private static /* synthetic */ SavedSearch copy$default$6fddebf1(SavedSearch savedSearch, SearchZone searchZone, String str, int i, int i2) {
        if ((i2 & 1) != 0) {
            searchZone = savedSearch.zone;
        }
        if ((i2 & 2) != 0) {
            str = savedSearch.focusKey;
        }
        if ((i2 & 4) != 0) {
            i = savedSearch.filterIndex;
        }
        SearchZone searchZone2 = searchZone;
        Intrinsics.checkNotNullParameter(searchZone2, "zone");
        return new SavedSearch(searchZone2, str, i);
    }
}
