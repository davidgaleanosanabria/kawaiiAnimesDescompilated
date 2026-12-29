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
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005JV\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0086\u0002\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/SearchAdvancedUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "query", "", "type", "status", "", "year", "genre", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class SearchAdvancedUseCase {
    private final AnimeRepository repository;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SearchAdvancedUseCase(AnimeRepository repository) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)repository, (String)"repository");
        this.repository = var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private Flow<List<Anime>> invoke(String query, String type, Integer status, String year, String genre) {
        void var3_3;
        void var2_2;
        void var1_1;
        return this.repository.searchAdvanced((String)var1_1, (String)var2_2, (Integer)var3_3, year, genre);
    }

    private static /* synthetic */ Flow invoke$default$6a675c54(SearchAdvancedUseCase searchAdvancedUseCase, String string2, String string3, Integer n, String string4, String string5, int n2) {
        if ((n2 & 1) != 0) {
            string2 = null;
        }
        if ((n2 & 2) != 0) {
            string3 = null;
        }
        if ((n2 & 4) != 0) {
            n = null;
        }
        if ((n2 & 8) != 0) {
            string4 = null;
        }
        if ((n2 & 0x10) != 0) {
            string5 = null;
        }
        return searchAdvancedUseCase.repository.searchAdvanced(string2, string3, n, string4, string5);
    }
}

