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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: KeyboardDismiss.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/util/KeyboardDismissKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0007b\u0002\b\u0003¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"dismissKeyboardOnTapOutside", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nKeyboardDismiss.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyboardDismiss.kt\ncom/darkdeveloper/kawaiianimes/ui/util/KeyboardDismissKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,26:1\n75#2:27\n75#2:28\n1047#3,6:29\n*S KotlinDebug\n*F\n+ 1 KeyboardDismiss.kt\ncom/darkdeveloper/kawaiianimes/ui/util/KeyboardDismissKt\n*L\n16#1:27\n17#1:28\n19#1:29,6\n*E\n"})
public final class KeyboardDismissKt {
    @FunctionKeyMeta(key = 1514793305, startOffset = 557, endOffset = 913)
    @Composable
    public static final Modifier dismissKeyboardOnTapOutside(Modifier $this$dismissKeyboardOnTapOutside, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$dismissKeyboardOnTapOutside, "<this>");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1514793305, 0, -1, "com.darkdeveloper.kawaiianimes.ui.util.dismissKeyboardOnTapOutside (KeyboardDismiss.kt:14)");
        }
        CompositionLocal this_$iv = CompositionLocalsKt.getLocalFocusManager();
        final FocusManager focusManager = (FocusManager) $composer.consume(this_$iv);
        CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalSoftwareKeyboardController();
        final SoftwareKeyboardController keyboardController = (SoftwareKeyboardController) $composer.consume(this_$iv2);
        Modifier modifier = $this$dismissKeyboardOnTapOutside;
        FocusManager focusManager2 = focusManager;
        SoftwareKeyboardController softwareKeyboardController = keyboardController;
        boolean invalid$iv = $composer.changedInstance(focusManager) | $composer.changed(keyboardController);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.util.KeyboardDismissKt$dismissKeyboardOnTapOutside$1$1
                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                    FocusManager focusManager3 = focusManager;
                    SoftwareKeyboardController softwareKeyboardController2 = keyboardController;
                    Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v2) -> {
                        return invoke$lambda$0(r4, r5, v2);
                    }, continuation, 7, (Object) null);
                    return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                }

                private static final Unit invoke$lambda$0(FocusManager $focusManager, SoftwareKeyboardController $keyboardController, Offset it) {
                    FocusManager.clearFocus$default($focusManager, false, 1, (Object) null);
                    if ($keyboardController != null) {
                        $keyboardController.hide();
                    }
                    return Unit.INSTANCE;
                }
            };
            modifier = modifier;
            focusManager2 = focusManager2;
            softwareKeyboardController = softwareKeyboardController;
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        return SuspendingPointerInputFilterKt.pointerInput(modifier, focusManager2, softwareKeyboardController, (PointerInputEventHandler) obj);
    }
}
