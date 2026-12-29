/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.relocation.BringIntoViewRequester
 *  androidx.compose.foundation.relocation.BringIntoViewRequesterKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.geometry.Rect
 *  androidx.compose.ui.layout.OnRemeasuredModifierKt
 *  androidx.compose.ui.unit.IntSize
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u00a8\u0006\u0006\u00b2\u0006\n\u0010\u0007\u001a\u00020\bX\u008a\u008e\u0002"}, d2={"revealWhenFocused", "Landroidx/compose/ui/Modifier;", "focused", "", "marginPx", "", "KawaiiAnimesKMP:composeApp", "size", "Landroidx/compose/ui/unit/IntSize;"})
@SourceDebugExtension(value={"SMAP\nRevealWhenFocused.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RevealWhenFocused.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/RevealWhenFocusedKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,30:1\n85#2:31\n117#2,2:32\n1047#3,6:34\n1047#3,6:40\n1047#3,6:46\n1047#3,6:52\n*S KotlinDebug\n*F\n+ 1 RevealWhenFocused.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/RevealWhenFocusedKt\n*L\n20#1:31\n20#1:32,2\n19#1:34,6\n20#1:40,6\n21#1:46,6\n27#1:52,6\n*E\n"})
public final class RevealWhenFocusedKt {
    /*
     * WARNING - void declaration
     */
    public static final Modifier revealWhenFocused(Modifier $this$revealWhenFocused, boolean focused, float marginPx) {
        void var2_2;
        void var1_1;
        Modifier modifier;
        Intrinsics.checkNotNullParameter((Object)$this$revealWhenFocused, (String)"<this>");
        return ComposedModifierKt.composed$default((Modifier)modifier, null, (arg_0, arg_1, arg_2) -> RevealWhenFocusedKt.revealWhenFocused$lambda$0((boolean)var1_1, (float)var2_2, arg_0, arg_1, arg_2), (int)1, null);
    }

    private static final long revealWhenFocused$lambda$0$2(MutableState<IntSize> $size$delegate) {
        State state2 = (State)$size$delegate;
        return ((IntSize)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final void revealWhenFocused$lambda$0$3(MutableState<IntSize> $size$delegate, long l) {
        void var1_2;
        MutableState<IntSize> mutableState;
        IntSize value$iv = IntSize.box-impl((long)l);
        mutableState.setValue((Object)var1_2);
    }

    private static final Unit revealWhenFocused$lambda$0$5$0(MutableState $size$delegate, IntSize it) {
        IntSize intSize;
        long l = intSize.unbox-impl();
        MutableState mutableState = $size$delegate;
        intSize = IntSize.box-impl((long)l);
        mutableState.setValue((Object)intSize);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=203470076, startOffset=813, endOffset=1231)
    private static final Modifier revealWhenFocused$lambda$0(boolean $focused2, float $marginPx, Modifier $this$composed, Composer $composer, int $changed) {
        void var3_5;
        Object object;
        void var2_4;
        Object object2;
        Object object3;
        BringIntoViewRequester bringIntoViewRequester;
        Object object4;
        Composer $this$cache$iv;
        Object it$iv;
        Intrinsics.checkNotNullParameter((Object)$this$composed, (String)"$this$composed");
        $composer.startReplaceGroup(203470076);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)203470076, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.revealWhenFocused.<anonymous> (RevealWhenFocused.kt:18)");
        }
        if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
            BringIntoViewRequester value$iv = BringIntoViewRequesterKt.BringIntoViewRequester();
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object4 = value$iv;
        } else {
            object4 = it$iv;
        }
        BringIntoViewRequester requester = bringIntoViewRequester = (BringIntoViewRequester)object4;
        $this$cache$iv = $composer;
        Object it$iv2 = $this$cache$iv.rememberedValue();
        if (it$iv2 == Composer.Companion.getEmpty()) {
            MutableState value$iv = SnapshotStateKt.mutableStateOf$default((Object)IntSize.box-impl((long)IntSize.Companion.getZero-YbymL2g()), null, (int)2, null);
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object3 = value$iv;
        } else {
            object3 = it$iv2;
        }
        $this$cache$iv = (MutableState)object3;
        MutableState size$delegate = $this$cache$iv;
        Object object5 = $focused2;
        IntSize intSize = IntSize.box-impl((long)RevealWhenFocusedKt.revealWhenFocused$lambda$0$2((MutableState<IntSize>)size$delegate));
        $this$cache$iv = $composer;
        boolean invalid$iv2 = $composer.changed($focused2) | $composer.changedInstance((Object)requester) | $composer.changed($marginPx);
        it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            void value$iv;
            void var1_3;
            IntSize invalid$iv2 = intSize;
            it$iv2 = object5;
            Function2 $focused2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($focused2, requester, (float)var1_3, (MutableState<IntSize>)size$delegate, null){
                private int label;
                private /* synthetic */ boolean $focused;
                private /* synthetic */ BringIntoViewRequester $requester;
                private /* synthetic */ float $marginPx;
                private /* synthetic */ MutableState<IntSize> $size$delegate;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$focused = var1_1;
                    this.$requester = var2_2;
                    this.$marginPx = var3_3;
                    this.$size$delegate = $size$delegate;
                    super(2, $completion);
                }

