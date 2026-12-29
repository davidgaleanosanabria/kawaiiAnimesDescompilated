package com.darkdeveloper.kawaiianimes.ui.player.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CastKt;
import androidx.compose.material.icons.rounded.PlayArrowKt;
import androidx.compose.material.icons.rounded.TvKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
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
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.Dialog_skikoKt;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevice;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevicePreference;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDiscoveryState;
import com.darkdeveloper.kawaiianimes.domain.cast.ChromecastDiscoveryStatus;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CastDevicePicker.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/components/CastDevicePickerKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0089\u0001\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010H\u0007b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u0002\u0010\u0013\u001a'\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\fH\u0003b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u0002\u0010\u001a\u001aa\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020\"H\u0003b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u0002\u0010#\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006$"}, d2 = {"CastPickerRed", "Landroidx/compose/ui/graphics/Color;", "J", "CastDevicePicker", "", "devices", "", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "lastDevice", "discovery", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;", "error", "", "onSelect", "Lkotlin/Function1;", "onRetry", "Lkotlin/Function0;", "onExternalCast", "onDismiss", "(Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "CastSectionLabel", "text", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "CastDeviceRow", "device", "online", "", "compact", "checking", "chromecastStatus", "Lcom/darkdeveloper/kawaiianimes/domain/cast/ChromecastDiscoveryStatus;", "(Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;ZLkotlin/jvm/functions/Function1;ZZLcom/darkdeveloper/kawaiianimes/domain/cast/ChromecastDiscoveryStatus;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nCastDevicePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastDevicePicker.kt\ncom/darkdeveloper/kawaiianimes/ui/player/components/CastDevicePickerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 14 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 15 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,170:1\n142#2:171\n142#2:172\n142#2:173\n142#2:180\n142#2:213\n142#2:249\n142#2:286\n142#2:316\n142#2:349\n142#2:350\n142#2:377\n142#2:378\n142#2:379\n142#2:386\n142#2:452\n142#2:484\n142#2:485\n142#2:517\n142#2:526\n142#2:563\n142#2:568\n142#2:569\n142#2:570\n142#2:577\n142#2:578\n142#2:614\n142#2:619\n1047#3,6:174\n1047#3,6:380\n1047#3,6:571\n99#4:181\n96#4,9:182\n106#4:290\n99#4:317\n96#4,9:318\n106#4:354\n99#4:419\n95#4,10:420\n106#4:567\n99#4:579\n97#4,8:580\n106#4:613\n81#5,6:191\n88#5,6:206\n81#5,6:223\n88#5,6:238\n96#5:247\n81#5,6:260\n88#5,6:275\n96#5:284\n96#5:289\n81#5,6:327\n88#5,6:342\n96#5:353\n81#5,6:397\n88#5,6:412\n81#5,6:430\n88#5,6:445\n81#5,6:462\n88#5,6:477\n81#5,6:495\n88#5,6:510\n96#5:520\n96#5:524\n81#5,6:537\n88#5,6:552\n96#5:561\n96#5:566\n81#5,6:588\n88#5,6:603\n96#5:612\n96#5:617\n402#6,9:197\n411#6:212\n402#6,9:229\n411#6,3:244\n402#6,9:266\n411#6,3:281\n412#6,2:287\n402#6,9:333\n411#6:348\n412#6,2:351\n402#6,9:403\n411#6:418\n402#6,9:436\n411#6:451\n402#6,9:468\n411#6:483\n402#6,9:501\n411#6:516\n412#6,2:518\n412#6,2:522\n402#6,9:543\n411#6,3:558\n412#6,2:564\n402#6,9:594\n411#6,3:609\n412#6,2:615\n70#7:214\n68#7,8:215\n77#7:248\n70#7:453\n68#7,8:454\n70#7:486\n68#7,8:487\n77#7:521\n77#7:525\n87#8:250\n84#8,9:251\n94#8:285\n87#8:387\n84#8,9:388\n87#8:527\n84#8,9:528\n94#8:562\n94#8:618\n57#9:291\n61#9:294\n57#9:305\n61#9:308\n57#9:314\n60#10:292\n70#10:295\n53#10,8:297\n60#10:306\n70#10:309\n53#10,3:311\n60#10:315\n23#11:293\n23#11:307\n30#12:296\n30#12:310\n1#13:355\n296#14,2:356\n2091#14,3:358\n777#14:361\n873#14,2:362\n169#15,13:364\n*S KotlinDebug\n*F\n+ 1 CastDevicePicker.kt\ncom/darkdeveloper/kawaiianimes/ui/player/components/CastDevicePickerKt\n*L\n141#1:171\n147#1:172\n148#1:173\n149#1:180\n150#1:213\n153#1:249\n167#1:286\n100#1:316\n102#1:349\n103#1:350\n50#1:377\n52#1:378\n53#1:379\n64#1:386\n66#1:452\n67#1:484\n68#1:485\n69#1:517\n72#1:526\n78#1:563\n83#1:568\n87#1:569\n88#1:570\n117#1:577\n118#1:578\n132#1:614\n48#1:619\n149#1:174,6\n55#1:380,6\n88#1:571,6\n147#1:181\n147#1:182,9\n147#1:290\n100#1:317\n100#1:318,9\n100#1:354\n65#1:419\n65#1:420,10\n65#1:567\n118#1:579\n118#1:580,8\n118#1:613\n147#1:191,6\n147#1:206,6\n150#1:223,6\n150#1:238,6\n150#1:247\n154#1:260,6\n154#1:275,6\n154#1:284\n147#1:289\n100#1:327,6\n100#1:342,6\n100#1:353\n51#1:397,6\n51#1:412,6\n65#1:430,6\n65#1:445,6\n66#1:462,6\n66#1:477,6\n68#1:495,6\n68#1:510,6\n68#1:520\n66#1:524\n73#1:537,6\n73#1:552,6\n73#1:561\n65#1:566\n118#1:588,6\n118#1:603,6\n118#1:612\n51#1:617\n147#1:197,9\n147#1:212\n150#1:229,9\n150#1:244,3\n154#1:266,9\n154#1:281,3\n147#1:287,2\n100#1:333,9\n100#1:348\n100#1:351,2\n51#1:403,9\n51#1:418\n65#1:436,9\n65#1:451\n66#1:468,9\n66#1:483\n68#1:501,9\n68#1:516\n68#1:518,2\n66#1:522,2\n73#1:543,9\n73#1:558,3\n65#1:564,2\n118#1:594,9\n118#1:609,3\n51#1:615,2\n150#1:214\n150#1:215,8\n150#1:248\n66#1:453\n66#1:454,8\n68#1:486\n68#1:487,8\n68#1:521\n66#1:525\n154#1:250\n154#1:251,9\n154#1:285\n51#1:387\n51#1:388,9\n73#1:527\n73#1:528,9\n73#1:562\n51#1:618\n58#1:291\n58#1:294\n61#1:305\n61#1:308\n61#1:314\n58#1:292\n58#1:295\n58#1:297,8\n61#1:306\n61#1:309\n61#1:311,3\n61#1:315\n58#1:293\n61#1:307\n58#1:296\n61#1:310\n89#1:356,2\n93#1:358,3\n95#1:361\n95#1:362,2\n95#1:364,13\n*E\n"})
public final class CastDevicePickerKt {
    private static final long CastPickerRed = ColorKt.Color(4294914399L);

