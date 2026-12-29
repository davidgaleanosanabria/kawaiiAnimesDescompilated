package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RevealWhenFocused.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/RevealWhenFocusedKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006²\u0006\n\u0010\u0007\u001a\u00020\bX\u008a\u008e\u0002"}, d2 = {"revealWhenFocused", "Landroidx/compose/ui/Modifier;", "focused", "", "marginPx", "", "KawaiiAnimesKMP:composeApp", "size", "Landroidx/compose/ui/unit/IntSize;"})
@SourceDebugExtension({"SMAP\nRevealWhenFocused.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RevealWhenFocused.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/RevealWhenFocusedKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,30:1\n85#2:31\n117#2,2:32\n1047#3,6:34\n1047#3,6:40\n1047#3,6:46\n1047#3,6:52\n*S KotlinDebug\n*F\n+ 1 RevealWhenFocused.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/RevealWhenFocusedKt\n*L\n20#1:31\n20#1:32,2\n19#1:34,6\n20#1:40,6\n21#1:46,6\n27#1:52,6\n*E\n"})
public final class RevealWhenFocusedKt {
    public static final Modifier revealWhenFocused(Modifier $this$revealWhenFocused, boolean focused, float marginPx) {
        Intrinsics.checkNotNullParameter($this$revealWhenFocused, "<this>");
        return ComposedModifierKt.composed$default($this$revealWhenFocused, (Function1) null, (v2, v3, v4) -> {
            return revealWhenFocused$lambda$0(r2, r3, v2, v3, v4);
        }, 1, (Object) null);
    }

    @FunctionKeyMeta(key = 203470076, startOffset = 813, endOffset = 1231)
    @Composable
    private static final Modifier revealWhenFocused$lambda$0(boolean $focused, float $marginPx, Modifier $this$composed, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter($this$composed, "$this$composed");
        $composer.startReplaceGroup(203470076);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(203470076, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.revealWhenFocused.<anonymous> (RevealWhenFocused.kt:18)");
        }
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = BringIntoViewRequesterKt.BringIntoViewRequester();
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        BringIntoViewRequester requester = (BringIntoViewRequester) obj;
        Object it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = SnapshotStateKt.mutableStateOf$default(IntSize.box-impl(IntSize.Companion.getZero-YbymL2g()), (SnapshotMutationPolicy) null, 2, (Object) null);
            $composer.updateRememberedValue(value$iv2);
            obj2 = value$iv2;
        } else {
            obj2 = it$iv2;
        }
        MutableState size$delegate = (MutableState) obj2;
        Object it$iv3 = Boolean.valueOf($focused);
        IntSize intSize = IntSize.box-impl(revealWhenFocused$lambda$0$2(size$delegate));
        boolean invalid$iv = $composer.changed($focused) | $composer.changedInstance(requester) | $composer.changed($marginPx);
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
            Object value$iv3 = (Function2) new RevealWhenFocusedKt$revealWhenFocused$1$1$1($focused, requester, $marginPx, size$delegate, null);
            it$iv3 = it$iv3;
            intSize = intSize;
            $composer.updateRememberedValue(value$iv3);
            obj3 = value$iv3;
        } else {
            obj3 = it$iv4;
        }
        EffectsKt.LaunchedEffect(it$iv3, intSize, (Function2) obj3, $composer, 0);
        Modifier modifier = $this$composed;
        Object it$iv5 = $composer.rememberedValue();
        if (it$iv5 == Composer.Companion.getEmpty()) {
            Object value$iv4 = (v1) -> {
                return revealWhenFocused$lambda$0$5$0(r0, v1);
            };
            modifier = modifier;
            $composer.updateRememberedValue(value$iv4);
            obj4 = value$iv4;
        } else {
            obj4 = it$iv5;
        }
        Modifier modifierBringIntoViewRequester = BringIntoViewRequesterKt.bringIntoViewRequester(OnRemeasuredModifierKt.onSizeChanged(modifier, (Function1) obj4), requester);
        $composer.endReplaceGroup();
        return modifierBringIntoViewRequester;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long revealWhenFocused$lambda$0$2(MutableState<IntSize> mutableState) {
        return ((IntSize) ((State) mutableState).getValue()).unbox-impl();
    }

    private static final void revealWhenFocused$lambda$0$3(MutableState<IntSize> mutableState, long j) {
        Object value$iv = IntSize.box-impl(j);
        mutableState.setValue(value$iv);
    }

    private static final Unit revealWhenFocused$lambda$0$5$0(MutableState $size$delegate, IntSize it) {
        $size$delegate.setValue(IntSize.box-impl(it.unbox-impl()));
        return Unit.INSTANCE;
    }
}
