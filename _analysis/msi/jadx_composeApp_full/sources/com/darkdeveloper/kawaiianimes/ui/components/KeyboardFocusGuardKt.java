package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.WindowInfo;
import java.awt.Frame;
import java.awt.Window;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: KeyboardFocusGuard.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/KeyboardFocusGuardKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002\u001a+\u0010\u0007\u001a\u00020\b*\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007b\u0002\b\u000e¢\u0006\u0002\u0010\r\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\fX\u008a\u008e\u0002"}, d2 = {"FOCUS_RETRIES", "", "FOCUS_RETRY_MS", "", "AWT_FOCUS_CHECKS", "mainFrame", "Ljava/awt/Frame;", "keyboardFocusGuard", "Landroidx/compose/ui/Modifier;", "refocusOn", "", "enabled", "", "(Landroidx/compose/ui/Modifier;Ljava/lang/Object;ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp", "hasFocus"})
@SourceDebugExtension({"SMAP\nKeyboardFocusGuard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyboardFocusGuard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/KeyboardFocusGuardKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,56:1\n4253#2,12:57\n296#3,2:69\n1047#4,6:71\n1047#4,6:77\n1047#4,6:84\n1047#4,6:90\n1047#4,6:96\n75#5:83\n85#6:102\n117#6,2:103\n*S KotlinDebug\n*F\n+ 1 KeyboardFocusGuard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/KeyboardFocusGuardKt\n*L\n26#1:57,12\n26#1:69,2\n30#1:71,6\n31#1:77,6\n33#1:84,6\n43#1:90,6\n53#1:96,6\n32#1:83\n31#1:102\n31#1:103,2\n*E\n"})
public final class KeyboardFocusGuardKt {
    private static final int FOCUS_RETRIES = 40;
    private static final long FOCUS_RETRY_MS = 50;
    private static final int AWT_FOCUS_CHECKS = 10;

    private static final Frame mainFrame() {
        Object obj;
        Window[] windows = Window.getWindows();
        Intrinsics.checkNotNullExpressionValue(windows, "getWindows(...)");
        Window[] windowArr = windows;
        Collection destination$iv$iv = new ArrayList();
        for (Window window : windowArr) {
            if (window instanceof Frame) {
                destination$iv$iv.add(window);
            }
        }
        for (Object element$iv : (List) destination$iv$iv) {
            Frame it = (Frame) element$iv;
            if (Intrinsics.areEqual(it.getTitle(), "KawaiiAnimes") && it.isShowing()) {
                obj = element$iv;
                return (Frame) obj;
            }
        }
        obj = null;
        return (Frame) obj;
    }

    @FunctionKeyMeta(key = 731214188, startOffset = 1013, endOffset = 2107)
    @Composable
    public static final Modifier keyboardFocusGuard(Modifier $this$keyboardFocusGuard, Object refocusOn, boolean enabled, Composer $composer, int $changed, int i) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Intrinsics.checkNotNullParameter($this$keyboardFocusGuard, "<this>");
        if ((i & 1) != 0) {
            refocusOn = Unit.INSTANCE;
        }
        if ((i & 2) != 0) {
            enabled = true;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(731214188, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.keyboardFocusGuard (KeyboardFocusGuard.kt:28)");
        }
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new FocusRequester();
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        FocusRequester requester = (FocusRequester) obj;
        Object it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
            $composer.updateRememberedValue(value$iv2);
            obj2 = value$iv2;
        } else {
            obj2 = it$iv2;
        }
        MutableState hasFocus$delegate = (MutableState) obj2;
        CompositionLocal this_$iv = CompositionLocalsKt.getLocalWindowInfo();
        boolean windowFocused = ((WindowInfo) $composer.consume(this_$iv)).isWindowFocused();
        Object it$iv3 = Boolean.valueOf(windowFocused);
        Object obj6 = refocusOn;
        Boolean boolValueOf = Boolean.valueOf(enabled);
        boolean invalid$iv = (((($changed & 896) ^ 384) > 256 && $composer.changed(enabled)) || ($changed & 384) == 256) | $composer.changed(windowFocused);
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
            Object value$iv3 = (Function2) new KeyboardFocusGuardKt$keyboardFocusGuard$1$1(enabled, windowFocused, null);
            it$iv3 = it$iv3;
            obj6 = obj6;
            boolValueOf = boolValueOf;
            $composer.updateRememberedValue(value$iv3);
            obj3 = value$iv3;
        } else {
            obj3 = it$iv4;
        }
        EffectsKt.LaunchedEffect(it$iv3, obj6, boolValueOf, (Function2) obj3, $composer, (112 & $changed) | (896 & $changed));
        Object it$iv5 = refocusOn;
        Boolean boolValueOf2 = Boolean.valueOf(keyboardFocusGuard$lambda$2(hasFocus$delegate));
        Boolean boolValueOf3 = Boolean.valueOf(enabled);
        boolean invalid$iv2 = ((($changed & 896) ^ 384) > 256 && $composer.changed(enabled)) || ($changed & 384) == 256;
        Object it$iv6 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv6 == Composer.Companion.getEmpty()) {
            Object value$iv4 = (Function2) new KeyboardFocusGuardKt$keyboardFocusGuard$2$1(enabled, hasFocus$delegate, requester, null);
            it$iv5 = it$iv5;
            boolValueOf2 = boolValueOf2;
            boolValueOf3 = boolValueOf3;
            $composer.updateRememberedValue(value$iv4);
            obj4 = value$iv4;
        } else {
            obj4 = it$iv6;
        }
        EffectsKt.LaunchedEffect(it$iv5, boolValueOf2, boolValueOf3, (Function2) obj4, $composer, (14 & ($changed >> 3)) | (896 & $changed));
        Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester($this$keyboardFocusGuard, requester);
        Object it$iv7 = $composer.rememberedValue();
        if (it$iv7 == Composer.Companion.getEmpty()) {
            Object value$iv5 = (v1) -> {
                return keyboardFocusGuard$lambda$6$0(r0, v1);
            };
            modifierFocusRequester = modifierFocusRequester;
            $composer.updateRememberedValue(value$iv5);
            obj5 = value$iv5;
        } else {
            obj5 = it$iv7;
        }
        return FocusableKt.focusable$default(FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) obj5), false, (MutableInteractionSource) null, 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean keyboardFocusGuard$lambda$2(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void keyboardFocusGuard$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Unit keyboardFocusGuard$lambda$6$0(MutableState $hasFocus$delegate, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $hasFocus$delegate.setValue(Boolean.valueOf(it.isFocused()));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Frame access$mainFrame() {
        Object obj;
        Window[] windows = Window.getWindows();
        Intrinsics.checkNotNullExpressionValue(windows, "getWindows(...)");
        Window[] windowArr = windows;
        ArrayList arrayList = new ArrayList();
        for (Window window : windowArr) {
            if (window instanceof Frame) {
                arrayList.add(window);
            }
        }
        for (Object obj2 : arrayList) {
            Frame frame = (Frame) obj2;
            if (Intrinsics.areEqual(frame.getTitle(), "KawaiiAnimes") && frame.isShowing()) {
                obj = obj2;
                return (Frame) obj;
            }
        }
        obj = null;
        return (Frame) obj;
    }
}
