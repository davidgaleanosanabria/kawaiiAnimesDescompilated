package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasNavPalette;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DesktopRail.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/DesktopRailKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000z\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u007f\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\u001e\b\u0002\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0012H\u0001b\u0002\b\u0011b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0002\u0010\u0013\u001aE\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001dH\u0003b\u0002\b\u0011b\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!¢\u0006\u0002\u0010\u001e\u001a1\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010\f\u001a\u00020\rH\u0003b\u0002\b\u0011b\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!¢\u0006\u0002\u0010%\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006&²\u0006\n\u0010'\u001a\u00020(X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u001aX\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020+X\u008a\u0084\u0002²\u0006\n\u0010,\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020.X\u008a\u0084\u0002²\u0006\n\u0010/\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u00100\u001a\u00020.X\u008a\u0084\u0002"}, d2 = {"RailWidth", "Landroidx/compose/ui/unit/Dp;", "F", "DesktopRail", "", "items", "", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailItem;", "selectedId", "", "onSelect", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "focusedId", "footer", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "RailEntry", "item", "selected", "", "keyboardFocused", "onClick", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailItem;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "RailBadgeView", "badge", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailBadge;", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailBadge;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "measuredSize", "Landroidx/compose/ui/unit/IntSize;", "hovered", "tint", "Landroidx/compose/ui/graphics/Color;", "pillWidth", "pillAlpha", "", "barHeight", "lift"})
@SourceDebugExtension({"SMAP\nDesktopRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopRail.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/DesktopRailKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,234:1\n75#2:235\n75#2:329\n142#3:236\n142#3:237\n142#3:266\n142#3:336\n142#3:337\n142#3:338\n142#3:339\n142#3:340\n142#3:378\n142#3:379\n142#3:413\n142#3:445\n142#3:446\n142#3:447\n142#3:448\n142#3:460\n142#3:461\n142#3:462\n142#3:499\n142#3:526\n142#3:536\n87#4,6:238\n87#4,6:267\n94#4:306\n94#4:310\n87#4:380\n83#4,10:381\n94#4:503\n81#5,6:244\n88#5,6:259\n81#5,6:273\n88#5,6:288\n96#5:305\n96#5:309\n81#5,6:356\n88#5,6:371\n81#5,6:391\n88#5,6:406\n81#5,6:423\n88#5,6:438\n96#5:458\n81#5,6:473\n88#5,6:488\n96#5:497\n96#5:502\n96#5:506\n402#6,9:250\n411#6:265\n402#6,9:279\n411#6:294\n412#6,2:303\n412#6,2:307\n402#6,9:362\n411#6:377\n402#6,9:397\n411#6:412\n402#6,9:429\n411#6:444\n412#6,2:456\n402#6,9:479\n411#6,3:494\n412#6,2:500\n412#6,2:504\n2199#7:295\n2200#7:302\n1047#8,6:296\n1047#8,6:311\n1047#8,6:317\n1047#8,6:323\n1047#8,6:330\n1047#8,6:341\n1047#8,6:449\n1047#8,6:508\n1047#8,6:514\n1047#8,6:520\n70#9:347\n68#9,8:348\n70#9:414\n68#9,8:415\n77#9:459\n70#9:463\n67#9,9:464\n77#9:498\n77#9:507\n1#10:455\n85#11:527\n117#11,2:528\n85#11:530\n85#11:531\n85#11:532\n85#11:533\n85#11:534\n85#11:535\n*S KotlinDebug\n*F\n+ 1 DesktopRail.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/DesktopRailKt\n*L\n69#1:235\n109#1:329\n80#1:236\n82#1:237\n87#1:266\n127#1:336\n128#1:337\n129#1:338\n140#1:339\n153#1:340\n163#1:378\n165#1:379\n169#1:413\n173#1:445\n174#1:446\n176#1:447\n182#1:448\n186#1:460\n191#1:461\n192#1:462\n198#1:499\n231#1:526\n58#1:536\n75#1:238,6\n84#1:267,6\n84#1:306\n75#1:310\n168#1:380\n168#1:381,10\n168#1:503\n75#1:244,6\n75#1:259,6\n84#1:273,6\n84#1:288,6\n84#1:305\n75#1:309\n150#1:356,6\n150#1:371,6\n168#1:391,6\n168#1:406,6\n169#1:423,6\n169#1:438,6\n169#1:458\n189#1:473,6\n189#1:488,6\n189#1:497\n168#1:502\n150#1:506\n75#1:250,9\n75#1:265\n84#1:279,9\n84#1:294\n84#1:303,2\n75#1:307,2\n150#1:362,9\n150#1:377\n168#1:397,9\n168#1:412\n169#1:429,9\n169#1:444\n169#1:456,2\n189#1:479,9\n189#1:494,3\n168#1:500,2\n150#1:504,2\n89#1:295\n89#1:302\n94#1:296,6\n104#1:311,6\n105#1:317,6\n106#1:323,6\n111#1:330,6\n155#1:341,6\n182#1:449,6\n214#1:508,6\n215#1:514,6\n225#1:520,6\n150#1:347\n150#1:348,8\n169#1:414\n169#1:415,8\n169#1:459\n189#1:463\n189#1:464,9\n189#1:498\n150#1:507\n105#1:527\n105#1:528,2\n112#1:530\n115#1:531\n125#1:532\n134#1:533\n139#1:534\n144#1:535\n*E\n"})
public final class DesktopRailKt {
    private static final float RailWidth = Dp.constructor-impl(92.0f);

