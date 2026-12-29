/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.AspectRatioKt
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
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
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.components.CardFocusKt;
import com.darkdeveloper.kawaiianimes.ui.components.CardTitleMarqueeKt;
import com.darkdeveloper.kawaiianimes.ui.components.CardTitleModifiers;
import com.darkdeveloper.kawaiianimes.ui.components.ImagePlaceholderKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aq\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2 \b\u0002\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005\u00a2\u0006\u0002\b\f\u00a2\u0006\u0002\b\rH\u0007b\u0002\b\fb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\u000e\u00a8\u0006\u0012"}, d2={"AnimeCard", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "aspectRatio", "", "badgeContent", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nAnimeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeCard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/AnimeCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,78:1\n1047#2,6:79\n87#3:85\n84#3,9:86\n94#3:158\n81#4,6:95\n88#4,6:110\n81#4,6:128\n88#4,6:143\n96#4:152\n96#4:157\n402#5,9:101\n411#5:116\n402#5,9:134\n411#5,3:149\n412#5,2:155\n70#6:117\n66#6,10:118\n77#6:153\n142#7:154\n*S KotlinDebug\n*F\n+ 1 AnimeCard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/AnimeCardKt\n*L\n49#1:79,6\n48#1:85\n48#1:86,9\n48#1:158\n48#1:95,6\n48#1:110,6\n51#1:128,6\n51#1:143,6\n51#1:152\n48#1:157\n48#1:101,9\n48#1:116\n51#1:134,9\n51#1:149,3\n48#1:155,2\n51#1:117\n51#1:118,10\n51#1:153\n64#1:154\n*E\n"})
public final class AnimeCardKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=-532879132, startOffset=1263, endOffset=2562)
    public static final void AnimeCard(Anime anime, Function1<? super Anime, Unit> onClick, Modifier modifier, float aspectRatio, Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> badgeContent, Composer $composer, int $changed, int n) {
        int $dirty;
        block40: {
            int n2;
            int n3;
            block39: {
                block38: {
                    block37: {
                        int n4;
                        int n5;
                        block36: {
                            block35: {
                                block34: {
                                    int n6;
                                    int n7;
                                    block33: {
                                        block32: {
                                            Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
                                            Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                                            $composer = $composer.startRestartGroup(-532879132);
                                            $dirty = $changed;
                                            if (($changed & 6) == 0) {
                                                $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
                                            }
                                            if (($changed & 0x30) == 0) {
                                                $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
                                            }
                                            if ((n & 4) == 0) break block32;
                                            n7 = $dirty;
                                            n6 = 384;
                                            break block33;
                                        }
                                        if (($changed & 0x180) != 0) break block34;
                                        n7 = $dirty;
                                        n6 = $composer.changed((Object)modifier) ? 256 : 128;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 8) == 0) break block35;
                                n5 = $dirty;
                                n4 = 3072;
                                break block36;
                            }
                            if (($changed & 0xC00) != 0) break block37;
                            n5 = $dirty;
                            n4 = $composer.changed(aspectRatio) ? 2048 : 1024;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x10) == 0) break block38;
                    n3 = $dirty;
                    n2 = 24576;
                    break block39;
                }
                if (($changed & 0x6000) != 0) break block40;
                n3 = $dirty;
                n2 = $composer.changedInstance(badgeContent) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            Function0 function0;
            Function0 value$iv;
            void $this$cache$iv;
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 8) != 0) {
                aspectRatio = 0.66f;
            }
            if ((n & 0x10) != 0) {
                badgeContent = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-532879132, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.AnimeCard (AnimeCard.kt:43)");
            }
            long titleSize = Dimens.INSTANCE.itemTitleSize-5XXgJZs($composer, 6);
            CardTitleModifiers titleModifiers = CardTitleMarqueeKt.rememberCardTitleModifiers($composer, 0);
            Object object = modifier.then(titleModifiers.getCard());
            boolean bl = false;
            Object v8 = null;
            Object v9 = null;
            Object v10 = null;
            Composer composer = $composer;
            boolean invalid$iv2 = ($dirty & 0x70) == 32 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)anime));
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                it$iv = object;
                Function0 invalid$iv2 = () -> AnimeCardKt.AnimeCard$lambda$0$0(onClick, anime);
                object = it$iv;
                bl = false;
                v8 = null;
                v9 = null;
                v10 = null;
                value$iv = invalid$iv2;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function0 = value$iv;
            } else {
                function0 = value$iv;
            }
            value$iv = function0;
            value$iv = ClickableKt.clickable-oSLSa3U$default((Modifier)object, (boolean)bl, v8, v9, v10, (Function0)value$iv, (int)15, null);
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            void $composer$iv3 = $composer3;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            localMap$iv$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)localMap$iv$iv, (boolean)false);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv22 = $composer$iv$iv$iv2;
            BoxScope $this$AnimeCard_u24lambda_u241_u240 = (BoxScope)BoxScopeInstance.INSTANCE;
            ImagePlaceholderKt.AnimeImage(anime.getPoster(), anime.getName(), AspectRatioKt.aspectRatio$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)ClipKt.clip((Modifier)CardFocusKt.cardFocusRing-ziNgDLE((Modifier)Modifier.Companion, Dimens.INSTANCE.getCornerRadiusMedium-D9Ej5fM(), (Composer)$composer2, 6), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dimens.INSTANCE.getCornerRadiusMedium-D9Ej5fM()))), (float)0.0f, (int)1, null), (float)aspectRatio, (boolean)false, (int)2, null), false, null, (Composer)$composer2, 0, 24);
            if (badgeContent == null) {
                $composer2.startReplaceGroup(2071481165);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1041556684);
                badgeContent.invoke((Object)$this$AnimeCard_u24lambda_u241_u240, (Object)$composer2, (Object)(6 | 0x70 & $dirty >> 9));
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer3, (int)6);
            String string2 = anime.getName();
            int n8 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer3, 6).getOnBackground-0d7_KjU();
            TextStyle textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer3, 6).getLabelLarge(), (long)0L, (long)titleSize, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
            Modifier modifier2 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null).then(titleModifiers.getTitle());
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier2, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)n8, (boolean)false, (int)1, (int)0, null, (TextStyle)textStyle, (Composer)$composer3, (int)0, (int)24960, (int)110584);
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
            Anime anime2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeCardKt.AnimeCard$lambda$2(anime2, (Function1)var1_1, (Modifier)var2_2, (float)var3_3, badgeContent, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeCard$lambda$0$0(Function1 $onClick, Anime $anime) {
        void var1_1;
        $onClick.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeCard$lambda$2(Anime $anime, Function1 $onClick, Modifier $modifier, float $aspectRatio, Function3 $badgeContent, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AnimeCardKt.AnimeCard($anime, (Function1<? super Anime, Unit>)var1_1, (Modifier)var2_2, (float)var3_3, (Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>)$badgeContent, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

