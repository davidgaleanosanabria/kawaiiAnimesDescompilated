package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material.icons.rounded.SearchKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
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
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ResultsToolbar.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/ResultsToolbarKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\u001a£\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u0013\u001a\u00020\u000fH\u0001b\u0002\b\u0015b\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018¢\u0006\u0002\u0010\u0014\u001aw\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\b\b\u0002\u0010\u001f\u001a\u00020 H\u0003b\u0002\b\u0015b\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018¢\u0006\u0002\u0010!\u001aY\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000f2\b\b\u0002\u0010'\u001a\u00020\u000f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u0011H\u0003b\u0002\b\u0015b\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018¢\u0006\u0002\u0010)¨\u0006*²\u0006\n\u0010+\u001a\u00020,X\u008a\u0084\u0002²\u0006\n\u0010+\u001a\u00020,X\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020,X\u008a\u0084\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u0084\u0002"}, d2 = {"ResultsToolbar", "", "filters", "Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeFilters;", "focusedControl", "", "searchFocus", "Landroidx/compose/ui/focus/FocusRequester;", "typeLabel", "", "statusLabel", "yearLabel", "onQuery", "Lkotlin/Function1;", "onSearchFocus", "", "onLeaveSearch", "Lkotlin/Function0;", "onClickControl", "showAdvancedFilters", "(Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeFilters;ILandroidx/compose/ui/focus/FocusRequester;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;III)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SearchBox", "query", "focusedByKeys", "focus", "onFocus", "onLeave", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;ZLandroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ToolbarChip", "label", "value", "active", "focused", "icon", "onClick", "(Ljava/lang/String;Ljava/lang/String;ZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "ring", "Landroidx/compose/ui/graphics/Color;", "background", "scale", ""})
@SourceDebugExtension({"SMAP\nResultsToolbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResultsToolbar.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/ResultsToolbarKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,192:1\n142#2:193\n142#2:194\n142#2:223\n142#2:259\n142#2:260\n142#2:261\n142#2:290\n142#2:350\n142#2:357\n142#2:358\n142#2:387\n99#3,6:195\n106#3:257\n99#3,6:262\n106#3:343\n99#3,6:359\n106#3:391\n81#4,6:201\n88#4,6:216\n96#4:256\n81#4,6:268\n88#4,6:283\n81#4,6:301\n88#4,6:316\n96#4:338\n96#4:342\n81#4,6:365\n88#4,6:380\n96#4:390\n402#5,9:207\n411#5:222\n412#5,2:254\n402#5,9:274\n411#5:289\n402#5,9:307\n411#5:322\n412#5,2:336\n412#5,2:340\n402#5,9:371\n411#5:386\n412#5,2:388\n1047#6,6:224\n1047#6,6:230\n1047#6,6:236\n1047#6,6:242\n1047#6,6:248\n1047#6,6:324\n1047#6,6:330\n1047#6,6:344\n1047#6,6:351\n75#7:258\n75#7:323\n70#8:291\n67#8,9:292\n77#8:339\n85#9:392\n85#9:393\n85#9:394\n85#9:395\n*S KotlinDebug\n*F\n+ 1 ResultsToolbar.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/ResultsToolbarKt\n*L\n65#1:193\n66#1:194\n76#1:223\n110#1:259\n111#1:260\n113#1:261\n115#1:290\n179#1:350\n181#1:357\n182#1:358\n185#1:387\n64#1:195,6\n64#1:257\n106#1:262,6\n106#1:343\n171#1:359,6\n171#1:391\n64#1:201,6\n64#1:216,6\n64#1:256\n106#1:268,6\n106#1:283,6\n116#1:301,6\n116#1:316,6\n116#1:338\n106#1:342\n171#1:365,6\n171#1:380,6\n171#1:390\n64#1:207,9\n64#1:222\n64#1:254,2\n106#1:274,9\n106#1:289\n116#1:307,9\n116#1:322\n116#1:336,2\n106#1:340,2\n171#1:371,9\n171#1:386\n171#1:388,2\n78#1:224,6\n80#1:230,6\n81#1:236,6\n82#1:242,6\n85#1:248,6\n127#1:324,6\n128#1:330,6\n173#1:344,6\n180#1:351,6\n100#1:258\n122#1:323\n116#1:291\n116#1:292,9\n116#1:339\n101#1:392\n152#1:393\n157#1:394\n166#1:395\n*E\n"})
public final class ResultsToolbarKt {
    private static final Unit ResultsToolbar$lambda$1(AnimeFilters $filters, int $focusedControl, FocusRequester $searchFocus, String $typeLabel, String $statusLabel, String $yearLabel, Function1 $onQuery, Function1 $onSearchFocus, Function0 $onLeaveSearch, Function1 $onClickControl, boolean $showAdvancedFilters, int $$changed, int $$changed1, int $$default, Composer $composer, int $force) {
        ResultsToolbar($filters, $focusedControl, $searchFocus, $typeLabel, $statusLabel, $yearLabel, $onQuery, $onSearchFocus, $onLeaveSearch, $onClickControl, $showAdvancedFilters, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), RecomposeScopeImplKt.updateChangedFlags($$changed1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit SearchBox$lambda$2(String $query, boolean $focusedByKeys, FocusRequester $focus, Function1 $onQuery, Function1 $onFocus, Function0 $onLeave, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        SearchBox($query, $focusedByKeys, $focus, $onQuery, $onFocus, $onLeave, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ToolbarChip$lambda$6(String $label, String $value, boolean $active, boolean $focused, boolean $icon, Function0 $onClick, int $$changed, int $$default, Composer $composer, int $force) {
        ToolbarChip($label, $value, $active, $focused, $icon, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0299  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:105:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:108:0x0320  */
    /* JADX WARN: Code duplicated, block: B:109:0x0324  */
    /* JADX WARN: Code duplicated, block: B:112:0x0331  */
    /* JADX WARN: Code duplicated, block: B:113:0x0342  */
    /* JADX WARN: Code duplicated, block: B:116:0x0388  */
    /* JADX WARN: Code duplicated, block: B:117:0x038c  */
    /* JADX WARN: Code duplicated, block: B:120:0x039c  */
    /* JADX WARN: Code duplicated, block: B:121:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:127:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:131:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:133:0x0411  */
    /* JADX WARN: Code duplicated, block: B:134:0x0415  */
    /* JADX WARN: Code duplicated, block: B:137:0x041b  */
    /* JADX WARN: Code duplicated, block: B:138:0x041f  */
    /* JADX WARN: Code duplicated, block: B:141:0x042f  */
    /* JADX WARN: Code duplicated, block: B:142:0x0433  */
    /* JADX WARN: Code duplicated, block: B:148:0x0450  */
    /* JADX WARN: Code duplicated, block: B:152:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:153:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:156:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:157:0x04af  */
    /* JADX WARN: Code duplicated, block: B:160:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:161:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:167:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:171:0x0531  */
    /* JADX WARN: Code duplicated, block: B:172:0x0535  */
    /* JADX WARN: Code duplicated, block: B:175:0x053b  */
    /* JADX WARN: Code duplicated, block: B:176:0x053f  */
    /* JADX WARN: Code duplicated, block: B:179:0x054f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0553  */
    /* JADX WARN: Code duplicated, block: B:186:0x0570  */
    /* JADX WARN: Code duplicated, block: B:189:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:192:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:194:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:195:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:198:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:199:0x0601  */
    /* JADX WARN: Code duplicated, block: B:205:0x061e  */
    /* JADX WARN: Code duplicated, block: B:208:0x0661  */
    /* JADX WARN: Code duplicated, block: B:212:0x0681  */
    /* JADX WARN: Code duplicated, block: B:215:0x0693  */
    /* JADX WARN: Code duplicated, block: B:218:0x06b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:95:0x0201  */
    /* JADX WARN: Code duplicated, block: B:98:0x020a  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -480597450, startOffset = 2261, endOffset = 3910)
    @Composable
    public static final void ResultsToolbar(AnimeFilters filters, int focusedControl, FocusRequester searchFocus, String typeLabel, String statusLabel, String yearLabel, Function1<? super String, Unit> function1, Function1<? super Boolean, Unit> function2, Function0<Unit> function0, Function1<? super Integer, Unit> function3, boolean showAdvancedFilters, Composer $composer, int $changed, int $changed1, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        RowScope $this$ResultsToolbar_u24lambda_u240;
        boolean z2;
        Modifier modifierWeight$default;
        String str;
        String label;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean invalid$iv;
        Object obj;
        String str2;
        String str3;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean invalid$iv2;
        Object obj2;
        String str4;
        String str5;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean invalid$iv3;
        Object obj3;
        String str6;
        String str7;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean invalid$iv4;
        Object obj4;
        String str8;
        String str9;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean invalid$iv5;
        Object obj5;
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(searchFocus, "searchFocus");
        Intrinsics.checkNotNullParameter(typeLabel, "typeLabel");
        Intrinsics.checkNotNullParameter(statusLabel, "statusLabel");
        Intrinsics.checkNotNullParameter(yearLabel, "yearLabel");
        Intrinsics.checkNotNullParameter(function1, "onQuery");
        Intrinsics.checkNotNullParameter(function2, "onSearchFocus");
        Intrinsics.checkNotNullParameter(function0, "onLeaveSearch");
        Intrinsics.checkNotNullParameter(function3, "onClickControl");
        Composer $composer2 = $composer.startRestartGroup(-480597450);
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(filters) : $composer2.changedInstance(filters) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focusedControl) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(searchFocus) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(typeLabel) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(statusLabel) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(yearLabel) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 67108864 : 33554432;
        }
        if (($changed & 805306368) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 536870912 : 268435456;
        }
        if ((i & 1024) == 0) {
            if (($changed1 & 6) == 0) {
                i2 = $dirty1;
                i3 = $composer2.changed(showAdvancedFilters) ? 4 : 2;
            }
            if (($dirty & 306783379) == 306783378 || ($dirty1 & 3) != 2) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 1024) != 0) {
                    showAdvancedFilters = true;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-480597450, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.browse.ResultsToolbar (ResultsToolbar.kt:62)");
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(36.0f), Dp.constructor-impl(14.0f));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                $this$ResultsToolbar_u24lambda_u240 = RowScopeInstance.INSTANCE;
                String query = filters.getQuery();
                if (focusedControl == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (showAdvancedFilters) {
                    modifierWeight$default = SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(300.0f));
                } else {
                    modifierWeight$default = RowScope.weight$default($this$ResultsToolbar_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
                }
                SearchBox(query, z2, searchFocus, function1, function2, function0, modifierWeight$default, $composer2, (896 & $dirty) | (7168 & ($dirty >> 9)) | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)), 0);
                str = "Orden";
                label = filters.getSort().getLabel();
                z3 = false;
                if (focusedControl == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = false;
                if (($dirty & 1879048192) == 536870912) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                invalid$iv = z6;
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return ResultsToolbar$lambda$0$0$0(r0);
                    };
                    str = "Orden";
                    label = label;
                    z3 = false;
                    z4 = z4;
                    z5 = false;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                ToolbarChip(str, label, z3, z4, z5, (Function0) obj, $composer2, 390, 16);
                if (showAdvancedFilters) {
                    $composer2.startReplaceGroup(-1163565776);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1163947293);
                    str4 = "Tipo";
                    str5 = typeLabel;
                    if (filters.getType() != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (focusedControl == 2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = false;
                    if (($dirty & 1879048192) == 536870912) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    invalid$iv3 = z14;
                    Object it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = () -> {
                            return ResultsToolbar$lambda$0$1$0(r0);
                        };
                        str4 = "Tipo";
                        str5 = str5;
                        z11 = z11;
                        z12 = z12;
                        z13 = false;
                        $composer2.updateRememberedValue(value$iv2);
                        obj3 = value$iv2;
                    } else {
                        obj3 = it$iv2;
                    }
                    ToolbarChip(str4, str5, z11, z12, z13, (Function0) obj3, $composer2, 6 | (112 & ($dirty >> 6)), 16);
                    str6 = "Estado";
                    str7 = statusLabel;
                    if (filters.getStatus() != null) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (focusedControl == 3) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    z17 = false;
                    if (($dirty & 1879048192) == 536870912) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    invalid$iv4 = z18;
                    Object it$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv4 || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = () -> {
                            return ResultsToolbar$lambda$0$2$0(r0);
                        };
                        str6 = "Estado";
                        str7 = str7;
                        z15 = z15;
                        z16 = z16;
                        z17 = false;
                        $composer2.updateRememberedValue(value$iv3);
                        obj4 = value$iv3;
                    } else {
                        obj4 = it$iv3;
                    }
                    ToolbarChip(str6, str7, z15, z16, z17, (Function0) obj4, $composer2, 6 | (112 & ($dirty >> 9)), 16);
                    str8 = "Año";
                    str9 = yearLabel;
                    if (filters.getYear() != null) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    if (focusedControl == 4) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    z21 = false;
                    if (($dirty & 1879048192) == 536870912) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    invalid$iv5 = z22;
                    Object it$iv4 = $composer2.rememberedValue();
                    if (!invalid$iv5 || it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv4 = () -> {
                            return ResultsToolbar$lambda$0$3$0(r0);
                        };
                        str8 = "Año";
                        str9 = str9;
                        z19 = z19;
                        z20 = z20;
                        z21 = false;
                        $composer2.updateRememberedValue(value$iv4);
                        obj5 = value$iv4;
                    } else {
                        obj5 = it$iv4;
                    }
                    ToolbarChip(str8, str9, z19, z20, z21, (Function0) obj5, $composer2, 6 | (112 & ($dirty >> 12)), 16);
                    $composer2.endReplaceGroup();
                }
                if (filters.isActive()) {
                    $composer2.startReplaceGroup(-1163402096);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1163530870);
                    str2 = "Limpiar";
                    str3 = null;
                    z7 = false;
                    if (focusedControl == 5) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = true;
                    if (($dirty & 1879048192) == 536870912) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    invalid$iv2 = z10;
                    Object it$iv5 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv5 = () -> {
                            return ResultsToolbar$lambda$0$4$0(r0);
                        };
                        str2 = "Limpiar";
                        str3 = null;
                        z7 = false;
                        z8 = z8;
                        z9 = true;
                        $composer2.updateRememberedValue(value$iv5);
                        obj2 = value$iv5;
                    } else {
                        obj2 = it$iv5;
                    }
                    ToolbarChip(str2, str3, z7, z8, z9, (Function0) obj2, $composer2, 25014, 0);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z23 = showAdvancedFilters;
                scopeUpdateScopeEndRestartGroup.updateScope((v14, v15) -> {
                    return ResultsToolbar$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, v14, v15);
                });
            }
        }
        i2 = $dirty1;
        i3 = 6;
        $dirty1 = i2 | i3;
        if (($dirty & 306783379) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 1024) != 0) {
                showAdvancedFilters = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-480597450, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.browse.ResultsToolbar (ResultsToolbar.kt:62)");
            }
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(36.0f), Dp.constructor-impl(14.0f));
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            $this$ResultsToolbar_u24lambda_u240 = RowScopeInstance.INSTANCE;
            String query2 = filters.getQuery();
            if (focusedControl == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (showAdvancedFilters) {
                modifierWeight$default = SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(300.0f));
            } else {
                modifierWeight$default = RowScope.weight$default($this$ResultsToolbar_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
            }
            SearchBox(query2, z2, searchFocus, function1, function2, function0, modifierWeight$default, $composer2, (896 & $dirty) | (7168 & ($dirty >> 9)) | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)), 0);
            str = "Orden";
            label = filters.getSort().getLabel();
            z3 = false;
            if (focusedControl == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = false;
            if (($dirty & 1879048192) == 536870912) {
                z6 = true;
            } else {
                z6 = false;
            }
            invalid$iv = z6;
            Object it$iv6 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv6 = () -> {
                    return ResultsToolbar$lambda$0$0$0(r0);
                };
                str = "Orden";
                label = label;
                z3 = false;
                z4 = z4;
                z5 = false;
                $composer2.updateRememberedValue(value$iv6);
                obj = value$iv6;
            } else {
                Object value$iv7 = () -> {
                    return ResultsToolbar$lambda$0$0$0(r0);
                };
                str = "Orden";
                label = label;
                z3 = false;
                z4 = z4;
                z5 = false;
                $composer2.updateRememberedValue(value$iv7);
                obj = value$iv7;
            }
            ToolbarChip(str, label, z3, z4, z5, (Function0) obj, $composer2, 390, 16);
            if (showAdvancedFilters) {
                $composer2.startReplaceGroup(-1163565776);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1163947293);
                str4 = "Tipo";
                str5 = typeLabel;
                if (filters.getType() != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (focusedControl == 2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = false;
                if (($dirty & 1879048192) == 536870912) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                invalid$iv3 = z14;
                Object it$iv7 = $composer2.rememberedValue();
                if (!invalid$iv3) {
                    Object value$iv8 = () -> {
                        return ResultsToolbar$lambda$0$1$0(r0);
                    };
                    str4 = "Tipo";
                    str5 = str5;
                    z11 = z11;
                    z12 = z12;
                    z13 = false;
                    $composer2.updateRememberedValue(value$iv8);
                    obj3 = value$iv8;
                } else {
                    Object value$iv9 = () -> {
                        return ResultsToolbar$lambda$0$1$0(r0);
                    };
                    str4 = "Tipo";
                    str5 = str5;
                    z11 = z11;
                    z12 = z12;
                    z13 = false;
                    $composer2.updateRememberedValue(value$iv9);
                    obj3 = value$iv9;
                }
                ToolbarChip(str4, str5, z11, z12, z13, (Function0) obj3, $composer2, 6 | (112 & ($dirty >> 6)), 16);
                str6 = "Estado";
                str7 = statusLabel;
                if (filters.getStatus() != null) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (focusedControl == 3) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z17 = false;
                if (($dirty & 1879048192) == 536870912) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                invalid$iv4 = z18;
                Object it$iv8 = $composer2.rememberedValue();
                if (!invalid$iv4) {
                    Object value$iv10 = () -> {
                        return ResultsToolbar$lambda$0$2$0(r0);
                    };
                    str6 = "Estado";
                    str7 = str7;
                    z15 = z15;
                    z16 = z16;
                    z17 = false;
                    $composer2.updateRememberedValue(value$iv10);
                    obj4 = value$iv10;
                } else {
                    Object value$iv11 = () -> {
                        return ResultsToolbar$lambda$0$2$0(r0);
                    };
                    str6 = "Estado";
                    str7 = str7;
                    z15 = z15;
                    z16 = z16;
                    z17 = false;
                    $composer2.updateRememberedValue(value$iv11);
                    obj4 = value$iv11;
                }
                ToolbarChip(str6, str7, z15, z16, z17, (Function0) obj4, $composer2, 6 | (112 & ($dirty >> 9)), 16);
                str8 = "Año";
                str9 = yearLabel;
                if (filters.getYear() != null) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if (focusedControl == 4) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                z21 = false;
                if (($dirty & 1879048192) == 536870912) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                invalid$iv5 = z22;
                Object it$iv9 = $composer2.rememberedValue();
                if (!invalid$iv5) {
                    Object value$iv12 = () -> {
                        return ResultsToolbar$lambda$0$3$0(r0);
                    };
                    str8 = "Año";
                    str9 = str9;
                    z19 = z19;
                    z20 = z20;
                    z21 = false;
                    $composer2.updateRememberedValue(value$iv12);
                    obj5 = value$iv12;
                } else {
                    Object value$iv13 = () -> {
                        return ResultsToolbar$lambda$0$3$0(r0);
                    };
                    str8 = "Año";
                    str9 = str9;
                    z19 = z19;
                    z20 = z20;
                    z21 = false;
                    $composer2.updateRememberedValue(value$iv13);
                    obj5 = value$iv13;
                }
                ToolbarChip(str8, str9, z19, z20, z21, (Function0) obj5, $composer2, 6 | (112 & ($dirty >> 12)), 16);
                $composer2.endReplaceGroup();
            }
            if (filters.isActive()) {
                $composer2.startReplaceGroup(-1163402096);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1163530870);
                str2 = "Limpiar";
                str3 = null;
                z7 = false;
                if (focusedControl == 5) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = true;
                if (($dirty & 1879048192) == 536870912) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                invalid$iv2 = z10;
                Object it$iv10 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                    Object value$iv14 = () -> {
                        return ResultsToolbar$lambda$0$4$0(r0);
                    };
                    str2 = "Limpiar";
                    str3 = null;
                    z7 = false;
                    z8 = z8;
                    z9 = true;
                    $composer2.updateRememberedValue(value$iv14);
                    obj2 = value$iv14;
                } else {
                    Object value$iv15 = () -> {
                        return ResultsToolbar$lambda$0$4$0(r0);
                    };
                    str2 = "Limpiar";
                    str3 = null;
                    z7 = false;
                    z8 = z8;
                    z9 = true;
                    $composer2.updateRememberedValue(value$iv15);
                    obj2 = value$iv15;
                }
                ToolbarChip(str2, str3, z7, z8, z9, (Function0) obj2, $composer2, 25014, 0);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z24 = showAdvancedFilters;
            scopeUpdateScopeEndRestartGroup.updateScope((v14, v15) -> {
                return ResultsToolbar$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, v14, v15);
            });
        }
    }

    private static final Unit ResultsToolbar$lambda$0$0$0(Function1 $onClickControl) {
        $onClickControl.invoke(1);
        return Unit.INSTANCE;
    }

    private static final Unit ResultsToolbar$lambda$0$1$0(Function1 $onClickControl) {
        $onClickControl.invoke(2);
        return Unit.INSTANCE;
    }

    private static final Unit ResultsToolbar$lambda$0$2$0(Function1 $onClickControl) {
        $onClickControl.invoke(3);
        return Unit.INSTANCE;
    }

    private static final Unit ResultsToolbar$lambda$0$3$0(Function1 $onClickControl) {
        $onClickControl.invoke(4);
        return Unit.INSTANCE;
    }

    private static final Unit ResultsToolbar$lambda$0$4$0(Function1 $onClickControl) {
        $onClickControl.invoke(5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:102:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:107:0x0503  */
    /* JADX WARN: Code duplicated, block: B:111:0x053a  */
    /* JADX WARN: Code duplicated, block: B:112:0x053e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0553  */
    /* JADX WARN: Code duplicated, block: B:116:0x0557  */
    /* JADX WARN: Code duplicated, block: B:121:0x0574  */
    /* JADX WARN: Code duplicated, block: B:126:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:129:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:132:0x0619 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x010d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0111  */
    /* JADX WARN: Code duplicated, block: B:60:0x011e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0126  */
    /* JADX WARN: Code duplicated, block: B:65:0x0134  */
    /* JADX WARN: Code duplicated, block: B:68:0x015e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0167  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:80:0x0265  */
    /* JADX WARN: Code duplicated, block: B:83:0x0279  */
    /* JADX WARN: Code duplicated, block: B:84:0x0285  */
    /* JADX WARN: Code duplicated, block: B:87:0x0383  */
    /* JADX WARN: Code duplicated, block: B:90:0x0397  */
    /* JADX WARN: Code duplicated, block: B:91:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:94:0x040d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0411  */
    /* JADX WARN: Code duplicated, block: B:97:0x0415  */
    /* JADX WARN: Code duplicated, block: B:98:0x045a  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 944929700, startOffset = 3932, endOffset = 6438)
    @Composable
    private static final void SearchBox(String query, boolean focusedByKeys, FocusRequester focus, final Function1<? super String, Unit> function1, Function1<? super Boolean, Unit> function2, final Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final FocusManager focusManager;
        long j;
        float f;
        float f2;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        boolean z2;
        Modifier modifierFocusRequester;
        boolean z3;
        boolean invalid$iv;
        Object obj;
        Modifier modifierOnFocusChanged;
        boolean z4;
        boolean z5;
        boolean invalid$iv2;
        Object obj2;
        Composer $composer2 = $composer.startRestartGroup(944929700);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(query) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focusedByKeys) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(focus) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        if ((i & 64) == 0) {
            if (($changed & 1572864) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 1048576 : 524288;
            }
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 64) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(944929700, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.browse.SearchBox (ResultsToolbar.kt:98)");
                }
                CompositionLocal this_$iv = CompositionLocalsKt.getLocalFocusManager();
                focusManager = (FocusManager) $composer2.consume(this_$iv);
                if (focusedByKeys) {
                    j = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "searchRing", (Function1) null, $composer2, 432, 8);
                Modifier modifierClip = ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape(50));
                long j2 = Color.Companion.getWhite-0d7_KjU();
                if (focusedByKeys) {
                    f = 0.14f;
                } else {
                    f = 0.08f;
                }
                Modifier modifier2 = BackgroundKt.background-bw27NRU$default(modifierClip, Color.copy-wmQWz5c$default(j2, f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                if (focusedByKeys) {
                    f2 = Dp.constructor-impl(2.0f);
                } else {
                    f2 = Dp.constructor-impl(1.0f);
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(modifier2, f2, SearchBox$lambda$0(ring$delegate), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.constructor-impl(16.0f), Dp.constructor-impl(11.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                RowScope $this$SearchBox_u24lambda_u241 = RowScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 3504, 0);
                Modifier modifier$iv2 = RowScope.weight$default($this$SearchBox_u24lambda_u241, Modifier.Companion, 1.0f, false, 2, (Object) null);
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                if (query.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $composer2.startReplaceGroup(758971716);
                    TextKt.Text-Nvy7gAk("Escribe para buscar", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2053369364);
                    $composer2.endReplaceGroup();
                }
                CompositionLocal this_$iv2 = TextKt.getLocalTextStyle();
                TextStyle textStyleMerge = ((TextStyle) $composer2.consume(this_$iv2)).merge(new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null));
                Brush solidColor = new SolidColor(Color.Companion.getWhite-0d7_KjU(), (DefaultConstructorMarker) null);
                modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), focus);
                if (($dirty & 57344) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z3;
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (v1) -> {
                        return SearchBox$lambda$1$0$0$0(r0, v1);
                    };
                    modifierFocusRequester = modifierFocusRequester;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) obj);
                if (($dirty & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean zChangedInstance = z4 | $composer2.changedInstance(focusManager);
                if (($dirty & 458752) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv2 = zChangedInstance | z5;
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.ResultsToolbarKt$SearchBox$1$1$2$1
                        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                        private Boolean m942invokeZmokQxo(Object event) {
                            boolean z6;
                            Intrinsics.checkNotNullParameter(event, "event");
                            if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                                return Boolean.FALSE;
                            }
                            long j3 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                            if (Key.equals-impl0(j3, Key.Companion.getEscape-EK5gGoQ())) {
                                function1.invoke("");
                                FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                                function0.invoke();
                                z6 = true;
                            } else if (Key.equals-impl0(j3, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                                function0.invoke();
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            return Boolean.valueOf(z6);
                        }

                        /* JADX WARN: Code duplicated, block: B:14:0x0099  */
                        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            boolean z6;
                            Object obj3 = ((KeyEvent) p1).unbox-impl();
                            Intrinsics.checkNotNullParameter(obj3, "event");
                            if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj3), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                                long j3 = KeyEvent_desktopKt.getKey-ZmokQxo(obj3);
                                if (Key.equals-impl0(j3, Key.Companion.getEscape-EK5gGoQ())) {
                                    function1.invoke("");
                                    FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                                    function0.invoke();
                                    z6 = true;
                                } else if (Key.equals-impl0(j3, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                    FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                                    function0.invoke();
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                            } else {
                                z6 = false;
                            }
                            return Boolean.valueOf(z6);
                        }
                    };
                    modifierOnFocusChanged = modifierOnFocusChanged;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                BasicTextFieldKt.BasicTextField(query, function1, KeyInputModifierKt.onPreviewKeyEvent(modifierOnFocusChanged, (Function1) obj2), false, false, textStyleMerge, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor, (Function3) null, $composer2, 100663296 | (14 & $dirty) | (112 & ($dirty >> 6)), 24576, 48856);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return SearchBox$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i2 = $dirty;
        i3 = 1572864;
        $dirty = i2 | i3;
        if (($dirty & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 64) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(944929700, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.browse.SearchBox (ResultsToolbar.kt:98)");
            }
            CompositionLocal this_$iv3 = CompositionLocalsKt.getLocalFocusManager();
            focusManager = (FocusManager) $composer2.consume(this_$iv3);
            if (focusedByKeys) {
                j = Color.Companion.getWhite-0d7_KjU();
            } else {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State ring$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "searchRing", (Function1) null, $composer2, 432, 8);
            Modifier modifierClip2 = ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape(50));
            long j3 = Color.Companion.getWhite-0d7_KjU();
            if (focusedByKeys) {
                f = 0.14f;
            } else {
                f = 0.08f;
            }
            Modifier modifier4 = BackgroundKt.background-bw27NRU$default(modifierClip2, Color.copy-wmQWz5c$default(j3, f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            if (focusedByKeys) {
                f2 = Dp.constructor-impl(2.0f);
            } else {
                f2 = Dp.constructor-impl(1.0f);
            }
            Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(modifier4, f2, SearchBox$lambda$0(ring$delegate2), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.constructor-impl(16.0f), Dp.constructor-impl(11.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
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
            RowScope $this$SearchBox_u24lambda_u242 = RowScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 3504, 0);
            Modifier modifier$iv4 = RowScope.weight$default($this$SearchBox_u24lambda_u242, Modifier.Companion, 1.0f, false, 2, (Object) null);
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
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            if (query.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                $composer2.startReplaceGroup(758971716);
                TextKt.Text-Nvy7gAk("Escribe para buscar", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2053369364);
                $composer2.endReplaceGroup();
            }
            CompositionLocal this_$iv4 = TextKt.getLocalTextStyle();
            TextStyle textStyleMerge2 = ((TextStyle) $composer2.consume(this_$iv4)).merge(new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null));
            Brush solidColor2 = new SolidColor(Color.Companion.getWhite-0d7_KjU(), (DefaultConstructorMarker) null);
            modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), focus);
            if (($dirty & 57344) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            invalid$iv = z3;
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv3 = (v1) -> {
                    return SearchBox$lambda$1$0$0$0(r0, v1);
                };
                modifierFocusRequester = modifierFocusRequester;
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            } else {
                Object value$iv4 = (v1) -> {
                    return SearchBox$lambda$1$0$0$0(r0, v1);
                };
                modifierFocusRequester = modifierFocusRequester;
                $composer2.updateRememberedValue(value$iv4);
                obj = value$iv4;
            }
            modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) obj);
            if (($dirty & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean zChangedInstance2 = z4 | $composer2.changedInstance(focusManager);
            if (($dirty & 458752) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            invalid$iv2 = zChangedInstance2 | z5;
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv5 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.ResultsToolbarKt$SearchBox$1$1$2$1
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m942invokeZmokQxo(Object event) {
                        boolean z6;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        long j4 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                        if (Key.equals-impl0(j4, Key.Companion.getEscape-EK5gGoQ())) {
                            function1.invoke("");
                            FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                            function0.invoke();
                            z6 = true;
                        } else if (Key.equals-impl0(j4, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j4, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j4, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                            FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                            function0.invoke();
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        return Boolean.valueOf(z6);
                    }

                    /* JADX WARN: Code duplicated, block: B:14:0x0099  */
                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        boolean z6;
                        Object obj3 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj3, "event");
                        if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj3), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            long j4 = KeyEvent_desktopKt.getKey-ZmokQxo(obj3);
                            if (Key.equals-impl0(j4, Key.Companion.getEscape-EK5gGoQ())) {
                                function1.invoke("");
                                FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                                function0.invoke();
                                z6 = true;
                            } else if (Key.equals-impl0(j4, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j4, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j4, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                                function0.invoke();
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                        } else {
                            z6 = false;
                        }
                        return Boolean.valueOf(z6);
                    }
                };
                modifierOnFocusChanged = modifierOnFocusChanged;
                $composer2.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            } else {
                Object value$iv6 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.ResultsToolbarKt$SearchBox$1$1$2$1
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m942invokeZmokQxo(Object event) {
                        boolean z6;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        long j4 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                        if (Key.equals-impl0(j4, Key.Companion.getEscape-EK5gGoQ())) {
                            function1.invoke("");
                            FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                            function0.invoke();
                            z6 = true;
                        } else if (Key.equals-impl0(j4, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j4, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j4, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                            FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                            function0.invoke();
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        return Boolean.valueOf(z6);
                    }

                    /* JADX WARN: Code duplicated, block: B:14:0x0099  */
                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        boolean z6;
                        Object obj3 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj3, "event");
                        if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj3), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            long j4 = KeyEvent_desktopKt.getKey-ZmokQxo(obj3);
                            if (Key.equals-impl0(j4, Key.Companion.getEscape-EK5gGoQ())) {
                                function1.invoke("");
                                FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                                function0.invoke();
                                z6 = true;
                            } else if (Key.equals-impl0(j4, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j4, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j4, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                FocusManager.clearFocus$default(focusManager, false, 1, (Object) null);
                                function0.invoke();
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                        } else {
                            z6 = false;
                        }
                        return Boolean.valueOf(z6);
                    }
                };
                modifierOnFocusChanged = modifierOnFocusChanged;
                $composer2.updateRememberedValue(value$iv6);
                obj2 = value$iv6;
            }
            BasicTextFieldKt.BasicTextField(query, function1, KeyInputModifierKt.onPreviewKeyEvent(modifierOnFocusChanged, (Function1) obj2), false, false, textStyleMerge2, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor2, (Function3) null, $composer2, 100663296 | (14 & $dirty) | (112 & ($dirty >> 6)), 24576, 48856);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return SearchBox$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    private static final long SearchBox$lambda$0(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final Unit SearchBox$lambda$1$0$0$0(Function1 $onFocus, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $onFocus.invoke(Boolean.valueOf(it.isFocused()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:105:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:108:0x04ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:55:0x0107  */
    /* JADX WARN: Code duplicated, block: B:58:0x0110  */
    /* JADX WARN: Code duplicated, block: B:61:0x011e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0127  */
    /* JADX WARN: Code duplicated, block: B:65:0x014e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0162  */
    /* JADX WARN: Code duplicated, block: B:68:0x0166  */
    /* JADX WARN: Code duplicated, block: B:69:0x017a  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:82:0x0266  */
    /* JADX WARN: Code duplicated, block: B:83:0x027e  */
    /* JADX WARN: Code duplicated, block: B:86:0x030a  */
    /* JADX WARN: Code duplicated, block: B:89:0x031e  */
    /* JADX WARN: Code duplicated, block: B:90:0x032a  */
    /* JADX WARN: Code duplicated, block: B:93:0x038d  */
    /* JADX WARN: Code duplicated, block: B:94:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:97:0x042d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0484  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1047323988, startOffset = 6460, endOffset = 8351)
    @Composable
    private static final void ToolbarChip(String label, String value, boolean active, boolean focused, boolean icon, Function0<Unit> function0, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long j;
        long j2;
        float f;
        State scale$delegate;
        Modifier modifier;
        boolean invalid$iv;
        Object obj;
        Modifier modifier2;
        Object it$iv;
        Object obj2;
        Function0 factory$iv$iv$iv;
        int i4;
        Composer $composer2 = $composer.startRestartGroup(1047323988);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(value) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(active) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(focused) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(icon) ? 16384 : 8192;
            }
            if (($changed & 196608) == 0) {
                int i5 = $dirty;
                if ($composer2.changedInstance(function0)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
                $dirty = i5 | i4;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    icon = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1047323988, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.browse.ToolbarChip (ResultsToolbar.kt:150)");
                }
                if (focused) {
                    j = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j = Color.Companion.getTransparent-0d7_KjU();
                }
                State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipRing", (Function1) null, $composer2, 432, 8);
                if (active) {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else if (focused) {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                if (focused) {
                    f = 1.05f;
                } else {
                    f = 1.0f;
                }
                scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "chipScale", (Function1) null, $composer2, 3072, 20);
                modifier = Modifier.Companion;
                invalid$iv = $composer2.changed(scale$delegate);
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv = (v1) -> {
                        return ToolbarChip$lambda$3$0(r0, v1);
                    };
                    modifier = modifier;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv2;
                }
                modifier2 = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), RoundedCornerShapeKt.RoundedCornerShape(50)), ToolbarChip$lambda$1(background$delegate), (Shape) null, 2, (Object) null), Dp.constructor-impl(2.0f), ToolbarChip$lambda$0(ring$delegate), RoundedCornerShapeKt.RoundedCornerShape(50));
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv;
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(10.0f));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                if (icon) {
                    $composer2.startReplaceGroup(1920150473);
                    IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1920251378);
                    $composer2.endReplaceGroup();
                }
                TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 27648, 237482);
                if (value != null) {
                    $composer2.startReplaceGroup(1920437378);
                    TextKt.Text-Nvy7gAk(value, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & ($dirty >> 3)), 27648, 237482);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1920554930);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z2 = icon;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return ToolbarChip$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if (($changed & 196608) == 0) {
            int i6 = $dirty;
            if ($composer2.changedInstance(function0)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            $dirty = i6 | i4;
        }
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 16) != 0) {
                icon = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1047323988, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.browse.ToolbarChip (ResultsToolbar.kt:150)");
            }
            if (focused) {
                j = Color.Companion.getWhite-0d7_KjU();
            } else {
                j = Color.Companion.getTransparent-0d7_KjU();
            }
            State ring$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipRing", (Function1) null, $composer2, 432, 8);
            if (active) {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else if (focused) {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State background$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
            if (focused) {
                f = 1.05f;
            } else {
                f = 1.0f;
            }
            scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "chipScale", (Function1) null, $composer2, 3072, 20);
            modifier = Modifier.Companion;
            invalid$iv = $composer2.changed(scale$delegate);
            Object it$iv3 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv3 = (v1) -> {
                    return ToolbarChip$lambda$3$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            } else {
                Object value$iv4 = (v1) -> {
                    return ToolbarChip$lambda$3$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv4);
                obj = value$iv4;
            }
            modifier2 = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), RoundedCornerShapeKt.RoundedCornerShape(50)), ToolbarChip$lambda$1(background$delegate2), (Shape) null, 2, (Object) null), Dp.constructor-impl(2.0f), ToolbarChip$lambda$0(ring$delegate2), RoundedCornerShapeKt.RoundedCornerShape(50));
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv5 = InteractionSourceKt.MutableInteractionSource();
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            } else {
                obj2 = it$iv;
            }
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(10.0f));
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            if (icon) {
                $composer2.startReplaceGroup(1920150473);
                IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1920251378);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 27648, 237482);
            if (value != null) {
                $composer2.startReplaceGroup(1920437378);
                TextKt.Text-Nvy7gAk(value, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & ($dirty >> 3)), 27648, 237482);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1920554930);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z3 = icon;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return ToolbarChip$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final long ToolbarChip$lambda$0(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final long ToolbarChip$lambda$1(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final float ToolbarChip$lambda$2(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit ToolbarChip$lambda$3$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(ToolbarChip$lambda$2($scale$delegate));
        $this$graphicsLayer.setScaleY(ToolbarChip$lambda$2($scale$delegate));
        return Unit.INSTANCE;
    }
}
