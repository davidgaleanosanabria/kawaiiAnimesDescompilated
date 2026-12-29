package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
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
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.SkikoMenu_skikoKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import androidx.compose.ui.window.PopupProperties;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.Iterator;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: FilterableGridHeader.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/FilterableGridHeaderKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000>\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007b\u0002\b\u0004¢\u0006\u0002\u0010\u0003\u001a\u0089\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\n\u001a\u00020\u00022\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007b\u0002\b\u0004b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0002\u0010\u0013¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u0010X\u008a\u008e\u0002"}, d2 = {"localizedLabel", "", "Lcom/darkdeveloper/kawaiianimes/ui/components/SortOption;", "(Lcom/darkdeveloper/kawaiianimes/ui/components/SortOption;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "Landroidx/compose/runtime/Composable;", "FilterableGridHeader", "", "searchQuery", "onSearchQueryChange", "Lkotlin/Function1;", "currentSort", "onSortChange", "sortOptions", "", "placeholder", "showSort", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/ui/components/SortOption;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "showSortMenu"})
@SourceDebugExtension({"SMAP\nFilterableGridHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterableGridHeader.kt\ncom/darkdeveloper/kawaiianimes/ui/components/FilterableGridHeaderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,222:1\n1047#2,6:223\n1047#2,6:229\n1047#2,6:333\n1047#2,6:381\n1047#2,6:389\n1047#2,6:407\n142#3:235\n142#3:236\n142#3:265\n142#3:266\n142#3:267\n142#3:331\n142#3:332\n142#3:339\n142#3:387\n142#3:388\n99#4,6:237\n99#4:299\n96#4,9:300\n106#4:343\n106#4:402\n81#5,6:243\n88#5,6:258\n81#5,6:277\n88#5,6:292\n81#5,6:309\n88#5,6:324\n96#5:342\n96#5:346\n81#5,6:359\n88#5,6:374\n96#5:397\n96#5:401\n402#6,9:249\n411#6:264\n402#6,9:283\n411#6:298\n402#6,9:315\n411#6:330\n412#6,2:340\n412#6,2:344\n402#6,9:365\n411#6:380\n412#6,2:395\n412#6,2:399\n70#7:268\n68#7,8:269\n77#7:347\n70#7:348\n66#7,10:349\n77#7:398\n85#8:403\n117#8,2:404\n2199#9:406\n2200#9:413\n*S KotlinDebug\n*F\n+ 1 FilterableGridHeader.kt\ncom/darkdeveloper/kawaiianimes/ui/components/FilterableGridHeaderKt\n*L\n105#1:223,6\n111#1:229,6\n167#1:333,6\n185#1:381,6\n200#1:389,6\n211#1:407,6\n116#1:235\n117#1:236\n124#1:265\n125#1:266\n127#1:267\n138#1:331\n152#1:332\n168#1:339\n187#1:387\n188#1:388\n113#1:237,6\n130#1:299\n130#1:300,9\n130#1:343\n113#1:402\n113#1:243,6\n113#1:258,6\n121#1:277,6\n121#1:292,6\n130#1:309,6\n130#1:324,6\n130#1:342\n121#1:346\n183#1:359,6\n183#1:374,6\n183#1:397\n113#1:401\n113#1:249,9\n113#1:264\n121#1:283,9\n121#1:298\n130#1:315,9\n130#1:330\n130#1:340,2\n121#1:344,2\n183#1:365,9\n183#1:380\n183#1:395,2\n113#1:399,2\n121#1:268\n121#1:269,8\n121#1:347\n183#1:348\n183#1:349,10\n183#1:398\n111#1:403\n111#1:404,2\n203#1:406\n203#1:413\n*E\n"})
public final class FilterableGridHeaderKt {