    private static final Unit DesktopRail$lambda$1(List $items, String $selectedId, Function1 $onSelect, Modifier $modifier, String $focusedId, Function3 $footer, int $$changed, int $$default, Composer $composer, int $force) {
        DesktopRail($items, $selectedId, $onSelect, $modifier, $focusedId, $footer, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit RailEntry$lambda$14(RailItem $item, boolean $selected, boolean $keyboardFocused, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        RailEntry($item, $selected, $keyboardFocused, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit RailBadgeView$lambda$3(RailBadge $badge, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        RailBadgeView($badge, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:103:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:109:0x0525  */
    /* JADX WARN: Code duplicated, block: B:112:0x0537  */
    /* JADX WARN: Code duplicated, block: B:115:0x054f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:49:0x0106  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x011c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0121  */
    /* JADX WARN: Code duplicated, block: B:58:0x0132  */
    /* JADX WARN: Code duplicated, block: B:59:0x0136  */
    /* JADX WARN: Code duplicated, block: B:62:0x0143  */
    /* JADX WARN: Code duplicated, block: B:64:0x014b  */
    /* JADX WARN: Code duplicated, block: B:67:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0165  */
    /* JADX WARN: Code duplicated, block: B:73:0x0174  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:80:0x029b  */
    /* JADX WARN: Code duplicated, block: B:83:0x02af  */
    /* JADX WARN: Code duplicated, block: B:84:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:87:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:90:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:91:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:95:0x0455  */
    /* JADX WARN: Code duplicated, block: B:97:0x0488  */
    /* JADX WARN: Code duplicated, block: B:98:0x048c  */
    @FunctionKeyMeta(key = 1292679762, startOffset = 2800, endOffset = 4179)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void DesktopRail(List<RailItem> list, String selectedId, Function1<? super String, Unit> function1, Modifier modifier, String focusedId, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        CompositionLocal this_$iv;
        List listListOf;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        boolean zAreEqual;
        boolean zAreEqual2;
        boolean z2;
        boolean invalid$iv;
        Object obj;
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(selectedId, "selectedId");
        Intrinsics.checkNotNullParameter(function1, "onSelect");
        Composer $composer2 = $composer.startRestartGroup(1292679762);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selectedId) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 2048 : 1024;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(focusedId)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i6 = $dirty;
                        if ($composer2.changedInstance(function3)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                    }
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            focusedId = null;
                        }
                        if ((i & 32) != 0) {
                            ComposableSingletons$DesktopRailKt composableSingletons$DesktopRailKt = ComposableSingletons$DesktopRailKt.INSTANCE;
                            function3 = ComposableSingletons$DesktopRailKt.lambda$1900807275;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1292679762, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.DesktopRail (DesktopRail.kt:67)");
                        }
                        this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                        if (((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                            ChristmasNavPalette christmasNavPalette = ChristmasNavPalette.INSTANCE;
                            ChristmasNavPalette christmasNavPalette2 = ChristmasNavPalette.INSTANCE;
                            listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ChristmasNavPalette.m906getBarGradientTop0d7_KjU()), Color.box-impl(ChristmasNavPalette.m907getBarGradientBottom0d7_KjU())});
                        } else {
                            listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4278979602L)), Color.box-impl(ColorKt.Color(4278519047L))});
                        }
                        List railGradient = listListOf;
                        Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(BackgroundKt.background$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(modifier, RailWidth), 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, railGradient, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), 0.0f, Dp.constructor-impl(20.0f), 0.0f, Dp.constructor-impl(12.0f), 5, (Object) null);
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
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
                        ColumnScope $this$DesktopRail_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
                        Modifier modifier$iv2 = ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$DesktopRail_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                        MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 54);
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
                        $composer2.startReplaceGroup(1957644982);
                        for (RailItem item : list) {
                            zAreEqual = Intrinsics.areEqual(selectedId, item.getId());
                            zAreEqual2 = Intrinsics.areEqual(focusedId, item.getId());
                            if (($dirty & 896) == 256) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = z2 | $composer2.changedInstance(item);
                            Object it$iv = $composer2.rememberedValue();
                            if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = () -> {
                                    return DesktopRail$lambda$0$0$0$0$0(r0, r1);
                                };
                                item = item;
                                zAreEqual = zAreEqual;
                                zAreEqual2 = zAreEqual2;
                                $composer2.updateRememberedValue(value$iv);
                                obj = value$iv;
                            } else {
                                obj = it$iv;
                            }
                            RailEntry(item, zAreEqual, zAreEqual2, (Function0) obj, $composer2, RailItem.$stable);
                        }
                        $composer2.endReplaceGroup();
                        $composer2.endNode();
                        function3.invoke($this$DesktopRail_u24lambda_u240, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 12))));
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier2 = modifier;
                        String str = focusedId;
                        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return DesktopRail$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 196608;
                $dirty = i6 | i7;
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        focusedId = null;
                    }
                    if ((i & 32) != 0) {
                        ComposableSingletons$DesktopRailKt composableSingletons$DesktopRailKt2 = ComposableSingletons$DesktopRailKt.INSTANCE;
                        function3 = ComposableSingletons$DesktopRailKt.lambda$1900807275;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1292679762, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.DesktopRail (DesktopRail.kt:67)");
                    }
                    this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                    if (((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                        ChristmasNavPalette christmasNavPalette3 = ChristmasNavPalette.INSTANCE;
                        ChristmasNavPalette christmasNavPalette4 = ChristmasNavPalette.INSTANCE;
                        listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ChristmasNavPalette.m906getBarGradientTop0d7_KjU()), Color.box-impl(ChristmasNavPalette.m907getBarGradientBottom0d7_KjU())});
                    } else {
                        listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4278979602L)), Color.box-impl(ColorKt.Color(4278519047L))});
                    }
                    List railGradient2 = listListOf;
                    Modifier modifier$iv3 = PaddingKt.padding-qDBjuR0$default(BackgroundKt.background$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(modifier, RailWidth), 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, railGradient2, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), 0.0f, Dp.constructor-impl(20.0f), 0.0f, Dp.constructor-impl(12.0f), 5, (Object) null);
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getCenterHorizontally();
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 54);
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
                    ColumnScope $this$DesktopRail_u24lambda_u241 = ColumnScopeInstance.INSTANCE;
                    Modifier modifier$iv4 = ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$DesktopRail_u24lambda_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                    Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getCenterHorizontally();
                    Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                    MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 54);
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
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    $composer2.startReplaceGroup(1957644982);
                    while (r0.hasNext()) {
                        zAreEqual = Intrinsics.areEqual(selectedId, item.getId());
                        zAreEqual2 = Intrinsics.areEqual(focusedId, item.getId());
                        if (($dirty & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2 | $composer2.changedInstance(item);
                        Object it$iv2 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv2 = () -> {
                                return DesktopRail$lambda$0$0$0$0$0(r0, r1);
                            };
                            item = item;
                            zAreEqual = zAreEqual;
                            zAreEqual2 = zAreEqual2;
                            $composer2.updateRememberedValue(value$iv2);
                            obj = value$iv2;
                        } else {
                            Object value$iv3 = () -> {
                                return DesktopRail$lambda$0$0$0$0$0(r0, r1);
                            };
                            item = item;
                            zAreEqual = zAreEqual;
                            zAreEqual2 = zAreEqual2;
                            $composer2.updateRememberedValue(value$iv3);
                            obj = value$iv3;
                        }
                        RailEntry(item, zAreEqual, zAreEqual2, (Function0) obj, $composer2, RailItem.$stable);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    function3.invoke($this$DesktopRail_u24lambda_u241, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 12))));
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier3 = modifier;
                    String str2 = focusedId;
                    Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return DesktopRail$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i4 = $dirty;
            i5 = 24576;
            $dirty = i4 | i5;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        focusedId = null;
                    }
                    if ((i & 32) != 0) {
                        ComposableSingletons$DesktopRailKt composableSingletons$DesktopRailKt3 = ComposableSingletons$DesktopRailKt.INSTANCE;
                        function3 = ComposableSingletons$DesktopRailKt.lambda$1900807275;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1292679762, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.DesktopRail (DesktopRail.kt:67)");
                    }
                    this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                    if (((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                        ChristmasNavPalette christmasNavPalette5 = ChristmasNavPalette.INSTANCE;
                        ChristmasNavPalette christmasNavPalette6 = ChristmasNavPalette.INSTANCE;
                        listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ChristmasNavPalette.m906getBarGradientTop0d7_KjU()), Color.box-impl(ChristmasNavPalette.m907getBarGradientBottom0d7_KjU())});
                    } else {
                        listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4278979602L)), Color.box-impl(ColorKt.Color(4278519047L))});
                    }
                    List railGradient3 = listListOf;
                    Modifier modifier$iv5 = PaddingKt.padding-qDBjuR0$default(BackgroundKt.background$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(modifier, RailWidth), 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, railGradient3, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), 0.0f, Dp.constructor-impl(20.0f), 0.0f, Dp.constructor-impl(12.0f), 5, (Object) null);
                    Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getCenterHorizontally();
                    Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                    MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, 54);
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
                    ColumnScope $this$DesktopRail_u24lambda_u242 = ColumnScopeInstance.INSTANCE;
                    Modifier modifier$iv6 = ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$DesktopRail_u24lambda_u242, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                    Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getCenterHorizontally();
                    Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer2, 54);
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
                    ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                    $composer2.startReplaceGroup(1957644982);
                    while (r0.hasNext()) {
                        zAreEqual = Intrinsics.areEqual(selectedId, item.getId());
                        zAreEqual2 = Intrinsics.areEqual(focusedId, item.getId());
                        if (($dirty & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2 | $composer2.changedInstance(item);
                        Object it$iv3 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv4 = () -> {
                                return DesktopRail$lambda$0$0$0$0$0(r0, r1);
                            };
                            item = item;
                            zAreEqual = zAreEqual;
                            zAreEqual2 = zAreEqual2;
                            $composer2.updateRememberedValue(value$iv4);
                            obj = value$iv4;
                        } else {
                            Object value$iv5 = () -> {
                                return DesktopRail$lambda$0$0$0$0$0(r0, r1);
                            };
                            item = item;
                            zAreEqual = zAreEqual;
                            zAreEqual2 = zAreEqual2;
                            $composer2.updateRememberedValue(value$iv5);
                            obj = value$iv5;
                        }
                        RailEntry(item, zAreEqual, zAreEqual2, (Function0) obj, $composer2, RailItem.$stable);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    function3.invoke($this$DesktopRail_u24lambda_u242, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 12))));
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier4 = modifier;
                    String str3 = focusedId;
                    Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function6 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return DesktopRail$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i6 = $dirty;
            i7 = 196608;
            $dirty = i6 | i7;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    focusedId = null;
                }
                if ((i & 32) != 0) {
                    ComposableSingletons$DesktopRailKt composableSingletons$DesktopRailKt4 = ComposableSingletons$DesktopRailKt.INSTANCE;
                    function3 = ComposableSingletons$DesktopRailKt.lambda$1900807275;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1292679762, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.DesktopRail (DesktopRail.kt:67)");
                }
                this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                if (((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                    ChristmasNavPalette christmasNavPalette7 = ChristmasNavPalette.INSTANCE;
                    ChristmasNavPalette christmasNavPalette8 = ChristmasNavPalette.INSTANCE;
                    listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ChristmasNavPalette.m906getBarGradientTop0d7_KjU()), Color.box-impl(ChristmasNavPalette.m907getBarGradientBottom0d7_KjU())});
                } else {
                    listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4278979602L)), Color.box-impl(ColorKt.Color(4278519047L))});
                }
                List railGradient4 = listListOf;
                Modifier modifier$iv7 = PaddingKt.padding-qDBjuR0$default(BackgroundKt.background$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(modifier, RailWidth), 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, railGradient4, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), 0.0f, Dp.constructor-impl(20.0f), 0.0f, Dp.constructor-impl(12.0f), 5, (Object) null);
                Alignment.Horizontal horizontalAlignment$iv7 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer2, 54);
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
                ColumnScope $this$DesktopRail_u24lambda_u243 = ColumnScopeInstance.INSTANCE;
                Modifier modifier$iv8 = ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$DesktopRail_u24lambda_u243, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                Alignment.Horizontal horizontalAlignment$iv8 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer2, 54);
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
                ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                $composer2.startReplaceGroup(1957644982);
                while (r0.hasNext()) {
                    zAreEqual = Intrinsics.areEqual(selectedId, item.getId());
                    zAreEqual2 = Intrinsics.areEqual(focusedId, item.getId());
                    if (($dirty & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2 | $composer2.changedInstance(item);
                    Object it$iv4 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv6 = () -> {
                            return DesktopRail$lambda$0$0$0$0$0(r0, r1);
                        };
                        item = item;
                        zAreEqual = zAreEqual;
                        zAreEqual2 = zAreEqual2;
                        $composer2.updateRememberedValue(value$iv6);
                        obj = value$iv6;
                    } else {
                        Object value$iv7 = () -> {
                            return DesktopRail$lambda$0$0$0$0$0(r0, r1);
                        };
                        item = item;
                        zAreEqual = zAreEqual;
                        zAreEqual2 = zAreEqual2;
                        $composer2.updateRememberedValue(value$iv7);
                        obj = value$iv7;
                    }
                    RailEntry(item, zAreEqual, zAreEqual2, (Function0) obj, $composer2, RailItem.$stable);
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                function3.invoke($this$DesktopRail_u24lambda_u243, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 12))));
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier5 = modifier;
                String str4 = focusedId;
                Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function7 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return DesktopRail$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i4 = $dirty;
                if ($composer2.changed(focusedId)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        focusedId = null;
                    }
                    if ((i & 32) != 0) {
                        ComposableSingletons$DesktopRailKt composableSingletons$DesktopRailKt5 = ComposableSingletons$DesktopRailKt.INSTANCE;
                        function3 = ComposableSingletons$DesktopRailKt.lambda$1900807275;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1292679762, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.DesktopRail (DesktopRail.kt:67)");
                    }
                    this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                    if (((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                        ChristmasNavPalette christmasNavPalette9 = ChristmasNavPalette.INSTANCE;
                        ChristmasNavPalette christmasNavPalette10 = ChristmasNavPalette.INSTANCE;
                        listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ChristmasNavPalette.m906getBarGradientTop0d7_KjU()), Color.box-impl(ChristmasNavPalette.m907getBarGradientBottom0d7_KjU())});
                    } else {
                        listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4278979602L)), Color.box-impl(ColorKt.Color(4278519047L))});
                    }
                    List railGradient5 = listListOf;
                    Modifier modifier$iv9 = PaddingKt.padding-qDBjuR0$default(BackgroundKt.background$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(modifier, RailWidth), 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, railGradient5, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), 0.0f, Dp.constructor-impl(20.0f), 0.0f, Dp.constructor-impl(12.0f), 5, (Object) null);
                    Alignment.Horizontal horizontalAlignment$iv9 = Alignment.Companion.getCenterHorizontally();
                    Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                    MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv9, $composer2, 54);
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
                    ColumnScope $this$DesktopRail_u24lambda_u244 = ColumnScopeInstance.INSTANCE;
                    Modifier modifier$iv10 = ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$DesktopRail_u24lambda_u244, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                    Alignment.Horizontal horizontalAlignment$iv10 = Alignment.Companion.getCenterHorizontally();
                    Arrangement.Vertical verticalArrangement$iv10 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                    MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv10, horizontalAlignment$iv10, $composer2, 54);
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
                    ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                    $composer2.startReplaceGroup(1957644982);
                    while (r0.hasNext()) {
                        zAreEqual = Intrinsics.areEqual(selectedId, item.getId());
                        zAreEqual2 = Intrinsics.areEqual(focusedId, item.getId());
                        if (($dirty & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2 | $composer2.changedInstance(item);
                        Object it$iv5 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv8 = () -> {
                                return DesktopRail$lambda$0$0$0$0$0(r0, r1);
                            };
                            item = item;
                            zAreEqual = zAreEqual;
                            zAreEqual2 = zAreEqual2;
                            $composer2.updateRememberedValue(value$iv8);
                            obj = value$iv8;
                        } else {
                            Object value$iv9 = () -> {
                                return DesktopRail$lambda$0$0$0$0$0(r0, r1);
                            };
                            item = item;
                            zAreEqual = zAreEqual;
                            zAreEqual2 = zAreEqual2;
                            $composer2.updateRememberedValue(value$iv9);
                            obj = value$iv9;
                        }
                        RailEntry(item, zAreEqual, zAreEqual2, (Function0) obj, $composer2, RailItem.$stable);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    function3.invoke($this$DesktopRail_u24lambda_u244, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 12))));
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier6 = modifier;
                    String str5 = focusedId;
                    Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function8 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return DesktopRail$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i6 = $dirty;
            i7 = 196608;
            $dirty = i6 | i7;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    focusedId = null;
                }
                if ((i & 32) != 0) {
                    ComposableSingletons$DesktopRailKt composableSingletons$DesktopRailKt6 = ComposableSingletons$DesktopRailKt.INSTANCE;
                    function3 = ComposableSingletons$DesktopRailKt.lambda$1900807275;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1292679762, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.DesktopRail (DesktopRail.kt:67)");
                }
                this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                if (((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                    ChristmasNavPalette christmasNavPalette11 = ChristmasNavPalette.INSTANCE;
                    ChristmasNavPalette christmasNavPalette12 = ChristmasNavPalette.INSTANCE;
                    listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ChristmasNavPalette.m906getBarGradientTop0d7_KjU()), Color.box-impl(ChristmasNavPalette.m907getBarGradientBottom0d7_KjU())});
                } else {
                    listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4278979602L)), Color.box-impl(ColorKt.Color(4278519047L))});
                }
                List railGradient6 = listListOf;
                Modifier modifier$iv11 = PaddingKt.padding-qDBjuR0$default(BackgroundKt.background$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(modifier, RailWidth), 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, railGradient6, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), 0.0f, Dp.constructor-impl(20.0f), 0.0f, Dp.constructor-impl(12.0f), 5, (Object) null);
                Alignment.Horizontal horizontalAlignment$iv11 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv11 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11, horizontalAlignment$iv11, $composer2, 54);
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
                ColumnScope $this$DesktopRail_u24lambda_u245 = ColumnScopeInstance.INSTANCE;
                Modifier modifier$iv12 = ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$DesktopRail_u24lambda_u245, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                Alignment.Horizontal horizontalAlignment$iv12 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv12 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv12, horizontalAlignment$iv12, $composer2, 54);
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
                ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                $composer2.startReplaceGroup(1957644982);
                while (r0.hasNext()) {
                    zAreEqual = Intrinsics.areEqual(selectedId, item.getId());
                    zAreEqual2 = Intrinsics.areEqual(focusedId, item.getId());
                    if (($dirty & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2 | $composer2.changedInstance(item);
                    Object it$iv6 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv10 = () -> {
                            return DesktopRail$lambda$0$0$0$0$0(r0, r1);
                        };
                        item = item;
                        zAreEqual = zAreEqual;
                        zAreEqual2 = zAreEqual2;
                        $composer2.updateRememberedValue(value$iv10);
                        obj = value$iv10;
                    } else {
                        Object value$iv11 = () -> {
                            return DesktopRail$lambda$0$0$0$0$0(r0, r1);
                        };
                        item = item;
                        zAreEqual = zAreEqual;
                        zAreEqual2 = zAreEqual2;
                        $composer2.updateRememberedValue(value$iv11);
                        obj = value$iv11;
                    }
                    RailEntry(item, zAreEqual, zAreEqual2, (Function0) obj, $composer2, RailItem.$stable);
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                function3.invoke($this$DesktopRail_u24lambda_u245, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 12))));
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier7 = modifier;
                String str6 = focusedId;
                Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function9 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return DesktopRail$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i4 = $dirty;
        i5 = 24576;
        $dirty = i4 | i5;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i6 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    focusedId = null;
                }
                if ((i & 32) != 0) {
                    ComposableSingletons$DesktopRailKt composableSingletons$DesktopRailKt7 = ComposableSingletons$DesktopRailKt.INSTANCE;
                    function3 = ComposableSingletons$DesktopRailKt.lambda$1900807275;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1292679762, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.DesktopRail (DesktopRail.kt:67)");
                }
                this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                if (((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                    ChristmasNavPalette christmasNavPalette13 = ChristmasNavPalette.INSTANCE;
                    ChristmasNavPalette christmasNavPalette14 = ChristmasNavPalette.INSTANCE;
                    listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ChristmasNavPalette.m906getBarGradientTop0d7_KjU()), Color.box-impl(ChristmasNavPalette.m907getBarGradientBottom0d7_KjU())});
                } else {
                    listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4278979602L)), Color.box-impl(ColorKt.Color(4278519047L))});
                }
                List railGradient7 = listListOf;
                Modifier modifier$iv13 = PaddingKt.padding-qDBjuR0$default(BackgroundKt.background$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(modifier, RailWidth), 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, railGradient7, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), 0.0f, Dp.constructor-impl(20.0f), 0.0f, Dp.constructor-impl(12.0f), 5, (Object) null);
                Alignment.Horizontal horizontalAlignment$iv13 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv13 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv13, horizontalAlignment$iv13, $composer2, 54);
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
                ColumnScope $this$DesktopRail_u24lambda_u246 = ColumnScopeInstance.INSTANCE;
                Modifier modifier$iv14 = ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$DesktopRail_u24lambda_u246, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                Alignment.Horizontal horizontalAlignment$iv14 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv14 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                MeasurePolicy measurePolicy$iv14 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv14, horizontalAlignment$iv14, $composer2, 54);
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
                ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                $composer2.startReplaceGroup(1957644982);
                while (r0.hasNext()) {
                    zAreEqual = Intrinsics.areEqual(selectedId, item.getId());
                    zAreEqual2 = Intrinsics.areEqual(focusedId, item.getId());
                    if (($dirty & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2 | $composer2.changedInstance(item);
                    Object it$iv7 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv12 = () -> {
                            return DesktopRail$lambda$0$0$0$0$0(r0, r1);
                        };
                        item = item;
                        zAreEqual = zAreEqual;
                        zAreEqual2 = zAreEqual2;
                        $composer2.updateRememberedValue(value$iv12);
                        obj = value$iv12;
                    } else {
                        Object value$iv13 = () -> {
                            return DesktopRail$lambda$0$0$0$0$0(r0, r1);
                        };
                        item = item;
                        zAreEqual = zAreEqual;
                        zAreEqual2 = zAreEqual2;
                        $composer2.updateRememberedValue(value$iv13);
                        obj = value$iv13;
                    }
                    RailEntry(item, zAreEqual, zAreEqual2, (Function0) obj, $composer2, RailItem.$stable);
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                function3.invoke($this$DesktopRail_u24lambda_u246, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 12))));
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier8 = modifier;
                String str7 = focusedId;
                Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function10 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return DesktopRail$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i6 = $dirty;
        i7 = 196608;
        $dirty = i6 | i7;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 8) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 16) != 0) {
                focusedId = null;
            }
            if ((i & 32) != 0) {
                ComposableSingletons$DesktopRailKt composableSingletons$DesktopRailKt8 = ComposableSingletons$DesktopRailKt.INSTANCE;
                function3 = ComposableSingletons$DesktopRailKt.lambda$1900807275;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1292679762, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.DesktopRail (DesktopRail.kt:67)");
            }
            this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
            if (((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                ChristmasNavPalette christmasNavPalette15 = ChristmasNavPalette.INSTANCE;
                ChristmasNavPalette christmasNavPalette16 = ChristmasNavPalette.INSTANCE;
                listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ChristmasNavPalette.m906getBarGradientTop0d7_KjU()), Color.box-impl(ChristmasNavPalette.m907getBarGradientBottom0d7_KjU())});
            } else {
                listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4278979602L)), Color.box-impl(ColorKt.Color(4278519047L))});
            }
            List railGradient8 = listListOf;
            Modifier modifier$iv15 = PaddingKt.padding-qDBjuR0$default(BackgroundKt.background$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(modifier, RailWidth), 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, railGradient8, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), 0.0f, Dp.constructor-impl(20.0f), 0.0f, Dp.constructor-impl(12.0f), 5, (Object) null);
            Alignment.Horizontal horizontalAlignment$iv15 = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv15 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
            MeasurePolicy measurePolicy$iv15 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv15, horizontalAlignment$iv15, $composer2, 54);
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
            ColumnScope $this$DesktopRail_u24lambda_u247 = ColumnScopeInstance.INSTANCE;
            Modifier modifier$iv16 = ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$DesktopRail_u24lambda_u247, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            Alignment.Horizontal horizontalAlignment$iv16 = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv16 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
            MeasurePolicy measurePolicy$iv16 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv16, horizontalAlignment$iv16, $composer2, 54);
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
            ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(1957644982);
            while (r0.hasNext()) {
                zAreEqual = Intrinsics.areEqual(selectedId, item.getId());
                zAreEqual2 = Intrinsics.areEqual(focusedId, item.getId());
                if (($dirty & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2 | $composer2.changedInstance(item);
                Object it$iv8 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv14 = () -> {
                        return DesktopRail$lambda$0$0$0$0$0(r0, r1);
                    };
                    item = item;
                    zAreEqual = zAreEqual;
                    zAreEqual2 = zAreEqual2;
                    $composer2.updateRememberedValue(value$iv14);
                    obj = value$iv14;
                } else {
                    Object value$iv15 = () -> {
                        return DesktopRail$lambda$0$0$0$0$0(r0, r1);
                    };
                    item = item;
                    zAreEqual = zAreEqual;
                    zAreEqual2 = zAreEqual2;
                    $composer2.updateRememberedValue(value$iv15);
                    obj = value$iv15;
                }
                RailEntry(item, zAreEqual, zAreEqual2, (Function0) obj, $composer2, RailItem.$stable);
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            function3.invoke($this$DesktopRail_u24lambda_u247, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 12))));
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier9 = modifier;
            String str8 = focusedId;
            Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function11 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return DesktopRail$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Unit DesktopRail$lambda$0$0$0$0$0(Function1 $onSelect, RailItem $item) {
        $onSelect.invoke($item.getId());
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -469229, startOffset = 4201, endOffset = 8815)
    @Composable
    private static final void RailEntry(RailItem item, boolean selected, boolean keyboardFocused, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        long jM911getSelectedContent0d7_KjU;
        Object obj4;
        long jM912getUnselectedContent0d7_KjU;
        float f;
        float f2;
        Object obj5;
        Object obj6;
        Composer $composer2 = $composer.startRestartGroup(-469229);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(item) : $composer2.changedInstance(item) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(keyboardFocused) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if ($composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-469229, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.RailEntry (DesktopRail.kt:102)");
            }
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = BringIntoViewRequesterKt.BringIntoViewRequester();
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            BringIntoViewRequester reveal = (BringIntoViewRequester) obj;
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(IntSize.box-impl(IntSize.Companion.getZero-YbymL2g()), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            MutableState measuredSize$delegate = (MutableState) obj2;
            Boolean boolValueOf = Boolean.valueOf(selected);
            Boolean boolValueOf2 = Boolean.valueOf(keyboardFocused);
            IntSize intSize = IntSize.box-impl(RailEntry$lambda$2(measuredSize$delegate));
            boolean invalid$iv = (($dirty & 112) == 32) | (($dirty & 896) == 256) | $composer2.changedInstance(reveal);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (Function2) new DesktopRailKt$RailEntry$1$1(selected, keyboardFocused, reveal, measuredSize$delegate, null);
                boolValueOf = boolValueOf;
                boolValueOf2 = boolValueOf2;
                intSize = intSize;
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, intSize, (Function2) obj3, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 3)));
            CompositionLocal this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
            boolean christmasNav = ((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations();
            if (christmasNav) {
                $composer2.startReplaceGroup(-450912894);
                $composer2.endReplaceGroup();
                ChristmasNavPalette christmasNavPalette = ChristmasNavPalette.INSTANCE;
                jM911getSelectedContent0d7_KjU = ChristmasNavPalette.m911getSelectedContent0d7_KjU();
            } else {
                $composer2.startReplaceGroup(-450911398);
                long j = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU();
                $composer2.endReplaceGroup();
                jM911getSelectedContent0d7_KjU = j;
            }
            long accent = jM911getSelectedContent0d7_KjU;
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            InteractionSource interactionSource = (MutableInteractionSource) obj4;
            State hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6);
            String label = item.getLabel();
            if (selected) {
                if (christmasNav) {
                    ChristmasNavPalette christmasNavPalette2 = ChristmasNavPalette.INSTANCE;
                    jM912getUnselectedContent0d7_KjU = ChristmasNavPalette.m911getSelectedContent0d7_KjU();
                } else {
                    jM912getUnselectedContent0d7_KjU = Color.Companion.getWhite-0d7_KjU();
                }
            } else if (keyboardFocused) {
                jM912getUnselectedContent0d7_KjU = Color.Companion.getWhite-0d7_KjU();
            } else if (RailEntry$lambda$6(hovered$delegate)) {
                jM912getUnselectedContent0d7_KjU = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else if (christmasNav) {
                ChristmasNavPalette christmasNavPalette3 = ChristmasNavPalette.INSTANCE;
                jM912getUnselectedContent0d7_KjU = ChristmasNavPalette.m912getUnselectedContent0d7_KjU();
            } else {
                jM912getUnselectedContent0d7_KjU = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State tint$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(jM912getUnselectedContent0d7_KjU, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "railTint", (Function1) null, $composer2, 432, 8);
            if (selected || keyboardFocused) {
                f = Dp.constructor-impl(60.0f);
            } else {
                f = RailEntry$lambda$6(hovered$delegate) ? Dp.constructor-impl(44.0f) : Dp.constructor-impl(0.0f);
            }
            State pillWidth$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), "railPill", (Function1) null, $composer2, 384, 8);
            if (selected) {
                f2 = 0.22f;
            } else if (keyboardFocused) {
                f2 = 0.3f;
            } else {
                f2 = RailEntry$lambda$6(hovered$delegate) ? 0.08f : 0.0f;
            }
            State pillAlpha$delegate = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), 0.0f, "railPillAlpha", (Function1) null, $composer2, 3120, 20);
            State barHeight$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(selected ? Dp.constructor-impl(30.0f) : Dp.constructor-impl(0.0f), AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), "railBar", (Function1) null, $composer2, 384, 8);
            State lift$delegate = AnimateAsStateKt.animateFloatAsState(selected ? -1.5f : 0.0f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "railLift", (Function1) null, $composer2, 3072, 20);
            Modifier modifierBringIntoViewRequester = BringIntoViewRequesterKt.bringIntoViewRequester(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, RailWidth), Dp.constructor-impl(66.0f)), reveal);
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv5 = (v1) -> {
                    return RailEntry$lambda$12$0(r0, v1);
                };
                modifierBringIntoViewRequester = modifierBringIntoViewRequester;
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = objRememberedValue;
            }
            Modifier modifier$iv = SelectableKt.selectable-O2vRcR0$default(HoverableKt.hoverable$default(OnRemeasuredModifierKt.onSizeChanged(modifierBringIntoViewRequester, (Function1) obj5), interactionSource, false, 2, (Object) null), selected, interactionSource, (Indication) null, false, Role.box-impl(Role.Companion.getTab-o7Vup1c()), function0, 8, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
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
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(BoxScopeInstance.INSTANCE.align(Modifier.Companion, Alignment.Companion.getCenterStart()), Dp.constructor-impl(3.0f)), RailEntry$lambda$10(barHeight$delegate)), RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(0.0f, Dp.constructor-impl(3.0f), Dp.constructor-impl(3.0f), 0.0f, 9, (Object) null)), accent, (Shape) null, 2, (Object) null), $composer2, 0);
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Modifier modifier$iv2 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer2, 48);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            Modifier modifier$iv3 = SizeKt.width-3ABfNKs(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), Dp.constructor-impl(60.0f));
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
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
            BoxScope $this$RailEntry_u24lambda_u2413_u240_u240 = BoxScopeInstance.INSTANCE;
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, RailEntry$lambda$8(pillWidth$delegate)), Dp.constructor-impl(32.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f))), Color.copy-wmQWz5c$default(accent, RailEntry$lambda$9(pillAlpha$delegate), 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null).then(keyboardFocused ? BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(2.0f), Color.Companion.getWhite-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f))) : Modifier.Companion), $composer2, 0);
            ImageVector icon = item.getIcon();
            long jRailEntry$lambda$7 = RailEntry$lambda$7(tint$delegate);
            Modifier modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f));
            boolean invalid$iv2 = $composer2.changed(lift$delegate);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv6 = (v1) -> {
                    return RailEntry$lambda$13$0$0$0$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv5;
            }
            IconKt.Icon-ww6aTOc(icon, (String) null, GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj6), jRailEntry$lambda$7, $composer2, 48, 0);
            RailBadge badge = item.getBadge();
            if (badge == null) {
                $composer2.startReplaceGroup(718890890);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(718890891);
                RailBadgeView(badge, $this$RailEntry_u24lambda_u2413_u240_u240.align(Modifier.Companion, Alignment.Companion.getTopEnd()), $composer2, RailBadge.$stable, 0);
                Unit unit = Unit.INSTANCE;
                $composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            $composer2.endNode();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
            RailBadge badge2 = item.getBadge();
            Float progress = badge2 != null ? badge2.getProgress() : null;
            Float progress2 = progress;
            if (progress != null) {
                $composer2.startReplaceGroup(2059047091);
                Modifier modifier$iv4 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), Dp.constructor-impl(3.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), RangesKt.coerceIn(progress2.floatValue(), 0.05f, 1.0f)), accent, (Shape) null, 2, (Object) null), $composer2, 0);
                $composer2.endNode();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(3.0f)), $composer2, 6);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2059500683);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(label, (Modifier) null, RailEntry$lambda$7(tint$delegate), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, selected ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24576, 24576, 245674);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return RailEntry$lambda$14(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long RailEntry$lambda$2(MutableState<IntSize> mutableState) {
        return ((IntSize) ((State) mutableState).getValue()).unbox-impl();
    }

    private static final void RailEntry$lambda$3(MutableState<IntSize> mutableState, long j) {
        Object value$iv = IntSize.box-impl(j);
        mutableState.setValue(value$iv);
    }

    private static final boolean RailEntry$lambda$6(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final long RailEntry$lambda$7(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final float RailEntry$lambda$8(State<Dp> state) {
        return ((Dp) state.getValue()).unbox-impl();
    }

    private static final float RailEntry$lambda$9(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final float RailEntry$lambda$10(State<Dp> state) {
        return ((Dp) state.getValue()).unbox-impl();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:33:0x0093  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:42:0x010f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0185  */
    /* JADX WARN: Code duplicated, block: B:53:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:56:0x0206  */
    /* JADX WARN: Code duplicated, block: B:59:0x0217 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -395829914, startOffset = 8837, endOffset = 9581)
    @Composable
    private static final void RailBadgeView(RailBadge badge, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        Animatable pop;
        Integer numValueOf;
        boolean invalid$iv;
        Object obj2;
        Modifier modifier2;
        boolean invalid$iv2;
        Object obj3;
        Composer $composer2 = $composer.startRestartGroup(-395829914);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(badge) : $composer2.changedInstance(badge) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-395829914, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.RailBadgeView (DesktopRail.kt:211)");
                }
                long accent = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU();
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = AnimatableKt.Animatable$default(0.4f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                pop = (Animatable) obj;
                numValueOf = Integer.valueOf(badge.getCount());
                invalid$iv = $composer2.changedInstance(pop);
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (Function2) new DesktopRailKt$RailBadgeView$1$1(pop, null);
                    numValueOf = numValueOf;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                EffectsKt.LaunchedEffect(numValueOf, (Function2) obj2, $composer2, 0);
                String strValueOf = String.valueOf(badge.getCount());
                long j = Color.Companion.getWhite-0d7_KjU();
                long sp = TextUnitKt.getSp(10);
                FontWeight black = FontWeight.Companion.getBlack();
                modifier2 = modifier;
                invalid$iv2 = $composer2.changedInstance(pop);
                Object it$iv3 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = (v1) -> {
                        return RailBadgeView$lambda$2$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                TextKt.Text-Nvy7gAk(strValueOf, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj3), RoundedCornerShapeKt.RoundedCornerShape(50)), accent, (Shape) null, 2, (Object) null), Dp.constructor-impl(6.0f), Dp.constructor-impl(2.0f)), j, (TextAutoSize) null, sp, (FontStyle) null, black, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262056);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return RailBadgeView$lambda$3(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-395829914, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.RailBadgeView (DesktopRail.kt:211)");
            }
            long accent2 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU();
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv4 = AnimatableKt.Animatable$default(0.4f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv4);
                obj = value$iv4;
            } else {
                obj = it$iv;
            }
            pop = (Animatable) obj;
            numValueOf = Integer.valueOf(badge.getCount());
            invalid$iv = $composer2.changedInstance(pop);
            Object it$iv4 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv5 = (Function2) new DesktopRailKt$RailBadgeView$1$1(pop, null);
                numValueOf = numValueOf;
                $composer2.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            } else {
                Object value$iv6 = (Function2) new DesktopRailKt$RailBadgeView$1$1(pop, null);
                numValueOf = numValueOf;
                $composer2.updateRememberedValue(value$iv6);
                obj2 = value$iv6;
            }
            EffectsKt.LaunchedEffect(numValueOf, (Function2) obj2, $composer2, 0);
            String strValueOf2 = String.valueOf(badge.getCount());
            long j2 = Color.Companion.getWhite-0d7_KjU();
            long sp2 = TextUnitKt.getSp(10);
            FontWeight black2 = FontWeight.Companion.getBlack();
            modifier2 = modifier;
            invalid$iv2 = $composer2.changedInstance(pop);
            Object it$iv5 = $composer2.rememberedValue();
            if (!invalid$iv2) {
                Object value$iv7 = (v1) -> {
                    return RailBadgeView$lambda$2$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv7);
                obj3 = value$iv7;
            } else {
                Object value$iv8 = (v1) -> {
                    return RailBadgeView$lambda$2$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv8);
                obj3 = value$iv8;
            }
            TextKt.Text-Nvy7gAk(strValueOf2, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj3), RoundedCornerShapeKt.RoundedCornerShape(50)), accent2, (Shape) null, 2, (Object) null), Dp.constructor-impl(6.0f), Dp.constructor-impl(2.0f)), j2, (TextAutoSize) null, sp2, (FontStyle) null, black2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262056);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier4 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return RailBadgeView$lambda$3(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final Unit RailBadgeView$lambda$2$0(Animatable $pop, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(((Number) $pop.getValue()).floatValue());
        $this$graphicsLayer.setScaleY(((Number) $pop.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    private static final Unit RailEntry$lambda$12$0(MutableState $measuredSize$delegate, IntSize it) {
        $measuredSize$delegate.setValue(IntSize.box-impl(it.unbox-impl()));
        return Unit.INSTANCE;
    }

    private static final Unit RailEntry$lambda$13$0$0$0$0(State $lift$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setTranslationY(((Number) $lift$delegate.getValue()).floatValue());
        return Unit.INSTANCE;
    }
}
