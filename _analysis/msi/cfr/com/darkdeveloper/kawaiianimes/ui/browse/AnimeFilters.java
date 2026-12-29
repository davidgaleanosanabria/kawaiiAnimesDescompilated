/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeSort;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JA\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0014\u0010\u001f\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010!\u001a\u00020\"H\u00d6\u0081\u0004J\n\u0010#\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0016\u001a\u00020\u00178F\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018\u00ca\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006$"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeFilters;", "", "query", "", "sort", "Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;", "type", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "year", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;Ljava/lang/String;)V", "getQuery", "()Ljava/lang/String;", "getSort", "()Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;", "getType", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "getStatus", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "getYear", "isActive", "", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class AnimeFilters {
    private final String query;
    private final AnimeSort sort;
    private final AnimeType type;
    private final AnimeStatus status;
    private final String year;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    private AnimeFilters(String query, AnimeSort sort, AnimeType type, AnimeStatus status, String year) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)query, (String)"query");
        Intrinsics.checkNotNullParameter((Object)((Object)sort), (String)"sort");
        this.query = var1_1;
        this.sort = var2_2;
        this.type = var3_3;
        this.status = status;
        this.year = year;
    }

    public /* synthetic */ AnimeFilters(String string2, AnimeSort animeSort, AnimeType animeType, AnimeStatus animeStatus, String string3, int n) {
        if ((n & 1) != 0) {
            string2 = "";
        }
        if ((n & 2) != 0) {
            animeSort = AnimeSort.NameAsc;
        }
        this(string2, animeSort, null, null, null);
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
        return !StringsKt.isBlank((CharSequence)this.query) || this.type != null || this.status != null || this.year != null;
    }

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

    /*
     * WARNING - void declaration
     */
    private static AnimeFilters copy(String query, AnimeSort sort, AnimeType type, AnimeStatus status, String year) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)query, (String)"query");
        Intrinsics.checkNotNullParameter((Object)((Object)sort), (String)"sort");
        return new AnimeFilters(string2, (AnimeSort)var1_1, (AnimeType)var2_2, (AnimeStatus)var3_3, year);
    }

    public static /* synthetic */ AnimeFilters copy$default$64533c1a(AnimeFilters object, String object2, AnimeSort enum_, AnimeType enum_2, AnimeStatus object3, String string2, int n) {
        if ((n & 1) != 0) {
            object2 = ((AnimeFilters)object).query;
        }
        if ((n & 2) != 0) {
            enum_ = ((AnimeFilters)object).sort;
        }
        if ((n & 4) != 0) {
            enum_2 = ((AnimeFilters)object).type;
        }
        if ((n & 8) != 0) {
            object3 = ((AnimeFilters)object).status;
        }
        if ((n & 0x10) != 0) {
            string2 = ((AnimeFilters)object).year;
        }
        String string3 = object2;
        AnimeSort animeSort = enum_;
        AnimeType animeType = enum_2;
        AnimeStatus animeStatus = object3;
        object3 = string2;
        enum_2 = animeStatus;
        enum_ = animeType;
        object2 = animeSort;
        object = string3;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"query");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"sort");
        return new AnimeFilters((String)object, (AnimeSort)((Object)object2), (AnimeType)enum_, (AnimeStatus)enum_2, (String)object3);
    }

    public final String toString() {
        return "AnimeFilters(query=" + this.query + ", sort=" + this.sort + ", type=" + this.type + ", status=" + this.status + ", year=" + this.year + ")";
    }

    public final int hashCode() {
        int n = this.query.hashCode();
        n = n * 31 + this.sort.hashCode();
        n = n * 31 + (this.type == null ? 0 : this.type.hashCode());
        n = n * 31 + (this.status == null ? 0 : this.status.hashCode());
        n = n * 31 + (this.year == null ? 0 : this.year.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        AnimeFilters animeFilters;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimeFilters)) {
            return false;
        }
        animeFilters = animeFilters;
        if (!Intrinsics.areEqual((Object)this.query, (Object)animeFilters.query)) {
            return false;
        }
        if (this.sort != animeFilters.sort) {
            return false;
        }
        if (this.type != animeFilters.type) {
            return false;
        }
        if (this.status != animeFilters.status) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.year, (Object)animeFilters.year);
    }

    public AnimeFilters() {
        this(null, null, null, null, null, 31);
    }
}

