/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.CalendarMonthKt
 *  androidx.compose.material.icons.filled.InsertChartKt
 *  androidx.compose.material.icons.filled.StarKt
 *  androidx.compose.material.icons.filled.VisibilityKt
 *  androidx.compose.material3.IconKt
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
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CalendarMonthKt;
import androidx.compose.material.icons.filled.InsertChartKt;
import androidx.compose.material.icons.filled.StarKt;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.utils.AnimeFunctionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0006\u001aK\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0004\b\u0014\u0010\u0015\u001a\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002\u00a8\u0006\u0019"}, d2={"ButtonsInformation", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ButtonInformation", "imageVector", "Landroidx/compose/ui/graphics/vector/ImageVector;", "text", "", "iconSize", "Landroidx/compose/ui/unit/Dp;", "textSize", "Landroidx/compose/ui/unit/TextUnit;", "ButtonInformation-9rvQ_fM", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;FJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "formatViews", "views", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nButtonsInformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ButtonsInformation.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/ButtonsInformationKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,116:1\n99#2:117\n96#2,9:118\n106#2:152\n81#3,6:127\n88#3,6:142\n96#3:151\n81#3,6:163\n88#3,6:178\n96#3:188\n402#4,9:133\n411#4,3:148\n402#4,9:169\n411#4:184\n412#4,2:186\n87#5:153\n84#5,9:154\n94#5:189\n142#6:185\n*S KotlinDebug\n*F\n+ 1 ButtonsInformation.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/ButtonsInformationKt\n*L\n46#1:117\n46#1:118,9\n46#1:152\n46#1:127,6\n46#1:142,6\n46#1:151\n92#1:163,6\n92#1:178,6\n92#1:188\n46#1:133,9\n46#1:148,3\n92#1:169,9\n92#1:184\n92#1:186,2\n92#1:153\n92#1:154,9\n92#1:189\n101#1:185\n*E\n"})
public final class ButtonsInformationKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1960580839, startOffset=1537, endOffset=2966)
    private static void ButtonsInformation(Anime anime, Modifier modifier, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block18: {
            int n2;
            int n3;
            block17: {
                block16: {
                    Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
                    $composer = $composer.startRestartGroup(1960580839);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
                    }
                    if ((n & 2) == 0) break block16;
                    n3 = $dirty;
                    n2 = 48;
                    break block17;
                }
                if (($changed & 0x30) != 0) break block18;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 32 : 16;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1960580839, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.ButtonsInformation (ButtonsInformation.kt:40)");
            }
            float iconSize = Dimens.INSTANCE.animeStatsIconSize-chRvn1I($composer, 6);
            long textSize = Dimens.INSTANCE.subtitleTextSize-5XXgJZs($composer, 6);
            float verticalPadding22 = Dimens.INSTANCE.animeStatsVerticalPadding-chRvn1I($composer, 6);
            Modifier verticalPadding22 = PaddingKt.padding-VpY3zN4$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)0.0f, (float)verticalPadding22, (int)1, null);
            Composer $composer$iv = $composer;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)0);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope $this$ButtonsInformation_u24lambda_u240 = (RowScope)RowScopeInstance.INSTANCE;
            ButtonsInformationKt.ButtonInformation-9rvQ_fM(StarKt.getStar((Icons.Filled)Icons.Filled.INSTANCE), String.valueOf((double)((int)(anime.getVoteAverage() * 10.0)) / 10.0), iconSize, textSize, RowScope.weight$default((RowScope)$this$ButtonsInformation_u24lambda_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, 0, 0);
            ButtonsInformationKt.ButtonInformation-9rvQ_fM(InsertChartKt.getInsertChart((Icons.Filled)Icons.Filled.INSTANCE), AnimeFunctionsKt.getStatusAnime(anime.getStatus()), iconSize, textSize, RowScope.weight$default((RowScope)$this$ButtonsInformation_u24lambda_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, 0, 0);
            String string2 = anime.getAired();
            String compositeKeyHash$iv$iv22 = string2 != null ? StringsKt.take((String)string2, (int)4) : null;
            if (compositeKeyHash$iv$iv22 == null) {
                $composer2.startReplaceGroup(-804640119);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-804640118);
                String year = compositeKeyHash$iv$iv22;
                ButtonsInformationKt.ButtonInformation-9rvQ_fM(CalendarMonthKt.getCalendarMonth((Icons.Filled)Icons.Filled.INSTANCE), year, iconSize, textSize, RowScope.weight$default((RowScope)$this$ButtonsInformation_u24lambda_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, 0, 0);
                $composer2.endReplaceGroup();
            }
            long l = anime.getViews();
            ButtonsInformationKt.ButtonInformation-9rvQ_fM(VisibilityKt.getVisibility((Icons.Filled)Icons.Filled.INSTANCE), (String)(l >= 1000000L ? (double)(l / 100000L) / 10.0 + "M" : (l >= 1000L ? (double)(l / 100L) / 10.0 + "K" : String.valueOf(l))), iconSize, textSize, RowScope.weight$default((RowScope)$this$ButtonsInformation_u24lambda_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, 0, 0);
            $composer$iv$iv$iv.endNode();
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
            Anime anime2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ButtonsInformationKt.ButtonsInformation$lambda$1(anime2, (Modifier)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1939886050, startOffset=2988, endOffset=3569)
    private static final void ButtonInformation-9rvQ_fM(ImageVector imageVector, String text, float iconSize, long textSize, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block19: {
            int n2;
            int n3;
            block18: {
                block17: {
                    $composer = $composer.startRestartGroup(1939886050);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)imageVector) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed((Object)text) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed(iconSize) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changed(textSize) ? 2048 : 1024;
                    }
                    if ((n & 0x10) == 0) break block17;
                    n3 = $dirty;
                    n2 = 24576;
                    break block18;
                }
                if (($changed & 0x6000) != 0) break block19;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer$iv;
            void horizontalAlignment$iv;
            if ((n & 0x10) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1939886050, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.ButtonInformation (ButtonsInformation.kt:90)");
            }
            Modifier modifier2 = modifier;
            Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
            Composer composer = $composer;
            int $changed$iv = 0x180 | 0xE & $dirty >> 12;
            Arrangement.Vertical vertical = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, null, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)iconSize), (long)0L, (Composer)$composer2, (int)(0x30 | 0xE & $dirty), (int)8);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer2, (int)6);
            long l = Color.Companion.getGray-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)text, null, (long)l, null, (long)textSize, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x180 | 0xE & $dirty >> 3 | 0xE000 & $dirty << 3), (int)0, (int)262122);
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
            ImageVector imageVector2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ButtonsInformationKt.ButtonInformation_9rvQ_fM$lambda$1(imageVector2, (String)var1_1, (float)var2_2, (long)var3_3, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final String formatViews(long views) {
        long l;
        if (views >= 1000000L) {
            return (double)(views / 100000L) / 10.0 + "M";
        }
        if (views >= 1000L) {
            return (double)(views / 100L) / 10.0 + "K";
        }
        return String.valueOf(l);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ButtonsInformation$lambda$1(Anime $anime, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        block18: {
            Modifier modifier;
            int n;
            Anime anime;
            Composer composer;
            void var4_6;
            int n2;
            block17: {
                int n3;
                int n4;
                block16: {
                    block15: {
                        void var2_2;
                        var4_6 = n2;
                        n2 = RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1));
                        composer = $composer;
                        anime = $anime;
                        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
                        composer = composer.startRestartGroup(1960580839);
                        n = n2;
                        if ((n2 & 6) == 0) {
                            n |= ((n2 & 8) == 0 ? composer.changed((Object)anime) : composer.changedInstance((Object)anime)) ? 4 : 2;
                        }
                        if ((var4_6 & 2) == 0) break block15;
                        n4 = n;
                        n3 = 48;
                        break block16;
                    }
                    if ((n2 & 0x30) != 0) break block17;
                    n4 = n;
                    n3 = composer.changed((Object)modifier) ? 32 : 16;
                }
                n = n4 | n3;
            }
            if (composer.shouldExecute((n & 0x13) != 18, n & 1)) {
                if ((var4_6 & 2) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)1960580839, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.ButtonsInformation (ButtonsInformation.kt:40)");
                }
                float f = Dimens.INSTANCE.animeStatsIconSize-chRvn1I(composer, 6);
                long l = Dimens.INSTANCE.subtitleTextSize-5XXgJZs(composer, 6);
                float f2 = Dimens.INSTANCE.animeStatsVerticalPadding-chRvn1I(composer, 6);
                Modifier modifier2 = PaddingKt.padding-VpY3zN4$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)0.0f, (float)f2, (int)1, null);
                Composer composer2 = composer;
                Arrangement.Horizontal horizontal = Arrangement.INSTANCE.getStart();
                Alignment.Vertical vertical = Alignment.Companion.getTop();
                horizontal = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal, (Alignment.Vertical)vertical, (Composer)composer2, (int)0);
                vertical = composer2;
                int n5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)vertical, (int)0));
                CompositionLocalMap compositionLocalMap = vertical.getCurrentCompositionLocalMap();
                modifier2 = ComposedModifierKt.materializeModifier((Composer)vertical, (Modifier)modifier2);
                Function0 function0 = ComposeUiNode.Companion.getConstructor();
                if (!(vertical.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                vertical.startReusableNode();
                if (vertical.getInserting()) {
                    vertical.createNode(function0);
                } else {
                    vertical.useNode();
                }
                function0 = Updater.constructor-impl((Composer)vertical);
                Updater.set-impl((Composer)function0, (Object)horizontal, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function0, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function0, (Object)n5, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function0, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function0, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
                modifier2 = vertical;
                horizontal = (RowScope)RowScopeInstance.INSTANCE;
                ButtonsInformationKt.ButtonInformation-9rvQ_fM(StarKt.getStar((Icons.Filled)Icons.Filled.INSTANCE), String.valueOf((double)((int)(anime.getVoteAverage() * 10.0)) / 10.0), f, l, RowScope.weight$default((RowScope)horizontal, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)modifier2, 0, 0);
                ButtonsInformationKt.ButtonInformation-9rvQ_fM(InsertChartKt.getInsertChart((Icons.Filled)Icons.Filled.INSTANCE), AnimeFunctionsKt.getStatusAnime(anime.getStatus()), f, l, RowScope.weight$default((RowScope)horizontal, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)modifier2, 0, 0);
                String string2 = anime.getAired();
                String string3 = string2 != null ? StringsKt.take((String)string2, (int)4) : null;
                if (string3 == null) {
                    modifier2.startReplaceGroup(-804640119);
                    modifier2.endReplaceGroup();
                } else {
                    modifier2.startReplaceGroup(-804640118);
                    ButtonsInformationKt.ButtonInformation-9rvQ_fM(CalendarMonthKt.getCalendarMonth((Icons.Filled)Icons.Filled.INSTANCE), string3, f, l, RowScope.weight$default((RowScope)horizontal, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)modifier2, 0, 0);
                    modifier2.endReplaceGroup();
                }
                long l2 = anime.getViews();
                ButtonsInformationKt.ButtonInformation-9rvQ_fM(VisibilityKt.getVisibility((Icons.Filled)Icons.Filled.INSTANCE), (String)(l2 >= 1000000L ? (double)(l2 / 100000L) / 10.0 + "M" : (l2 >= 1000L ? (double)(l2 / 100L) / 10.0 + "K" : String.valueOf(l2))), f, l, RowScope.weight$default((RowScope)horizontal, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)modifier2, 0, 0);
                vertical.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block18;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ButtonsInformationKt.ButtonsInformation$lambda$1(anime, modifier, n2, (int)var4_6, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ButtonInformation_9rvQ_fM$lambda$1(ImageVector $imageVector, String $text, float $iconSize, long $textSize, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ButtonsInformationKt.ButtonInformation-9rvQ_fM($imageVector, (String)var1_1, (float)var2_2, (long)var3_3, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

