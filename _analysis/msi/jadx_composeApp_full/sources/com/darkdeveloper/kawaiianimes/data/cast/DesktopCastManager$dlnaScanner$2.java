package com.darkdeveloper.kawaiianimes.data.cast;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DesktopCastManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$dlnaScanner$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopCastManager$dlnaScanner$2 extends FunctionReferenceImpl implements SuspendFunction, Function2<String, Continuation<? super DesktopCastManager.DlnaDevice>, Object> {
    DesktopCastManager$dlnaScanner$2(DesktopCastManager desktopCastManager) {
        super(2, desktopCastManager, DesktopCastManager.class, "probeDevice", "probeDevice(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    private Object invoke(String p0, Continuation<? super DesktopCastManager.DlnaDevice> continuation) {
        return ((DesktopCastManager) ((CallableReference) this).receiver).probeDevice(p0, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object $completion) {
        return ((DesktopCastManager) ((CallableReference) this).receiver).probeDevice((String) p1, (Continuation) $completion);
    }
}
