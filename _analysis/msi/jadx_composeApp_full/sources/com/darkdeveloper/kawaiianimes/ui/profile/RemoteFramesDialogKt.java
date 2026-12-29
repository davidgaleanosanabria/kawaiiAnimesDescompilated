package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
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
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.Dialog_skikoKt;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameOption;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: RemoteFramesDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/RemoteFramesDialogKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\u001aA\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0001b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010\u0007¨\u0006\f²\u0006\u0012\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2 = {"RemoteFramesDialog", "", "onDismiss", "Lkotlin/Function0;", "onSelect", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "frames", "", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameOption;", "failed", "", "retry", "", "query"})
@SourceDebugExtension({"SMAP\nRemoteFramesDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteFramesDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/RemoteFramesDialogKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,114:1\n90#2:115\n88#2,4:116\n92#2:123\n1128#3,3:120\n1131#3,3:124\n1047#3,6:127\n1047#3,6:133\n1047#3,6:139\n1047#3,6:145\n1047#3,6:151\n1047#3,6:255\n1047#3,6:261\n1047#3,3:267\n1050#3,3:273\n1047#3,6:279\n85#4:157\n117#4,2:158\n85#4:160\n117#4,2:161\n85#4:163\n117#4,2:164\n85#4:166\n117#4,2:167\n669#5,18:169\n142#6:187\n142#6:276\n142#6:277\n142#6:278\n142#6:289\n142#6:290\n142#6:291\n87#7:188\n85#7,8:189\n94#7:288\n81#8,6:197\n88#8,6:212\n81#8,6:229\n88#8,6:244\n96#8:253\n96#8:287\n402#9,9:203\n411#9:218\n402#9,9:235\n411#9,3:250\n412#9,2:285\n99#10:219\n96#10,9:220\n106#10:254\n777#11:270\n873#11,2:271\n*S KotlinDebug\n*F\n+ 1 RemoteFramesDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/RemoteFramesDialogKt\n*L\n46#1:115\n46#1:116,4\n46#1:123\n46#1:120,3\n46#1:124,3\n47#1:127,6\n48#1:133,6\n49#1:139,6\n50#1:145,6\n51#1:151,6\n75#1:255,6\n80#1:261,6\n83#1:267,3\n83#1:273,3\n91#1:279,6\n47#1:157\n47#1:158,2\n48#1:160\n48#1:161,2\n49#1:163\n49#1:164,2\n50#1:166\n50#1:167,2\n92#1:169,18\n67#1:187\n88#1:276\n89#1:277\n90#1:278\n64#1:289\n65#1:290\n62#1:291\n67#1:188\n67#1:189,8\n67#1:288\n67#1:197,6\n67#1:212,6\n68#1:229,6\n68#1:244,6\n68#1:253\n67#1:287\n67#1:203,9\n67#1:218\n68#1:235,9\n68#1:250,3\n67#1:285,2\n68#1:219\n68#1:220,9\n68#1:254\n84#1:270\n84#1:271,2\n*E\n"})
public final class RemoteFramesDialogKt {
    private static final Unit RemoteFramesDialog$lambda$14(Function0 $onDismiss, Function1 $onSelect, int $$changed, Composer $composer, int $force) {
        RemoteFramesDialog($onDismiss, $onSelect, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -819793524, startOffset = 2007, endOffset = 5724)
    @Composable
    public static final void RemoteFramesDialog(Function0<Unit> function0, Function1<? super String, Unit> function1, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function1, "onSelect");
        Composer $composer2 = $composer.startRestartGroup(-819793524);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-819793524, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialog (RemoteFramesDialog.kt:44)");
            }
            Scope scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
            boolean invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
            Object it$iv$iv = $composer2.rememberedValue();
            if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(RemoteProfileFrames.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv);
                obj = value$iv$iv;
            } else {
                obj = it$iv$iv;
            }
            RemoteProfileFrames repository = (RemoteProfileFrames) obj;
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj2 = value$iv;
            } else {
                obj2 = it$iv;
            }
            MutableState frames$delegate = (MutableState) obj2;
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj3 = value$iv2;
            } else {
                obj3 = it$iv2;
            }
            MutableState failed$delegate = (MutableState) obj3;
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(0, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                obj4 = value$iv3;
            } else {
                obj4 = it$iv3;
            }
            MutableState retry$delegate = (MutableState) obj4;
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv4);
                obj5 = value$iv4;
            } else {
                obj5 = it$iv4;
            }
            MutableState query$delegate = (MutableState) obj5;
            RemoteProfileFrames remoteProfileFrames = repository;
            Object it$iv5 = Integer.valueOf(RemoteFramesDialog$lambda$7(retry$delegate));
            boolean invalid$iv = $composer2.changedInstance(repository);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv5 = (Function2) new RemoteFramesDialogKt$RemoteFramesDialog$1$1(repository, failed$delegate, frames$delegate, null);
                remoteProfileFrames = remoteProfileFrames;
                it$iv5 = it$iv5;
                $composer2.updateRememberedValue(value$iv5);
                obj6 = value$iv5;
            } else {
                obj6 = it$iv6;
            }
            EffectsKt.LaunchedEffect(remoteProfileFrames, it$iv5, (Function2) obj6, $composer2, RemoteProfileFrames.$stable);
            Dialog_skikoKt.Dialog(function0, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-97298283, true, (v7, v8) -> {
                return RemoteFramesDialog$lambda$13(r4, r5, r6, r7, r8, r9, r10, v7, v8);
            }, $composer2, 54), $composer2, 432 | (14 & $dirty), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return RemoteFramesDialog$lambda$14(r1, r2, r3, v3, v4);
            });
        }
    }

    private static final List<RemoteFrameOption> RemoteFramesDialog$lambda$1(MutableState<List<RemoteFrameOption>> mutableState) {
        return (List) ((State) mutableState).getValue();
    }

    private static final void RemoteFramesDialog$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final int RemoteFramesDialog$lambda$7(MutableState<Integer> mutableState) {
        return ((Number) ((State) mutableState).getValue()).intValue();
    }

    private static final void RemoteFramesDialog$lambda$8(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    private static final String RemoteFramesDialog$lambda$10(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -97298283, startOffset = 2732, endOffset = 5722)
    @Composable
    private static final Unit RemoteFramesDialog$lambda$13(Function1 $onSelect, RemoteProfileFrames $repository, Function0 $onDismiss, MutableState $frames$delegate, MutableState $failed$delegate, MutableState $retry$delegate, MutableState $query$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-97298283, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialog.<anonymous> (RemoteFramesDialog.kt:61)");
            }
            BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(20.0f)), Alignment.Companion.getCenter(), false, ComposableLambdaKt.rememberComposableLambda(1451420799, true, (v7, v8, v9) -> {
                return RemoteFramesDialog$lambda$13$0(r5, r6, r7, r8, r9, r10, r11, v7, v8, v9);
            }, $composer, 54), $composer, 3126, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1451420799, startOffset = 2837, endOffset = 5716)
    @Composable
    private static final Unit RemoteFramesDialog$lambda$13$0(Function1 $onSelect, RemoteProfileFrames $repository, Function0 $onDismiss, MutableState $frames$delegate, MutableState $failed$delegate, MutableState $retry$delegate, MutableState $query$delegate, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1451420799, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialog.<anonymous>.<anonymous> (RemoteFramesDialog.kt:62)");
            }
            SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(880.0f), 1, (Object) null), 0.0f, 1, (Object) null), 0.0f, ComparisonsKt.minOf(Dp.box-impl($this$BoxWithConstraints.getMaxHeight-D9Ej5fM()), Dp.box-impl(Dp.constructor-impl(590.0f))).unbox-impl(), 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24.0f)), 0L, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1241042820, true, (v7, v8) -> {
                return RemoteFramesDialog$lambda$13$0$0(r9, r10, r11, r12, r13, r14, r15, v7, v8);
            }, $composer, 54), $composer, User32.WS_CAPTION, 124);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Object RemoteFramesDialog$lambda$13$0$0$0$4$0$0(RemoteFrameOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    private static final Unit RemoteFramesDialog$lambda$13$0$0$0$4$0(final List $matching, final Function1 $onSelect, final RemoteProfileFrames $repository, LazyGridScope $this$LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
        final Function1 key$iv = RemoteFramesDialogKt::RemoteFramesDialog$lambda$13$0$0$0$4$0$0;
        final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialogKt$RemoteFramesDialog$lambda$13$0$0$0$4$0$$inlined$items$default$1
            private static Void invoke$177114cc() {
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return null;
            }
        };
        $this$LazyVerticalGrid.items($matching.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialogKt$RemoteFramesDialog$lambda$13$0$0$0$4$0$$inlined$items$default$2
            private Object invoke(int index) {
                return key$iv.invoke($matching.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return key$iv.invoke($matching.get(((Number) p1).intValue()));
            }
        } : null, (Function2) null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialogKt$RemoteFramesDialog$lambda$13$0$0$0$4$0$$inlined$items$default$4
            private Object invoke(int index) {
                return contentType$iv.invoke($matching.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return contentType$iv.invoke($matching.get(((Number) p1).intValue()));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1117249557, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialogKt$RemoteFramesDialog$lambda$13$0$0$0$4$0$$inlined$items$default$5
            @FunctionKeyMeta(key = -1117249557, startOffset = 31394, endOffset = 31432)
            @Composable
            private void invoke(LazyGridItemScope $this$items, int it, Composer $composer, int $changed) {
                Object obj;
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1117249557, $dirty, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:684)");
                }
                int $changed2 = 14 & $dirty;
                RemoteFrameOption frame = (RemoteFrameOption) $matching.get(it);
                $composer.startReplaceGroup(-1836131047);
                boolean invalid$iv = $composer.changed($onSelect) | (((($changed2 & 112) ^ 48) > 32 && $composer.changedInstance(frame)) || ($changed2 & 48) == 32);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (Function0) new RemoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$1$1($onSelect, frame);
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                CardKt.Card((Function0) obj, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), "remote-frame-" + frame.getId()), false, (Shape) null, (CardColors) null, (CardElevation) null, (BorderStroke) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1897397502, true, new RemoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$2($repository, frame), $composer, 54), $composer, 100663296, 252);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                Object obj;
                LazyGridItemScope lazyGridItemScope = (LazyGridItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyGridItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1117249557, i, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:684)");
                    }
                    Object obj2 = $matching.get(iIntValue);
                    int i2 = 14 & i;
                    RemoteFrameOption remoteFrameOption = (RemoteFrameOption) obj2;
                    composer.startReplaceGroup(-1836131047);
                    boolean zChanged = composer.changed($onSelect) | ((((i2 & 112) ^ 48) > 32 && composer.changedInstance(remoteFrameOption)) || (i2 & 48) == 32);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        RemoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$1$1 remoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$1$1 = new RemoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$1$1($onSelect, remoteFrameOption);
                        composer.updateRememberedValue(remoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$1$1);
                        obj = remoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    CardKt.Card((Function0) obj, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), "remote-frame-" + remoteFrameOption.getId()), false, (Shape) null, (CardColors) null, (CardElevation) null, (BorderStroke) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1897397502, true, new RemoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$2($repository, remoteFrameOption), composer, 54), composer, 100663296, 252);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1241042820, startOffset = 3029, endOffset = 5706)
    @Composable
    private static final Unit RemoteFramesDialog$lambda$13$0$0(Function1 $onSelect, RemoteProfileFrames $repository, Function0 $onDismiss, MutableState $frames$delegate, MutableState $failed$delegate, MutableState $retry$delegate, MutableState $query$delegate, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1241042820, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialog.<anonymous>.<anonymous>.<anonymous> (RemoteFramesDialog.kt:66)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$RemoteFramesDialog_u24lambda_u2413_u240_u240_u240_u240 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Marcos Premium", RowScope.weight$default($this$RemoteFramesDialog_u24lambda_u2413_u240_u240_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleLarge(), $composer, 6, 0, 131068);
            ComposableSingletons$RemoteFramesDialogKt composableSingletons$RemoteFramesDialogKt = ComposableSingletons$RemoteFramesDialogKt.INSTANCE;
            ButtonKt.TextButton($onDismiss, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RemoteFramesDialogKt.f99lambda$1018633637, $composer, 805306368, 510);
            $composer.endNode();
            Iterable options = (List) ((State) $frames$delegate).getValue();
            if (!((Boolean) ((State) $failed$delegate).getValue()).booleanValue()) {
                if (options == null) {
                    $composer.startReplaceGroup(-262397347);
                    ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier) null, 0L, 0.0f, 0L, 0, 0.0f, $composer, 0, 63);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-262260947);
                    String strRemoteFramesDialog$lambda$10 = RemoteFramesDialog$lambda$10($query$delegate);
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = (v1) -> {
                            return RemoteFramesDialog$lambda$13$0$0$0$2$0(r0, v1);
                        };
                        strRemoteFramesDialog$lambda$10 = strRemoteFramesDialog$lambda$10;
                        $composer.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposableSingletons$RemoteFramesDialogKt composableSingletons$RemoteFramesDialogKt2 = ComposableSingletons$RemoteFramesDialogKt.INSTANCE;
                    OutlinedTextFieldKt.OutlinedTextField(strRemoteFramesDialog$lambda$10, (Function1) obj, modifierFillMaxWidth$default, false, false, (TextStyle) null, ComposableSingletons$RemoteFramesDialogKt.f100lambda$1849883976, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, User32.WS_CAPTION, 0, 8257464);
                    boolean invalid$iv = $composer.changed(RemoteFramesDialog$lambda$10($query$delegate)) | $composer.changed(options);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                        Iterable $this$filterTo$iv$iv = options;
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$filterTo$iv$iv) {
                            if (StringsKt.contains(((RemoteFrameOption) element$iv$iv).getTitle(), StringsKt.trim(RemoteFramesDialog$lambda$10($query$delegate)).toString(), true)) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        Object value$iv2 = (List) destination$iv$iv;
                        $composer.updateRememberedValue(value$iv2);
                        obj2 = value$iv2;
                    } else {
                        obj2 = it$iv2;
                    }
                    List matching = (List) obj2;
                    if (matching.isEmpty()) {
                        $composer.startReplaceGroup(-424087846);
                        TextKt.Text-Nvy7gAk("No se encontraron marcos", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(-261790584);
                        $composer.endReplaceGroup();
                    }
                    GridCells adaptive = new GridCells.Adaptive(Dp.constructor-impl(112.0f), (DefaultConstructorMarker) null);
                    Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    GridCells gridCells = adaptive;
                    Modifier modifier = null;
                    LazyGridState lazyGridState = null;
                    PaddingValues paddingValues = null;
                    boolean z = false;
                    Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontal2 = horizontal;
                    FlingBehavior flingBehavior = null;
                    boolean z2 = false;
                    OverscrollEffect overscrollEffect = null;
                    LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
                    boolean invalid$iv2 = $composer.changedInstance(matching) | $composer.changed($onSelect) | $composer.changedInstance($repository);
                    Object it$iv3 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = (v3) -> {
                            return RemoteFramesDialog$lambda$13$0$0$0$4$0(r0, r1, r2, v3);
                        };
                        gridCells = gridCells;
                        modifier = null;
                        lazyGridState = null;
                        paddingValues = null;
                        z = false;
                        vertical = vertical;
                        horizontal2 = horizontal2;
                        flingBehavior = null;
                        z2 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer.updateRememberedValue(value$iv3);
                        obj3 = value$iv3;
                    } else {
                        obj3 = it$iv3;
                    }
                    LazyGridDslKt.LazyVerticalGrid(gridCells, modifier, lazyGridState, paddingValues, z, vertical, horizontal2, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj3, $composer, 1769472, 0, 1950);
                    $composer.endReplaceGroup();
                }
            } else {
                $composer.startReplaceGroup(-262588865);
                TextKt.Text-Nvy7gAk("No se pudieron cargar los marcos", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                Object it$iv4 = $composer.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = () -> {
                        return RemoteFramesDialog$lambda$13$0$0$0$1$0(r0);
                    };
                    $composer.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = it$iv4;
                }
                ComposableSingletons$RemoteFramesDialogKt composableSingletons$RemoteFramesDialogKt3 = ComposableSingletons$RemoteFramesDialogKt.INSTANCE;
                ButtonKt.TextButton((Function0) obj4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RemoteFramesDialogKt.lambda$1743169874, $composer, 805306374, 510);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit RemoteFramesDialog$lambda$13$0$0$0$1$0(MutableState $retry$delegate) {
        $retry$delegate.setValue(Integer.valueOf(RemoteFramesDialog$lambda$7($retry$delegate) + 1));
        return Unit.INSTANCE;
    }

    private static final Unit RemoteFramesDialog$lambda$13$0$0$0$2$0(MutableState $query$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $query$delegate.setValue(it);
        return Unit.INSTANCE;
    }
}
