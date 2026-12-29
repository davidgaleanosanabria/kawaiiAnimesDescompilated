package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchItem.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchItem;", "", "key", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;)V", "getKey", "()Ljava/lang/String;", "getAnime", "()Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "id", "", "getId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SearchItem {
    private final String key;
    private final Anime anime;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.key;
    }

    private Anime component2() {
        return this.anime;
    }

    private static SearchItem copy(String key, Anime anime) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(anime, "anime");
        return new SearchItem(key, anime);
    }

    public final String toString() {
        return "SearchItem(key=" + this.key + ", anime=" + this.anime + ")";
    }

    public final int hashCode() {
        return (this.key.hashCode() * 31) + this.anime.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchItem)) {
            return false;
        }
        SearchItem searchItem = (SearchItem) other;
        return Intrinsics.areEqual(this.key, searchItem.key) && Intrinsics.areEqual(this.anime, searchItem.anime);
    }

    static {
        int i = Anime.$stable;
    }

    public SearchItem(String key, Anime anime) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(anime, "anime");
        this.key = key;
        this.anime = anime;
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

    private static /* synthetic */ SearchItem copy$default$409b114d(SearchItem searchItem, String str, Anime anime, int i) {
        if ((i & 1) != 0) {
            str = searchItem.key;
        }
        if ((i & 2) != 0) {
            anime = searchItem.anime;
        }
        String str2 = str;
        Anime anime2 = anime;
        Intrinsics.checkNotNullParameter(str2, "key");
        Intrinsics.checkNotNullParameter(anime2, "anime");
        return new SearchItem(str2, anime2);
    }
}
