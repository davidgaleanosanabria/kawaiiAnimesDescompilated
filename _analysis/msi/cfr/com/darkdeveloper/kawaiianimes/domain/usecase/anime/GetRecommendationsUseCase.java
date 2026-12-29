/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.usecase.anime;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository;
import com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J6\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\nH\u0086B\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0010"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRecommendationsUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;)V", "invoke", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "animeId", "", "genre1", "", "genre2", "limit", "(ILjava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class GetRecommendationsUseCase {
    private final AnimeRepository repository;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public GetRecommendationsUseCase(AnimeRepository repository) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)repository, (String)"repository");
        this.repository = var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private Object invoke(int animeId, String genre1, String genre2, int limit, Continuation<? super List<Anime>> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return this.repository.getRecommendations((int)var1_1, (String)var2_2, (String)var3_3, limit, $completion);
    }

    public static /* synthetic */ Object invoke$default$42526c1$7575258c(GetRecommendationsUseCase getRecommendationsUseCase, int n, String string2, String string3, int n2, AnimeDetailViewModel.loadExtras.1 var5_5, int n3) {
        n2 = 10;
        return getRecommendationsUseCase.repository.getRecommendations(n, string2, string3, n2, (Continuation<? super List<Anime>>)var5_5);
    }
}

