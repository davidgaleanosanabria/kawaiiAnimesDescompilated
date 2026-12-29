package com.darkdeveloper.kawaiianimes.ui.components;

import java.awt.Frame;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: KeyboardFocusGuard.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/KeyboardFocusGuardKt$keyboardFocusGuard$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "KeyboardFocusGuard.kt", l = {36}, nl = {37}, i = {0}, s = {"I$2"}, n = {"it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt$keyboardFocusGuard$1$1", v = 2)
final class KeyboardFocusGuardKt$keyboardFocusGuard$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int I$0;
    private int I$1;
    private int I$2;
    private int label;
    private /* synthetic */ boolean $enabled;
    private /* synthetic */ boolean $windowFocused;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KeyboardFocusGuardKt$keyboardFocusGuard$1$1(boolean $enabled, boolean $windowFocused, Continuation<? super KeyboardFocusGuardKt$keyboardFocusGuard$1$1> continuation) {
        super(2, continuation);
        this.$enabled = $enabled;
        this.$windowFocused = $windowFocused;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new KeyboardFocusGuardKt$keyboardFocusGuard$1$1(this.$enabled, this.$windowFocused, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    /* JADX WARN: Code duplicated, block: B:15:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0083  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0096 -> B:11:0x003b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r10 = r0
            r0 = r6
            int r0 = r0.label
            switch(r0) {
                case 0: goto L20;
                case 1: goto L65;
                default: goto La0;
            }
        L20:
            r0 = r7
            kotlin.ResultKt.throwOnFailure(r0)
            r0 = r6
            boolean r0 = r0.$enabled
            if (r0 == 0) goto L32
            r0 = r6
            boolean r0 = r0.$windowFocused
            if (r0 != 0) goto L36
        L32:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L36:
            r0 = 10
            r8 = r0
            r0 = 0
            r9 = r0
        L3b:
            r0 = r9
            r1 = r8
            if (r0 >= r1) goto L9c
            r0 = r9
            r7 = r0
            r0 = 50
            r1 = r6
            r2 = r1
            r3 = r8
            r2.I$0 = r3
            r2 = r6
            r3 = r9
            r2.I$1 = r3
            r2 = r6
            r3 = r7
            r2.I$2 = r3
            r2 = r6
            r3 = 1
            r2.label = r3
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r1)
            r1 = r10
            if (r0 != r1) goto L78
            r0 = r10
            return r0
        L65:
            r0 = r6
            int r0 = r0.I$2
            r0 = r6
            int r0 = r0.I$1
            r9 = r0
            r0 = r6
            int r0 = r0.I$0
            r8 = r0
            r0 = r7
            kotlin.ResultKt.throwOnFailure(r0)
        L78:
            java.awt.Frame r0 = com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt.access$mainFrame()
            r1 = r0
            if (r1 != 0) goto L83
        L80:
            goto L96
        L83:
            r7 = r0
            java.awt.KeyboardFocusManager r0 = java.awt.KeyboardFocusManager.getCurrentKeyboardFocusManager()
            java.awt.Component r0 = r0.getFocusOwner()
            if (r0 != 0) goto L96
            r0 = r7
            java.lang.Object r0 = () -> { // java.lang.Runnable.run():void
                invokeSuspend$lambda$0$0(r0);
            }
            javax.swing.SwingUtilities.invokeLater(r0)
        L96:
            int r9 = r9 + 1
            goto L3b
        L9c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La0:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r1 = r0
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt$keyboardFocusGuard$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    private static final void invokeSuspend$lambda$0$0(Frame $frame) {
        $frame.requestFocusInWindow();
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