    private static final Unit CastSectionLabel$lambda$0(String $text, int $$changed, Composer $composer, int $force) {
        CastSectionLabel($text, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit CastDeviceRow$lambda$2(CastDevice $device, boolean $online, Function1 $onSelect, boolean $compact, boolean $checking, ChromecastDiscoveryStatus $chromecastStatus, int $$changed, int $$default, Composer $composer, int $force) {
        CastDeviceRow($device, $online, $onSelect, $compact, $checking, $chromecastStatus, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 336574962, startOffset = 1321, endOffset = 8643)
    @Composable
    private static void CastDevicePicker(List<CastDevice> list, CastDevice lastDevice, CastDiscoveryState discovery, String error, Function1<? super CastDevice, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, Function0<Unit> function3, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(list, "devices");
        Intrinsics.checkNotNullParameter(discovery, "discovery");
        Intrinsics.checkNotNullParameter(function1, "onSelect");
        Intrinsics.checkNotNullParameter(function0, "onRetry");
        Intrinsics.checkNotNullParameter(function3, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(336574962);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(lastDevice) : $composer2.changedInstance(lastDevice) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(discovery) : $composer2.changedInstance(discovery) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(error) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 8388608 : 4194304;
        }
        if (!$composer2.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(336574962, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDevicePicker (CastDevicePicker.kt:42)");
            }
            CastDevicePreference castDevicePreference = CastDevicePreference.INSTANCE;
            CastDevicePreference.Choices choices = CastDevicePreference.choices(list, lastDevice);
            List<CastDevice> devices = choices.getDevices();
            CastDevice preferredLastDevice = choices.getLastDevice();
            Dialog_skikoKt.Dialog(function3, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(62565499, true, (v8, v9) -> {
                return CastDevicePicker$lambda$0(r4, r5, r6, r7, r8, r9, r10, r11, v8, v9);
            }, $composer2, 54), $composer2, 432 | (14 & ($dirty >> 21)), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return CastDevicePicker$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 62565499, startOffset = 1848, endOffset = 8641)
    @Composable
    private static final Unit CastDevicePicker$lambda$0(String $error, CastDiscoveryState $discovery, CastDevice $preferredLastDevice, List $displayDevices, Function1 $onSelect, Function0 $onDismiss, Function0 $onRetry, Function0 $onExternalCast, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(62565499, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDevicePicker.<anonymous> (CastDevicePicker.kt:47)");
            }
            BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.padding-3ABfNKs(WindowInsetsPadding_skikoKt.safeDrawingPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null)), Dp.constructor-impl(16.0f)), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(310242149, true, (v8, v9, v10) -> {
                return CastDevicePicker$lambda$0$0(r5, r6, r7, r8, r9, r10, r11, r12, v8, v9, v10);
            }, $composer, 54), $composer, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 310242149, startOffset = 1937, endOffset = 8635)
    @Composable
    private static final Unit CastDevicePicker$lambda$0$0(String $error, CastDiscoveryState $discovery, CastDevice $preferredLastDevice, List $displayDevices, Function1 $onSelect, Function0 $onDismiss, Function0 $onRetry, Function0 $onExternalCast, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(310242149, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDevicePicker.<anonymous>.<anonymous> (CastDevicePicker.kt:48)");
            }
            boolean z = Dp.compareTo-0680j_4($this$BoxWithConstraints.getMaxWidth-D9Ej5fM(), $this$BoxWithConstraints.getMaxHeight-D9Ej5fM()) > 0;
            boolean landscape = z;
            boolean compact = z && Dp.compareTo-0680j_4($this$BoxWithConstraints.getMaxHeight-D9Ej5fM(), Dp.constructor-impl(440.0f)) < 0;
            Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(TestTagKt.testTag(SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default($this$BoxWithConstraints.align(Modifier.Companion, Alignment.Companion.getCenter()), 0.0f, Dp.constructor-impl(390.0f), 1, (Object) null), 0.0f, 1, (Object) null), landscape ? 1.0f : 0.9f), "cast-device-picker"), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(30.0f))), ColorKt.Color(4061862691L), (Shape) null, 2, (Object) null);
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = CastDevicePickerKt::CastDevicePicker$lambda$0$0$0$0;
                modifier = modifier;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(BorderKt.border-xT4_qwU(DrawModifierKt.drawWithCache(modifier, (Function1) obj), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(30.0f))), compact ? Dp.constructor-impl(14.0f) : Dp.constructor-impl(18.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope $this$CastDevicePicker_u24lambda_u240_u240_u241 = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv2 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$CastDevicePicker_u24lambda_u240_u240_u241_u240 = RowScopeInstance.INSTANCE;
            Modifier modifier$iv3 = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(52.0f));
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv3);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            CastOverlayKt.CastRadar($discovery.getSearching(), 0.0f, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(52.0f)), $composer, 384, 2);
            Modifier modifier$iv4 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36.0f)), CastPickerRed, RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv4);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(TvKt.getTv(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(21.0f)), Color.Companion.getWhite-0d7_KjU(), $composer, 3504, 0);
            $composer.endNode();
            $composer.endNode();
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10.0f)), $composer, 6);
            Modifier modifier$iv5 = RowScope.weight$default($this$CastDevicePicker_u24lambda_u240_u240_u241_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, 0);
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv5);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Transmitir a", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(22), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597830, 0, 262058);
            TextKt.Text-Nvy7gAk($discovery.getSearching() ? "Buscando en tu red…" : $displayDevices.size() + " disponibles", (Modifier) null, CastOverlayKt.getCastMuted(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), $composer, 0, 0, 131066);
            $composer.endNode();
            Modifier modifier2 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.09f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape());
            ComposableSingletons$CastDevicePickerKt composableSingletons$CastDevicePickerKt = ComposableSingletons$CastDevicePickerKt.INSTANCE;
            IconButtonKt.IconButton($onDismiss, modifier2, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$CastDevicePickerKt.lambda$483656685, $composer, 1572864, 60);
            $composer.endNode();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
            String dlnaError = $error;
            if (dlnaError == null) {
                dlnaError = $discovery.getDlnaError();
                if (dlnaError == null) {
                    dlnaError = $discovery.getChromecastStatus() == ChromecastDiscoveryStatus.UNAVAILABLE ? "No se pudo iniciar Chromecast. Pulsa «Buscar de nuevo»." : null;
                }
            }
            String discoveryError = dlnaError;
            if (dlnaError != null) {
                $composer.startReplaceGroup(979282135);
                TextKt.Text-Nvy7gAk(discoveryError, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(10.0f), 7, (Object) null), ColorKt.Color(4294954890L), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), $composer, 432, 0, 131064);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(979432051);
                $composer.endReplaceGroup();
            }
            Modifier modifierWeight$default = ColumnScope.weight$default($this$CastDevicePicker_u24lambda_u240_u240_u241, Modifier.Companion, 1.0f, false, 2, (Object) null);
            LazyListState lazyListState = null;
            PaddingValues paddingValues = null;
            boolean z2 = false;
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(compact ? Dp.constructor-impl(6.0f) : Dp.constructor-impl(9.0f));
            Alignment.Horizontal horizontal = null;
            FlingBehavior flingBehavior = null;
            boolean z3 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv = $composer.changedInstance($preferredLastDevice) | $composer.changedInstance($displayDevices) | $composer.changed($onSelect) | $composer.changed(compact) | $composer.changedInstance($discovery);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v5) -> {
                    return CastDevicePicker$lambda$0$0$1$1$0(r0, r1, r2, r3, r4, v5);
                };
                modifierWeight$default = modifierWeight$default;
                lazyListState = null;
                paddingValues = null;
                z2 = false;
                vertical = vertical;
                horizontal = null;
                flingBehavior = null;
                z3 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            LazyDslKt.LazyColumn(modifierWeight$default, lazyListState, paddingValues, z2, vertical, horizontal, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj2, $composer, 0, 0, 1006);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            Modifier modifier$iv6 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer, 6);
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv6);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv6);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$CastDevicePicker_u24lambda_u240_u240_u241_u242 = RowScopeInstance.INSTANCE;
            boolean z4 = ($discovery.getSearching() && $discovery.getDlnaError() == null && $discovery.getChromecastStatus() != ChromecastDiscoveryStatus.UNAVAILABLE) ? false : true;
            Modifier modifierWeight$default2 = RowScope.weight$default($this$CastDevicePicker_u24lambda_u240_u240_u241_u242, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposableSingletons$CastDevicePickerKt composableSingletons$CastDevicePickerKt2 = ComposableSingletons$CastDevicePickerKt.INSTANCE;
            ButtonKt.TextButton($onRetry, modifierWeight$default2, z4, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$CastDevicePickerKt.f69lambda$618918569, $composer, 805306368, 504);
            if ($onExternalCast != null) {
                $composer.startReplaceGroup(-257198098);
                Modifier modifierWeight$default3 = RowScope.weight$default($this$CastDevicePicker_u24lambda_u240_u240_u241_u242, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposableSingletons$CastDevicePickerKt composableSingletons$CastDevicePickerKt3 = ComposableSingletons$CastDevicePickerKt.INSTANCE;
                ButtonKt.TextButton($onExternalCast, modifierWeight$default3, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$CastDevicePickerKt.lambda$1015624156, $composer, 805306368, 508);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(617156814);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (compact) {
                $composer.startReplaceGroup(983145107);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(982929843);
                TextKt.Text-Nvy7gAk("Ambos dispositivos deben estar en la misma red local.", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8.0f), 0.0f, 0.0f, 13, (Object) null), Color.copy-wmQWz5c$default(CastOverlayKt.getCastMuted(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), $composer, 54, 0, 131064);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final DrawResult CastDevicePicker$lambda$0$0$0$0(CacheDrawScope $this$drawWithCache) {
        Intrinsics.checkNotNullParameter($this$drawWithCache, "$this$drawWithCache");
        Brush.Companion companion = Brush.Companion;
        List listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.Color(4292751698L), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
        $this$drawWithCache.getSize-NH-jbRc();
        float x$iv = Float.intBitsToFloat((int) (0 >> 32)) * 0.95f;
        float y$iv = Float.intBitsToFloat((int) $this$drawWithCache.getSize-NH-jbRc()) * 0.12f;
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        long j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        $this$drawWithCache.getSize-NH-jbRc();
        Brush redGlow = Brush.Companion.radialGradient-P_Vx-Ks$default(companion, listListOf, j, Float.intBitsToFloat((int) (0 >> 32)) * 0.92f, 0, 8, (Object) null);
        Brush.Companion companion2 = Brush.Companion;
        List listListOf2 = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.Color(4283651496L), 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
        $this$drawWithCache.getSize-NH-jbRc();
        float x$iv2 = Float.intBitsToFloat((int) (0 >> 32)) * 0.05f;
        float y$iv2 = Float.intBitsToFloat((int) $this$drawWithCache.getSize-NH-jbRc()) * 0.78f;
        long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
        long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
        long j2 = Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
        $this$drawWithCache.getSize-NH-jbRc();
        Brush blueGlow = Brush.Companion.radialGradient-P_Vx-Ks$default(companion2, listListOf2, j2, Float.intBitsToFloat((int) (0 >> 32)) * 0.95f, 0, 8, (Object) null);
        return $this$drawWithCache.onDrawBehind((v2) -> {
            return CastDevicePicker$lambda$0$0$0$0$0(r1, r2, v2);
        });
    }

    private static final Unit CastDevicePicker$lambda$0$0$0$0$0(Brush $redGlow, Brush $blueGlow, DrawScope $this$onDrawBehind) {
        Intrinsics.checkNotNullParameter($this$onDrawBehind, "$this$onDrawBehind");
        DrawScope.drawRect-AsUm42w$default($this$onDrawBehind, $redGlow, 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 126, (Object) null);
        DrawScope.drawRect-AsUm42w$default($this$onDrawBehind, $blueGlow, 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 126, (Object) null);
        return Unit.INSTANCE;
    }

    private static final Unit CastDevicePicker$lambda$0$0$1$1$0(CastDevice $preferredLastDevice, List $displayDevices, CastDiscoveryState $discovery, final Function1 $onSelect, final boolean $compact, LazyListScope $this$LazyColumn) {
        CastDevice castDevice;
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        if ($preferredLastDevice != null) {
            Iterator it = $displayDevices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                Object element$iv = it.next();
                CastDevice it2 = (CastDevice) element$iv;
                if (Intrinsics.areEqual(it2.getStableId(), $preferredLastDevice.getStableId()) && it2.getType() == $preferredLastDevice.getType()) {
                    obj = element$iv;
                    break;
                }
            }
            castDevice = (CastDevice) obj;
        } else {
            castDevice = null;
        }
        CastDevice remembered = castDevice;
        if ($preferredLastDevice != null) {
            ComposableSingletons$CastDevicePickerKt composableSingletons$CastDevicePickerKt = ComposableSingletons$CastDevicePickerKt.INSTANCE;
            LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableSingletons$CastDevicePickerKt.f68lambda$1952356911, 3, (Object) null);
            LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(2089008200, true, (v5, v6, v7) -> {
                return CastDevicePicker$lambda$0$0$1$1$0$1(r5, r6, r7, r8, r9, v5, v6, v7);
            }), 3, (Object) null);
            List $this$any$iv = $displayDevices;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it3 = $this$any$iv.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z = false;
                        break;
                    }
                    CastDevice it4 = (CastDevice) it3.next();
                    if ((Intrinsics.areEqual(it4.getStableId(), $preferredLastDevice.getStableId()) && it4.getType() == $preferredLastDevice.getType()) ? false : true) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (z) {
                ComposableSingletons$CastDevicePickerKt composableSingletons$CastDevicePickerKt2 = ComposableSingletons$CastDevicePickerKt.INSTANCE;
                LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableSingletons$CastDevicePickerKt.lambda$1006188908, 3, (Object) null);
            }
        }
        List $this$filterTo$iv$iv = $displayDevices;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            CastDevice it5 = (CastDevice) element$iv$iv;
            if ((Intrinsics.areEqual(it5.getStableId(), $preferredLastDevice != null ? $preferredLastDevice.getStableId() : null) && it5.getType() == $preferredLastDevice.getType()) ? false : true) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        final List items$iv = (List) destination$iv$iv;
        final Function1 key$iv = CastDevicePickerKt::CastDevicePicker$lambda$0$0$1$1$0$4;
        final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.player.components.CastDevicePickerKt$CastDevicePicker$lambda$0$0$1$1$0$$inlined$items$default$1
            private static Void invoke$177114cc() {
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return null;
            }
        };
        $this$LazyColumn.items(items$iv.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.player.components.CastDevicePickerKt$CastDevicePicker$lambda$0$0$1$1$0$$inlined$items$default$2
            private Object invoke(int index) {
                return key$iv.invoke(items$iv.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return key$iv.invoke(items$iv.get(((Number) p1).intValue()));
            }
        } : null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.player.components.CastDevicePickerKt$CastDevicePicker$lambda$0$0$1$1$0$$inlined$items$default$3
            private Object invoke(int index) {
                return contentType$iv.invoke(items$iv.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return contentType$iv.invoke(items$iv.get(((Number) p1).intValue()));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.player.components.CastDevicePickerKt$CastDevicePicker$lambda$0$0$1$1$0$$inlined$items$default$4
            @FunctionKeyMeta(key = 802480018, startOffset = 8961, endOffset = 8999)
            @Composable
            private void invoke(LazyItemScope $this$items, int it6, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it6) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                }
                CastDevice it7 = (CastDevice) items$iv.get(it6);
                $composer.startReplaceGroup(1512170492);
                Function1 function1 = $onSelect;
                boolean z2 = $compact;
                int i = CastDevice.$stable;
                CastDevicePickerKt.CastDeviceRow(it7, true, function1, z2, false, null, $composer, 48 | (14 & ((14 & $dirty) >> 3)), 48);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                LazyItemScope lazyItemScope = (LazyItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, i, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                    }
                    composer.startReplaceGroup(1512170492);
                    Function1 function1 = $onSelect;
                    boolean z2 = $compact;
                    int i2 = CastDevice.$stable;
                    CastDevicePickerKt.CastDeviceRow((CastDevice) items$iv.get(iIntValue), true, function1, z2, false, null, composer, 48 | (14 & ((14 & i) >> 3)), 48);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        if ($discovery.getSearching()) {
            LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-403494328, true, (v1, v2, v3) -> {
                return CastDevicePicker$lambda$0$0$1$1$0$6(r5, v1, v2, v3);
            }), 3, (Object) null);
        } else if ($displayDevices.isEmpty()) {
            ComposableSingletons$CastDevicePickerKt composableSingletons$CastDevicePickerKt3 = ComposableSingletons$CastDevicePickerKt.INSTANCE;
            LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableSingletons$CastDevicePickerKt.lambda$1225999793, 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2089008200, startOffset = 5300, endOffset = 5440)
    @Composable
    private static final Unit CastDevicePicker$lambda$0$0$1$1$0$1(CastDevice $remembered, CastDevice $preferredLastDevice, Function1 $onSelect, boolean $compact, CastDiscoveryState $discovery, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2089008200, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDevicePicker.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CastDevicePicker.kt:91)");
            }
            CastDevice castDevice = $remembered;
            if (castDevice == null) {
                castDevice = $preferredLastDevice;
            }
            CastDeviceRow(castDevice, $remembered != null, $onSelect, $compact, $discovery.getSearching(), $discovery.getChromecastStatus(), $composer, CastDevice.$stable, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Object CastDevicePicker$lambda$0$0$1$1$0$4(CastDevice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getType() + ":" + it.getStableId();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -403494328, startOffset = 5989, endOffset = 6590)
    @Composable
    private static final Unit CastDevicePicker$lambda$0$0$1$1$0$6(List $displayDevices, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-403494328, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDevicePicker.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CastDevicePicker.kt:99)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.05f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(18.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), CastOverlayKt.getCastViolet(), Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer, 390, 56);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk($displayDevices.isEmpty() ? "Buscando televisores…" : "Buscando más…", (Modifier) null, CastOverlayKt.getCastMuted(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262138);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 856564385, startOffset = 8665, endOffset = 8900)
    @Composable
    public static final void CastSectionLabel(String text, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(856564385);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        if ($composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(856564385, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastSectionLabel (CastDevicePicker.kt:138)");
            }
            TextKt.Text-Nvy7gAk(text, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6.0f), 0.0f, Dp.constructor-impl(2.0f), 5, (Object) null), CastOverlayKt.getCastMuted(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.4d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelSmall(), $composer2, 102236208 | (14 & $dirty), 0, 130744);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return CastSectionLabel$lambda$0(r1, r2, v2, v3);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x025f  */
    /* JADX WARN: Code duplicated, block: B:103:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:106:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:107:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:110:0x0352  */
    /* JADX WARN: Code duplicated, block: B:111:0x035a  */
    /* JADX WARN: Code duplicated, block: B:114:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:117:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:118:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:121:0x0451  */
    /* JADX WARN: Code duplicated, block: B:122:0x045a  */
    /* JADX WARN: Code duplicated, block: B:125:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:128:0x0512  */
    /* JADX WARN: Code duplicated, block: B:129:0x051e  */
    /* JADX WARN: Code duplicated, block: B:132:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:133:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:136:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:139:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:141:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:144:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:146:0x0602  */
    /* JADX WARN: Code duplicated, block: B:147:0x060c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0619  */
    /* JADX WARN: Code duplicated, block: B:151:0x061e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0657  */
    /* JADX WARN: Code duplicated, block: B:155:0x065d  */
    /* JADX WARN: Code duplicated, block: B:158:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:159:0x0711  */
    /* JADX WARN: Code duplicated, block: B:163:0x0731  */
    /* JADX WARN: Code duplicated, block: B:166:0x0743  */
    /* JADX WARN: Code duplicated, block: B:169:0x075b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00df  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:53:0x0107  */
    /* JADX WARN: Code duplicated, block: B:54:0x010b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Code duplicated, block: B:58:0x011e  */
    /* JADX WARN: Code duplicated, block: B:62:0x012f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0133  */
    /* JADX WARN: Code duplicated, block: B:66:0x0140  */
    /* JADX WARN: Code duplicated, block: B:68:0x0148  */
    /* JADX WARN: Code duplicated, block: B:71:0x0152  */
    /* JADX WARN: Code duplicated, block: B:74:0x015d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0168  */
    /* JADX WARN: Code duplicated, block: B:80:0x01da  */
    /* JADX WARN: Code duplicated, block: B:81:0x01de  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:92:0x0211  */
    /* JADX WARN: Code duplicated, block: B:95:0x021f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0257  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -284858456, startOffset = 8922, endOffset = 11087)
    @Composable
    public static final void CastDeviceRow(CastDevice device, boolean online, Function1<? super CastDevice, Unit> function1, boolean compact, boolean checking, ChromecastDiscoveryStatus chromecastStatus, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int iOrdinal;
        int i7;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier;
        boolean z2;
        String str;
        Role role;
        MutableInteractionSource mutableInteractionSource;
        boolean z3;
        boolean z4;
        boolean invalid$iv;
        Object obj;
        float f;
        Function0 factory$iv$iv$iv;
        float f2;
        Function0 factory$iv$iv$iv2;
        ImageVector tv;
        Function0 factory$iv$iv$iv3;
        String str2;
        String protocol;
        String str3;
        String missing;
        String strJoinToString$default;
        long jColor;
        Composer $composer2 = $composer.startRestartGroup(-284858456);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(device) : $composer2.changedInstance(device) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(online) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(compact) ? 2048 : 1024;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(checking)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i6 = $dirty;
                        if (chromecastStatus == null) {
                            iOrdinal = -1;
                        } else {
                            iOrdinal = chromecastStatus.ordinal();
                        }
                        if ($composer2.changed(iOrdinal)) {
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
                            compact = false;
                        }
                        if ((i & 16) != 0) {
                            checking = false;
                        }
                        if ((i & 32) != 0) {
                            chromecastStatus = ChromecastDiscoveryStatus.IDLE;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-284858456, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDeviceRow (CastDevicePicker.kt:145)");
                        }
                        modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.09f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f)));
                        z2 = online;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        if (($dirty & 896) == 256) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(device))) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv = z3 | z4;
                        Object it$iv = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = () -> {
                                return CastDeviceRow$lambda$0$0(r0, r1);
                            };
                            modifier = modifier;
                            z2 = z2;
                            str = null;
                            role = null;
                            mutableInteractionSource = null;
                            $composer2.updateRememberedValue(value$iv);
                            obj = value$iv;
                        } else {
                            obj = it$iv;
                        }
                        Modifier modifier2 = ClickableKt.clickable-oSLSa3U$default(modifier, z2, str, role, mutableInteractionSource, (Function0) obj, 14, (Object) null);
                        if (compact) {
                            f = Dp.constructor-impl(10.0f);
                        } else {
                            f = Dp.constructor-impl(12.0f);
                        }
                        Modifier modifier$iv = PaddingKt.padding-3ABfNKs(modifier2, f);
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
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
                        RowScope $this$CastDeviceRow_u24lambda_u241 = RowScopeInstance.INSTANCE;
                        Modifier modifier3 = Modifier.Companion;
                        if (compact) {
                            f2 = Dp.constructor-impl(36.0f);
                        } else {
                            f2 = Dp.constructor-impl(42.0f);
                        }
                        Modifier modifier$iv2 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(modifier3, f2), CastPickerRed, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(13.0f)));
                        Alignment contentAlignment$iv = Alignment.Companion.getCenter();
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
                        if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                            tv = CastKt.getCast(Icons.Rounded.INSTANCE);
                        } else {
                            tv = TvKt.getTv(Icons.Rounded.INSTANCE);
                        }
                        IconKt.Icon-ww6aTOc(tv, (String) null, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer2, 3120, 4);
                        $composer2.endNode();
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer2, 6);
                        Modifier modifier$iv3 = RowScope.weight$default($this$CastDeviceRow_u24lambda_u241, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk(device.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1573248, 24960, 241594);
                        if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                            str2 = "Chromecast";
                        } else {
                            str2 = "DLNA";
                        }
                        protocol = str2;
                        if (device.getType() != CastDevice.DeviceType.CHROMECAST && chromecastStatus == ChromecastDiscoveryStatus.INITIALIZING) {
                            str3 = "Preparando Chromecast…";
                        } else if (device.getType() != CastDevice.DeviceType.CHROMECAST && chromecastStatus == ChromecastDiscoveryStatus.UNAVAILABLE) {
                            str3 = "Chromecast no disponible. Vuelve a buscar.";
                        } else if (checking) {
                            str3 = "Buscando " + protocol + "…";
                        } else {
                            str3 = protocol + " no encontrado en esta búsqueda";
                        }
                        missing = str3;
                        if (online) {
                            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{protocol, device.getModel(), device.getAddress()}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                        } else {
                            strJoinToString$default = missing;
                        }
                        String str4 = strJoinToString$default;
                        if (online) {
                            jColor = CastOverlayKt.getCastMuted();
                        } else {
                            jColor = ColorKt.Color(4294954890L);
                        }
                        TextKt.Text-Nvy7gAk(str4, (Modifier) null, jColor, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodySmall(), $composer2, 0, 24960, 110586);
                        $composer2.endNode();
                        if (online) {
                            $composer2.startReplaceGroup(748295400);
                            IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE), "Transmitir a " + device.getName(), BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), Color.Companion.getWhite-0d7_KjU(), $composer2, 3072, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(748470302);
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
                        boolean z5 = compact;
                        boolean z6 = checking;
                        ChromecastDiscoveryStatus chromecastDiscoveryStatus = chromecastStatus;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return CastDeviceRow$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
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
                        compact = false;
                    }
                    if ((i & 16) != 0) {
                        checking = false;
                    }
                    if ((i & 32) != 0) {
                        chromecastStatus = ChromecastDiscoveryStatus.IDLE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-284858456, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDeviceRow (CastDevicePicker.kt:145)");
                    }
                    modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.09f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f)));
                    z2 = online;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    if (($dirty & 896) == 256) {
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
                    if (invalid$iv) {
                        Object value$iv2 = () -> {
                            return CastDeviceRow$lambda$0$0(r0, r1);
                        };
                        modifier = modifier;
                        z2 = z2;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        $composer2.updateRememberedValue(value$iv2);
                        obj = value$iv2;
                    } else {
                        Object value$iv3 = () -> {
                            return CastDeviceRow$lambda$0$0(r0, r1);
                        };
                        modifier = modifier;
                        z2 = z2;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        $composer2.updateRememberedValue(value$iv3);
                        obj = value$iv3;
                    }
                    Modifier modifier4 = ClickableKt.clickable-oSLSa3U$default(modifier, z2, str, role, mutableInteractionSource, (Function0) obj, 14, (Object) null);
                    if (compact) {
                        f = Dp.constructor-impl(10.0f);
                    } else {
                        f = Dp.constructor-impl(12.0f);
                    }
                    Modifier modifier$iv4 = PaddingKt.padding-3ABfNKs(modifier4, f);
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer2, 48);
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
                    RowScope $this$CastDeviceRow_u24lambda_u242 = RowScopeInstance.INSTANCE;
                    Modifier modifier5 = Modifier.Companion;
                    if (compact) {
                        f2 = Dp.constructor-impl(36.0f);
                    } else {
                        f2 = Dp.constructor-impl(42.0f);
                    }
                    Modifier modifier$iv5 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(modifier5, f2), CastPickerRed, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(13.0f)));
                    Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                    MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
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
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                        tv = CastKt.getCast(Icons.Rounded.INSTANCE);
                    } else {
                        tv = TvKt.getTv(Icons.Rounded.INSTANCE);
                    }
                    IconKt.Icon-ww6aTOc(tv, (String) null, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer2, 3120, 4);
                    $composer2.endNode();
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer2, 6);
                    Modifier modifier$iv6 = RowScope.weight$default($this$CastDeviceRow_u24lambda_u242, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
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
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(device.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1573248, 24960, 241594);
                    if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                        str2 = "Chromecast";
                    } else {
                        str2 = "DLNA";
                    }
                    protocol = str2;
                    if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                        if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                            if (checking) {
                                str3 = "Buscando " + protocol + "…";
                            } else {
                                str3 = protocol + " no encontrado en esta búsqueda";
                            }
                        } else if (checking) {
                            str3 = "Buscando " + protocol + "…";
                        } else {
                            str3 = protocol + " no encontrado en esta búsqueda";
                        }
                    } else if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                        if (checking) {
                            str3 = "Buscando " + protocol + "…";
                        } else {
                            str3 = protocol + " no encontrado en esta búsqueda";
                        }
                    } else if (checking) {
                        str3 = "Buscando " + protocol + "…";
                    } else {
                        str3 = protocol + " no encontrado en esta búsqueda";
                    }
                    missing = str3;
                    if (online) {
                        strJoinToString$default = missing;
                    } else {
                        strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{protocol, device.getModel(), device.getAddress()}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                    }
                    String str5 = strJoinToString$default;
                    if (online) {
                        jColor = CastOverlayKt.getCastMuted();
                    } else {
                        jColor = ColorKt.Color(4294954890L);
                    }
                    TextKt.Text-Nvy7gAk(str5, (Modifier) null, jColor, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodySmall(), $composer2, 0, 24960, 110586);
                    $composer2.endNode();
                    if (online) {
                        $composer2.startReplaceGroup(748295400);
                        IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE), "Transmitir a " + device.getName(), BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), Color.Companion.getWhite-0d7_KjU(), $composer2, 3072, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(748470302);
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
                    boolean z7 = compact;
                    boolean z8 = checking;
                    ChromecastDiscoveryStatus chromecastDiscoveryStatus2 = chromecastStatus;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return CastDeviceRow$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i4 = $dirty;
            i5 = 24576;
            $dirty = i4 | i5;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if (chromecastStatus == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = chromecastStatus.ordinal();
                    }
                    if ($composer2.changed(iOrdinal)) {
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
                        compact = false;
                    }
                    if ((i & 16) != 0) {
                        checking = false;
                    }
                    if ((i & 32) != 0) {
                        chromecastStatus = ChromecastDiscoveryStatus.IDLE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-284858456, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDeviceRow (CastDevicePicker.kt:145)");
                    }
                    modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.09f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f)));
                    z2 = online;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    if (($dirty & 896) == 256) {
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
                    if (invalid$iv) {
                        Object value$iv4 = () -> {
                            return CastDeviceRow$lambda$0$0(r0, r1);
                        };
                        modifier = modifier;
                        z2 = z2;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        $composer2.updateRememberedValue(value$iv4);
                        obj = value$iv4;
                    } else {
                        Object value$iv5 = () -> {
                            return CastDeviceRow$lambda$0$0(r0, r1);
                        };
                        modifier = modifier;
                        z2 = z2;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        $composer2.updateRememberedValue(value$iv5);
                        obj = value$iv5;
                    }
                    Modifier modifier6 = ClickableKt.clickable-oSLSa3U$default(modifier, z2, str, role, mutableInteractionSource, (Function0) obj, 14, (Object) null);
                    if (compact) {
                        f = Dp.constructor-impl(10.0f);
                    } else {
                        f = Dp.constructor-impl(12.0f);
                    }
                    Modifier modifier$iv7 = PaddingKt.padding-3ABfNKs(modifier6, f);
                    Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv3, $composer2, 48);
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
                    RowScope $this$CastDeviceRow_u24lambda_u243 = RowScopeInstance.INSTANCE;
                    Modifier modifier7 = Modifier.Companion;
                    if (compact) {
                        f2 = Dp.constructor-impl(36.0f);
                    } else {
                        f2 = Dp.constructor-impl(42.0f);
                    }
                    Modifier modifier$iv8 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(modifier7, f2), CastPickerRed, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(13.0f)));
                    Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                    MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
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
                    BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                    if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                        tv = CastKt.getCast(Icons.Rounded.INSTANCE);
                    } else {
                        tv = TvKt.getTv(Icons.Rounded.INSTANCE);
                    }
                    IconKt.Icon-ww6aTOc(tv, (String) null, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer2, 3120, 4);
                    $composer2.endNode();
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer2, 6);
                    Modifier modifier$iv9 = RowScope.weight$default($this$CastDeviceRow_u24lambda_u243, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 0);
                    int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(device.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1573248, 24960, 241594);
                    if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                        str2 = "Chromecast";
                    } else {
                        str2 = "DLNA";
                    }
                    protocol = str2;
                    if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                        if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                            if (checking) {
                                str3 = "Buscando " + protocol + "…";
                            } else {
                                str3 = protocol + " no encontrado en esta búsqueda";
                            }
                        } else if (checking) {
                            str3 = "Buscando " + protocol + "…";
                        } else {
                            str3 = protocol + " no encontrado en esta búsqueda";
                        }
                    } else if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                        if (checking) {
                            str3 = "Buscando " + protocol + "…";
                        } else {
                            str3 = protocol + " no encontrado en esta búsqueda";
                        }
                    } else if (checking) {
                        str3 = "Buscando " + protocol + "…";
                    } else {
                        str3 = protocol + " no encontrado en esta búsqueda";
                    }
                    missing = str3;
                    if (online) {
                        strJoinToString$default = missing;
                    } else {
                        strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{protocol, device.getModel(), device.getAddress()}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                    }
                    String str6 = strJoinToString$default;
                    if (online) {
                        jColor = CastOverlayKt.getCastMuted();
                    } else {
                        jColor = ColorKt.Color(4294954890L);
                    }
                    TextKt.Text-Nvy7gAk(str6, (Modifier) null, jColor, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodySmall(), $composer2, 0, 24960, 110586);
                    $composer2.endNode();
                    if (online) {
                        $composer2.startReplaceGroup(748295400);
                        IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE), "Transmitir a " + device.getName(), BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), Color.Companion.getWhite-0d7_KjU(), $composer2, 3072, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(748470302);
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
                    boolean z9 = compact;
                    boolean z10 = checking;
                    ChromecastDiscoveryStatus chromecastDiscoveryStatus3 = chromecastStatus;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return CastDeviceRow$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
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
                    compact = false;
                }
                if ((i & 16) != 0) {
                    checking = false;
                }
                if ((i & 32) != 0) {
                    chromecastStatus = ChromecastDiscoveryStatus.IDLE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-284858456, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDeviceRow (CastDevicePicker.kt:145)");
                }
                modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.09f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f)));
                z2 = online;
                str = null;
                role = null;
                mutableInteractionSource = null;
                if (($dirty & 896) == 256) {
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
                if (invalid$iv) {
                    Object value$iv6 = () -> {
                        return CastDeviceRow$lambda$0$0(r0, r1);
                    };
                    modifier = modifier;
                    z2 = z2;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv6);
                    obj = value$iv6;
                } else {
                    Object value$iv7 = () -> {
                        return CastDeviceRow$lambda$0$0(r0, r1);
                    };
                    modifier = modifier;
                    z2 = z2;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv7);
                    obj = value$iv7;
                }
                Modifier modifier8 = ClickableKt.clickable-oSLSa3U$default(modifier, z2, str, role, mutableInteractionSource, (Function0) obj, 14, (Object) null);
                if (compact) {
                    f = Dp.constructor-impl(10.0f);
                } else {
                    f = Dp.constructor-impl(12.0f);
                }
                Modifier modifier$iv10 = PaddingKt.padding-3ABfNKs(modifier8, f);
                Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv4, $composer2, 48);
                int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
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
                Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$CastDeviceRow_u24lambda_u244 = RowScopeInstance.INSTANCE;
                Modifier modifier9 = Modifier.Companion;
                if (compact) {
                    f2 = Dp.constructor-impl(36.0f);
                } else {
                    f2 = Dp.constructor-impl(42.0f);
                }
                Modifier modifier$iv11 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(modifier9, f2), CastPickerRed, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(13.0f)));
                Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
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
                Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                    tv = CastKt.getCast(Icons.Rounded.INSTANCE);
                } else {
                    tv = TvKt.getTv(Icons.Rounded.INSTANCE);
                }
                IconKt.Icon-ww6aTOc(tv, (String) null, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer2, 3120, 4);
                $composer2.endNode();
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer2, 6);
                Modifier modifier$iv12 = RowScope.weight$default($this$CastDeviceRow_u24lambda_u244, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 0);
                int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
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
                Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(device.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1573248, 24960, 241594);
                if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                    str2 = "Chromecast";
                } else {
                    str2 = "DLNA";
                }
                protocol = str2;
                if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                    if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                        if (checking) {
                            str3 = "Buscando " + protocol + "…";
                        } else {
                            str3 = protocol + " no encontrado en esta búsqueda";
                        }
                    } else if (checking) {
                        str3 = "Buscando " + protocol + "…";
                    } else {
                        str3 = protocol + " no encontrado en esta búsqueda";
                    }
                } else if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                    if (checking) {
                        str3 = "Buscando " + protocol + "…";
                    } else {
                        str3 = protocol + " no encontrado en esta búsqueda";
                    }
                } else if (checking) {
                    str3 = "Buscando " + protocol + "…";
                } else {
                    str3 = protocol + " no encontrado en esta búsqueda";
                }
                missing = str3;
                if (online) {
                    strJoinToString$default = missing;
                } else {
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{protocol, device.getModel(), device.getAddress()}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                }
                String str7 = strJoinToString$default;
                if (online) {
                    jColor = CastOverlayKt.getCastMuted();
                } else {
                    jColor = ColorKt.Color(4294954890L);
                }
                TextKt.Text-Nvy7gAk(str7, (Modifier) null, jColor, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodySmall(), $composer2, 0, 24960, 110586);
                $composer2.endNode();
                if (online) {
                    $composer2.startReplaceGroup(748295400);
                    IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE), "Transmitir a " + device.getName(), BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), Color.Companion.getWhite-0d7_KjU(), $composer2, 3072, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(748470302);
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
                boolean z11 = compact;
                boolean z12 = checking;
                ChromecastDiscoveryStatus chromecastDiscoveryStatus4 = chromecastStatus;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return CastDeviceRow$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i4 = $dirty;
                if ($composer2.changed(checking)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if (chromecastStatus == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = chromecastStatus.ordinal();
                    }
                    if ($composer2.changed(iOrdinal)) {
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
                        compact = false;
                    }
                    if ((i & 16) != 0) {
                        checking = false;
                    }
                    if ((i & 32) != 0) {
                        chromecastStatus = ChromecastDiscoveryStatus.IDLE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-284858456, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDeviceRow (CastDevicePicker.kt:145)");
                    }
                    modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.09f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f)));
                    z2 = online;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    if (($dirty & 896) == 256) {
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
                    if (invalid$iv) {
                        Object value$iv8 = () -> {
                            return CastDeviceRow$lambda$0$0(r0, r1);
                        };
                        modifier = modifier;
                        z2 = z2;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        $composer2.updateRememberedValue(value$iv8);
                        obj = value$iv8;
                    } else {
                        Object value$iv9 = () -> {
                            return CastDeviceRow$lambda$0$0(r0, r1);
                        };
                        modifier = modifier;
                        z2 = z2;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        $composer2.updateRememberedValue(value$iv9);
                        obj = value$iv9;
                    }
                    Modifier modifier10 = ClickableKt.clickable-oSLSa3U$default(modifier, z2, str, role, mutableInteractionSource, (Function0) obj, 14, (Object) null);
                    if (compact) {
                        f = Dp.constructor-impl(10.0f);
                    } else {
                        f = Dp.constructor-impl(12.0f);
                    }
                    Modifier modifier$iv13 = PaddingKt.padding-3ABfNKs(modifier10, f);
                    Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv5, $composer2, 48);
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
                    RowScope $this$CastDeviceRow_u24lambda_u245 = RowScopeInstance.INSTANCE;
                    Modifier modifier11 = Modifier.Companion;
                    if (compact) {
                        f2 = Dp.constructor-impl(36.0f);
                    } else {
                        f2 = Dp.constructor-impl(42.0f);
                    }
                    Modifier modifier$iv14 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(modifier11, f2), CastPickerRed, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(13.0f)));
                    Alignment contentAlignment$iv5 = Alignment.Companion.getCenter();
                    MeasurePolicy measurePolicy$iv14 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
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
                    BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                    if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                        tv = CastKt.getCast(Icons.Rounded.INSTANCE);
                    } else {
                        tv = TvKt.getTv(Icons.Rounded.INSTANCE);
                    }
                    IconKt.Icon-ww6aTOc(tv, (String) null, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer2, 3120, 4);
                    $composer2.endNode();
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer2, 6);
                    Modifier modifier$iv15 = RowScope.weight$default($this$CastDeviceRow_u24lambda_u245, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv15 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, 0);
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
                    ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(device.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1573248, 24960, 241594);
                    if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                        str2 = "Chromecast";
                    } else {
                        str2 = "DLNA";
                    }
                    protocol = str2;
                    if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                        if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                            if (checking) {
                                str3 = "Buscando " + protocol + "…";
                            } else {
                                str3 = protocol + " no encontrado en esta búsqueda";
                            }
                        } else if (checking) {
                            str3 = "Buscando " + protocol + "…";
                        } else {
                            str3 = protocol + " no encontrado en esta búsqueda";
                        }
                    } else if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                        if (checking) {
                            str3 = "Buscando " + protocol + "…";
                        } else {
                            str3 = protocol + " no encontrado en esta búsqueda";
                        }
                    } else if (checking) {
                        str3 = "Buscando " + protocol + "…";
                    } else {
                        str3 = protocol + " no encontrado en esta búsqueda";
                    }
                    missing = str3;
                    if (online) {
                        strJoinToString$default = missing;
                    } else {
                        strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{protocol, device.getModel(), device.getAddress()}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                    }
                    String str8 = strJoinToString$default;
                    if (online) {
                        jColor = CastOverlayKt.getCastMuted();
                    } else {
                        jColor = ColorKt.Color(4294954890L);
                    }
                    TextKt.Text-Nvy7gAk(str8, (Modifier) null, jColor, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodySmall(), $composer2, 0, 24960, 110586);
                    $composer2.endNode();
                    if (online) {
                        $composer2.startReplaceGroup(748295400);
                        IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE), "Transmitir a " + device.getName(), BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), Color.Companion.getWhite-0d7_KjU(), $composer2, 3072, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(748470302);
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
                    boolean z13 = compact;
                    boolean z14 = checking;
                    ChromecastDiscoveryStatus chromecastDiscoveryStatus5 = chromecastStatus;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return CastDeviceRow$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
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
                    compact = false;
                }
                if ((i & 16) != 0) {
                    checking = false;
                }
                if ((i & 32) != 0) {
                    chromecastStatus = ChromecastDiscoveryStatus.IDLE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-284858456, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDeviceRow (CastDevicePicker.kt:145)");
                }
                modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.09f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f)));
                z2 = online;
                str = null;
                role = null;
                mutableInteractionSource = null;
                if (($dirty & 896) == 256) {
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
                if (invalid$iv) {
                    Object value$iv10 = () -> {
                        return CastDeviceRow$lambda$0$0(r0, r1);
                    };
                    modifier = modifier;
                    z2 = z2;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv10);
                    obj = value$iv10;
                } else {
                    Object value$iv11 = () -> {
                        return CastDeviceRow$lambda$0$0(r0, r1);
                    };
                    modifier = modifier;
                    z2 = z2;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv11);
                    obj = value$iv11;
                }
                Modifier modifier12 = ClickableKt.clickable-oSLSa3U$default(modifier, z2, str, role, mutableInteractionSource, (Function0) obj, 14, (Object) null);
                if (compact) {
                    f = Dp.constructor-impl(10.0f);
                } else {
                    f = Dp.constructor-impl(12.0f);
                }
                Modifier modifier$iv16 = PaddingKt.padding-3ABfNKs(modifier12, f);
                Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv6, $composer2, 48);
                int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer2, modifier$iv16);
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
                Composer $this$Layout_u24lambda_u240$iv$iv16 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, Integer.valueOf(compositeKeyHash$iv$iv16), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv16, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$CastDeviceRow_u24lambda_u246 = RowScopeInstance.INSTANCE;
                Modifier modifier13 = Modifier.Companion;
                if (compact) {
                    f2 = Dp.constructor-impl(36.0f);
                } else {
                    f2 = Dp.constructor-impl(42.0f);
                }
                Modifier modifier$iv17 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(modifier13, f2), CastPickerRed, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(13.0f)));
                Alignment contentAlignment$iv6 = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv17 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                int compositeKeyHash$iv$iv17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv17 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer2, modifier$iv17);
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
                Composer $this$Layout_u24lambda_u240$iv$iv17 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, measurePolicy$iv17, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, localMap$iv$iv17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, Integer.valueOf(compositeKeyHash$iv$iv17), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv17, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                    tv = CastKt.getCast(Icons.Rounded.INSTANCE);
                } else {
                    tv = TvKt.getTv(Icons.Rounded.INSTANCE);
                }
                IconKt.Icon-ww6aTOc(tv, (String) null, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer2, 3120, 4);
                $composer2.endNode();
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer2, 6);
                Modifier modifier$iv18 = RowScope.weight$default($this$CastDeviceRow_u24lambda_u246, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv18 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer2, 0);
                int compositeKeyHash$iv$iv18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv18 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer2, modifier$iv18);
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
                Composer $this$Layout_u24lambda_u240$iv$iv18 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, measurePolicy$iv18, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, localMap$iv$iv18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, Integer.valueOf(compositeKeyHash$iv$iv18), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv18, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(device.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1573248, 24960, 241594);
                if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                    str2 = "Chromecast";
                } else {
                    str2 = "DLNA";
                }
                protocol = str2;
                if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                    if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                        if (checking) {
                            str3 = "Buscando " + protocol + "…";
                        } else {
                            str3 = protocol + " no encontrado en esta búsqueda";
                        }
                    } else if (checking) {
                        str3 = "Buscando " + protocol + "…";
                    } else {
                        str3 = protocol + " no encontrado en esta búsqueda";
                    }
                } else if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                    if (checking) {
                        str3 = "Buscando " + protocol + "…";
                    } else {
                        str3 = protocol + " no encontrado en esta búsqueda";
                    }
                } else if (checking) {
                    str3 = "Buscando " + protocol + "…";
                } else {
                    str3 = protocol + " no encontrado en esta búsqueda";
                }
                missing = str3;
                if (online) {
                    strJoinToString$default = missing;
                } else {
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{protocol, device.getModel(), device.getAddress()}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                }
                String str9 = strJoinToString$default;
                if (online) {
                    jColor = CastOverlayKt.getCastMuted();
                } else {
                    jColor = ColorKt.Color(4294954890L);
                }
                TextKt.Text-Nvy7gAk(str9, (Modifier) null, jColor, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodySmall(), $composer2, 0, 24960, 110586);
                $composer2.endNode();
                if (online) {
                    $composer2.startReplaceGroup(748295400);
                    IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE), "Transmitir a " + device.getName(), BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), Color.Companion.getWhite-0d7_KjU(), $composer2, 3072, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(748470302);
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
                boolean z15 = compact;
                boolean z16 = checking;
                ChromecastDiscoveryStatus chromecastDiscoveryStatus6 = chromecastStatus;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return CastDeviceRow$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i4 = $dirty;
        i5 = 24576;
        $dirty = i4 | i5;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i6 = $dirty;
                if (chromecastStatus == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = chromecastStatus.ordinal();
                }
                if ($composer2.changed(iOrdinal)) {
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
                    compact = false;
                }
                if ((i & 16) != 0) {
                    checking = false;
                }
                if ((i & 32) != 0) {
                    chromecastStatus = ChromecastDiscoveryStatus.IDLE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-284858456, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDeviceRow (CastDevicePicker.kt:145)");
                }
                modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.09f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f)));
                z2 = online;
                str = null;
                role = null;
                mutableInteractionSource = null;
                if (($dirty & 896) == 256) {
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
                if (invalid$iv) {
                    Object value$iv12 = () -> {
                        return CastDeviceRow$lambda$0$0(r0, r1);
                    };
                    modifier = modifier;
                    z2 = z2;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv12);
                    obj = value$iv12;
                } else {
                    Object value$iv13 = () -> {
                        return CastDeviceRow$lambda$0$0(r0, r1);
                    };
                    modifier = modifier;
                    z2 = z2;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv13);
                    obj = value$iv13;
                }
                Modifier modifier14 = ClickableKt.clickable-oSLSa3U$default(modifier, z2, str, role, mutableInteractionSource, (Function0) obj, 14, (Object) null);
                if (compact) {
                    f = Dp.constructor-impl(10.0f);
                } else {
                    f = Dp.constructor-impl(12.0f);
                }
                Modifier modifier$iv19 = PaddingKt.padding-3ABfNKs(modifier14, f);
                Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv19 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv7, $composer2, 48);
                int compositeKeyHash$iv$iv19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv19 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer2, modifier$iv19);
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
                Composer $this$Layout_u24lambda_u240$iv$iv19 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, measurePolicy$iv19, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, localMap$iv$iv19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, Integer.valueOf(compositeKeyHash$iv$iv19), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv19, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, materialized$iv$iv19, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$CastDeviceRow_u24lambda_u247 = RowScopeInstance.INSTANCE;
                Modifier modifier15 = Modifier.Companion;
                if (compact) {
                    f2 = Dp.constructor-impl(36.0f);
                } else {
                    f2 = Dp.constructor-impl(42.0f);
                }
                Modifier modifier$iv110 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(modifier15, f2), CastPickerRed, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(13.0f)));
                Alignment contentAlignment$iv7 = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                int compositeKeyHash$iv$iv110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv110 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv110);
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
                Composer $this$Layout_u24lambda_u240$iv$iv110 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, measurePolicy$iv110, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, localMap$iv$iv110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, Integer.valueOf(compositeKeyHash$iv$iv110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, materialized$iv$iv110, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
                if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                    tv = CastKt.getCast(Icons.Rounded.INSTANCE);
                } else {
                    tv = TvKt.getTv(Icons.Rounded.INSTANCE);
                }
                IconKt.Icon-ww6aTOc(tv, (String) null, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer2, 3120, 4);
                $composer2.endNode();
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer2, 6);
                Modifier modifier$iv111 = RowScope.weight$default($this$CastDeviceRow_u24lambda_u247, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv7 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer2, 0);
                int compositeKeyHash$iv$iv111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111);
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
                Composer $this$Layout_u24lambda_u240$iv$iv111 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, measurePolicy$iv111, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, localMap$iv$iv111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, Integer.valueOf(compositeKeyHash$iv$iv111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(device.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1573248, 24960, 241594);
                if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                    str2 = "Chromecast";
                } else {
                    str2 = "DLNA";
                }
                protocol = str2;
                if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                    if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                        if (checking) {
                            str3 = "Buscando " + protocol + "…";
                        } else {
                            str3 = protocol + " no encontrado en esta búsqueda";
                        }
                    } else if (checking) {
                        str3 = "Buscando " + protocol + "…";
                    } else {
                        str3 = protocol + " no encontrado en esta búsqueda";
                    }
                } else if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                    if (checking) {
                        str3 = "Buscando " + protocol + "…";
                    } else {
                        str3 = protocol + " no encontrado en esta búsqueda";
                    }
                } else if (checking) {
                    str3 = "Buscando " + protocol + "…";
                } else {
                    str3 = protocol + " no encontrado en esta búsqueda";
                }
                missing = str3;
                if (online) {
                    strJoinToString$default = missing;
                } else {
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{protocol, device.getModel(), device.getAddress()}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                }
                String str10 = strJoinToString$default;
                if (online) {
                    jColor = CastOverlayKt.getCastMuted();
                } else {
                    jColor = ColorKt.Color(4294954890L);
                }
                TextKt.Text-Nvy7gAk(str10, (Modifier) null, jColor, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodySmall(), $composer2, 0, 24960, 110586);
                $composer2.endNode();
                if (online) {
                    $composer2.startReplaceGroup(748295400);
                    IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE), "Transmitir a " + device.getName(), BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), Color.Companion.getWhite-0d7_KjU(), $composer2, 3072, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(748470302);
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
                boolean z17 = compact;
                boolean z18 = checking;
                ChromecastDiscoveryStatus chromecastDiscoveryStatus7 = chromecastStatus;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return CastDeviceRow$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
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
                compact = false;
            }
            if ((i & 16) != 0) {
                checking = false;
            }
            if ((i & 32) != 0) {
                chromecastStatus = ChromecastDiscoveryStatus.IDLE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-284858456, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDeviceRow (CastDevicePicker.kt:145)");
            }
            modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f))), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.09f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f)));
            z2 = online;
            str = null;
            role = null;
            mutableInteractionSource = null;
            if (($dirty & 896) == 256) {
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
            if (invalid$iv) {
                Object value$iv14 = () -> {
                    return CastDeviceRow$lambda$0$0(r0, r1);
                };
                modifier = modifier;
                z2 = z2;
                str = null;
                role = null;
                mutableInteractionSource = null;
                $composer2.updateRememberedValue(value$iv14);
                obj = value$iv14;
            } else {
                Object value$iv15 = () -> {
                    return CastDeviceRow$lambda$0$0(r0, r1);
                };
                modifier = modifier;
                z2 = z2;
                str = null;
                role = null;
                mutableInteractionSource = null;
                $composer2.updateRememberedValue(value$iv15);
                obj = value$iv15;
            }
            Modifier modifier16 = ClickableKt.clickable-oSLSa3U$default(modifier, z2, str, role, mutableInteractionSource, (Function0) obj, 14, (Object) null);
            if (compact) {
                f = Dp.constructor-impl(10.0f);
            } else {
                f = Dp.constructor-impl(12.0f);
            }
            Modifier modifier$iv112 = PaddingKt.padding-3ABfNKs(modifier16, f);
            Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv112 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv8, $composer2, 48);
            int compositeKeyHash$iv$iv112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv112 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv112);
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
            Composer $this$Layout_u24lambda_u240$iv$iv112 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, measurePolicy$iv112, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, localMap$iv$iv112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, Integer.valueOf(compositeKeyHash$iv$iv112), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, materialized$iv$iv112, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$CastDeviceRow_u24lambda_u248 = RowScopeInstance.INSTANCE;
            Modifier modifier17 = Modifier.Companion;
            if (compact) {
                f2 = Dp.constructor-impl(36.0f);
            } else {
                f2 = Dp.constructor-impl(42.0f);
            }
            Modifier modifier$iv113 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(modifier17, f2), CastPickerRed, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(13.0f)));
            Alignment contentAlignment$iv8 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv113 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
            int compositeKeyHash$iv$iv113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv113 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv113);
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
            Composer $this$Layout_u24lambda_u240$iv$iv113 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, measurePolicy$iv113, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, localMap$iv$iv113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, Integer.valueOf(compositeKeyHash$iv$iv113), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, materialized$iv$iv113, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
            if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                tv = CastKt.getCast(Icons.Rounded.INSTANCE);
            } else {
                tv = TvKt.getTv(Icons.Rounded.INSTANCE);
            }
            IconKt.Icon-ww6aTOc(tv, (String) null, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer2, 3120, 4);
            $composer2.endNode();
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer2, 6);
            Modifier modifier$iv114 = RowScope.weight$default($this$CastDeviceRow_u24lambda_u248, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv8 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv114 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer2, 0);
            int compositeKeyHash$iv$iv114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv114 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv114);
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
            Composer $this$Layout_u24lambda_u240$iv$iv114 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, measurePolicy$iv114, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, localMap$iv$iv114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, Integer.valueOf(compositeKeyHash$iv$iv114), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, materialized$iv$iv114, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(device.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1573248, 24960, 241594);
            if (device.getType() == CastDevice.DeviceType.CHROMECAST) {
                str2 = "Chromecast";
            } else {
                str2 = "DLNA";
            }
            protocol = str2;
            if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                    if (checking) {
                        str3 = "Buscando " + protocol + "…";
                    } else {
                        str3 = protocol + " no encontrado en esta búsqueda";
                    }
                } else if (checking) {
                    str3 = "Buscando " + protocol + "…";
                } else {
                    str3 = protocol + " no encontrado en esta búsqueda";
                }
            } else if (device.getType() != CastDevice.DeviceType.CHROMECAST) {
                if (checking) {
                    str3 = "Buscando " + protocol + "…";
                } else {
                    str3 = protocol + " no encontrado en esta búsqueda";
                }
            } else if (checking) {
                str3 = "Buscando " + protocol + "…";
            } else {
                str3 = protocol + " no encontrado en esta búsqueda";
            }
            missing = str3;
            if (online) {
                strJoinToString$default = missing;
            } else {
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{protocol, device.getModel(), device.getAddress()}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            }
            String str11 = strJoinToString$default;
            if (online) {
                jColor = CastOverlayKt.getCastMuted();
            } else {
                jColor = ColorKt.Color(4294954890L);
            }
            TextKt.Text-Nvy7gAk(str11, (Modifier) null, jColor, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodySmall(), $composer2, 0, 24960, 110586);
            $composer2.endNode();
            if (online) {
                $composer2.startReplaceGroup(748295400);
                IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE), "Transmitir a " + device.getName(), BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), Color.Companion.getWhite-0d7_KjU(), $composer2, 3072, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(748470302);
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
            boolean z19 = compact;
            boolean z110 = checking;
            ChromecastDiscoveryStatus chromecastDiscoveryStatus8 = chromecastStatus;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return CastDeviceRow$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Unit CastDeviceRow$lambda$0$0(Function1 $onSelect, CastDevice $device) {
        $onSelect.invoke($device);
        return Unit.INSTANCE;
    }

    private static final Unit CastDevicePicker$lambda$1(List $devices, CastDevice $lastDevice, CastDiscoveryState $discovery, String $error, Function1 $onSelect, Function0 $onRetry, Function0 $onExternalCast, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Intrinsics.checkNotNullParameter($devices, "devices");
        Intrinsics.checkNotNullParameter($discovery, "discovery");
        Intrinsics.checkNotNullParameter($onSelect, "onSelect");
        Intrinsics.checkNotNullParameter($onRetry, "onRetry");
        Intrinsics.checkNotNullParameter($onDismiss, "onDismiss");
        Composer composerStartRestartGroup = $composer.startRestartGroup(336574962);
        int i = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($devices) : composerStartRestartGroup.changedInstance($devices) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i |= (iUpdateChangedFlags & 64) == 0 ? composerStartRestartGroup.changed($lastDevice) : composerStartRestartGroup.changedInstance($lastDevice) ? 32 : 16;
        }
        if ((iUpdateChangedFlags & 384) == 0) {
            i |= (iUpdateChangedFlags & 512) == 0 ? composerStartRestartGroup.changed($discovery) : composerStartRestartGroup.changedInstance($discovery) ? 256 : 128;
        }
        if ((iUpdateChangedFlags & 3072) == 0) {
            i |= composerStartRestartGroup.changed($error) ? 2048 : 1024;
        }
        if ((iUpdateChangedFlags & 24576) == 0) {
            i |= composerStartRestartGroup.changedInstance($onSelect) ? 16384 : 8192;
        }
        if ((iUpdateChangedFlags & 196608) == 0) {
            i |= composerStartRestartGroup.changedInstance($onRetry) ? 131072 : 65536;
        }
        if ((iUpdateChangedFlags & 1572864) == 0) {
            i |= composerStartRestartGroup.changedInstance($onExternalCast) ? 1048576 : 524288;
        }
        if ((iUpdateChangedFlags & User32.WS_CAPTION) == 0) {
            i |= composerStartRestartGroup.changedInstance($onDismiss) ? 8388608 : 4194304;
        }
        if (composerStartRestartGroup.shouldExecute((i & 4793491) != 4793490, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(336574962, i, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDevicePicker (CastDevicePicker.kt:42)");
            }
            CastDevicePreference castDevicePreference = CastDevicePreference.INSTANCE;
            CastDevicePreference.Choices choices = CastDevicePreference.choices($devices, $lastDevice);
            List<CastDevice> devices = choices.getDevices();
            CastDevice lastDevice = choices.getLastDevice();
            Dialog_skikoKt.Dialog($onDismiss, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(62565499, true, (v8, v9) -> {
                return CastDevicePicker$lambda$0(r4, r5, r6, r7, r8, r9, r10, r11, v8, v9);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 432 | (14 & (i >> 21)), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return CastDevicePicker$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
        return Unit.INSTANCE;
    }
}
