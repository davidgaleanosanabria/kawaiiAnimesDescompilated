/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.AspectRatioKt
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
 *  androidx.compose.ui.draw.DrawModifierKt
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.layout.ContentScale
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.unit.Dp
 *  coil3.compose.SingletonSubcomposeAsyncImageKt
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
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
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
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import coil3.compose.SingletonSubcomposeAsyncImageKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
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
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\t\u001aQ\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0004\b\u0016\u0010\u0017\u00a8\u0006\u0018"}, d2={"PrecuelaSecuela", "", "prequel", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "sequel", "onAnimeClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PreSecuelaItem", "anime", "onClick", "Lkotlin/Function0;", "title", "", "color", "Landroidx/compose/ui/graphics/Color;", "PreSecuelaItem-yrwZFoE", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Ljava/lang/String;JLandroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nPrecuelaSecuela.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrecuelaSecuela.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/PrecuelaSecuelaKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,152:1\n142#2:153\n142#2:270\n142#2:281\n142#2:320\n142#2:321\n142#2:356\n142#2:365\n99#3,6:154\n106#3:280\n81#4,6:160\n88#4,6:175\n81#4,6:191\n88#4,6:206\n96#4:221\n81#4,6:232\n88#4,6:247\n96#4:262\n96#4:279\n81#4,6:291\n88#4,6:306\n81#4,6:328\n88#4,6:343\n96#4:359\n96#4:363\n402#5,9:166\n411#5:181\n402#5,9:197\n411#5:212\n412#5,2:219\n402#5,9:238\n411#5:253\n412#5,2:260\n412#5,2:277\n402#5,9:297\n411#5:312\n402#5,9:334\n411#5:349\n412#5,2:357\n412#5,2:361\n70#6:182\n68#6,8:183\n77#6:222\n70#6:223\n68#6,8:224\n77#6:263\n70#6:282\n68#6,8:283\n77#6:364\n1047#7,6:213\n1047#7,6:254\n1047#7,6:264\n1047#7,6:271\n1047#7,6:314\n1047#7,6:350\n1#8:313\n87#9,6:322\n94#9:360\n61#10:366\n57#10:373\n61#10:376\n70#11:367\n53#11,3:370\n60#11:374\n70#11:377\n53#11,3:379\n23#12:368\n23#12:375\n30#13:369\n30#13:378\n*S KotlinDebug\n*F\n+ 1 PrecuelaSecuela.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/PrecuelaSecuelaKt\n*L\n54#1:153\n83#1:270\n108#1:281\n120#1:320\n129#1:321\n147#1:356\n139#1:365\n49#1:154,6\n49#1:280\n49#1:160,6\n49#1:175,6\n58#1:191,6\n58#1:206,6\n58#1:221\n67#1:232,6\n67#1:247,6\n67#1:262\n49#1:279\n103#1:291,6\n103#1:306,6\n124#1:328,6\n124#1:343,6\n124#1:359\n103#1:363\n49#1:166,9\n49#1:181\n58#1:197,9\n58#1:212\n58#1:219,2\n67#1:238,9\n67#1:253\n67#1:260,2\n49#1:277,2\n103#1:297,9\n103#1:312\n124#1:334,9\n124#1:349\n124#1:357,2\n103#1:361,2\n58#1:182\n58#1:183,8\n58#1:222\n67#1:223\n67#1:224,8\n67#1:263\n103#1:282\n103#1:283,8\n103#1:364\n61#1:213,6\n70#1:254,6\n78#1:264,6\n86#1:271,6\n118#1:314,6\n138#1:350,6\n124#1:322,6\n124#1:360\n142#1:366\n143#1:373\n143#1:376\n142#1:367\n142#1:370,3\n143#1:374\n143#1:377\n143#1:379,3\n142#1:368\n143#1:375\n142#1:369\n143#1:378\n*E\n"})
public final class PrecuelaSecuelaKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=178754828, startOffset=1637, endOffset=3463)
    private static void PrecuelaSecuela(Anime prequel, Anime sequel, Function1<? super Anime, Unit> onAnimeClick, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block40: {
            int n2;
            int n3;
            block39: {
                block38: {
                    Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
                    $composer = $composer.startRestartGroup(178754828);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)prequel) : $composer.changedInstance((Object)prequel)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)sequel) : $composer.changedInstance((Object)sequel)) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changedInstance(onAnimeClick) ? 256 : 128;
                    }
                    if ((n & 8) == 0) break block38;
                    n3 = $dirty;
                    n2 = 3072;
                    break block39;
                }
                if (($changed & 0xC00) != 0) break block40;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if ((n & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)178754828, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.PrecuelaSecuela (PrecuelaSecuela.kt:45)");
            }
            if (prequel == null && sequel == null) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> PrecuelaSecuelaKt.PrecuelaSecuela$lambda$0(prequel, sequel, onAnimeClick, modifier, $changed, n, arg_0, arg_1));
                    return;
                }
                return;
            }
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.getCenter();
            Modifier modifier2 = ClipKt.clip((Modifier)PaddingKt.padding-qDBjuR0$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)0.0f, (float)Dp.constructor-impl((float)10.0f), (float)0.0f, (float)0.0f, (int)13, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)15)));
            horizontalOrVertical = (Arrangement.Horizontal)horizontalOrVertical;
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            horizontalArrangement$iv = modifier$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope $this$PrecuelaSecuela_u24lambda_u241 = (RowScope)RowScopeInstance.INSTANCE;
            if (prequel != null && sequel == null) {
                Object object;
                void $composer2;
                void modifier$iv$iv2;
                $composer.startReplaceGroup(-1515923614);
                Modifier compositeKeyHash$iv$iv2 = SizeKt.fillMaxWidth((Modifier)((Modifier)Modifier.Companion), (float)0.7f);
                localMap$iv$iv = Alignment.Companion.getCenter();
                $composer$iv = $composer;
                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
                $composer$iv$iv = $composer$iv;
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv = $composer$iv$iv;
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
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv3 = $composer$iv$iv$iv;
                BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
                Anime anime = prequel;
                measurePolicy$iv$iv = $composer2;
                boolean invalid$iv = ($dirty & 0x380) == 256 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)prequel));
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    anime = invalid$iv = anime;
                    Function0 value$iv = () -> PrecuelaSecuelaKt.PrecuelaSecuela$lambda$1$0$0$0(onAnimeClick, prequel);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                $this$cache$iv = (Function0)object;
                PrecuelaSecuelaKt.PreSecuelaItem-yrwZFoE(anime, (Function0<Unit>)$this$cache$iv, null, "PRECUELA", Color.Companion.getCyan-0d7_KjU(), (Composer)$composer2, 0x6C00 | 0xE & $dirty, 4);
                $composer$iv$iv$iv.endNode();
                $composer.endReplaceGroup();
            } else if (sequel != null && prequel == null) {
                Object object;
                void modifier$iv$iv3;
                $composer.startReplaceGroup(-1515537726);
                Modifier $composer2 = SizeKt.fillMaxWidth((Modifier)((Modifier)Modifier.Companion), (float)0.7f);
                $this$cache$iv = Alignment.Companion.getCenter();
                $composer$iv = $composer;
                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
                $composer$iv$iv = $composer$iv;
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
                Function0 $this$Layout_u24lambda_u240$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv = $composer$iv$iv;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv4 = $composer$iv$iv$iv;
                BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
                Anime anime = sequel;
                measurePolicy$iv$iv = $composer2;
                boolean invalid$iv = ($dirty & 0x380) == 256 | (($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)sequel));
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    anime = invalid$iv = anime;
                    Function0 value$iv = () -> PrecuelaSecuelaKt.PrecuelaSecuela$lambda$1$1$0$0(onAnimeClick, sequel);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                $this$cache$iv = (Function0)object;
                PrecuelaSecuelaKt.PreSecuelaItem-yrwZFoE(anime, (Function0<Unit>)$this$cache$iv, null, "SECUELA", Color.Companion.getMagenta-0d7_KjU(), (Composer)$composer2, 0x6C00 | 0xE & $dirty >> 3, 4);
                $composer$iv$iv$iv.endNode();
                $composer.endReplaceGroup();
            } else if (prequel != null && sequel != null) {
                Function0 function03;
                Function0 function04;
                Function0 function05;
                Function0 value$iv;
                $composer.startReplaceGroup(-1515145514);
                Object object = prequel;
                $this$cache$iv = $composer;
                boolean invalid$iv = ($dirty & 0x380) == 256 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)prequel));
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    object = it$iv = object;
                    value$iv = () -> PrecuelaSecuelaKt.PrecuelaSecuela$lambda$1$2$0(onAnimeClick, prequel);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function05 = value$iv;
                } else {
                    function05 = value$iv;
                }
                value$iv = function05;
                PrecuelaSecuelaKt.PreSecuelaItem-yrwZFoE((Anime)object, (Function0<Unit>)value$iv, RowScope.weight$default((RowScope)horizontalOrVertical, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), "PRECUELA", Color.Companion.getCyan-0d7_KjU(), (Composer)$composer, 0x6C00 | 0xE & $dirty, 0);
                SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)9.0f)), (Composer)$composer, (int)6);
                Object object2 = sequel;
                $this$cache$iv = $composer;
                invalid$iv = ($dirty & 0x380) == 256 | (($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)sequel));
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    object2 = it$iv = object2;
                    value$iv = () -> PrecuelaSecuelaKt.PrecuelaSecuela$lambda$1$3$0(onAnimeClick, sequel);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function04 = value$iv;
                } else {
                    function04 = function03;
                }
                function03 = function04;
                PrecuelaSecuelaKt.PreSecuelaItem-yrwZFoE((Anime)object2, (Function0<Unit>)function03, RowScope.weight$default((RowScope)horizontalOrVertical, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), "SECUELA", Color.Companion.getMagenta-0d7_KjU(), (Composer)$composer, 0x6C00 | 0xE & $dirty >> 3, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1514618886);
                $composer.endReplaceGroup();
            }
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
            Anime anime;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PrecuelaSecuelaKt.PrecuelaSecuela$lambda$2(anime, (Anime)var1_1, (Function1)var2_2, (Modifier)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1837958730, startOffset=3485, endOffset=5376)
    private static final void PreSecuelaItem-yrwZFoE(Anime anime, Function0<Unit> onClick, Modifier modifier, String title, long color, Composer $composer, int $changed, int n) {
        block34: {
            block31: {
                Object object;
                void $composer2;
                void measurePolicy$iv$iv;
                void modifier$iv$iv;
                void horizontalAlignment$iv;
                void verticalArrangement$iv;
                Object object2;
                Function0 function0;
                Alignment.Horizontal $this$cache$iv;
                void $composer3;
                Object object3;
                Composer $composer$iv;
                Object $this$Layout_u24lambda_u240$iv$iv;
                Composer $composer$iv$iv$iv;
                CompositionLocalMap localMap$iv$iv;
                int $dirty;
                block33: {
                    block32: {
                        void measurePolicy$iv$iv2;
                        void modifier$iv$iv2;
                        void contentAlignment$iv;
                        block30: {
                            int n2;
                            int n3;
                            block29: {
                                block28: {
                                    $composer = $composer.startRestartGroup(1837958730);
                                    $dirty = $changed;
                                    if (($changed & 6) == 0) {
                                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
                                    }
                                    if (($changed & 0x30) == 0) {
                                        $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
                                    }
                                    if ((n & 4) == 0) break block28;
                                    n3 = $dirty;
                                    n2 = 384;
                                    break block29;
                                }
                                if (($changed & 0x180) != 0) break block30;
                                n3 = $dirty;
                                n2 = $composer.changed((Object)modifier) ? 256 : 128;
                            }
                            $dirty = n3 | n2;
                        }
                        if (($changed & 0xC00) == 0) {
                            $dirty |= $composer.changed((Object)title) ? 2048 : 1024;
                        }
                        if (($changed & 0x6000) == 0) {
                            $dirty |= $composer.changed(color) ? 16384 : 8192;
                        }
                        if (!$composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) break block31;
                        if ((n & 4) != 0) {
                            modifier = (Modifier)Modifier.Companion;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart((int)1837958730, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.PreSecuelaItem (PrecuelaSecuela.kt:101)");
                        }
                        Alignment alignment = Alignment.Companion.getCenter();
                        Modifier modifier2 = BorderKt.border-xT4_qwU((Modifier)ClipKt.clip((Modifier)modifier, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)15))), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.25f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)15)));
                        Composer $composer$iv2 = $composer;
                        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
                        Composer $composer$iv$iv = $composer$iv2;
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                        localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                        Object materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
                        Function0 function02 = ComposeUiNode.Companion.getConstructor();
                        $composer$iv$iv$iv = $composer$iv$iv;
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
                        $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                        $composer$iv = $composer$iv$iv$iv;
                        BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
                        object3 = anime.getBanner();
                        if (object3 == null) break block32;
                        materialized$iv$iv = object3;
                        if ((object3 = "https://image.tmdb.org/t/p/w780" + (String)object3) != null) break block33;
                    }
                    String string2 = anime.getPoster();
                    if (string2 != null) {
                        String compositeKeyHash$iv$iv = string2;
                        object3 = "https://image.tmdb.org/t/p/w342" + string2;
                    } else {
                        object3 = null;
                    }
                }
                Object object4 = anime.getName();
                Modifier modifier3 = (Modifier)Modifier.Companion;
                boolean bl = false;
                Object v7 = null;
                Object v8 = null;
                Object v9 = null;
                localMap$iv$iv = $composer3;
                boolean invalid$iv2 = ($dirty & 0x70) == 32;
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                    Modifier invalid$iv2 = modifier3;
                    it$iv = object4;
                    $this$Layout_u24lambda_u240$iv$iv = object3;
                    function0 = () -> PrecuelaSecuelaKt.PreSecuelaItem_yrwZFoE$lambda$0$2$0(onClick);
                    object3 = $this$Layout_u24lambda_u240$iv$iv;
                    object4 = it$iv;
                    modifier3 = invalid$iv2;
                    bl = false;
                    v7 = null;
                    v8 = null;
                    v9 = null;
                    Function0 value$iv = function0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv;
                }
                it$iv = (Function0)object2;
                SingletonSubcomposeAsyncImageKt.SubcomposeAsyncImage-nc27qi8((Object)object3, (String)object4, (Modifier)AspectRatioKt.aspectRatio$default((Modifier)SizeKt.heightIn-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)ClickableKt.clickable-oSLSa3U$default((Modifier)modifier3, (boolean)bl, v7, v8, v9, (Function0)it$iv, (int)15, null), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)20.0f), (float)Dp.constructor-impl((float)48.0f)), (float)1.5f, (boolean)false, (int)2, null), null, null, null, null, null, null, null, null, (ContentScale)ContentScale.Companion.getCrop(), (float)0.0f, null, (int)0, (boolean)false, (Composer)$composer3, (int)0, (int)48, (int)63480);
                it$iv = Arrangement.INSTANCE.getCenter();
                $this$cache$iv = Alignment.Companion.getCenterHorizontally();
                Modifier value$iv = BackgroundKt.background-bw27NRU$default((Modifier)AspectRatioKt.aspectRatio$default((Modifier)SizeKt.heightIn-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)20.0f), (float)Dp.constructor-impl((float)48.0f)), (float)1.5f, (boolean)false, (int)2, null), (long)Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer3, 6).getBackground-0d7_KjU(), (float)0.4f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
                it$iv = (Arrangement.Vertical)it$iv;
                $composer$iv = $composer3;
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)54);
                Composer $composer$iv$iv = $composer$iv;
                int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                function0 = ComposeUiNode.Companion.getConstructor();
                Composer $composer$iv$iv$iv2 = $composer$iv$iv;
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
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                Composer $composer$iv3 = $composer$iv$iv$iv2;
                ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getLabelLarge();
                long l = Color.Companion.getWhite-0d7_KjU();
                Modifier modifier4 = (Modifier)Modifier.Companion;
                void compositeKeyHash$iv$iv22 = $composer2;
                boolean invalid$iv3 = ($dirty & 0xE000) == 16384;
                Object it$iv2 = $this$cache$iv.rememberedValue();
                if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                    modifier4 = invalid$iv3 = modifier4;
                    Function1 value$iv2 = arg_0 -> PrecuelaSecuelaKt.PreSecuelaItem_yrwZFoE$lambda$0$3$0$0(color, arg_0);
                    $this$cache$iv.updateRememberedValue((Object)value$iv2);
                    object = value$iv2;
                } else {
                    object = it$iv2;
                }
                Function1 function1 = (Function1)object;
                function1 = PaddingKt.padding-3ABfNKs((Modifier)DrawModifierKt.drawBehind((Modifier)modifier4, (Function1)function1), (float)Dp.constructor-impl((float)4.0f));
                TextKt.Text-Nvy7gAk((String)title, (Modifier)function1, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)(0x180 | 0xE & $dirty >> 9), (int)0, (int)131064);
                $composer$iv$iv$iv2.endNode();
                $composer$iv$iv$iv.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block34;
            }
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            Anime anime2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PrecuelaSecuelaKt.PreSecuelaItem_yrwZFoE$lambda$1(anime2, (Function0)var1_1, (Modifier)var2_2, (String)var3_3, color, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PrecuelaSecuela$lambda$0(Anime $prequel, Anime $sequel, Function1 $onAnimeClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PrecuelaSecuelaKt.PrecuelaSecuela($prequel, (Anime)var1_1, (Function1<? super Anime, Unit>)var2_2, (Modifier)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PrecuelaSecuela$lambda$1$0$0$0(Function1 $onAnimeClick, Anime $prequel) {
        void var1_1;
        $onAnimeClick.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PrecuelaSecuela$lambda$1$1$0$0(Function1 $onAnimeClick, Anime $sequel) {
        void var1_1;
        $onAnimeClick.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PrecuelaSecuela$lambda$1$2$0(Function1 $onAnimeClick, Anime $prequel) {
        void var1_1;
        $onAnimeClick.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PrecuelaSecuela$lambda$1$3$0(Function1 $onAnimeClick, Anime $sequel) {
        void var1_1;
        $onAnimeClick.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PrecuelaSecuela$lambda$2(Anime $prequel, Anime $sequel, Function1 $onAnimeClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PrecuelaSecuelaKt.PrecuelaSecuela($prequel, (Anime)var1_1, (Function1<? super Anime, Unit>)var2_2, (Modifier)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit PreSecuelaItem_yrwZFoE$lambda$0$2$0(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PreSecuelaItem_yrwZFoE$lambda$0$3$0$0(long $color, DrawScope $this$drawBehind) {
        void var3_2;
        long l;
        void val1$iv$iv;
        void x$iv;
        void var2_1;
        long l2;
        long l3;
        float f;
        long l4;
        Intrinsics.checkNotNullParameter((Object)$this$drawBehind, (String)"$this$drawBehind");
        float borderSize = $this$drawBehind.toPx-0680j_4(Dp.constructor-impl((float)2.0f));
        long l5 = l4 = $this$drawBehind.getSize-NH-jbRc();
        int n = (int)l4;
        float val2$iv$iv22 = f = Float.intBitsToFloat(n);
        long v1$iv$iv22 = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv22);
        long l6 = Offset.constructor-impl((long)(v1$iv$iv22 << 32 | v2$iv$iv & 0xFFFFFFFFL));
        long l7 = l3 = $this$drawBehind.getSize-NH-jbRc();
        int v1$iv$iv22 = (int)(l3 >> 32);
        float f2 = Float.intBitsToFloat(v1$iv$iv22);
        long val2$iv$iv22 = l2 = var2_1.getSize-NH-jbRc();
        n = (int)l2;
        float y$iv = Float.intBitsToFloat(n);
        void var7_19 = x$iv;
        float val2$iv$iv = y$iv;
        long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
        v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
        DrawScope.drawLine-NGM6Ib0$default((DrawScope)$this$drawBehind, (long)l, (long)l6, (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)var3_2, (int)0, null, (float)0.0f, null, (int)0, (int)496, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PreSecuelaItem_yrwZFoE$lambda$1(Anime $anime, Function0 $onClick, Modifier $modifier, String $title, long $color, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PrecuelaSecuelaKt.PreSecuelaItem-yrwZFoE($anime, (Function0<Unit>)var1_1, (Modifier)var2_2, (String)var3_3, $color, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

