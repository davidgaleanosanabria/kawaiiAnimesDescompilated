package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenreCatalog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenreEntry.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;", "", "genre", "Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;", "count", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;I)V", "getGenre", "()Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;", "getCount", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class GenreEntry {
    private final Genre genre;
    private final int count;

    @JvmField
    public static final int $stable = Genre.$stable;

    private Genre component1() {
        return this.genre;
    }

    private int component2() {
        return this.count;
    }

    private static GenreEntry copy(Genre genre, int count) {
        Intrinsics.checkNotNullParameter(genre, "genre");
        return new GenreEntry(genre, count);
    }

    public final String toString() {
        return "GenreEntry(genre=" + this.genre + ", count=" + this.count + ")";
    }

    public final int hashCode() {
        return (this.genre.hashCode() * 31) + Integer.hashCode(this.count);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenreEntry)) {
            return false;
        }
        GenreEntry genreEntry = (GenreEntry) other;
        return Intrinsics.areEqual(this.genre, genreEntry.genre) && this.count == genreEntry.count;
    }

    public GenreEntry(Genre genre, int count) {
        Intrinsics.checkNotNullParameter(genre, "genre");
        this.genre = genre;
        this.count = count;
    }

    public final Genre getGenre() {
        return this.genre;
    }

    public final int getCount() {
        return this.count;
    }

    private static /* synthetic */ GenreEntry copy$default$58e41aa9(GenreEntry genreEntry, Genre genre, int i, int i2) {
        if ((i2 & 1) != 0) {
            genre = genreEntry.genre;
        }
        if ((i2 & 2) != 0) {
            i = genreEntry.count;
        }
        Genre genre2 = genre;
        Intrinsics.checkNotNullParameter(genre2, "genre");
        return new GenreEntry(genre2, i);
    }
}
