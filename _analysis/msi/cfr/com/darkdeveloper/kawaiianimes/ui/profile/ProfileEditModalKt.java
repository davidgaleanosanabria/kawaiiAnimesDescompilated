/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.FocusableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.IntState
 *  androidx.compose.runtime.MutableIntState
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotIntStateKt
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
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.draw.ShadowKt
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.focus.FocusRequesterModifierKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Intrinsics$Kotlin
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KFunction
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopShapes;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopTextFieldKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileForm;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u00d4\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\b2h\u0010\f\u001ad\u0012\u0015\u0012\u0013\u0018\u00010\b\u00a2\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\b\u00a2\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\b\u00a2\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0015\u0012\u0013\u0018\u00010\b\u00a2\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00040\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00040\u0014\u00a2\u0006\u0002\b\u0016H\u0001b\u0002\b\u0016b\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u00a2\u0006\u0002\u0010\u0017\u001aa\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u0006H\u0003b\u0002\b\u0016b\f\b&\u0012\b\b'\u0012\u0004\b\b((\u00a2\u0006\u0004\b$\u0010%\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010)\u001a\u00020*X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010+\"\u000e\u0010,\u001a\u00020-X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010.\u001a\u00020-X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010/\u001a\u00020-X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u00100\u001a\u00020-X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u00061\u00b2\u0006\n\u0010\u000f\u001a\u00020\bX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0010\u001a\u00020\bX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0011\u001a\u00020\bX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0012\u001a\u00020\bX\u008a\u008e\u0002\u00b2\u0006\n\u00102\u001a\u00020-X\u008a\u008e\u0002"}, d2={"Accent", "Landroidx/compose/ui/graphics/Color;", "J", "ProfileEditModal", "", "visible", "", "currentName", "", "currentEmail", "loading", "error", "onSave", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "email", "currentPassword", "password", "onDismiss", "Lkotlin/Function0;", "extra", "Landroidx/compose/runtime/Composable;", "(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "ModalAction", "label", "background", "enabled", "focused", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "busy", "ModalAction-oC9nPe0", "(Ljava/lang/String;JZZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PANEL_WIDTH", "Landroidx/compose/ui/unit/Dp;", "F", "FIELD_COUNT", "", "CANCEL_INDEX", "SAVE_INDEX", "LAST_INDEX", "KawaiiAnimesKMP:composeApp", "index"})
@SourceDebugExtension(value={"SMAP\nProfileEditModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileEditModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileEditModalKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,207:1\n1047#2,6:208\n1047#2,6:216\n1047#2,6:273\n1047#2,6:279\n1047#2,6:285\n1047#2,6:291\n1047#2,6:297\n1047#2,6:303\n1047#2,6:309\n1047#2,6:315\n1047#2,6:321\n1047#2,6:329\n1047#2,6:368\n1047#2,6:374\n1047#2,6:380\n1047#2,6:386\n1047#2,6:424\n142#3:214\n142#3:215\n142#3:222\n142#3:223\n142#3:252\n142#3:327\n142#3:328\n142#3:335\n142#3:336\n142#3:392\n142#3:438\n99#4,6:224\n106#4:256\n99#4:393\n97#4,8:394\n106#4:433\n81#5,6:230\n88#5,6:245\n96#5:255\n81#5,6:346\n88#5,6:361\n81#5,6:402\n88#5,6:417\n96#5:432\n96#5:436\n402#6,9:236\n411#6:251\n412#6,2:253\n402#6,9:352\n411#6:367\n402#6,9:408\n411#6:423\n412#6,2:430\n412#6,2:434\n85#7:257\n117#7,2:258\n85#7:260\n117#7,2:261\n85#7:263\n117#7,2:264\n85#7:266\n117#7,2:267\n78#8:269\n111#8,2:270\n1#9:272\n87#10:337\n85#10,8:338\n94#10:437\n*S KotlinDebug\n*F\n+ 1 ProfileEditModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileEditModalKt\n*L\n75#1:208,6\n192#1:216,6\n76#1:273,6\n77#1:279,6\n78#1:285,6\n79#1:291,6\n83#1:297,6\n84#1:303,6\n85#1:309,6\n92#1:315,6\n160#1:321,6\n166#1:329,6\n171#1:368,6\n172#1:374,6\n173#1:380,6\n174#1:386,6\n179#1:424,6\n189#1:214\n191#1:215\n193#1:222\n194#1:223\n197#1:252\n162#1:327\n165#1:328\n167#1:335\n168#1:336\n177#1:392\n202#1:438\n187#1:224,6\n187#1:256\n177#1:393\n177#1:394,8\n177#1:433\n187#1:230,6\n187#1:245,6\n187#1:255\n156#1:346,6\n156#1:361,6\n177#1:402,6\n177#1:417,6\n177#1:432\n156#1:436\n187#1:236,9\n187#1:251\n187#1:253,2\n156#1:352,9\n156#1:367\n177#1:408,9\n177#1:423\n177#1:430,2\n156#1:434,2\n76#1:257\n76#1:258,2\n77#1:260\n77#1:261,2\n78#1:263\n78#1:264,2\n79#1:266\n79#1:267,2\n85#1:269\n85#1:270,2\n156#1:337\n156#1:338,8\n156#1:437\n*E\n"})
public final class ProfileEditModalKt {
    private static final long Accent = ColorKt.Color((long)4282557941L);
    private static final float PANEL_WIDTH = Dp.constructor-impl((float)440.0f);
    private static final int FIELD_COUNT = 4;
    private static final int CANCEL_INDEX = 4;
    private static final int SAVE_INDEX = 5;
    private static final int LAST_INDEX = 5;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=-1952949189, startOffset=2961, endOffset=8937)
    public static final void ProfileEditModal(boolean visible, String currentName, String currentEmail, boolean loading, String error, Function4<? super String, ? super String, ? super String, ? super String, Unit> onSave, Function0<Unit> onDismiss, Function2<? super Composer, ? super Integer, Unit> extra, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)currentName, (String)"currentName");
        Intrinsics.checkNotNullParameter((Object)currentEmail, (String)"currentEmail");
        Intrinsics.checkNotNullParameter(onSave, (String)"onSave");
        Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
        Intrinsics.checkNotNullParameter(extra, (String)"extra");
        $composer = $composer.startRestartGroup(-1952949189);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(visible) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)currentName) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed((Object)currentEmail) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(loading) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changed((Object)error) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onSave) ? 131072 : 65536;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 0x100000 : 524288;
        }
        if (($changed & 0xC00000) == 0) {
            $dirty |= $composer.changedInstance(extra) ? 0x800000 : 0x400000;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1952949189, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ProfileEditModal (ProfileEditModal.kt:73)");
            }
            boolean bl = visible;
            Composer composer = $composer;
            boolean invalid$iv = ($dirty & 0x1C00) == 2048 | ($dirty & 0x380000) == 0x100000;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                invalid$iv = bl;
                it$iv = () -> ProfileEditModalKt.ProfileEditModal$lambda$0$0(loading, onDismiss);
                bl = invalid$iv;
                Object value$iv = it$iv;
                $this$cache$iv.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            composer = (Function0)object;
            DesktopScreenModalKt.ModalScrim(bl, (Function0<Unit>)composer, SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)788639012, (boolean)true, (arg_0, arg_1) -> ProfileEditModalKt.ProfileEditModal$lambda$1(currentEmail, currentName, loading, onDismiss, onSave, error, extra, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0xD80 | 0xE & $dirty, 0);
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ProfileEditModalKt.ProfileEditModal$lambda$2(bl, (String)var1_1, (String)var2_2, (boolean)var3_3, error, onSave, onDismiss, extra, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1669193479, startOffset=8959, endOffset=9969)
    private static final void ModalAction-oC9nPe0(String label, long background, boolean enabled, boolean focused, Function0<Unit> onClick, Modifier modifier, boolean busy, Composer $composer, int $changed, int n) {
        int $dirty;
        block25: {
            int n2;
            int n3;
            block24: {
                block23: {
                    $composer = $composer.startRestartGroup(1669193479);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)label) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(background) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed(enabled) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changed(focused) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changedInstance(onClick) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty |= $composer.changed((Object)modifier) ? 131072 : 65536;
                    }
                    if ((n & 0x40) == 0) break block23;
                    n3 = $dirty;
                    n2 = 0x180000;
                    break block24;
                }
                if (($changed & 0x180000) != 0) break block25;
                n3 = $dirty;
                n2 = $composer.changed(busy) ? 0x100000 : 524288;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x92493) != 599186, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            MutableInteractionSource mutableInteractionSource;
            MutableInteractionSource mutableInteractionSource2;
            MutableInteractionSource value$iv;
            if ((n & 0x40) != 0) {
                busy = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1669193479, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ModalAction (ProfileEditModal.kt:185)");
            }
            Modifier modifier2 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)modifier, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f)))), (long)(enabled ? background : Color.copy-wmQWz5c$default((long)background, (float)0.35f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f))));
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                mutableInteractionSource2 = value$iv;
            } else {
                mutableInteractionSource2 = value$iv;
            }
            value$iv = mutableInteractionSource = (MutableInteractionSource)mutableInteractionSource2;
            modifier2 = PaddingKt.padding-VpY3zN4$default((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)modifier2, (MutableInteractionSource)value$iv, null, (boolean)enabled, null, null, onClick, (int)24, null), (float)0.0f, (float)Dp.constructor-impl((float)13.0f), (int)1, null);
            value$iv = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl((float)8.0f), Alignment.Companion.getCenterHorizontally());
            mutableInteractionSource = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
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
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            if (busy) {
                $composer2.startReplaceGroup(1792210574);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f)), (long)Color.Companion.getWhite-0d7_KjU(), (float)Dp.constructor-impl((float)2.0f), (long)0L, (int)0, (float)0.0f, (Composer)$composer2, (int)438, (int)56);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-275951913);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk((String)label, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(enabled ? 1.0f : 0.5f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)14), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x186000 | 0xE & $dirty), (int)0, (int)262058);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_2;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ProfileEditModalKt.ModalAction_oC9nPe0$lambda$2(string2, (long)var1_1, (boolean)var3_2, focused, onClick, modifier, busy, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final String ProfileEditModal$lambda$1$1(MutableState<String> $name$delegate) {
        State state2 = (State)$name$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileEditModal$lambda$1$2(MutableState<String> $name$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final String ProfileEditModal$lambda$1$4(MutableState<String> $email$delegate) {
        State state2 = (State)$email$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileEditModal$lambda$1$5(MutableState<String> $email$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final String ProfileEditModal$lambda$1$7(MutableState<String> $currentPassword$delegate) {
        State state2 = (State)$currentPassword$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileEditModal$lambda$1$8(MutableState<String> $currentPassword$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final String ProfileEditModal$lambda$1$10(MutableState<String> $password$delegate) {
        State state2 = (State)$password$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileEditModal$lambda$1$11(MutableState<String> $password$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final int ProfileEditModal$lambda$1$15(MutableIntState $index$delegate) {
        MutableIntState mutableIntState = (IntState)$index$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileEditModal$lambda$1$16(MutableIntState $index$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileEditModal$lambda$1$focusAt(MutableIntState index$delegate, List<FocusRequester> fields, FocusRequester panelFocus, int target) {
        void var3_5;
        ProfileEditModalKt.ProfileEditModal$lambda$1$16(index$delegate, RangesKt.coerceIn((int)var3_5, (int)0, (int)5));
        if (ProfileEditModalKt.ProfileEditModal$lambda$1$15(index$delegate) < 4) {
            try {
                MutableIntState mutableIntState;
                void var1_3;
                Result.constructor-impl((Object)FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)((FocusRequester)var1_3.get(ProfileEditModalKt.ProfileEditModal$lambda$1$15(mutableIntState))), (int)0, (int)1, null));
                return;
            }
            catch (Throwable throwable) {
                Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
                return;
            }
        }
        try {
            void var2_4;
            Result.constructor-impl((Object)FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)var2_4, (int)0, (int)1, null));
            return;
        }
        catch (Throwable throwable) {
            Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileEditModal$lambda$1$save(Function4<? super String, ? super String, ? super String, ? super String, Unit> $onSave, MutableState<String> name$delegate, String $currentName, MutableState<String> email$delegate, String $currentEmail, MutableState<String> currentPassword$delegate, MutableState<String> password$delegate) {
        void var1_1;
        void var3_6;
        void var2_3;
        String it;
        Object object = ProfileEditModalKt.ProfileEditModal$lambda$1$1(name$delegate);
        name$delegate = object;
        Function4<? super String, ? super String, ? super String, ? super String, Unit> function4 = $onSave;
        boolean bl = !Intrinsics.areEqual((Object)it, (Object)var2_3) && !StringsKt.isBlank((CharSequence)it);
        Object object2 = bl ? object : null;
        object = ProfileEditModalKt.ProfileEditModal$lambda$1$4((MutableState<String>)var3_6);
        it = object;
        Object object3 = object2;
        boolean bl2 = !Intrinsics.areEqual((Object)it, (Object)$currentEmail) && !StringsKt.isBlank((CharSequence)it);
        Object object4 = bl2 ? object : null;
        object = ProfileEditModalKt.ProfileEditModal$lambda$1$7(currentPassword$delegate);
        Object object5 = object4;
        boolean bl3 = !StringsKt.isBlank((CharSequence)ProfileEditModalKt.ProfileEditModal$lambda$1$10(password$delegate));
        Object object6 = bl3 ? object : null;
        object = ProfileEditModalKt.ProfileEditModal$lambda$1$10(password$delegate);
        it = object;
        Object object7 = object6;
        boolean bl4 = !StringsKt.isBlank((CharSequence)((CharSequence)var1_1));
        function4.invoke(object3, object5, object7, bl4 ? object : null);
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean ProfileEditModal$lambda$1$handleKey(boolean $loading, Function0<Unit> $onDismiss, boolean canSave, MutableIntState index$delegate, Function4<? super String, ? super String, ? super String, ? super String, Unit> $onSave, MutableState<String> name$delegate, String $currentName, MutableState<String> email$delegate, String $currentEmail, MutableState<String> currentPassword$delegate, MutableState<String> password$delegate, List<FocusRequester> fields, FocusRequester panelFocus, Object event) {
        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
            return false;
        }
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
            if (!$loading) {
                $onDismiss.invoke();
            }
            return true;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            ProfileEditModalKt.ProfileEditModal$lambda$1$focusAt(index$delegate, fields, panelFocus, ProfileEditModalKt.ProfileEditModal$lambda$1$15(index$delegate) + 1);
            return true;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            ProfileEditModalKt.ProfileEditModal$lambda$1$focusAt(index$delegate, fields, panelFocus, ProfileEditModalKt.ProfileEditModal$lambda$1$15(index$delegate) - 1);
            return true;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getTab-EK5gGoQ())) {
            ProfileEditModalKt.ProfileEditModal$lambda$1$focusAt(index$delegate, fields, panelFocus, KeyEvent_desktopKt.isShiftPressed-ZmokQxo((Object)event) ? ProfileEditModalKt.ProfileEditModal$lambda$1$15(index$delegate) - 1 : ProfileEditModalKt.ProfileEditModal$lambda$1$15(index$delegate) + 1);
            return true;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (ProfileEditModalKt.ProfileEditModal$lambda$1$15(index$delegate) >= 4) {
                ProfileEditModalKt.ProfileEditModal$lambda$1$focusAt(index$delegate, fields, panelFocus, 4);
                return true;
            }
            return false;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            if (ProfileEditModalKt.ProfileEditModal$lambda$1$15(index$delegate) >= 4) {
                ProfileEditModalKt.ProfileEditModal$lambda$1$focusAt(index$delegate, fields, panelFocus, 5);
                return true;
            }
            return false;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
            void var3_3;
            if (ProfileEditModalKt.ProfileEditModal$lambda$1$15(index$delegate) < 3 && !Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), (long)Key.Companion.getSpacebar-EK5gGoQ())) {
                ProfileEditModalKt.ProfileEditModal$lambda$1$focusAt(index$delegate, fields, panelFocus, ProfileEditModalKt.ProfileEditModal$lambda$1$15(index$delegate) + 1);
                return true;
            }
            if (ProfileEditModalKt.ProfileEditModal$lambda$1$15(index$delegate) == 3 && !Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), (long)Key.Companion.getSpacebar-EK5gGoQ())) {
                if (canSave) {
                    ProfileEditModalKt.ProfileEditModal$lambda$1$save($onSave, name$delegate, $currentName, email$delegate, $currentEmail, currentPassword$delegate, password$delegate);
                } else {
                    ProfileEditModalKt.ProfileEditModal$lambda$1$focusAt(index$delegate, fields, panelFocus, 4);
                }
                return true;
            }
            if (ProfileEditModalKt.ProfileEditModal$lambda$1$15(index$delegate) == 4) {
                boolean bl;
                if (!bl) {
                    void var1_1;
                    var1_1.invoke();
                }
                return true;
            }
            if (ProfileEditModalKt.ProfileEditModal$lambda$1$15((MutableIntState)var3_3) == 5) {
                void var2_2;
                if (var2_2 != false) {
                    ProfileEditModalKt.ProfileEditModal$lambda$1$save($onSave, name$delegate, $currentName, email$delegate, $currentEmail, currentPassword$delegate, password$delegate);
                }
                return true;
            }
            return false;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileEditModal$lambda$0$0(boolean $loading, Function0 $onDismiss) {
        if (!$loading) {
            void var1_1;
            var1_1.invoke();
        }
        return Unit.INSTANCE;
    }

    private static final Unit ProfileEditModal$lambda$1$26$0() {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileEditModal$lambda$1$27$0$0(MutableState $name$delegate, String it) {
        void var1_1;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        mutableState.setValue((Object)var1_1);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileEditModal$lambda$1$27$1$0(MutableIntState $index$delegate, boolean it) {
        if (it) {
            MutableIntState mutableIntState;
            ProfileEditModalKt.ProfileEditModal$lambda$1$16(mutableIntState, 0);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileEditModal$lambda$1$27$2$0(MutableState $email$delegate, String it) {
        void var1_1;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        mutableState.setValue((Object)var1_1);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileEditModal$lambda$1$27$3$0(MutableIntState $index$delegate, boolean it) {
        if (it) {
            MutableIntState mutableIntState;
            ProfileEditModalKt.ProfileEditModal$lambda$1$16(mutableIntState, 1);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileEditModal$lambda$1$27$4$0(MutableState $currentPassword$delegate, String it) {
        void var1_1;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        mutableState.setValue((Object)var1_1);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileEditModal$lambda$1$27$5$0(MutableIntState $index$delegate, boolean it) {
        if (it) {
            MutableIntState mutableIntState;
            ProfileEditModalKt.ProfileEditModal$lambda$1$16(mutableIntState, 2);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileEditModal$lambda$1$27$6$0(MutableState $password$delegate, String it) {
        void var1_1;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        mutableState.setValue((Object)var1_1);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileEditModal$lambda$1$27$7$0(MutableIntState $index$delegate, boolean it) {
        if (it) {
            MutableIntState mutableIntState;
            ProfileEditModalKt.ProfileEditModal$lambda$1$16(mutableIntState, 3);
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=788639012, startOffset=3374, endOffset=8935)
    private static final Unit ProfileEditModal$lambda$1(String $currentEmail, String $currentName, boolean $loading, Function0 $onDismiss, Function4 $onSave, String $error, Function2 $extra, Composer $composer, int $changed) {
        block56: {
            block55: {
                if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) break block55;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)788639012, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ProfileEditModal.<anonymous> (ProfileEditModal.kt:75)");
                }
                if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)$currentName, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v0 = value$iv;
                } else {
                    v0 = it$iv;
                }
                name$delegate = var9_15 = (MutableState)v0;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)$currentEmail, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v1 = value$iv;
                } else {
                    v1 = it$iv;
                }
                $this$cache$iv = (MutableState)v1;
                email$delegate = $this$cache$iv;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v2 = value$iv;
                } else {
                    v2 = it$iv;
                }
                $this$cache$iv = (MutableState)v2;
                currentPassword$delegate = $this$cache$iv;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                    $this$cache$iv.updateRememberedValue(value$iv);
                    v3 = value$iv;
                } else {
                    v3 = it$iv;
                }
                $this$cache$iv = (MutableState)v3;
                password$delegate = $this$cache$iv;
                if (Intrinsics.areEqual((Object)ProfileEditModalKt.ProfileEditModal$lambda$1$4((MutableState<String>)email$delegate), (Object)$currentEmail) || !(StringsKt.isBlank((CharSequence)ProfileEditModalKt.ProfileEditModal$lambda$1$4((MutableState<String>)email$delegate)) == false)) ** GOTO lbl-1000
                if (!ProfileForm.emailValid(ProfileEditModalKt.ProfileEditModal$lambda$1$4((MutableState<String>)email$delegate))) {
                    v4 = "Correo no v\u00e1lido";
                } else lbl-1000:
                // 2 sources

                {
                    v4 = emailError = null;
                }
                if (!(((CharSequence)ProfileEditModalKt.ProfileEditModal$lambda$1$10((MutableState<String>)password$delegate)).length() > 0)) ** GOTO lbl-1000
                if (ProfileEditModalKt.ProfileEditModal$lambda$1$10((MutableState<String>)password$delegate).length() < ProfileForm.INSTANCE.getMIN_PASSWORD()) {
                    v5 = "M\u00ednimo " + ProfileForm.INSTANCE.getMIN_PASSWORD() + " caracteres";
                } else lbl-1000:
                // 2 sources

                {
                    v5 = null;
                }
                passwordError = v5;
                canSave = ProfileForm.INSTANCE.canSave(ProfileEditModalKt.ProfileEditModal$lambda$1$1((MutableState<String>)name$delegate), ProfileEditModalKt.ProfileEditModal$lambda$1$4((MutableState<String>)email$delegate), ProfileEditModalKt.ProfileEditModal$lambda$1$7((MutableState<String>)currentPassword$delegate), ProfileEditModalKt.ProfileEditModal$lambda$1$10((MutableState<String>)password$delegate), (Pair<String, String>)TuplesKt.to((Object)$currentName, (Object)$currentEmail), $loading);
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    it$iv = new ArrayList(4);
                    for (value$iv = 0; value$iv < 4; ++value$iv) {
                        it$iv = it$iv;
                        it$iv.add(new FocusRequester());
                    }
                    value$iv = (List)it$iv;
                    $this$cache$iv.updateRememberedValue(value$iv);
                    v6 = value$iv;
                } else {
                    v6 = it$iv;
                }
                it$iv = (List)v6;
                fields = it$iv;
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = new FocusRequester();
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv);
                    v7 = value$iv;
                } else {
                    v7 = value$iv;
                }
                $this$cache$iv = (FocusRequester)v7;
                panelFocus = $this$cache$iv;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotIntStateKt.mutableIntStateOf((int)0);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v8 = value$iv;
                } else {
                    v8 = it$iv;
                }
                it$iv = (MutableIntState)v8;
                index$delegate = it$iv;
                v9 = Unit.INSTANCE;
                $this$cache$iv = $composer;
                invalid$iv = $composer.changedInstance((Object)fields);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var74_32 = v9;
                    var75_33 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(index$delegate, (List<FocusRequester>)fields, panelFocus, null){
                        private int label;
                        private /* synthetic */ MutableIntState $index$delegate;
                        private /* synthetic */ List<FocusRequester> $fields;
                        private /* synthetic */ FocusRequester $panelFocus;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$index$delegate = var1_1;
                            this.$fields = var2_2;
                            this.$panelFocus = var3_3;
                            super(2, $completion);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            ProfileEditModalKt.access$ProfileEditModal$lambda$1$focusAt(this.$index$delegate, this.$fields, this.$panelFocus, 0);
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
                    v9 = var74_32;
                    value$iv = var75_33;
                    $this$cache$iv.updateRememberedValue(value$iv);
                    v10 = value$iv;
                } else {
                    v10 = value$iv;
                }
                value$iv = (Function2)v10;
                EffectsKt.LaunchedEffect((Object)v9, (Function2)value$iv, (Composer)$composer, (int)6);
                v11 = FocusableKt.focusable$default((Modifier)FocusRequesterModifierKt.focusRequester((Modifier)((Modifier)Modifier.Companion), (FocusRequester)panelFocus), (boolean)false, null, (int)3, null);
                $this$cache$iv = $composer;
                invalid$iv = $composer.changed($loading) | $composer.changed((Object)$onDismiss) | $composer.changedInstance((Object)fields) | $composer.changed(canSave) | $composer.changed((Object)$onSave) | $composer.changed((Object)$currentName) | $composer.changed((Object)$currentEmail);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var74_32 = v11;
                    var75_33 = (KFunction)new Function1<KeyEvent, Boolean>($loading, (Function0<Unit>)$onDismiss, canSave, index$delegate, (Function4<? super String, ? super String, ? super String, ? super String, Unit>)$onSave, (MutableState<String>)name$delegate, $currentName, (MutableState<String>)email$delegate, $currentEmail, (MutableState<String>)currentPassword$delegate, (MutableState<String>)password$delegate, (List<FocusRequester>)fields, panelFocus){
                        private /* synthetic */ boolean $loading;
                        private /* synthetic */ Function0<Unit> $onDismiss;
                        private /* synthetic */ boolean $canSave;
                        private /* synthetic */ MutableIntState $index$delegate;
                        private /* synthetic */ Function4<String, String, String, String, Unit> $onSave;
                        private /* synthetic */ MutableState<String> $name$delegate;
                        private /* synthetic */ String $currentName;
                        private /* synthetic */ MutableState<String> $email$delegate;
                        private /* synthetic */ String $currentEmail;
                        private /* synthetic */ MutableState<String> $currentPassword$delegate;
                        private /* synthetic */ MutableState<String> $password$delegate;
                        private /* synthetic */ List<FocusRequester> $fields;
                        private /* synthetic */ FocusRequester $panelFocus;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$loading = var1_1;
                            this.$onDismiss = var2_2;
                            this.$canSave = var3_3;
                            this.$index$delegate = $index$delegate;
                            this.$onSave = $onSave;
                            this.$name$delegate = $name$delegate;
                            this.$currentName = $currentName;
                            this.$email$delegate = $email$delegate;
                            this.$currentEmail = $currentEmail;
                            this.$currentPassword$delegate = $currentPassword$delegate;
                            this.$password$delegate = $password$delegate;
                            this.$fields = $fields;
                            this.$panelFocus = $panelFocus;
                            super(1, Intrinsics.Kotlin.class, "handleKey", "ProfileEditModal$lambda$1$handleKey(ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/MutableIntState;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/MutableState;Ljava/lang/String;Landroidx/compose/runtime/MutableState;Ljava/lang/String;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Ljava/util/List;Landroidx/compose/ui/focus/FocusRequester;Ljava/lang/Object;)Z", 0);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Boolean invoke-ZmokQxo(Object p0) {
                            void var1_1;
                            Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                            return ProfileEditModalKt.access$ProfileEditModal$lambda$1$handleKey(this.$loading, this.$onDismiss, this.$canSave, this.$index$delegate, this.$onSave, this.$name$delegate, this.$currentName, this.$email$delegate, this.$currentEmail, this.$currentPassword$delegate, this.$password$delegate, this.$fields, this.$panelFocus, var1_1);
                        }
                    };
                    v11 = var74_32;
                    value$iv = var75_33;
                    $this$cache$iv.updateRememberedValue(value$iv);
                    v12 = value$iv;
                } else {
                    v12 = value$iv;
                }
                v13 = (KFunction)v12;
                value$iv = v13;
                v14 = new Color[2];
                value$iv = v14;
                v14[0] = Color.box-impl((long)ColorKt.Color((long)4280098087L));
                value$iv[1] = Color.box-impl((long)ColorKt.Color((long)0xFF111118L));
                v15 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background$default((Modifier)ClipKt.clip((Modifier)ShadowKt.shadow-s4CzXII$default((Modifier)SizeKt.width-3ABfNKs((Modifier)KeyInputModifierKt.onPreviewKeyEvent((Modifier)v11, (Function1)((Function1)v13)), (float)ProfileEditModalKt.PANEL_WIDTH), (float)Dp.constructor-impl((float)36.0f), (Shape)((Shape)DesktopShapes.INSTANCE.getModal()), (boolean)false, (long)Color.Companion.getBlack-0d7_KjU(), (long)ProfileEditModalKt.Accent, (int)4, null), (Shape)((Shape)DesktopShapes.INSTANCE.getModal())), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])value$iv), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)DesktopShapes.INSTANCE.getModal()));
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    var74_32 = v15;
                    var75_33 = InteractionSourceKt.MutableInteractionSource();
                    v15 = var74_32;
                    value$iv = var75_33;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v16 = value$iv;
                } else {
                    v16 = it$iv;
                }
                it$iv = (MutableInteractionSource)v16;
                v17 /* !! */  = it$iv;
                v18 = null;
                v19 = false;
                v20 = null;
                v21 = null;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    var75_33 = v17 /* !! */ ;
                    var74_32 = v15;
                    var76_34 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ProfileEditModal$lambda$1$26$0(), ()Lkotlin/Unit;)();
                    v15 = var74_32;
                    v17 /* !! */  = var75_33;
                    v18 = null;
                    v19 = false;
                    v20 = null;
                    v21 = null;
                    value$iv = var76_34;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v22 = value$iv;
                } else {
                    v22 = it$iv;
                }
                it$iv = (Function0)v22;
                it$iv = PaddingKt.padding-3ABfNKs((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)v15, (MutableInteractionSource)v17 /* !! */ , v18, (boolean)v19, v20, v21, (Function0)it$iv, (int)28, null), (float)Dp.constructor-impl((float)28.0f));
                $this$cache$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
                $composer$iv = $composer;
                horizontalAlignment$iv = Alignment.Companion.getStart();
                measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
                $composer = measurePolicy$iv;
                $composer$iv$iv = $composer$iv;
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                var21_35 = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv = $composer$iv$iv;
                if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv.startReusableNode();
                if ($composer$iv$iv$iv.getInserting()) {
                    $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv = $composer$iv$iv$iv;
                (ColumnScope)ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk((String)"Editar perfil", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)22), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0x186186, (int)0, (int)262058);
                v23 = "Nombre de usuario";
                v24 = ProfileEditModalKt.ProfileEditModal$lambda$1$1((MutableState<String>)name$delegate);
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    it$iv = v24;
                    var20_28 = v23;
                    var21_35 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ProfileEditModal$lambda$1$27$0$0(androidx.compose.runtime.MutableState java.lang.String ), (Ljava/lang/String;)Lkotlin/Unit;)((MutableState)name$delegate);
                    v23 = var20_28;
                    v24 = it$iv;
                    value$iv = var21_35;
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv);
                    v25 = value$iv;
                } else {
                    v25 = value$iv;
                }
                v26 = value$iv = (Function1)v25;
                v27 = null;
                v28 = false;
                v29 = null;
                v30 = $loading == false;
                v31 = (FocusRequester)fields.get(0);
                v32 = null;
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    var22_36 = v31;
                    var23_37 = v30;
                    var21_35 = v26;
                    it$iv = v24;
                    var20_28 = v23;
                    var24_38 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ProfileEditModal$lambda$1$27$1$0(androidx.compose.runtime.MutableIntState boolean ), (Ljava/lang/Boolean;)Lkotlin/Unit;)((MutableIntState)index$delegate);
                    v23 = var20_28;
                    v24 = it$iv;
                    v26 = var21_35;
                    v27 = null;
                    v28 = false;
                    v29 = null;
                    v30 = var23_37;
                    v31 = var22_36;
                    v32 = null;
                    value$iv = var24_38;
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv);
                    v33 = value$iv;
                } else {
                    v33 = value$iv;
                }
                value$iv = v33;
                DesktopTextFieldKt.DesktopTextField(v23, (String)v24, (Function1<? super String, Unit>)v26, v27, v28, v29, v30, v31, v32, (Function1<? super Boolean, Unit>)v33, $composer, 805306758, 312);
                v34 = "Correo electr\u00f3nico";
                v35 = ProfileEditModalKt.ProfileEditModal$lambda$1$4((MutableState<String>)email$delegate);
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    it$iv = v35;
                    var20_28 = v34;
                    var21_35 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ProfileEditModal$lambda$1$27$2$0(androidx.compose.runtime.MutableState java.lang.String ), (Ljava/lang/String;)Lkotlin/Unit;)((MutableState)email$delegate);
                    v34 = var20_28;
                    v35 = it$iv;
                    value$iv = var21_35;
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv);
                    v36 = value$iv;
                } else {
                    v36 = value$iv;
                }
                v37 = value$iv = v36;
                v38 = null;
                v39 = false;
                v40 = emailError;
                v41 = $loading == false;
                v42 = (FocusRequester)fields.get(1);
                v43 = null;
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    var22_36 = v42;
                    var23_37 = v41;
                    emailError = v40;
                    var21_35 = v37;
                    it$iv = v35;
                    var20_28 = v34;
                    var24_38 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ProfileEditModal$lambda$1$27$3$0(androidx.compose.runtime.MutableIntState boolean ), (Ljava/lang/Boolean;)Lkotlin/Unit;)((MutableIntState)index$delegate);
                    v34 = var20_28;
                    v35 = it$iv;
                    v37 = var21_35;
                    v38 = null;
                    v39 = false;
                    v40 = emailError;
                    v41 = var23_37;
                    v42 = var22_36;
                    v43 = null;
                    value$iv = var24_38;
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv);
                    v44 = value$iv;
                } else {
                    v44 = value$iv;
                }
                value$iv = v44;
                DesktopTextFieldKt.DesktopTextField(v34, (String)v35, (Function1<? super String, Unit>)v37, v38, v39, v40, v41, v42, v43, (Function1<? super Boolean, Unit>)v44, $composer, 805306758, 280);
                v45 = "Contrase\u00f1a actual";
                v46 = ProfileEditModalKt.ProfileEditModal$lambda$1$7((MutableState<String>)currentPassword$delegate);
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    it$iv = v46;
                    var20_28 = v45;
                    var21_35 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ProfileEditModal$lambda$1$27$4$0(androidx.compose.runtime.MutableState java.lang.String ), (Ljava/lang/String;)Lkotlin/Unit;)((MutableState)currentPassword$delegate);
                    v45 = var20_28;
                    v46 = it$iv;
                    value$iv = var21_35;
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv);
                    v47 = value$iv;
                } else {
                    v47 = value$iv;
                }
                v48 = value$iv = v47;
                v49 = null;
                v50 = true;
                v51 = null;
                v52 = $loading == false;
                v53 = (FocusRequester)fields.get(2);
                v54 = null;
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    var22_36 = v53;
                    var23_37 = v52;
                    var21_35 = v48;
                    it$iv = v46;
                    var20_28 = v45;
                    var24_38 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ProfileEditModal$lambda$1$27$5$0(androidx.compose.runtime.MutableIntState boolean ), (Ljava/lang/Boolean;)Lkotlin/Unit;)((MutableIntState)index$delegate);
                    v45 = var20_28;
                    v46 = it$iv;
                    v48 = var21_35;
                    v49 = null;
                    v50 = true;
                    v51 = null;
                    v52 = var23_37;
                    v53 = var22_36;
                    v54 = null;
                    value$iv = var24_38;
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv);
                    v55 = value$iv;
                } else {
                    v55 = value$iv;
                }
                value$iv = v55;
                DesktopTextFieldKt.DesktopTextField(v45, (String)v46, (Function1<? super String, Unit>)v48, v49, v50, v51, v52, v53, v54, (Function1<? super Boolean, Unit>)v55, $composer, 805331334, 296);
                v56 = "Contrase\u00f1a nueva";
                v57 = ProfileEditModalKt.ProfileEditModal$lambda$1$10((MutableState<String>)password$delegate);
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    it$iv = v57;
                    var20_28 = v56;
                    var21_35 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ProfileEditModal$lambda$1$27$6$0(androidx.compose.runtime.MutableState java.lang.String ), (Ljava/lang/String;)Lkotlin/Unit;)((MutableState)password$delegate);
                    v56 = var20_28;
                    v57 = it$iv;
                    value$iv = var21_35;
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv);
                    v58 = value$iv;
                } else {
                    v58 = value$iv;
                }
                v59 = value$iv = v58;
                v60 = null;
                v61 = true;
                v62 = passwordError;
                v63 = $loading == false;
                v64 = (FocusRequester)fields.get(3);
                v65 = null;
                $this$cache$iv /* !! */  = $composer;
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    var22_36 = v64;
                    var23_37 = v63;
                    emailError = v62;
                    var21_35 = v59;
                    it$iv = v57;
                    var20_28 = v56;
                    var24_38 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ProfileEditModal$lambda$1$27$7$0(androidx.compose.runtime.MutableIntState boolean ), (Ljava/lang/Boolean;)Lkotlin/Unit;)((MutableIntState)index$delegate);
                    v56 = var20_28;
                    v57 = it$iv;
                    v59 = var21_35;
                    v60 = null;
                    v61 = true;
                    v62 = emailError;
                    v63 = var23_37;
                    v64 = var22_36;
                    v65 = null;
                    value$iv = var24_38;
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv);
                    v66 = value$iv;
                } else {
                    v66 = value$iv;
                }
                value$iv = v66;
                DesktopTextFieldKt.DesktopTextField(v56, (String)v57, (Function1<? super String, Unit>)v59, v60, v61, (String)v62, v63, v64, v65, (Function1<? super Boolean, Unit>)v66, $composer, 805331334, 264);
                if ($error == null) {
                    $composer.startReplaceGroup(-342263062);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-342263061);
                    $this$cache$iv /* !! */  = $error;
                    TextKt.Text-Nvy7gAk((String)$this$cache$iv /* !! */ , null, (long)ColorKt.Color((long)4293874512L), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)24960, (int)0, (int)262122);
                    $composer.endReplaceGroup();
                }
                $extra.invoke((Object)$composer, (Object)0);
                value$iv = PaddingKt.padding-qDBjuR0$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)0.0f, (float)Dp.constructor-impl((float)6.0f), (float)0.0f, (float)0.0f, (int)13, null);
                $this$cache$iv /* !! */  = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
                $composer$iv = $composer;
                verticalAlignment$iv = Alignment.Companion.getTop();
                measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)6);
                $composer$iv$iv = $composer$iv;
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                fields = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv = $composer$iv$iv;
                if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv.startReusableNode();
                if ($composer$iv$iv$iv.getInserting()) {
                    $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv = $composer$iv$iv$iv;
                $this$ProfileEditModal_u24lambda_u241_u2427_u249 = (RowScope)RowScopeInstance.INSTANCE;
                ProfileEditModalKt.ModalAction-oC9nPe0("Cancelar", Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), $loading == false, ProfileEditModalKt.ProfileEditModal$lambda$1$15(index$delegate) == 4, (Function0<Unit>)$onDismiss, RowScope.weight$default((RowScope)$this$ProfileEditModal_u24lambda_u241_u2427_u249, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), false, (Composer)$composer, 54, 64);
                v67 = $loading != false ? "Guardando\u2026" : "Guardar";
                v68 = ProfileEditModalKt.Accent;
                v69 = canSave;
                v70 = ProfileEditModalKt.ProfileEditModal$lambda$1$15(index$delegate) == 5;
                $onDismiss = $composer;
                invalid$iv = $composer.changed((Object)$onSave) | $composer.changed((Object)$currentName) | $composer.changed((Object)$currentEmail);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var66_41 = v70;
                    var67_42 = v69;
                    var68_43 = v68;
                    var70_44 = v67;
                    var71_45 = (KFunction)new Function0<Unit>((Function4<? super String, ? super String, ? super String, ? super String, Unit>)$onSave, (MutableState<String>)name$delegate, (String)var1_1, (MutableState<String>)email$delegate, var0, (MutableState<String>)currentPassword$delegate, (MutableState<String>)password$delegate){
                        private /* synthetic */ Function4<String, String, String, String, Unit> $onSave;
                        private /* synthetic */ MutableState<String> $name$delegate;
                        private /* synthetic */ String $currentName;
                        private /* synthetic */ MutableState<String> $email$delegate;
                        private /* synthetic */ String $currentEmail;
                        private /* synthetic */ MutableState<String> $currentPassword$delegate;
                        private /* synthetic */ MutableState<String> $password$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$onSave = var1_1;
                            this.$name$delegate = var2_2;
                            this.$currentName = var3_3;
                            this.$email$delegate = $email$delegate;
                            this.$currentEmail = $currentEmail;
                            this.$currentPassword$delegate = $currentPassword$delegate;
                            this.$password$delegate = $password$delegate;
                            super(0, Intrinsics.Kotlin.class, "save", "ProfileEditModal$lambda$1$save(Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/MutableState;Ljava/lang/String;Landroidx/compose/runtime/MutableState;Ljava/lang/String;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
                        }

                        private void invoke() {
                            ProfileEditModalKt.access$ProfileEditModal$lambda$1$save(this.$onSave, this.$name$delegate, this.$currentName, this.$email$delegate, this.$currentEmail, this.$currentPassword$delegate, this.$password$delegate);
                        }
                    };
                    v67 = var70_44;
                    v68 = var68_43;
                    v69 = var67_42;
                    v70 = var66_41;
                    value$iv = var71_45;
                    var3_3.updateRememberedValue((Object)value$iv);
                    v71 = value$iv;
                } else {
                    v71 = it$iv;
                }
                var73_47 = (KFunction)v71;
                ProfileEditModalKt.ModalAction-oC9nPe0(v67, v68, v69, v70, (Function0<Unit>)((Function0)var73_47), RowScope.weight$default((RowScope)$this$ProfileEditModal_u24lambda_u241_u2427_u249, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (boolean)var2_2, (Composer)$composer, 48, 0);
                $composer$iv$iv$iv.endNode();
                $composer$iv$iv$iv.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block56;
            }
            var7_7.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileEditModal$lambda$2(boolean $visible, String $currentName, String $currentEmail, boolean $loading, String $error, Function4 $onSave, Function0 $onDismiss, Function2 $extra, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ProfileEditModalKt.ProfileEditModal($visible, (String)var1_1, (String)var2_2, (boolean)var3_3, $error, (Function4<? super String, ? super String, ? super String, ? super String, Unit>)$onSave, (Function0<Unit>)$onDismiss, (Function2<? super Composer, ? super Integer, Unit>)$extra, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ModalAction_oC9nPe0$lambda$2(String $label, long $background, boolean $enabled, boolean $focused, Function0 $onClick, Modifier $modifier, boolean $busy, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_2;
        void var1_1;
        ProfileEditModalKt.ModalAction-oC9nPe0($label, (long)var1_1, (boolean)var3_2, $focused, (Function0<Unit>)$onClick, $modifier, $busy, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$ProfileEditModal$lambda$1$focusAt(MutableIntState index$delegate, List fields, FocusRequester panelFocus, int target) {
        void var2_2;
        void var1_1;
        ProfileEditModalKt.ProfileEditModal$lambda$1$focusAt(index$delegate, (List<FocusRequester>)var1_1, (FocusRequester)var2_2, 0);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ boolean access$ProfileEditModal$lambda$1$handleKey(boolean $loading, Function0 $onDismiss, boolean canSave, MutableIntState index$delegate, Function4 $onSave, MutableState name$delegate, String $currentName, MutableState email$delegate, String $currentEmail, MutableState currentPassword$delegate, MutableState password$delegate, List fields, FocusRequester panelFocus, Object event) {
        void var3_3;
        void var2_2;
        void var1_1;
        return ProfileEditModalKt.ProfileEditModal$lambda$1$handleKey($loading, (Function0<Unit>)var1_1, (boolean)var2_2, (MutableIntState)var3_3, (Function4<? super String, ? super String, ? super String, ? super String, Unit>)$onSave, (MutableState<String>)name$delegate, $currentName, (MutableState<String>)email$delegate, $currentEmail, (MutableState<String>)currentPassword$delegate, (MutableState<String>)password$delegate, fields, panelFocus, event);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$ProfileEditModal$lambda$1$save(Function4 $onSave, MutableState name$delegate, String $currentName, MutableState email$delegate, String $currentEmail, MutableState currentPassword$delegate, MutableState password$delegate) {
        void var3_3;
        void var2_2;
        void var1_1;
        ProfileEditModalKt.ProfileEditModal$lambda$1$save((Function4<? super String, ? super String, ? super String, ? super String, Unit>)$onSave, (MutableState<String>)var1_1, (String)var2_2, (MutableState<String>)var3_3, $currentEmail, (MutableState<String>)currentPassword$delegate, (MutableState<String>)password$delegate);
    }
}

