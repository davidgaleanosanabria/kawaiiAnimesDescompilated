package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenresViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenresUiState.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresUiState;", "", "animes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "isLoading", "", "<init>", "(Ljava/util/List;Z)V", "getAnimes", "()Ljava/util/List;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class GenresUiState {
    private final List<Anime> animes;
    private final boolean isLoading;

    @JvmField
    private static int $stable;

    private List<Anime> component1() {
        return this.animes;
    }

    private boolean component2() {
        return this.isLoading;
    }

    public static GenresUiState copy(List<Anime> animes, boolean isLoading) {
        Intrinsics.checkNotNullParameter(animes, "animes");
        return new GenresUiState(animes, isLoading);
    }

    public final String toString() {
        return "GenresUiState(animes=" + this.animes + ", isLoading=" + this.isLoading + ")";
    }

    public final int hashCode() {
        return (this.animes.hashCode() * 31) + Boolean.hashCode(this.isLoading);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenresUiState)) {
            return false;
        }
        GenresUiState genresUiState = (GenresUiState) other;
        return Intrinsics.areEqual(this.animes, genresUiState.animes) && this.isLoading == genresUiState.isLoading;
    }

    public GenresUiState() {
        this(null, false, 3);
    }

    private GenresUiState(List<Anime> list, boolean isLoading) {
        Intrinsics.checkNotNullParameter(list, "animes");
        this.animes = list;
        this.isLoading = isLoading;
    }

    public /* synthetic */ GenresUiState(List list, boolean z, int i) {
        this(CollectionsKt.emptyList(), true);
    }

    public final List<Anime> getAnimes() {
        return this.animes;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }
}
