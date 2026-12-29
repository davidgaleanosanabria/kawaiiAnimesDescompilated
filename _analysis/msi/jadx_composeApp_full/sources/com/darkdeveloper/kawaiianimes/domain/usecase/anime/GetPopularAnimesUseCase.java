package com.darkdeveloper.kawaiianimes.domain.usecase.anime;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: AnimeUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/anime/GetPopularAnimesUseCase.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0000¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetPopularAnimesUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "limit", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class GetPopularAnimesUseCase {
    private final AnimeRepository repository;

    @JvmField
    private static int $stable;

    public GetPopularAnimesUseCase(AnimeRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    public final Flow<List<Anime>> invoke(int limit) {
        return this.repository.getPopular(limit);
    }

    private static /* synthetic */ Flow invoke$default$3ca0c608(GetPopularAnimesUseCase getPopularAnimesUseCase, int i, int i2) {
        if ((i2 & 1) != 0) {
            i = 20;
        }
        return getPopularAnimesUseCase.invoke(i);
    }
}
