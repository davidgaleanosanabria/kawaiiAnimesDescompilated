package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopGenresViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresState.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003JM\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0013Ê\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresState;", "", "query", "", "all", "", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;", "visible", "popular", "isLoaded", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "getQuery", "()Ljava/lang/String;", "getAll", "()Ljava/util/List;", "getVisible", "getPopular", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DesktopGenresState {
    private final String query;
    private final List<GenreEntry> all;
    private final List<GenreEntry> visible;
    private final List<GenreEntry> popular;
    private final boolean isLoaded;

    @JvmField
    public static final int $stable = 0;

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

    private static DesktopGenresState copy(String query, List<GenreEntry> all, List<GenreEntry> visible, List<GenreEntry> popular, boolean isLoaded) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(all, "all");
        Intrinsics.checkNotNullParameter(visible, "visible");
        Intrinsics.checkNotNullParameter(popular, "popular");
        return new DesktopGenresState(query, all, visible, popular, isLoaded);
    }

    public final String toString() {
        return "DesktopGenresState(query=" + this.query + ", all=" + this.all + ", visible=" + this.visible + ", popular=" + this.popular + ", isLoaded=" + this.isLoaded + ")";
    }

    public final int hashCode() {
        return (((((((this.query.hashCode() * 31) + this.all.hashCode()) * 31) + this.visible.hashCode()) * 31) + this.popular.hashCode()) * 31) + Boolean.hashCode(this.isLoaded);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DesktopGenresState)) {
            return false;
        }
        DesktopGenresState desktopGenresState = (DesktopGenresState) other;
        return Intrinsics.areEqual(this.query, desktopGenresState.query) && Intrinsics.areEqual(this.all, desktopGenresState.all) && Intrinsics.areEqual(this.visible, desktopGenresState.visible) && Intrinsics.areEqual(this.popular, desktopGenresState.popular) && this.isLoaded == desktopGenresState.isLoaded;
    }

    public DesktopGenresState() {
        this(null, null, null, null, false, 31);
    }

    public DesktopGenresState(String query, List<GenreEntry> list, List<GenreEntry> list2, List<GenreEntry> list3, boolean isLoaded) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(list, "all");
        Intrinsics.checkNotNullParameter(list2, "visible");
        Intrinsics.checkNotNullParameter(list3, "popular");
        this.query = query;
        this.all = list;
        this.visible = list2;
        this.popular = list3;
        this.isLoaded = isLoaded;
    }

    public /* synthetic */ DesktopGenresState(String str, List list, List list2, List list3, boolean z, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2, (i & 8) != 0 ? CollectionsKt.emptyList() : list3, false);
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

    private static /* synthetic */ DesktopGenresState copy$default$76b9ce25(DesktopGenresState desktopGenresState, String str, List list, List list2, List list3, boolean z, int i) {
        if ((i & 1) != 0) {
            str = desktopGenresState.query;
        }
        if ((i & 2) != 0) {
            list = desktopGenresState.all;
        }
        if ((i & 4) != 0) {
            list2 = desktopGenresState.visible;
        }
        if ((i & 8) != 0) {
            list3 = desktopGenresState.popular;
        }
        if ((i & 16) != 0) {
            z = desktopGenresState.isLoaded;
        }
        String str2 = str;
        List list4 = list;
        List list5 = list2;
        List list6 = list3;
        Intrinsics.checkNotNullParameter(str2, "query");
        Intrinsics.checkNotNullParameter(list4, "all");
        Intrinsics.checkNotNullParameter(list5, "visible");
        Intrinsics.checkNotNullParameter(list6, "popular");
        return new DesktopGenresState(str2, list4, list5, list6, z);
    }
}
