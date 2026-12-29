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
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0016\u001a\u00020\rH\u00d6\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u00ca\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0018"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchItem;", "", "key", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;)V", "getKey", "()Ljava/lang/String;", "getAnime", "()Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "id", "", "getId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class SearchItem {
    private final String key;
    private final Anime anime;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SearchItem(String key, Anime anime) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        this.key = var1_1;
        this.anime = var2_2;
    }

    public final String getKey() {
        return this.key;
    }

    public final Anime getAnime() {
        return this.anime;
    }

    public final int getId() {
        return this.anime.getId();
    }

    private String component1() {
        return this.key;
    }

    private Anime component2() {
        return this.anime;
    }

    /*
     * WARNING - void declaration
     */
    private static SearchItem copy(String key, Anime anime) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        return new SearchItem(string2, (Anime)var1_1);
    }

    private static /* synthetic */ SearchItem copy$default$409b114d(SearchItem object, String object2, Anime anime, int n) {
        if ((n & 1) != 0) {
            object2 = ((SearchItem)object).key;
        }
        if ((n & 2) != 0) {
            anime = ((SearchItem)object).anime;
        }
        String string2 = object2;
        object2 = anime;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)string2, (String)"key");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"anime");
        return new SearchItem((String)object, (Anime)object2);
    }

    public final String toString() {
        return "SearchItem(key=" + this.key + ", anime=" + this.anime + ")";
    }

    public final int hashCode() {
        int n = this.key.hashCode();
        n = n * 31 + this.anime.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        SearchItem searchItem;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchItem)) {
            return false;
        }
        searchItem = searchItem;
        if (!Intrinsics.areEqual((Object)this.key, (Object)searchItem.key)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.anime, (Object)searchItem.anime);
    }
}

