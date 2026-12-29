package com.darkdeveloper.kawaiianimes.ui.genres;

import app.cash.sqldelight.coroutines.FlowQuery;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: GenreCatalog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenreCatalogKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¨\u0006\b"}, d2 = {"observeGenreCatalog", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;", "database", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "genres", "Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nGenreCatalog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenreCatalog.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreCatalogKt\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,51:1\n49#2:52\n51#2:56\n45#3:53\n49#3:55\n105#4:54\n*S KotlinDebug\n*F\n+ 1 GenreCatalog.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreCatalogKt\n*L\n48#1:52\n48#1:56\n48#1:53\n48#1:55\n48#1:54\n*E\n"})
public final class GenreCatalogKt {
    private static Flow<List<GenreEntry>> observeGenreCatalog(KawaiiDatabase database, List<Genre> list) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(list, "genres");
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(database.getAnimeQueries().selectGenreLists()), Dispatchers.getIO());
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(new GenreCatalogKt$observeGenreCatalog$$inlined$map$1($this$unsafeTransform$iv$iv, list)), Dispatchers.getDefault());
    }
}
