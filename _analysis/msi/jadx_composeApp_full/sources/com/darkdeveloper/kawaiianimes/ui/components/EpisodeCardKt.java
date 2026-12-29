package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeWithAnime;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: EpisodeCard.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/EpisodeCardKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\b¨\u0006\r"}, d2 = {"EpisodeCard", "", "episode", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeWithAnime;", "onClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeWithAnime;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nEpisodeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeCard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/EpisodeCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,113:1\n1047#2,6:114\n70#3:120\n67#3,9:121\n77#3:199\n81#4,6:130\n88#4,6:145\n81#4,6:170\n88#4,6:185\n96#4:194\n96#4:198\n402#5,9:136\n411#5:151\n402#5,9:176\n411#5,3:191\n412#5,2:196\n142#6:152\n142#6,7:153\n99#7:160\n96#7,9:161\n106#7:195\n*S KotlinDebug\n*F\n+ 1 EpisodeCard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/EpisodeCardKt\n*L\n53#1:114,6\n47#1:120\n47#1:121,9\n47#1:199\n47#1:130,6\n47#1:145,6\n83#1:170,6\n83#1:185,6\n83#1:194\n47#1:198\n47#1:136,9\n47#1:151\n83#1:176,9\n83#1:191,3\n47#1:196,2\n87#1:152\n90#1:153,7\n83#1:160\n83#1:161,9\n83#1:195\n*E\n"})
public final class EpisodeCardKt {
    private static final Unit EpisodeCard$lambda$2(EpisodeWithAnime $episode, Function1 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        EpisodeCard($episode, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x0135  */
    /* JADX WARN: Code duplicated, block: B:44:0x0139  */
    /* JADX WARN: Code duplicated, block: B:51:0x0155  */
    /* JADX WARN: Code duplicated, block: B:58:0x017a  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:65:0x0213  */
    /* JADX WARN: Code duplicated, block: B:66:0x021f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0287  */
    /* JADX WARN: Code duplicated, block: B:72:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:75:0x0405  */
    /* JADX WARN: Code duplicated, block: B:76:0x0411  */
    /* JADX WARN: Code duplicated, block: B:80:0x057e  */
    /* JADX WARN: Code duplicated, block: B:83:0x058e  */
    /* JADX WARN: Code duplicated, block: B:86:0x05a1 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 893858641, startOffset = 1469, endOffset = 4152)
    @Composable
    public static final void EpisodeCard(EpisodeWithAnime episode, Function1<? super EpisodeWithAnime, Unit> function1, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifierThen;
        boolean z2;
        String str;
        Role role;
        MutableInteractionSource mutableInteractionSource;
        boolean z3;
        boolean z4;
        boolean invalid$iv;
        Object obj;
        Function0 factory$iv$iv$iv;
        String animeBanner;
        Function0 factory$iv$iv$iv2;
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(function1, "onClick");
        Composer $composer2 = $composer.startRestartGroup(893858641);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(episode) : $composer2.changedInstance(episode) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(893858641, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.EpisodeCard (EpisodeCard.kt:41)");
                }
                long titleSize = Dimens.INSTANCE.m1857itemTitleSize5XXgJZs($composer2, 6);
                long labelSize = Dimens.INSTANCE.m1858itemLabelSize5XXgJZs($composer2, 6);
                CardTitleModifiers titleModifiers = CardTitleMarqueeKt.rememberCardTitleModifiers($composer2, 0);
                Dimens dimens = Dimens.INSTANCE;
                Modifier modifierM945cardFocusRingziNgDLE = CardFocusKt.m945cardFocusRingziNgDLE(modifier, Dimens.m1839getCornerRadiusMediumD9Ej5fM(), $composer2, 14 & ($dirty >> 6));
                Dimens dimens2 = Dimens.INSTANCE;
                modifierThen = AspectRatioKt.aspectRatio$default(ClipKt.clip(modifierM945cardFocusRingziNgDLE, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dimens.m1839getCornerRadiusMediumD9Ej5fM())), 1.6f, false, 2, (Object) null).then(titleModifiers.getCard());
                z2 = false;
                str = null;
                role = null;
                mutableInteractionSource = null;
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(episode))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv = z3 | z4;
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object it$iv2 = () -> {
                        return EpisodeCard$lambda$0$0(r0, r1);
                    };
                    modifierThen = modifierThen;
                    z2 = false;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(it$iv2);
                    obj = it$iv2;
                } else {
                    obj = it$iv;
                }
                Modifier modifier$iv = ClickableKt.clickable-oSLSa3U$default(modifierThen, z2, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null);
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$EpisodeCard_u24lambda_u241 = BoxScopeInstance.INSTANCE;
                animeBanner = episode.getAnimeBanner();
                if (animeBanner == null) {
                    animeBanner = episode.getAnimePoster();
                }
                ImagePlaceholderKt.AnimeImage(animeBanner, StringResourcesKt.stringResource(String0_commonMainKt.getCd_anime_episode(Res.string.INSTANCE), new Object[]{episode.getAnimeName(), Integer.valueOf(episode.getEpisode().getNumber())}, $composer2, 0), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), false, null, $composer2, 3456, 16);
                BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), 80.0f, 0.0f, 0, 12, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv2 = $this$EpisodeCard_u24lambda_u241.align(PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(5.0f), Dp.constructor-impl(10.0f)), RoundedCornerShapeKt.RoundedCornerShape(15)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(7.0f), Dp.constructor-impl(3.5f)), Alignment.Companion.getBottomCenter());
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$EpisodeCard_u24lambda_u241_u240 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(episode.getAnimeName(), $this$EpisodeCard_u24lambda_u241_u240.weight(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 1.0f, true).then(titleModifiers.getTitle()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, titleSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 28032, 102392);
                TextKt.Text-Nvy7gAk("Ep." + episode.getEpisode().getNumber(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, labelSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 0, 131066);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return EpisodeCard$lambda$2(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(893858641, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.EpisodeCard (EpisodeCard.kt:41)");
            }
            long titleSize2 = Dimens.INSTANCE.m1857itemTitleSize5XXgJZs($composer2, 6);
            long labelSize2 = Dimens.INSTANCE.m1858itemLabelSize5XXgJZs($composer2, 6);
            CardTitleModifiers titleModifiers2 = CardTitleMarqueeKt.rememberCardTitleModifiers($composer2, 0);
            Dimens dimens3 = Dimens.INSTANCE;
            Modifier modifierM945cardFocusRingziNgDLE2 = CardFocusKt.m945cardFocusRingziNgDLE(modifier, Dimens.m1839getCornerRadiusMediumD9Ej5fM(), $composer2, 14 & ($dirty >> 6));
            Dimens dimens4 = Dimens.INSTANCE;
            modifierThen = AspectRatioKt.aspectRatio$default(ClipKt.clip(modifierM945cardFocusRingziNgDLE2, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dimens.m1839getCornerRadiusMediumD9Ej5fM())), 1.6f, false, 2, (Object) null).then(titleModifiers2.getCard());
            z2 = false;
            str = null;
            role = null;
            mutableInteractionSource = null;
            if (($dirty & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (($dirty & 14) != 4) {
                z4 = true;
            } else {
                z4 = true;
            }
            invalid$iv = z3 | z4;
            Object it$iv3 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object it$iv4 = () -> {
                    return EpisodeCard$lambda$0$0(r0, r1);
                };
                modifierThen = modifierThen;
                z2 = false;
                str = null;
                role = null;
                mutableInteractionSource = null;
                $composer2.updateRememberedValue(it$iv4);
                obj = it$iv4;
            } else {
                Object it$iv5 = () -> {
                    return EpisodeCard$lambda$0$0(r0, r1);
                };
                modifierThen = modifierThen;
                z2 = false;
                str = null;
                role = null;
                mutableInteractionSource = null;
                $composer2.updateRememberedValue(it$iv5);
                obj = it$iv5;
            }
            Modifier modifier$iv3 = ClickableKt.clickable-oSLSa3U$default(modifierThen, z2, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null);
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            BoxScope $this$EpisodeCard_u24lambda_u242 = BoxScopeInstance.INSTANCE;
            animeBanner = episode.getAnimeBanner();
            if (animeBanner == null) {
                animeBanner = episode.getAnimePoster();
            }
            ImagePlaceholderKt.AnimeImage(animeBanner, StringResourcesKt.stringResource(String0_commonMainKt.getCd_anime_episode(Res.string.INSTANCE), new Object[]{episode.getAnimeName(), Integer.valueOf(episode.getEpisode().getNumber())}, $composer2, 0), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), false, null, $composer2, 3456, 16);
            BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), 80.0f, 0.0f, 0, 12, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv4 = $this$EpisodeCard_u24lambda_u242.align(PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(5.0f), Dp.constructor-impl(10.0f)), RoundedCornerShapeKt.RoundedCornerShape(15)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(7.0f), Dp.constructor-impl(3.5f)), Alignment.Companion.getBottomCenter());
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer2, 48);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$EpisodeCard_u24lambda_u241_u241 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(episode.getAnimeName(), $this$EpisodeCard_u24lambda_u241_u241.weight(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 1.0f, true).then(titleModifiers2.getTitle()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, titleSize2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 28032, 102392);
            TextKt.Text-Nvy7gAk("Ep." + episode.getEpisode().getNumber(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, labelSize2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 0, 131066);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return EpisodeCard$lambda$2(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final Unit EpisodeCard$lambda$0$0(Function1 $onClick, EpisodeWithAnime $episode) {
        $onClick.invoke($episode);
        return Unit.INSTANCE;
    }
}
