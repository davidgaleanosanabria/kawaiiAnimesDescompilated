package com.darkdeveloper.kawaiianimes.ui.genres;

import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: DesktopGenresViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModel$state$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;", "it", ""})
@DebugMetadata(f = "DesktopGenresViewModel.kt", l = {55}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"$this$catch"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresViewModel$state$2", v = 2)
@SourceDebugExtension({"SMAP\nDesktopGenresViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopGenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModel$state$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1745#2:85\n1820#2,3:86\n*S KotlinDebug\n*F\n+ 1 DesktopGenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModel$state$2\n*L\n55#1:85\n55#1:86,3\n*E\n"})
final class DesktopGenresViewModel$state$2 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends GenreEntry>>, Throwable, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ DesktopGenresViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopGenresViewModel$state$2(DesktopGenresViewModel $receiver, Continuation<? super DesktopGenresViewModel$state$2> continuation) {
        super(3, continuation);
        this.this$0 = $receiver;
    }

    private Object invoke$65189443(FlowCollector<? super List<GenreEntry>> flowCollector, Continuation<? super Unit> continuation) {
        DesktopGenresViewModel$state$2 desktopGenresViewModel$state$2 = new DesktopGenresViewModel$state$2(this.this$0, continuation);
        desktopGenresViewModel$state$2.L$0 = flowCollector;
        return desktopGenresViewModel$state$2.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        FlowCollector $this$catch = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Iterable $this$map$iv = this.this$0.genres;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    Genre it = (Genre) item$iv$iv;
                    destination$iv$iv.add(new GenreEntry(it, 0));
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable($this$catch);
                this.label = 1;
                if ($this$catch.emit((List) destination$iv$iv, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        DesktopGenresViewModel$state$2 desktopGenresViewModel$state$2 = new DesktopGenresViewModel$state$2(this.this$0, (Continuation) p3);
        desktopGenresViewModel$state$2.L$0 = (FlowCollector) p1;
        return desktopGenresViewModel$state$2.invokeSuspend(Unit.INSTANCE);
    }
}
