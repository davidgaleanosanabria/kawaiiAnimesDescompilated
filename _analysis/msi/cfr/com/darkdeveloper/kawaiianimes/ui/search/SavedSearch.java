/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.search.SearchZone;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0007H\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SavedSearch;", "", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchZone;", "focusKey", "", "filterIndex", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchZone;Ljava/lang/String;I)V", "getZone", "()Lcom/darkdeveloper/kawaiianimes/ui/search/SearchZone;", "getFocusKey", "()Ljava/lang/String;", "getFilterIndex", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SavedSearch {
    private final SearchZone zone;
    private final String focusKey;
    private final int filterIndex;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SavedSearch(SearchZone zone, String focusKey, int filterIndex) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)zone), (String)"zone");
        this.zone = var1_1;
        this.focusKey = var2_2;
        this.filterIndex = var3_3;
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

    private SearchZone component1() {
        return this.zone;
    }

    private String component2() {
        return this.focusKey;
    }

    private int component3() {
        return this.filterIndex;
    }

    /*
     * WARNING - void declaration
     */
    private static SavedSearch copy(SearchZone zone, String focusKey, int filterIndex) {
        void var2_2;
        void var1_1;
        SearchZone searchZone;
        Intrinsics.checkNotNullParameter((Object)((Object)zone), (String)"zone");
        return new SavedSearch(searchZone, (String)var1_1, (int)var2_2);
    }

    private static /* synthetic */ SavedSearch copy$default$6fddebf1(SavedSearch object, SearchZone object2, String string2, int n, int n2) {
        if ((n2 & 1) != 0) {
            object2 = object.zone;
        }
        if ((n2 & 2) != 0) {
            string2 = object.focusKey;
        }
        if ((n2 & 4) != 0) {
            n = object.filterIndex;
        }
        SearchZone searchZone = object2;
        int n3 = n;
        object2 = string2;
        object = searchZone;
        Intrinsics.checkNotNullParameter((Object)((Object)searchZone), (String)"zone");
        return new SavedSearch((SearchZone)((Object)object), (String)object2, n3);
    }

    public final String toString() {
        return "SavedSearch(zone=" + this.zone + ", focusKey=" + this.focusKey + ", filterIndex=" + this.filterIndex + ")";
    }

    public final int hashCode() {
        int n = this.zone.hashCode();
        n = n * 31 + (this.focusKey == null ? 0 : this.focusKey.hashCode());
        n = n * 31 + Integer.hashCode(this.filterIndex);
        return n;
    }

    public final boolean equals(Object other) {
        SavedSearch savedSearch;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedSearch)) {
            return false;
        }
        savedSearch = savedSearch;
        if (this.zone != savedSearch.zone) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.focusKey, (Object)savedSearch.focusKey)) {
            return false;
        }
        return this.filterIndex == savedSearch.filterIndex;
    }
}

