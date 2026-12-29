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
import com.darkdeveloper.kawaiianimes.ui.search.SectionKind;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H\u00c6\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0007H\u00d6\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010\u00ca\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchSection;", "", "kind", "Lcom/darkdeveloper/kawaiianimes/ui/search/SectionKind;", "title", "", "from", "", "size", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SectionKind;Ljava/lang/String;II)V", "getKind", "()Lcom/darkdeveloper/kawaiianimes/ui/search/SectionKind;", "getTitle", "()Ljava/lang/String;", "getFrom", "()I", "getSize", "until", "getUntil", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SearchSection {
    private final SectionKind kind;
    private final String title;
    private final int from;
    private final int size;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SearchSection(SectionKind kind, String title, int from, int size) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)kind), (String)"kind");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        this.kind = var1_1;
        this.title = var2_2;
        this.from = var3_3;
        this.size = size;
    }

    public final SectionKind getKind() {
        return this.kind;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getFrom() {
        return this.from;
    }

    public final int getSize() {
        return this.size;
    }

    public final int getUntil() {
        return this.from + this.size;
    }

    private SectionKind component1() {
        return this.kind;
    }

    private String component2() {
        return this.title;
    }

    private int component3() {
        return this.from;
    }

    private int component4() {
        return this.size;
    }

    /*
     * WARNING - void declaration
     */
    private static SearchSection copy(SectionKind kind, String title, int from, int size) {
        void var3_3;
        void var2_2;
        void var1_1;
        SectionKind sectionKind;
        Intrinsics.checkNotNullParameter((Object)((Object)kind), (String)"kind");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        return new SearchSection(sectionKind, (String)var1_1, (int)var2_2, (int)var3_3);
    }

    private static /* synthetic */ SearchSection copy$default$4cdf5197(SearchSection object, SectionKind object2, String string2, int n, int n2, int n3) {
        if ((n3 & 1) != 0) {
            object2 = object.kind;
        }
        if ((n3 & 2) != 0) {
            string2 = object.title;
        }
        if ((n3 & 4) != 0) {
            n = object.from;
        }
        if ((n3 & 8) != 0) {
            n2 = object.size;
        }
        SectionKind sectionKind = object2;
        int n4 = n;
        n = n2;
        int n5 = n4;
        object2 = string2;
        object = sectionKind;
        Intrinsics.checkNotNullParameter((Object)((Object)sectionKind), (String)"kind");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"title");
        return new SearchSection((SectionKind)((Object)object), (String)object2, n5, n);
    }

    public final String toString() {
        return "SearchSection(kind=" + this.kind + ", title=" + this.title + ", from=" + this.from + ", size=" + this.size + ")";
    }

    public final int hashCode() {
        int n = this.kind.hashCode();
        n = n * 31 + this.title.hashCode();
        n = n * 31 + Integer.hashCode(this.from);
        n = n * 31 + Integer.hashCode(this.size);
        return n;
    }

    public final boolean equals(Object other) {
        SearchSection searchSection;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchSection)) {
            return false;
        }
        searchSection = searchSection;
        if (this.kind != searchSection.kind) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.title, (Object)searchSection.title)) {
            return false;
        }
        if (this.from != searchSection.from) {
            return false;
        }
        return this.size == searchSection.size;
    }
}

