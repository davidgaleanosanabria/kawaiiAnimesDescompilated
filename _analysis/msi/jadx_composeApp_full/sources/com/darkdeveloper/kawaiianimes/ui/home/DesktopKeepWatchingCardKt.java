package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter_skikoKt;
import androidx.compose.ui.layout.ContentScale;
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
import androidx.compose.ui.unit.TextUnitKt;
import coil3.PlatformContext;
import coil3.compose.LocalPlatformContext_nonAndroidKt;
import coil3.compose.SingletonAsyncImageKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_nonAndroidKt;
import coil3.size.Size;
import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import com.darkdeveloper.kawaiianimes.ui.components.CardFocusKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeepWatchingCardKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DesktopKeepWatchingCard.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/DesktopKeepWatchingCardKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\u001aY\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012¢\u0006\u0002\u0010\u000e\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002"}, d2 = {"TitleShade", "Landroidx/compose/ui/graphics/Shadow;", "ProgressAccent", "Landroidx/compose/ui/graphics/Color;", "J", "DesktopKeepWatchingCard", "", "item", "Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "onClick", "Lkotlin/Function1;", "onDelete", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "hovered", "", "confirmDelete", "closeAlpha", ""})
@SourceDebugExtension({"SMAP\nDesktopKeepWatchingCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopKeepWatchingCard.kt\ncom/darkdeveloper/kawaiianimes/ui/home/DesktopKeepWatchingCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,174:1\n1047#2,6:175\n1047#2,6:181\n1047#2,6:187\n1047#2,6:193\n1047#2,3:200\n1050#2,3:204\n1047#2,6:209\n1047#2,6:215\n1047#2,6:221\n1047#2,6:335\n1047#2,6:341\n1047#2,6:347\n75#3:199\n1#4:203\n142#5:207\n142#5:208\n142#5:259\n142#5:296\n142#5:333\n142#5:334\n142#5:384\n70#6:227\n67#6,9:228\n70#6:297\n67#6,9:298\n77#6:332\n70#6:353\n68#6,8:354\n77#6:388\n77#6:392\n81#7,6:237\n88#7,6:252\n81#7,6:270\n88#7,6:285\n96#7:294\n81#7,6:307\n88#7,6:322\n96#7:331\n81#7,6:362\n88#7,6:377\n96#7:387\n96#7:391\n402#8,9:243\n411#8:258\n402#8,9:276\n411#8,3:291\n402#8,9:313\n411#8,3:328\n402#8,9:368\n411#8:383\n412#8,2:385\n412#8,2:389\n87#9:260\n84#9,9:261\n94#9:295\n85#10:393\n117#10,2:394\n85#10:396\n117#10,2:397\n85#10:399\n30#11:400\n53#12,3:401\n*S KotlinDebug\n*F\n+ 1 DesktopKeepWatchingCard.kt\ncom/darkdeveloper/kawaiianimes/ui/home/DesktopKeepWatchingCardKt\n*L\n66#1:175,6\n67#1:181,6\n73#1:187,6\n77#1:193,6\n83#1:200,3\n83#1:204,3\n97#1:209,6\n98#1:215,6\n99#1:221,6\n160#1:335,6\n165#1:341,6\n167#1:347,6\n82#1:199\n94#1:207\n95#1:208\n122#1:259\n145#1:296\n158#1:333\n159#1:334\n170#1:384\n91#1:227\n91#1:228,9\n141#1:297\n141#1:298,9\n141#1:332\n155#1:353\n155#1:354,8\n155#1:388\n91#1:392\n91#1:237,6\n91#1:252,6\n118#1:270,6\n118#1:285,6\n118#1:294\n141#1:307,6\n141#1:322,6\n141#1:331\n155#1:362,6\n155#1:377,6\n155#1:387\n91#1:391\n91#1:243,9\n91#1:258\n118#1:276,9\n118#1:291,3\n141#1:313,9\n141#1:328,3\n155#1:368,9\n155#1:383\n155#1:385,2\n91#1:389,2\n118#1:260\n118#1:261,9\n118#1:295\n66#1:393\n66#1:394,2\n67#1:396\n67#1:397,2\n68#1:399\n55#1:400\n55#1:401,3\n*E\n"})
public final class DesktopKeepWatchingCardKt {
    private static final Shadow TitleShade;
    private static final long ProgressAccent;

