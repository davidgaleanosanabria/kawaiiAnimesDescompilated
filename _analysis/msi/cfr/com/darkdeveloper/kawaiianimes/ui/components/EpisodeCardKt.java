/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.AspectRatioKt
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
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
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeWithAnime;
import com.darkdeveloper.kawaiianimes.ui.components.CardFocusKt;
import com.darkdeveloper.kawaiianimes.ui.components.CardTitleMarqueeKt;
import com.darkdeveloper.kawaiianimes.ui.components.CardTitleModifiers;
import com.darkdeveloper.kawaiianimes.ui.components.ImagePlaceholderKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u00a2\u0006\u0002\u0010\b\u00a8\u0006\r"}, d2={"EpisodeCard", "", "episode", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeWithAnime;", "onClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeWithAnime;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nEpisodeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeCard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/EpisodeCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,113:1\n1047#2,6:114\n70#3:120\n67#3,9:121\n77#3:199\n81#4,6:130\n88#4,6:145\n81#4,6:170\n88#4,6:185\n96#4:194\n96#4:198\n402#5,9:136\n411#5:151\n402#5,9:176\n411#5,3:191\n412#5,2:196\n142#6:152\n142#6,7:153\n99#7:160\n96#7,9:161\n106#7:195\n*S KotlinDebug\n*F\n+ 1 EpisodeCard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/EpisodeCardKt\n*L\n53#1:114,6\n47#1:120\n47#1:121,9\n47#1:199\n47#1:130,6\n47#1:145,6\n83#1:170,6\n83#1:185,6\n83#1:194\n47#1:198\n47#1:136,9\n47#1:151\n83#1:176,9\n83#1:191,3\n47#1:196,2\n87#1:152\n90#1:153,7\n83#1:160\n83#1:161,9\n83#1:195\n*E\n"})
public final class EpisodeCardKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=893858641, startOffset=1469, endOffset=4152)
    public static final void EpisodeCard(EpisodeWithAnime episode, Function1<? super EpisodeWithAnime, Unit> onClick, Modifier modifier, Composer $composer, int $changed, int n) {
        void var3_3;
        int $dirty;
        block23: {
            int n2;
            int n3;
            block22: {
                block21: {
                    Intrinsics.checkNotNullParameter((Object)episode, (String)"episode");
                    Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                    $composer = $composer.startRestartGroup(893858641);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)episode) : $composer.changedInstance((Object)episode)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
                    }
                    if ((n & 4) == 0) break block21;
                    n3 = $dirty;
                    n2 = 384;
                    break block22;
                }
                if (($changed & 0x180) != 0) break block23;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            void verticalAlignment$iv;
            Arrangement.Horizontal $composer2;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            Object object;
            Alignment $this$cache$iv;
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)893858641, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.EpisodeCard (EpisodeCard.kt:41)");
            }
            long titleSize = Dimens.INSTANCE.itemTitleSize-5XXgJZs($composer, 6);
            long labelSize = Dimens.INSTANCE.itemLabelSize-5XXgJZs($composer, 6);
            CardTitleModifiers titleModifiers = CardTitleMarqueeKt.rememberCardTitleModifiers($composer, 0);
            Modifier modifier2 = AspectRatioKt.aspectRatio$default((Modifier)ClipKt.clip((Modifier)CardFocusKt.cardFocusRing-ziNgDLE(modifier, Dimens.INSTANCE.getCornerRadiusMedium-D9Ej5fM(), $composer, 0xE & $dirty >> 6), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dimens.INSTANCE.getCornerRadiusMedium-D9Ej5fM()))), (float)1.6f, (boolean)false, (int)2, null).then(titleModifiers.getCard());
            boolean bl = false;
            Object v4 = null;
            Object v5 = null;
            Object v6 = null;
            Composer composer = $composer;
            boolean invalid$iv2 = ($dirty & 0x70) == 32 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)episode));
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                Modifier invalid$iv2 = modifier2;
                it$iv = () -> EpisodeCardKt.EpisodeCard$lambda$0$0(onClick, episode);
                modifier2 = invalid$iv2;
                bl = false;
                v4 = null;
                v5 = null;
                v6 = null;
                Object value$iv = it$iv;
                $this$cache$iv.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function0 value$iv = (Function0)object;
            value$iv = ClickableKt.clickable-oSLSa3U$default((Modifier)modifier2, (boolean)bl, v4, v5, v6, (Function0)value$iv, (int)15, null);
            Composer $composer$iv = $composer;
            $this$cache$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            Modifier localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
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
            Object $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope $this$EpisodeCard_u24lambda_u241 = (BoxScope)BoxScopeInstance.INSTANCE;
            Alignment.Vertical vertical = episode.getAnimeBanner();
            if (vertical == null) {
                vertical = episode.getAnimePoster();
            }
            Alignment.Vertical compositeKeyHash$iv$iv22 = vertical;
            Modifier modifier3 = new Object[2];
            localMap$iv$iv = modifier3;
            modifier3[0] = episode.getAnimeName();
            localMap$iv$iv[1] = episode.getEpisode().getNumber();
            $this$Layout_u24lambda_u240$iv$iv = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getCd_anime_episode(Res.string.INSTANCE), (Object[])localMap$iv$iv, (Composer)$composer2, (int)0);
            localMap$iv$iv = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            ImagePlaceholderKt.AnimeImage((String)compositeKeyHash$iv$iv22, (String)$this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, false, null, (Composer)$composer2, 3456, 16);
            Alignment.Vertical vertical2 = new Color[2];
            compositeKeyHash$iv$iv22 = vertical2;
            vertical2[0] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            compositeKeyHash$iv$iv22[1] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])compositeKeyHash$iv$iv22), (float)80.0f, (float)0.0f, (int)0, (int)12, null), null, (float)0.0f, (int)6, null), (Composer)$composer2, (int)6);
            compositeKeyHash$iv$iv22 = Alignment.Companion.getCenterVertically();
            localMap$iv$iv = $this$EpisodeCard_u24lambda_u241.align(PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)5.0f), (float)Dp.constructor-impl((float)10.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)15))), (long)Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getBackground-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)7.0f), (float)Dp.constructor-impl((float)3.5f)), Alignment.Companion.getBottomCenter());
            $this$EpisodeCard_u24lambda_u241 = compositeKeyHash$iv$iv22;
            void $composer$iv3 = $composer2;
            $composer2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)$composer2, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)48);
            verticalAlignment$iv = modifier$iv;
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv2 = $composer$iv$iv$iv2;
            RowScope $this$EpisodeCard_u24lambda_u241_u240 = (RowScope)RowScopeInstance.INSTANCE;
            Object object2 = episode.getAnimeName();
            int n4 = TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnBackground-0d7_KjU();
            TextStyle textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getLabelLarge(), (long)0L, (long)titleSize, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
            Modifier modifier4 = $this$EpisodeCard_u24lambda_u241_u240.weight(SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), 1.0f, true).then(titleModifiers.getTitle());
            TextKt.Text-Nvy7gAk((String)object2, (Modifier)modifier4, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)n4, (boolean)false, (int)1, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)0, (int)28032, (int)102392);
            object2 = "Ep." + episode.getEpisode().getNumber();
            TextStyle textStyle2 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getLabelLarge(), (long)0L, (long)labelSize, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
            l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnBackground-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)object2, null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle2, (Composer)$composer2, (int)0, (int)0, (int)131066);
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
            EpisodeWithAnime episodeWithAnime;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> EpisodeCardKt.EpisodeCard$lambda$2(episodeWithAnime, (Function1)var1_1, (Modifier)var2_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EpisodeCard$lambda$0$0(Function1 $onClick, EpisodeWithAnime $episode) {
        void var1_1;
        $onClick.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EpisodeCard$lambda$2(EpisodeWithAnime $episode, Function1 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        EpisodeCardKt.EpisodeCard($episode, (Function1<? super EpisodeWithAnime, Unit>)var1_1, (Modifier)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)), $$default);
        return Unit.INSTANCE;
    }
}

