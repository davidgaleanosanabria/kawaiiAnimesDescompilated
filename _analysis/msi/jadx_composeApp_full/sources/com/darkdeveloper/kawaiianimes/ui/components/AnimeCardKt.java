package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.graphics.Shadow;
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
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimeCard.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/AnimeCardKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aq\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2 \b\u0002\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\f¢\u0006\u0002\b\rH\u0007b\u0002\b\fb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\u000e¨\u0006\u0012"}, d2 = {"AnimeCard", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "aspectRatio", "", "badgeContent", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nAnimeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeCard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/AnimeCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,78:1\n1047#2,6:79\n87#3:85\n84#3,9:86\n94#3:158\n81#4,6:95\n88#4,6:110\n81#4,6:128\n88#4,6:143\n96#4:152\n96#4:157\n402#5,9:101\n411#5:116\n402#5,9:134\n411#5,3:149\n412#5,2:155\n70#6:117\n66#6,10:118\n77#6:153\n142#7:154\n*S KotlinDebug\n*F\n+ 1 AnimeCard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/AnimeCardKt\n*L\n49#1:79,6\n48#1:85\n48#1:86,9\n48#1:158\n48#1:95,6\n48#1:110,6\n51#1:128,6\n51#1:143,6\n51#1:152\n48#1:157\n48#1:101,9\n48#1:116\n51#1:134,9\n51#1:149,3\n48#1:155,2\n51#1:117\n51#1:118,10\n51#1:153\n64#1:154\n*E\n"})
public final class AnimeCardKt {
    private static final Unit AnimeCard$lambda$2(Anime $anime, Function1 $onClick, Modifier $modifier, float $aspectRatio, Function3 $badgeContent, int $$changed, int $$default, Composer $composer, int $force) {
        AnimeCard($anime, $onClick, $modifier, $aspectRatio, $badgeContent, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:103:0x0410  */
    /* JADX WARN: Code duplicated, block: B:107:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:110:0x0501  */
    /* JADX WARN: Code duplicated, block: B:113:0x0517 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0112  */
    /* JADX WARN: Code duplicated, block: B:55:0x011f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0126  */
    /* JADX WARN: Code duplicated, block: B:60:0x0135  */
    /* JADX WARN: Code duplicated, block: B:63:0x0140  */
    /* JADX WARN: Code duplicated, block: B:66:0x0149  */
    /* JADX WARN: Code duplicated, block: B:69:0x0184  */
    /* JADX WARN: Code duplicated, block: B:70:0x0188  */
    /* JADX WARN: Code duplicated, block: B:73:0x0192  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:88:0x025d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0271  */
    /* JADX WARN: Code duplicated, block: B:92:0x027d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0336  */
    /* JADX WARN: Code duplicated, block: B:98:0x034a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0356  */
    @FunctionKeyMeta(key = -532879132, startOffset = 1263, endOffset = 2562)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void AnimeCard(Anime anime, Function1<? super Anime, Unit> function1, Modifier modifier, float aspectRatio, Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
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
        Function0 factory$iv$iv$iv2;
        BoxScope $this$AnimeCard_u24lambda_u241_u240;
        Intrinsics.checkNotNullParameter(anime, "anime");
        Intrinsics.checkNotNullParameter(function1, "onClick");
        Composer $composer2 = $composer.startRestartGroup(-532879132);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(anime) : $composer2.changedInstance(anime) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(aspectRatio)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                }
                if ((i & 16) != 0) {
                    if (($changed & 24576) == 0) {
                        i6 = $dirty;
                        if ($composer2.changedInstance(function3)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                    }
                    if (($dirty & 9363) != 9362) {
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
                        if ((i & 8) != 0) {
                            aspectRatio = 0.66f;
                        }
                        if ((i & 16) != 0) {
                            function3 = null;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-532879132, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeCard (AnimeCard.kt:43)");
                        }
                        long titleSize = Dimens.INSTANCE.m1857itemTitleSize5XXgJZs($composer2, 6);
                        CardTitleModifiers titleModifiers = CardTitleMarqueeKt.rememberCardTitleModifiers($composer2, 0);
                        modifierThen = modifier.then(titleModifiers.getCard());
                        z2 = false;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        if (($dirty & 112) == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(anime))) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv = z3 | z4;
                        Object it$iv = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = () -> {
                                return AnimeCard$lambda$0$0(r0, r1);
                            };
                            modifierThen = modifierThen;
                            z2 = false;
                            str = null;
                            role = null;
                            mutableInteractionSource = null;
                            $composer2.updateRememberedValue(value$iv);
                            obj = value$iv;
                        } else {
                            obj = it$iv;
                        }
                        Modifier modifier$iv = ClickableKt.clickable-oSLSa3U$default(modifierThen, z2, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null);
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        Modifier modifier$iv2 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                        $this$AnimeCard_u24lambda_u241_u240 = BoxScopeInstance.INSTANCE;
                        String poster = anime.getPoster();
                        String name = anime.getName();
                        Modifier modifier2 = Modifier.Companion;
                        Dimens dimens = Dimens.INSTANCE;
                        Modifier modifierM945cardFocusRingziNgDLE = CardFocusKt.m945cardFocusRingziNgDLE(modifier2, Dimens.m1839getCornerRadiusMediumD9Ej5fM(), $composer2, 6);
                        Dimens dimens2 = Dimens.INSTANCE;
                        ImagePlaceholderKt.AnimeImage(poster, name, AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(ClipKt.clip(modifierM945cardFocusRingziNgDLE, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dimens.m1839getCornerRadiusMediumD9Ej5fM())), 0.0f, 1, (Object) null), aspectRatio, false, 2, (Object) null), false, null, $composer2, 0, 24);
                        if (function3 == null) {
                            $composer2.startReplaceGroup(2071481165);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-1041556684);
                            function3.invoke($this$AnimeCard_u24lambda_u241_u240, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 9))));
                            $composer2.endReplaceGroup();
                            Unit unit = Unit.INSTANCE;
                        }
                        $composer2.endNode();
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                        TextKt.Text-Nvy7gAk(anime.getName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null).then(titleModifiers.getTitle()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, titleSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 24960, 110584);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier3 = modifier;
                        float f = aspectRatio;
                        Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                        scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                            return AnimeCard$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 24576;
                $dirty = i6 | i7;
                if (($dirty & 9363) != 9362) {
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
                    if ((i & 8) != 0) {
                        aspectRatio = 0.66f;
                    }
                    if ((i & 16) != 0) {
                        function3 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-532879132, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeCard (AnimeCard.kt:43)");
                    }
                    long titleSize2 = Dimens.INSTANCE.m1857itemTitleSize5XXgJZs($composer2, 6);
                    CardTitleModifiers titleModifiers2 = CardTitleMarqueeKt.rememberCardTitleModifiers($composer2, 0);
                    modifierThen = modifier.then(titleModifiers2.getCard());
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
                    Object it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv2 = () -> {
                            return AnimeCard$lambda$0$0(r0, r1);
                        };
                        modifierThen = modifierThen;
                        z2 = false;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        $composer2.updateRememberedValue(value$iv2);
                        obj = value$iv2;
                    } else {
                        Object value$iv3 = () -> {
                            return AnimeCard$lambda$0$0(r0, r1);
                        };
                        modifierThen = modifierThen;
                        z2 = false;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        $composer2.updateRememberedValue(value$iv3);
                        obj = value$iv3;
                    }
                    Modifier modifier$iv3 = ClickableKt.clickable-oSLSa3U$default(modifierThen, z2, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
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
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    Modifier modifier$iv4 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                    $this$AnimeCard_u24lambda_u241_u240 = BoxScopeInstance.INSTANCE;
                    String poster2 = anime.getPoster();
                    String name2 = anime.getName();
                    Modifier modifier4 = Modifier.Companion;
                    Dimens dimens3 = Dimens.INSTANCE;
                    Modifier modifierM945cardFocusRingziNgDLE2 = CardFocusKt.m945cardFocusRingziNgDLE(modifier4, Dimens.m1839getCornerRadiusMediumD9Ej5fM(), $composer2, 6);
                    Dimens dimens4 = Dimens.INSTANCE;
                    ImagePlaceholderKt.AnimeImage(poster2, name2, AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(ClipKt.clip(modifierM945cardFocusRingziNgDLE2, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dimens.m1839getCornerRadiusMediumD9Ej5fM())), 0.0f, 1, (Object) null), aspectRatio, false, 2, (Object) null), false, null, $composer2, 0, 24);
                    if (function3 == null) {
                        $composer2.startReplaceGroup(2071481165);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1041556684);
                        function3.invoke($this$AnimeCard_u24lambda_u241_u240, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 9))));
                        $composer2.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    $composer2.endNode();
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk(anime.getName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null).then(titleModifiers2.getTitle()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, titleSize2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 24960, 110584);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier5 = modifier;
                    float f2 = aspectRatio;
                    Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return AnimeCard$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i4 = $dirty;
            i5 = 3072;
            $dirty = i4 | i5;
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                }
                if (($dirty & 9363) != 9362) {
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
                    if ((i & 8) != 0) {
                        aspectRatio = 0.66f;
                    }
                    if ((i & 16) != 0) {
                        function3 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-532879132, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeCard (AnimeCard.kt:43)");
                    }
                    long titleSize3 = Dimens.INSTANCE.m1857itemTitleSize5XXgJZs($composer2, 6);
                    CardTitleModifiers titleModifiers3 = CardTitleMarqueeKt.rememberCardTitleModifiers($composer2, 0);
                    modifierThen = modifier.then(titleModifiers3.getCard());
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
                        Object value$iv4 = () -> {
                            return AnimeCard$lambda$0$0(r0, r1);
                        };
                        modifierThen = modifierThen;
                        z2 = false;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        $composer2.updateRememberedValue(value$iv4);
                        obj = value$iv4;
                    } else {
                        Object value$iv5 = () -> {
                            return AnimeCard$lambda$0$0(r0, r1);
                        };
                        modifierThen = modifierThen;
                        z2 = false;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        $composer2.updateRememberedValue(value$iv5);
                        obj = value$iv5;
                    }
                    Modifier modifier$iv5 = ClickableKt.clickable-oSLSa3U$default(modifierThen, z2, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 0);
                    int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                    Modifier modifier$iv6 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    $this$AnimeCard_u24lambda_u241_u240 = BoxScopeInstance.INSTANCE;
                    String poster3 = anime.getPoster();
                    String name3 = anime.getName();
                    Modifier modifier6 = Modifier.Companion;
                    Dimens dimens5 = Dimens.INSTANCE;
                    Modifier modifierM945cardFocusRingziNgDLE3 = CardFocusKt.m945cardFocusRingziNgDLE(modifier6, Dimens.m1839getCornerRadiusMediumD9Ej5fM(), $composer2, 6);
                    Dimens dimens6 = Dimens.INSTANCE;
                    ImagePlaceholderKt.AnimeImage(poster3, name3, AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(ClipKt.clip(modifierM945cardFocusRingziNgDLE3, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dimens.m1839getCornerRadiusMediumD9Ej5fM())), 0.0f, 1, (Object) null), aspectRatio, false, 2, (Object) null), false, null, $composer2, 0, 24);
                    if (function3 == null) {
                        $composer2.startReplaceGroup(2071481165);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1041556684);
                        function3.invoke($this$AnimeCard_u24lambda_u241_u240, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 9))));
                        $composer2.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                    }
                    $composer2.endNode();
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk(anime.getName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null).then(titleModifiers3.getTitle()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, titleSize3, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 24960, 110584);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier7 = modifier;
                    float f3 = aspectRatio;
                    Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function6 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return AnimeCard$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i6 = $dirty;
            i7 = 24576;
            $dirty = i6 | i7;
            if (($dirty & 9363) != 9362) {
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
                if ((i & 8) != 0) {
                    aspectRatio = 0.66f;
                }
                if ((i & 16) != 0) {
                    function3 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-532879132, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeCard (AnimeCard.kt:43)");
                }
                long titleSize4 = Dimens.INSTANCE.m1857itemTitleSize5XXgJZs($composer2, 6);
                CardTitleModifiers titleModifiers4 = CardTitleMarqueeKt.rememberCardTitleModifiers($composer2, 0);
                modifierThen = modifier.then(titleModifiers4.getCard());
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
                Object it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv6 = () -> {
                        return AnimeCard$lambda$0$0(r0, r1);
                    };
                    modifierThen = modifierThen;
                    z2 = false;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv6);
                    obj = value$iv6;
                } else {
                    Object value$iv7 = () -> {
                        return AnimeCard$lambda$0$0(r0, r1);
                    };
                    modifierThen = modifierThen;
                    z2 = false;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv7);
                    obj = value$iv7;
                }
                Modifier modifier$iv7 = ClickableKt.clickable-oSLSa3U$default(modifierThen, z2, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null);
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 0);
                int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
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
                Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                Modifier modifier$iv8 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
                Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                $this$AnimeCard_u24lambda_u241_u240 = BoxScopeInstance.INSTANCE;
                String poster4 = anime.getPoster();
                String name4 = anime.getName();
                Modifier modifier8 = Modifier.Companion;
                Dimens dimens7 = Dimens.INSTANCE;
                Modifier modifierM945cardFocusRingziNgDLE4 = CardFocusKt.m945cardFocusRingziNgDLE(modifier8, Dimens.m1839getCornerRadiusMediumD9Ej5fM(), $composer2, 6);
                Dimens dimens8 = Dimens.INSTANCE;
                ImagePlaceholderKt.AnimeImage(poster4, name4, AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(ClipKt.clip(modifierM945cardFocusRingziNgDLE4, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dimens.m1839getCornerRadiusMediumD9Ej5fM())), 0.0f, 1, (Object) null), aspectRatio, false, 2, (Object) null), false, null, $composer2, 0, 24);
                if (function3 == null) {
                    $composer2.startReplaceGroup(2071481165);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1041556684);
                    function3.invoke($this$AnimeCard_u24lambda_u241_u240, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 9))));
                    $composer2.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                }
                $composer2.endNode();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(anime.getName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null).then(titleModifiers4.getTitle()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, titleSize4, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 24960, 110584);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier9 = modifier;
                float f4 = aspectRatio;
                Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function7 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return AnimeCard$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if ((i & 8) != 0) {
            if (($changed & 3072) == 0) {
                i4 = $dirty;
                if ($composer2.changed(aspectRatio)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                }
                if (($dirty & 9363) != 9362) {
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
                    if ((i & 8) != 0) {
                        aspectRatio = 0.66f;
                    }
                    if ((i & 16) != 0) {
                        function3 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-532879132, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeCard (AnimeCard.kt:43)");
                    }
                    long titleSize5 = Dimens.INSTANCE.m1857itemTitleSize5XXgJZs($composer2, 6);
                    CardTitleModifiers titleModifiers5 = CardTitleMarqueeKt.rememberCardTitleModifiers($composer2, 0);
                    modifierThen = modifier.then(titleModifiers5.getCard());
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
                    Object it$iv5 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv8 = () -> {
                            return AnimeCard$lambda$0$0(r0, r1);
                        };
                        modifierThen = modifierThen;
                        z2 = false;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        $composer2.updateRememberedValue(value$iv8);
                        obj = value$iv8;
                    } else {
                        Object value$iv9 = () -> {
                            return AnimeCard$lambda$0$0(r0, r1);
                        };
                        modifierThen = modifierThen;
                        z2 = false;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        $composer2.updateRememberedValue(value$iv9);
                        obj = value$iv9;
                    }
                    Modifier modifier$iv9 = ClickableKt.clickable-oSLSa3U$default(modifierThen, z2, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, 0);
                    int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                    Modifier modifier$iv10 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                    $this$AnimeCard_u24lambda_u241_u240 = BoxScopeInstance.INSTANCE;
                    String poster5 = anime.getPoster();
                    String name5 = anime.getName();
                    Modifier modifier10 = Modifier.Companion;
                    Dimens dimens9 = Dimens.INSTANCE;
                    Modifier modifierM945cardFocusRingziNgDLE5 = CardFocusKt.m945cardFocusRingziNgDLE(modifier10, Dimens.m1839getCornerRadiusMediumD9Ej5fM(), $composer2, 6);
                    Dimens dimens10 = Dimens.INSTANCE;
                    ImagePlaceholderKt.AnimeImage(poster5, name5, AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(ClipKt.clip(modifierM945cardFocusRingziNgDLE5, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dimens.m1839getCornerRadiusMediumD9Ej5fM())), 0.0f, 1, (Object) null), aspectRatio, false, 2, (Object) null), false, null, $composer2, 0, 24);
                    if (function3 == null) {
                        $composer2.startReplaceGroup(2071481165);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1041556684);
                        function3.invoke($this$AnimeCard_u24lambda_u241_u240, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 9))));
                        $composer2.endReplaceGroup();
                        Unit unit5 = Unit.INSTANCE;
                    }
                    $composer2.endNode();
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk(anime.getName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null).then(titleModifiers5.getTitle()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, titleSize5, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 24960, 110584);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier11 = modifier;
                    float f5 = aspectRatio;
                    Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function8 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return AnimeCard$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i6 = $dirty;
            i7 = 24576;
            $dirty = i6 | i7;
            if (($dirty & 9363) != 9362) {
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
                if ((i & 8) != 0) {
                    aspectRatio = 0.66f;
                }
                if ((i & 16) != 0) {
                    function3 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-532879132, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeCard (AnimeCard.kt:43)");
                }
                long titleSize6 = Dimens.INSTANCE.m1857itemTitleSize5XXgJZs($composer2, 6);
                CardTitleModifiers titleModifiers6 = CardTitleMarqueeKt.rememberCardTitleModifiers($composer2, 0);
                modifierThen = modifier.then(titleModifiers6.getCard());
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
                Object it$iv6 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv10 = () -> {
                        return AnimeCard$lambda$0$0(r0, r1);
                    };
                    modifierThen = modifierThen;
                    z2 = false;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv10);
                    obj = value$iv10;
                } else {
                    Object value$iv11 = () -> {
                        return AnimeCard$lambda$0$0(r0, r1);
                    };
                    modifierThen = modifierThen;
                    z2 = false;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv11);
                    obj = value$iv11;
                }
                Modifier modifier$iv11 = ClickableKt.clickable-oSLSa3U$default(modifierThen, z2, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null);
                Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer2, 0);
                int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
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
                Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                Modifier modifier$iv12 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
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
                Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                $this$AnimeCard_u24lambda_u241_u240 = BoxScopeInstance.INSTANCE;
                String poster6 = anime.getPoster();
                String name6 = anime.getName();
                Modifier modifier12 = Modifier.Companion;
                Dimens dimens11 = Dimens.INSTANCE;
                Modifier modifierM945cardFocusRingziNgDLE6 = CardFocusKt.m945cardFocusRingziNgDLE(modifier12, Dimens.m1839getCornerRadiusMediumD9Ej5fM(), $composer2, 6);
                Dimens dimens12 = Dimens.INSTANCE;
                ImagePlaceholderKt.AnimeImage(poster6, name6, AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(ClipKt.clip(modifierM945cardFocusRingziNgDLE6, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dimens.m1839getCornerRadiusMediumD9Ej5fM())), 0.0f, 1, (Object) null), aspectRatio, false, 2, (Object) null), false, null, $composer2, 0, 24);
                if (function3 == null) {
                    $composer2.startReplaceGroup(2071481165);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1041556684);
                    function3.invoke($this$AnimeCard_u24lambda_u241_u240, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 9))));
                    $composer2.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                }
                $composer2.endNode();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(anime.getName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null).then(titleModifiers6.getTitle()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, titleSize6, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 24960, 110584);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier13 = modifier;
                float f6 = aspectRatio;
                Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function9 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return AnimeCard$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i4 = $dirty;
        i5 = 3072;
        $dirty = i4 | i5;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i6 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
            }
            if (($dirty & 9363) != 9362) {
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
                if ((i & 8) != 0) {
                    aspectRatio = 0.66f;
                }
                if ((i & 16) != 0) {
                    function3 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-532879132, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeCard (AnimeCard.kt:43)");
                }
                long titleSize7 = Dimens.INSTANCE.m1857itemTitleSize5XXgJZs($composer2, 6);
                CardTitleModifiers titleModifiers7 = CardTitleMarqueeKt.rememberCardTitleModifiers($composer2, 0);
                modifierThen = modifier.then(titleModifiers7.getCard());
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
                Object it$iv7 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv12 = () -> {
                        return AnimeCard$lambda$0$0(r0, r1);
                    };
                    modifierThen = modifierThen;
                    z2 = false;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv12);
                    obj = value$iv12;
                } else {
                    Object value$iv13 = () -> {
                        return AnimeCard$lambda$0$0(r0, r1);
                    };
                    modifierThen = modifierThen;
                    z2 = false;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv13);
                    obj = value$iv13;
                }
                Modifier modifier$iv13 = ClickableKt.clickable-oSLSa3U$default(modifierThen, z2, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null);
                Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv7 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer2, 0);
                int compositeKeyHash$iv$iv13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer2, modifier$iv13);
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
                Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, Integer.valueOf(compositeKeyHash$iv$iv13), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv13, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                Modifier modifier$iv14 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv14 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv14);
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
                Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, Integer.valueOf(compositeKeyHash$iv$iv14), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv14, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                $this$AnimeCard_u24lambda_u241_u240 = BoxScopeInstance.INSTANCE;
                String poster7 = anime.getPoster();
                String name7 = anime.getName();
                Modifier modifier14 = Modifier.Companion;
                Dimens dimens13 = Dimens.INSTANCE;
                Modifier modifierM945cardFocusRingziNgDLE7 = CardFocusKt.m945cardFocusRingziNgDLE(modifier14, Dimens.m1839getCornerRadiusMediumD9Ej5fM(), $composer2, 6);
                Dimens dimens14 = Dimens.INSTANCE;
                ImagePlaceholderKt.AnimeImage(poster7, name7, AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(ClipKt.clip(modifierM945cardFocusRingziNgDLE7, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dimens.m1839getCornerRadiusMediumD9Ej5fM())), 0.0f, 1, (Object) null), aspectRatio, false, 2, (Object) null), false, null, $composer2, 0, 24);
                if (function3 == null) {
                    $composer2.startReplaceGroup(2071481165);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1041556684);
                    function3.invoke($this$AnimeCard_u24lambda_u241_u240, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 9))));
                    $composer2.endReplaceGroup();
                    Unit unit7 = Unit.INSTANCE;
                }
                $composer2.endNode();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(anime.getName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null).then(titleModifiers7.getTitle()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, titleSize7, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 24960, 110584);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier15 = modifier;
                float f7 = aspectRatio;
                Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function10 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return AnimeCard$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i6 = $dirty;
        i7 = 24576;
        $dirty = i6 | i7;
        if (($dirty & 9363) != 9362) {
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
            if ((i & 8) != 0) {
                aspectRatio = 0.66f;
            }
            if ((i & 16) != 0) {
                function3 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-532879132, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeCard (AnimeCard.kt:43)");
            }
            long titleSize8 = Dimens.INSTANCE.m1857itemTitleSize5XXgJZs($composer2, 6);
            CardTitleModifiers titleModifiers8 = CardTitleMarqueeKt.rememberCardTitleModifiers($composer2, 0);
            modifierThen = modifier.then(titleModifiers8.getCard());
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
            Object it$iv8 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv14 = () -> {
                    return AnimeCard$lambda$0$0(r0, r1);
                };
                modifierThen = modifierThen;
                z2 = false;
                str = null;
                role = null;
                mutableInteractionSource = null;
                $composer2.updateRememberedValue(value$iv14);
                obj = value$iv14;
            } else {
                Object value$iv15 = () -> {
                    return AnimeCard$lambda$0$0(r0, r1);
                };
                modifierThen = modifierThen;
                z2 = false;
                str = null;
                role = null;
                mutableInteractionSource = null;
                $composer2.updateRememberedValue(value$iv15);
                obj = value$iv15;
            }
            Modifier modifier$iv15 = ClickableKt.clickable-oSLSa3U$default(modifierThen, z2, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null);
            Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv8 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv15 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer2, 0);
            int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv15);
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
            Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, Integer.valueOf(compositeKeyHash$iv$iv15), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv15, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
            Modifier modifier$iv16 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv16 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer2, modifier$iv16);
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
            Composer $this$Layout_u24lambda_u240$iv$iv16 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, Integer.valueOf(compositeKeyHash$iv$iv16), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv16, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
            $this$AnimeCard_u24lambda_u241_u240 = BoxScopeInstance.INSTANCE;
            String poster8 = anime.getPoster();
            String name8 = anime.getName();
            Modifier modifier16 = Modifier.Companion;
            Dimens dimens15 = Dimens.INSTANCE;
            Modifier modifierM945cardFocusRingziNgDLE8 = CardFocusKt.m945cardFocusRingziNgDLE(modifier16, Dimens.m1839getCornerRadiusMediumD9Ej5fM(), $composer2, 6);
            Dimens dimens16 = Dimens.INSTANCE;
            ImagePlaceholderKt.AnimeImage(poster8, name8, AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(ClipKt.clip(modifierM945cardFocusRingziNgDLE8, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dimens.m1839getCornerRadiusMediumD9Ej5fM())), 0.0f, 1, (Object) null), aspectRatio, false, 2, (Object) null), false, null, $composer2, 0, 24);
            if (function3 == null) {
                $composer2.startReplaceGroup(2071481165);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1041556684);
                function3.invoke($this$AnimeCard_u24lambda_u241_u240, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 9))));
                $composer2.endReplaceGroup();
                Unit unit8 = Unit.INSTANCE;
            }
            $composer2.endNode();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk(anime.getName(), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null).then(titleModifiers8.getTitle()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, titleSize8, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 24960, 110584);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier17 = modifier;
            float f8 = aspectRatio;
            Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function11 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return AnimeCard$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final Unit AnimeCard$lambda$0$0(Function1 $onClick, Anime $anime) {
        $onClick.invoke($anime);
        return Unit.INSTANCE;
    }
}
