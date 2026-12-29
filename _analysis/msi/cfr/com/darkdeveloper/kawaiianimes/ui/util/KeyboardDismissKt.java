/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.gestures.TapGestureDetectorKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.focus.FocusManager
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.input.pointer.PointerInputEventHandler
 *  androidx.compose.ui.input.pointer.PointerInputScope
 *  androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.platform.SoftwareKeyboardController
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.util;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardDismissKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0007b\u0002\b\u0003\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2={"dismissKeyboardOnTapOutside", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nKeyboardDismiss.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyboardDismiss.kt\ncom/darkdeveloper/kawaiianimes/ui/util/KeyboardDismissKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,26:1\n75#2:27\n75#2:28\n1047#3,6:29\n*S KotlinDebug\n*F\n+ 1 KeyboardDismiss.kt\ncom/darkdeveloper/kawaiianimes/ui/util/KeyboardDismissKt\n*L\n16#1:27\n17#1:28\n19#1:29,6\n*E\n"})
public final class KeyboardDismissKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1514793305, startOffset=557, endOffset=913)
    public static final Modifier dismissKeyboardOnTapOutside(Modifier $this$dismissKeyboardOnTapOutside, Composer $composer, int $changed) {
        void v3;
        Modifier $this$cache$iv;
        void this_$iv;
        Object this_$iv2;
        Intrinsics.checkNotNullParameter((Object)$this$dismissKeyboardOnTapOutside, (String)"<this>");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1514793305, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.util.dismissKeyboardOnTapOutside (KeyboardDismiss.kt:14)");
        }
        CompositionLocal compositionLocal = (CompositionLocal)CompositionLocalsKt.getLocalFocusManager();
        Object object = $composer;
        object = object.consume((CompositionLocal)this_$iv2);
        FocusManager focusManager = (FocusManager)object;
        object = (CompositionLocal)CompositionLocalsKt.getLocalSoftwareKeyboardController();
        this_$iv2 = $composer;
        this_$iv2 = this_$iv2.consume((CompositionLocal)this_$iv);
        SoftwareKeyboardController keyboardController = (SoftwareKeyboardController)this_$iv2;
        Object object2 = $this$dismissKeyboardOnTapOutside;
        FocusManager focusManager2 = focusManager;
        SoftwareKeyboardController softwareKeyboardController = keyboardController;
        $this$dismissKeyboardOnTapOutside = $composer;
        boolean invalid$iv = $composer.changedInstance((Object)focusManager) | $composer.changed((Object)keyboardController);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Modifier modifier;
            PointerInputEventHandler pointerInputEventHandler;
            SoftwareKeyboardController softwareKeyboardController2 = softwareKeyboardController;
            FocusManager focusManager3 = focusManager2;
            it$iv = object2;
            pointerInputEventHandler = new PointerInputEventHandler((FocusManager)pointerInputEventHandler, (SoftwareKeyboardController)compositionLocal){
                private /* synthetic */ FocusManager $focusManager;
                private /* synthetic */ SoftwareKeyboardController $keyboardController;
                {
                    void var2_2;
                    void var1_1;
                    this.$focusManager = var1_1;
                    this.$keyboardController = var2_2;
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
                    void var2_2;
                    Object object = TapGestureDetectorKt.detectTapGestures$default((PointerInputScope)$this$invoke, null, null, null, arg_0 -> dismissKeyboardOnTapOutside.1.1.invoke$lambda$0(this.$focusManager, this.$keyboardController, arg_0), (Continuation)var2_2, (int)7, null);
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Unit.INSTANCE;
                }

                /*
                 * WARNING - void declaration
                 */
                private static final Unit invoke$lambda$0(FocusManager $focusManager, SoftwareKeyboardController $keyboardController, Offset it) {
                    block0: {
                        void var1_1;
                        FocusManager.clearFocus$default((FocusManager)$focusManager, (boolean)false, (int)1, null);
                        void v0 = var1_1;
                        if (v0 == null) break block0;
                        v0.hide();
                    }
                    return Unit.INSTANCE;
                }
            };
            object2 = it$iv;
            focusManager2 = focusManager3;
            softwareKeyboardController = softwareKeyboardController2;
            PointerInputEventHandler value$iv = pointerInputEventHandler;
            modifier.updateRememberedValue((Object)value$iv);
            v3 = var1_1;
        } else {
            v3 = var1_1;
        }
        compositionLocal = (PointerInputEventHandler)v3;
        Modifier modifier = SuspendingPointerInputFilterKt.pointerInput((Modifier)object2, (Object)focusManager2, (Object)softwareKeyboardController, (PointerInputEventHandler)compositionLocal);
        return modifier;
    }
}

