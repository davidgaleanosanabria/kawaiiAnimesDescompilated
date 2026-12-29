/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.flow.Flow
 */
package com.darkdeveloper.kawaiianimes.domain.usecase.anime;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeRecommendationCandidate;
import com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007H\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/ObserveRecommendationCandidatesUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeRecommendationCandidate;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class ObserveRecommendationCandidatesUseCase {
    private final AnimeRepository repository;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ObserveRecommendationCandidatesUseCase(AnimeRepository repository) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)repository, (String)"repository");
        this.repository = var1_1;
    }

    public final Flow<List<AnimeRecommendationCandidate>> invoke() {
        return this.repository.observeRecommendationCandidates();
    }
}

