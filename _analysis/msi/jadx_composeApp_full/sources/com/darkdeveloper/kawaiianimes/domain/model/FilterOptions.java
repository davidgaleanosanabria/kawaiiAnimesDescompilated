package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FilterOptions.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/FilterOptions.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\\\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001¢\u0006\u0002\u0010\"J\u0014\u0010#\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aÊ\u0001\f\b(\u0012\b\b)\u0012\u0004\b\u0003\u0010\u0002¨\u0006'"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "", "query", "", "type", "status", "", "year", "genres", "", "languages", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getQuery", "()Ljava/lang/String;", "getType", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getYear", "getGenres", "()Ljava/util/List;", "getLanguages", "hasActiveFilters", "", "getHasActiveFilters", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class FilterOptions {
    private final String query;
    private final String type;
    private final Integer status;
    private final String year;
    private final List<String> genres;
    private final List<String> languages;

    @JvmField
    public static final int $stable = 0;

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

    private static FilterOptions copy(String query, String type, Integer status, String year, List<String> genres, List<String> languages) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(genres, "genres");
        Intrinsics.checkNotNullParameter(languages, "languages");
        return new FilterOptions(query, type, status, year, genres, languages);
    }

    public final String toString() {
        return "FilterOptions(query=" + this.query + ", type=" + this.type + ", status=" + this.status + ", year=" + this.year + ", genres=" + this.genres + ", languages=" + this.languages + ")";
    }

    public final int hashCode() {
        return (((((((((this.query.hashCode() * 31) + (this.type == null ? 0 : this.type.hashCode())) * 31) + (this.status == null ? 0 : this.status.hashCode())) * 31) + (this.year == null ? 0 : this.year.hashCode())) * 31) + this.genres.hashCode()) * 31) + this.languages.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterOptions)) {
            return false;
        }
        FilterOptions filterOptions = (FilterOptions) other;
        return Intrinsics.areEqual(this.query, filterOptions.query) && Intrinsics.areEqual(this.type, filterOptions.type) && Intrinsics.areEqual(this.status, filterOptions.status) && Intrinsics.areEqual(this.year, filterOptions.year) && Intrinsics.areEqual(this.genres, filterOptions.genres) && Intrinsics.areEqual(this.languages, filterOptions.languages);
    }

    public FilterOptions() {
        this(null, null, null, null, null, null, 63);
    }

    private FilterOptions(String query, String type, Integer status, String year, List<String> list, List<String> list2) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(list, "genres");
        Intrinsics.checkNotNullParameter(list2, "languages");
        this.query = query;
        this.type = type;
        this.status = status;
        this.year = year;
        this.genres = list;
        this.languages = list2;
    }

    public /* synthetic */ FilterOptions(String str, String str2, Integer num, String str3, List list, List list2, int i) {
        this("", null, null, null, CollectionsKt.emptyList(), CollectionsKt.emptyList());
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
        if (this.type != null || this.status != null || this.year != null) {
            return true;
        }
        if (!this.genres.isEmpty()) {
            return true;
        }
        return !this.languages.isEmpty();
    }

    public static /* synthetic */ FilterOptions copy$default$22fbc995(FilterOptions filterOptions, String str, String str2, Integer num, String str3, List list, List list2, int i) {
        if ((i & 1) != 0) {
            str = filterOptions.query;
        }
        if ((i & 2) != 0) {
            str2 = filterOptions.type;
        }
        if ((i & 4) != 0) {
            num = filterOptions.status;
        }
        if ((i & 8) != 0) {
            str3 = filterOptions.year;
        }
        if ((i & 16) != 0) {
            list = filterOptions.genres;
        }
        if ((i & 32) != 0) {
            list2 = filterOptions.languages;
        }
        String str4 = str;
        List list3 = list;
        List list4 = list2;
        Intrinsics.checkNotNullParameter(str4, "query");
        Intrinsics.checkNotNullParameter(list3, "genres");
        Intrinsics.checkNotNullParameter(list4, "languages");
        return new FilterOptions(str4, str2, num, str3, list3, list4);
    }
}