                /*
                 * WARNING - void declaration
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public final Object invokeSuspend(Object $result) {
                    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            if (!this.$focused || IntSize.equals-impl0((long)RevealWhenFocusedKt.access$revealWhenFocused$lambda$0$2(this.$size$delegate), (long)IntSize.Companion.getZero-YbymL2g())) return Unit.INSTANCE;
                            long l = RevealWhenFocusedKt.access$revealWhenFocused$lambda$0$2(this.$size$delegate);
                            long l2 = l;
                            long l3 = l;
                            l3 = l2 = RevealWhenFocusedKt.access$revealWhenFocused$lambda$0$2(this.$size$delegate);
                            this.label = 1;
                            if (this.$requester.bringIntoView(new Rect(-this.$marginPx, -this.$marginPx, (float)((int)(l >> 32)) + this.$marginPx, (float)((int)l2) + this.$marginPx), (Continuation)this) != object) return Unit.INSTANCE;
                            return object;
                        }
                        case 1: {
                            void var1_1;
                            ResultKt.throwOnFailure((Object)var1_1);
                            return Unit.INSTANCE;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                /*
                 * WARNING - void declaration
                 */
                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                    void var2_2;
                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                }

                /*
                 * WARNING - void declaration
                 */
                private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                    void var2_2;
                    void var1_1;
                    return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                }
            };
            object5 = it$iv2;
            intSize = invalid$iv2;
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object2 = value$iv;
        } else {
            object2 = it$iv2;
        }
        Function2 function2 = (Function2)object2;
        EffectsKt.LaunchedEffect((Object)object5, (Object)intSize, (Function2)function2, (Composer)$composer, (int)0);
        Object object6 = var2_4;
        Composer $this$cache$iv2 = $composer;
        it$iv2 = $this$cache$iv2.rememberedValue();
        if (it$iv2 == Composer.Companion.getEmpty()) {
            void var0_2;
            object6 = it$iv2 = object6;
            Function1 value$iv = arg_0 -> RevealWhenFocusedKt.revealWhenFocused$lambda$0$5$0(size$delegate, arg_0);
            $this$cache$iv2.updateRememberedValue((Object)value$iv);
            object = var0_2;
        } else {
            object = it$iv2;
        }
        function2 = (Function1)object;
        function2 = BringIntoViewRequesterKt.bringIntoViewRequester((Modifier)OnRemeasuredModifierKt.onSizeChanged((Modifier)object6, (Function1)function2), (BringIntoViewRequester)requester);
        var3_5.endReplaceGroup();
        return function2;
    }

    public static final /* synthetic */ long access$revealWhenFocused$lambda$0$2(MutableState $size$delegate) {
        return RevealWhenFocusedKt.revealWhenFocused$lambda$0$2((MutableState<IntSize>)$size$delegate);
    }
}

