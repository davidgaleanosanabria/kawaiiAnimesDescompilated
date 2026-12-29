package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.coroutines.FlowQuery;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: DesktopGenresViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/SqlGenreCountSource.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\n"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/genres/SqlGenreCountSource;", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreCountSource;", "database", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;)V", "observeGenreLists", "Lkotlinx/coroutines/flow/Flow;", "", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDesktopGenresViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopGenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/SqlGenreCountSource\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,84:1\n49#2:85\n51#2:89\n45#3:86\n49#3:88\n105#4:87\n*S KotlinDebug\n*F\n+ 1 DesktopGenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/SqlGenreCountSource\n*L\n33#1:85\n33#1:89\n33#1:86\n33#1:88\n33#1:87\n*E\n"})
public final class SqlGenreCountSource implements GenreCountSource {
    private final KawaiiDatabase database;

    @JvmField
    private static int $stable;

    public SqlGenreCountSource(KawaiiDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.database = database;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.genres.GenreCountSource
    public final Flow<List<String>> observeGenreLists() {
        Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(this.database.getAnimeQueries().selectGenreLists()), Dispatchers.getIO());
        return new SqlGenreCountSource$observeGenreLists$$inlined$map$1($this$unsafeTransform$iv$iv);
    }
}
