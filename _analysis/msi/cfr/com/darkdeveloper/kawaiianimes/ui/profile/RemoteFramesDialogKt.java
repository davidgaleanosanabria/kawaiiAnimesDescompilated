/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxWithConstraintsKt
 *  androidx.compose.foundation.layout.BoxWithConstraintsScope
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.lazy.grid.GridCells
 *  androidx.compose.foundation.lazy.grid.GridCells$Adaptive
 *  androidx.compose.foundation.lazy.grid.LazyGridDslKt
 *  androidx.compose.foundation.lazy.grid.LazyGridItemScope
 *  androidx.compose.foundation.lazy.grid.LazyGridScope
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.CardKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.OutlinedTextFieldKt
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.SurfaceKt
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
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.TestTagKt
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.window.DialogProperties
 *  androidx.compose.ui.window.Dialog_skikoKt
 *  coil3.compose.SingletonAsyncImageKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.scope.Scope
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.Dialog_skikoKt;
import coil3.compose.SingletonAsyncImageKt;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameOption;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames;
import com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$RemoteFramesDialogKt;
import com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialogKt$RemoteFramesDialog$lambda$13$0$0$0$4$0$;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\u001aA\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0001b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\f\u00b2\u0006\u0012\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0014\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2={"RemoteFramesDialog", "", "onDismiss", "Lkotlin/Function0;", "onSelect", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "frames", "", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameOption;", "failed", "", "retry", "", "query"})
@SourceDebugExtension(value={"SMAP\nRemoteFramesDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteFramesDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/RemoteFramesDialogKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,114:1\n90#2:115\n88#2,4:116\n92#2:123\n1128#3,3:120\n1131#3,3:124\n1047#3,6:127\n1047#3,6:133\n1047#3,6:139\n1047#3,6:145\n1047#3,6:151\n1047#3,6:255\n1047#3,6:261\n1047#3,3:267\n1050#3,3:273\n1047#3,6:279\n85#4:157\n117#4,2:158\n85#4:160\n117#4,2:161\n85#4:163\n117#4,2:164\n85#4:166\n117#4,2:167\n669#5,18:169\n142#6:187\n142#6:276\n142#6:277\n142#6:278\n142#6:289\n142#6:290\n142#6:291\n87#7:188\n85#7,8:189\n94#7:288\n81#8,6:197\n88#8,6:212\n81#8,6:229\n88#8,6:244\n96#8:253\n96#8:287\n402#9,9:203\n411#9:218\n402#9,9:235\n411#9,3:250\n412#9,2:285\n99#10:219\n96#10,9:220\n106#10:254\n777#11:270\n873#11,2:271\n*S KotlinDebug\n*F\n+ 1 RemoteFramesDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/RemoteFramesDialogKt\n*L\n46#1:115\n46#1:116,4\n46#1:123\n46#1:120,3\n46#1:124,3\n47#1:127,6\n48#1:133,6\n49#1:139,6\n50#1:145,6\n51#1:151,6\n75#1:255,6\n80#1:261,6\n83#1:267,3\n83#1:273,3\n91#1:279,6\n47#1:157\n47#1:158,2\n48#1:160\n48#1:161,2\n49#1:163\n49#1:164,2\n50#1:166\n50#1:167,2\n92#1:169,18\n67#1:187\n88#1:276\n89#1:277\n90#1:278\n64#1:289\n65#1:290\n62#1:291\n67#1:188\n67#1:189,8\n67#1:288\n67#1:197,6\n67#1:212,6\n68#1:229,6\n68#1:244,6\n68#1:253\n67#1:287\n67#1:203,9\n67#1:218\n68#1:235,9\n68#1:250,3\n67#1:285,2\n68#1:219\n68#1:220,9\n68#1:254\n84#1:270\n84#1:271,2\n*E\n"})
public final class RemoteFramesDialogKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-819793524, startOffset=2007, endOffset=5724)
    public static final void RemoteFramesDialog(Function0<Unit> onDismiss, Function1<? super String, Unit> onSelect, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
        Intrinsics.checkNotNullParameter(onSelect, (String)"onSelect");
        $composer = $composer.startRestartGroup(-819793524);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onSelect) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Object object;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            MutableState value$iv;
            Object object6;
            void $this$cache$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-819793524, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialog (RemoteFramesDialog.kt:44)");
            }
            Composer $composer$iv = $composer;
            Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
            Composer composer = $composer$iv;
            boolean invalid$iv$iv = $composer$iv.changed(null) | $composer$iv.changed((Object)scope$iv);
            Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
            if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = Scope.get$default((Scope)scope$iv, (KClass)Reflection.getOrCreateKotlinClass(RemoteProfileFrames.class), null, null, (int)4, null);
                $this$cache$iv$iv.updateRememberedValue(value$iv$iv);
                object6 = value$iv$iv;
            } else {
                object6 = it$iv$iv;
            }
            Object object7 = object6;
            object7 = object6;
            RemoteProfileFrames repository = (RemoteProfileFrames)object6;
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object5 = value$iv;
            } else {
                object5 = it$iv;
            }
            scope$iv = (MutableState)object5;
            MutableState frames$delegate = scope$iv;
            Composer $this$cache$iv2 = $composer;
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                MutableState value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object4 = value$iv2;
            } else {
                object4 = it$iv2;
            }
            $this$cache$iv = (MutableState)object4;
            MutableState failed$delegate = $this$cache$iv;
            Composer $this$cache$iv3 = $composer;
            Object it$iv3 = $this$cache$iv3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                MutableState value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)0, null, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                object3 = value$iv3;
            } else {
                object3 = it$iv3;
            }
            it$iv3 = (MutableState)object3;
            MutableState retry$delegate = it$iv3;
            $this$cache$iv3 = $composer;
            Object it$iv4 = $this$cache$iv3.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv4;
            }
            $this$cache$iv3 = (MutableState)object2;
            MutableState query$delegate = $this$cache$iv3;
            RemoteProfileFrames remoteProfileFrames = repository;
            Object object8 = RemoteFramesDialogKt.RemoteFramesDialog$lambda$7((MutableState<Integer>)retry$delegate);
            $this$cache$iv3 = $composer;
            boolean invalid$iv2 = $composer.changedInstance((Object)repository);
            it$iv4 = $this$cache$iv3.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                it$iv4 = object8;
                RemoteProfileFrames invalid$iv2 = remoteProfileFrames;
                Function2 function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(repository, (MutableState<Boolean>)failed$delegate, (MutableState<List<RemoteFrameOption>>)frames$delegate, null){
                    private MutableState L$0$5f790d9c;
                    private int label;
                    private /* synthetic */ RemoteProfileFrames $repository;
                    private /* synthetic */ MutableState<Boolean> $failed$delegate;
                    private /* synthetic */ MutableState<List<RemoteFrameOption>> $frames$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$repository = var1_1;
                        this.$failed$delegate = var2_2;
                        this.$frames$delegate = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                RemoteFramesDialogKt.access$RemoteFramesDialog$lambda$5(this.$failed$delegate, false);
                                this.L$0$5f790d9c = var2_3 = this.$frames$delegate;
                                this.label = 1;
                                v0 = this.$repository.catalogue$KawaiiAnimesKMP_composeApp((Continuation<? super List<RemoteFrameOption>>)((Continuation)this));
                                ** if (v0 != var3_2) goto lbl12
lbl11:
                                // 1 sources

                                return var3_2;
lbl12:
                                // 1 sources

                                ** GOTO lbl18
                            }
                            case 1: {
                                var2_3 = this.L$0$5f790d9c;
                                try {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = var1_1;
lbl18:
                                    // 2 sources

                                    RemoteFramesDialogKt.access$RemoteFramesDialog$lambda$2(var2_3, (List)v0);
                                }
                                catch (CancellationException v1) {
                                    var1_1 = v1;
                                    throw v1;
                                }
                                catch (Exception v2) {
                                    RemoteFramesDialogKt.access$RemoteFramesDialog$lambda$5(this.$failed$delegate, true);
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
                };
                remoteProfileFrames = invalid$iv2;
                object8 = it$iv4;
                Function2 value$iv4 = function2;
                $this$cache$iv3.updateRememberedValue((Object)value$iv4);
                object = value$iv4;
            } else {
                object = it$iv4;
            }
            composer = (Function2)object;
            EffectsKt.LaunchedEffect((Object)remoteProfileFrames, (Object)object8, (Function2)composer, (Composer)$composer, (int)RemoteProfileFrames.$stable);
            Dialog_skikoKt.Dialog(onDismiss, (DialogProperties)new DialogProperties(false, false, false, 3, null), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-97298283, (boolean)true, (arg_0, arg_1) -> RemoteFramesDialogKt.RemoteFramesDialog$lambda$13(onSelect, repository, onDismiss, frames$delegate, failed$delegate, retry$delegate, query$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0x1B0 | 0xE & $dirty), (int)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var1_1;
            Function0<Unit> function0;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> RemoteFramesDialogKt.RemoteFramesDialog$lambda$14(function0, (Function1)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    private static final List<RemoteFrameOption> RemoteFramesDialog$lambda$1(MutableState<List<RemoteFrameOption>> $frames$delegate) {
        State state2 = (State)$frames$delegate;
        return (List)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void RemoteFramesDialog$lambda$2(MutableState<List<RemoteFrameOption>> $frames$delegate, List<RemoteFrameOption> list) {
        void var1_1;
        MutableState<List<RemoteFrameOption>> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean RemoteFramesDialog$lambda$4(MutableState<Boolean> $failed$delegate) {
        State state2 = (State)$failed$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void RemoteFramesDialog$lambda$5(MutableState<Boolean> $failed$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final int RemoteFramesDialog$lambda$7(MutableState<Integer> $retry$delegate) {
        State state2 = (State)$retry$delegate;
        return ((Number)state2.getValue()).intValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void RemoteFramesDialog$lambda$8(MutableState<Integer> $retry$delegate, int n) {
        void var1_2;
        MutableState<Integer> mutableState;
        Integer value$iv = n;
        mutableState.setValue((Object)var1_2);
    }

    private static final String RemoteFramesDialog$lambda$10(MutableState<String> $query$delegate) {
        State state2 = (State)$query$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void RemoteFramesDialog$lambda$11(MutableState<String> $query$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final Unit RemoteFramesDialog$lambda$13$0$0$0$1$0(MutableState $retry$delegate) {
        MutableState mutableState;
        int n = RemoteFramesDialogKt.RemoteFramesDialog$lambda$7((MutableState<Integer>)$retry$delegate);
        Integer n2 = ++n;
        mutableState.setValue((Object)n2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit RemoteFramesDialog$lambda$13$0$0$0$2$0(MutableState $query$delegate, String it) {
        void var1_1;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        mutableState.setValue((Object)var1_1);
        return Unit.INSTANCE;
    }

    private static final Object RemoteFramesDialog$lambda$13$0$0$0$4$0$0(RemoteFrameOption it) {
        RemoteFrameOption remoteFrameOption;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return remoteFrameOption.getId();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit RemoteFramesDialog$lambda$13$0$0$0$4$0(List $matching, Function1 $onSelect, RemoteProfileFrames $repository, LazyGridScope $this$LazyVerticalGrid) {
        void var2_2;
        void var1_1;
        List list;
        List items$iv;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)$this$LazyVerticalGrid, (String)"$this$LazyVerticalGrid");
        Function1 key$iv = RemoteFramesDialogKt::RemoteFramesDialog$lambda$13$0$0$0$4$0$0;
        Function1 contentType$iv = RemoteFramesDialog$lambda$13$0$0$0$4$0$$inlined$items$default$1.INSTANCE;
        var3_3.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>(key$iv, items$iv){
            private /* synthetic */ Function1 $key;
            private /* synthetic */ List $items;
            {
                void var2_2;
                void var1_1;
                this.$key = var1_1;
                this.$items = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                return this.$key.invoke(this.$items.get((int)var1_1));
            }
        } : null, null, (Function1)new Function1<Integer, Object>(contentType$iv, items$iv){
            private /* synthetic */ Function1 $contentType;
            private /* synthetic */ List $items;
            {
                void var2_2;
                void var1_1;
                this.$contentType = var1_1;
                this.$items = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                return this.$contentType.invoke(this.$items.get((int)var1_1));
            }
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)-1117249557, (boolean)true, (Object)new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>(list, (Function1)var1_1, (RemoteProfileFrames)var2_2){
            private /* synthetic */ List $items;
            private /* synthetic */ Function1 $onSelect$inlined;
            private /* synthetic */ RemoteProfileFrames $repository$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$onSelect$inlined = function1;
                this.$repository$inlined = remoteProfileFrames;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=-1117249557, startOffset=31394, endOffset=31432)
            private void invoke(LazyGridItemScope $this$items2, int it2, Composer $composer, int $changed3) {
                int $dirty = $changed3;
                if (($changed3 & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                }
                if (($changed3 & 0x30) == 0) {
                    $dirty |= $composer.changed(it2) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var2_6;
                    Object object;
                    void $this$cache$iv;
                    void $changed2;
                    void $composer2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)-1117249557, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:684)");
                    }
                    int $this$items2 = 0xE & $dirty;
                    Composer it2 = $composer;
                    RemoteFrameOption frame = (RemoteFrameOption)this.$items.get(it2);
                    $composer2.startReplaceGroup(-1836131047);
                    void $changed3 = $composer2;
                    boolean invalid$iv = $composer2.changed((Object)this.$onSelect$inlined) | (($changed2 & 0x70 ^ 0x30) > 32 && $composer2.changedInstance((Object)frame) || ($changed2 & 0x30) == 32);
                    Object it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        void var1_3;
                        Function0 value$iv = (Function0)new Function0<Unit>((Function1<? super String, Unit>)this.$onSelect$inlined, frame){
                            private /* synthetic */ Function1<String, Unit> $onSelect;
                            private /* synthetic */ RemoteFrameOption $frame;
                            {
                                void var2_2;
                                void var1_1;
                                this.$onSelect = var1_1;
                                this.$frame = var2_2;
                            }

                            private void invoke() {
                                this.$onSelect.invoke((Object)this.$frame.getId());
                            }
                        };
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        object = var1_3;
                    } else {
                        object = it$iv;
                    }
                    Function0 function0 = (Function0)object;
                    CardKt.Card((Function0)function0, (Modifier)TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)("remote-frame-" + frame.getId())), (boolean)false, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1897397502, (boolean)true, (Object)new Function3<ColumnScope, Composer, Integer, Unit>(this.$repository$inlined, (RemoteFrameOption)var3_7){
                        private /* synthetic */ RemoteProfileFrames $repository;
                        private /* synthetic */ RemoteFrameOption $frame;
                        {
                            void var2_2;
                            void var1_1;
                            this.$repository = var1_1;
                            this.$frame = var2_2;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        @Composable
                        @ComposableTarget(applier="androidx.compose.ui.UiComposable")
                        @FunctionKeyMeta(key=-1897397502, startOffset=4931, endOffset=5596)
                        private void invoke(ColumnScope $this$Card, Composer $composer, int $changed2) {
                            Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
                            if ($composer.shouldExecute(($changed2 & 0x11) != 16, $changed2 & 1)) {
                                void var3_4;
                                void var1_1;
                                void $composer2;
                                void modifier$iv$iv;
                                void horizontalAlignment$iv;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart((int)-1897397502, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RemoteFramesDialog.kt:96)");
                                }
                                $this$Card = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)8.0f));
                                Alignment.Horizontal $changed2 = Alignment.Companion.getCenterHorizontally();
                                RemoteFrameOption remoteFrameOption = this.$frame;
                                Composer $composer$iv = $composer;
                                $composer = Arrangement.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)$composer, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)48);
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
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)var2_2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                                Composer $composer$iv2 = $composer$iv$iv$iv;
                                ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                                SingletonAsyncImageKt.AsyncImage-10Xjiaw((Object)RemoteProfileFrames.thumbnail(remoteFrameOption.getId()), null, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)72.0f)), null, null, null, null, (float)0.0f, null, (int)0, (boolean)false, (Composer)$composer2, (int)432, (int)0, (int)2040);
                                var2_2 = remoteFrameOption.getTitle();
                                int n = TextAlign.Companion.getCenter-e0LSkKk();
                                int n2 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
                                TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getLabelMedium();
                                TextKt.Text-Nvy7gAk((String)var2_2, null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n), (long)0L, (int)n2, (boolean)false, (int)2, (int)0, null, (TextStyle)textStyle, (Composer)var1_1, (int)0, (int)24960, (int)109566);
                                var3_4.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    return;
                                }
                            } else {
                                var2_2.skipToGroupEnd();
                            }
                        }
                    }, (Composer)$composer2, (int)54)), (Composer)$composer2, (int)0x6000000, (int)252);
                    var2_6.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        return;
                    }
                } else {
                    var3_7.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1241042820, startOffset=3029, endOffset=5706)
    private static final Unit RemoteFramesDialog$lambda$13$0$0(Function1 $onSelect, RemoteProfileFrames $repository, Function0 $onDismiss, MutableState $frames$delegate, MutableState $failed$delegate, MutableState $retry$delegate, MutableState $query$delegate, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void verticalAlignment$iv;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1241042820, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialog.<anonymous>.<anonymous>.<anonymous> (RemoteFramesDialog.kt:66)");
            }
            Modifier $changed2 = PaddingKt.padding-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f));
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            materialized$iv$iv = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Alignment.Vertical compositeKeyHash$iv$iv22 = Alignment.Companion.getCenterVertically();
            Composer $composer$iv3 = $composer;
            $this$Layout_u24lambda_u240$iv$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)$this$Layout_u24lambda_u240$iv$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)48);
            $this$Layout_u24lambda_u240$iv$iv = measurePolicy$iv2;
            Composer $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Object $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv4 = $composer$iv$iv$iv2;
            RowScope $this$RemoteFramesDialog_u24lambda_u2413_u240_u240_u240_u240 = (RowScope)RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"Marcos Premium", (Modifier)RowScope.weight$default((RowScope)$this$RemoteFramesDialog_u24lambda_u2413_u240_u240_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleLarge(), (Composer)$composer2, (int)6, (int)0, (int)131068);
            ButtonKt.TextButton((Function0)$onDismiss, null, (boolean)false, null, null, null, null, null, null, ComposableSingletons$RemoteFramesDialogKt.INSTANCE.getLambda$-1018633637$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)0x30000000, (int)510);
            $composer$iv$iv$iv2.endNode();
            $onDismiss = $frames$delegate;
            $onDismiss = (State)$onDismiss;
            List options = (List)$onDismiss.getValue();
            $onDismiss = $failed$delegate;
            $onDismiss = (State)$onDismiss;
            if (((Boolean)$onDismiss.getValue()).booleanValue()) {
                Object object;
                $composer.startReplaceGroup(-262588865);
                TextKt.Text-Nvy7gAk((String)"No se pudieron cargar los marcos", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = () -> RemoteFramesDialogKt.RemoteFramesDialog$lambda$13$0$0$0$1$0($retry$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                value$iv = (Function0)object;
                ButtonKt.TextButton((Function0)value$iv, null, (boolean)false, null, null, null, null, null, null, ComposableSingletons$RemoteFramesDialogKt.INSTANCE.getLambda$1743169874$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x30000006, (int)510);
                $composer.endReplaceGroup();
            } else if (options == null) {
                $composer.startReplaceGroup(-262397347);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(null, (long)0L, (float)0.0f, (long)0L, (int)0, (float)0.0f, (Composer)$composer, (int)0, (int)63);
                $composer.endReplaceGroup();
            } else {
                Object object;
                Object object2;
                Arrangement.Horizontal horizontal;
                List list;
                RemoteFrameOption remoteFrameOption;
                void $this$cache$iv;
                Object object3;
                $composer.startReplaceGroup(-262260947);
                Object object4 = RemoteFramesDialogKt.RemoteFramesDialog$lambda$10((MutableState<String>)$query$delegate);
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    object4 = it$iv = object4;
                    value$iv = arg_0 -> RemoteFramesDialogKt.RemoteFramesDialog$lambda$13$0$0$0$2$0($query$delegate, arg_0);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object3 = value$iv;
                } else {
                    object3 = it$iv;
                }
                value$iv = (Function1)object3;
                OutlinedTextFieldKt.OutlinedTextField((String)object4, (Function1)value$iv, (Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (boolean)false, (boolean)false, null, ComposableSingletons$RemoteFramesDialogKt.INSTANCE.getLambda$-1849883976$KawaiiAnimesKMP_composeApp(), null, null, null, null, null, null, (boolean)false, null, null, null, (boolean)true, (int)0, (int)0, null, null, null, (Composer)$composer, (int)1573296, (int)0xC00000, (int)0, (int)8257464);
                $this$cache$iv = RemoteFramesDialogKt.RemoteFramesDialog$lambda$10((MutableState<String>)$query$delegate);
                $composer$iv$iv$iv2 = options;
                it$iv = $composer;
                boolean invalid$iv2 = $composer.changed($this$cache$iv) | $composer.changed($composer$iv$iv$iv2);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                    void $this$filterTo$iv$iv;
                    $frames$delegate = options;
                    Iterable invalid$iv2 = $frames$delegate;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        remoteFrameOption = (RemoteFrameOption)element$iv$iv;
                        if (!StringsKt.contains((CharSequence)remoteFrameOption.getTitle(), (CharSequence)((Object)StringsKt.trim((CharSequence)RemoteFramesDialogKt.RemoteFramesDialog$lambda$10((MutableState<String>)$query$delegate))).toString(), (boolean)true)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    List value$iv = (List)destination$iv$iv;
                    list.updateRememberedValue(value$iv);
                    object2 = horizontal;
                } else {
                    object2 = it$iv;
                }
                List matching = list = (List)object2;
                if (list.isEmpty()) {
                    $composer.startReplaceGroup(-424087846);
                    TextKt.Text-Nvy7gAk((String)"No se encontraron marcos", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-261790584);
                    $composer.endReplaceGroup();
                }
                GridCells.Adaptive $this$filterTo$iv$iv = new GridCells.Adaptive(Dp.constructor-impl((float)112.0f), null);
                $composer$iv$iv$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                list = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                Object object5 = (GridCells)$this$filterTo$iv$iv;
                Object v5 = null;
                Object v6 = null;
                Object v7 = null;
                boolean bl = false;
                Object object6 = (Arrangement.Vertical)list;
                Arrangement.Horizontal horizontal2 = (Arrangement.Horizontal)$composer$iv$iv$iv2;
                Object v11 = null;
                boolean bl2 = false;
                Object v13 = null;
                Object v14 = null;
                $this$filterTo$iv$iv = $composer;
                boolean invalid$iv3 = $composer.changedInstance((Object)matching) | $composer.changed((Object)$onSelect) | $composer.changedInstance((Object)$repository);
                Object it$iv2 = $this$cache$iv.rememberedValue();
                if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                    void var1_1;
                    Function1 function1;
                    horizontal = horizontal2;
                    remoteFrameOption = object6;
                    list = object5;
                    function1 = arg_0 -> RemoteFramesDialogKt.RemoteFramesDialog$lambda$13$0$0$0$4$0(matching, function1, (RemoteProfileFrames)var1_1, arg_0);
                    object5 = list;
                    v5 = null;
                    v6 = null;
                    v7 = null;
                    bl = false;
                    object6 = remoteFrameOption;
                    horizontal2 = horizontal;
                    v11 = null;
                    bl2 = false;
                    v13 = null;
                    v14 = null;
                    Function1 value$iv = function1;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv2;
                }
                list = (Function1)object;
                LazyGridDslKt.LazyVerticalGrid((GridCells)object5, v5, v6, v7, (boolean)bl, (Arrangement.Vertical)object6, (Arrangement.Horizontal)horizontal2, v11, (boolean)bl2, v13, v14, (Function1)list, (Composer)$composer, (int)0x1B0000, (int)0, (int)1950);
                $composer.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var7_7;
            var7_7.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1451420799, startOffset=2837, endOffset=5716)
    private static final Unit RemoteFramesDialog$lambda$13$0(Function1 $onSelect, RemoteProfileFrames $repository, Function0 $onDismiss, MutableState $frames$delegate, MutableState $failed$delegate, MutableState $retry$delegate, MutableState $query$delegate, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$BoxWithConstraints, (String)"$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void var3_3;
            void var2_2;
            void var1_1;
            Function1 function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1451420799, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialog.<anonymous>.<anonymous> (RemoteFramesDialog.kt:62)");
            }
            SurfaceKt.Surface-T9BRK9s((Modifier)SizeKt.heightIn-VpY3zN4$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)SizeKt.widthIn-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)880.0f), (int)1, null), (float)0.0f, (int)1, null), (float)0.0f, (float)((Dp)ComparisonsKt.minOf((Comparable)Dp.box-impl((float)$this$BoxWithConstraints.getMaxHeight-D9Ej5fM()), (Comparable)Dp.box-impl((float)Dp.constructor-impl((float)590.0f)))).unbox-impl(), (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)24.0f))), (long)0L, (long)0L, (float)0.0f, (float)0.0f, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1241042820, (boolean)true, (arg_0, arg_1) -> RemoteFramesDialogKt.RemoteFramesDialog$lambda$13$0$0(function1, (RemoteProfileFrames)var1_1, (Function0)var2_2, (MutableState)var3_3, $failed$delegate, $retry$delegate, $query$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)0xC00000, (int)124);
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
    @FunctionKeyMeta(key=-97298283, startOffset=2732, endOffset=5722)
    private static final Unit RemoteFramesDialog$lambda$13(Function1 $onSelect, RemoteProfileFrames $repository, Function0 $onDismiss, MutableState $frames$delegate, MutableState $failed$delegate, MutableState $retry$delegate, MutableState $query$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var3_3;
            void var2_2;
            void var1_1;
            Function1 function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-97298283, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialog.<anonymous> (RemoteFramesDialog.kt:61)");
            }
            BoxWithConstraintsKt.BoxWithConstraints((Modifier)PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)20.0f)), (Alignment)Alignment.Companion.getCenter(), (boolean)false, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1451420799, (boolean)true, (arg_0, arg_1, arg_2) -> RemoteFramesDialogKt.RemoteFramesDialog$lambda$13$0(function1, (RemoteProfileFrames)var1_1, (Function0)var2_2, (MutableState)var3_3, $failed$delegate, $retry$delegate, $query$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)3126, (int)4);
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
    private static final Unit RemoteFramesDialog$lambda$14(Function0 $onDismiss, Function1 $onSelect, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        RemoteFramesDialogKt.RemoteFramesDialog((Function0<Unit>)$onDismiss, (Function1<? super String, Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$RemoteFramesDialog$lambda$5(MutableState $failed$delegate, boolean bl) {
        void var1_1;
        MutableState mutableState = $failed$delegate;
        Boolean bl2 = (boolean)var1_1;
        mutableState.setValue((Object)bl2);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$RemoteFramesDialog$lambda$2(MutableState $frames$delegate, List list) {
        void var1_1;
        MutableState mutableState = $frames$delegate;
        mutableState.setValue((Object)var1_1);
    }
}

