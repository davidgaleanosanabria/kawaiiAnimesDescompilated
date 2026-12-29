package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AnimeListLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/AnimeFilters.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001f\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018Ê\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0002¨\u0006$"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeFilters;", "", "query", "", "sort", "Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;", "type", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "year", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;Ljava/lang/String;)V", "getQuery", "()Ljava/lang/String;", "getSort", "()Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;", "getType", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "getStatus", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "getYear", "isActive", "", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class AnimeFilters {
    private final String query;
    private final AnimeSort sort;
    private final AnimeType type;
    private final AnimeStatus status;
    private final String year;

    @JvmField
    public static final int $stable = 0;

    private String component1() {
        return this.query;
    }

    private AnimeSort component2() {
        return this.sort;
    }

    private AnimeType component3() {
        return this.type;
    }

    private AnimeStatus component4() {
        return this.status;
    }

    private String component5() {
        return this.year;
    }

    private static AnimeFilters copy(String query, AnimeSort sort, AnimeType type, AnimeStatus status, String year) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(sort, "sort");
        return new AnimeFilters(query, sort, type, status, year);
    }

    public final String toString() {
        return "AnimeFilters(query=" + this.query + ", sort=" + this.sort + ", type=" + this.type + ", status=" + this.status + ", year=" + this.year + ")";
    }

    public final int hashCode() {
        return (((((((this.query.hashCode() * 31) + this.sort.hashCode()) * 31) + (this.type == null ? 0 : this.type.hashCode())) * 31) + (this.status == null ? 0 : this.status.hashCode())) * 31) + (this.year == null ? 0 : this.year.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimeFilters)) {
            return false;
        }
        AnimeFilters animeFilters = (AnimeFilters) other;
        return Intrinsics.areEqual(this.query, animeFilters.query) && this.sort == animeFilters.sort && this.type == animeFilters.type && this.status == animeFilters.status && Intrinsics.areEqual(this.year, animeFilters.year);
    }

    public AnimeFilters() {
        this(null, null, null, null, null, 31);
    }

    private AnimeFilters(String query, AnimeSort sort, AnimeType type, AnimeStatus status, String year) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(sort, "sort");
        this.query = query;
        this.sort = sort;
        this.type = type;
        this.status = status;
        this.year = year;
    }

    public /* synthetic */ AnimeFilters(String str, AnimeSort animeSort, AnimeType animeType, AnimeStatus animeStatus, String str2, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? AnimeSort.NameAsc : animeSort, null, null, null);
    }

    public final String getQuery() {
        return this.query;
    }

    public final AnimeSort getSort() {
        return this.sort;
    }

    public final AnimeType getType() {
        return this.type;
    }

    public final AnimeStatus getStatus() {
        return this.status;
    }

    public final String getYear() {
        return this.year;
    }

    public final boolean isActive() {
        return (!(!StringsKt.isBlank(this.query)) && this.type == null && this.status == null && this.year == null) ? false : true;
    }

    public static /* synthetic */ AnimeFilters copy$default$64533c1a(AnimeFilters animeFilters, String str, AnimeSort animeSort, AnimeType animeType, AnimeStatus animeStatus, String str2, int i) {
        if ((i & 1) != 0) {
            str = animeFilters.query;
        }
        if ((i & 2) != 0) {
            animeSort = animeFilters.sort;
        }
        if ((i & 4) != 0) {
            animeType = animeFilters.type;
        }
        if ((i & 8) != 0) {
            animeStatus = animeFilters.status;
        }
        if ((i & 16) != 0) {
            str2 = animeFilters.year;
        }
        String str3 = str;
        AnimeSort animeSort2 = animeSort;
        Intrinsics.checkNotNullParameter(str3, "query");
        Intrinsics.checkNotNullParameter(animeSort2, "sort");
        return new AnimeFilters(str3, animeSort2, animeType, animeStatus, str2);
    }
}
