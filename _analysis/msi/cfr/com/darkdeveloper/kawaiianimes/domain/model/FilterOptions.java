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
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0003J\\\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0001\u00a2\u0006\u0002\u0010\"J\u0014\u0010#\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010%\u001a\u00020\u0006H\u00d6\u0081\u0004J\n\u0010&\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\u00188F\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u00ca\u0001\f\b(\u0012\b\b)\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006'"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "", "query", "", "type", "status", "", "year", "genres", "", "languages", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getQuery", "()Ljava/lang/String;", "getType", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getYear", "getGenres", "()Ljava/util/List;", "getLanguages", "hasActiveFilters", "", "getHasActiveFilters", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class FilterOptions {
    private final String query;
    private final String type;
    private final Integer status;
    private final String year;
    private final List<String> genres;
    private final List<String> languages;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    private FilterOptions(String query, String type, Integer status, String year, List<String> genres, List<String> languages) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)query, (String)"query");
        Intrinsics.checkNotNullParameter(genres, (String)"genres");
        Intrinsics.checkNotNullParameter(languages, (String)"languages");
        this.query = var1_1;
        this.type = var2_2;
        this.status = var3_3;
        this.year = year;
        this.genres = genres;
        this.languages = languages;
    }

    public /* synthetic */ FilterOptions(String string2, String string3, Integer n, String string4, List list, List list2, int n2) {
        string2 = "";
        list = CollectionsKt.emptyList();
        list2 = CollectionsKt.emptyList();
        this(string2, null, null, null, list, list2);
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getType() {
        return this.type;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getYear() {
        return this.year;
    }

    public final List<String> getGenres() {
        return this.genres;
    }

    public final List<String> getLanguages() {
        return this.languages;
    }

    public final boolean getHasActiveFilters() {
        return this.type != null || this.status != null || this.year != null || !((Collection)this.genres).isEmpty() || !((Collection)this.languages).isEmpty();
    }

    private String component1() {
        return this.query;
    }

    private String component2() {
        return this.type;
    }

    private Integer component3() {
        return this.status;
    }

    private String component4() {
        return this.year;
    }

    private List<String> component5() {
        return this.genres;
    }

    private List<String> component6() {
        return this.languages;
    }

    /*
     * WARNING - void declaration
     */
    private static FilterOptions copy(String query, String type, Integer status, String year, List<String> genres, List<String> languages) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)query, (String)"query");
        Intrinsics.checkNotNullParameter(genres, (String)"genres");
        Intrinsics.checkNotNullParameter(languages, (String)"languages");
        return new FilterOptions(string2, (String)var1_1, (Integer)var2_2, (String)var3_3, genres, languages);
    }

    public static /* synthetic */ FilterOptions copy$default$22fbc995(FilterOptions object, String string2, String object2, Integer object3, String object4, List list, List list2, int n) {
        if ((n & 1) != 0) {
            string2 = ((FilterOptions)object).query;
        }
        if ((n & 2) != 0) {
            object2 = ((FilterOptions)object).type;
        }
        if ((n & 4) != 0) {
            object3 = ((FilterOptions)object).status;
        }
        if ((n & 8) != 0) {
            object4 = ((FilterOptions)object).year;
        }
        if ((n & 0x10) != 0) {
            list = ((FilterOptions)object).genres;
        }
        if ((n & 0x20) != 0) {
            list2 = ((FilterOptions)object).languages;
        }
        String string3 = string2;
        String string4 = object2;
        Integer n2 = object3;
        String string5 = object4;
        List<String> list3 = list;
        list = list2;
        object4 = list3;
        object3 = string5;
        object2 = n2;
        string2 = string4;
        object = string3;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"query");
        Intrinsics.checkNotNullParameter((Object)object4, (String)"genres");
        Intrinsics.checkNotNullParameter(list, (String)"languages");
        return new FilterOptions((String)object, string2, (Integer)object2, (String)object3, (List<String>)object4, list);
    }

    public final String toString() {
        return "FilterOptions(query=" + this.query + ", type=" + this.type + ", status=" + this.status + ", year=" + this.year + ", genres=" + this.genres + ", languages=" + this.languages + ")";
    }

    public final int hashCode() {
        int n = this.query.hashCode();
        n = n * 31 + (this.type == null ? 0 : this.type.hashCode());
        n = n * 31 + (this.status == null ? 0 : ((Object)this.status).hashCode());
        n = n * 31 + (this.year == null ? 0 : this.year.hashCode());
        n = n * 31 + ((Object)this.genres).hashCode();
        n = n * 31 + ((Object)this.languages).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        FilterOptions filterOptions;
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterOptions)) {
            return false;
        }
        filterOptions = filterOptions;
        if (!Intrinsics.areEqual((Object)this.query, (Object)filterOptions.query)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.type, (Object)filterOptions.type)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)filterOptions.status)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.year, (Object)filterOptions.year)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.genres, filterOptions.genres)) {
            return false;
        }
        return Intrinsics.areEqual(this.languages, filterOptions.languages);
    }

    public FilterOptions() {
        this(null, null, null, null, null, null, 63);
    }
}

