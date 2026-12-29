package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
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
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GenreTile.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenreTileKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aU\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\r\u001a\u0014\u0010\u0012\u001a\u00020\u0003*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007H\u0002\u001a\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a²\u0006\n\u0010\u001b\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020\u001dX\u008a\u0084\u0002"}, d2 = {"TileShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "GenreTile", "", "entry", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;", "focused", "", "onFocus", "Lkotlin/Function0;", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "decoration", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "lifted", "countLabel", "", "count", "", "TILE_MS", "KawaiiAnimesKMP:composeApp", "hovered", "scale", "", "ring", "Landroidx/compose/ui/graphics/Color;", "glow"})
@SourceDebugExtension({"SMAP\nGenreTile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenreTile.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreTileKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,149:1\n1047#2,6:150\n1047#2,6:156\n1047#2,6:163\n1047#2,6:170\n154#3:162\n142#3:169\n142#3:208\n142#3:240\n142#3:245\n142#3:246\n142#3:315\n70#4:176\n67#4,9:177\n70#4:247\n67#4,9:248\n77#4:282\n77#4:286\n81#5,6:186\n88#5,6:201\n81#5,6:218\n88#5,6:233\n96#5:243\n81#5,6:257\n88#5,6:272\n96#5:281\n96#5:285\n402#6,9:192\n411#6:207\n402#6,9:224\n411#6:239\n412#6,2:241\n402#6,9:263\n411#6,3:278\n412#6,2:283\n87#7:209\n85#7,8:210\n94#7:244\n61#8:287\n57#8:290\n61#8:293\n61#8:299\n57#8:302\n61#8:305\n70#9:288\n60#9:291\n70#9:294\n53#9,3:296\n70#9:300\n60#9:303\n70#9:306\n53#9,3:308\n23#10:289\n23#10:292\n23#10:301\n23#10:304\n30#11:295\n30#11:307\n85#12:311\n85#12:312\n85#12:313\n85#12:314\n*S KotlinDebug\n*F\n+ 1 GenreTile.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreTileKt\n*L\n51#1:150,6\n73#1:156,6\n86#1:163,6\n89#1:170,6\n79#1:162\n87#1:169\n95#1:208\n106#1:240\n118#1:245\n120#1:246\n40#1:315\n71#1:176\n71#1:177,9\n115#1:247\n115#1:248,9\n115#1:282\n71#1:286\n71#1:186,6\n71#1:201,6\n94#1:218,6\n94#1:233,6\n94#1:243\n115#1:257,6\n115#1:272,6\n115#1:281\n71#1:285\n71#1:192,9\n71#1:207\n94#1:224,9\n94#1:239\n94#1:241,2\n115#1:263,9\n115#1:278,3\n71#1:283,2\n94#1:209\n94#1:210,8\n94#1:244\n132#1:287\n133#1:290\n133#1:293\n137#1:299\n138#1:302\n138#1:305\n132#1:288\n133#1:291\n133#1:294\n133#1:296,3\n137#1:300\n138#1:303\n138#1:306\n138#1:308,3\n132#1:289\n133#1:292\n137#1:301\n138#1:304\n133#1:295\n138#1:307\n52#1:311\n54#1:312\n59#1:313\n64#1:314\n*E\n"})
public final class GenreTileKt {
    private static final RoundedCornerShape TileShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f));
    private static final int TILE_MS = 200;

    private static final Unit GenreTile$lambda$9(GenreEntry $entry, boolean $focused, Function0 $onFocus, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        GenreTile($entry, $focused, $onFocus, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0356  */
    /* JADX WARN: Code duplicated, block: B:103:0x035e  */
    /* JADX WARN: Code duplicated, block: B:106:0x039c  */
    /* JADX WARN: Code duplicated, block: B:107:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:110:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:111:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:117:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:121:0x045c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0470  */
    /* JADX WARN: Code duplicated, block: B:125:0x047c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0552  */
    /* JADX WARN: Code duplicated, block: B:131:0x0566  */
    /* JADX WARN: Code duplicated, block: B:132:0x0572  */
    /* JADX WARN: Code duplicated, block: B:135:0x0673  */
    /* JADX WARN: Code duplicated, block: B:137:0x0715  */
    /* JADX WARN: Code duplicated, block: B:140:0x0729  */
    /* JADX WARN: Code duplicated, block: B:141:0x0735  */
    /* JADX WARN: Code duplicated, block: B:143:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:147:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:150:0x0801  */
    /* JADX WARN: Code duplicated, block: B:153:0x0817 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:49:0x0106  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:54:0x011c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0142  */
    /* JADX WARN: Code duplicated, block: B:58:0x0155  */
    /* JADX WARN: Code duplicated, block: B:63:0x0178  */
    /* JADX WARN: Code duplicated, block: B:67:0x0183  */
    /* JADX WARN: Code duplicated, block: B:68:0x0188  */
    /* JADX WARN: Code duplicated, block: B:70:0x0190  */
    /* JADX WARN: Code duplicated, block: B:71:0x0195  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:82:0x0201  */
    /* JADX WARN: Code duplicated, block: B:83:0x0205  */
    /* JADX WARN: Code duplicated, block: B:86:0x022b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0230  */
    /* JADX WARN: Code duplicated, block: B:92:0x0267  */
    /* JADX WARN: Code duplicated, block: B:98:0x032b  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1560001448, startOffset = 1830, endOffset = 4732)
    @Composable
    public static final void GenreTile(GenreEntry entry, boolean focused, Function0<Unit> function0, Function0<Unit> function1, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        State hovered$delegate;
        boolean z2;
        boolean lifted;
        float f;
        State scale$delegate;
        float f2;
        long j;
        float f3;
        float f4;
        float emptyDim;
        Modifier modifier2;
        boolean invalid$iv;
        Object obj2;
        Modifier modifierBackground$default;
        boolean invalid$iv2;
        Object obj3;
        float f5;
        Modifier modifierHoverable$default;
        MutableInteractionSource mutableInteractionSource;
        Indication indication;
        boolean z3;
        String str;
        Role role;
        boolean z4;
        boolean z5;
        boolean invalid$iv3;
        Object obj4;
        Function0 factory$iv$iv$iv;
        BoxScope $this$GenreTile_u24lambda_u248;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(function0, "onFocus");
        Intrinsics.checkNotNullParameter(function1, "onClick");
        Composer $composer2 = $composer.startRestartGroup(1560001448);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(entry) : $composer2.changedInstance(entry) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focused) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 16384 : 8192;
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 16) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1560001448, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenreTile (GenreTile.kt:48)");
                }
                Genre genre = entry.getGenre();
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                MutableInteractionSource source = (MutableInteractionSource) obj;
                hovered$delegate = HoverInteractionKt.collectIsHoveredAsState((InteractionSource) source, $composer2, 6);
                if (!focused || GenreTile$lambda$1(hovered$delegate)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                lifted = z2;
                if (focused) {
                    f = 1.05f;
                } else if (GenreTile$lambda$1(hovered$delegate)) {
                    f = 1.03f;
                } else {
                    f = 1.0f;
                }
                scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(TILE_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "tileScale", (Function1) null, $composer2, 3072, 20);
                if (focused) {
                    j = Color.Companion.getWhite-0d7_KjU();
                } else {
                    long j2 = Color.Companion.getWhite-0d7_KjU();
                    if (GenreTile$lambda$1(hovered$delegate)) {
                        f2 = 0.35f;
                    } else {
                        f2 = 0.1f;
                    }
                    j = Color.copy-wmQWz5c$default(j2, f2, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(TILE_MS, 0, (Easing) null, 6, (Object) null), "tileRing", (Function1) null, $composer2, 432, 8);
                if (focused) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                State glow$delegate = AnimateAsStateKt.animateFloatAsState(f3, AnimationSpecKt.tween$default(TILE_MS, 0, (Easing) null, 6, (Object) null), 0.0f, "tileGlow", (Function1) null, $composer2, 3120, 20);
                if (entry.getCount() == 0) {
                    f4 = 0.55f;
                } else {
                    f4 = 1.0f;
                }
                emptyDim = f4;
                modifier2 = modifier;
                invalid$iv = $composer2.changed(scale$delegate) | $composer2.changed(emptyDim);
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (v2) -> {
                        return GenreTile$lambda$5$0(r0, r1, v2);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                modifierBackground$default = BackgroundKt.background$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), Dp.constructor-impl((22.0f * ((Number) glow$delegate.getValue()).floatValue()) + 0.0f), TileShape, false, genre.m574getColorEnd0d7_KjU(), genre.m574getColorEnd0d7_KjU(), 4, (Object) null), TileShape), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(genre.m573getColorStart0d7_KjU()), Color.box-impl(genre.m574getColorEnd0d7_KjU())}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                invalid$iv2 = $composer2.changed(lifted);
                Object it$iv3 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = (v1) -> {
                        return GenreTile$lambda$6$0(r0, v1);
                    };
                    modifierBackground$default = modifierBackground$default;
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                Modifier modifierDrawBehind = DrawModifierKt.drawBehind(modifierBackground$default, (Function1) obj3);
                if (focused) {
                    f5 = Dp.constructor-impl(3.0f);
                } else {
                    f5 = Dp.constructor-impl(1.0f);
                }
                modifierHoverable$default = HoverableKt.hoverable$default(BorderKt.border-xT4_qwU(modifierDrawBehind, f5, ((Color) ring$delegate.getValue()).unbox-impl(), TileShape), source, false, 2, (Object) null);
                mutableInteractionSource = source;
                indication = null;
                z3 = false;
                str = null;
                role = null;
                if (($dirty & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (($dirty & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv3 = z4 | z5;
                Object it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = () -> {
                        return GenreTile$lambda$7$0(r0, r1);
                    };
                    modifierHoverable$default = modifierHoverable$default;
                    mutableInteractionSource = mutableInteractionSource;
                    indication = null;
                    z3 = false;
                    str = null;
                    role = null;
                    $composer2.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = it$iv4;
                }
                Modifier modifier$iv = ClickableKt.clickable-O2vRcR0$default(modifierHoverable$default, mutableInteractionSource, indication, z3, str, role, (Function0) obj4, 28, (Object) null);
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
                $this$GenreTile_u24lambda_u248 = BoxScopeInstance.INSTANCE;
                Modifier modifier$iv2 = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(20.0f));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getBottom();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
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
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(genre.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(22), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 24960, 241578);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(countLabel(entry.getCount()), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
                $composer2.endNode();
                if (focused) {
                    $composer2.startReplaceGroup(844989030);
                    Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(PaddingKt.padding-3ABfNKs($this$GenreTile_u24lambda_u248.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(14.0f)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.constructor-impl(10.0f), Dp.constructor-impl(4.0f));
                    MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Enter", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(845402260);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return GenreTile$lambda$9(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if (($dirty & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 16) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1560001448, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenreTile (GenreTile.kt:48)");
            }
            Genre genre2 = entry.getGenre();
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv5 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv5);
                obj = value$iv5;
            } else {
                obj = it$iv;
            }
            MutableInteractionSource source2 = (MutableInteractionSource) obj;
            hovered$delegate = HoverInteractionKt.collectIsHoveredAsState((InteractionSource) source2, $composer2, 6);
            if (focused) {
                z2 = true;
            } else {
                z2 = true;
            }
            lifted = z2;
            if (focused) {
                f = 1.05f;
            } else if (GenreTile$lambda$1(hovered$delegate)) {
                f = 1.03f;
            } else {
                f = 1.0f;
            }
            scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(TILE_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "tileScale", (Function1) null, $composer2, 3072, 20);
            if (focused) {
                j = Color.Companion.getWhite-0d7_KjU();
            } else {
                long j3 = Color.Companion.getWhite-0d7_KjU();
                if (GenreTile$lambda$1(hovered$delegate)) {
                    f2 = 0.35f;
                } else {
                    f2 = 0.1f;
                }
                j = Color.copy-wmQWz5c$default(j3, f2, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State ring$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(TILE_MS, 0, (Easing) null, 6, (Object) null), "tileRing", (Function1) null, $composer2, 432, 8);
            if (focused) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            State glow$delegate2 = AnimateAsStateKt.animateFloatAsState(f3, AnimationSpecKt.tween$default(TILE_MS, 0, (Easing) null, 6, (Object) null), 0.0f, "tileGlow", (Function1) null, $composer2, 3120, 20);
            if (entry.getCount() == 0) {
                f4 = 0.55f;
            } else {
                f4 = 1.0f;
            }
            emptyDim = f4;
            modifier2 = modifier;
            invalid$iv = $composer2.changed(scale$delegate) | $composer2.changed(emptyDim);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv6 = (v2) -> {
                    return GenreTile$lambda$5$0(r0, r1, v2);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv6);
                obj2 = value$iv6;
            } else {
                Object value$iv7 = (v2) -> {
                    return GenreTile$lambda$5$0(r0, r1, v2);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv7);
                obj2 = value$iv7;
            }
            modifierBackground$default = BackgroundKt.background$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), Dp.constructor-impl((22.0f * ((Number) glow$delegate2.getValue()).floatValue()) + 0.0f), TileShape, false, genre2.m574getColorEnd0d7_KjU(), genre2.m574getColorEnd0d7_KjU(), 4, (Object) null), TileShape), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(genre2.m573getColorStart0d7_KjU()), Color.box-impl(genre2.m574getColorEnd0d7_KjU())}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
            invalid$iv2 = $composer2.changed(lifted);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv8 = (v1) -> {
                    return GenreTile$lambda$6$0(r0, v1);
                };
                modifierBackground$default = modifierBackground$default;
                $composer2.updateRememberedValue(value$iv8);
                obj3 = value$iv8;
            } else {
                Object value$iv9 = (v1) -> {
                    return GenreTile$lambda$6$0(r0, v1);
                };
                modifierBackground$default = modifierBackground$default;
                $composer2.updateRememberedValue(value$iv9);
                obj3 = value$iv9;
            }
            Modifier modifierDrawBehind2 = DrawModifierKt.drawBehind(modifierBackground$default, (Function1) obj3);
            if (focused) {
                f5 = Dp.constructor-impl(3.0f);
            } else {
                f5 = Dp.constructor-impl(1.0f);
            }
            modifierHoverable$default = HoverableKt.hoverable$default(BorderKt.border-xT4_qwU(modifierDrawBehind2, f5, ((Color) ring$delegate2.getValue()).unbox-impl(), TileShape), source2, false, 2, (Object) null);
            mutableInteractionSource = source2;
            indication = null;
            z3 = false;
            str = null;
            role = null;
            if (($dirty & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (($dirty & 7168) == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            invalid$iv3 = z4 | z5;
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv3) {
                Object value$iv10 = () -> {
                    return GenreTile$lambda$7$0(r0, r1);
                };
                modifierHoverable$default = modifierHoverable$default;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z3 = false;
                str = null;
                role = null;
                $composer2.updateRememberedValue(value$iv10);
                obj4 = value$iv10;
            } else {
                Object value$iv11 = () -> {
                    return GenreTile$lambda$7$0(r0, r1);
                };
                modifierHoverable$default = modifierHoverable$default;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z3 = false;
                str = null;
                role = null;
                $composer2.updateRememberedValue(value$iv11);
                obj4 = value$iv11;
            }
            Modifier modifier$iv4 = ClickableKt.clickable-O2vRcR0$default(modifierHoverable$default, mutableInteractionSource, indication, z3, str, role, (Function0) obj4, 28, (Object) null);
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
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
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            $this$GenreTile_u24lambda_u248 = BoxScopeInstance.INSTANCE;
            Modifier modifier$iv5 = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(20.0f));
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getBottom();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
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
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(genre2.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(22), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 24960, 241578);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk(countLabel(entry.getCount()), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
            $composer2.endNode();
            if (focused) {
                $composer2.startReplaceGroup(844989030);
                Modifier modifier$iv6 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(PaddingKt.padding-3ABfNKs($this$GenreTile_u24lambda_u248.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(14.0f)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.constructor-impl(10.0f), Dp.constructor-impl(4.0f));
                MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Enter", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
                $composer2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(845402260);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier4 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return GenreTile$lambda$9(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final boolean GenreTile$lambda$1(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final float GenreTile$lambda$2(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit GenreTile$lambda$5$0(float $emptyDim, State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(GenreTile$lambda$2($scale$delegate));
        $this$graphicsLayer.setScaleY(GenreTile$lambda$2($scale$delegate));
        $this$graphicsLayer.setAlpha($emptyDim);
        return Unit.INSTANCE;
    }

    private static final Unit GenreTile$lambda$7$0(Function0 $onFocus, Function0 $onClick) {
        $onFocus.invoke();
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    private static final void decoration(DrawScope $this$decoration, boolean lifted) {
        float boost = lifted ? 1.25f : 1.0f;
        long j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.14f * boost, 0.0f, 0.0f, 0.0f, 14, (Object) null);
        float fIntBitsToFloat = Float.intBitsToFloat((int) $this$decoration.getSize-NH-jbRc()) * 0.9f;
        float x$iv = Float.intBitsToFloat((int) ($this$decoration.getSize-NH-jbRc() >> 32)) * 0.95f;
        float y$iv = Float.intBitsToFloat((int) $this$decoration.getSize-NH-jbRc()) * 0.05f;
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        DrawScope.drawCircle-VaOC9Bg$default($this$decoration, j, fIntBitsToFloat, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        long j2 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) $this$decoration.getSize-NH-jbRc()) * 0.7f;
        float x$iv2 = Float.intBitsToFloat((int) ($this$decoration.getSize-NH-jbRc() >> 32)) * 1.05f;
        float y$iv2 = Float.intBitsToFloat((int) $this$decoration.getSize-NH-jbRc()) * 1.05f;
        long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
        long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
        DrawScope.drawCircle-VaOC9Bg$default($this$decoration, j2, fIntBitsToFloat2, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
    }

    public static final String countLabel(int count) {
        switch (count) {
            case 0:
                return "Sin animes";
            case 1:
                return "1 anime";
            default:
                return count + " animes";
        }
    }

    private static final Unit GenreTile$lambda$6$0(boolean $lifted, DrawScope $this$drawBehind) {
        Intrinsics.checkNotNullParameter($this$drawBehind, "$this$drawBehind");
        DrawScope.drawCircle-VaOC9Bg$default($this$drawBehind, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.14f * ($lifted ? 1.25f : 1.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null), Float.intBitsToFloat((int) $this$drawBehind.getSize-NH-jbRc()) * 0.9f, Offset.constructor-impl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) ($this$drawBehind.getSize-NH-jbRc() >> 32)) * 0.95f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) $this$drawBehind.getSize-NH-jbRc()) * 0.05f)) & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        DrawScope.drawCircle-VaOC9Bg$default($this$drawBehind, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Float.intBitsToFloat((int) $this$drawBehind.getSize-NH-jbRc()) * 0.7f, Offset.constructor-impl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) ($this$drawBehind.getSize-NH-jbRc() >> 32)) * 1.05f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) $this$drawBehind.getSize-NH-jbRc()) * 1.05f)) & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        return Unit.INSTANCE;
    }
}
