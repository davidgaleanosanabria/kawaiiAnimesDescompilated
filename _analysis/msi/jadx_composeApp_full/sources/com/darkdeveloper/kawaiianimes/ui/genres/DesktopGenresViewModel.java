package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import com.darkdeveloper.kawaiianimes.domain.model.GenreKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DesktopGenresViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010Ê\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModel;", "Landroidx/lifecycle/ViewModel;", "source", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreCountSource;", "genres", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreCountSource;Ljava/util/List;)V", "query", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "setQuery", "", "text", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDesktopGenresViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopGenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n49#2:85\n51#2:89\n45#3:86\n49#3:88\n105#4:87\n1745#5:90\n1820#5,3:91\n*S KotlinDebug\n*F\n+ 1 DesktopGenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModel\n*L\n52#1:85\n52#1:89\n52#1:86\n52#1:88\n52#1:87\n68#1:90\n68#1:91,3\n*E\n"})
public final class DesktopGenresViewModel extends ViewModel {
    private static final Companion Companion = null;
    private final List<Genre> genres;
    private final MutableStateFlow<String> query;
    private final StateFlow<DesktopGenresState> state;

    @JvmField
    private static int $stable;

    @Deprecated
    private static long STOP_TIMEOUT_MS = 5000;

    static {
        new Companion((byte) 0);
    }

    private DesktopGenresViewModel(GenreCountSource source, List<Genre> list) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(list, "genres");
        this.genres = list;
        this.query = StateFlowKt.MutableStateFlow("");
        Flow flowCombine = FlowKt.combine(FlowKt.catch(FlowKt.flowOn(FlowKt.distinctUntilChanged(new DesktopGenresViewModel$special$$inlined$map$1(source.observeGenreLists(), this)), Dispatchers.getDefault()), new DesktopGenresViewModel$state$2(this, null)), this.query, new DesktopGenresViewModel$state$3(null));
        CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 5000L, 0L, 2, (Object) null);
        Iterable $this$map$iv = this.genres;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Genre it = (Genre) item$iv$iv;
            destination$iv$iv.add(new GenreEntry(it, 0));
        }
        ArrayList arrayList = (List) destination$iv$iv;
        Iterable $this$map$iv2 = this.genres;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Genre it2 = (Genre) item$iv$iv2;
            destination$iv$iv2.add(new GenreEntry(it2, 0));
        }
        this.state = FlowKt.stateIn(flowCombine, viewModelScope, sharingStartedWhileSubscribed$default, new DesktopGenresState(null, arrayList, (List) destination$iv$iv2, null, false, 25));
    }

    public /* synthetic */ DesktopGenresViewModel(GenreCountSource genreCountSource, List list, int i) {
        this(genreCountSource, GenreKt.getGeneros());
    }

    public final StateFlow<DesktopGenresState> getState() {
        return this.state;
    }

    public final void setQuery(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.query.setValue(text);
    }

    /* JADX INFO: compiled from: DesktopGenresViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModel$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModel$Companion;", "", "<init>", "()V", "STOP_TIMEOUT_MS", "", "KawaiiAnimesKMP:composeApp"})
    private static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }
}
