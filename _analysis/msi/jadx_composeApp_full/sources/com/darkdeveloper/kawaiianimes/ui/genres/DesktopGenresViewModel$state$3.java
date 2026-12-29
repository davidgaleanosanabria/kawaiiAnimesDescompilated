package com.darkdeveloper.kawaiianimes.ui.genres;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: DesktopGenresViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModel$state$3.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresState;", "entries", "", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;", "text", ""})
@DebugMetadata(f = "DesktopGenresViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresViewModel$state$3", v = 2)
final class DesktopGenresViewModel$state$3 extends SuspendLambda implements Function3<List<? extends GenreEntry>, String, Continuation<? super DesktopGenresState>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ Object L$1;

    DesktopGenresViewModel$state$3(Continuation<? super DesktopGenresViewModel$state$3> continuation) {
        super(3, continuation);
    }

    private static Object invoke(List<GenreEntry> list, String p2, Continuation<? super DesktopGenresState> continuation) {
        DesktopGenresViewModel$state$3 desktopGenresViewModel$state$3 = new DesktopGenresViewModel$state$3(continuation);
        desktopGenresViewModel$state$3.L$0 = list;
        desktopGenresViewModel$state$3.L$1 = p2;
        return desktopGenresViewModel$state$3.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        List<GenreEntry> list = (List) this.L$0;
        String text = (String) this.L$1;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        return new DesktopGenresState(text, list, GenreFilter.INSTANCE.filter(list, text), GenreCounts.popular$default$1426f2e(GenreCounts.INSTANCE, list, 0, 2), true);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        DesktopGenresViewModel$state$3 desktopGenresViewModel$state$3 = new DesktopGenresViewModel$state$3((Continuation) p3);
        desktopGenresViewModel$state$3.L$0 = (List) p1;
        desktopGenresViewModel$state$3.L$1 = (String) p2;
        return desktopGenresViewModel$state$3.invokeSuspend(Unit.INSTANCE);
    }
}
