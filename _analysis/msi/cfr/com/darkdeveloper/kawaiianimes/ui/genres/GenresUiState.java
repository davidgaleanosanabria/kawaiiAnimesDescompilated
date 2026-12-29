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
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0006H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000b\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresUiState;", "", "animes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "isLoading", "", "<init>", "(Ljava/util/List;Z)V", "getAnimes", "()Ljava/util/List;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class GenresUiState {
    private final List<Anime> animes;
    private final boolean isLoading;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private GenresUiState(List<Anime> animes, boolean isLoading) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(animes, (String)"animes");
        this.animes = var1_1;
        this.isLoading = var2_2;
    }

    public /* synthetic */ GenresUiState(List list, boolean bl, int n) {
        list = CollectionsKt.emptyList();
        this(list, true);
    }

    public final List<Anime> getAnimes() {
        return this.animes;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    private List<Anime> component1() {
        return this.animes;
    }

    private boolean component2() {
        return this.isLoading;
    }

    /*
     * WARNING - void declaration
     */
    public static GenresUiState copy(List<Anime> animes, boolean isLoading) {
        void var1_1;
        List<Anime> list;
        Intrinsics.checkNotNullParameter(animes, (String)"animes");
        return new GenresUiState(list, (boolean)var1_1);
    }

    public static /* synthetic */ GenresUiState copy$default$29de24e5(GenresUiState genresUiState, List list, boolean bl, int n) {
        list = genresUiState.animes;
        return GenresUiState.copy(list, true);
    }

    public final String toString() {
        return "GenresUiState(animes=" + this.animes + ", isLoading=" + this.isLoading + ")";
    }

    public final int hashCode() {
        int n = ((Object)this.animes).hashCode();
        n = n * 31 + Boolean.hashCode(this.isLoading);
        return n;
    }

    public final boolean equals(Object other) {
        GenresUiState genresUiState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenresUiState)) {
            return false;
        }
        genresUiState = genresUiState;
        if (!Intrinsics.areEqual(this.animes, genresUiState.animes)) {
            return false;
        }
        return this.isLoading == genresUiState.isLoading;
    }

    public GenresUiState() {
        this(null, false, 3);
    }
}