    /* JADX INFO: compiled from: FilterableGridHeader.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/FilterableGridHeaderKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SortOption.values().length];
            try {
                iArr[SortOption.NAME_ASC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SortOption.NAME_DESC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SortOption.RECENT_FIRST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SortOption.OLDEST_FIRST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SortOption.RATING_DESC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SortOption.RATING_ASC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SortOption.VIEWS_DESC.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SortOption.VIEWS_ASC.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SortOption.EPISODES_DESC.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SortOption.EPISODES_ASC.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Unit FilterableGridHeader$lambda$5(String $searchQuery, Function1 $onSearchQueryChange, SortOption $currentSort, Function1 $onSortChange, List $sortOptions, String $placeholder, boolean $showSort, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        FilterableGridHeader($searchQuery, $onSearchQueryChange, $currentSort, $onSortChange, $sortOptions, $placeholder, $showSort, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @FunctionKeyMeta(key = 1226335728, startOffset = 3214, endOffset = 4051)
    @Composable
    private static String localizedLabel(SortOption $this$localizedLabel, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter($this$localizedLabel, "<this>");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1226335728, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.localizedLabel (FilterableGridHeader.kt:74)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[$this$localizedLabel.ordinal()]) {
            case 1:
                $composer.startReplaceGroup(1687598206);
                String strStringResource = StringResourcesKt.stringResource(String1_commonMainKt.getSort_name_ascending(Res.string.INSTANCE), $composer, 0);
                $composer.endReplaceGroup();
                str = strStringResource;
                break;
            case 2:
                $composer.startReplaceGroup(1687600607);
                String strStringResource2 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_name_descending(Res.string.INSTANCE), $composer, 0);
                $composer.endReplaceGroup();
                str = strStringResource2;
                break;
            case 3:
                $composer.startReplaceGroup(1687603132);
                String strStringResource3 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_recent_first(Res.string.INSTANCE), $composer, 0);
                $composer.endReplaceGroup();
                str = strStringResource3;
                break;
            case 4:
                $composer.startReplaceGroup(1687605564);
                String strStringResource4 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_oldest_first(Res.string.INSTANCE), $composer, 0);
                $composer.endReplaceGroup();
                str = strStringResource4;
                break;
            case 5:
                $composer.startReplaceGroup(1687607969);
                String strStringResource5 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_rating_descending(Res.string.INSTANCE), $composer, 0);
                $composer.endReplaceGroup();
                str = strStringResource5;
                break;
            case 6:
                $composer.startReplaceGroup(1687610496);
                String strStringResource6 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_rating_ascending(Res.string.INSTANCE), $composer, 0);
                $composer.endReplaceGroup();
                str = strStringResource6;
                break;
            case 7:
                $composer.startReplaceGroup(1687612992);
                String strStringResource7 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_views_descending(Res.string.INSTANCE), $composer, 0);
                $composer.endReplaceGroup();
                str = strStringResource7;
                break;
            case 8:
                $composer.startReplaceGroup(1687615455);
                String strStringResource8 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_views_ascending(Res.string.INSTANCE), $composer, 0);
                $composer.endReplaceGroup();
                str = strStringResource8;
                break;
            case 9:
                $composer.startReplaceGroup(1687618019);
                String strStringResource9 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_episodes_descending(Res.string.INSTANCE), $composer, 0);
                $composer.endReplaceGroup();
                str = strStringResource9;
                break;
            case 10:
                $composer.startReplaceGroup(1687620674);
                String strStringResource10 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_episodes_ascending(Res.string.INSTANCE), $composer, 0);
                $composer.endReplaceGroup();
                str = strStringResource10;
                break;
            default:
                $composer.startReplaceGroup(1687597643);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0210  */
    /* JADX WARN: Code duplicated, block: B:106:0x0227  */
    /* JADX WARN: Code duplicated, block: B:109:0x0244  */
    /* JADX WARN: Code duplicated, block: B:112:0x0250  */
    /* JADX WARN: Code duplicated, block: B:121:0x028d  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:125:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:128:0x0350  */
    /* JADX WARN: Code duplicated, block: B:131:0x0364  */
    /* JADX WARN: Code duplicated, block: B:132:0x0370  */
    /* JADX WARN: Code duplicated, block: B:135:0x046a  */
    /* JADX WARN: Code duplicated, block: B:138:0x047e  */
    /* JADX WARN: Code duplicated, block: B:139:0x048a  */
    /* JADX WARN: Code duplicated, block: B:142:0x055a  */
    /* JADX WARN: Code duplicated, block: B:145:0x056e  */
    /* JADX WARN: Code duplicated, block: B:146:0x057a  */
    /* JADX WARN: Code duplicated, block: B:149:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:150:0x06be  */
    /* JADX WARN: Code duplicated, block: B:152:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:154:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:155:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:158:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:160:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:163:0x074d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0770  */
    /* JADX WARN: Code duplicated, block: B:168:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:171:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:172:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:175:0x0868  */
    /* JADX WARN: Code duplicated, block: B:176:0x087f  */
    /* JADX WARN: Code duplicated, block: B:179:0x08f6  */
    /* JADX WARN: Code duplicated, block: B:180:0x0915  */
    /* JADX WARN: Code duplicated, block: B:182:0x0967  */
    /* JADX WARN: Code duplicated, block: B:186:0x0987  */
    /* JADX WARN: Code duplicated, block: B:189:0x0999  */
    /* JADX WARN: Code duplicated, block: B:192:0x09b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x009f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:50:0x0102  */
    /* JADX WARN: Code duplicated, block: B:54:0x0110  */
    /* JADX WARN: Code duplicated, block: B:56:0x011a  */
    /* JADX WARN: Code duplicated, block: B:59:0x012b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0138  */
    /* JADX WARN: Code duplicated, block: B:64:0x013f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0147  */
    /* JADX WARN: Code duplicated, block: B:68:0x0155  */
    /* JADX WARN: Code duplicated, block: B:69:0x015a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0168  */
    /* JADX WARN: Code duplicated, block: B:74:0x016f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0177  */
    /* JADX WARN: Code duplicated, block: B:78:0x0185  */
    /* JADX WARN: Code duplicated, block: B:79:0x018a  */
    /* JADX WARN: Code duplicated, block: B:83:0x019b  */
    /* JADX WARN: Code duplicated, block: B:84:0x019f  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ff  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1583948438, startOffset = 4604, endOffset = 9271)
    @Composable
    public static final void FilterableGridHeader(String searchQuery, Function1<? super String, Unit> function1, SortOption currentSort, Function1<? super SortOption, Unit> function2, List<? extends SortOption> list, String placeholder, boolean showSort, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        Object it$iv2;
        Object obj2;
        State state;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        boolean z2;
        Function0 factory$iv$iv$iv4;
        Object it$iv3;
        Object obj3;
        boolean zBooleanValue;
        Object it$iv4;
        Object obj4;
        boolean z3;
        boolean invalid$iv;
        Object obj5;
        int i10;
        int i11;
        boolean zChangedInstance;
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        Intrinsics.checkNotNullParameter(function1, "onSearchQueryChange");
        Composer $composer2 = $composer.startRestartGroup(-1583948438);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(searchQuery) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(currentSort == null ? -1 : currentSort.ordinal()) ? 256 : 128;
            }
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i4 = $dirty;
                    if ($composer2.changedInstance(function2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                }
                if (($changed & 24576) == 0) {
                    int i12 = $dirty;
                    if ((i & 16) != 0) {
                        i11 = 8192;
                    } else {
                        if (($changed & 32768) == 0) {
                            zChangedInstance = $composer2.changed(list);
                        } else {
                            zChangedInstance = $composer2.changedInstance(list);
                        }
                        if (zChangedInstance) {
                            i11 = 16384;
                        } else {
                            i11 = 8192;
                        }
                    }
                    $dirty = i12 | i11;
                }
                if (($changed & 196608) == 0) {
                    int i13 = $dirty;
                    if ((i & 32) == 0 || !$composer2.changed(placeholder)) {
                        i10 = 65536;
                    } else {
                        i10 = 131072;
                    }
                    $dirty = i13 | i10;
                }
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i6 = $dirty;
                        if ($composer2.changed(showSort)) {
                            i7 = 1048576;
                        } else {
                            i7 = 524288;
                        }
                    }
                    if ((i & 128) != 0) {
                        if (($changed & User32.WS_CAPTION) == 0) {
                            i8 = $dirty;
                            if ($composer2.changed(modifier)) {
                                i9 = 8388608;
                            } else {
                                i9 = 4194304;
                            }
                        }
                        if (($dirty & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            $composer2.startDefaults();
                            if (($changed & 1) != 0 || $composer2.getDefaultsInvalid()) {
                                if ((i & 4) != 0) {
                                    currentSort = SortOption.RECENT_FIRST;
                                }
                                if ((i & 8) != 0) {
                                    it$iv = $composer2.rememberedValue();
                                    if (it$iv == Composer.Companion.getEmpty()) {
                                        Object value$iv = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                        $composer2.updateRememberedValue(value$iv);
                                        obj = value$iv;
                                    } else {
                                        obj = it$iv;
                                    }
                                    function2 = (Function1) obj;
                                }
                                if ((i & 16) != 0) {
                                    list = (List) SortOption.getEntries();
                                    $dirty &= -57345;
                                }
                                if ((i & 32) != 0) {
                                    placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                                    $dirty &= -458753;
                                }
                                if ((i & 64) != 0) {
                                    showSort = true;
                                }
                                if ((i & 128) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                                if ((i & 16) != 0) {
                                    $dirty &= -57345;
                                }
                                if ((i & 32) != 0) {
                                    $dirty &= -458753;
                                }
                            }
                            $composer2.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
                            }
                            it$iv2 = $composer2.rememberedValue();
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                                $composer2.updateRememberedValue(value$iv2);
                                obj2 = value$iv2;
                            } else {
                                obj2 = it$iv2;
                            }
                            state = (MutableState) obj2;
                            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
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
                            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
                            Alignment contentAlignment$iv = Alignment.Companion.getCenterStart();
                            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                            Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer2, 48);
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
                            RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u240 = RowScopeInstance.INSTANCE;
                            IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
                            String str = placeholder;
                            BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                                return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
                            }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
                            if (searchQuery.length() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                $composer2.startReplaceGroup(1402682864);
                                if (($dirty & 112) == 32) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                invalid$iv = z3;
                                Object it$iv5 = $composer2.rememberedValue();
                                if (!invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                                    Object value$iv3 = () -> {
                                        return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv3);
                                    obj5 = value$iv3;
                                } else {
                                    obj5 = it$iv5;
                                }
                                Modifier modifier2 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                                ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                                IconButtonKt.IconButton((Function0) obj5, modifier2, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(1403226790);
                                $composer2.endReplaceGroup();
                            }
                            $composer2.endNode();
                            $composer2.endNode();
                            if (showSort) {
                                $composer2.startReplaceGroup(1509976086);
                                Modifier modifier$iv4 = Modifier.Companion;
                                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                                it$iv3 = $composer2.rememberedValue();
                                if (it$iv3 == Composer.Companion.getEmpty()) {
                                    Object value$iv4 = () -> {
                                        return FilterableGridHeader$lambda$4$1$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv4);
                                    obj3 = value$iv4;
                                } else {
                                    obj3 = it$iv3;
                                }
                                Modifier modifier3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                                ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt2 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                                IconButtonKt.IconButton((Function0) obj3, modifier3, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                                zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                                it$iv4 = $composer2.rememberedValue();
                                if (it$iv4 == Composer.Companion.getEmpty()) {
                                    Object value$iv5 = () -> {
                                        return FilterableGridHeader$lambda$4$1$1$0(r0);
                                    };
                                    zBooleanValue = zBooleanValue;
                                    $composer2.updateRememberedValue(value$iv5);
                                    obj4 = value$iv5;
                                } else {
                                    obj4 = it$iv4;
                                }
                                List<? extends SortOption> list2 = list;
                                Function1<? super SortOption, Unit> function3 = function2;
                                SortOption sortOption = currentSort;
                                SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                                    return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                                }, $composer2, 54), $composer2, 48, 48, 1916);
                                $composer2.endNode();
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(1511457948);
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
                            SortOption sortOption2 = currentSort;
                            Function1<? super SortOption, Unit> function4 = function2;
                            List<? extends SortOption> list3 = list;
                            String str2 = placeholder;
                            boolean z4 = showSort;
                            Modifier modifier4 = modifier;
                            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                                return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                            });
                        }
                    }
                    i8 = $dirty;
                    i9 = User32.WS_CAPTION;
                    $dirty = i8 | i9;
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 4) != 0) {
                                currentSort = SortOption.RECENT_FIRST;
                            }
                            if ((i & 8) != 0) {
                                it$iv = $composer2.rememberedValue();
                                if (it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv6 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv6);
                                    obj = value$iv6;
                                } else {
                                    obj = it$iv;
                                }
                                function2 = (Function1) obj;
                            }
                            if ((i & 16) != 0) {
                                list = (List) SortOption.getEntries();
                                $dirty &= -57345;
                            }
                            if ((i & 32) != 0) {
                                placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                                $dirty &= -458753;
                            }
                            if ((i & 64) != 0) {
                                showSort = true;
                            }
                            if ((i & 128) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                        } else {
                            if ((i & 4) != 0) {
                                currentSort = SortOption.RECENT_FIRST;
                            }
                            if ((i & 8) != 0) {
                                it$iv = $composer2.rememberedValue();
                                if (it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv7 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv7);
                                    obj = value$iv7;
                                } else {
                                    obj = it$iv;
                                }
                                function2 = (Function1) obj;
                            }
                            if ((i & 16) != 0) {
                                list = (List) SortOption.getEntries();
                                $dirty &= -57345;
                            }
                            if ((i & 32) != 0) {
                                placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                                $dirty &= -458753;
                            }
                            if ((i & 64) != 0) {
                                showSort = true;
                            }
                            if ((i & 128) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
                        }
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv8 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv8);
                            obj2 = value$iv8;
                        } else {
                            obj2 = it$iv2;
                        }
                        state = (MutableState) obj2;
                        Modifier modifier$iv5 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv3, $composer2, 54);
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
                        Modifier modifier$iv6 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
                        Alignment contentAlignment$iv2 = Alignment.Companion.getCenterStart();
                        MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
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
                        BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                        Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                        Modifier modifier$iv7 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv4, $composer2, 48);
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
                        RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u241 = RowScopeInstance.INSTANCE;
                        IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
                        String str3 = placeholder;
                        BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                            return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
                        }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
                        if (searchQuery.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $composer2.startReplaceGroup(1402682864);
                            if (($dirty & 112) == 32) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            invalid$iv = z3;
                            Object it$iv6 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                Object value$iv9 = () -> {
                                    return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv9);
                                obj5 = value$iv9;
                            } else {
                                Object value$iv10 = () -> {
                                    return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv10);
                                obj5 = value$iv10;
                            }
                            Modifier modifier5 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                            ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt3 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                            IconButtonKt.IconButton((Function0) obj5, modifier5, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1403226790);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        $composer2.endNode();
                        if (showSort) {
                            $composer2.startReplaceGroup(1509976086);
                            Modifier modifier$iv8 = Modifier.Companion;
                            MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                            it$iv3 = $composer2.rememberedValue();
                            if (it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv11 = () -> {
                                    return FilterableGridHeader$lambda$4$1$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv11);
                                obj3 = value$iv11;
                            } else {
                                obj3 = it$iv3;
                            }
                            Modifier modifier6 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                            ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt4 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                            IconButtonKt.IconButton((Function0) obj3, modifier6, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                            zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                            it$iv4 = $composer2.rememberedValue();
                            if (it$iv4 == Composer.Companion.getEmpty()) {
                                Object value$iv12 = () -> {
                                    return FilterableGridHeader$lambda$4$1$1$0(r0);
                                };
                                zBooleanValue = zBooleanValue;
                                $composer2.updateRememberedValue(value$iv12);
                                obj4 = value$iv12;
                            } else {
                                obj4 = it$iv4;
                            }
                            List<? extends SortOption> list4 = list;
                            Function1<? super SortOption, Unit> function5 = function2;
                            SortOption sortOption3 = currentSort;
                            SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                                return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                            }, $composer2, 54), $composer2, 48, 48, 1916);
                            $composer2.endNode();
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1511457948);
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
                        SortOption sortOption4 = currentSort;
                        Function1<? super SortOption, Unit> function6 = function2;
                        List<? extends SortOption> list5 = list;
                        String str4 = placeholder;
                        boolean z5 = showSort;
                        Modifier modifier7 = modifier;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 1572864;
                $dirty = i6 | i7;
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(modifier)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 4) != 0) {
                                currentSort = SortOption.RECENT_FIRST;
                            }
                            if ((i & 8) != 0) {
                                it$iv = $composer2.rememberedValue();
                                if (it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv13 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv13);
                                    obj = value$iv13;
                                } else {
                                    obj = it$iv;
                                }
                                function2 = (Function1) obj;
                            }
                            if ((i & 16) != 0) {
                                list = (List) SortOption.getEntries();
                                $dirty &= -57345;
                            }
                            if ((i & 32) != 0) {
                                placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                                $dirty &= -458753;
                            }
                            if ((i & 64) != 0) {
                                showSort = true;
                            }
                            if ((i & 128) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                        } else {
                            if ((i & 4) != 0) {
                                currentSort = SortOption.RECENT_FIRST;
                            }
                            if ((i & 8) != 0) {
                                it$iv = $composer2.rememberedValue();
                                if (it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv14 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv14);
                                    obj = value$iv14;
                                } else {
                                    obj = it$iv;
                                }
                                function2 = (Function1) obj;
                            }
                            if ((i & 16) != 0) {
                                list = (List) SortOption.getEntries();
                                $dirty &= -57345;
                            }
                            if ((i & 32) != 0) {
                                placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                                $dirty &= -458753;
                            }
                            if ((i & 64) != 0) {
                                showSort = true;
                            }
                            if ((i & 128) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
                        }
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv15 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv15);
                            obj2 = value$iv15;
                        } else {
                            obj2 = it$iv2;
                        }
                        state = (MutableState) obj2;
                        Modifier modifier$iv9 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                        Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv5, $composer2, 54);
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
                        Modifier modifier$iv10 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
                        Alignment contentAlignment$iv3 = Alignment.Companion.getCenterStart();
                        MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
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
                        BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                        Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
                        Modifier modifier$iv11 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv6, $composer2, 48);
                        int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                        RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u242 = RowScopeInstance.INSTANCE;
                        IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
                        String str5 = placeholder;
                        BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u242, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                            return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
                        }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
                        if (searchQuery.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $composer2.startReplaceGroup(1402682864);
                            if (($dirty & 112) == 32) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            invalid$iv = z3;
                            Object it$iv7 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                Object value$iv16 = () -> {
                                    return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv16);
                                obj5 = value$iv16;
                            } else {
                                Object value$iv17 = () -> {
                                    return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv17);
                                obj5 = value$iv17;
                            }
                            Modifier modifier8 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                            ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt5 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                            IconButtonKt.IconButton((Function0) obj5, modifier8, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1403226790);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        $composer2.endNode();
                        if (showSort) {
                            $composer2.startReplaceGroup(1509976086);
                            Modifier modifier$iv12 = Modifier.Companion;
                            MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                            int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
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
                            Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                            BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                            it$iv3 = $composer2.rememberedValue();
                            if (it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv18 = () -> {
                                    return FilterableGridHeader$lambda$4$1$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv18);
                                obj3 = value$iv18;
                            } else {
                                obj3 = it$iv3;
                            }
                            Modifier modifier9 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                            ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt6 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                            IconButtonKt.IconButton((Function0) obj3, modifier9, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                            zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                            it$iv4 = $composer2.rememberedValue();
                            if (it$iv4 == Composer.Companion.getEmpty()) {
                                Object value$iv19 = () -> {
                                    return FilterableGridHeader$lambda$4$1$1$0(r0);
                                };
                                zBooleanValue = zBooleanValue;
                                $composer2.updateRememberedValue(value$iv19);
                                obj4 = value$iv19;
                            } else {
                                obj4 = it$iv4;
                            }
                            List<? extends SortOption> list6 = list;
                            Function1<? super SortOption, Unit> function7 = function2;
                            SortOption sortOption5 = currentSort;
                            SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                                return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                            }, $composer2, 54), $composer2, 48, 48, 1916);
                            $composer2.endNode();
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1511457948);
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
                        SortOption sortOption6 = currentSort;
                        Function1<? super SortOption, Unit> function8 = function2;
                        List<? extends SortOption> list7 = list;
                        String str6 = placeholder;
                        boolean z6 = showSort;
                        Modifier modifier10 = modifier;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i8 = $dirty;
                i9 = User32.WS_CAPTION;
                $dirty = i8 | i9;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 4) != 0) {
                            currentSort = SortOption.RECENT_FIRST;
                        }
                        if ((i & 8) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv110 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv110);
                                obj = value$iv110;
                            } else {
                                obj = it$iv;
                            }
                            function2 = (Function1) obj;
                        }
                        if ((i & 16) != 0) {
                            list = (List) SortOption.getEntries();
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                            $dirty &= -458753;
                        }
                        if ((i & 64) != 0) {
                            showSort = true;
                        }
                        if ((i & 128) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                    } else {
                        if ((i & 4) != 0) {
                            currentSort = SortOption.RECENT_FIRST;
                        }
                        if ((i & 8) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv111 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111);
                                obj = value$iv111;
                            } else {
                                obj = it$iv;
                            }
                            function2 = (Function1) obj;
                        }
                        if ((i & 16) != 0) {
                            list = (List) SortOption.getEntries();
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                            $dirty &= -458753;
                        }
                        if ((i & 64) != 0) {
                            showSort = true;
                        }
                        if ((i & 128) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
                    }
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv112 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv112);
                        obj2 = value$iv112;
                    } else {
                        obj2 = it$iv2;
                    }
                    state = (MutableState) obj2;
                    Modifier modifier$iv13 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv7, $composer2, 54);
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
                    Modifier modifier$iv14 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
                    Alignment contentAlignment$iv4 = Alignment.Companion.getCenterStart();
                    MeasurePolicy measurePolicy$iv14 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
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
                    BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv15 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv8, $composer2, 48);
                    int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv15);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, Integer.valueOf(compositeKeyHash$iv$iv15), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv15, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u243 = RowScopeInstance.INSTANCE;
                    IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
                    String str7 = placeholder;
                    BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u243, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                        return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
                    }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
                    if (searchQuery.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer2.startReplaceGroup(1402682864);
                        if (($dirty & 112) == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv = z3;
                        Object it$iv8 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv113 = () -> {
                                return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv113);
                            obj5 = value$iv113;
                        } else {
                            Object value$iv114 = () -> {
                                return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv114);
                            obj5 = value$iv114;
                        }
                        Modifier modifier11 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                        ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt7 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                        IconButtonKt.IconButton((Function0) obj5, modifier11, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1403226790);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    $composer2.endNode();
                    if (showSort) {
                        $composer2.startReplaceGroup(1509976086);
                        Modifier modifier$iv16 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv16 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer2, modifier$iv16);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv16 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, Integer.valueOf(compositeKeyHash$iv$iv16), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv16, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv115 = () -> {
                                return FilterableGridHeader$lambda$4$1$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv115);
                            obj3 = value$iv115;
                        } else {
                            obj3 = it$iv3;
                        }
                        Modifier modifier12 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                        ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt8 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                        IconButtonKt.IconButton((Function0) obj3, modifier12, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                        zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv116 = () -> {
                                return FilterableGridHeader$lambda$4$1$1$0(r0);
                            };
                            zBooleanValue = zBooleanValue;
                            $composer2.updateRememberedValue(value$iv116);
                            obj4 = value$iv116;
                        } else {
                            obj4 = it$iv4;
                        }
                        List<? extends SortOption> list8 = list;
                        Function1<? super SortOption, Unit> function9 = function2;
                        SortOption sortOption7 = currentSort;
                        SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                            return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                        }, $composer2, 54), $composer2, 48, 48, 1916);
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1511457948);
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
                    SortOption sortOption8 = currentSort;
                    Function1<? super SortOption, Unit> function10 = function2;
                    List<? extends SortOption> list9 = list;
                    String str8 = placeholder;
                    boolean z7 = showSort;
                    Modifier modifier13 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i4 = $dirty;
            i5 = 3072;
            $dirty = i4 | i5;
            if (($changed & 24576) == 0) {
                int i14 = $dirty;
                if ((i & 16) != 0) {
                    i11 = 8192;
                } else {
                    if (($changed & 32768) == 0) {
                        zChangedInstance = $composer2.changed(list);
                    } else {
                        zChangedInstance = $composer2.changedInstance(list);
                    }
                    if (zChangedInstance) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                }
                $dirty = i14 | i11;
            }
            if (($changed & 196608) == 0) {
                int i15 = $dirty;
                if ((i & 32) == 0) {
                    i10 = 65536;
                } else {
                    i10 = 65536;
                }
                $dirty = i15 | i10;
            }
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(showSort)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(modifier)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 4) != 0) {
                                currentSort = SortOption.RECENT_FIRST;
                            }
                            if ((i & 8) != 0) {
                                it$iv = $composer2.rememberedValue();
                                if (it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv117 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv117);
                                    obj = value$iv117;
                                } else {
                                    obj = it$iv;
                                }
                                function2 = (Function1) obj;
                            }
                            if ((i & 16) != 0) {
                                list = (List) SortOption.getEntries();
                                $dirty &= -57345;
                            }
                            if ((i & 32) != 0) {
                                placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                                $dirty &= -458753;
                            }
                            if ((i & 64) != 0) {
                                showSort = true;
                            }
                            if ((i & 128) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                        } else {
                            if ((i & 4) != 0) {
                                currentSort = SortOption.RECENT_FIRST;
                            }
                            if ((i & 8) != 0) {
                                it$iv = $composer2.rememberedValue();
                                if (it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv118 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv118);
                                    obj = value$iv118;
                                } else {
                                    obj = it$iv;
                                }
                                function2 = (Function1) obj;
                            }
                            if ((i & 16) != 0) {
                                list = (List) SortOption.getEntries();
                                $dirty &= -57345;
                            }
                            if ((i & 32) != 0) {
                                placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                                $dirty &= -458753;
                            }
                            if ((i & 64) != 0) {
                                showSort = true;
                            }
                            if ((i & 128) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
                        }
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv119 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv119);
                            obj2 = value$iv119;
                        } else {
                            obj2 = it$iv2;
                        }
                        state = (MutableState) obj2;
                        Modifier modifier$iv17 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                        Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv9 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv17 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv9, $composer2, 54);
                        int compositeKeyHash$iv$iv17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv17 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer2, modifier$iv17);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv17 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, measurePolicy$iv17, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, localMap$iv$iv17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, Integer.valueOf(compositeKeyHash$iv$iv17), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv17, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                        Modifier modifier$iv18 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
                        Alignment contentAlignment$iv5 = Alignment.Companion.getCenterStart();
                        MeasurePolicy measurePolicy$iv18 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                        int compositeKeyHash$iv$iv18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv18 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer2, modifier$iv18);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv18 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, measurePolicy$iv18, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, localMap$iv$iv18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, Integer.valueOf(compositeKeyHash$iv$iv18), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv18, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope9 = BoxScopeInstance.INSTANCE;
                        Alignment.Vertical verticalAlignment$iv10 = Alignment.Companion.getCenterVertically();
                        Modifier modifier$iv19 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        MeasurePolicy measurePolicy$iv19 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv10, $composer2, 48);
                        int compositeKeyHash$iv$iv19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv19 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer2, modifier$iv19);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv19 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, measurePolicy$iv19, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, localMap$iv$iv19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, Integer.valueOf(compositeKeyHash$iv$iv19), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv19, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, materialized$iv$iv19, ComposeUiNode.Companion.getSetModifier());
                        RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u244 = RowScopeInstance.INSTANCE;
                        IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
                        String str9 = placeholder;
                        BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u244, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                            return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
                        }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
                        if (searchQuery.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $composer2.startReplaceGroup(1402682864);
                            if (($dirty & 112) == 32) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            invalid$iv = z3;
                            Object it$iv9 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                Object value$iv1110 = () -> {
                                    return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv1110);
                                obj5 = value$iv1110;
                            } else {
                                Object value$iv1111 = () -> {
                                    return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv1111);
                                obj5 = value$iv1111;
                            }
                            Modifier modifier14 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                            ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt9 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                            IconButtonKt.IconButton((Function0) obj5, modifier14, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1403226790);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        $composer2.endNode();
                        if (showSort) {
                            $composer2.startReplaceGroup(1509976086);
                            Modifier modifier$iv110 = Modifier.Companion;
                            MeasurePolicy measurePolicy$iv110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                            int compositeKeyHash$iv$iv110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv110 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv110);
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
                            Composer $this$Layout_u24lambda_u240$iv$iv110 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, measurePolicy$iv110, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, localMap$iv$iv110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, Integer.valueOf(compositeKeyHash$iv$iv110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, materialized$iv$iv110, ComposeUiNode.Companion.getSetModifier());
                            BoxScope boxScope10 = BoxScopeInstance.INSTANCE;
                            it$iv3 = $composer2.rememberedValue();
                            if (it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv1112 = () -> {
                                    return FilterableGridHeader$lambda$4$1$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv1112);
                                obj3 = value$iv1112;
                            } else {
                                obj3 = it$iv3;
                            }
                            Modifier modifier15 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                            ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt10 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                            IconButtonKt.IconButton((Function0) obj3, modifier15, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                            zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                            it$iv4 = $composer2.rememberedValue();
                            if (it$iv4 == Composer.Companion.getEmpty()) {
                                Object value$iv1113 = () -> {
                                    return FilterableGridHeader$lambda$4$1$1$0(r0);
                                };
                                zBooleanValue = zBooleanValue;
                                $composer2.updateRememberedValue(value$iv1113);
                                obj4 = value$iv1113;
                            } else {
                                obj4 = it$iv4;
                            }
                            List<? extends SortOption> list10 = list;
                            Function1<? super SortOption, Unit> function11 = function2;
                            SortOption sortOption9 = currentSort;
                            SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                                return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                            }, $composer2, 54), $composer2, 48, 48, 1916);
                            $composer2.endNode();
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1511457948);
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
                        SortOption sortOption10 = currentSort;
                        Function1<? super SortOption, Unit> function12 = function2;
                        List<? extends SortOption> list11 = list;
                        String str10 = placeholder;
                        boolean z8 = showSort;
                        Modifier modifier16 = modifier;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i8 = $dirty;
                i9 = User32.WS_CAPTION;
                $dirty = i8 | i9;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 4) != 0) {
                            currentSort = SortOption.RECENT_FIRST;
                        }
                        if ((i & 8) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv1114 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv1114);
                                obj = value$iv1114;
                            } else {
                                obj = it$iv;
                            }
                            function2 = (Function1) obj;
                        }
                        if ((i & 16) != 0) {
                            list = (List) SortOption.getEntries();
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                            $dirty &= -458753;
                        }
                        if ((i & 64) != 0) {
                            showSort = true;
                        }
                        if ((i & 128) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                    } else {
                        if ((i & 4) != 0) {
                            currentSort = SortOption.RECENT_FIRST;
                        }
                        if ((i & 8) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv1115 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv1115);
                                obj = value$iv1115;
                            } else {
                                obj = it$iv;
                            }
                            function2 = (Function1) obj;
                        }
                        if ((i & 16) != 0) {
                            list = (List) SortOption.getEntries();
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                            $dirty &= -458753;
                        }
                        if ((i & 64) != 0) {
                            showSort = true;
                        }
                        if ((i & 128) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
                    }
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv1116 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1116);
                        obj2 = value$iv1116;
                    } else {
                        obj2 = it$iv2;
                    }
                    state = (MutableState) obj2;
                    Modifier modifier$iv111 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv11 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv11, $composer2, 54);
                    int compositeKeyHash$iv$iv111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv111 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv111 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, measurePolicy$iv111, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, localMap$iv$iv111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, Integer.valueOf(compositeKeyHash$iv$iv111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
                    Modifier modifier$iv112 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
                    Alignment contentAlignment$iv6 = Alignment.Companion.getCenterStart();
                    MeasurePolicy measurePolicy$iv112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                    int compositeKeyHash$iv$iv112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv112 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv112);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv112 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, measurePolicy$iv112, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, localMap$iv$iv112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, Integer.valueOf(compositeKeyHash$iv$iv112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, materialized$iv$iv112, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope11 = BoxScopeInstance.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv12 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv113 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    MeasurePolicy measurePolicy$iv113 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv12, $composer2, 48);
                    int compositeKeyHash$iv$iv113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv113 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv113);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv113 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, measurePolicy$iv113, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, localMap$iv$iv113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, Integer.valueOf(compositeKeyHash$iv$iv113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, materialized$iv$iv113, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u245 = RowScopeInstance.INSTANCE;
                    IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
                    String str11 = placeholder;
                    BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u245, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                        return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
                    }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
                    if (searchQuery.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer2.startReplaceGroup(1402682864);
                        if (($dirty & 112) == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv = z3;
                        Object it$iv10 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv1117 = () -> {
                                return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv1117);
                            obj5 = value$iv1117;
                        } else {
                            Object value$iv1118 = () -> {
                                return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv1118);
                            obj5 = value$iv1118;
                        }
                        Modifier modifier17 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                        ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt11 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                        IconButtonKt.IconButton((Function0) obj5, modifier17, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1403226790);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    $composer2.endNode();
                    if (showSort) {
                        $composer2.startReplaceGroup(1509976086);
                        Modifier modifier$iv114 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv114 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv114 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv114);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv114 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, measurePolicy$iv114, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, localMap$iv$iv114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, Integer.valueOf(compositeKeyHash$iv$iv114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, materialized$iv$iv114, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope12 = BoxScopeInstance.INSTANCE;
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv1119 = () -> {
                                return FilterableGridHeader$lambda$4$1$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv1119);
                            obj3 = value$iv1119;
                        } else {
                            obj3 = it$iv3;
                        }
                        Modifier modifier18 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                        ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt12 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                        IconButtonKt.IconButton((Function0) obj3, modifier18, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                        zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv11110 = () -> {
                                return FilterableGridHeader$lambda$4$1$1$0(r0);
                            };
                            zBooleanValue = zBooleanValue;
                            $composer2.updateRememberedValue(value$iv11110);
                            obj4 = value$iv11110;
                        } else {
                            obj4 = it$iv4;
                        }
                        List<? extends SortOption> list12 = list;
                        Function1<? super SortOption, Unit> function13 = function2;
                        SortOption sortOption11 = currentSort;
                        SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                            return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                        }, $composer2, 54), $composer2, 48, 48, 1916);
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1511457948);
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
                    SortOption sortOption12 = currentSort;
                    Function1<? super SortOption, Unit> function14 = function2;
                    List<? extends SortOption> list13 = list;
                    String str12 = placeholder;
                    boolean z9 = showSort;
                    Modifier modifier19 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i6 = $dirty;
            i7 = 1572864;
            $dirty = i6 | i7;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(modifier)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 4) != 0) {
                            currentSort = SortOption.RECENT_FIRST;
                        }
                        if ((i & 8) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv11111 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv11111);
                                obj = value$iv11111;
                            } else {
                                obj = it$iv;
                            }
                            function2 = (Function1) obj;
                        }
                        if ((i & 16) != 0) {
                            list = (List) SortOption.getEntries();
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                            $dirty &= -458753;
                        }
                        if ((i & 64) != 0) {
                            showSort = true;
                        }
                        if ((i & 128) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                    } else {
                        if ((i & 4) != 0) {
                            currentSort = SortOption.RECENT_FIRST;
                        }
                        if ((i & 8) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv11112 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv11112);
                                obj = value$iv11112;
                            } else {
                                obj = it$iv;
                            }
                            function2 = (Function1) obj;
                        }
                        if ((i & 16) != 0) {
                            list = (List) SortOption.getEntries();
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                            $dirty &= -458753;
                        }
                        if ((i & 64) != 0) {
                            showSort = true;
                        }
                        if ((i & 128) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
                    }
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv11113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv11113);
                        obj2 = value$iv11113;
                    } else {
                        obj2 = it$iv2;
                    }
                    state = (MutableState) obj2;
                    Modifier modifier$iv115 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv13 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv115 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv13, $composer2, 54);
                    int compositeKeyHash$iv$iv115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv115 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv115);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv115 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, measurePolicy$iv115, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, localMap$iv$iv115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, Integer.valueOf(compositeKeyHash$iv$iv115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
                    Modifier modifier$iv116 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
                    Alignment contentAlignment$iv7 = Alignment.Companion.getCenterStart();
                    MeasurePolicy measurePolicy$iv116 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                    int compositeKeyHash$iv$iv116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv116 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv116);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv116 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, measurePolicy$iv116, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, localMap$iv$iv116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, Integer.valueOf(compositeKeyHash$iv$iv116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, materialized$iv$iv116, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope13 = BoxScopeInstance.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv14 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv117 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    MeasurePolicy measurePolicy$iv117 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv14, $composer2, 48);
                    int compositeKeyHash$iv$iv117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv117 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv117);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv117 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, measurePolicy$iv117, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, localMap$iv$iv117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, Integer.valueOf(compositeKeyHash$iv$iv117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, materialized$iv$iv117, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u246 = RowScopeInstance.INSTANCE;
                    IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
                    String str13 = placeholder;
                    BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u246, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                        return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
                    }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
                    if (searchQuery.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer2.startReplaceGroup(1402682864);
                        if (($dirty & 112) == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv = z3;
                        Object it$iv11 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv11114 = () -> {
                                return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv11114);
                            obj5 = value$iv11114;
                        } else {
                            Object value$iv11115 = () -> {
                                return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv11115);
                            obj5 = value$iv11115;
                        }
                        Modifier modifier110 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                        ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt13 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                        IconButtonKt.IconButton((Function0) obj5, modifier110, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1403226790);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    $composer2.endNode();
                    if (showSort) {
                        $composer2.startReplaceGroup(1509976086);
                        Modifier modifier$iv118 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv118 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv118 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv118);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv118 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, measurePolicy$iv118, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, localMap$iv$iv118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, Integer.valueOf(compositeKeyHash$iv$iv118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, materialized$iv$iv118, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope14 = BoxScopeInstance.INSTANCE;
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv11116 = () -> {
                                return FilterableGridHeader$lambda$4$1$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv11116);
                            obj3 = value$iv11116;
                        } else {
                            obj3 = it$iv3;
                        }
                        Modifier modifier111 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                        ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt14 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                        IconButtonKt.IconButton((Function0) obj3, modifier111, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                        zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv11117 = () -> {
                                return FilterableGridHeader$lambda$4$1$1$0(r0);
                            };
                            zBooleanValue = zBooleanValue;
                            $composer2.updateRememberedValue(value$iv11117);
                            obj4 = value$iv11117;
                        } else {
                            obj4 = it$iv4;
                        }
                        List<? extends SortOption> list14 = list;
                        Function1<? super SortOption, Unit> function15 = function2;
                        SortOption sortOption13 = currentSort;
                        SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                            return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                        }, $composer2, 54), $composer2, 48, 48, 1916);
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1511457948);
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
                    SortOption sortOption14 = currentSort;
                    Function1<? super SortOption, Unit> function16 = function2;
                    List<? extends SortOption> list15 = list;
                    String str14 = placeholder;
                    boolean z10 = showSort;
                    Modifier modifier112 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i8 = $dirty;
            i9 = User32.WS_CAPTION;
            $dirty = i8 | i9;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 4) != 0) {
                        currentSort = SortOption.RECENT_FIRST;
                    }
                    if ((i & 8) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv11118 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv11118);
                            obj = value$iv11118;
                        } else {
                            obj = it$iv;
                        }
                        function2 = (Function1) obj;
                    }
                    if ((i & 16) != 0) {
                        list = (List) SortOption.getEntries();
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -458753;
                    }
                    if ((i & 64) != 0) {
                        showSort = true;
                    }
                    if ((i & 128) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                } else {
                    if ((i & 4) != 0) {
                        currentSort = SortOption.RECENT_FIRST;
                    }
                    if ((i & 8) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv11119 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv11119);
                            obj = value$iv11119;
                        } else {
                            obj = it$iv;
                        }
                        function2 = (Function1) obj;
                    }
                    if ((i & 16) != 0) {
                        list = (List) SortOption.getEntries();
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -458753;
                    }
                    if ((i & 64) != 0) {
                        showSort = true;
                    }
                    if ((i & 128) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
                }
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv111110 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv111110);
                    obj2 = value$iv111110;
                } else {
                    obj2 = it$iv2;
                }
                state = (MutableState) obj2;
                Modifier modifier$iv119 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv15 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv119 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv15, $composer2, 54);
                int compositeKeyHash$iv$iv119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv119 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv119);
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
                Composer $this$Layout_u24lambda_u240$iv$iv119 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, measurePolicy$iv119, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, localMap$iv$iv119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, Integer.valueOf(compositeKeyHash$iv$iv119), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, materialized$iv$iv119, ComposeUiNode.Companion.getSetModifier());
                Modifier modifier$iv1110 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
                Alignment contentAlignment$iv8 = Alignment.Companion.getCenterStart();
                MeasurePolicy measurePolicy$iv1110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                int compositeKeyHash$iv$iv1110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1110 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1110);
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
                Composer $this$Layout_u24lambda_u240$iv$iv1110 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, measurePolicy$iv1110, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, localMap$iv$iv1110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, Integer.valueOf(compositeKeyHash$iv$iv1110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, materialized$iv$iv1110, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope15 = BoxScopeInstance.INSTANCE;
                Alignment.Vertical verticalAlignment$iv16 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv1111 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicy$iv1111 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv16, $composer2, 48);
                int compositeKeyHash$iv$iv1111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1111 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111);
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
                Composer $this$Layout_u24lambda_u240$iv$iv1111 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, measurePolicy$iv1111, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, localMap$iv$iv1111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, Integer.valueOf(compositeKeyHash$iv$iv1111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, materialized$iv$iv1111, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u247 = RowScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
                String str15 = placeholder;
                BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u247, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                    return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
                }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
                if (searchQuery.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $composer2.startReplaceGroup(1402682864);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z3;
                    Object it$iv12 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv111111 = () -> {
                            return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv111111);
                        obj5 = value$iv111111;
                    } else {
                        Object value$iv111112 = () -> {
                            return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv111112);
                        obj5 = value$iv111112;
                    }
                    Modifier modifier113 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                    ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt15 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                    IconButtonKt.IconButton((Function0) obj5, modifier113, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1403226790);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                $composer2.endNode();
                if (showSort) {
                    $composer2.startReplaceGroup(1509976086);
                    Modifier modifier$iv1112 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv1112 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv1112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1112 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1112);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv1112 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, measurePolicy$iv1112, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, localMap$iv$iv1112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, Integer.valueOf(compositeKeyHash$iv$iv1112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, materialized$iv$iv1112, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope16 = BoxScopeInstance.INSTANCE;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv111113 = () -> {
                            return FilterableGridHeader$lambda$4$1$0$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv111113);
                        obj3 = value$iv111113;
                    } else {
                        obj3 = it$iv3;
                    }
                    Modifier modifier114 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                    ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt16 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                    IconButtonKt.IconButton((Function0) obj3, modifier114, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                    zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv111114 = () -> {
                            return FilterableGridHeader$lambda$4$1$1$0(r0);
                        };
                        zBooleanValue = zBooleanValue;
                        $composer2.updateRememberedValue(value$iv111114);
                        obj4 = value$iv111114;
                    } else {
                        obj4 = it$iv4;
                    }
                    List<? extends SortOption> list16 = list;
                    Function1<? super SortOption, Unit> function17 = function2;
                    SortOption sortOption15 = currentSort;
                    SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                        return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                    }, $composer2, 54), $composer2, 48, 48, 1916);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1511457948);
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
                SortOption sortOption16 = currentSort;
                Function1<? super SortOption, Unit> function18 = function2;
                List<? extends SortOption> list17 = list;
                String str16 = placeholder;
                boolean z11 = showSort;
                Modifier modifier115 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if ((i & 8) != 0) {
            if (($changed & 3072) == 0) {
                i4 = $dirty;
                if ($composer2.changedInstance(function2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
            }
            if (($changed & 24576) == 0) {
                int i16 = $dirty;
                if ((i & 16) != 0) {
                    i11 = 8192;
                } else {
                    if (($changed & 32768) == 0) {
                        zChangedInstance = $composer2.changed(list);
                    } else {
                        zChangedInstance = $composer2.changedInstance(list);
                    }
                    if (zChangedInstance) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                }
                $dirty = i16 | i11;
            }
            if (($changed & 196608) == 0) {
                int i17 = $dirty;
                if ((i & 32) == 0) {
                    i10 = 65536;
                } else {
                    i10 = 65536;
                }
                $dirty = i17 | i10;
            }
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(showSort)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(modifier)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 4) != 0) {
                                currentSort = SortOption.RECENT_FIRST;
                            }
                            if ((i & 8) != 0) {
                                it$iv = $composer2.rememberedValue();
                                if (it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv111115 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv111115);
                                    obj = value$iv111115;
                                } else {
                                    obj = it$iv;
                                }
                                function2 = (Function1) obj;
                            }
                            if ((i & 16) != 0) {
                                list = (List) SortOption.getEntries();
                                $dirty &= -57345;
                            }
                            if ((i & 32) != 0) {
                                placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                                $dirty &= -458753;
                            }
                            if ((i & 64) != 0) {
                                showSort = true;
                            }
                            if ((i & 128) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                        } else {
                            if ((i & 4) != 0) {
                                currentSort = SortOption.RECENT_FIRST;
                            }
                            if ((i & 8) != 0) {
                                it$iv = $composer2.rememberedValue();
                                if (it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv111116 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv111116);
                                    obj = value$iv111116;
                                } else {
                                    obj = it$iv;
                                }
                                function2 = (Function1) obj;
                            }
                            if ((i & 16) != 0) {
                                list = (List) SortOption.getEntries();
                                $dirty &= -57345;
                            }
                            if ((i & 32) != 0) {
                                placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                                $dirty &= -458753;
                            }
                            if ((i & 64) != 0) {
                                showSort = true;
                            }
                            if ((i & 128) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
                        }
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv111117 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv111117);
                            obj2 = value$iv111117;
                        } else {
                            obj2 = it$iv2;
                        }
                        state = (MutableState) obj2;
                        Modifier modifier$iv1113 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                        Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv17 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv1113 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, verticalAlignment$iv17, $composer2, 54);
                        int compositeKeyHash$iv$iv1113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv1113 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1113);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv1113 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1113, measurePolicy$iv1113, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1113, localMap$iv$iv1113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1113, Integer.valueOf(compositeKeyHash$iv$iv1113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1113, materialized$iv$iv1113, ComposeUiNode.Companion.getSetModifier());
                        Modifier modifier$iv1114 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
                        Alignment contentAlignment$iv9 = Alignment.Companion.getCenterStart();
                        MeasurePolicy measurePolicy$iv1114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
                        int compositeKeyHash$iv$iv1114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv1114 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1114);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv1114 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1114, measurePolicy$iv1114, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1114, localMap$iv$iv1114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1114, Integer.valueOf(compositeKeyHash$iv$iv1114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1114, materialized$iv$iv1114, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope17 = BoxScopeInstance.INSTANCE;
                        Alignment.Vertical verticalAlignment$iv18 = Alignment.Companion.getCenterVertically();
                        Modifier modifier$iv1115 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        MeasurePolicy measurePolicy$iv1115 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv18, $composer2, 48);
                        int compositeKeyHash$iv$iv1115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv1115 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1115);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv1115 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1115, measurePolicy$iv1115, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1115, localMap$iv$iv1115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1115, Integer.valueOf(compositeKeyHash$iv$iv1115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1115, materialized$iv$iv1115, ComposeUiNode.Companion.getSetModifier());
                        RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u248 = RowScopeInstance.INSTANCE;
                        IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
                        String str17 = placeholder;
                        BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u248, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                            return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
                        }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
                        if (searchQuery.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $composer2.startReplaceGroup(1402682864);
                            if (($dirty & 112) == 32) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            invalid$iv = z3;
                            Object it$iv13 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                Object value$iv111118 = () -> {
                                    return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv111118);
                                obj5 = value$iv111118;
                            } else {
                                Object value$iv111119 = () -> {
                                    return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv111119);
                                obj5 = value$iv111119;
                            }
                            Modifier modifier116 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                            ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt17 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                            IconButtonKt.IconButton((Function0) obj5, modifier116, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1403226790);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        $composer2.endNode();
                        if (showSort) {
                            $composer2.startReplaceGroup(1509976086);
                            Modifier modifier$iv1116 = Modifier.Companion;
                            MeasurePolicy measurePolicy$iv1116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                            int compositeKeyHash$iv$iv1116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv1116 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv1116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1116);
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
                            Composer $this$Layout_u24lambda_u240$iv$iv1116 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1116, measurePolicy$iv1116, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1116, localMap$iv$iv1116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1116, Integer.valueOf(compositeKeyHash$iv$iv1116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1116, materialized$iv$iv1116, ComposeUiNode.Companion.getSetModifier());
                            BoxScope boxScope18 = BoxScopeInstance.INSTANCE;
                            it$iv3 = $composer2.rememberedValue();
                            if (it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv1111110 = () -> {
                                    return FilterableGridHeader$lambda$4$1$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv1111110);
                                obj3 = value$iv1111110;
                            } else {
                                obj3 = it$iv3;
                            }
                            Modifier modifier117 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                            ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt18 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                            IconButtonKt.IconButton((Function0) obj3, modifier117, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                            zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                            it$iv4 = $composer2.rememberedValue();
                            if (it$iv4 == Composer.Companion.getEmpty()) {
                                Object value$iv1111111 = () -> {
                                    return FilterableGridHeader$lambda$4$1$1$0(r0);
                                };
                                zBooleanValue = zBooleanValue;
                                $composer2.updateRememberedValue(value$iv1111111);
                                obj4 = value$iv1111111;
                            } else {
                                obj4 = it$iv4;
                            }
                            List<? extends SortOption> list18 = list;
                            Function1<? super SortOption, Unit> function19 = function2;
                            SortOption sortOption17 = currentSort;
                            SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                                return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                            }, $composer2, 54), $composer2, 48, 48, 1916);
                            $composer2.endNode();
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1511457948);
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
                        SortOption sortOption18 = currentSort;
                        Function1<? super SortOption, Unit> function110 = function2;
                        List<? extends SortOption> list19 = list;
                        String str18 = placeholder;
                        boolean z12 = showSort;
                        Modifier modifier118 = modifier;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i8 = $dirty;
                i9 = User32.WS_CAPTION;
                $dirty = i8 | i9;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 4) != 0) {
                            currentSort = SortOption.RECENT_FIRST;
                        }
                        if ((i & 8) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv1111112 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv1111112);
                                obj = value$iv1111112;
                            } else {
                                obj = it$iv;
                            }
                            function2 = (Function1) obj;
                        }
                        if ((i & 16) != 0) {
                            list = (List) SortOption.getEntries();
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                            $dirty &= -458753;
                        }
                        if ((i & 64) != 0) {
                            showSort = true;
                        }
                        if ((i & 128) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                    } else {
                        if ((i & 4) != 0) {
                            currentSort = SortOption.RECENT_FIRST;
                        }
                        if ((i & 8) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv1111113 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv1111113);
                                obj = value$iv1111113;
                            } else {
                                obj = it$iv;
                            }
                            function2 = (Function1) obj;
                        }
                        if ((i & 16) != 0) {
                            list = (List) SortOption.getEntries();
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                            $dirty &= -458753;
                        }
                        if ((i & 64) != 0) {
                            showSort = true;
                        }
                        if ((i & 128) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
                    }
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv1111114 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1111114);
                        obj2 = value$iv1111114;
                    } else {
                        obj2 = it$iv2;
                    }
                    state = (MutableState) obj2;
                    Modifier modifier$iv1117 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv19 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv1117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, verticalAlignment$iv19, $composer2, 54);
                    int compositeKeyHash$iv$iv1117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1117 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1117);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv1117 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1117, measurePolicy$iv1117, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1117, localMap$iv$iv1117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1117, Integer.valueOf(compositeKeyHash$iv$iv1117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1117, materialized$iv$iv1117, ComposeUiNode.Companion.getSetModifier());
                    Modifier modifier$iv1118 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
                    Alignment contentAlignment$iv10 = Alignment.Companion.getCenterStart();
                    MeasurePolicy measurePolicy$iv1118 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv10, false);
                    int compositeKeyHash$iv$iv1118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1118 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1118);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv1118 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1118, measurePolicy$iv1118, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1118, localMap$iv$iv1118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1118, Integer.valueOf(compositeKeyHash$iv$iv1118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1118, materialized$iv$iv1118, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope19 = BoxScopeInstance.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv110 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv1119 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    MeasurePolicy measurePolicy$iv1119 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv110, $composer2, 48);
                    int compositeKeyHash$iv$iv1119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1119 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1119);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv1119 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1119, measurePolicy$iv1119, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1119, localMap$iv$iv1119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1119, Integer.valueOf(compositeKeyHash$iv$iv1119), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1119, materialized$iv$iv1119, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u249 = RowScopeInstance.INSTANCE;
                    IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
                    String str19 = placeholder;
                    BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u249, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                        return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
                    }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
                    if (searchQuery.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer2.startReplaceGroup(1402682864);
                        if (($dirty & 112) == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv = z3;
                        Object it$iv14 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv1111115 = () -> {
                                return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv1111115);
                            obj5 = value$iv1111115;
                        } else {
                            Object value$iv1111116 = () -> {
                                return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv1111116);
                            obj5 = value$iv1111116;
                        }
                        Modifier modifier119 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                        ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt19 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                        IconButtonKt.IconButton((Function0) obj5, modifier119, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1403226790);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    $composer2.endNode();
                    if (showSort) {
                        $composer2.startReplaceGroup(1509976086);
                        Modifier modifier$iv11110 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv11110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv11110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv11110 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11110);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv11110 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11110, measurePolicy$iv11110, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11110, localMap$iv$iv11110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11110, Integer.valueOf(compositeKeyHash$iv$iv11110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11110, materialized$iv$iv11110, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope110 = BoxScopeInstance.INSTANCE;
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv1111117 = () -> {
                                return FilterableGridHeader$lambda$4$1$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv1111117);
                            obj3 = value$iv1111117;
                        } else {
                            obj3 = it$iv3;
                        }
                        Modifier modifier1110 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                        ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt110 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                        IconButtonKt.IconButton((Function0) obj3, modifier1110, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                        zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv1111118 = () -> {
                                return FilterableGridHeader$lambda$4$1$1$0(r0);
                            };
                            zBooleanValue = zBooleanValue;
                            $composer2.updateRememberedValue(value$iv1111118);
                            obj4 = value$iv1111118;
                        } else {
                            obj4 = it$iv4;
                        }
                        List<? extends SortOption> list110 = list;
                        Function1<? super SortOption, Unit> function111 = function2;
                        SortOption sortOption19 = currentSort;
                        SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                            return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                        }, $composer2, 54), $composer2, 48, 48, 1916);
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1511457948);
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
                    SortOption sortOption110 = currentSort;
                    Function1<? super SortOption, Unit> function112 = function2;
                    List<? extends SortOption> list111 = list;
                    String str110 = placeholder;
                    boolean z13 = showSort;
                    Modifier modifier1111 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i6 = $dirty;
            i7 = 1572864;
            $dirty = i6 | i7;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(modifier)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 4) != 0) {
                            currentSort = SortOption.RECENT_FIRST;
                        }
                        if ((i & 8) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv1111119 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv1111119);
                                obj = value$iv1111119;
                            } else {
                                obj = it$iv;
                            }
                            function2 = (Function1) obj;
                        }
                        if ((i & 16) != 0) {
                            list = (List) SortOption.getEntries();
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                            $dirty &= -458753;
                        }
                        if ((i & 64) != 0) {
                            showSort = true;
                        }
                        if ((i & 128) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                    } else {
                        if ((i & 4) != 0) {
                            currentSort = SortOption.RECENT_FIRST;
                        }
                        if ((i & 8) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv11111110 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv11111110);
                                obj = value$iv11111110;
                            } else {
                                obj = it$iv;
                            }
                            function2 = (Function1) obj;
                        }
                        if ((i & 16) != 0) {
                            list = (List) SortOption.getEntries();
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                            $dirty &= -458753;
                        }
                        if ((i & 64) != 0) {
                            showSort = true;
                        }
                        if ((i & 128) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
                    }
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv11111111 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv11111111);
                        obj2 = value$iv11111111;
                    } else {
                        obj2 = it$iv2;
                    }
                    state = (MutableState) obj2;
                    Modifier modifier$iv11111 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv11 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv111 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv11111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11, verticalAlignment$iv111, $composer2, 54);
                    int compositeKeyHash$iv$iv11111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11111 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11111);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv11111 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111, measurePolicy$iv11111, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111, localMap$iv$iv11111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111, Integer.valueOf(compositeKeyHash$iv$iv11111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111, materialized$iv$iv11111, ComposeUiNode.Companion.getSetModifier());
                    Modifier modifier$iv11112 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
                    Alignment contentAlignment$iv11 = Alignment.Companion.getCenterStart();
                    MeasurePolicy measurePolicy$iv11112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv11, false);
                    int compositeKeyHash$iv$iv11112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11112 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11112);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv11112 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11112, measurePolicy$iv11112, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11112, localMap$iv$iv11112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11112, Integer.valueOf(compositeKeyHash$iv$iv11112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11112, materialized$iv$iv11112, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope111 = BoxScopeInstance.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv112 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv11113 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    MeasurePolicy measurePolicy$iv11113 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv112, $composer2, 48);
                    int compositeKeyHash$iv$iv11113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11113 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11113);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv11113 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11113, measurePolicy$iv11113, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11113, localMap$iv$iv11113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11113, Integer.valueOf(compositeKeyHash$iv$iv11113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11113, materialized$iv$iv11113, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u2410 = RowScopeInstance.INSTANCE;
                    IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
                    String str111 = placeholder;
                    BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u2410, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                        return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
                    }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
                    if (searchQuery.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer2.startReplaceGroup(1402682864);
                        if (($dirty & 112) == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv = z3;
                        Object it$iv15 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv11111112 = () -> {
                                return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv11111112);
                            obj5 = value$iv11111112;
                        } else {
                            Object value$iv11111113 = () -> {
                                return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv11111113);
                            obj5 = value$iv11111113;
                        }
                        Modifier modifier1112 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                        ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt111 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                        IconButtonKt.IconButton((Function0) obj5, modifier1112, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1403226790);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    $composer2.endNode();
                    if (showSort) {
                        $composer2.startReplaceGroup(1509976086);
                        Modifier modifier$iv11114 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv11114 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv11114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv11114 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11114);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv11114 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11114, measurePolicy$iv11114, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11114, localMap$iv$iv11114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11114, Integer.valueOf(compositeKeyHash$iv$iv11114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11114, materialized$iv$iv11114, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope112 = BoxScopeInstance.INSTANCE;
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv11111114 = () -> {
                                return FilterableGridHeader$lambda$4$1$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv11111114);
                            obj3 = value$iv11111114;
                        } else {
                            obj3 = it$iv3;
                        }
                        Modifier modifier1113 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                        ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt112 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                        IconButtonKt.IconButton((Function0) obj3, modifier1113, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                        zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv11111115 = () -> {
                                return FilterableGridHeader$lambda$4$1$1$0(r0);
                            };
                            zBooleanValue = zBooleanValue;
                            $composer2.updateRememberedValue(value$iv11111115);
                            obj4 = value$iv11111115;
                        } else {
                            obj4 = it$iv4;
                        }
                        List<? extends SortOption> list112 = list;
                        Function1<? super SortOption, Unit> function113 = function2;
                        SortOption sortOption111 = currentSort;
                        SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                            return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                        }, $composer2, 54), $composer2, 48, 48, 1916);
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1511457948);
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
                    SortOption sortOption112 = currentSort;
                    Function1<? super SortOption, Unit> function114 = function2;
                    List<? extends SortOption> list113 = list;
                    String str112 = placeholder;
                    boolean z14 = showSort;
                    Modifier modifier1114 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i8 = $dirty;
            i9 = User32.WS_CAPTION;
            $dirty = i8 | i9;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 4) != 0) {
                        currentSort = SortOption.RECENT_FIRST;
                    }
                    if ((i & 8) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv11111116 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv11111116);
                            obj = value$iv11111116;
                        } else {
                            obj = it$iv;
                        }
                        function2 = (Function1) obj;
                    }
                    if ((i & 16) != 0) {
                        list = (List) SortOption.getEntries();
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -458753;
                    }
                    if ((i & 64) != 0) {
                        showSort = true;
                    }
                    if ((i & 128) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                } else {
                    if ((i & 4) != 0) {
                        currentSort = SortOption.RECENT_FIRST;
                    }
                    if ((i & 8) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv11111117 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv11111117);
                            obj = value$iv11111117;
                        } else {
                            obj = it$iv;
                        }
                        function2 = (Function1) obj;
                    }
                    if ((i & 16) != 0) {
                        list = (List) SortOption.getEntries();
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -458753;
                    }
                    if ((i & 64) != 0) {
                        showSort = true;
                    }
                    if ((i & 128) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
                }
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv11111118 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11111118);
                    obj2 = value$iv11111118;
                } else {
                    obj2 = it$iv2;
                }
                state = (MutableState) obj2;
                Modifier modifier$iv11115 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                Arrangement.Horizontal horizontalArrangement$iv12 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv113 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv11115 = RowKt.rowMeasurePolicy(horizontalArrangement$iv12, verticalAlignment$iv113, $composer2, 54);
                int compositeKeyHash$iv$iv11115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11115 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11115);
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
                Composer $this$Layout_u24lambda_u240$iv$iv11115 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11115, measurePolicy$iv11115, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11115, localMap$iv$iv11115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11115, Integer.valueOf(compositeKeyHash$iv$iv11115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11115, materialized$iv$iv11115, ComposeUiNode.Companion.getSetModifier());
                Modifier modifier$iv11116 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
                Alignment contentAlignment$iv12 = Alignment.Companion.getCenterStart();
                MeasurePolicy measurePolicy$iv11116 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv12, false);
                int compositeKeyHash$iv$iv11116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11116 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11116);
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
                Composer $this$Layout_u24lambda_u240$iv$iv11116 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11116, measurePolicy$iv11116, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11116, localMap$iv$iv11116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11116, Integer.valueOf(compositeKeyHash$iv$iv11116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11116, materialized$iv$iv11116, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope113 = BoxScopeInstance.INSTANCE;
                Alignment.Vertical verticalAlignment$iv114 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv11117 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicy$iv11117 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv114, $composer2, 48);
                int compositeKeyHash$iv$iv11117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11117 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11117);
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
                Composer $this$Layout_u24lambda_u240$iv$iv11117 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11117, measurePolicy$iv11117, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11117, localMap$iv$iv11117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11117, Integer.valueOf(compositeKeyHash$iv$iv11117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11117, materialized$iv$iv11117, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u2411 = RowScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
                String str113 = placeholder;
                BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u2411, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                    return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
                }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
                if (searchQuery.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $composer2.startReplaceGroup(1402682864);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z3;
                    Object it$iv16 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv11111119 = () -> {
                            return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv11111119);
                        obj5 = value$iv11111119;
                    } else {
                        Object value$iv111111110 = () -> {
                            return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv111111110);
                        obj5 = value$iv111111110;
                    }
                    Modifier modifier1115 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                    ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt113 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                    IconButtonKt.IconButton((Function0) obj5, modifier1115, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1403226790);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                $composer2.endNode();
                if (showSort) {
                    $composer2.startReplaceGroup(1509976086);
                    Modifier modifier$iv11118 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv11118 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv11118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11118 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11118);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv11118 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11118, measurePolicy$iv11118, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11118, localMap$iv$iv11118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11118, Integer.valueOf(compositeKeyHash$iv$iv11118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11118, materialized$iv$iv11118, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope114 = BoxScopeInstance.INSTANCE;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv111111111 = () -> {
                            return FilterableGridHeader$lambda$4$1$0$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv111111111);
                        obj3 = value$iv111111111;
                    } else {
                        obj3 = it$iv3;
                    }
                    Modifier modifier1116 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                    ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt114 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                    IconButtonKt.IconButton((Function0) obj3, modifier1116, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                    zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv111111112 = () -> {
                            return FilterableGridHeader$lambda$4$1$1$0(r0);
                        };
                        zBooleanValue = zBooleanValue;
                        $composer2.updateRememberedValue(value$iv111111112);
                        obj4 = value$iv111111112;
                    } else {
                        obj4 = it$iv4;
                    }
                    List<? extends SortOption> list114 = list;
                    Function1<? super SortOption, Unit> function115 = function2;
                    SortOption sortOption113 = currentSort;
                    SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                        return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                    }, $composer2, 54), $composer2, 48, 48, 1916);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1511457948);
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
                SortOption sortOption114 = currentSort;
                Function1<? super SortOption, Unit> function116 = function2;
                List<? extends SortOption> list115 = list;
                String str114 = placeholder;
                boolean z15 = showSort;
                Modifier modifier1117 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i4 = $dirty;
        i5 = 3072;
        $dirty = i4 | i5;
        if (($changed & 24576) == 0) {
            int i18 = $dirty;
            if ((i & 16) != 0) {
                i11 = 8192;
            } else {
                if (($changed & 32768) == 0) {
                    zChangedInstance = $composer2.changed(list);
                } else {
                    zChangedInstance = $composer2.changedInstance(list);
                }
                if (zChangedInstance) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
            }
            $dirty = i18 | i11;
        }
        if (($changed & 196608) == 0) {
            int i19 = $dirty;
            if ((i & 32) == 0) {
                i10 = 65536;
            } else {
                i10 = 65536;
            }
            $dirty = i19 | i10;
        }
        if ((i & 64) != 0) {
            if (($changed & 1572864) == 0) {
                i6 = $dirty;
                if ($composer2.changed(showSort)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
            }
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(modifier)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 4) != 0) {
                            currentSort = SortOption.RECENT_FIRST;
                        }
                        if ((i & 8) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv111111113 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111111113);
                                obj = value$iv111111113;
                            } else {
                                obj = it$iv;
                            }
                            function2 = (Function1) obj;
                        }
                        if ((i & 16) != 0) {
                            list = (List) SortOption.getEntries();
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                            $dirty &= -458753;
                        }
                        if ((i & 64) != 0) {
                            showSort = true;
                        }
                        if ((i & 128) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                    } else {
                        if ((i & 4) != 0) {
                            currentSort = SortOption.RECENT_FIRST;
                        }
                        if ((i & 8) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv111111114 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111111114);
                                obj = value$iv111111114;
                            } else {
                                obj = it$iv;
                            }
                            function2 = (Function1) obj;
                        }
                        if ((i & 16) != 0) {
                            list = (List) SortOption.getEntries();
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                            $dirty &= -458753;
                        }
                        if ((i & 64) != 0) {
                            showSort = true;
                        }
                        if ((i & 128) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
                    }
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv111111115 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv111111115);
                        obj2 = value$iv111111115;
                    } else {
                        obj2 = it$iv2;
                    }
                    state = (MutableState) obj2;
                    Modifier modifier$iv11119 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv13 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv115 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv11119 = RowKt.rowMeasurePolicy(horizontalArrangement$iv13, verticalAlignment$iv115, $composer2, 54);
                    int compositeKeyHash$iv$iv11119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11119 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11119);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv11119 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11119, measurePolicy$iv11119, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11119, localMap$iv$iv11119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11119, Integer.valueOf(compositeKeyHash$iv$iv11119), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11119, materialized$iv$iv11119, ComposeUiNode.Companion.getSetModifier());
                    Modifier modifier$iv111110 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
                    Alignment contentAlignment$iv13 = Alignment.Companion.getCenterStart();
                    MeasurePolicy measurePolicy$iv111110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv13, false);
                    int compositeKeyHash$iv$iv111110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv111110 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111110);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv111110 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111110, measurePolicy$iv111110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111110, localMap$iv$iv111110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111110, Integer.valueOf(compositeKeyHash$iv$iv111110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111110, materialized$iv$iv111110, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope115 = BoxScopeInstance.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv116 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv111111 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    MeasurePolicy measurePolicy$iv111111 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv116, $composer2, 48);
                    int compositeKeyHash$iv$iv111111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv111111 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111111);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv111111 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111, measurePolicy$iv111111, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111, localMap$iv$iv111111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111, Integer.valueOf(compositeKeyHash$iv$iv111111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111, materialized$iv$iv111111, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u2412 = RowScopeInstance.INSTANCE;
                    IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
                    String str115 = placeholder;
                    BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u2412, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                        return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
                    }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
                    if (searchQuery.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer2.startReplaceGroup(1402682864);
                        if (($dirty & 112) == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv = z3;
                        Object it$iv17 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv111111116 = () -> {
                                return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv111111116);
                            obj5 = value$iv111111116;
                        } else {
                            Object value$iv111111117 = () -> {
                                return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv111111117);
                            obj5 = value$iv111111117;
                        }
                        Modifier modifier1118 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                        ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt115 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                        IconButtonKt.IconButton((Function0) obj5, modifier1118, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1403226790);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    $composer2.endNode();
                    if (showSort) {
                        $composer2.startReplaceGroup(1509976086);
                        Modifier modifier$iv111112 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv111112 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv111112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv111112 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv111112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111112);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv111112 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111112, measurePolicy$iv111112, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111112, localMap$iv$iv111112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111112, Integer.valueOf(compositeKeyHash$iv$iv111112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111112, materialized$iv$iv111112, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope116 = BoxScopeInstance.INSTANCE;
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv111111118 = () -> {
                                return FilterableGridHeader$lambda$4$1$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv111111118);
                            obj3 = value$iv111111118;
                        } else {
                            obj3 = it$iv3;
                        }
                        Modifier modifier1119 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                        ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt116 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                        IconButtonKt.IconButton((Function0) obj3, modifier1119, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                        zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv111111119 = () -> {
                                return FilterableGridHeader$lambda$4$1$1$0(r0);
                            };
                            zBooleanValue = zBooleanValue;
                            $composer2.updateRememberedValue(value$iv111111119);
                            obj4 = value$iv111111119;
                        } else {
                            obj4 = it$iv4;
                        }
                        List<? extends SortOption> list116 = list;
                        Function1<? super SortOption, Unit> function117 = function2;
                        SortOption sortOption115 = currentSort;
                        SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                            return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                        }, $composer2, 54), $composer2, 48, 48, 1916);
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1511457948);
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
                    SortOption sortOption116 = currentSort;
                    Function1<? super SortOption, Unit> function118 = function2;
                    List<? extends SortOption> list117 = list;
                    String str116 = placeholder;
                    boolean z16 = showSort;
                    Modifier modifier11110 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i8 = $dirty;
            i9 = User32.WS_CAPTION;
            $dirty = i8 | i9;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 4) != 0) {
                        currentSort = SortOption.RECENT_FIRST;
                    }
                    if ((i & 8) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv1111111110 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv1111111110);
                            obj = value$iv1111111110;
                        } else {
                            obj = it$iv;
                        }
                        function2 = (Function1) obj;
                    }
                    if ((i & 16) != 0) {
                        list = (List) SortOption.getEntries();
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -458753;
                    }
                    if ((i & 64) != 0) {
                        showSort = true;
                    }
                    if ((i & 128) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                } else {
                    if ((i & 4) != 0) {
                        currentSort = SortOption.RECENT_FIRST;
                    }
                    if ((i & 8) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv1111111111 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv1111111111);
                            obj = value$iv1111111111;
                        } else {
                            obj = it$iv;
                        }
                        function2 = (Function1) obj;
                    }
                    if ((i & 16) != 0) {
                        list = (List) SortOption.getEntries();
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -458753;
                    }
                    if ((i & 64) != 0) {
                        showSort = true;
                    }
                    if ((i & 128) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
                }
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv1111111112 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv1111111112);
                    obj2 = value$iv1111111112;
                } else {
                    obj2 = it$iv2;
                }
                state = (MutableState) obj2;
                Modifier modifier$iv111113 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                Arrangement.Horizontal horizontalArrangement$iv14 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv117 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv111113 = RowKt.rowMeasurePolicy(horizontalArrangement$iv14, verticalAlignment$iv117, $composer2, 54);
                int compositeKeyHash$iv$iv111113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111113 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111113);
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
                Composer $this$Layout_u24lambda_u240$iv$iv111113 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111113, measurePolicy$iv111113, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111113, localMap$iv$iv111113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111113, Integer.valueOf(compositeKeyHash$iv$iv111113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111113, materialized$iv$iv111113, ComposeUiNode.Companion.getSetModifier());
                Modifier modifier$iv111114 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
                Alignment contentAlignment$iv14 = Alignment.Companion.getCenterStart();
                MeasurePolicy measurePolicy$iv111114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv14, false);
                int compositeKeyHash$iv$iv111114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111114 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111114);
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
                Composer $this$Layout_u24lambda_u240$iv$iv111114 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111114, measurePolicy$iv111114, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111114, localMap$iv$iv111114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111114, Integer.valueOf(compositeKeyHash$iv$iv111114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111114, materialized$iv$iv111114, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope117 = BoxScopeInstance.INSTANCE;
                Alignment.Vertical verticalAlignment$iv118 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv111115 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicy$iv111115 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv118, $composer2, 48);
                int compositeKeyHash$iv$iv111115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111115 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111115);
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
                Composer $this$Layout_u24lambda_u240$iv$iv111115 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111115, measurePolicy$iv111115, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111115, localMap$iv$iv111115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111115, Integer.valueOf(compositeKeyHash$iv$iv111115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111115, materialized$iv$iv111115, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u2413 = RowScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
                String str117 = placeholder;
                BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u2413, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                    return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
                }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
                if (searchQuery.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $composer2.startReplaceGroup(1402682864);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z3;
                    Object it$iv18 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv1111111113 = () -> {
                            return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv1111111113);
                        obj5 = value$iv1111111113;
                    } else {
                        Object value$iv1111111114 = () -> {
                            return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv1111111114);
                        obj5 = value$iv1111111114;
                    }
                    Modifier modifier11111 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                    ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt117 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                    IconButtonKt.IconButton((Function0) obj5, modifier11111, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1403226790);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                $composer2.endNode();
                if (showSort) {
                    $composer2.startReplaceGroup(1509976086);
                    Modifier modifier$iv111116 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv111116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv111116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv111116 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111116);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv111116 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111116, measurePolicy$iv111116, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111116, localMap$iv$iv111116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111116, Integer.valueOf(compositeKeyHash$iv$iv111116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111116, materialized$iv$iv111116, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope118 = BoxScopeInstance.INSTANCE;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111115 = () -> {
                            return FilterableGridHeader$lambda$4$1$0$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv1111111115);
                        obj3 = value$iv1111111115;
                    } else {
                        obj3 = it$iv3;
                    }
                    Modifier modifier11112 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                    ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt118 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                    IconButtonKt.IconButton((Function0) obj3, modifier11112, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                    zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111116 = () -> {
                            return FilterableGridHeader$lambda$4$1$1$0(r0);
                        };
                        zBooleanValue = zBooleanValue;
                        $composer2.updateRememberedValue(value$iv1111111116);
                        obj4 = value$iv1111111116;
                    } else {
                        obj4 = it$iv4;
                    }
                    List<? extends SortOption> list118 = list;
                    Function1<? super SortOption, Unit> function119 = function2;
                    SortOption sortOption117 = currentSort;
                    SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                        return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                    }, $composer2, 54), $composer2, 48, 48, 1916);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1511457948);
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
                SortOption sortOption118 = currentSort;
                Function1<? super SortOption, Unit> function1110 = function2;
                List<? extends SortOption> list119 = list;
                String str118 = placeholder;
                boolean z17 = showSort;
                Modifier modifier11113 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i6 = $dirty;
        i7 = 1572864;
        $dirty = i6 | i7;
        if ((i & 128) != 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i8 = $dirty;
                if ($composer2.changed(modifier)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
            }
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 4) != 0) {
                        currentSort = SortOption.RECENT_FIRST;
                    }
                    if ((i & 8) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv1111111117 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv1111111117);
                            obj = value$iv1111111117;
                        } else {
                            obj = it$iv;
                        }
                        function2 = (Function1) obj;
                    }
                    if ((i & 16) != 0) {
                        list = (List) SortOption.getEntries();
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -458753;
                    }
                    if ((i & 64) != 0) {
                        showSort = true;
                    }
                    if ((i & 128) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                } else {
                    if ((i & 4) != 0) {
                        currentSort = SortOption.RECENT_FIRST;
                    }
                    if ((i & 8) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv1111111118 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv1111111118);
                            obj = value$iv1111111118;
                        } else {
                            obj = it$iv;
                        }
                        function2 = (Function1) obj;
                    }
                    if ((i & 16) != 0) {
                        list = (List) SortOption.getEntries();
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -458753;
                    }
                    if ((i & 64) != 0) {
                        showSort = true;
                    }
                    if ((i & 128) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
                }
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv1111111119 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv1111111119);
                    obj2 = value$iv1111111119;
                } else {
                    obj2 = it$iv2;
                }
                state = (MutableState) obj2;
                Modifier modifier$iv111117 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                Arrangement.Horizontal horizontalArrangement$iv15 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv119 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv111117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv15, verticalAlignment$iv119, $composer2, 54);
                int compositeKeyHash$iv$iv111117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111117 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111117);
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
                Composer $this$Layout_u24lambda_u240$iv$iv111117 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111117, measurePolicy$iv111117, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111117, localMap$iv$iv111117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111117, Integer.valueOf(compositeKeyHash$iv$iv111117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111117, materialized$iv$iv111117, ComposeUiNode.Companion.getSetModifier());
                Modifier modifier$iv111118 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
                Alignment contentAlignment$iv15 = Alignment.Companion.getCenterStart();
                MeasurePolicy measurePolicy$iv111118 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv15, false);
                int compositeKeyHash$iv$iv111118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111118 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111118);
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
                Composer $this$Layout_u24lambda_u240$iv$iv111118 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111118, measurePolicy$iv111118, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111118, localMap$iv$iv111118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111118, Integer.valueOf(compositeKeyHash$iv$iv111118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111118, materialized$iv$iv111118, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope119 = BoxScopeInstance.INSTANCE;
                Alignment.Vertical verticalAlignment$iv1110 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv111119 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicy$iv111119 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv1110, $composer2, 48);
                int compositeKeyHash$iv$iv111119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111119 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111119);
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
                Composer $this$Layout_u24lambda_u240$iv$iv111119 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111119, measurePolicy$iv111119, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111119, localMap$iv$iv111119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111119, Integer.valueOf(compositeKeyHash$iv$iv111119), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111119, materialized$iv$iv111119, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u2414 = RowScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
                String str119 = placeholder;
                BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u2414, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                    return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
                }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
                if (searchQuery.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $composer2.startReplaceGroup(1402682864);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z3;
                    Object it$iv19 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv11111111110 = () -> {
                            return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv11111111110);
                        obj5 = value$iv11111111110;
                    } else {
                        Object value$iv11111111111 = () -> {
                            return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv11111111111);
                        obj5 = value$iv11111111111;
                    }
                    Modifier modifier11114 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                    ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt119 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                    IconButtonKt.IconButton((Function0) obj5, modifier11114, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1403226790);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                $composer2.endNode();
                if (showSort) {
                    $composer2.startReplaceGroup(1509976086);
                    Modifier modifier$iv1111110 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv1111110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv1111110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1111110 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111110);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv1111110 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111110, measurePolicy$iv1111110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111110, localMap$iv$iv1111110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111110, Integer.valueOf(compositeKeyHash$iv$iv1111110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111110, materialized$iv$iv1111110, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope1110 = BoxScopeInstance.INSTANCE;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv11111111112 = () -> {
                            return FilterableGridHeader$lambda$4$1$0$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv11111111112);
                        obj3 = value$iv11111111112;
                    } else {
                        obj3 = it$iv3;
                    }
                    Modifier modifier11115 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                    ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt1110 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                    IconButtonKt.IconButton((Function0) obj3, modifier11115, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                    zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv11111111113 = () -> {
                            return FilterableGridHeader$lambda$4$1$1$0(r0);
                        };
                        zBooleanValue = zBooleanValue;
                        $composer2.updateRememberedValue(value$iv11111111113);
                        obj4 = value$iv11111111113;
                    } else {
                        obj4 = it$iv4;
                    }
                    List<? extends SortOption> list1110 = list;
                    Function1<? super SortOption, Unit> function1111 = function2;
                    SortOption sortOption119 = currentSort;
                    SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                        return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                    }, $composer2, 54), $composer2, 48, 48, 1916);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1511457948);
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
                SortOption sortOption1110 = currentSort;
                Function1<? super SortOption, Unit> function1112 = function2;
                List<? extends SortOption> list1111 = list;
                String str1110 = placeholder;
                boolean z18 = showSort;
                Modifier modifier11116 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i8 = $dirty;
        i9 = User32.WS_CAPTION;
        $dirty = i8 | i9;
        if (($dirty & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.startDefaults();
            if (($changed & 1) != 0) {
                if ((i & 4) != 0) {
                    currentSort = SortOption.RECENT_FIRST;
                }
                if ((i & 8) != 0) {
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv11111111114 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv11111111114);
                        obj = value$iv11111111114;
                    } else {
                        obj = it$iv;
                    }
                    function2 = (Function1) obj;
                }
                if ((i & 16) != 0) {
                    list = (List) SortOption.getEntries();
                    $dirty &= -57345;
                }
                if ((i & 32) != 0) {
                    placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                    $dirty &= -458753;
                }
                if ((i & 64) != 0) {
                    showSort = true;
                }
                if ((i & 128) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
            } else {
                if ((i & 4) != 0) {
                    currentSort = SortOption.RECENT_FIRST;
                }
                if ((i & 8) != 0) {
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv11111111115 = FilterableGridHeaderKt::FilterableGridHeader$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv11111111115);
                        obj = value$iv11111111115;
                    } else {
                        obj = it$iv;
                    }
                    function2 = (Function1) obj;
                }
                if ((i & 16) != 0) {
                    list = (List) SortOption.getEntries();
                    $dirty &= -57345;
                }
                if ((i & 32) != 0) {
                    placeholder = StringResourcesKt.stringResource(String1_commonMainKt.getSearch_generic_placeholder(Res.string.INSTANCE), $composer2, 0);
                    $dirty &= -458753;
                }
                if ((i & 64) != 0) {
                    showSort = true;
                }
                if ((i & 128) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1583948438, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader (FilterableGridHeader.kt:109)");
            }
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv11111111116 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv11111111116);
                obj2 = value$iv11111111116;
            } else {
                obj2 = it$iv2;
            }
            state = (MutableState) obj2;
            Modifier modifier$iv1111111 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
            Arrangement.Horizontal horizontalArrangement$iv16 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical verticalAlignment$iv1111 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv1111111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv16, verticalAlignment$iv1111, $composer2, 54);
            int compositeKeyHash$iv$iv1111111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv1111111 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1111111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111111);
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
            Composer $this$Layout_u24lambda_u240$iv$iv1111111 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111111, measurePolicy$iv1111111, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111111, localMap$iv$iv1111111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111111, Integer.valueOf(compositeKeyHash$iv$iv1111111), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111111, materialized$iv$iv1111111, ComposeUiNode.Companion.getSetModifier());
            Modifier modifier$iv1111112 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
            Alignment contentAlignment$iv16 = Alignment.Companion.getCenterStart();
            MeasurePolicy measurePolicy$iv1111112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv16, false);
            int compositeKeyHash$iv$iv1111112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv1111112 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1111112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111112);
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
            Composer $this$Layout_u24lambda_u240$iv$iv1111112 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111112, measurePolicy$iv1111112, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111112, localMap$iv$iv1111112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111112, Integer.valueOf(compositeKeyHash$iv$iv1111112), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111112, materialized$iv$iv1111112, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope1111 = BoxScopeInstance.INSTANCE;
            Alignment.Vertical verticalAlignment$iv1112 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv1111113 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicy$iv1111113 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv1112, $composer2, 48);
            int compositeKeyHash$iv$iv1111113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv1111113 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1111113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111113);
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
            Composer $this$Layout_u24lambda_u240$iv$iv1111113 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111113, measurePolicy$iv1111113, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111113, localMap$iv$iv1111113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111113, Integer.valueOf(compositeKeyHash$iv$iv1111113), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111113, materialized$iv$iv1111113, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$FilterableGridHeader_u24lambda_u244_u240_u2415 = RowScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getGray-0d7_KjU(), $composer2, 3504, 0);
            String str1111 = placeholder;
            BasicTextFieldKt.BasicTextField(searchQuery, function1, PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$FilterableGridHeader_u24lambda_u244_u240_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), false, false, new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1642378305, true, (v2, v3, v4) -> {
                return FilterableGridHeader$lambda$4$0$0$0(r17, r18, v2, v3, v4);
            }, $composer2, 54), $composer2, 100859904 | (14 & $dirty) | (112 & $dirty), 196608, 16088);
            if (searchQuery.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                $composer2.startReplaceGroup(1402682864);
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z3;
                Object it$iv110 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv11111111117 = () -> {
                        return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                    };
                    $composer2.updateRememberedValue(value$iv11111111117);
                    obj5 = value$iv11111111117;
                } else {
                    Object value$iv11111111118 = () -> {
                        return FilterableGridHeader$lambda$4$0$0$1$0(r0);
                    };
                    $composer2.updateRememberedValue(value$iv11111111118);
                    obj5 = value$iv11111111118;
                }
                Modifier modifier11117 = SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null);
                ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt1111 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                IconButtonKt.IconButton((Function0) obj5, modifier11117, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$16094275, $composer2, 1572912, 60);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1403226790);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            $composer2.endNode();
            if (showSort) {
                $composer2.startReplaceGroup(1509976086);
                Modifier modifier$iv1111114 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv1111114 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv1111114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1111114 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111114);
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
                Composer $this$Layout_u24lambda_u240$iv$iv1111114 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111114, measurePolicy$iv1111114, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111114, localMap$iv$iv1111114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111114, Integer.valueOf(compositeKeyHash$iv$iv1111114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111114, materialized$iv$iv1111114, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope1112 = BoxScopeInstance.INSTANCE;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv11111111119 = () -> {
                        return FilterableGridHeader$lambda$4$1$0$0(r0);
                    };
                    $composer2.updateRememberedValue(value$iv11111111119);
                    obj3 = value$iv11111111119;
                } else {
                    obj3 = it$iv3;
                }
                Modifier modifier11118 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null);
                ComposableSingletons$FilterableGridHeaderKt composableSingletons$FilterableGridHeaderKt1112 = ComposableSingletons$FilterableGridHeaderKt.INSTANCE;
                IconButtonKt.IconButton((Function0) obj3, modifier11118, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$FilterableGridHeaderKt.lambda$813167783, $composer2, 1572870, 60);
                zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv111111111110 = () -> {
                        return FilterableGridHeader$lambda$4$1$1$0(r0);
                    };
                    zBooleanValue = zBooleanValue;
                    $composer2.updateRememberedValue(value$iv111111111110);
                    obj4 = value$iv111111111110;
                } else {
                    obj4 = it$iv4;
                }
                List<? extends SortOption> list1112 = list;
                Function1<? super SortOption, Unit> function1113 = function2;
                SortOption sortOption1111 = currentSort;
                SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1672312128, true, (v4, v5, v6) -> {
                    return FilterableGridHeader$lambda$4$1$2(r13, r14, r15, r16, v4, v5, v6);
                }, $composer2, 54), $composer2, 48, 48, 1916);
                $composer2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1511457948);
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
            SortOption sortOption1112 = currentSort;
            Function1<? super SortOption, Unit> function1114 = function2;
            List<? extends SortOption> list1113 = list;
            String str1112 = placeholder;
            boolean z19 = showSort;
            Modifier modifier11119 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return FilterableGridHeader$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }

    private static final Unit FilterableGridHeader$lambda$0$0(SortOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final void FilterableGridHeader$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    @FunctionKeyMeta(key = -1642378305, startOffset = 6628, endOffset = 7007)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    private static final Unit FilterableGridHeader$lambda$4$0$0$0(String $searchQuery, String $placeholder, Function2 innerTextField, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changedInstance(innerTextField) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1642378305, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FilterableGridHeader.kt:153)");
            }
            if ($searchQuery.length() == 0) {
                $composer.startReplaceGroup(175429806);
                TextKt.Text-Nvy7gAk($placeholder, (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 262122);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(175665251);
                $composer.endReplaceGroup();
            }
            innerTextField.invoke($composer, Integer.valueOf(14 & $dirty));
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit FilterableGridHeader$lambda$4$0$0$1$0(Function1 $onSearchQueryChange) {
        $onSearchQueryChange.invoke("");
        return Unit.INSTANCE;
    }

    private static final Unit FilterableGridHeader$lambda$4$1$0$0(MutableState $showSortMenu$delegate) {
        FilterableGridHeader$lambda$3($showSortMenu$delegate, true);
        return Unit.INSTANCE;
    }

    private static final Unit FilterableGridHeader$lambda$4$1$1$0(MutableState $showSortMenu$delegate) {
        FilterableGridHeader$lambda$3($showSortMenu$delegate, false);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1672312128, startOffset = 8572, endOffset = 9239)
    @Composable
    private static final Unit FilterableGridHeader$lambda$4$1$2(List $sortOptions, Function1 $onSortChange, SortOption $currentSort, MutableState $showSortMenu$delegate, ColumnScope $this$DropdownMenu, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1672312128, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader.<anonymous>.<anonymous>.<anonymous> (FilterableGridHeader.kt:202)");
            }
            Iterator it = $sortOptions.iterator();
            while (it.hasNext()) {
                SortOption option = (SortOption) it.next();
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1185411042, true, (v2, v3) -> {
                    return FilterableGridHeader$lambda$4$1$2$0$0(r2, r3, v2, v3);
                }, $composer, 54);
                boolean invalid$iv = $composer.changed($onSortChange) | $composer.changed(option.ordinal());
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return FilterableGridHeader$lambda$4$1$2$0$1$0(r0, r1, r2);
                    };
                    function2RememberComposableLambda = function2RememberComposableLambda;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                SkikoMenu_skikoKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) obj, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit FilterableGridHeader$lambda$4$1$2$0$1$0(Function1 $onSortChange, SortOption $option, MutableState $showSortMenu$delegate) {
        $onSortChange.invoke($option);
        FilterableGridHeader$lambda$3($showSortMenu$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1185411042, startOffset = 8703, endOffset = 8995)
    @Composable
    private static final Unit FilterableGridHeader$lambda$4$1$2$0$0(SortOption $option, SortOption $currentSort, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        String str;
        long j;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1185411042, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.FilterableGridHeader.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FilterableGridHeader.kt:205)");
            }
            Intrinsics.checkNotNullParameter($option, "<this>");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1226335728, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.localizedLabel (FilterableGridHeader.kt:74)");
            }
            switch (WhenMappings.$EnumSwitchMapping$0[$option.ordinal()]) {
                case 1:
                    $composer.startReplaceGroup(1687598206);
                    String strStringResource = StringResourcesKt.stringResource(String1_commonMainKt.getSort_name_ascending(Res.string.INSTANCE), $composer, 0);
                    $composer.endReplaceGroup();
                    str = strStringResource;
                    break;
                case 2:
                    $composer.startReplaceGroup(1687600607);
                    String strStringResource2 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_name_descending(Res.string.INSTANCE), $composer, 0);
                    $composer.endReplaceGroup();
                    str = strStringResource2;
                    break;
                case 3:
                    $composer.startReplaceGroup(1687603132);
                    String strStringResource3 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_recent_first(Res.string.INSTANCE), $composer, 0);
                    $composer.endReplaceGroup();
                    str = strStringResource3;
                    break;
                case 4:
                    $composer.startReplaceGroup(1687605564);
                    String strStringResource4 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_oldest_first(Res.string.INSTANCE), $composer, 0);
                    $composer.endReplaceGroup();
                    str = strStringResource4;
                    break;
                case 5:
                    $composer.startReplaceGroup(1687607969);
                    String strStringResource5 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_rating_descending(Res.string.INSTANCE), $composer, 0);
                    $composer.endReplaceGroup();
                    str = strStringResource5;
                    break;
                case 6:
                    $composer.startReplaceGroup(1687610496);
                    String strStringResource6 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_rating_ascending(Res.string.INSTANCE), $composer, 0);
                    $composer.endReplaceGroup();
                    str = strStringResource6;
                    break;
                case 7:
                    $composer.startReplaceGroup(1687612992);
                    String strStringResource7 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_views_descending(Res.string.INSTANCE), $composer, 0);
                    $composer.endReplaceGroup();
                    str = strStringResource7;
                    break;
                case 8:
                    $composer.startReplaceGroup(1687615455);
                    String strStringResource8 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_views_ascending(Res.string.INSTANCE), $composer, 0);
                    $composer.endReplaceGroup();
                    str = strStringResource8;
                    break;
                case 9:
                    $composer.startReplaceGroup(1687618019);
                    String strStringResource9 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_episodes_descending(Res.string.INSTANCE), $composer, 0);
                    $composer.endReplaceGroup();
                    str = strStringResource9;
                    break;
                case 10:
                    $composer.startReplaceGroup(1687620674);
                    String strStringResource10 = StringResourcesKt.stringResource(String1_commonMainKt.getSort_episodes_ascending(Res.string.INSTANCE), $composer, 0);
                    $composer.endReplaceGroup();
                    str = strStringResource10;
                    break;
                default:
                    $composer.startReplaceGroup(1687597643);
                    $composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            if ($option == $currentSort) {
                $composer.startReplaceGroup(1013684487);
                long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
                $composer.endReplaceGroup();
                j = j2;
            } else {
                $composer.startReplaceGroup(1013685031);
                $composer.endReplaceGroup();
                j = Color.Companion.getWhite-0d7_KjU();
            }
            TextKt.Text-Nvy7gAk(str, (Modifier) null, j, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
