/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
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
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.MaterialTheme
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
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.FormatUtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0006\u001aE\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0014"}, d2={"AnimeInfo", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "InfoItem", "label", "", "value", "labelSize", "Landroidx/compose/ui/unit/TextUnit;", "dataSize", "InfoItem-uu3mCfQ", "(Ljava/lang/String;Ljava/lang/String;JJLandroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nAnimeInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeInfo.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/AnimeInfoKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,110:1\n87#2:111\n84#2,9:112\n87#2:178\n84#2,9:179\n94#2:213\n87#2:214\n84#2,9:215\n94#2:249\n87#2:256\n84#2,9:257\n94#2:291\n94#2:295\n81#3,6:121\n88#3,6:136\n81#3,6:156\n88#3,6:171\n81#3,6:188\n88#3,6:203\n96#3:212\n81#3,6:224\n88#3,6:239\n96#3:248\n96#3:252\n81#3,6:266\n88#3,6:281\n96#3:290\n96#3:294\n402#4,9:127\n411#4:142\n402#4,9:162\n411#4:177\n402#4,9:194\n411#4,3:209\n402#4,9:230\n411#4,3:245\n412#4,2:250\n402#4,9:272\n411#4,3:287\n412#4,2:292\n142#5:143\n142#5:144\n142#5:145\n142#5:146\n142#5:254\n142#5:255\n142#5:296\n99#6:147\n97#6,8:148\n106#6:253\n*S KotlinDebug\n*F\n+ 1 AnimeInfo.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/AnimeInfoKt\n*L\n46#1:111\n46#1:112,9\n64#1:178\n64#1:179,9\n64#1:213\n68#1:214\n68#1:215,9\n68#1:249\n75#1:256\n75#1:257,9\n75#1:291\n46#1:295\n46#1:121,6\n46#1:136,6\n56#1:156,6\n56#1:171,6\n64#1:188,6\n64#1:203,6\n64#1:212\n68#1:224,6\n68#1:239,6\n68#1:248\n56#1:252\n75#1:266,6\n75#1:281,6\n75#1:290\n46#1:294\n46#1:127,9\n46#1:142\n56#1:162,9\n56#1:177\n64#1:194,9\n64#1:209,3\n68#1:230,9\n68#1:245,3\n56#1:250,2\n75#1:272,9\n75#1:287,3\n46#1:292,2\n52#1:143\n59#1:144\n61#1:145\n62#1:146\n78#1:254\n80#1:255\n108#1:296\n56#1:147\n56#1:148,8\n56#1:253\n*E\n"})
public final class AnimeInfoKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1508980417, startOffset=1291, endOffset=3970)
    private static void AnimeInfo(Anime anime, Modifier modifier, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block35: {
            int n2;
            int n3;
            block34: {
                block33: {
                    Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
                    $composer = $composer.startRestartGroup(-1508980417);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
                    }
                    if ((n & 2) == 0) break block33;
                    n3 = $dirty;
                    n2 = 48;
                    break block34;
                }
                if (($changed & 0x30) != 0) break block35;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 32 : 16;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer$iv;
            boolean bl;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1508980417, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeInfo (AnimeInfo.kt:37)");
            }
            int n4 = 6;
            Composer composer = $composer;
            Dimens dimens = Dimens.INSTANCE;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1852953550, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.isCompactWindow (Dimens.kt:137)");
            }
            boolean isWide2 = !(bl = Dimens.layoutInfo(composer, 6).isCompactWidth());
            long titleSize22 = Dimens.INSTANCE.sectionTitleSize-5XXgJZs($composer, 6);
            long labelSize = Dimens.INSTANCE.overviewTextSize-5XXgJZs($composer, 6);
            long dataSize = Dimens.INSTANCE.subtitleTextSize-5XXgJZs($composer, 6);
            Modifier modifier2 = modifier;
            Composer composer2 = $composer;
            int $changed$iv = 0xE & $dirty >> 3;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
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
            TextStyle titleSize22 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleMedium(), (long)0L, (long)titleSize22, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getError-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)"Datos Sobre el Anime", null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)titleSize22, (Composer)$composer2, (int)6, (int)0, (int)131066);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer2, (int)6);
            if (isWide2) {
                Modifier $composer3;
                void factory$iv$iv$iv;
                void $composer4;
                void measurePolicy$iv$iv2;
                void horizontalArrangement$iv;
                $composer2.startReplaceGroup(-1962794875);
                titleSize22 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f)))), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getSurface-0d7_KjU(), null, (int)2, null), (float)Dp.constructor-impl((float)12.0f), (float)Dp.constructor-impl((float)15.0f));
                Arrangement.Horizontal isWide2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)24.0f));
                void $composer$iv3 = $composer2;
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)6);
                void $composer$iv$iv2 = $composer$iv3;
                int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
                localMap$iv$iv = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv2 = $composer$iv$iv2;
                if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv2.startReusableNode();
                if ($composer$iv$iv$iv2.getInserting()) {
                    $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv4 = $composer$iv$iv$iv2;
                $this$AnimeInfo_u24lambda_u240_u240 = (RowScope)RowScopeInstance.INSTANCE;
                Modifier compositeKeyHash$iv$iv22 = RowScope.weight$default((RowScope)$this$AnimeInfo_u24lambda_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
                $composer$iv = $composer4;
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv, (int)0);
                void $composer$iv$iv3 = $composer$iv;
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv3 = $composer$iv$iv3;
                if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv3.startReusableNode();
                if ($composer$iv$iv$iv3.getInserting()) {
                    $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                Modifier $composer$iv22 = $composer$iv$iv$iv3;
                void var64_38 = $composer$iv22;
                ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                AnimeInfoKt.InfoItem-uu3mCfQ("Titulo", anime.getName(), labelSize, dataSize, (Composer)$composer3, 6, 0);
                String string2 = anime.getRating();
                if (string2 == null) {
                    string2 = "\u2014";
                }
                AnimeInfoKt.InfoItem-uu3mCfQ("Clasificaci\u00f3n", string2, labelSize, dataSize, (Composer)$composer3, 6, 0);
                $composer$iv$iv$iv3.endNode();
                $composer$iv22 = RowScope.weight$default((RowScope)$this$AnimeInfo_u24lambda_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
                $composer$iv = $composer4;
                verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                horizontalAlignment$iv = Alignment.Companion.getStart();
                measurePolicy$iv3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
                $composer$iv$iv3 = $composer$iv;
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
                $this$Layout_u24lambda_u240$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv3 = $composer$iv$iv3;
                if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv3.startReusableNode();
                if ($composer$iv$iv$iv3.getInserting()) {
                    $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer3 = $composer$iv22 = $composer$iv$iv$iv3;
                ColumnScope cfr_ignored_2 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                String string3 = anime.getNameAlternative();
                if (string3 == null) {
                    string3 = "\u2014";
                }
                AnimeInfoKt.InfoItem-uu3mCfQ("Titulos Alternativos", string3, labelSize, dataSize, (Composer)$composer3, 6, 0);
                AnimeInfoKt.InfoItem-uu3mCfQ("Fecha de estreno", FormatUtilsKt.dateEsp(anime.getAired()), labelSize, dataSize, (Composer)$composer3, 6, 0);
                $composer$iv$iv$iv3.endNode();
                $composer$iv$iv$iv2.endNode();
                $composer2.endReplaceGroup();
            } else {
                void $composer5;
                void measurePolicy$iv$iv3;
                $composer2.startReplaceGroup(-1961729095);
                $this$AnimeInfo_u24lambda_u240_u240 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f)))), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getSurface-0d7_KjU(), null, (int)2, null), (float)Dp.constructor-impl((float)12.0f), (float)Dp.constructor-impl((float)15.0f));
                $composer$iv3 = $composer2;
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv3, (Alignment.Horizontal)horizontalAlignment$iv3, (Composer)$composer$iv3, (int)0);
                void $composer$iv$iv4 = $composer$iv3;
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
                CompositionLocalMap localMap$iv$iv4 = $composer$iv$iv4.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv);
                measurePolicy$iv$iv = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv4 = $composer$iv$iv4;
                if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv4.startReusableNode();
                if ($composer$iv$iv$iv4.getInserting()) {
                    $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv5 = $composer$iv$iv$iv4;
                ColumnScope cfr_ignored_3 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                AnimeInfoKt.InfoItem-uu3mCfQ("Titulo", anime.getName(), labelSize, dataSize, (Composer)$composer5, 6, 0);
                String string4 = anime.getNameAlternative();
                if (string4 == null) {
                    string4 = "\u2014";
                }
                AnimeInfoKt.InfoItem-uu3mCfQ("Titulos Alternativos", string4, labelSize, dataSize, (Composer)$composer5, 6, 0);
                String string5 = anime.getRating();
                if (string5 == null) {
                    string5 = "\u2014";
                }
                AnimeInfoKt.InfoItem-uu3mCfQ("Clasificaci\u00f3n", string5, labelSize, dataSize, (Composer)$composer5, 6, 0);
                AnimeInfoKt.InfoItem-uu3mCfQ("Fecha de estreno", FormatUtilsKt.dateEsp(anime.getAired()), labelSize, dataSize, (Composer)$composer5, 6, 0);
                $composer$iv$iv$iv4.endNode();
                $composer2.endReplaceGroup();
            }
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeInfoKt.AnimeInfo$lambda$1(anime2, (Modifier)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=12988591, startOffset=3992, endOffset=4474)
    private static final void InfoItem-uu3mCfQ(String label, String value, long labelSize, long dataSize, Composer $composer, int $changed, int n) {
        int $dirty;
        block22: {
            int n2;
            int n3;
            block21: {
                block20: {
                    block19: {
                        int n4;
                        int n5;
                        block18: {
                            block17: {
                                $composer = $composer.startRestartGroup(12988591);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer.changed((Object)label) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty |= $composer.changed((Object)value) ? 32 : 16;
                                }
                                if ((n & 4) == 0) break block17;
                                n5 = $dirty;
                                n4 = 384;
                                break block18;
                            }
                            if (($changed & 0x180) != 0) break block19;
                            n5 = $dirty;
                            n4 = $composer.changed(labelSize) ? 256 : 128;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 8) == 0) break block20;
                    n3 = $dirty;
                    n2 = 3072;
                    break block21;
                }
                if (($changed & 0xC00) != 0) break block22;
                n3 = $dirty;
                n2 = $composer.changed(dataSize) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            if ((n & 4) != 0) {
                labelSize = TextUnitKt.getSp((int)14);
            }
            if ((n & 8) != 0) {
                dataSize = TextUnitKt.getSp((int)12);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)12988591, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.InfoItem (AnimeInfo.kt:96)");
            }
            TextStyle textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyLarge(), (long)0L, (long)labelSize, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
            long l = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)label, null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer, (int)(0xE & $dirty), (int)0, (int)131066);
            textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), (long)0L, (long)dataSize, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
            l = Color.Companion.getGray-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)value, null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer, (int)(0x180 | 0xE & $dirty >> 3), (int)0, (int)131066);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer, (int)6);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeInfoKt.InfoItem_uu3mCfQ$lambda$0(string2, (String)var1_1, (long)var2_2, dataSize, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeInfo$lambda$1(Anime $anime, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        block35: {
            Modifier modifier;
            int n;
            Anime anime;
            Composer composer;
            void var4_6;
            int n2;
            block34: {
                int n3;
                int n4;
                block33: {
                    block32: {
                        void var2_2;
                        var4_6 = n2;
                        n2 = RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1));
                        composer = $composer;
                        anime = $anime;
                        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
                        composer = composer.startRestartGroup(-1508980417);
                        n = n2;
                        if ((n2 & 6) == 0) {
                            n |= ((n2 & 8) == 0 ? composer.changed((Object)anime) : composer.changedInstance((Object)anime)) ? 4 : 2;
                        }
                        if ((var4_6 & 2) == 0) break block32;
                        n4 = n;
                        n3 = 48;
                        break block33;
                    }
                    if ((n2 & 0x30) != 0) break block34;
                    n4 = n;
                    n3 = composer.changed((Object)modifier) ? 32 : 16;
                }
                n = n4 | n3;
            }
            if (composer.shouldExecute((n & 0x13) != 18, n & 1)) {
                boolean bl;
                if ((var4_6 & 2) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-1508980417, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeInfo (AnimeInfo.kt:37)");
                }
                int n5 = 6;
                Composer composer2 = composer;
                Dimens dimens = Dimens.INSTANCE;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-1852953550, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.Dimens.isCompactWindow (Dimens.kt:137)");
                }
                boolean bl2 = !(bl = Dimens.layoutInfo(composer2, 6).isCompactWidth());
                long l = Dimens.INSTANCE.sectionTitleSize-5XXgJZs(composer, 6);
                long l2 = Dimens.INSTANCE.overviewTextSize-5XXgJZs(composer, 6);
                long l3 = Dimens.INSTANCE.subtitleTextSize-5XXgJZs(composer, 6);
                Modifier modifier2 = modifier;
                Composer composer3 = composer;
                int n6 = 0xE & n >> 3;
                Arrangement.Vertical vertical = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontal = Alignment.Companion.getStart();
                vertical = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical, (Alignment.Horizontal)horizontal, (Composer)composer3, (int)(0xE & n6 >> 3 | 0x70 & n6 >> 3));
                horizontal = composer3;
                int n7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)horizontal, (int)0));
                CompositionLocalMap compositionLocalMap = horizontal.getCurrentCompositionLocalMap();
                modifier2 = ComposedModifierKt.materializeModifier((Composer)horizontal, (Modifier)modifier2);
                Function0 function0 = ComposeUiNode.Companion.getConstructor();
                if (!(horizontal.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                horizontal.startReusableNode();
                if (horizontal.getInserting()) {
                    horizontal.createNode(function0);
                } else {
                    horizontal.useNode();
                }
                function0 = Updater.constructor-impl((Composer)horizontal);
                Updater.set-impl((Composer)function0, (Object)vertical, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function0, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function0, (Object)n7, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function0, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function0, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
                vertical = horizontal;
                ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                modifier2 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)vertical, 6).getTitleMedium(), (long)0L, (long)l, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
                long l4 = MaterialTheme.INSTANCE.getColorScheme((Composer)vertical, 6).getError-0d7_KjU();
                TextKt.Text-Nvy7gAk((String)"Datos Sobre el Anime", null, (long)l4, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)modifier2, (Composer)vertical, (int)6, (int)0, (int)131066);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)vertical, (int)6);
                if (bl2) {
                    Function0 function02;
                    vertical.startReplaceGroup(-1962794875);
                    modifier2 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f)))), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)vertical, 6).getSurface-0d7_KjU(), null, (int)2, null), (float)Dp.constructor-impl((float)12.0f), (float)Dp.constructor-impl((float)15.0f));
                    Arrangement.Horizontal horizontal2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)24.0f));
                    compositionLocalMap = vertical;
                    Alignment.Vertical vertical2 = Alignment.Companion.getTop();
                    horizontal2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal2, (Alignment.Vertical)vertical2, (Composer)compositionLocalMap, (int)6);
                    vertical2 = compositionLocalMap;
                    int n8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)vertical2, (int)0));
                    function0 = vertical2.getCurrentCompositionLocalMap();
                    modifier2 = ComposedModifierKt.materializeModifier((Composer)vertical2, (Modifier)modifier2);
                    Function0 function03 = ComposeUiNode.Companion.getConstructor();
                    if (!(vertical2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    vertical2.startReusableNode();
                    if (vertical2.getInserting()) {
                        vertical2.createNode(function03);
                    } else {
                        vertical2.useNode();
                    }
                    function03 = Updater.constructor-impl((Composer)vertical2);
                    Updater.set-impl((Composer)function03, (Object)horizontal2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)function03, (Object)function0, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)function03, (Object)n8, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)function03, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)function03, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
                    horizontal2 = vertical2;
                    modifier2 = (RowScope)RowScopeInstance.INSTANCE;
                    Modifier modifier3 = RowScope.weight$default((RowScope)modifier2, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
                    function0 = horizontal2;
                    function03 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontal3 = Alignment.Companion.getStart();
                    function03 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)function03, (Alignment.Horizontal)horizontal3, (Composer)function0, (int)0);
                    int n9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)function0, (int)0));
                    CompositionLocalMap compositionLocalMap2 = function0.getCurrentCompositionLocalMap();
                    Modifier modifier4 = ComposedModifierKt.materializeModifier((Composer)function0, (Modifier)modifier3);
                    Function0 function04 = ComposeUiNode.Companion.getConstructor();
                    Function0 function05 = function0;
                    if (!(function05.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    function05.startReusableNode();
                    if (function05.getInserting()) {
                        function05.createNode(function04);
                    } else {
                        function05.useNode();
                    }
                    Composer composer4 = Updater.constructor-impl((Composer)function05);
                    Updater.set-impl((Composer)composer4, (Object)function03, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)composer4, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)composer4, (Object)n9, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)composer4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)composer4, (Object)modifier4, (Function2)ComposeUiNode.Companion.getSetModifier());
                    Function0 function06 = function02 = function05;
                    ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                    AnimeInfoKt.InfoItem-uu3mCfQ("Titulo", anime.getName(), l2, l3, (Composer)function06, 6, 0);
                    String string2 = anime.getRating();
                    if (string2 == null) {
                        string2 = "\u2014";
                    }
                    AnimeInfoKt.InfoItem-uu3mCfQ("Clasificaci\u00f3n", string2, l2, l3, (Composer)function06, 6, 0);
                    function05.endNode();
                    modifier3 = RowScope.weight$default((RowScope)modifier2, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
                    function0 = horizontal2;
                    function03 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontal4 = Alignment.Companion.getStart();
                    function03 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)function03, (Alignment.Horizontal)horizontal4, (Composer)function0, (int)0);
                    int n10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)function0, (int)0));
                    compositionLocalMap2 = function0.getCurrentCompositionLocalMap();
                    modifier4 = ComposedModifierKt.materializeModifier((Composer)function0, (Modifier)modifier3);
                    function04 = ComposeUiNode.Companion.getConstructor();
                    function05 = function0;
                    if (!(function05.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    function05.startReusableNode();
                    if (function05.getInserting()) {
                        function05.createNode(function04);
                    } else {
                        function05.useNode();
                    }
                    composer4 = Updater.constructor-impl((Composer)function05);
                    Updater.set-impl((Composer)composer4, (Object)function03, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)composer4, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)composer4, (Object)n10, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)composer4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)composer4, (Object)modifier4, (Function2)ComposeUiNode.Companion.getSetModifier());
                    function06 = function02 = function05;
                    ColumnScope cfr_ignored_2 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                    String string3 = anime.getNameAlternative();
                    if (string3 == null) {
                        string3 = "\u2014";
                    }
                    AnimeInfoKt.InfoItem-uu3mCfQ("Titulos Alternativos", string3, l2, l3, (Composer)function06, 6, 0);
                    AnimeInfoKt.InfoItem-uu3mCfQ("Fecha de estreno", FormatUtilsKt.dateEsp(anime.getAired()), l2, l3, (Composer)function06, 6, 0);
                    function05.endNode();
                    vertical2.endNode();
                    vertical.endReplaceGroup();
                } else {
                    vertical.startReplaceGroup(-1961729095);
                    modifier2 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f)))), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)vertical, 6).getSurface-0d7_KjU(), null, (int)2, null), (float)Dp.constructor-impl((float)12.0f), (float)Dp.constructor-impl((float)15.0f));
                    compositionLocalMap = vertical;
                    Arrangement.Vertical vertical3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontal5 = Alignment.Companion.getStart();
                    vertical3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical3, (Alignment.Horizontal)horizontal5, (Composer)compositionLocalMap, (int)0);
                    horizontal5 = compositionLocalMap;
                    int n11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)horizontal5, (int)0));
                    function0 = horizontal5.getCurrentCompositionLocalMap();
                    modifier2 = ComposedModifierKt.materializeModifier((Composer)horizontal5, (Modifier)modifier2);
                    Function0 function07 = ComposeUiNode.Companion.getConstructor();
                    if (!(horizontal5.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    horizontal5.startReusableNode();
                    if (horizontal5.getInserting()) {
                        horizontal5.createNode(function07);
                    } else {
                        horizontal5.useNode();
                    }
                    function07 = Updater.constructor-impl((Composer)horizontal5);
                    Updater.set-impl((Composer)function07, (Object)vertical3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)function07, (Object)function0, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)function07, (Object)n11, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)function07, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)function07, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
                    vertical3 = horizontal5;
                    ColumnScope cfr_ignored_3 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                    AnimeInfoKt.InfoItem-uu3mCfQ("Titulo", anime.getName(), l2, l3, (Composer)vertical3, 6, 0);
                    String string4 = anime.getNameAlternative();
                    if (string4 == null) {
                        string4 = "\u2014";
                    }
                    AnimeInfoKt.InfoItem-uu3mCfQ("Titulos Alternativos", string4, l2, l3, (Composer)vertical3, 6, 0);
                    String string5 = anime.getRating();
                    if (string5 == null) {
                        string5 = "\u2014";
                    }
                    AnimeInfoKt.InfoItem-uu3mCfQ("Clasificaci\u00f3n", string5, l2, l3, (Composer)vertical3, 6, 0);
                    AnimeInfoKt.InfoItem-uu3mCfQ("Fecha de estreno", FormatUtilsKt.dateEsp(anime.getAired()), l2, l3, (Composer)vertical3, 6, 0);
                    horizontal5.endNode();
                    vertical.endReplaceGroup();
                }
                horizontal.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block35;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeInfoKt.AnimeInfo$lambda$1(anime, modifier, n2, (int)var4_6, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit InfoItem_uu3mCfQ$lambda$0(String $label, String $value, long $labelSize, long $dataSize, int $$changed, int $$default, Composer $composer, int $force) {
        void var2_2;
        void var1_1;
        AnimeInfoKt.InfoItem-uu3mCfQ($label, (String)var1_1, (long)var2_2, $dataSize, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

