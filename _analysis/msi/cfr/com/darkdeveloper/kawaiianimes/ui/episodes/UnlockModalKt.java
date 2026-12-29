/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.StarsKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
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
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.StarsKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopShapes;
import com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel;
import com.darkdeveloper.kawaiianimes.ui.episodes.UnlockAction;
import com.darkdeveloper.kawaiianimes.ui.episodes.UnlockLogic;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000e0\u0016H\u0001b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u00a2\u0006\u0002\u0010\u0018\u001a\u0010\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002\u001a\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0014H\u0002\u001a'\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0014H\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u00a2\u0006\u0002\u0010!\u001a\u001f\u0010\"\u001a\u00020\u000eH\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u00a2\u0006\u0002\u0010#\u001aU\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u00102\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0)H\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u00a2\u0006\u0002\u0010*\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\"\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006+\u00b2\u0006\n\u0010,\u001a\u00020\u0001X\u008a\u0084\u0002"}, d2={"Gold", "Landroidx/compose/ui/graphics/Color;", "J", "Danger", "GoldText", "PanelWidth", "Landroidx/compose/ui/unit/Dp;", "F", "ButtonShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "EarnSteps", "", "", "UnlockModal", "", "visible", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;", "focused", "", "onAction", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/UnlockAction;", "(ZLcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "subject", "detail", "points", "PointsChip", "(ILandroidx/compose/runtime/Composer;I)V", "EarnGuide", "(Landroidx/compose/runtime/Composer;I)V", "UnlockButton", "action", "primary", "loading", "onClick", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/episodes/UnlockAction;IZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "ring"})
@SourceDebugExtension(value={"SMAP\nUnlockModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UnlockModal.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/UnlockModalKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,171:1\n1047#2,6:172\n1047#2,6:294\n1047#2,6:338\n1047#2,6:445\n142#3:178\n142#3:179\n142#3:180\n142#3:214\n142#3:248\n142#3:293\n142#3:300\n142#3:301\n142#3:330\n142#3:336\n142#3:337\n142#3:344\n142#3:345\n142#3:374\n142#3:406\n142#3:411\n142#3:460\n142#3:461\n87#4:181\n85#4,8:182\n94#4:292\n87#4,6:346\n87#4:412\n85#4,8:413\n94#4:455\n94#4:459\n81#5,6:190\n88#5,6:205\n81#5,6:226\n88#5,6:241\n81#5,6:258\n88#5,6:273\n96#5:282\n96#5:286\n96#5:291\n81#5,6:308\n88#5,6:323\n96#5:333\n81#5,6:352\n88#5,6:367\n81#5,6:384\n88#5,6:399\n96#5:409\n81#5,6:421\n88#5,6:436\n96#5:454\n96#5:458\n402#6,9:196\n411#6:211\n402#6,9:232\n411#6:247\n402#6,9:264\n411#6,3:279\n412#6,2:284\n412#6,2:289\n402#6,9:314\n411#6:329\n412#6,2:331\n402#6,9:358\n411#6:373\n402#6,9:390\n411#6:405\n412#6,2:407\n402#6,9:427\n411#6:442\n412#6,2:452\n412#6,2:456\n2208#7,2:212\n2210#7:288\n2208#7,2:443\n2210#7:451\n99#8:215\n95#8,10:216\n106#8:287\n99#8,6:302\n106#8:334\n70#9:249\n68#9,8:250\n77#9:283\n70#9:375\n68#9,8:376\n77#9:410\n85#10:335\n*S KotlinDebug\n*F\n+ 1 UnlockModal.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/UnlockModalKt\n*L\n62#1:172,6\n162#1:294,6\n72#1:338,6\n96#1:445,6\n123#1:178\n130#1:179\n131#1:180\n135#1:214\n136#1:248\n161#1:293\n163#1:300\n164#1:301\n167#1:330\n68#1:336\n71#1:337\n73#1:344\n75#1:345\n77#1:374\n78#1:406\n94#1:411\n46#1:460\n47#1:461\n129#1:181\n129#1:182,8\n129#1:292\n65#1:346,6\n94#1:412\n94#1:413,8\n94#1:455\n65#1:459\n129#1:190,6\n129#1:205,6\n135#1:226,6\n135#1:241,6\n136#1:258,6\n136#1:273,6\n136#1:282\n135#1:286\n129#1:291\n156#1:308,6\n156#1:323,6\n156#1:333\n65#1:352,6\n65#1:367,6\n77#1:384,6\n77#1:399,6\n77#1:409\n94#1:421,6\n94#1:436,6\n94#1:454\n65#1:458\n129#1:196,9\n129#1:211\n135#1:232,9\n135#1:247\n136#1:264,9\n136#1:279,3\n135#1:284,2\n129#1:289,2\n156#1:314,9\n156#1:329\n156#1:331,2\n65#1:358,9\n65#1:373\n77#1:390,9\n77#1:405\n77#1:407,2\n94#1:427,9\n94#1:442\n94#1:452,2\n65#1:456,2\n134#1:212,2\n134#1:288\n95#1:443,2\n95#1:451\n135#1:215\n135#1:216,10\n135#1:287\n156#1:302,6\n156#1:334\n136#1:249\n136#1:250,8\n136#1:283\n77#1:375\n77#1:376,8\n77#1:410\n148#1:335\n*E\n"})
public final class UnlockModalKt {
    private static final long Gold = ColorKt.Color((long)4294951175L);
    private static final long Danger = ColorKt.Color((long)4293874512L);
    private static final long GoldText = ColorKt.Color((long)4279898624L);
    private static final float PanelWidth = Dp.constructor-impl((float)460.0f);
    private static final RoundedCornerShape ButtonShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f));
    private static final List<String> EarnSteps;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=147703425, startOffset=2338, endOffset=4724)
    public static final void UnlockModal(boolean visible, LanguageSelectionViewModel.LanguageUiState state2, int focused, Function1<? super UnlockAction, Unit> onAction, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)state2, (String)"state");
        Intrinsics.checkNotNullParameter(onAction, (String)"onAction");
        $composer = $composer.startRestartGroup(147703425);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(visible) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(focused) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onAction) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)147703425, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.UnlockModal (UnlockModal.kt:60)");
            }
            boolean bl = visible;
            Composer composer = $composer;
            boolean invalid$iv = ($dirty & 0x1C00) == 2048;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                invalid$iv = bl;
                it$iv = () -> UnlockModalKt.UnlockModal$lambda$0$0(onAction);
                bl = invalid$iv;
                Object value$iv = it$iv;
                $this$cache$iv.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            composer = (Function0)object;
            DesktopScreenModalKt.ModalScrim(bl, (Function0<Unit>)composer, SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1960972950, (boolean)true, (arg_0, arg_1) -> UnlockModalKt.UnlockModal$lambda$1(state2, focused, onAction, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0xD80 | 0xE & $dirty, 0);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> UnlockModalKt.UnlockModal$lambda$2(bl, (LanguageSelectionViewModel.LanguageUiState)var1_1, (int)var2_2, (Function1)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final String subject(LanguageSelectionViewModel.LanguageUiState state2) {
        void var1_1;
        LanguageSelectionViewModel.LanguageUiState languageUiState;
        String string2 = state2.getAnimeName();
        if (string2 == null) {
            String name;
            string2 = name = "";
        }
        if (StringsKt.isBlank((CharSequence)string2)) {
            return "Episodio " + state2.getEpisodeNumber();
        }
        return "Episodio " + languageUiState.getEpisodeNumber() + " \u00b7 " + (String)var1_1;
    }

    private static final String detail(int points) {
        if (points > 0) {
            int n;
            return "Gasta 1 punto para verlo ahora. Te " + (UnlockLogic.remaining(points) == 1 ? "quedar\u00e1" : "quedar\u00e1n") + " " + UnlockLogic.remaining(n) + ".";
        }
        return "Desbloquear un cap\u00edtulo cuesta 1 punto y todav\u00eda no tienes ninguno.";
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1386127519, startOffset=5293, endOffset=5670)
    private static final void PointsChip(int points, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(-1386127519);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(points) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-1386127519, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.PointsChip (UnlockModal.kt:115)");
            }
            long color = points > 0 ? Gold : Danger;
            String string2 = "Tienes " + UnlockLogic.pointsLabel(points);
            long l = TextUnitKt.getSp((int)13);
            FontWeight fontWeight = FontWeight.Companion.getBold();
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)color, (float)0.14f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)14.0f), (float)Dp.constructor-impl((float)6.0f));
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier, (long)color, null, (long)l, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)1597440, (int)0, (int)262056);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            int n;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> UnlockModalKt.PointsChip$lambda$0(n, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-703475697, startOffset=5692, endOffset=6692)
    private static final void EarnGuide(Composer $composer, int $changed) {
        Composer composer;
        if (($composer = $composer.startRestartGroup(-703475697)).shouldExecute($changed != 0, $changed & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-703475697, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.EarnGuide (UnlockModal.kt:127)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f)))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.05f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)16.0f));
            Object object = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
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
            TextKt.Text-Nvy7gAk((String)"C\u00f3mo conseguir puntos", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)13), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262058);
            $composer2.startReplaceGroup(-167867905);
            Iterable $this$forEachIndexed$iv = EarnSteps;
            int index$iv = 0;
            object = object.iterator();
            while (object.hasNext()) {
                void step;
                void $composer3;
                void measurePolicy$iv$iv2;
                void contentAlignment$iv;
                void $composer4;
                void measurePolicy$iv$iv3;
                void modifier$iv$iv2;
                Modifier verticalAlignment$iv;
                void horizontalArrangement$iv;
                Object item$iv = object.next();
                if (($this$Layout_u24lambda_u240$iv$iv = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (String)item$iv;
                int index = $this$Layout_u24lambda_u240$iv$iv;
                Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
                Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
                void $composer$iv3 = $composer2;
                Modifier modifier$iv = (Modifier)Modifier.Companion;
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)54);
                verticalAlignment$iv = modifier$iv;
                void $composer$iv$iv2 = $composer$iv3;
                int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv2 = $composer$iv$iv2;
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
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv4 = $composer$iv$iv$iv2;
                RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
                materialized$iv$iv2 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)22.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Gold, (float)0.18f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
                Alignment compositeKeyHash$iv$iv22 = Alignment.Companion.getCenter();
                void $composer$iv5 = $composer4;
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
                void $composer$iv$iv3 = $composer$iv5;
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
                materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv2);
                Function0 function03 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv3 = $composer$iv$iv3;
                if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv3.startReusableNode();
                if ($composer$iv$iv$iv3.getInserting()) {
                    void factory$iv$iv$iv;
                    $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv6 = $composer$iv$iv$iv3;
                BoxScope cfr_ignored_2 = (BoxScope)BoxScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk((String)String.valueOf(index + 1), null, (long)Gold, null, (long)TextUnitKt.getSp((int)11), null, (FontWeight)FontWeight.Companion.getBlack(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)1597824, (int)0, (int)262058);
                $composer$iv$iv$iv3.endNode();
                TextKt.Text-Nvy7gAk((String)step, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.75f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer4, (int)24960, (int)0, (int)262122);
                $composer$iv$iv$iv2.endNode();
            }
            $composer2.endReplaceGroup();
            TextKt.Text-Nvy7gAk((String)"O con Premium no hay anuncios ni bloqueos.", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)modifier, (int)24966, (int)0, (int)262122);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var1_1;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> UnlockModalKt.EarnGuide$lambda$1((int)var1_1, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=2105706718, startOffset=6714, endOffset=8210)
    private static final void UnlockButton(UnlockAction action, int points, boolean primary, boolean focused, boolean loading, Function0<Unit> onClick, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(2105706718);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(((Enum)action).ordinal()) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(points) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(primary) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(focused) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changed(loading) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            MeasurePolicy modifier$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object object;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)2105706718, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.UnlockButton (UnlockModal.kt:146)");
            }
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"unlockRing", null, (Composer)$composer, (int)432, (int)8);
            boolean spending = action == UnlockAction.SpendPoint && loading;
            String label = switch (WhenMappings.$EnumSwitchMapping$0[action.ordinal()]) {
                case 1 -> "Usar 1 punto";
                case 2 -> {
                    if (points > 0) {
                        yield "C\u00f3mo gano m\u00e1s puntos";
                    }
                    yield "Ver c\u00f3mo ganar puntos";
                }
                case 3 -> {
                    if (points > 0) {
                        yield "Cancelar";
                    }
                    yield "Cerrar";
                }
                default -> throw new NoWhenBranchMatchedException();
            };
            long contentColor = primary ? GoldText : Color.Companion.getWhite-0d7_KjU();
            State state2 = ring$delegate;
            ring$delegate = state2;
            ring$delegate = state2;
            ring$delegate = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)ButtonShape)), (long)(primary ? Gold : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(action == UnlockAction.Dismiss ? 0.06f : 0.1f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)((Color)state2.getValue()).unbox-impl(), (Shape)((Shape)ButtonShape));
            boolean bl = !spending;
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            value$iv = (MutableInteractionSource)object;
            $this$cache$iv = value$iv;
            ring$delegate = PaddingKt.padding-VpY3zN4$default((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)ring$delegate, (MutableInteractionSource)$this$cache$iv, null, (boolean)bl, null, null, onClick, (int)24, null), (float)0.0f, (float)Dp.constructor-impl((float)13.0f), (int)1, null);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl((float)10.0f), Alignment.Companion.getCenterHorizontally());
            $this$cache$iv = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            it$iv = modifier$iv;
            modifier$iv = measurePolicy$iv;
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
            if (spending) {
                $composer2.startReplaceGroup(-1915278554);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f)), (long)contentColor, (float)Dp.constructor-impl((float)2.0f), (long)0L, (int)0, (float)0.0f, (Composer)$composer2, (int)390, (int)56);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(756003072);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk((String)label, null, (long)contentColor, null, (long)TextUnitKt.getSp((int)14), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)1597440, (int)24576, (int)245674);
            $composer$iv$iv$iv.endNode();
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
            UnlockAction unlockAction;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> UnlockModalKt.UnlockButton$lambda$3(unlockAction, (int)var1_1, (boolean)var2_2, (boolean)var3_3, loading, onClick, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final long UnlockButton$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final Unit UnlockModal$lambda$0$0(Function1 $onAction) {
        $onAction.invoke((Object)UnlockAction.Dismiss);
        return Unit.INSTANCE;
    }

    private static final Unit UnlockModal$lambda$1$1$0() {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit UnlockModal$lambda$1$2$1$0$0$0(Function1 $onAction, UnlockAction $action) {
        void var1_1;
        $onAction.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1960972950, startOffset=2609, endOffset=4722)
    private static final Unit UnlockModal$lambda$1(LanguageSelectionViewModel.LanguageUiState $state, int $focused, Function1 $onAction, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            FontWeight $composer2;
            Modifier measurePolicy$iv$iv;
            Function0 modifier$iv$iv;
            void modifier$iv;
            void contentAlignment$iv;
            void $composer3;
            Modifier measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void $composer$iv;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            Object object;
            Object object2;
            MutableInteractionSource value$iv;
            Modifier modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1960972950, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.UnlockModal.<anonymous> (UnlockModal.kt:62)");
            }
            int points = $state.getPointKawaii();
            List<UnlockAction> actions2 = UnlockLogic.actions(points);
            Object[] objectArray = new Color[2];
            Object[] objectArray2 = objectArray;
            objectArray[0] = Color.box-impl((long)ColorKt.Color((long)4280557330L));
            objectArray2[1] = Color.box-impl((long)ColorKt.Color((long)0xFF111118L));
            Modifier modifier2 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background$default((Modifier)ClipKt.clip((Modifier)ShadowKt.shadow-s4CzXII$default((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)PanelWidth), (float)Dp.constructor-impl((float)36.0f), (Shape)((Shape)DesktopShapes.INSTANCE.getModal()), (boolean)false, (long)Color.Companion.getBlack-0d7_KjU(), (long)Gold, (int)4, null), (Shape)((Shape)DesktopShapes.INSTANCE.getModal())), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Gold, (float)0.25f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)DesktopShapes.INSTANCE.getModal()));
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                modifier2 = modifier = modifier2;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            it$iv = (MutableInteractionSource)object2;
            Object object3 = it$iv;
            Object v4 = null;
            boolean bl = false;
            Object v6 = null;
            Object v7 = null;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableInteractionSource mutableInteractionSource = object3;
                modifier = modifier2;
                Function0 function0 = UnlockModalKt::UnlockModal$lambda$1$1$0;
                modifier2 = modifier;
                object3 = mutableInteractionSource;
                v4 = null;
                bl = false;
                v6 = null;
                v7 = null;
                value$iv = function0;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            it$iv = (Function0)object;
            value$iv = PaddingKt.padding-3ABfNKs((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)modifier2, (MutableInteractionSource)object3, v4, (boolean)bl, v6, v7, (Function0)it$iv, (int)28, null), (float)Dp.constructor-impl((float)28.0f));
            it$iv = Alignment.Companion.getCenterHorizontally();
            $this$cache$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            $this$cache$iv = (Arrangement.Vertical)$this$cache$iv;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)54);
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv = $composer$iv$iv;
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
            void $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)64.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Gold, (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Alignment compositeKeyHash$iv$iv22 = Alignment.Companion.getCenter();
            void $composer$iv3 = $composer3;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            void var11_24 = modifier$iv;
            MeasurePolicy measurePolicy = measurePolicy$iv2;
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv22 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            modifier$iv$iv = ComposeUiNode.Companion.getConstructor();
            String $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            Composer $this$Layout_u24lambda_u240$iv$iv322 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)materialized$iv$iv22, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
            localMap$iv$iv = StarsKt.getStars((Icons.Filled)Icons.INSTANCE.getDefault());
            long l = Gold;
            materialized$iv$iv22 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)32.0f));
            IconKt.Icon-ww6aTOc((ImageVector)localMap$iv$iv, null, (Modifier)materialized$iv$iv22, (long)l, (Composer)$composer2, (int)3504, (int)0);
            $composer$iv$iv$iv2.endNode();
            TextKt.Text-Nvy7gAk((String)"Cap\u00edtulo bloqueado", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)21), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)TextAlign.Companion.getCenter-e0LSkKk()), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)0x186186, (int)0, (int)261034);
            LanguageSelectionViewModel.LanguageUiState languageUiState = $state;
            String string2 = languageUiState.getAnimeName();
            if (string2 == null) {
                string2 = "";
            }
            String string3 = string2;
            $composer$iv$iv$iv2 = StringsKt.isBlank((CharSequence)string2) ? "Episodio " + languageUiState.getEpisodeNumber() : "Episodio " + languageUiState.getEpisodeNumber() + " \u00b7 " + string3;
            long l2 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l3 = TextUnitKt.getSp((int)14);
            $composer2 = FontWeight.Companion.getSemiBold();
            int materialized$iv$iv22 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            int $this$Layout_u24lambda_u240$iv$iv322 = TextAlign.Companion.getCenter-e0LSkKk();
            measurePolicy$iv$iv = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            TextKt.Text-Nvy7gAk((String)$composer$iv$iv$iv2, (Modifier)measurePolicy$iv$iv, (long)l2, null, (long)l3, null, (FontWeight)$composer2, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)$this$Layout_u24lambda_u240$iv$iv322), (long)0L, (int)materialized$iv$iv22, (boolean)false, (int)2, (int)0, null, null, (Composer)$composer3, (int)1597872, (int)24960, (int)240552);
            UnlockModalKt.PointsChip(points, (Composer)$composer3, 0);
            int n = points;
            TextKt.Text-Nvy7gAk((String)(n > 0 ? "Gasta 1 punto para verlo ahora. Te " + (UnlockLogic.remaining(n) == 1 ? "quedar\u00e1" : "quedar\u00e1n") + " " + UnlockLogic.remaining(n) + "." : "Desbloquear un cap\u00edtulo cuesta 1 punto y todav\u00eda no tienes ninguno."), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.62f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)TextAlign.Companion.getCenter-e0LSkKk()), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)24960, (int)0, (int)261098);
            if (points == 0) {
                $composer3.startReplaceGroup(329537803);
                UnlockModalKt.EarnGuide((Composer)$composer3, 0);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(1625747874);
                $composer3.endReplaceGroup();
            }
            $composer$iv$iv$iv2 = PaddingKt.padding-qDBjuR0$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)0.0f, (float)Dp.constructor-impl((float)6.0f), (float)0.0f, (float)0.0f, (int)13, null);
            $composer2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            $composer$iv3 = $composer3;
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv3, (int)6);
            Composer $this$Layout_u24lambda_u240$iv$iv322 = modifier$iv;
            measurePolicy$iv$iv = measurePolicy$iv;
            $composer$iv$iv2 = $composer$iv3;
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            modifier$iv$iv = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            $this$Layout_u24lambda_u240$iv$iv322 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            String $composer$iv22 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_2 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            $composer.startReplaceGroup(-325017630);
            Iterable $this$forEachIndexed$iv = actions2;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                Object object4;
                void $this$cache$iv2;
                void action;
                if ((materialized$iv$iv3 = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (UnlockAction)((Object)item$iv);
                int index22 = materialized$iv$iv3;
                void v10 = action;
                int n2 = points;
                boolean bl2 = index22 == 0;
                boolean bl3 = index22 == $focused;
                boolean bl4 = $state.isSpendingPoint();
                void index22 = $composer;
                boolean invalid$iv = $composer.changed((Object)$onAction) | $composer.changed(((Enum)action).ordinal());
                Object it$iv22 = $this$cache$iv2.rememberedValue();
                if (invalid$iv || it$iv22 == Composer.Companion.getEmpty()) {
                    boolean bl5 = bl4;
                    boolean it$iv22 = bl3;
                    boolean bl6 = bl2;
                    int n3 = n2;
                    void var64_36 = v10;
                    Function0 function02 = () -> UnlockModalKt.UnlockModal$lambda$1$2$1$0$0$0($onAction, (UnlockAction)action);
                    v10 = var64_36;
                    n2 = n3;
                    bl2 = bl6;
                    bl3 = it$iv22;
                    bl4 = bl5;
                    Function0 value$iv2 = function02;
                    $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                    object4 = value$iv2;
                } else {
                    object4 = it$iv22;
                }
                Function0 function03 = (Function0)object4;
                UnlockModalKt.UnlockButton((UnlockAction)v10, n2, bl2, bl3, bl4, (Function0<Unit>)function03, (Composer)$composer, 0);
            }
            $composer.endReplaceGroup();
            $composer$iv$iv$iv2.endNode();
            var3_3.endNode();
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
    private static final Unit UnlockModal$lambda$2(boolean $visible, LanguageSelectionViewModel.LanguageUiState $state, int $focused, Function1 $onAction, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        UnlockModalKt.UnlockModal($visible, (LanguageSelectionViewModel.LanguageUiState)var1_1, (int)var2_2, (Function1<? super UnlockAction, Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PointsChip$lambda$0(int $points, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        UnlockModalKt.PointsChip($points, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    private static final Unit EarnGuide$lambda$1(int $$changed, Composer $composer, int $force) {
        int n;
        UnlockModalKt.EarnGuide($composer, RecomposeScopeImplKt.updateChangedFlags((int)(n | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit UnlockButton$lambda$3(UnlockAction $action, int $points, boolean $primary, boolean $focused, boolean $loading, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        UnlockModalKt.UnlockButton($action, (int)var1_1, (boolean)var2_2, (boolean)var3_3, $loading, (Function0<Unit>)$onClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    static {
        Object[] objectArray = new String[3];
        Object[] objectArray2 = objectArray;
        objectArray[0] = "Abre Kawaii Animes en tu m\u00f3vil Android";
        objectArray2[1] = "Mira un anuncio con recompensa y suma 1 punto";
        objectArray2[2] = "Vuelve aqu\u00ed: el saldo se sincroniza con tu cuenta";
        EarnSteps = CollectionsKt.listOf((Object[])objectArray2);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[UnlockAction.values().length];
            try {
                nArray[UnlockAction.SpendPoint.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[UnlockAction.OpenPoints.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[UnlockAction.Dismiss.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

