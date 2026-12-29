/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderStroke
 *  androidx.compose.foundation.BorderStrokeKt
 *  androidx.compose.foundation.ClickableKt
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
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.StarKt
 *  androidx.compose.material3.ButtonColors
 *  androidx.compose.material3.ButtonDefaults
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.IconKt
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
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.StarKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$HeroBannerKt;
import com.darkdeveloper.kawaiianimes.ui.components.ImagePlaceholderKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.utils.GenreUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u00a2\u0006\u0002\u0010\b\u00a8\u0006\r"}, d2={"HeroBanner", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nHeroBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeroBanner.kt\ncom/darkdeveloper/kawaiianimes/ui/components/HeroBannerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,170:1\n1047#2,6:171\n1047#2,6:324\n70#3:177\n67#3,9:178\n77#3:337\n81#4,6:187\n88#4,6:202\n81#4,6:220\n88#4,6:235\n81#4,6:254\n88#4,6:269\n81#4,6:288\n88#4,6:303\n96#4:313\n96#4:319\n96#4:332\n96#4:336\n402#5,9:193\n411#5:208\n402#5,9:226\n411#5:241\n402#5,9:260\n411#5:275\n402#5,9:294\n411#5:309\n412#5,2:311\n412#5,2:317\n412#5,2:330\n412#5,2:334\n142#6:209\n142#6:210\n142#6:242\n142#6:276\n142#6:310\n142#6:321\n142#6:322\n142#6:323\n87#7:211\n85#7,8:212\n94#7:333\n99#8:243\n95#8,10:244\n99#8:277\n95#8,10:278\n106#8:314\n106#8:320\n2199#9,2:315\n*S KotlinDebug\n*F\n+ 1 HeroBanner.kt\ncom/darkdeveloper/kawaiianimes/ui/components/HeroBannerKt\n*L\n64#1:171,6\n148#1:324,6\n59#1:177\n59#1:178,9\n59#1:337\n59#1:187,6\n59#1:202,6\n91#1:220,6\n91#1:235,6\n111#1:254,6\n111#1:269,6\n116#1:288,6\n116#1:303,6\n116#1:313\n111#1:319\n91#1:332\n59#1:336\n59#1:193,9\n59#1:208\n91#1:226,9\n91#1:241\n111#1:260,9\n111#1:275\n116#1:294,9\n116#1:309\n116#1:311,2\n111#1:317,2\n91#1:330,2\n59#1:334,2\n94#1:209\n96#1:210\n113#1:242\n118#1:276\n124#1:310\n144#1:321\n149#1:322\n150#1:323\n91#1:211\n91#1:212,8\n91#1:333\n111#1:243\n111#1:244,10\n116#1:277\n116#1:278,10\n116#1:314\n111#1:320\n135#1:315,2\n*E\n"})
public final class HeroBannerKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=637244942, startOffset=2114, endOffset=6285)
    private static void HeroBanner(Anime anime, Function1<? super Anime, Unit> onClick, Modifier modifier, Composer $composer, int $changed, int n) {
        void var3_3;
        int $dirty;
        block34: {
            int n2;
            int n3;
            block33: {
                block32: {
                    Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
                    Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                    $composer = $composer.startRestartGroup(637244942);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
                    }
                    if ((n & 4) == 0) break block32;
                    n3 = $dirty;
                    n2 = 384;
                    break block33;
                }
                if (($changed & 0x180) != 0) break block34;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            MeasurePolicy horizontalArrangement$iv;
            void $composer3;
            void modifier$iv$iv2;
            void verticalArrangement$iv;
            void $composer4;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv3;
            Object object2;
            Alignment $this$cache$iv2;
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)637244942, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.HeroBanner (HeroBanner.kt:55)");
            }
            float bannerHeight = Dimens.INSTANCE.heroBannerHeight-chRvn1I($composer, 6);
            Modifier modifier2 = ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)bannerHeight), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dimens.INSTANCE.getCornerRadiusLarge-D9Ej5fM())));
            boolean bl = false;
            Object v4 = null;
            Object v5 = null;
            Object v6 = null;
            Composer composer = $composer;
            boolean invalid$iv = ($dirty & 0x70) == 32 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)anime));
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Modifier modifier3 = modifier2;
                Function0 function0 = () -> HeroBannerKt.HeroBanner$lambda$0$0(onClick, anime);
                modifier2 = modifier3;
                bl = false;
                v4 = null;
                v5 = null;
                v6 = null;
                Function0 value$iv = function0;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            Function0 value$iv = (Function0)object2;
            value$iv = ClickableKt.clickable-oSLSa3U$default((Modifier)modifier2, (boolean)bl, v4, v5, v6, (Function0)value$iv, (int)15, null);
            Composer $composer$iv = $composer;
            $this$cache$iv2 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv2, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            Object localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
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
            BoxScope $this$HeroBanner_u24lambda_u241 = (BoxScope)BoxScopeInstance.INSTANCE;
            Modifier modifier4 = anime.getBanner();
            if (modifier4 == null) {
                modifier4 = anime.getPoster();
            }
            Modifier compositeKeyHash$iv$iv22 = modifier4;
            localMap$iv$iv = anime.getName();
            $this$Layout_u24lambda_u240$iv$iv = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            ImagePlaceholderKt.AnimeImage((String)compositeKeyHash$iv$iv22, (String)localMap$iv$iv, (Modifier)$this$Layout_u24lambda_u240$iv$iv, false, "https://image.tmdb.org/t/p/w780", (Composer)$composer4, 28032, 0);
            Modifier modifier5 = new Color[3];
            compositeKeyHash$iv$iv22 = modifier5;
            modifier5[0] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            compositeKeyHash$iv$iv22[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            compositeKeyHash$iv$iv22[2] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])compositeKeyHash$iv$iv22), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (Composer)$composer4, (int)6);
            compositeKeyHash$iv$iv22 = SizeKt.fillMaxWidth((Modifier)PaddingKt.padding-3ABfNKs((Modifier)$this$HeroBanner_u24lambda_u241.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomStart()), (float)Dp.constructor-impl((float)32.0f)), (float)0.6f);
            localMap$iv$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            $composer$iv2 = $composer4;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)6);
            Composer $composer$iv$iv2 = $composer$iv2;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv322 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Object materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv322, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            materialized$iv$iv2 = anime.getName();
            TextStyle compositeKeyHash$iv$iv32 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer3, 6).getHeadlineMedium(), (long)0L, (long)TextUnitKt.getSp((int)28), (FontWeight)FontWeight.Companion.getBold(), null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFF9, null);
            long l = Color.Companion.getWhite-0d7_KjU();
            int localMap$iv$iv322 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-Nvy7gAk((String)materialized$iv$iv2, null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)localMap$iv$iv322, (boolean)false, (int)2, (int)0, null, (TextStyle)compositeKeyHash$iv$iv32, (Composer)$composer3, (int)384, (int)24960, (int)110586);
            materialized$iv$iv2 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            Object localMap$iv$iv322 = materialized$iv$iv2;
            Function0 $composer$iv4 = $composer3;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv4, (int)54);
            compositeKeyHash$iv$iv32 = modifier$iv;
            horizontalArrangement$iv = measurePolicy$iv2;
            void $composer$iv$iv3 = $composer$iv4;
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            $composer$iv4 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv5 = $composer$iv$iv$iv3;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            if (anime.getVoteAverage() > 0.0) {
                void $composer5;
                void $composer$iv6;
                void measurePolicy$iv$iv3;
                void modifier$iv$iv4;
                void verticalAlignment$iv2;
                void horizontalArrangement$iv2;
                $composer2.startReplaceGroup(-1448891349);
                Alignment.Vertical compositeKeyHash$iv$iv4 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontal2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4.0f));
                Alignment.Vertical vertical = compositeKeyHash$iv$iv4;
                void $composer$iv7 = $composer2;
                Modifier modifier$iv2 = (Modifier)Modifier.Companion;
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv2, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv7, (int)54);
                Modifier modifier6 = modifier$iv2;
                MeasurePolicy measurePolicy = measurePolicy$iv3;
                void $composer$iv$iv4 = $composer$iv7;
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
                CompositionLocalMap localMap$iv$iv4 = $composer$iv$iv4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv4);
                Function0 function03 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv4 = $composer$iv$iv4;
                if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv4.startReusableNode();
                if ($composer$iv$iv$iv4.getInserting()) {
                    void factory$iv$iv$iv;
                    $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv4.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv5, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv4, (Function2)ComposeUiNode.Companion.getSetModifier());
                void var79_47 = $composer$iv6 = $composer$iv$iv$iv4;
                RowScope cfr_ignored_2 = (RowScope)RowScopeInstance.INSTANCE;
                Object object3 = StarKt.getStar((Icons.Filled)Icons.INSTANCE.getDefault());
                long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer5, 6).getSecondary-0d7_KjU();
                Modifier modifier7 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f));
                IconKt.Icon-ww6aTOc((ImageVector)object3, null, (Modifier)modifier7, (long)l2, (Composer)$composer5, (int)432, (int)0);
                object3 = String.valueOf(anime.getVoteAverage());
                l2 = Color.Companion.getWhite-0d7_KjU();
                modifier7 = MaterialTheme.INSTANCE.getTypography((Composer)$composer5, 6).getBodyMedium();
                FontWeight fontWeight = FontWeight.Companion.getSemiBold();
                TextKt.Text-Nvy7gAk((String)object3, null, (long)l2, null, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)modifier7, (Composer)$composer5, (int)0x180180, (int)0, (int)131002);
                $composer$iv$iv$iv4.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1448096044);
                $composer2.endReplaceGroup();
            }
            $composer2.startReplaceGroup(1754404062);
            Iterable compositeKeyHash$iv$iv4 = CollectionsKt.take((Iterable)anime.getGenres(), (int)3);
            for (Object element$iv : compositeKeyHash$iv$iv4) {
                String genre = (String)element$iv;
                TextKt.Text-Nvy7gAk((String)GenreUtilsKt.genreDisplayName(genre), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getBodySmall(), (Composer)$composer2, (int)384, (int)0, (int)131066);
            }
            $composer2.endReplaceGroup();
            $composer$iv$iv$iv3.endNode();
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer3, (int)6);
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f));
            BorderStroke borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U((float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer3, 6).getOnSurface-0d7_KjU(), (float)0.3f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            function02 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme((Composer)$composer3, 6).getSurface-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, (Composer)$composer3, 24624, 12);
            compositeKeyHash$iv$iv4 = $composer3;
            boolean invalid$iv2 = ($dirty & 0x70) == 32 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)anime));
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Function0 value$iv2 = () -> HeroBannerKt.HeroBanner$lambda$1$0$1$0(onClick, anime);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv2;
            }
            horizontal = (Function0)object;
            ButtonKt.Button((Function0)horizontal, null, (boolean)false, (Shape)((Shape)roundedCornerShape), (ButtonColors)function02, null, (BorderStroke)borderStroke, null, null, ComposableSingletons$HeroBannerKt.INSTANCE.getLambda$-9373534$KawaiiAnimesKMP_composeApp(), (Composer)$composer3, (int)0x30000000, (int)422);
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            Anime anime2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> HeroBannerKt.HeroBanner$lambda$2(anime2, (Function1)var1_1, (Modifier)var2_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroBanner$lambda$0$0(Function1 $onClick, Anime $anime) {
        void var1_1;
        $onClick.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroBanner$lambda$1$0$1$0(Function1 $onClick, Anime $anime) {
        void var1_1;
        $onClick.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroBanner$lambda$2(Anime $anime, Function1 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        block34: {
            Modifier modifier;
            int n;
            void var1_1;
            Anime anime;
            Composer composer;
            int n2;
            int n3;
            block33: {
                int n4;
                int n5;
                block32: {
                    block31: {
                        void var3_3;
                        n3 = $$default;
                        n2 = RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1));
                        composer = $composer;
                        anime = $anime;
                        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
                        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"onClick");
                        composer = composer.startRestartGroup(637244942);
                        n = n2;
                        if ((n2 & 6) == 0) {
                            n |= ((n2 & 8) == 0 ? composer.changed((Object)anime) : composer.changedInstance((Object)anime)) ? 4 : 2;
                        }
                        if ((n2 & 0x30) == 0) {
                            n |= composer.changedInstance((Object)var1_1) ? 32 : 16;
                        }
                        if ((n3 & 4) == 0) break block31;
                        n5 = n;
                        n4 = 384;
                        break block32;
                    }
                    if ((n2 & 0x180) != 0) break block33;
                    n5 = n;
                    n4 = composer.changed((Object)modifier) ? 256 : 128;
                }
                n = n5 | n4;
            }
            if (composer.shouldExecute((n & 0x93) != 146, n & 1)) {
                Object object;
                Object object2;
                Object object3;
                Object object4;
                Object object5;
                if ((n3 & 4) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)637244942, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.HeroBanner (HeroBanner.kt:55)");
                }
                float f = Dimens.INSTANCE.heroBannerHeight-chRvn1I(composer, 6);
                Modifier modifier2 = ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)f), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dimens.INSTANCE.getCornerRadiusLarge-D9Ej5fM())));
                boolean bl = false;
                Object v4 = null;
                Object v5 = null;
                Object v6 = null;
                Composer composer2 = composer;
                boolean bl2 = (n & 0x70) == 32 | ((n & 0xE) == 4 || (n & 8) != 0 && composer.changedInstance((Object)anime));
                Object object6 = composer2.rememberedValue();
                if (bl2 || object6 == Composer.Companion.getEmpty()) {
                    Modifier modifier3 = modifier2;
                    Function0 function0 = () -> HeroBannerKt.HeroBanner$lambda$0$0((Function1)var1_1, anime);
                    modifier2 = modifier3;
                    bl = false;
                    v4 = null;
                    v5 = null;
                    v6 = null;
                    Function0 function02 = function0;
                    composer2.updateRememberedValue((Object)function02);
                    object5 = function02;
                } else {
                    object5 = object6;
                }
                Object object7 = (Function0)object5;
                object7 = ClickableKt.clickable-oSLSa3U$default((Modifier)modifier2, (boolean)bl, v4, v5, v6, (Function0)object7, (int)15, null);
                object6 = composer;
                composer2 = Alignment.Companion.getTopStart();
                composer2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)composer2, (boolean)false);
                int n6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)object6, (int)0));
                Object object8 = object6.getCurrentCompositionLocalMap();
                object7 = ComposedModifierKt.materializeModifier((Composer)object6, (Modifier)object7);
                Function0 function0 = ComposeUiNode.Companion.getConstructor();
                if (!(object6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                object6.startReusableNode();
                if (object6.getInserting()) {
                    object6.createNode(function0);
                } else {
                    object6.useNode();
                }
                function0 = Updater.constructor-impl((Composer)object6);
                Updater.set-impl((Composer)function0, (Object)composer2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function0, (Object)object8, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function0, (Object)n6, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function0, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function0, (Object)object7, (Function2)ComposeUiNode.Companion.getSetModifier());
                object7 = object6;
                composer2 = (BoxScope)BoxScopeInstance.INSTANCE;
                Modifier modifier4 = anime.getBanner();
                if (modifier4 == null) {
                    modifier4 = anime.getPoster();
                }
                Object object9 = modifier4;
                object8 = anime.getName();
                function0 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                ImagePlaceholderKt.AnimeImage((String)object9, (String)object8, (Modifier)function0, false, "https://image.tmdb.org/t/p/w780", (Composer)object7, 28032, 0);
                Modifier modifier5 = new Color[3];
                object9 = modifier5;
                modifier5[0] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
                object9[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
                object9[2] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
                BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])object9), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (Composer)object7, (int)6);
                object9 = SizeKt.fillMaxWidth((Modifier)PaddingKt.padding-3ABfNKs((Modifier)composer2.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomStart()), (float)Dp.constructor-impl((float)32.0f)), (float)0.6f);
                object8 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                function0 = Alignment.Companion.getStart();
                composer2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)object8, (Alignment.Horizontal)function0, (Composer)object7, (int)6);
                int n7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)object7, (int)0));
                function0 = object7.getCurrentCompositionLocalMap();
                object9 = ComposedModifierKt.materializeModifier((Composer)object7, (Modifier)object9);
                Function0 function03 = ComposeUiNode.Companion.getConstructor();
                if (!(object7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                object7.startReusableNode();
                if (object7.getInserting()) {
                    object7.createNode(function03);
                } else {
                    object7.useNode();
                }
                function03 = Updater.constructor-impl((Composer)object7);
                Updater.set-impl((Composer)function03, (Object)composer2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function03, (Object)function0, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function03, (Object)n7, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function03, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function03, (Object)object9, (Function2)ComposeUiNode.Companion.getSetModifier());
                composer2 = object7;
                ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                object9 = anime.getName();
                TextStyle textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography(composer2, 6).getHeadlineMedium(), (long)0L, (long)TextUnitKt.getSp((int)28), (FontWeight)FontWeight.Companion.getBold(), null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFF9, null);
                long l = Color.Companion.getWhite-0d7_KjU();
                int n8 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
                TextKt.Text-Nvy7gAk((String)object9, null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)n8, (boolean)false, (int)2, (int)0, null, (TextStyle)textStyle, (Composer)composer2, (int)384, (int)24960, (int)110586);
                object9 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
                Object object10 = object9;
                Composer composer3 = composer2;
                function03 = (Modifier)Modifier.Companion;
                object9 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal, (Alignment.Vertical)object10, (Composer)composer3, (int)54);
                textStyle = function03;
                horizontal = object9;
                object9 = composer3;
                int n9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)object9, (int)0));
                function03 = object9.getCurrentCompositionLocalMap();
                Modifier modifier6 = ComposedModifierKt.materializeModifier((Composer)object9, (Modifier)textStyle);
                Function0 function04 = ComposeUiNode.Companion.getConstructor();
                Object object11 = object9;
                if (!(object11.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                object11.startReusableNode();
                if (object11.getInserting()) {
                    object11.createNode(function04);
                } else {
                    object11.useNode();
                }
                Composer composer4 = Updater.constructor-impl((Composer)object11);
                Updater.set-impl((Composer)composer4, (Object)horizontal, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)composer4, (Object)function03, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)composer4, (Object)n9, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)composer4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)composer4, (Object)modifier6, (Function2)ComposeUiNode.Companion.getSetModifier());
                Object object12 = object4 = object11;
                RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
                if (anime.getVoteAverage() > 0.0) {
                    Object object13;
                    object12.startReplaceGroup(-1448891349);
                    object3 = Alignment.Companion.getCenterVertically();
                    Object object14 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4.0f));
                    object2 = object3;
                    Object object15 = object12;
                    Modifier modifier7 = (Modifier)Modifier.Companion;
                    MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy((Arrangement.Horizontal)object14, (Alignment.Vertical)object2, (Composer)object15, (int)54);
                    Modifier modifier8 = modifier7;
                    MeasurePolicy measurePolicy2 = measurePolicy;
                    Object object16 = object15;
                    int n10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)object16, (int)0));
                    CompositionLocalMap compositionLocalMap = object16.getCurrentCompositionLocalMap();
                    Modifier modifier9 = ComposedModifierKt.materializeModifier((Composer)object16, (Modifier)modifier8);
                    Function0 function05 = ComposeUiNode.Companion.getConstructor();
                    Object object17 = object16;
                    if (!(object17.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    object17.startReusableNode();
                    if (object17.getInserting()) {
                        object17.createNode(function05);
                    } else {
                        object17.useNode();
                    }
                    Composer composer5 = Updater.constructor-impl((Composer)object17);
                    Updater.set-impl((Composer)composer5, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)composer5, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)composer5, (Object)n10, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)composer5, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)composer5, (Object)modifier9, (Function2)ComposeUiNode.Companion.getSetModifier());
                    Object object18 = object13 = object17;
                    RowScope cfr_ignored_2 = (RowScope)RowScopeInstance.INSTANCE;
                    Object object19 = StarKt.getStar((Icons.Filled)Icons.INSTANCE.getDefault());
                    long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)object18, 6).getSecondary-0d7_KjU();
                    Modifier modifier10 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f));
                    IconKt.Icon-ww6aTOc((ImageVector)object19, null, (Modifier)modifier10, (long)l2, (Composer)object18, (int)432, (int)0);
                    object19 = String.valueOf(anime.getVoteAverage());
                    l2 = Color.Companion.getWhite-0d7_KjU();
                    modifier10 = MaterialTheme.INSTANCE.getTypography((Composer)object18, 6).getBodyMedium();
                    FontWeight fontWeight = FontWeight.Companion.getSemiBold();
                    TextKt.Text-Nvy7gAk((String)object19, null, (long)l2, null, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)modifier10, (Composer)object18, (int)0x180180, (int)0, (int)131002);
                    object17.endNode();
                    object12.endReplaceGroup();
                } else {
                    object12.startReplaceGroup(-1448096044);
                    object12.endReplaceGroup();
                }
                object12.startReplaceGroup(1754404062);
                object3 = CollectionsKt.take((Iterable)anime.getGenres(), (int)3);
                for (Object object14 : object3) {
                    object2 = (String)object14;
                    TextKt.Text-Nvy7gAk((String)GenreUtilsKt.genreDisplayName((String)object2), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)object12, 6).getBodySmall(), (Composer)object12, (int)384, (int)0, (int)131066);
                }
                object12.endReplaceGroup();
                object11.endNode();
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)composer2, (int)6);
                object9 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f));
                textStyle = BorderStrokeKt.BorderStroke-cXLIe8U((float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurface-0d7_KjU(), (float)0.3f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
                function03 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getSurface-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, composer2, 24624, 12);
                Composer composer6 = composer2;
                boolean bl3 = (n & 0x70) == 32 | ((n & 0xE) == 4 || (n & 8) != 0 && composer.changedInstance((Object)anime));
                Object object20 = composer6.rememberedValue();
                if (bl3 || object20 == Composer.Companion.getEmpty()) {
                    horizontal = () -> HeroBannerKt.HeroBanner$lambda$1$0$1$0((Function1)var1_1, anime);
                    composer6.updateRememberedValue((Object)horizontal);
                    object = horizontal;
                } else {
                    object = object20;
                }
                horizontal = (Function0)object;
                ButtonKt.Button((Function0)horizontal, null, (boolean)false, (Shape)((Shape)object9), (ButtonColors)function03, null, (BorderStroke)textStyle, null, null, ComposableSingletons$HeroBannerKt.INSTANCE.getLambda$-9373534$KawaiiAnimesKMP_composeApp(), (Composer)composer2, (int)0x30000000, (int)422);
                object7.endNode();
                object6.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block34;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> HeroBannerKt.HeroBanner$lambda$2(anime, (Function1)var1_1, modifier, n2, n3, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }
}

