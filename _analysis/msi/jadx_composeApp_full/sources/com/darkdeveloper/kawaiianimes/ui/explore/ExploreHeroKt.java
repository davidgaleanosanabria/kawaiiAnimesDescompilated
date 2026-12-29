package com.darkdeveloper.kawaiianimes.ui.explore;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.ArrowBackKt;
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
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenControlsKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ExploreHero.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ExploreHeroKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\u001au\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0001b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\u0002\u0010\u0010\u001a=\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0003b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\u0002\u0010\u001a\u001a \u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u001c²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u0084\u0002"}, d2 = {"ExploreHero", "", "category", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "visibleCount", "", "loading", "", "collapsed", "showTabs", "onSelect", "Lkotlin/Function1;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;IZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "CategoryTab", "label", "", "selected", "onClick", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "subtitle", "KawaiiAnimesKMP:composeApp", "progress", "", "background", "Landroidx/compose/ui/graphics/Color;"})
@SourceDebugExtension({"SMAP\nExploreHero.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExploreHero.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreHeroKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,110:1\n142#2:111\n142#2:112\n142#2:144\n142#2:178\n142#2:210\n142#2:219\n142#2:275\n87#3:113\n85#3,8:114\n87#3:179\n85#3,8:180\n94#3:214\n94#3:268\n81#4,6:122\n88#4,6:137\n81#4,6:156\n88#4,6:171\n81#4,6:188\n88#4,6:203\n96#4:213\n96#4:217\n81#4,6:231\n88#4,6:246\n96#4:263\n96#4:267\n402#5,9:128\n411#5:143\n402#5,9:162\n411#5:177\n402#5,9:194\n411#5:209\n412#5,2:211\n412#5,2:215\n402#5,9:237\n411#5:252\n412#5,2:261\n412#5,2:265\n99#6:145\n95#6,10:146\n106#6:218\n99#6:220\n95#6,10:221\n106#6:264\n2199#7:253\n2200#7:260\n1047#8,6:254\n1047#8,6:269\n85#9:276\n85#9:277\n*S KotlinDebug\n*F\n+ 1 ExploreHero.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreHeroKt\n*L\n52#1:111\n53#1:112\n55#1:144\n57#1:178\n61#1:210\n77#1:219\n104#1:275\n48#1:113\n48#1:114,8\n57#1:179\n57#1:180,8\n57#1:214\n48#1:268\n48#1:122,6\n48#1:137,6\n55#1:156,6\n55#1:171,6\n57#1:188,6\n57#1:203,6\n57#1:213\n55#1:217\n77#1:231,6\n77#1:246,6\n77#1:263\n48#1:267\n48#1:128,9\n48#1:143\n55#1:162,9\n55#1:177\n57#1:194,9\n57#1:209\n57#1:211,2\n55#1:215,2\n77#1:237,9\n77#1:252\n77#1:261,2\n48#1:265,2\n55#1:145\n55#1:146,10\n55#1:218\n77#1:220\n77#1:221,10\n77#1:264\n78#1:253\n78#1:260\n79#1:254,6\n103#1:269,6\n47#1:276\n88#1:277\n*E\n"})
public final class ExploreHeroKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit ExploreHero$lambda$2(ExploreCategory $category, int $visibleCount, boolean $loading, boolean $collapsed, boolean $showTabs, Function1 $onSelect, Function0 $onBack, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        ExploreHero($category, $visibleCount, $loading, $collapsed, $showTabs, $onSelect, $onBack, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit CategoryTab$lambda$2(String $label, boolean $selected, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        CategoryTab($label, $selected, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final float ExploreHero$lambda$0(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit ExploreHero$lambda$1$1$0$0$0(Function1 $onSelect, ExploreCategory $entry) {
        $onSelect.invoke($entry);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1111374, startOffset = 3793, endOffset = 4649)
    @Composable
    private static final void CategoryTab(String label, boolean selected, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-1111374);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1111374, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.CategoryTab (ExploreHero.kt:86)");
            }
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(selected ? ColorKt.Color(4293212469L) : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "tabBackground", (Function1) null, $composer2, 432, 8);
            long j = selected ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            long sp = TextUnitKt.getSp(14);
            FontWeight bold = selected ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium();
            Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), CategoryTab$lambda$0(background$delegate), (Shape) null, 2, (Object) null);
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            TextKt.Text-Nvy7gAk(label, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier, (MutableInteractionSource) obj, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(18.0f), Dp.constructor-impl(9.0f)), j, (TextAutoSize) null, sp, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & $dirty), 27648, 237480);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return CategoryTab$lambda$2(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final long CategoryTab$lambda$0(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final String subtitle(ExploreCategory category, int visibleCount, boolean loading) {
        if (loading) {
            ExploreCategories exploreCategories = ExploreCategories.INSTANCE;
            return ExploreCategories.subtitle(category);
        }
        ExploreCategories exploreCategories2 = ExploreCategories.INSTANCE;
        return ExploreCategories.subtitle(category) + " · " + visibleCount + " " + (visibleCount == 1 ? "anime" : "animes");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:101:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:104:0x052c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0531  */
    /* JADX WARN: Code duplicated, block: B:108:0x057c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0588  */
    /* JADX WARN: Code duplicated, block: B:111:0x0598  */
    /* JADX WARN: Code duplicated, block: B:112:0x059d  */
    /* JADX WARN: Code duplicated, block: B:116:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:117:0x0650  */
    /* JADX WARN: Code duplicated, block: B:120:0x066c  */
    /* JADX WARN: Code duplicated, block: B:122:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:125:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:126:0x0706  */
    /* JADX WARN: Code duplicated, block: B:130:0x078b  */
    /* JADX WARN: Code duplicated, block: B:132:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:133:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:136:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:137:0x07be  */
    /* JADX WARN: Code duplicated, block: B:142:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:146:0x0838  */
    /* JADX WARN: Code duplicated, block: B:150:0x0858  */
    /* JADX WARN: Code duplicated, block: B:153:0x086a  */
    /* JADX WARN: Code duplicated, block: B:156:0x0886 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0141  */
    /* JADX WARN: Code duplicated, block: B:64:0x0145  */
    /* JADX WARN: Code duplicated, block: B:67:0x0152  */
    /* JADX WARN: Code duplicated, block: B:69:0x015b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0169  */
    /* JADX WARN: Code duplicated, block: B:75:0x0177  */
    /* JADX WARN: Code duplicated, block: B:76:0x017b  */
    /* JADX WARN: Code duplicated, block: B:79:0x026c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0280  */
    /* JADX WARN: Code duplicated, block: B:83:0x028c  */
    /* JADX WARN: Code duplicated, block: B:86:0x035f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0373  */
    /* JADX WARN: Code duplicated, block: B:90:0x037f  */
    /* JADX WARN: Code duplicated, block: B:93:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:94:0x0420  */
    /* JADX WARN: Code duplicated, block: B:97:0x04a9  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -34235969, startOffset = 1622, endOffset = 3771)
    @Composable
    public static final void ExploreHero(ExploreCategory category, int visibleCount, boolean loading, boolean collapsed, boolean showTabs, Function1<? super ExploreCategory, Unit> function1, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float f;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        String displayName;
        String str;
        String strSubtitle;
        Function0 factory$iv$iv$iv4;
        String displayName2;
        boolean z2;
        boolean z3;
        boolean invalid$iv;
        Object obj;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(function1, "onSelect");
        Composer $composer2 = $composer.startRestartGroup(-34235969);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(category.ordinal()) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(visibleCount) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(loading) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(collapsed) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(showTabs) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 1048576 : 524288;
        }
        if ((i & 128) == 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 8388608 : 4194304;
            }
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 128) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-34235969, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreHero (ExploreHero.kt:45)");
                }
                if (collapsed) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                State progress$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(220, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "exploreHero", (Function1) null, $composer2, 3072, 20);
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4281015615L)), Color.box-impl(ColorKt.Color(4278782220L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(36.0f), DpKt.lerp-Md-fbLM(Dp.constructor-impl(10.0f), Dp.constructor-impl(24.0f), ExploreHero$lambda$0(progress$delegate)));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(DpKt.lerp-Md-fbLM(Dp.constructor-impl(8.0f), Dp.constructor-impl(16.0f), ExploreHero$lambda$0(progress$delegate)));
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
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                Modifier modifier$iv2 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                RowScope $this$ExploreHero_u24lambda_u241_u240 = RowScopeInstance.INSTANCE;
                if (function0 != null) {
                    $composer2.startReplaceGroup(-955365409);
                    DesktopScreenControlsKt.m968ControlChipRFMEUTM("Volver", function0, null, ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Esc", false, 0L, $composer2, 24582 | (112 & ($dirty >> 15)), 100);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-955263543);
                    $composer2.endReplaceGroup();
                }
                Modifier modifier$iv3 = RowScope.weight$default($this$ExploreHero_u24lambda_u241_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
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
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                if (showTabs) {
                    displayName = "Explorar";
                } else {
                    displayName = category.getDisplayName();
                }
                TextKt.Text-Nvy7gAk(displayName, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(DpKt.lerp-Md-fbLM(Dp.constructor-impl(24.0f), Dp.constructor-impl(40.0f), ExploreHero$lambda$0(progress$delegate))), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1573248, 0, 262058);
                if (loading) {
                    ExploreCategories exploreCategories = ExploreCategories.INSTANCE;
                    strSubtitle = ExploreCategories.subtitle(category);
                } else {
                    ExploreCategories exploreCategories2 = ExploreCategories.INSTANCE;
                    String strSubtitle2 = ExploreCategories.subtitle(category);
                    if (visibleCount == 1) {
                        str = "anime";
                    } else {
                        str = "animes";
                    }
                    strSubtitle = strSubtitle2 + " · " + visibleCount + " " + str;
                }
                TextKt.Text-Nvy7gAk(strSubtitle, AlphaKt.alpha(Modifier.Companion, ExploreHero$lambda$0(progress$delegate)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262120);
                $composer2.endNode();
                if (showTabs) {
                    $composer2.startReplaceGroup(-954586968);
                    KeyCapKt.KeyCap("Tab", null, 11.0f, $composer2, 390, 2);
                    TextKt.Text-Nvy7gAk("cambiar categoría", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-954432247);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (showTabs) {
                    $composer2.startReplaceGroup(1224159891);
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Modifier modifier$iv4 = Modifier.Companion;
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 6);
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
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
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    $composer2.startReplaceGroup(520370345);
                    ExploreCategory.Companion companion = ExploreCategory.INSTANCE;
                    for (ExploreCategory entry : ExploreCategory.Companion.getTabs()) {
                        displayName2 = entry.getDisplayName();
                        if (entry == category.getTabCategory()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (($dirty & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv = z3 | $composer2.changed(entry.ordinal());
                        Object it$iv = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = () -> {
                                return ExploreHero$lambda$1$1$0$0$0(r0, r1);
                            };
                            displayName2 = displayName2;
                            z2 = z2;
                            $composer2.updateRememberedValue(value$iv);
                            obj = value$iv;
                        } else {
                            obj = it$iv;
                        }
                        CategoryTab(displayName2, z2, (Function0) obj, $composer2, 0);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1224430893);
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
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return ExploreHero$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i2 = $dirty;
        i3 = User32.WS_CAPTION;
        $dirty = i2 | i3;
        if (($dirty & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 128) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-34235969, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreHero (ExploreHero.kt:45)");
            }
            if (collapsed) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            State progress$delegate2 = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(220, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "exploreHero", (Function1) null, $composer2, 3072, 20);
            Modifier modifier$iv5 = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4281015615L)), Color.box-impl(ColorKt.Color(4278782220L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(36.0f), DpKt.lerp-Md-fbLM(Dp.constructor-impl(10.0f), Dp.constructor-impl(24.0f), ExploreHero$lambda$0(progress$delegate2)));
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(DpKt.lerp-Md-fbLM(Dp.constructor-impl(8.0f), Dp.constructor-impl(16.0f), ExploreHero$lambda$0(progress$delegate2)));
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
            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            Modifier modifier$iv6 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 54);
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
            RowScope $this$ExploreHero_u24lambda_u241_u241 = RowScopeInstance.INSTANCE;
            if (function0 != null) {
                $composer2.startReplaceGroup(-955365409);
                DesktopScreenControlsKt.m968ControlChipRFMEUTM("Volver", function0, null, ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Esc", false, 0L, $composer2, 24582 | (112 & ($dirty >> 15)), 100);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-955263543);
                $composer2.endReplaceGroup();
            }
            Modifier modifier$iv7 = RowScope.weight$default($this$ExploreHero_u24lambda_u241_u241, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 6);
            int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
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
            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            if (showTabs) {
                displayName = "Explorar";
            } else {
                displayName = category.getDisplayName();
            }
            TextKt.Text-Nvy7gAk(displayName, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(DpKt.lerp-Md-fbLM(Dp.constructor-impl(24.0f), Dp.constructor-impl(40.0f), ExploreHero$lambda$0(progress$delegate2))), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1573248, 0, 262058);
            if (loading) {
                ExploreCategories exploreCategories3 = ExploreCategories.INSTANCE;
                strSubtitle = ExploreCategories.subtitle(category);
            } else {
                ExploreCategories exploreCategories4 = ExploreCategories.INSTANCE;
                String strSubtitle3 = ExploreCategories.subtitle(category);
                if (visibleCount == 1) {
                    str = "anime";
                } else {
                    str = "animes";
                }
                strSubtitle = strSubtitle3 + " · " + visibleCount + " " + str;
            }
            TextKt.Text-Nvy7gAk(strSubtitle, AlphaKt.alpha(Modifier.Companion, ExploreHero$lambda$0(progress$delegate2)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262120);
            $composer2.endNode();
            if (showTabs) {
                $composer2.startReplaceGroup(-954586968);
                KeyCapKt.KeyCap("Tab", null, 11.0f, $composer2, 390, 2);
                TextKt.Text-Nvy7gAk("cambiar categoría", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-954432247);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (showTabs) {
                $composer2.startReplaceGroup(1224159891);
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Modifier modifier$iv8 = Modifier.Companion;
                Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 6);
                int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                $composer2.startReplaceGroup(520370345);
                ExploreCategory.Companion companion2 = ExploreCategory.INSTANCE;
                while (r0.hasNext()) {
                    displayName2 = entry.getDisplayName();
                    if (entry == category.getTabCategory()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (($dirty & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z3 | $composer2.changed(entry.ordinal());
                    Object it$iv2 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv2 = () -> {
                            return ExploreHero$lambda$1$1$0$0$0(r0, r1);
                        };
                        displayName2 = displayName2;
                        z2 = z2;
                        $composer2.updateRememberedValue(value$iv2);
                        obj = value$iv2;
                    } else {
                        Object value$iv3 = () -> {
                            return ExploreHero$lambda$1$1$0$0$0(r0, r1);
                        };
                        displayName2 = displayName2;
                        z2 = z2;
                        $composer2.updateRememberedValue(value$iv3);
                        obj = value$iv3;
                    }
                    CategoryTab(displayName2, z2, (Function0) obj, $composer2, 0);
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1224430893);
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
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return ExploreHero$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }
}
