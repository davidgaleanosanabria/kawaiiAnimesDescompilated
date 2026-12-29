/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\nH\u00c6\u0003JM\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0014\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dH\u00d6\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0013\u00ca\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresState;", "", "query", "", "all", "", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;", "visible", "popular", "isLoaded", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "getQuery", "()Ljava/lang/String;", "getAll", "()Ljava/util/List;", "getVisible", "getPopular", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DesktopGenresState {
    private final String query;
    private final List<GenreEntry> all;
    private final List<GenreEntry> visible;
    private final List<GenreEntry> popular;
    private final boolean isLoaded;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public DesktopGenresState(String query, List<GenreEntry> all, List<GenreEntry> visible, List<GenreEntry> popular, boolean isLoaded) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)query, (String)"query");
        Intrinsics.checkNotNullParameter(all, (String)"all");
        Intrinsics.checkNotNullParameter(visible, (String)"visible");
        Intrinsics.checkNotNullParameter(popular, (String)"popular");
        this.query = var1_1;
        this.all = var2_2;
        this.visible = var3_3;
        this.popular = popular;
        this.isLoaded = isLoaded;
    }

    public /* synthetic */ DesktopGenresState(String string2, List list, List list2, List list3, boolean bl, int n) {
        if ((n & 1) != 0) {
            string2 = "";
        }
        if ((n & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if ((n & 8) != 0) {
            list3 = CollectionsKt.emptyList();
        }
        this(string2, list, list2, list3, false);
    }

    public final String getQuery() {
        return this.query;
    }

    public final List<GenreEntry> getAll() {
        return this.all;
    }

    public final List<GenreEntry> getVisible() {
        return this.visible;
    }

    public final List<GenreEntry> getPopular() {
        return this.popular;
    }

    private boolean isLoaded() {
        return this.isLoaded;
    }

    private String component1() {
        return this.query;
    }

    private List<GenreEntry> component2() {
        return this.all;
    }

    private List<GenreEntry> component3() {
        return this.visible;
    }

    private List<GenreEntry> component4() {
        return this.popular;
    }

    private boolean component5() {
        return this.isLoaded;
    }

    /*
     * WARNING - void declaration
     */
    private static DesktopGenresState copy(String query, List<GenreEntry> all, List<GenreEntry> visible, List<GenreEntry> popular, boolean isLoaded) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)query, (String)"query");
        Intrinsics.checkNotNullParameter(all, (String)"all");
        Intrinsics.checkNotNullParameter(visible, (String)"visible");
        Intrinsics.checkNotNullParameter(popular, (String)"popular");
        return new DesktopGenresState(string2, (List<GenreEntry>)var1_1, (List<GenreEntry>)var2_2, (List<GenreEntry>)var3_3, isLoaded);
    }

    private static /* synthetic */ DesktopGenresState copy$default$76b9ce25(DesktopGenresState object, String object2, List list, List list2, List list3, boolean bl, int n) {
        if ((n & 1) != 0) {
            object2 = ((DesktopGenresState)object).query;
        }
        if ((n & 2) != 0) {
            list = ((DesktopGenresState)object).all;
        }
        if ((n & 4) != 0) {
            list2 = ((DesktopGenresState)object).visible;
        }
        if ((n & 8) != 0) {
            list3 = ((DesktopGenresState)object).popular;
        }
        if ((n & 0x10) != 0) {
            bl = ((DesktopGenresState)object).isLoaded;
        }
        String string2 = object2;
        List<GenreEntry> list4 = list;
        List<GenreEntry> list5 = list2;
        boolean bl2 = bl;
        list2 = list3;
        list = list5;
        object2 = list4;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)string2, (String)"query");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"all");
        Intrinsics.checkNotNullParameter(list, (String)"visible");
        Intrinsics.checkNotNullParameter(list2, (String)"popular");
        return new DesktopGenresState((String)object, (List<GenreEntry>)object2, list, list2, bl2);
    }

    public final String toString() {
        return "DesktopGenresState(query=" + this.query + ", all=" + this.all + ", visible=" + this.visible + ", popular=" + this.popular + ", isLoaded=" + this.isLoaded + ")";
    }

    public final int hashCode() {
        int n = this.query.hashCode();
        n = n * 31 + ((Object)this.all).hashCode();
        n = n * 31 + ((Object)this.visible).hashCode();
        n = n * 31 + ((Object)this.popular).hashCode();
        n = n * 31 + Boolean.hashCode(this.isLoaded);
        return n;
    }

    public final boolean equals(Object other) {
        DesktopGenresState desktopGenresState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DesktopGenresState)) {
            return false;
        }
        desktopGenresState = desktopGenresState;
        if (!Intrinsics.areEqual((Object)this.query, (Object)desktopGenresState.query)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.all, desktopGenresState.all)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.visible, desktopGenresState.visible)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.popular, desktopGenresState.popular)) {
            return false;
        }
        return this.isLoaded == desktopGenresState.isLoaded;
    }

    public DesktopGenresState() {
        this(null, null, null, null, false, 31);
    }
}

