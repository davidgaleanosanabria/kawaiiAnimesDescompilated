package com.darkdeveloper.kawaiianimes.ui.player.screen;

import java.awt.Container;
import java.util.concurrent.atomic.AtomicReference;
import javax.swing.JWindow;
import javax.swing.SwingUtilities;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PlayerScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$23$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PlayerScreen.desktop.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$23$1", v = 2)
final class PlayerScreen_desktopKt$PlayerScreen$23$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ boolean $showLoading;
    private /* synthetic */ boolean $isTransitioning;
    private /* synthetic */ AtomicReference<JWindow> $loadingWindowRef;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PlayerScreen_desktopKt$PlayerScreen$23$1(boolean $showLoading, boolean $isTransitioning, AtomicReference<JWindow> atomicReference, Continuation<? super PlayerScreen_desktopKt$PlayerScreen$23$1> continuation) {
        super(2, continuation);
        this.$showLoading = $showLoading;
        this.$isTransitioning = $isTransitioning;
        this.$loadingWindowRef = atomicReference;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new PlayerScreen_desktopKt$PlayerScreen$23$1(this.$showLoading, this.$isTransitioning, this.$loadingWindowRef, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (!this.$showLoading && !this.$isTransitioning) {
            AtomicReference<JWindow> atomicReference = this.$loadingWindowRef;
            SwingUtilities.invokeLater(() -> {
                invokeSuspend$lambda$0(r0);
            });
        }
        return Unit.INSTANCE;
    }

    private static final void invokeSuspend$lambda$0(AtomicReference $loadingWindowRef) {
        JWindow lw = (JWindow) $loadingWindowRef.getAndSet(null);
        if (lw != null) {
            lw.setVisible(false);
            Container contentPane = lw.getContentPane();
            if (contentPane != null) {
                contentPane.removeAll();
            }
            lw.dispose();
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