    private static final Unit DesktopKeepWatchingCard$lambda$15(KeepWatchingItem $item, Function1 $onClick, Function1 $onDelete, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        DesktopKeepWatchingCard($item, $onClick, $onDelete, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    static {
        long j = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
        long v1$iv$iv = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv = Float.floatToRawIntBits(2.0f);
        TitleShade = new Shadow(j, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 10.0f, (DefaultConstructorMarker) null);
        ProgressAccent = ColorKt.Color(4293212469L);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x038c  */
    /* JADX WARN: Code duplicated, block: B:102:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:105:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:106:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:113:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:120:0x0407  */
    /* JADX WARN: Code duplicated, block: B:124:0x045a  */
    /* JADX WARN: Code duplicated, block: B:125:0x047e  */
    /* JADX WARN: Code duplicated, block: B:128:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:129:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:132:0x052f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0543  */
    /* JADX WARN: Code duplicated, block: B:136:0x054f  */
    /* JADX WARN: Code duplicated, block: B:139:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:142:0x0709  */
    /* JADX WARN: Code duplicated, block: B:143:0x0715  */
    /* JADX WARN: Code duplicated, block: B:146:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:149:0x0905  */
    /* JADX WARN: Code duplicated, block: B:150:0x0911  */
    /* JADX WARN: Code duplicated, block: B:155:0x09e8  */
    /* JADX WARN: Code duplicated, block: B:159:0x0a4e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:163:0x0a8c  */
    /* JADX WARN: Code duplicated, block: B:164:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:167:0x0b1b  */
    /* JADX WARN: Code duplicated, block: B:170:0x0b2f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:175:0x0be1  */
    /* JADX WARN: Code duplicated, block: B:178:0x0bf6  */
    /* JADX WARN: Code duplicated, block: B:181:0x0c0a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x0151  */
    /* JADX WARN: Code duplicated, block: B:55:0x016a  */
    /* JADX WARN: Code duplicated, block: B:58:0x017c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0180  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:78:0x0217  */
    /* JADX WARN: Code duplicated, block: B:82:0x0256  */
    /* JADX WARN: Code duplicated, block: B:83:0x0279  */
    /* JADX WARN: Code duplicated, block: B:85:0x0293  */
    /* JADX WARN: Code duplicated, block: B:88:0x02af  */
    /* JADX WARN: Code duplicated, block: B:93:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:95:0x0308  */
    /* JADX WARN: Code duplicated, block: B:96:0x0319  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 908757, startOffset = 2679, endOffset = 6741)
    @Composable
    public static final void DesktopKeepWatchingCard(KeepWatchingItem item, Function1<? super KeepWatchingItem, Unit> function1, Function1<? super KeepWatchingItem, Unit> function2, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        MutableState hovered$delegate;
        Object it$iv2;
        Object obj2;
        State state;
        float f;
        State closeAlpha$delegate;
        String animeBanner;
        String path;
        PlatformContext context;
        boolean invalid$iv;
        ImageRequest.Builder builder;
        String str;
        Object obj3;
        Modifier modifier2;
        Object it$iv3;
        Object obj4;
        MutableInteractionSource mutableInteractionSource;
        Indication indication;
        boolean z2;
        String str2;
        Role role;
        boolean z3;
        boolean z4;
        boolean invalid$iv2;
        Object obj5;
        Modifier modifier3;
        int i4;
        PointerEventPass pointerEventPass;
        Object it$iv4;
        Object obj6;
        Modifier modifier4;
        int i5;
        PointerEventPass pointerEventPass2;
        Object it$iv5;
        Object obj7;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Modifier modifier5;
        boolean invalid$iv3;
        Object obj8;
        Object it$iv6;
        Object obj9;
        Modifier modifier6;
        MutableInteractionSource mutableInteractionSource2;
        Indication indication2;
        boolean z5;
        String str3;
        Role role2;
        Object it$iv7;
        Object obj10;
        Function0 factory$iv$iv$iv4;
        String animeName;
        boolean z6;
        boolean z7;
        boolean invalid$iv4;
        Object obj11;
        Function0 function0;
        Object it$iv8;
        Object obj12;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(function1, "onClick");
        Intrinsics.checkNotNullParameter(function2, "onDelete");
        Composer $composer2 = $composer.startRestartGroup(908757);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(item) : $composer2.changedInstance(item) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 2048 : 1024;
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(908757, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.DesktopKeepWatchingCard (DesktopKeepWatchingCard.kt:64)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                hovered$delegate = (MutableState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                state = (MutableState) obj2;
                if (DesktopKeepWatchingCard$lambda$1(hovered$delegate)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                closeAlpha$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.0f, "keepWatchingClose", (Function1) null, $composer2, 3120, 20);
                if (((Boolean) state.getValue()).booleanValue()) {
                    $composer2.startReplaceGroup(1303405270);
                    animeName = item.getAnimeName();
                    if (($dirty & 896) == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(item))) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    invalid$iv4 = z6 | z7;
                    Object it$iv9 = $composer2.rememberedValue();
                    if (!invalid$iv4 || it$iv9 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = () -> {
                            return DesktopKeepWatchingCard$lambda$7$0(r0, r1, r2);
                        };
                        animeName = animeName;
                        $composer2.updateRememberedValue(value$iv3);
                        obj11 = value$iv3;
                    } else {
                        obj11 = it$iv9;
                    }
                    function0 = (Function0) obj11;
                    it$iv8 = $composer2.rememberedValue();
                    if (it$iv8 == Composer.Companion.getEmpty()) {
                        String str4 = animeName;
                        Object value$iv4 = () -> {
                            return DesktopKeepWatchingCard$lambda$8$0(r0);
                        };
                        animeName = str4;
                        function0 = function0;
                        $composer2.updateRememberedValue(value$iv4);
                        obj12 = value$iv4;
                    } else {
                        obj12 = it$iv8;
                    }
                    KeepWatchingCardKt.DeleteConfirmDialog(animeName, function0, (Function0) obj12, $composer2, 384);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1303642637);
                    $composer2.endReplaceGroup();
                }
                animeBanner = item.getAnimeBanner();
                if (animeBanner == null) {
                    animeBanner = item.getAnimePoster();
                }
                path = animeBanner;
                CompositionLocal this_$iv = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                context = (PlatformContext) $composer2.consume(this_$iv);
                invalid$iv = $composer2.changed(path);
                Object it$iv10 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv10 == Composer.Companion.getEmpty()) {
                    builder = new ImageRequest.Builder(context);
                    if (path != null) {
                        builder = builder;
                        str = "https://image.tmdb.org/t/p/w300" + path;
                    } else {
                        str = null;
                    }
                    Object value$iv5 = ImageRequests_nonAndroidKt.crossfade(builder.data(str).size(Size.ORIGINAL), 250).build();
                    $composer2.updateRememberedValue(value$iv5);
                    obj3 = value$iv5;
                } else {
                    obj3 = it$iv10;
                }
                ImageRequest request = (ImageRequest) obj3;
                modifier2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(CardFocusKt.m945cardFocusRingziNgDLE(AspectRatioKt.aspectRatio$default(modifier, 1.7777778f, false, 2, (Object) null), Dp.constructor-impl(12.0f), $composer2, 48), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), ColorKt.Color(4279505948L), (Shape) null, 2, (Object) null);
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = InteractionSourceKt.MutableInteractionSource();
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv6);
                    obj4 = value$iv6;
                } else {
                    obj4 = it$iv3;
                }
                mutableInteractionSource = (MutableInteractionSource) obj4;
                indication = null;
                z2 = false;
                str2 = null;
                role = null;
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(item))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv2 = z3 | z4;
                Object it$iv11 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv11 == Composer.Companion.getEmpty()) {
                    Modifier modifier7 = modifier2;
                    Object value$iv7 = () -> {
                        return DesktopKeepWatchingCard$lambda$11$0(r0, r1);
                    };
                    modifier2 = modifier7;
                    mutableInteractionSource = mutableInteractionSource;
                    indication = null;
                    z2 = false;
                    str2 = null;
                    role = null;
                    $composer2.updateRememberedValue(value$iv7);
                    obj5 = value$iv7;
                } else {
                    obj5 = it$iv11;
                }
                modifier3 = ClickableKt.clickable-O2vRcR0$default(modifier2, mutableInteractionSource, indication, z2, str2, role, (Function0) obj5, 28, (Object) null);
                i4 = PointerEventType.Companion.getEnter-7fucELk();
                pointerEventPass = null;
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv8 = (v1, v2) -> {
                        return DesktopKeepWatchingCard$lambda$12$0(r0, v1, v2);
                    };
                    modifier3 = modifier3;
                    i4 = i4;
                    pointerEventPass = null;
                    $composer2.updateRememberedValue(value$iv8);
                    obj6 = value$iv8;
                } else {
                    obj6 = it$iv4;
                }
                modifier4 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier3, i4, pointerEventPass, (Function2) obj6, 2, (Object) null);
                i5 = PointerEventType.Companion.getExit-7fucELk();
                pointerEventPass2 = null;
                it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv9 = (v1, v2) -> {
                        return DesktopKeepWatchingCard$lambda$13$0(r0, v1, v2);
                    };
                    modifier4 = modifier4;
                    i5 = i5;
                    pointerEventPass2 = null;
                    $composer2.updateRememberedValue(value$iv9);
                    obj7 = value$iv9;
                } else {
                    obj7 = it$iv5;
                }
                Modifier modifier$iv = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier4, i5, pointerEventPass2, (Function2) obj7, 2, (Object) null);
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
                BoxScope $this$DesktopKeepWatchingCard_u24lambda_u2414 = BoxScopeInstance.INSTANCE;
                SingletonAsyncImageKt.AsyncImage-10Xjiaw(request, item.getAnimeName(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, 1573248, 0, 1976);
                BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.38f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.92f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DesktopKeepWatchingCard_u24lambda_u2414.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(12.0f), 0.0f, Dp.constructor-impl(12.0f), Dp.constructor-impl(14.0f), 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
                TextKt.Text-Nvy7gAk(item.getAnimeName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 1597824, 24960, 110506);
                TextKt.Text-Nvy7gAk(item.getEpisodeLabel(), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.78f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 24960, 24576, 114666);
                $composer2.endNode();
                Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default($this$DesktopKeepWatchingCard_u24lambda_u2414.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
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
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, RangesKt.coerceIn(item.getProgressPercent(), 0.0f, 1.0f)), 0.0f, 1, (Object) null), ProgressAccent, (Shape) null, 2, (Object) null), $composer2, 0);
                $composer2.endNode();
                modifier5 = SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs($this$DesktopKeepWatchingCard_u24lambda_u2414.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(8.0f)), Dp.constructor-impl(28.0f));
                invalid$iv3 = $composer2.changed(closeAlpha$delegate);
                Object it$iv12 = $composer2.rememberedValue();
                if (!invalid$iv3 || it$iv12 == Composer.Companion.getEmpty()) {
                    Object value$iv10 = (v1) -> {
                        return DesktopKeepWatchingCard$lambda$14$2$0(r0, v1);
                    };
                    modifier5 = modifier5;
                    $composer2.updateRememberedValue(value$iv10);
                    obj8 = value$iv10;
                } else {
                    obj8 = it$iv12;
                }
                Modifier modifier8 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier5, (Function1) obj8), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                boolean zDesktopKeepWatchingCard$lambda$1 = DesktopKeepWatchingCard$lambda$1(hovered$delegate);
                it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv11 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv11);
                    obj9 = value$iv11;
                } else {
                    obj9 = it$iv6;
                }
                MutableInteractionSource mutableInteractionSource3 = (MutableInteractionSource) obj9;
                modifier6 = modifier8;
                mutableInteractionSource2 = mutableInteractionSource3;
                indication2 = null;
                z5 = zDesktopKeepWatchingCard$lambda$1;
                str3 = null;
                role2 = null;
                it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv12 = () -> {
                        return DesktopKeepWatchingCard$lambda$14$4$0(r0);
                    };
                    modifier6 = modifier6;
                    mutableInteractionSource2 = mutableInteractionSource2;
                    indication2 = null;
                    z5 = z5;
                    str3 = null;
                    role2 = null;
                    $composer2.updateRememberedValue(value$iv12);
                    obj10 = value$iv12;
                } else {
                    obj10 = it$iv7;
                }
                Modifier modifier$iv4 = ClickableKt.clickable-O2vRcR0$default(modifier6, mutableInteractionSource2, indication2, z5, str3, role2, (Function0) obj10, 24, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.Rounded.INSTANCE), "Quitar de Seguir Viendo", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier9 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return DesktopKeepWatchingCard$lambda$15(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if (($dirty & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 8) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(908757, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.DesktopKeepWatchingCard (DesktopKeepWatchingCard.kt:64)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv13 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv13);
                obj = value$iv13;
            } else {
                obj = it$iv;
            }
            hovered$delegate = (MutableState) obj;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv14 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv14);
                obj2 = value$iv14;
            } else {
                obj2 = it$iv2;
            }
            state = (MutableState) obj2;
            if (DesktopKeepWatchingCard$lambda$1(hovered$delegate)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            closeAlpha$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.0f, "keepWatchingClose", (Function1) null, $composer2, 3120, 20);
            if (((Boolean) state.getValue()).booleanValue()) {
                $composer2.startReplaceGroup(1303405270);
                animeName = item.getAnimeName();
                if (($dirty & 896) == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (($dirty & 14) != 4) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                invalid$iv4 = z6 | z7;
                Object it$iv13 = $composer2.rememberedValue();
                if (invalid$iv4) {
                    Object value$iv15 = () -> {
                        return DesktopKeepWatchingCard$lambda$7$0(r0, r1, r2);
                    };
                    animeName = animeName;
                    $composer2.updateRememberedValue(value$iv15);
                    obj11 = value$iv15;
                } else {
                    Object value$iv16 = () -> {
                        return DesktopKeepWatchingCard$lambda$7$0(r0, r1, r2);
                    };
                    animeName = animeName;
                    $composer2.updateRememberedValue(value$iv16);
                    obj11 = value$iv16;
                }
                function0 = (Function0) obj11;
                it$iv8 = $composer2.rememberedValue();
                if (it$iv8 == Composer.Companion.getEmpty()) {
                    String str5 = animeName;
                    Object value$iv17 = () -> {
                        return DesktopKeepWatchingCard$lambda$8$0(r0);
                    };
                    animeName = str5;
                    function0 = function0;
                    $composer2.updateRememberedValue(value$iv17);
                    obj12 = value$iv17;
                } else {
                    obj12 = it$iv8;
                }
                KeepWatchingCardKt.DeleteConfirmDialog(animeName, function0, (Function0) obj12, $composer2, 384);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1303642637);
                $composer2.endReplaceGroup();
            }
            animeBanner = item.getAnimeBanner();
            if (animeBanner == null) {
                animeBanner = item.getAnimePoster();
            }
            path = animeBanner;
            CompositionLocal this_$iv2 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
            context = (PlatformContext) $composer2.consume(this_$iv2);
            invalid$iv = $composer2.changed(path);
            Object it$iv14 = $composer2.rememberedValue();
            if (invalid$iv) {
                builder = new ImageRequest.Builder(context);
                if (path != null) {
                    builder = builder;
                    str = "https://image.tmdb.org/t/p/w300" + path;
                } else {
                    str = null;
                }
                Object value$iv18 = ImageRequests_nonAndroidKt.crossfade(builder.data(str).size(Size.ORIGINAL), 250).build();
                $composer2.updateRememberedValue(value$iv18);
                obj3 = value$iv18;
            } else {
                builder = new ImageRequest.Builder(context);
                if (path != null) {
                    builder = builder;
                    str = "https://image.tmdb.org/t/p/w300" + path;
                } else {
                    str = null;
                }
                Object value$iv19 = ImageRequests_nonAndroidKt.crossfade(builder.data(str).size(Size.ORIGINAL), 250).build();
                $composer2.updateRememberedValue(value$iv19);
                obj3 = value$iv19;
            }
            ImageRequest request2 = (ImageRequest) obj3;
            modifier2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(CardFocusKt.m945cardFocusRingziNgDLE(AspectRatioKt.aspectRatio$default(modifier, 1.7777778f, false, 2, (Object) null), Dp.constructor-impl(12.0f), $composer2, 48), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), ColorKt.Color(4279505948L), (Shape) null, 2, (Object) null);
            it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv20 = InteractionSourceKt.MutableInteractionSource();
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv20);
                obj4 = value$iv20;
            } else {
                obj4 = it$iv3;
            }
            mutableInteractionSource = (MutableInteractionSource) obj4;
            indication = null;
            z2 = false;
            str2 = null;
            role = null;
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
            invalid$iv2 = z3 | z4;
            Object it$iv15 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Modifier modifier10 = modifier2;
                Object value$iv21 = () -> {
                    return DesktopKeepWatchingCard$lambda$11$0(r0, r1);
                };
                modifier2 = modifier10;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z2 = false;
                str2 = null;
                role = null;
                $composer2.updateRememberedValue(value$iv21);
                obj5 = value$iv21;
            } else {
                Modifier modifier11 = modifier2;
                Object value$iv22 = () -> {
                    return DesktopKeepWatchingCard$lambda$11$0(r0, r1);
                };
                modifier2 = modifier11;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z2 = false;
                str2 = null;
                role = null;
                $composer2.updateRememberedValue(value$iv22);
                obj5 = value$iv22;
            }
            modifier3 = ClickableKt.clickable-O2vRcR0$default(modifier2, mutableInteractionSource, indication, z2, str2, role, (Function0) obj5, 28, (Object) null);
            i4 = PointerEventType.Companion.getEnter-7fucELk();
            pointerEventPass = null;
            it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv23 = (v1, v2) -> {
                    return DesktopKeepWatchingCard$lambda$12$0(r0, v1, v2);
                };
                modifier3 = modifier3;
                i4 = i4;
                pointerEventPass = null;
                $composer2.updateRememberedValue(value$iv23);
                obj6 = value$iv23;
            } else {
                obj6 = it$iv4;
            }
            modifier4 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier3, i4, pointerEventPass, (Function2) obj6, 2, (Object) null);
            i5 = PointerEventType.Companion.getExit-7fucELk();
            pointerEventPass2 = null;
            it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv24 = (v1, v2) -> {
                    return DesktopKeepWatchingCard$lambda$13$0(r0, v1, v2);
                };
                modifier4 = modifier4;
                i5 = i5;
                pointerEventPass2 = null;
                $composer2.updateRememberedValue(value$iv24);
                obj7 = value$iv24;
            } else {
                obj7 = it$iv5;
            }
            Modifier modifier$iv5 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier4, i5, pointerEventPass2, (Function2) obj7, 2, (Object) null);
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope $this$DesktopKeepWatchingCard_u24lambda_u2415 = BoxScopeInstance.INSTANCE;
            SingletonAsyncImageKt.AsyncImage-10Xjiaw(request2, item.getAnimeName(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, 1573248, 0, 1976);
            BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.38f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.92f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
            Modifier modifier$iv6 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DesktopKeepWatchingCard_u24lambda_u2415.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(12.0f), 0.0f, Dp.constructor-impl(12.0f), Dp.constructor-impl(14.0f), 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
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
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(item.getAnimeName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 1597824, 24960, 110506);
            TextKt.Text-Nvy7gAk(item.getEpisodeLabel(), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.78f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 24960, 24576, 114666);
            $composer2.endNode();
            Modifier modifier$iv7 = BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default($this$DesktopKeepWatchingCard_u24lambda_u2415.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, RangesKt.coerceIn(item.getProgressPercent(), 0.0f, 1.0f)), 0.0f, 1, (Object) null), ProgressAccent, (Shape) null, 2, (Object) null), $composer2, 0);
            $composer2.endNode();
            modifier5 = SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs($this$DesktopKeepWatchingCard_u24lambda_u2415.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(8.0f)), Dp.constructor-impl(28.0f));
            invalid$iv3 = $composer2.changed(closeAlpha$delegate);
            Object it$iv16 = $composer2.rememberedValue();
            if (invalid$iv3) {
                Object value$iv110 = (v1) -> {
                    return DesktopKeepWatchingCard$lambda$14$2$0(r0, v1);
                };
                modifier5 = modifier5;
                $composer2.updateRememberedValue(value$iv110);
                obj8 = value$iv110;
            } else {
                Object value$iv111 = (v1) -> {
                    return DesktopKeepWatchingCard$lambda$14$2$0(r0, v1);
                };
                modifier5 = modifier5;
                $composer2.updateRememberedValue(value$iv111);
                obj8 = value$iv111;
            }
            Modifier modifier12 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier5, (Function1) obj8), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            boolean zDesktopKeepWatchingCard$lambda$2 = DesktopKeepWatchingCard$lambda$1(hovered$delegate);
            it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv112 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv112);
                obj9 = value$iv112;
            } else {
                obj9 = it$iv6;
            }
            MutableInteractionSource mutableInteractionSource4 = (MutableInteractionSource) obj9;
            modifier6 = modifier12;
            mutableInteractionSource2 = mutableInteractionSource4;
            indication2 = null;
            z5 = zDesktopKeepWatchingCard$lambda$2;
            str3 = null;
            role2 = null;
            it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv113 = () -> {
                    return DesktopKeepWatchingCard$lambda$14$4$0(r0);
                };
                modifier6 = modifier6;
                mutableInteractionSource2 = mutableInteractionSource2;
                indication2 = null;
                z5 = z5;
                str3 = null;
                role2 = null;
                $composer2.updateRememberedValue(value$iv113);
                obj10 = value$iv113;
            } else {
                obj10 = it$iv7;
            }
            Modifier modifier$iv8 = ClickableKt.clickable-O2vRcR0$default(modifier6, mutableInteractionSource2, indication2, z5, str3, role2, (Function0) obj10, 24, (Object) null);
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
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
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.Rounded.INSTANCE), "Quitar de Seguir Viendo", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier13 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return DesktopKeepWatchingCard$lambda$15(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final boolean DesktopKeepWatchingCard$lambda$1(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void DesktopKeepWatchingCard$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final void DesktopKeepWatchingCard$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Unit DesktopKeepWatchingCard$lambda$7$0(Function1 $onDelete, KeepWatchingItem $item, MutableState $confirmDelete$delegate) {
        $onDelete.invoke($item);
        DesktopKeepWatchingCard$lambda$5($confirmDelete$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopKeepWatchingCard$lambda$8$0(MutableState $confirmDelete$delegate) {
        DesktopKeepWatchingCard$lambda$5($confirmDelete$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopKeepWatchingCard$lambda$11$0(Function1 $onClick, KeepWatchingItem $item) {
        $onClick.invoke($item);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopKeepWatchingCard$lambda$12$0(MutableState $hovered$delegate, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        Intrinsics.checkNotNullParameter($this$onPointerEvent, "$this$onPointerEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        DesktopKeepWatchingCard$lambda$2($hovered$delegate, true);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopKeepWatchingCard$lambda$13$0(MutableState $hovered$delegate, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        Intrinsics.checkNotNullParameter($this$onPointerEvent, "$this$onPointerEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        DesktopKeepWatchingCard$lambda$2($hovered$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopKeepWatchingCard$lambda$14$4$0(MutableState $confirmDelete$delegate) {
        DesktopKeepWatchingCard$lambda$5($confirmDelete$delegate, true);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopKeepWatchingCard$lambda$14$2$0(State $closeAlpha$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number) $closeAlpha$delegate.getValue()).floatValue());
        return Unit.INSTANCE;
    }
}
