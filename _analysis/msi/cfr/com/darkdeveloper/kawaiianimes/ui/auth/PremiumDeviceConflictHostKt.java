/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.ScrollKt
 *  androidx.compose.foundation.ScrollState
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material3.AlertDialog_skikoKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.focus.FocusRequesterModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.unit.Dp
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.EmptyCoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.FlowCollector
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PremiumDeviceConflictHostKt;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0006\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u00a2\u0006\u0002\u0010\u0004\u001aa\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\u0018\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0014\u0012\u0004\u0012\u00020\u00010\u0013H\u0001b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u00a2\u0006\u0002\u0010\u0015\u00a8\u0006\u0016\u00b2\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u000bX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0018\u001a\u00020\rX\u008a\u008e\u0002\u00b2\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002\u00b2\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002\u00b2\u0006\u0010\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014X\u008a\u008e\u0002\u00b2\u0006\u0012\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0014X\u008a\u008e\u0002"}, d2={"PremiumDeviceConflictHost", "", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "(Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PremiumDeviceConflictDialog", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "busy", "", "error", "", "onDismiss", "Lkotlin/Function0;", "onResolve", "Lkotlin/Function1;", "", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "conflict", "dismissed", "selected", "confirmAll"})
@SourceDebugExtension(value={"SMAP\nPremiumDeviceConflictHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumDeviceConflictHost.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PremiumDeviceConflictHostKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,170:1\n869#2:171\n866#2,6:172\n1047#3,3:178\n1050#3,3:182\n1047#3,6:185\n1047#3,6:191\n1047#3,6:197\n1047#3,6:203\n1047#3,6:209\n1047#3,6:224\n1047#3,6:230\n1047#3,6:236\n1047#3,6:242\n1047#3,6:248\n1047#3,6:270\n1047#3,6:276\n1047#3,6:352\n1047#3,6:359\n867#4:181\n832#5:215\n862#5,2:216\n1820#5,3:218\n2091#5,3:221\n2199#5:358\n2200#5:365\n85#6:254\n85#6:255\n117#6,2:256\n85#6:258\n117#6,2:259\n85#6:261\n117#6,2:262\n85#6:264\n117#6,2:265\n85#6:267\n117#6,2:268\n87#7:282\n83#7,10:283\n94#7:318\n87#7:320\n85#7,8:321\n94#7:369\n81#8,6:293\n88#8,6:308\n96#8:317\n81#8,6:329\n88#8,6:344\n96#8:368\n402#9,9:299\n411#9,3:314\n402#9,9:335\n411#9:350\n412#9,2:366\n142#10:319\n1#11:351\n*S KotlinDebug\n*F\n+ 1 PremiumDeviceConflictHost.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PremiumDeviceConflictHostKt\n*L\n34#1:171\n34#1:172,6\n34#1:178,3\n34#1:182,3\n35#1:185,6\n36#1:191,6\n37#1:197,6\n39#1:203,6\n48#1:209,6\n77#1:224,6\n78#1:230,6\n80#1:236,6\n82#1:242,6\n84#1:248,6\n143#1:270,6\n165#1:276,6\n106#1:352,6\n115#1:359,6\n34#1:181\n74#1:215\n74#1:216,2\n74#1:218,3\n75#1:221,3\n110#1:358\n110#1:365\n33#1:254\n35#1:255\n35#1:256,2\n36#1:258\n36#1:259,2\n37#1:261\n37#1:262,2\n77#1:264\n77#1:265,2\n78#1:267\n78#1:268,2\n121#1:282\n121#1:283,10\n121#1:318\n95#1:320\n95#1:321,8\n95#1:369\n121#1:293,6\n121#1:308,6\n121#1:317\n95#1:329,6\n95#1:344,6\n95#1:368\n121#1:299,9\n121#1:314,3\n95#1:335,9\n95#1:350\n95#1:366,2\n95#1:319\n*E\n"})
public final class PremiumDeviceConflictHostKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-528517995, startOffset=1388, endOffset=2682)
    public static final void PremiumDeviceConflictHost(SessionManager sessionManager, Composer $composer, int $changed) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)sessionManager, (String)"sessionManager");
        $composer = $composer.startRestartGroup(-528517995);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)sessionManager) : $composer.changedInstance((Object)sessionManager)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            Object object;
            void var3_3;
            Object object2;
            MutableState value$iv;
            String string2;
            Function2 function2;
            Function2 value$iv2;
            void $this$cache$iv;
            Object object3;
            void $this$cache$iv2;
            Object object4;
            MutableState mutableState;
            Object object5;
            MutableState value$iv3;
            Composer $this$cache$iv3;
            Object object6;
            Composer $composer$iv22;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-528517995, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictHost (PremiumDeviceConflictHost.kt:31)");
            }
            State conflict$delegate = FlowExtKt.collectAsStateWithLifecycle(sessionManager.getPremiumDeviceConflict(), null, null, null, null, (Composer)$composer, (int)48, (int)14);
            Composer composer$iv = $composer$iv22 = $composer;
            Composer $this$cache$iv$iv = $composer$iv22;
            Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                CoroutineScope value$iv$iv = EffectsKt.createCompositionCoroutineScope((CoroutineContext)((CoroutineContext)EmptyCoroutineContext.INSTANCE), (Composer)composer$iv);
                $this$cache$iv$iv.updateRememberedValue((Object)value$iv$iv);
                object6 = value$iv$iv;
            } else {
                object6 = it$iv$iv;
            }
            CoroutineScope coroutineScope = (CoroutineScope)object6;
            CoroutineScope coroutineScope2 = coroutineScope;
            coroutineScope2 = coroutineScope;
            CoroutineScope scope = coroutineScope;
            boolean $composer$iv22 = PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$0((State<PremiumSessionStatus>)conflict$delegate) == null;
            Composer composer = $composer;
            boolean invalid$iv22 = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changed((Object)sessionManager)) | $composer.changed($composer$iv22);
            Object it$iv = $this$cache$iv3.rememberedValue();
            if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                object5 = value$iv3;
            } else {
                object5 = it$iv;
            }
            MutableState dismissed$delegate = mutableState = (MutableState)object5;
            $this$cache$iv3 = $composer;
            it$iv = $this$cache$iv3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                object4 = value$iv3;
            } else {
                object4 = it$iv;
            }
            MutableState busy$delegate = mutableState = (MutableState)object4;
            boolean $this$cache$iv22 = PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$0((State<PremiumSessionStatus>)conflict$delegate) == null;
            $this$cache$iv$iv = $composer;
            boolean invalid$iv = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changed((Object)sessionManager)) | $composer.changed($this$cache$iv22);
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                MutableState value$iv4 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv4);
                object3 = value$iv4;
            } else {
                object3 = it$iv2;
            }
            MutableState error$delegate = invalid$iv22 = (MutableState)object3;
            SessionManager sessionManager2 = sessionManager;
            MutableState invalid$iv22 = $composer;
            boolean invalid$iv32 = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)sessionManager)) | $composer.changed((Object)dismissed$delegate) | $composer.changed((Object)error$delegate);
            Object it$iv3 = $this$cache$iv.rememberedValue();
            if (invalid$iv32 || it$iv3 == Composer.Companion.getEmpty()) {
                sessionManager2 = invalid$iv = sessionManager2;
                value$iv2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(sessionManager, (MutableState<Boolean>)dismissed$delegate, (MutableState<String>)error$delegate, null){
                    private int label;
                    private /* synthetic */ SessionManager $sessionManager;
                    private /* synthetic */ MutableState<Boolean> $dismissed$delegate;
                    private /* synthetic */ MutableState<String> $error$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$sessionManager = var1_1;
                        this.$dismissed$delegate = var2_2;
                        this.$error$delegate = var3_3;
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
                                this.label = 1;
                                if (this.$sessionManager.getPremiumDeviceDialogRequests().collect(new FlowCollector(this.$dismissed$delegate, this.$error$delegate){
                                    private /* synthetic */ MutableState<Boolean> $dismissed$delegate;
                                    private /* synthetic */ MutableState<String> $error$delegate;
                                    {
                                        void var2_2;
                                        void var1_1;
                                        this.$dismissed$delegate = var1_1;
                                        this.$error$delegate = var2_2;
                                    }

                                    private Object emit$1a2cb25a$74a0108b() {
                                        PremiumDeviceConflictHostKt.access$PremiumDeviceConflictHost$lambda$3(this.$dismissed$delegate, false);
                                        PremiumDeviceConflictHostKt.access$PremiumDeviceConflictHost$lambda$9(this.$error$delegate, null);
                                        return Unit.INSTANCE;
                                    }
                                }, (Continuation)this) != object) throw new KotlinNothingValueException();
                                return object;
                            }
                            case 1: {
                                void var1_1;
                                ResultKt.throwOnFailure((Object)var1_1);
                                throw new KotlinNothingValueException();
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
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                function2 = value$iv2;
            } else {
                function2 = value$iv2;
            }
            value$iv2 = function2;
            EffectsKt.LaunchedEffect((Object)sessionManager2, (Function2)value$iv2, (Composer)$composer, (int)(SessionManager.$stable | 0xE & $dirty));
            PremiumSessionStatus premiumSessionStatus = PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$0((State<PremiumSessionStatus>)conflict$delegate);
            if (premiumSessionStatus == null) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$11(sessionManager, $changed, arg_0, arg_1));
                    return;
                }
                return;
            }
            PremiumSessionStatus status = premiumSessionStatus;
            MutableState mutableState2 = dismissed$delegate;
            if (((Boolean)(mutableState2 = (State)mutableState2).getValue()).booleanValue()) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$12(sessionManager, $changed, arg_0, arg_1));
                    return;
                }
                return;
            }
            PremiumSessionStatus premiumSessionStatus2 = status;
            boolean bl = PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$5((MutableState<Boolean>)busy$delegate);
            mutableState2 = error$delegate;
            mutableState2 = (State)mutableState2;
            String string3 = (String)mutableState2.getValue();
            Composer invalid$iv32 = $composer;
            invalid$iv4 = $composer.changed((Object)dismissed$delegate);
            it$iv2 = $this$cache$iv32.rememberedValue();
            if (invalid$iv4 || it$iv2 == Composer.Companion.getEmpty()) {
                string2 = string3;
                boolean bl2 = bl;
                PremiumSessionStatus invalid$iv4 = premiumSessionStatus2;
                dismissed$delegate = () -> PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$13$0(dismissed$delegate);
                premiumSessionStatus2 = invalid$iv4;
                bl = bl2;
                string3 = string2;
                value$iv = dismissed$delegate;
                $this$cache$iv32.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv2;
            }
            string2 = (Function0)object2;
            Object object7 = string2;
            Composer $this$cache$iv32 = $composer;
            boolean invalid$iv5 = $composer.changed((Object)error$delegate) | $composer.changedInstance((Object)scope) | (($dirty & 0xE) == 4 || (var3_3 & 8) != 0 && $composer.changedInstance((Object)sessionManager)) | $composer.changedInstance((Object)status);
            it$iv2 = $this$cache$iv32.rememberedValue();
            if (invalid$iv5 || it$iv2 == Composer.Companion.getEmpty()) {
                value$iv = object7;
                string2 = string3;
                boolean bl3 = bl;
                PremiumSessionStatus premiumSessionStatus3 = premiumSessionStatus2;
                Function1 function1 = arg_0 -> PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$14$0(scope, busy$delegate, error$delegate, sessionManager, status, arg_0);
                premiumSessionStatus2 = premiumSessionStatus3;
                bl = bl3;
                string3 = string2;
                object7 = value$iv;
                value$iv = function1;
                $this$cache$iv32.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv2;
            }
            string2 = (Function1)object;
            PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog(premiumSessionStatus2, bl, string3, (Function0<Unit>)object7, (Function1<? super Set<String>, Unit>)string2, $composer, PremiumSessionStatus.$stable);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            SessionManager sessionManager3;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$15(sessionManager3, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=697010025, startOffset=2705, endOffset=7558)
    private static void PremiumDeviceConflictDialog(PremiumSessionStatus status, boolean busy, String error, Function0<Unit> onDismiss, Function1<? super Set<String>, Unit> onResolve, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
        Intrinsics.checkNotNullParameter(onResolve, (String)"onResolve");
        $composer = $composer.startRestartGroup(697010025);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)status) : $composer.changedInstance((Object)status)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(busy) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed((Object)error) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onResolve) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            Object object;
            Object object2;
            Function2 value$iv;
            Object object3;
            Object object4;
            Object object5;
            boolean bl;
            PremiumDevice it;
            Object item$iv;
            void $this$mapTo$iv;
            void $this$filterNotTo$iv$iv;
            Iterable iterable;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)697010025, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog (PremiumDeviceConflictHost.kt:72)");
            }
            Iterable iterable2 = iterable = (Iterable)status.getDevices();
            MutableState destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
                PremiumDevice premiumDevice = (PremiumDevice)element$iv$iv;
                if (premiumDevice.getCurrent()) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            iterable = (List)destination$iv$iv;
            Collection destination$iv = new LinkedHashSet();
            destination$iv$iv = $this$mapTo$iv.iterator();
            while (destination$iv$iv.hasNext()) {
                Object element$iv$iv;
                item$iv = destination$iv$iv.next();
                PremiumDevice premiumDevice = (PremiumDevice)item$iv;
                element$iv$iv = destination$iv;
                element$iv$iv.add((String)it.getDeviceId());
            }
            Set otherDevices = (Set)destination$iv;
            Iterable $this$any$iv = status.getDevices();
            if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                destination$iv$iv = $this$any$iv.iterator();
                while (destination$iv$iv.hasNext()) {
                    item$iv = destination$iv$iv.next();
                    it = (PremiumDevice)item$iv;
                    if (!it.getCurrent()) continue;
                    bl = true;
                    break;
                }
            } else {
                bl = false;
            }
            boolean canCloseDevices = bl;
            boolean mustCloseDevices = status.getDevices().size() > status.getLimit() && canCloseDevices;
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableState value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)SetsKt.emptySet(), null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object5 = value$iv2;
            } else {
                object5 = it$iv;
            }
            MutableState selected$delegate = destination$iv$iv = (MutableState)object5;
            Composer $this$cache$iv2 = $composer;
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                MutableState value$iv3 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                object4 = value$iv3;
            } else {
                object4 = it$iv2;
            }
            $this$cache$iv = (MutableState)object4;
            MutableState confirmAll$delegate = $this$cache$iv;
            boolean confirming = PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$7((MutableState<Set<String>>)$this$cache$iv) != null;
            Composer $this$cache$iv3 = $composer;
            Object it$iv3 = $this$cache$iv3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                FocusRequester value$iv4 = new FocusRequester();
                $this$cache$iv3.updateRememberedValue((Object)value$iv4);
                object3 = value$iv4;
            } else {
                object3 = it$iv3;
            }
            it$iv2 = (FocusRequester)object3;
            FocusRequester cancelFocus = it$iv2;
            Object object6 = confirming;
            $this$cache$iv3 = $composer;
            it$iv3 = $this$cache$iv3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                object6 = it$iv2 = object6;
                value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(cancelFocus, null){
                    private int label;
                    private /* synthetic */ FocusRequester $cancelFocus;
                    {
                        void var2_2;
                        void var1_1;
                        this.$cancelFocus = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)this.$cancelFocus, (int)0, (int)1, null);
                        return Unit.INSTANCE;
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
                $this$cache$iv3.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv3;
            }
            value$iv = (Function2)object2;
            EffectsKt.LaunchedEffect((Object)object6, (Function2)value$iv, (Composer)$composer, (int)0);
            $this$cache$iv3 = $composer;
            boolean invalid$iv = $composer.changed(confirming) | ($dirty & 0x1C00) == 2048;
            it$iv3 = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Function0 value$iv5 = () -> PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$11$0(confirming, onDismiss, confirmAll$delegate);
                $this$cache$iv3.updateRememberedValue((Object)value$iv5);
                object = value$iv5;
            } else {
                object = it$iv3;
            }
            Function0 function0 = (Function0)object;
            AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0)function0, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1946727391, (boolean)true, (arg_0, arg_1) -> PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$12(otherDevices, busy, confirming, canCloseDevices, mustCloseDevices, onResolve, selected$delegate, confirmAll$delegate, status, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)274006751, (boolean)true, (arg_0, arg_1) -> PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$13(cancelFocus, confirming, onDismiss, confirmAll$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1800226403, (boolean)true, (arg_0, arg_1) -> PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$14(confirming, status, arg_0, arg_1), (Composer)$composer, (int)54)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1457624316, (boolean)true, (arg_0, arg_1) -> PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$15(confirming, status, mustCloseDevices, busy, error, canCloseDevices, otherDevices, confirmAll$delegate, selected$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (long)0L, (long)0L, (long)0L, (long)0L, (float)0.0f, null, (Composer)$composer, (int)1772592, (int)0, (int)16276);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            PremiumSessionStatus premiumSessionStatus;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$16(premiumSessionStatus, (boolean)var1_1, (String)var2_2, (Function0)var3_3, onResolve, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final PremiumSessionStatus PremiumDeviceConflictHost$lambda$0(State<PremiumSessionStatus> $conflict$delegate) {
        State<PremiumSessionStatus> state2 = $conflict$delegate;
        return (PremiumSessionStatus)state2.getValue();
    }

    private static final boolean PremiumDeviceConflictHost$lambda$2(MutableState<Boolean> $dismissed$delegate) {
        State state2 = (State)$dismissed$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PremiumDeviceConflictHost$lambda$3(MutableState<Boolean> $dismissed$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean PremiumDeviceConflictHost$lambda$5(MutableState<Boolean> $busy$delegate) {
        State state2 = (State)$busy$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PremiumDeviceConflictHost$lambda$6(MutableState<Boolean> $busy$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final String PremiumDeviceConflictHost$lambda$8(MutableState<String> $error$delegate) {
        State state2 = (State)$error$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PremiumDeviceConflictHost$lambda$9(MutableState<String> $error$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final Set<String> PremiumDeviceConflictDialog$lambda$4(MutableState<Set<String>> $selected$delegate) {
        State state2 = (State)$selected$delegate;
        return (Set)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PremiumDeviceConflictDialog$lambda$5(MutableState<Set<String>> $selected$delegate, Set<String> set) {
        void var1_1;
        MutableState<Set<String>> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final Set<String> PremiumDeviceConflictDialog$lambda$7(MutableState<Set<String>> $confirmAll$delegate) {
        State state2 = (State)$confirmAll$delegate;
        return (Set)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void PremiumDeviceConflictDialog$lambda$8(MutableState<Set<String>> $confirmAll$delegate, Set<String> set) {
        void var1_1;
        MutableState<Set<String>> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumDeviceConflictHost$lambda$11(SessionManager $sessionManager, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        PremiumDeviceConflictHostKt.PremiumDeviceConflictHost($sessionManager, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumDeviceConflictHost$lambda$12(SessionManager $sessionManager, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        PremiumDeviceConflictHostKt.PremiumDeviceConflictHost($sessionManager, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    private static final Unit PremiumDeviceConflictHost$lambda$13$0(MutableState $dismissed$delegate) {
        PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$3((MutableState<Boolean>)$dismissed$delegate, true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumDeviceConflictHost$lambda$14$0(CoroutineScope $scope, MutableState $busy$delegate, MutableState $error$delegate, SessionManager $sessionManager, PremiumSessionStatus $status, Set devices) {
        Intrinsics.checkNotNullParameter((Object)devices, (String)"devices");
        if (!PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$5((MutableState<Boolean>)$busy$delegate)) {
            void var1_1;
            void var2_2;
            void var3_3;
            CoroutineScope coroutineScope;
            PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$6((MutableState<Boolean>)$busy$delegate, true);
            PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$9((MutableState<String>)$error$delegate, null);
            BuildersKt.launch$default((CoroutineScope)coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((SessionManager)var3_3, $status, (Set<String>)devices, (MutableState<String>)var2_2, (MutableState<Boolean>)var1_1, null){
                private int label;
                private /* synthetic */ SessionManager $sessionManager;
                private /* synthetic */ PremiumSessionStatus $status;
                private /* synthetic */ Set<String> $devices;
                private /* synthetic */ MutableState<String> $error$delegate;
                private /* synthetic */ MutableState<Boolean> $busy$delegate;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$sessionManager = var1_1;
                    this.$status = var2_2;
                    this.$devices = var3_3;
                    this.$error$delegate = $error$delegate;
                    this.$busy$delegate = $busy$delegate;
                    super(2, $completion);
                }

                /*
                 * Unable to fully structure code
                 */
                public final Object invokeSuspend(Object $result) {
                    var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            this.label = 1;
                            v0 = this.$sessionManager.resolvePremiumDeviceConflict-0E7RQCE(this.$status, this.$devices, (Continuation<? super Result<Unit>>)((Continuation)this));
                            ** if (v0 != var2_2) goto lbl10
lbl9:
                            // 1 sources

                            return var2_2;
lbl10:
                            // 1 sources

                            ** GOTO lbl15
                        }
                        case 1: {
                            try {
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = ((Result)$result).unbox-impl();
lbl15:
                                // 2 sources

                                $result = v0;
                                var2_2 = this.$error$delegate;
                                v1 = Result.exceptionOrNull-impl((Object)$result);
                                if (v1 != null) {
                                    $result = v1;
                                    it = v1;
                                    if (v1 instanceof CancellationException) {
                                        throw it;
                                    }
                                    PremiumDeviceConflictHostKt.access$PremiumDeviceConflictHost$lambda$9(var2_2, ApiErrorPolicyKt.toUserFacingMessage((Throwable)var1_1, "No se pudo actualizar la lista de dispositivos"));
                                }
                            }
                            catch (Throwable var2_3) {
                                throw var2_3;
                            }
                            finally {
                                PremiumDeviceConflictHostKt.access$PremiumDeviceConflictHost$lambda$6(this.$busy$delegate, false);
                            }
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
            }), (int)3, null);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumDeviceConflictHost$lambda$15(SessionManager $sessionManager, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        PremiumDeviceConflictHostKt.PremiumDeviceConflictHost($sessionManager, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumDeviceConflictDialog$lambda$11$0(boolean $confirming, Function0 $onDismiss, MutableState $confirmAll$delegate) {
        if ($confirming) {
            void var2_2;
            PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$8((MutableState<Set<String>>)var2_2, null);
        } else {
            void var1_1;
            var1_1.invoke();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumDeviceConflictDialog$lambda$12$0$0(boolean $confirming, Set $confirmedOthers, boolean $mustCloseDevices, Set $selectedOthers, Function1 $onResolve, MutableState $confirmAll$delegate, MutableState $selected$delegate) {
        void var0_1;
        void var3_4;
        void var2_3;
        void var1_2;
        void devices = $confirming ? var1_2 : (var2_3 != false ? var3_4 : SetsKt.emptySet());
        PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$8((MutableState<Set<String>>)$confirmAll$delegate, null);
        PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$5((MutableState<Set<String>>)$selected$delegate, SetsKt.emptySet());
        $onResolve.invoke((Object)var0_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1456998780, startOffset=6995, endOffset=7264)
    private static final Unit PremiumDeviceConflictDialog$lambda$12$1(boolean $confirming, PremiumSessionStatus $status, boolean $mustCloseDevices, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var2_2;
            void var1_1;
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1456998780, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog.<anonymous>.<anonymous> (PremiumDeviceConflictHost.kt:153)");
            }
            TextKt.Text-Nvy7gAk((String)(bl ? "Cerrar sesiones" : (var1_1.getActiveHere() ? "Activar" : (var2_2 != false ? "Cerrar seleccionadas" : "Actualizar"))), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1946727391, startOffset=6181, endOffset=7274)
    private static final Unit PremiumDeviceConflictDialog$lambda$12(Set $otherDevices, boolean $busy, boolean $confirming, boolean $canCloseDevices, boolean $mustCloseDevices, Function1 $onResolve, MutableState $selected$delegate, MutableState $confirmAll$delegate, PremiumSessionStatus $status, Composer $composer, int $changed) {
        block12: {
            block9: {
                block11: {
                    block10: {
                        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) break block9;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart((int)-1946727391, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog.<anonymous> (PremiumDeviceConflictHost.kt:134)");
                        }
                        selectedOthers = CollectionsKt.intersect((Iterable)PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$4((MutableState<Set<String>>)$selected$delegate), (Iterable)$otherDevices);
                        v0 = PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$7((MutableState<Set<String>>)$confirmAll$delegate);
                        if (v0 == null) {
                            v0 = SetsKt.emptySet();
                        }
                        confirmedOthers = CollectionsKt.intersect((Iterable)v0, (Iterable)$otherDevices);
                        if (var1_1) ** GOTO lbl-1000
                        if (!$confirming) break block10;
                        if ($canCloseDevices && ((Collection)confirmedOthers).isEmpty() == false) ** GOTO lbl-1000
                        v1 = false;
                        break block11;
                    }
                    if ($mustCloseDevices && ((Collection)selectedOthers).isEmpty()) {
                        v1 = false;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v1 = true;
                    }
                }
                if (v1) {
                    v2 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v2 = false;
                }
                var1_1 = v2;
                $canCloseDevices = $composer;
                invalid$iv = $composer.changed($confirming) | $composer.changedInstance((Object)confirmedOthers) | $composer.changed($mustCloseDevices) | $composer.changedInstance((Object)selectedOthers) | $composer.changed((Object)$onResolve);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, PremiumDeviceConflictDialog$lambda$12$0$0(boolean java.util.Set boolean java.util.Set kotlin.jvm.functions.Function1 androidx.compose.runtime.MutableState androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((boolean)$confirming, (Set)confirmedOthers, (boolean)$mustCloseDevices, (Set)selectedOthers, (Function1)$onResolve, (MutableState)$confirmAll$delegate, (MutableState)$selected$delegate);
                    var3_4.updateRememberedValue((Object)value$iv);
                    v3 = var0;
                } else {
                    v3 = it$iv;
                }
                var0 = (Function0)v3;
                ButtonKt.TextButton((Function0)var0, null, (boolean)var1_1, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1456998780, (boolean)true, (Object)(Function3)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, PremiumDeviceConflictDialog$lambda$12$1(boolean com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus boolean androidx.compose.foundation.layout.RowScope androidx.compose.runtime.Composer int ), (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/runtime/Composer;Ljava/lang/Integer;)Lkotlin/Unit;)((boolean)var2_2, (PremiumSessionStatus)$status, (boolean)$mustCloseDevices), (Composer)$composer, (int)54)), (Composer)$composer, (int)0x30000000, (int)506);
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block12;
            }
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumDeviceConflictDialog$lambda$13$0$0(boolean $confirming, Function0 $onDismiss, MutableState $confirmAll$delegate) {
        if ($confirming) {
            void var2_2;
            PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$8((MutableState<Set<String>>)var2_2, null);
        } else {
            void var1_1;
            var1_1.invoke();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=763735362, startOffset=7487, endOffset=7539)
    private static final Unit PremiumDeviceConflictDialog$lambda$13$1(boolean $confirming, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)763735362, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog.<anonymous>.<anonymous> (PremiumDeviceConflictHost.kt:165)");
            }
            TextKt.Text-Nvy7gAk((String)(bl ? "Cancelar" : "Ahora no"), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=274006751, startOffset=7300, endOffset=7549)
    private static final Unit PremiumDeviceConflictDialog$lambda$13(FocusRequester $cancelFocus, boolean $confirming, Function0 $onDismiss, MutableState $confirmAll$delegate, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            void var1_1;
            Object object;
            Function0 function0;
            void $this$cache$iv;
            FocusRequester focusRequester;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)274006751, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog.<anonymous> (PremiumDeviceConflictHost.kt:162)");
            }
            focusRequester = FocusRequesterModifierKt.focusRequester((Modifier)((Modifier)Modifier.Companion), (FocusRequester)focusRequester);
            Composer $changed2 = $composer;
            boolean invalid$iv = $composer.changed($confirming) | $composer.changed((Object)$onDismiss);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                void var3_3;
                Function0 value$iv = () -> PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$13$0$0($confirming, $onDismiss, (MutableState)var3_3);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = function0;
            } else {
                object = it$iv;
            }
            function0 = (Function0)object;
            ButtonKt.TextButton((Function0)function0, (Modifier)focusRequester, (boolean)false, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)763735362, (boolean)true, (arg_0, arg_1, arg_2) -> PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$13$1((boolean)var1_1, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)0x30000000, (int)508);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1800226403, startOffset=3551, endOffset=3773)
    private static final Unit PremiumDeviceConflictDialog$lambda$14(boolean $confirming, PremiumSessionStatus $status, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var1_1;
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-1800226403, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog.<anonymous> (PremiumDeviceConflictHost.kt:87)");
            }
            TextKt.Text-Nvy7gAk((String)(bl ? "\u00bfCerrar las dem\u00e1s sesiones?" : (var1_1.getActiveHere() ? "Activar Premium" : "L\u00edmite de dispositivos Premium")), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit PremiumDeviceConflictDialog$lambda$15$0$1$0(Set $otherDevices, MutableState $confirmAll$delegate) {
        Set set;
        PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$8((MutableState<Set<String>>)$confirmAll$delegate, set);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumDeviceConflictDialog$lambda$15$0$2$0$0(PremiumDevice $device, MutableState $selected$delegate) {
        String string2;
        void var1_1;
        String id = $device.getDeviceId();
        MutableState mutableState = $selected$delegate;
        PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$5((MutableState<Set<String>>)mutableState, PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$4((MutableState<Set<String>>)mutableState).contains(id) ? SetsKt.minus(PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$4((MutableState<Set<String>>)$selected$delegate), (Object)id) : SetsKt.plus(PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$4((MutableState<Set<String>>)var1_1), (Object)string2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1989306749, startOffset=5521, endOffset=6065)
    private static final Unit PremiumDeviceConflictDialog$lambda$15$0$2$1(PremiumDevice $device, MutableState $selected$delegate, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            String string2;
            void $composer2;
            void var1_1;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1989306749, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PremiumDeviceConflictHost.kt:120)");
            }
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)var3_3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)(PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$4((MutableState<Set<String>>)var1_1).contains($device.getDeviceId()) ? "\u2713 " + $device.getDescription() : $device.getDescription()), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0, (int)0, (int)262142);
            string2 = ((PremiumDevice)((Object)string2)).getLastActiveAt();
            if (string2 == null) {
                $composer2.startReplaceGroup(-534876145);
                $composer2.endReplaceGroup();
            } else {
                void var2_2;
                $composer2.startReplaceGroup(-534876144);
                TextKt.Text-Nvy7gAk((String)("\u00daltima actividad " + StringsKt.replace$default((String)StringsKt.take((String)string2, (int)19), (char)'T', (char)' ', (boolean)false, (int)4, null) + " UTC"), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getBodySmall(), (Composer)$composer2, (int)0, (int)0, (int)131070);
                var2_2.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var3_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1457624316, startOffset=3790, endOffset=6155)
    private static final Unit PremiumDeviceConflictDialog$lambda$15(boolean $confirming, PremiumSessionStatus $status, boolean $mustCloseDevices2, boolean $busy, String $error, boolean $canCloseDevices, Set $otherDevices, MutableState $confirmAll$delegate, MutableState $selected$delegate, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1457624316, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictDialog.<anonymous> (PremiumDeviceConflictHost.kt:94)");
            }
            Modifier $changed2 = ScrollKt.verticalScroll$default((Modifier)((Modifier)Modifier.Companion), (ScrollState)ScrollKt.rememberScrollState((int)0, (Composer)$composer, (int)0, (int)1), (boolean)false, null, (boolean)false, (int)14, null);
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            if ($confirming) {
                $composer.startReplaceGroup(11148674);
                TextKt.Text-Nvy7gAk((String)"Se cerrar\u00e1 la sesi\u00f3n de los dem\u00e1s dispositivos de la lista. Seguir\u00e1s conectado aqu\u00ed.", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
                $composer.endReplaceGroup();
            } else if ($status.getActiveHere()) {
                $composer.startReplaceGroup(11152943);
                TextKt.Text-Nvy7gAk((String)"Ya hay cupo para obtener la licencia Premium en este dispositivo.", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
                $composer.endReplaceGroup();
            } else if ($mustCloseDevices2) {
                $composer.startReplaceGroup(11156642);
                TextKt.Text-Nvy7gAk((String)("Premium admite " + $status.getLimit() + " dispositivos. Cierra " + ($status.getDevices().size() - $status.getLimit()) + " para activar Premium aqu\u00ed."), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(11161472);
                TextKt.Text-Nvy7gAk((String)"Actualiza la lista de dispositivos para continuar.", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
                $composer.endReplaceGroup();
            }
            if ($busy) {
                $composer.startReplaceGroup(0xAA5C5A);
                TextKt.Text-Nvy7gAk((String)"Cerrando sesiones y comprobando la licencia\u2026", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(346157596);
                $composer.endReplaceGroup();
            }
            if ($error == null) {
                $composer.startReplaceGroup(346183170);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(346183171);
                String $mustCloseDevices2 = $error;
                TextKt.Text-Nvy7gAk((String)$mustCloseDevices2, null, (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262138);
                $composer.endReplaceGroup();
            }
            if (!$confirming && $canCloseDevices && !((Collection)$otherDevices).isEmpty()) {
                Object object;
                boolean bl;
                void $this$cache$iv;
                $composer.startReplaceGroup(346364056);
                Composer $mustCloseDevices2 = $composer;
                boolean invalid$iv = $composer.changedInstance((Object)$otherDevices);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (bl || it$iv == Composer.Companion.getEmpty()) {
                    Function0 value$iv = () -> PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$15$0$1$0($otherDevices, $confirmAll$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                Object object2 = (Function0)object;
                ButtonKt.OutlinedButton((Function0)object2, (Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (!$busy ? 1 : 0) != 0, null, null, null, null, null, null, ComposableSingletons$PremiumDeviceConflictHostKt.INSTANCE.getLambda$-2132875646$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x30000030, (int)504);
                object2 = $status.getDevices();
                object2 = object2.iterator();
                while (object2.hasNext()) {
                    void v1;
                    Function0 function02;
                    void $this$cache$iv2;
                    $status = object2.next();
                    PremiumDevice device = (PremiumDevice)((Object)$status);
                    if (device.getCurrent()) {
                        $composer.startReplaceGroup(352750940);
                        TextKt.Text-Nvy7gAk((String)(device.getDescription() + " \u00b7 Este dispositivo"), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
                        $composer.endReplaceGroup();
                        continue;
                    }
                    $composer.startReplaceGroup(352885697);
                    $status = $composer;
                    boolean invalid$iv2 = $composer.changedInstance((Object)device);
                    Object it$iv2 = $this$cache$iv2.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Function0 value$iv = () -> PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$15$0$2$0$0(device, $selected$delegate);
                        function02.updateRememberedValue((Object)value$iv);
                        v1 = var2_5;
                    } else {
                        v1 = var2_5;
                    }
                    function02 = (Function0)v1;
                    ButtonKt.TextButton((Function0)function02, null, (!$busy ? 1 : 0) != 0, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1989306749, (boolean)true, (arg_0, arg_1, arg_2) -> PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog$lambda$15$0$2$1(device, $selected$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)0x30000000, (int)506);
                    $composer.endReplaceGroup();
                }
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(347751740);
                $composer.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var9_14;
            var9_14.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumDeviceConflictDialog$lambda$16(PremiumSessionStatus $status, boolean $busy, String $error, Function0 $onDismiss, Function1 $onResolve, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PremiumDeviceConflictHostKt.PremiumDeviceConflictDialog($status, (boolean)var1_1, (String)var2_2, (Function0<Unit>)var3_3, (Function1<? super Set<String>, Unit>)$onResolve, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$PremiumDeviceConflictHost$lambda$3(MutableState $dismissed$delegate, boolean bl) {
        PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$3((MutableState<Boolean>)$dismissed$delegate, false);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$PremiumDeviceConflictHost$lambda$9(MutableState $error$delegate, String string2) {
        void var1_1;
        PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$9((MutableState<String>)$error$delegate, (String)var1_1);
    }

    public static final /* synthetic */ void access$PremiumDeviceConflictHost$lambda$6(MutableState $busy$delegate, boolean bl) {
        PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$6((MutableState<Boolean>)$busy$delegate, false);
    }
}

