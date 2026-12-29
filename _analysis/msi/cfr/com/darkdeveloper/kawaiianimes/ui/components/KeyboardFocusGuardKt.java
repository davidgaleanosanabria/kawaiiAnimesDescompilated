/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.FocusableKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.focus.FocusChangedModifierKt
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.focus.FocusRequesterModifierKt
 *  androidx.compose.ui.focus.FocusState
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.platform.WindowInfo
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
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
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import java.awt.Frame;
import java.awt.KeyboardFocusManager;
import java.awt.Window;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.swing.SwingUtilities;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002\u001a+\u0010\u0007\u001a\u00020\b*\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007b\u0002\b\u000e\u00a2\u0006\u0002\u0010\r\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f\u00b2\u0006\n\u0010\u0010\u001a\u00020\fX\u008a\u008e\u0002"}, d2={"FOCUS_RETRIES", "", "FOCUS_RETRY_MS", "", "AWT_FOCUS_CHECKS", "mainFrame", "Ljava/awt/Frame;", "keyboardFocusGuard", "Landroidx/compose/ui/Modifier;", "refocusOn", "", "enabled", "", "(Landroidx/compose/ui/Modifier;Ljava/lang/Object;ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp", "hasFocus"})
@SourceDebugExtension(value={"SMAP\nKeyboardFocusGuard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyboardFocusGuard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/KeyboardFocusGuardKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,56:1\n4253#2,12:57\n296#3,2:69\n1047#4,6:71\n1047#4,6:77\n1047#4,6:84\n1047#4,6:90\n1047#4,6:96\n75#5:83\n85#6:102\n117#6,2:103\n*S KotlinDebug\n*F\n+ 1 KeyboardFocusGuard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/KeyboardFocusGuardKt\n*L\n26#1:57,12\n26#1:69,2\n30#1:71,6\n31#1:77,6\n33#1:84,6\n43#1:90,6\n53#1:96,6\n32#1:83\n31#1:102\n31#1:103,2\n*E\n"})
public final class KeyboardFocusGuardKt {
    private static final int FOCUS_RETRIES = 40;
    private static final long FOCUS_RETRY_MS = 50L;
    private static final int AWT_FOCUS_CHECKS = 10;

    /*
     * WARNING - void declaration
     */
    private static final Frame mainFrame() {
        Object v1;
        block2: {
            void $this$filterIsInstanceTo$iv$iv;
            Window[] windowArray = Window.getWindows();
            Intrinsics.checkNotNullExpressionValue((Object)windowArray, (String)"getWindows(...)");
            Object object = windowArray;
            Collection destination$iv$iv = new ArrayList();
            for (void element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
                if (!(element$iv$iv instanceof Frame)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            object = (List)destination$iv$iv;
            object = object.iterator();
            while (object.hasNext()) {
                void var1_1;
                void var2_3;
                Object element$iv = object.next();
                Frame it = (Frame)element$iv;
                if (!(Intrinsics.areEqual((Object)it.getTitle(), (Object)"KawaiiAnimes") && var2_3.isShowing())) continue;
                v1 = var1_1;
                break block2;
            }
            v1 = null;
        }
        return v1;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=731214188, startOffset=1013, endOffset=2107)
    public static final Modifier keyboardFocusGuard(Modifier $this$keyboardFocusGuard, Object refocusOn, boolean enabled, Composer $composer, int $changed, int n) {
        Object object;
        void var3_3;
        Object object2;
        void var1_1;
        Object object3;
        Boolean bl;
        Composer $this$cache$iv;
        void this_$iv;
        Object object4;
        MutableState value$iv;
        FocusRequester focusRequester;
        Object object5;
        Object value$iv2;
        Composer $this$cache$iv2;
        Object it$iv;
        Intrinsics.checkNotNullParameter((Object)$this$keyboardFocusGuard, (String)"<this>");
        if ((n & 1) != 0) {
            refocusOn = Unit.INSTANCE;
        }
        if ((n & 2) != 0) {
            enabled = true;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)731214188, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.keyboardFocusGuard (KeyboardFocusGuard.kt:28)");
        }
        if ((it$iv = ($this$cache$iv2 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
            value$iv2 = new FocusRequester();
            $this$cache$iv2.updateRememberedValue(value$iv2);
            object5 = value$iv2;
        } else {
            object5 = it$iv;
        }
        FocusRequester requester = focusRequester = (FocusRequester)object5;
        $this$cache$iv2 = $composer;
        Object it$iv2 = $this$cache$iv2.rememberedValue();
        if (it$iv2 == Composer.Companion.getEmpty()) {
            value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
            $this$cache$iv2.updateRememberedValue((Object)value$iv);
            object4 = value$iv;
        } else {
            object4 = it$iv2;
        }
        $this$cache$iv2 = (MutableState)object4;
        MutableState hasFocus$delegate = $this$cache$iv2;
        $this$cache$iv2 = (CompositionLocal)CompositionLocalsKt.getLocalWindowInfo();
        value$iv = $composer;
        value$iv2 = value$iv.consume((CompositionLocal)this_$iv);
        boolean windowFocused2 = ((WindowInfo)value$iv2).isWindowFocused();
        Object object6 = windowFocused2;
        Object object7 = refocusOn;
        Boolean bl2 = enabled;
        value$iv = $composer;
        boolean invalid$iv2 = (($changed & 0x380 ^ 0x180) > 256 && $composer.changed(enabled) || ($changed & 0x180) == 256) | $composer.changed(windowFocused2);
        Object it$iv3 = $this$cache$iv.rememberedValue();
        if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
            bl = bl2;
            Object invalid$iv2 = object7;
            it$iv3 = object6;
            Function2 windowFocused2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(enabled, windowFocused2, null){
                private int I$0;
                private int I$1;
                private int I$2;
                private int label;
                private /* synthetic */ boolean $enabled;
                private /* synthetic */ boolean $windowFocused;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$enabled = var1_1;
                    this.$windowFocused = var2_2;
                    super(2, (Continuation)var3_3);
                }

                /*
                 * Unable to fully structure code
                 */
                public final Object invokeSuspend(Object $result) {
                    var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            if (!this.$enabled || !this.$windowFocused) {
                                return Unit.INSTANCE;
                            }
                            var2_5 = 10;
                            var3_6 = 0;
lbl9:
                            // 2 sources

                            while (var3_6 < var2_5) {
                                it = var3_6;
                                this.I$0 = var2_5;
                                this.I$1 = var3_6;
                                this.I$2 = it;
                                this.label = 1;
                                if (DelayKt.delay((long)50L, (Continuation)this) == var4_4) {
                                    return var4_4;
                                }
                                ** GOTO lbl24
                            }
                            break;
                        }
                        case 1: {
                            var3_6 = this.I$1;
                            var2_5 = this.I$0;
                            ResultKt.throwOnFailure((Object)it);
lbl24:
                            // 2 sources

                            if (KeyboardFocusGuardKt.access$mainFrame() != null && KeyboardFocusManager.getCurrentKeyboardFocusManager().getFocusOwner() == null) {
                                SwingUtilities.invokeLater((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, invokeSuspend$lambda$0$0(java.awt.Frame ), ()V)((Frame)var1_3));
                            }
                            ++var3_6;
                            ** GOTO lbl9
                        }
                    }
                    return Unit.INSTANCE;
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

                private static final void invokeSuspend$lambda$0$0(Frame $frame) {
                    $frame.requestFocusInWindow();
                }
            };
            object6 = it$iv3;
            object7 = invalid$iv2;
            bl2 = bl;
            Function2 value$iv3 = windowFocused2;
            $this$cache$iv.updateRememberedValue((Object)value$iv3);
            object3 = value$iv3;
        } else {
            object3 = it$iv3;
        }
        Function2 value$iv3 = (Function2)object3;
        EffectsKt.LaunchedEffect((Object)object6, (Object)object7, (Object)bl2, (Function2)value$iv3, (Composer)$composer, (int)(0x70 & $changed | 0x380 & $changed));
        Object object8 = var1_1;
        Boolean bl3 = KeyboardFocusGuardKt.keyboardFocusGuard$lambda$2((MutableState<Boolean>)hasFocus$delegate);
        Boolean bl4 = enabled;
        $this$cache$iv = $composer;
        boolean invalid$iv32 = ($changed & 0x380 ^ 0x180) > 256 && $composer.changed(enabled) || ($changed & 0x180) == 256;
        it$iv3 = $this$cache$iv.rememberedValue();
        if (invalid$iv32 || it$iv3 == Composer.Companion.getEmpty()) {
            void var2_2;
            bl = bl4;
            Boolean invalid$iv32 = bl3;
            it$iv3 = object8;
            value$iv3 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((boolean)var2_2, (MutableState<Boolean>)hasFocus$delegate, requester, null){
                private int I$0;
                private int label;
                private /* synthetic */ Object L$0;
                private /* synthetic */ boolean $enabled;
                private /* synthetic */ MutableState<Boolean> $hasFocus$delegate;
                private /* synthetic */ FocusRequester $requester;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$enabled = var1_1;
                    this.$hasFocus$delegate = var2_2;
                    this.$requester = var3_3;
                    super(2, $completion);
                }

                /*
                 * Unable to fully structure code
                 */
                public final Object invokeSuspend(Object $result) {
                    var2_3 = (CoroutineScope)this.L$0;
                    var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            attempts = 0;
lbl7:
                            // 2 sources

                            while (this.$enabled && !KeyboardFocusGuardKt.access$keyboardFocusGuard$lambda$2(this.$hasFocus$delegate) && attempts < 40) {
                                $result = this.$requester;
                                try {
                                    Result.constructor-impl((Object)Boxing.boxBoolean((boolean)FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)$result, (int)0, (int)1, null)));
                                }
                                catch (Throwable $result) {
                                    Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$result));
                                }
                                this.L$0 = $this$LaunchedEffect;
                                this.I$0 = attempts;
                                this.label = 1;
                                if (DelayKt.delay((long)50L, (Continuation)((Continuation)this)) == var4_4) {
                                    return var4_4;
                                }
                                ** GOTO lbl28
                            }
                            break;
                        }
                        case 1: {
                            attempts = this.I$0;
                            ResultKt.throwOnFailure((Object)var1_1);
lbl28:
                            // 2 sources

                            ++attempts;
                            ** GOTO lbl7
                        }
                    }
                    return Unit.INSTANCE;
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                /*
                 * WARNING - void declaration
                 */
                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                    void var1_1;
                    keyboardFocusGuard.2.1 var2_2;
                    var2_2 = new /* invalid duplicate definition of identical inner class */;
                    v0.L$0 = var1_1;
                    return (Continuation)var2_2;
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
            object8 = it$iv3;
            bl3 = invalid$iv32;
            bl4 = bl;
            $this$cache$iv.updateRememberedValue((Object)value$iv3);
            object2 = value$iv3;
        } else {
            object2 = it$iv3;
        }
        Function2 function2 = (Function2)object2;
        EffectsKt.LaunchedEffect((Object)object8, (Object)bl3, (Object)bl4, (Function2)function2, (Composer)$composer, (int)(0xE & $changed >> 3 | 0x380 & $changed));
        Modifier modifier = FocusRequesterModifierKt.focusRequester((Modifier)$this$keyboardFocusGuard, (FocusRequester)requester);
        void $this$cache$iv3 = var3_3;
        Object it$iv4 = $this$cache$iv3.rememberedValue();
        if (it$iv4 == Composer.Companion.getEmpty()) {
            Modifier modifier2;
            Modifier modifier3;
            modifier = modifier3 = modifier;
            Modifier value$iv4 = arg_0 -> KeyboardFocusGuardKt.keyboardFocusGuard$lambda$6$0(hasFocus$delegate, arg_0);
            $this$cache$iv3.updateRememberedValue((Object)value$iv4);
            object = modifier2;
        } else {
            object = it$iv4;
        }
        Function1 function1 = (Function1)object;
        function2 = FocusableKt.focusable$default((Modifier)FocusChangedModifierKt.onFocusChanged((Modifier)modifier, (Function1)function1), (boolean)false, null, (int)3, null);
        return function2;
    }

    private static final boolean keyboardFocusGuard$lambda$2(MutableState<Boolean> $hasFocus$delegate) {
        State state2 = (State)$hasFocus$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void keyboardFocusGuard$lambda$3(MutableState<Boolean> $hasFocus$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit keyboardFocusGuard$lambda$6$0(MutableState $hasFocus$delegate, FocusState it) {
        MutableState mutableState;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        boolean bl = var1_1.isFocused();
        Boolean bl2 = bl;
        mutableState.setValue((Object)bl2);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Frame access$mainFrame() {
        Collection collection;
        block2: {
            Window[] windowArray = Window.getWindows();
            Intrinsics.checkNotNullExpressionValue((Object)windowArray, (String)"getWindows(...)");
            Object object = windowArray;
            Collection collection2 = new ArrayList();
            for (Object object2 : object) {
                if (!(object2 instanceof Frame)) continue;
                collection2.add(object2);
            }
            object = (List)collection2;
            object = object.iterator();
            while (object.hasNext()) {
                collection2 = object.next();
                Frame frame = (Frame)((Object)collection2);
                if (!(Intrinsics.areEqual((Object)frame.getTitle(), (Object)"KawaiiAnimes") && frame.isShowing())) continue;
                collection = collection2;
                break block2;
            }
            collection = null;
        }
        return (Frame)((Object)collection);
    }

    public static final /* synthetic */ boolean access$keyboardFocusGuard$lambda$2(MutableState $hasFocus$delegate) {
        return KeyboardFocusGuardKt.keyboardFocusGuard$lambda$2((MutableState<Boolean>)$hasFocus$delegate);
    }
}

