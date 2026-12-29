package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CastKt;
import androidx.compose.material.icons.rounded.TvKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusEnterExitScope;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.FocusPropertiesKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevice;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevicePreference;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDiscoveryState;
import com.darkdeveloper.kawaiianimes.domain.cast.ChromecastDiscoveryStatus;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerUiState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopPlayerPanels.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerPanelsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000~\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001am\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0001b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0002\u0010\u0012\u001ag\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00040\f¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u001eH\u0003b\u0002\b\u0013b\f\b!\u0012\b\b\"\u0012\u0004\b\b(#¢\u0006\u0004\b\u001f\u0010 \u001a5\u0010$\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0003b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0002\u0010%\u001a7\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010\t\u001a\u00020\nH\u0003b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0002\u0010+\u001aI\u0010,\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000f2\u0018\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0/0.2\u0006\u00100\u001a\u000201H\u0003b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0002\u00102\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u00063"}, d2 = {"CastAccent", "Landroidx/compose/ui/graphics/Color;", "J", "DesktopPlayerPanel", "", "dialog", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;", "ui", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;", "cast", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;", "onSelectServer", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "onSelectLanguage", "", "onDismiss", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PlayerPanel", "title", "subtitle", "width", "Landroidx/compose/ui/unit/Dp;", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "PlayerPanel-TN_CM5M", "(Ljava/lang/String;Ljava/lang/String;FLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "DesktopCastPanel", "(Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CastPanelDevice", "device", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "online", "", "(Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;ZLcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;Landroidx/compose/runtime/Composer;I)V", "ShortcutColumn", "shortcuts", "", "Lkotlin/Pair;", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDesktopPlayerPanels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopPlayerPanels.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerPanelsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,246:1\n142#2:247\n142#2:248\n142#2:298\n142#2:317\n142#2:318\n142#2:382\n142#2:422\n142#2:423\n142#2:473\n142#2:506\n142#2:549\n142#2:592\n142#2:621\n142#2:626\n1047#3,6:249\n1047#3,6:255\n1047#3,6:292\n1047#3,6:299\n1047#3,6:305\n1047#3,6:311\n1047#3,6:467\n70#4:261\n68#4,8:262\n77#4:466\n81#5,6:270\n88#5,6:285\n81#5,6:328\n88#5,6:343\n81#5,6:360\n88#5,6:375\n81#5,6:392\n88#5,6:407\n96#5:416\n96#5:420\n81#5,6:433\n88#5,6:448\n96#5:457\n96#5:461\n96#5:465\n81#5,6:483\n88#5,6:498\n81#5,6:518\n88#5,6:533\n96#5:542\n96#5:547\n81#5,6:559\n88#5,6:574\n96#5:583\n81#5,6:599\n88#5,6:614\n96#5:624\n402#6,9:276\n411#6:291\n402#6,9:334\n411#6:349\n402#6,9:366\n411#6:381\n402#6,9:398\n411#6,3:413\n412#6,2:418\n402#6,9:439\n411#6,3:454\n412#6,2:459\n412#6,2:463\n402#6,9:489\n411#6:504\n402#6,9:524\n411#6,3:539\n412#6,2:545\n402#6,9:565\n411#6,3:580\n402#6,9:605\n411#6:620\n412#6,2:622\n87#7:319\n85#7,8:320\n87#7:383\n85#7,8:384\n94#7:417\n87#7:424\n85#7,8:425\n94#7:458\n94#7:462\n87#7:474\n85#7,8:475\n87#7:507\n83#7,10:508\n94#7:543\n94#7:548\n99#8:350\n96#8,9:351\n106#8:421\n99#8:550\n97#8,8:551\n106#8:584\n99#8,6:593\n106#8:625\n2199#9:505\n2200#9:544\n296#9,2:585\n832#9:587\n862#9,2:588\n2199#9,2:590\n*S KotlinDebug\n*F\n+ 1 DesktopPlayerPanels.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerPanelsKt\n*L\n87#1:247\n132#1:248\n144#1:298\n150#1:317\n151#1:318\n154#1:382\n164#1:422\n165#1:423\n236#1:473\n239#1:506\n90#1:549\n196#1:592\n197#1:621\n228#1:626\n136#1:249,6\n137#1:255,6\n141#1:292,6\n146#1:299,6\n147#1:305,6\n148#1:311,6\n227#1:467,6\n138#1:261\n138#1:262,8\n138#1:466\n138#1:270,6\n138#1:285,6\n143#1:328,6\n143#1:343,6\n153#1:360,6\n153#1:375,6\n154#1:392,6\n154#1:407,6\n154#1:416\n153#1:420\n163#1:433,6\n163#1:448,6\n163#1:457\n143#1:461\n138#1:465\n236#1:483,6\n236#1:498,6\n239#1:518,6\n239#1:533,6\n239#1:542\n236#1:547\n90#1:559,6\n90#1:574,6\n90#1:583\n196#1:599,6\n196#1:614,6\n196#1:624\n138#1:276,9\n138#1:291\n143#1:334,9\n143#1:349\n153#1:366,9\n153#1:381\n154#1:398,9\n154#1:413,3\n153#1:418,2\n163#1:439,9\n163#1:454,3\n143#1:459,2\n138#1:463,2\n236#1:489,9\n236#1:504\n239#1:524,9\n239#1:539,3\n236#1:545,2\n90#1:565,9\n90#1:580,3\n196#1:605,9\n196#1:620\n196#1:622,2\n143#1:319\n143#1:320,8\n154#1:383\n154#1:384,8\n154#1:417\n163#1:424\n163#1:425,8\n163#1:458\n143#1:462\n236#1:474\n236#1:475,8\n239#1:507\n239#1:508,10\n239#1:543\n236#1:548\n153#1:350\n153#1:351,9\n153#1:421\n90#1:550\n90#1:551,8\n90#1:584\n196#1:593,6\n196#1:625\n238#1:505\n238#1:544\n190#1:585,2\n193#1:587\n193#1:588,2\n194#1:590,2\n*E\n"})
public final class DesktopPlayerPanelsKt {
    private static final long CastAccent = ColorKt.Color(4290358783L);

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit DesktopPlayerPanel$lambda$3(DesktopPlayerDialog $dialog, PlayerUiState $ui, DesktopCastUi $cast, Function1 $onSelectServer, Function1 $onSelectLanguage, Function0 $onDismiss, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        DesktopPlayerPanel($dialog, $ui, $cast, $onSelectServer, $onSelectLanguage, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PlayerPanel_TN_CM5M$lambda$3(String $title, String $subtitle, float $width, Function0 $onDismiss, Function3 $content, int $$changed, int $$default, Composer $composer, int $force) {
        m1500PlayerPanelTN_CM5M($title, $subtitle, $width, $onDismiss, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopCastPanel$lambda$1(DesktopCastUi $cast, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        DesktopCastPanel($cast, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit CastPanelDevice$lambda$2(CastDevice $device, boolean $online, DesktopCastUi $cast, int $$changed, Composer $composer, int $force) {
        CastPanelDevice($device, $online, $cast, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ShortcutColumn$lambda$1(String $title, List $shortcuts, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        ShortcutColumn($title, $shortcuts, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1616266182, startOffset = 2580, endOffset = 5449)
    @Composable
    public static final void DesktopPlayerPanel(DesktopPlayerDialog dialog, PlayerUiState ui, DesktopCastUi cast, Function1<? super ResolvedServer, Unit> function1, Function1<? super String, Unit> function2, Function0<Unit> function0, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(cast, "cast");
        Intrinsics.checkNotNullParameter(function1, "onSelectServer");
        Intrinsics.checkNotNullParameter(function2, "onSelectLanguage");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(1616266182);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(dialog) : $composer2.changedInstance(dialog) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(ui) : $composer2.changedInstance(ui) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(cast) ? 256 : 128;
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
        if (!$composer2.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1616266182, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerPanel (DesktopPlayerPanels.kt:62)");
            }
            if (Intrinsics.areEqual(dialog, DesktopPlayerDialog.Server.INSTANCE)) {
                $composer2.startReplaceGroup(-1546351007);
                m1500PlayerPanelTN_CM5M("Seleccionar Servidor", "Elige de dónde se reproduce el episodio", 0.0f, function0, ComposableLambdaKt.rememberComposableLambda(-1323698782, true, (v2, v3, v4) -> {
                    return DesktopPlayerPanel$lambda$0(r6, r7, v2, v3, v4);
                }, $composer2, 54), $composer2, 24630 | (7168 & ($dirty >> 6)), 4);
                $composer2.endReplaceGroup();
            } else if (Intrinsics.areEqual(dialog, DesktopPlayerDialog.Language.INSTANCE)) {
                $composer2.startReplaceGroup(-1546340510);
                m1500PlayerPanelTN_CM5M("Seleccionar Idioma", "Se conserva el punto donde vas", 0.0f, function0, ComposableLambdaKt.rememberComposableLambda(-598197493, true, (v2, v3, v4) -> {
                    return DesktopPlayerPanel$lambda$1(r6, r7, v2, v3, v4);
                }, $composer2, 54), $composer2, 24630 | (7168 & ($dirty >> 6)), 4);
                $composer2.endReplaceGroup();
            } else if (Intrinsics.areEqual(dialog, DesktopPlayerDialog.Cast.INSTANCE)) {
                $composer2.startReplaceGroup(-1546326521);
                DesktopCastPanel(cast, function0, $composer2, (14 & ($dirty >> 6)) | (112 & ($dirty >> 12)));
                $composer2.endReplaceGroup();
            } else if (Intrinsics.areEqual(dialog, DesktopPlayerDialog.Help.INSTANCE)) {
                $composer2.startReplaceGroup(-1546322622);
                m1500PlayerPanelTN_CM5M("Atajos del reproductor", "Controla la reproducción con el teclado", Dp.constructor-impl(800.0f), function0, ComposableLambdaKt.rememberComposableLambda(-111123767, true, (v1, v2, v3) -> {
                    return DesktopPlayerPanel$lambda$2(r6, v1, v2, v3);
                }, $composer2, 54), $composer2, 25014 | (7168 & ($dirty >> 6)), 0);
                $composer2.endReplaceGroup();
            } else {
                if (!(dialog instanceof DesktopPlayerDialog.Points)) {
                    $composer2.startReplaceGroup(-1546350377);
                    $composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                $composer2.startReplaceGroup(-1546268822);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return DesktopPlayerPanel$lambda$3(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1323698782, startOffset = 3028, endOffset = 3143)
    @Composable
    private static final Unit DesktopPlayerPanel$lambda$0(PlayerUiState $ui, Function1 $onSelectServer, ColumnScope $this$PlayerPanel, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$PlayerPanel, "$this$PlayerPanel");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1323698782, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerPanel.<anonymous> (DesktopPlayerPanels.kt:69)");
            }
            ServerSelectionDialogKt.PlayerServerOptions($ui.getAvailableServers(), $ui.getCurrentServer(), null, false, $onSelectServer, $composer, ResolvedServer.$stable << 3, 12);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -598197493, startOffset = 3341, endOffset = 3596)
    @Composable
    private static final Unit DesktopPlayerPanel$lambda$1(PlayerUiState $ui, Function1 $onSelectLanguage, ColumnScope $this$PlayerPanel, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$PlayerPanel, "$this$PlayerPanel");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-598197493, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerPanel.<anonymous> (DesktopPlayerPanels.kt:76)");
            }
            LanguageSelectionDialogKt.PlayerLanguageOptions($ui.getAvailableLanguages(), $ui.getSelectedLanguage(), $ui.getCachedLanguages(), false, $ui.getDownloadedLanguages(), $onSelectLanguage, $composer, 0, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -111123767, startOffset = 3901, endOffset = 5395)
    @Composable
    private static final Unit DesktopPlayerPanel$lambda$2(Function0 $onDismiss, ColumnScope $this$PlayerPanel, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$PlayerPanel, "$this$PlayerPanel");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$PlayerPanel) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-111123767, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerPanel.<anonymous> (DesktopPlayerPanels.kt:89)");
            }
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(22.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 6);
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
            RowScope $this$DesktopPlayerPanel_u24lambda_u242_u240 = RowScopeInstance.INSTANCE;
            ShortcutColumn("Reproducción", CollectionsKt.listOf(new Pair[]{TuplesKt.to("Espacio", "Reproducir o pausar"), TuplesKt.to("F / F11", "Pantalla completa"), TuplesKt.to("↑ / ↓", "Subir o bajar volumen"), TuplesKt.to("M", "Activar o quitar silencio")}), RowScope.weight$default($this$DesktopPlayerPanel_u24lambda_u242_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer, 54);
            ShortcutColumn("Saltos", CollectionsKt.listOf(new Pair[]{TuplesKt.to("← / →", "Retroceder o adelantar 10 s"), TuplesKt.to("Shift + ←/→", "Retroceder o adelantar 30 s"), TuplesKt.to("O", "Saltar OP/ED (85 s)"), TuplesKt.to("N / P", "Episodio siguiente o anterior")}), RowScope.weight$default($this$DesktopPlayerPanel_u24lambda_u242_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer, 54);
            ShortcutColumn("Paneles", CollectionsKt.listOf(new Pair[]{TuplesKt.to("S", "Seleccionar servidor"), TuplesKt.to("L", "Seleccionar idioma"), TuplesKt.to("C", "Transmitir a TV"), TuplesKt.to("Esc", "Cerrar panel, salir de pantalla completa o volver")}), RowScope.weight$default($this$DesktopPlayerPanel_u24lambda_u242_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer, 54);
            $composer.endNode();
            Modifier modifierAlign = $this$PlayerPanel.align(Modifier.Companion, Alignment.Companion.getEnd());
            ComposableSingletons$DesktopPlayerPanelsKt composableSingletons$DesktopPlayerPanelsKt = ComposableSingletons$DesktopPlayerPanelsKt.INSTANCE;
            ButtonKt.TextButton($onDismiss, modifierAlign, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$DesktopPlayerPanelsKt.f72lambda$1234542228, $composer, 805306368, 508);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x046c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0478  */
    /* JADX WARN: Code duplicated, block: B:105:0x0544  */
    /* JADX WARN: Code duplicated, block: B:108:0x0558  */
    /* JADX WARN: Code duplicated, block: B:109:0x0564  */
    /* JADX WARN: Code duplicated, block: B:112:0x063c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0650  */
    /* JADX WARN: Code duplicated, block: B:116:0x065c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0807  */
    /* JADX WARN: Code duplicated, block: B:122:0x081b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0827  */
    /* JADX WARN: Code duplicated, block: B:127:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:130:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:133:0x08db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:54:0x0113  */
    /* JADX WARN: Code duplicated, block: B:55:0x012a  */
    /* JADX WARN: Code duplicated, block: B:58:0x014b  */
    /* JADX WARN: Code duplicated, block: B:59:0x016d  */
    /* JADX WARN: Code duplicated, block: B:62:0x01de  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:69:0x0290  */
    /* JADX WARN: Code duplicated, block: B:70:0x0294  */
    /* JADX WARN: Code duplicated, block: B:75:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:79:0x031f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0341  */
    /* JADX WARN: Code duplicated, block: B:83:0x035a  */
    /* JADX WARN: Code duplicated, block: B:84:0x035e  */
    /* JADX WARN: Code duplicated, block: B:90:0x037b  */
    /* JADX WARN: Code duplicated, block: B:94:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:95:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:98:0x0458  */
    @FunctionKeyMeta(key = -1755545626, startOffset = 5471, endOffset = 7311)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: PlayerPanel-TN_CM5M, reason: not valid java name */
    private static final void m1500PlayerPanelTN_CM5M(String title, String subtitle, float width, final Function0<Unit> function0, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        FocusRequester close;
        Object objRememberedValue;
        Object obj2;
        Function0 factory$iv$iv$iv;
        Modifier modifier;
        Function0<Unit> function1;
        boolean z2;
        boolean invalid$iv;
        Object obj3;
        Modifier modifierPlayerPanelStyle;
        Unit unit;
        Object it$iv2;
        Object obj4;
        Modifier modifierPointerInput;
        boolean z3;
        boolean z4;
        boolean invalid$iv2;
        Object obj5;
        Modifier modifierSemantics$default;
        Object it$iv3;
        Object obj6;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        int i4;
        int i5;
        Composer $composer2 = $composer.startRestartGroup(-1755545626);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(subtitle) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(width) ? 256 : 128;
            }
            if (($changed & 3072) == 0) {
                int i6 = $dirty;
                if ($composer2.changedInstance(function0)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                $dirty = i6 | i5;
            }
            if (($changed & 24576) == 0) {
                int i7 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                $dirty = i7 | i4;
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
                    width = Dp.constructor-impl(470.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1755545626, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerPanel (DesktopPlayerPanels.kt:134)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new FocusRequester();
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                close = (FocusRequester) obj;
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (Function2) new DesktopPlayerPanelsKt$PlayerPanel$1$1(close, null);
                    close = close;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = objRememberedValue;
                }
                EffectsKt.LaunchedEffect(close, (Function2) obj2, $composer2, 6);
                Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                modifier = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                function1 = function0;
                if (($dirty & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2;
                Object it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerPanelsKt$PlayerPanel$2$1$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            Function0<Unit> function2 = function0;
                            Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v1) -> {
                                return invoke$lambda$0(r4, v1);
                            }, continuation, 7, (Object) null);
                            return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$0(Function0 $onDismiss, Offset it) {
                            $onDismiss.invoke();
                            return Unit.INSTANCE;
                        }
                    };
                    modifier = modifier;
                    function1 = function1;
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv4;
                }
                BoxKt.Box(SuspendingPointerInputFilterKt.pointerInput(modifier, function1, (PointerInputEventHandler) obj3), $composer2, 0);
                modifierPlayerPanelStyle = PlayerPanelStyleKt.playerPanelStyle(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), 0.0f, width, 1, (Object) null), 0.0f, 1, (Object) null));
                unit = Unit.INSTANCE;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerPanelsKt$PlayerPanel$2$2$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, DesktopPlayerPanelsKt$PlayerPanel$2$2$1::invoke$lambda$0, continuation, 7, (Object) null);
                            return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$0(Offset it) {
                            return Unit.INSTANCE;
                        }
                    };
                    modifierPlayerPanelStyle = modifierPlayerPanelStyle;
                    unit = unit;
                    $composer2.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = it$iv2;
                }
                modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierPlayerPanelStyle, unit, (PointerInputEventHandler) obj4);
                z3 = false;
                if (($dirty & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv2 = z4;
                Object it$iv5 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = (v1) -> {
                        return PlayerPanel_TN_CM5M$lambda$2$2$0(r0, v1);
                    };
                    modifierPointerInput = modifierPointerInput;
                    z3 = false;
                    $composer2.updateRememberedValue(value$iv5);
                    obj5 = value$iv5;
                } else {
                    obj5 = it$iv5;
                }
                modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierPointerInput, z3, (Function1) obj5, 1, (Object) null);
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = DesktopPlayerPanelsKt::PlayerPanel_TN_CM5M$lambda$2$3$0;
                    modifierSemantics$default = modifierSemantics$default;
                    $composer2.updateRememberedValue(value$iv6);
                    obj6 = value$iv6;
                } else {
                    obj6 = it$iv3;
                }
                Modifier modifier$iv2 = PaddingKt.padding-3ABfNKs(FocusableKt.focusGroup(FocusPropertiesKt.focusProperties(modifierSemantics$default, (Function1) obj6)), Dp.constructor-impl(24.0f));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(16.0f));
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
                Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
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
                Modifier modifier$iv4 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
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
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(title, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(24), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 0, 262058);
                TextKt.Text-Nvy7gAk(subtitle, (Modifier) null, PlayerPanelStyleKt.getPlayerPanelMuted(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & ($dirty >> 3)), 0, 262122);
                $composer2.endNode();
                KeyCapKt.KeyCap("Esc", null, 11.0f, $composer2, 390, 2);
                Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(Modifier.Companion, close);
                ComposableSingletons$DesktopPlayerPanelsKt composableSingletons$DesktopPlayerPanelsKt = ComposableSingletons$DesktopPlayerPanelsKt.INSTANCE;
                IconButtonKt.IconButton(function0, modifierFocusRequester, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$DesktopPlayerPanelsKt.lambda$395579876, $composer2, 1572864 | (14 & ($dirty >> 9)), 60);
                $composer2.endNode();
                Modifier modifier$iv5 = ScrollKt.verticalScroll$default(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(460.0f), 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                int $changed$iv = 48 | (7168 & ($dirty >> 3));
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv5);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                function3.invoke(ColumnScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv >> 6))));
                $composer2.endNode();
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                float f = width;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return PlayerPanel_TN_CM5M$lambda$3(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if (($changed & 3072) == 0) {
            int i8 = $dirty;
            if ($composer2.changedInstance(function0)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            $dirty = i8 | i5;
        }
        if (($changed & 24576) == 0) {
            int i9 = $dirty;
            if ($composer2.changedInstance(function3)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            $dirty = i9 | i4;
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
                width = Dp.constructor-impl(470.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1755545626, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerPanel (DesktopPlayerPanels.kt:134)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv7 = new FocusRequester();
                $composer2.updateRememberedValue(value$iv7);
                obj = value$iv7;
            } else {
                obj = it$iv;
            }
            close = (FocusRequester) obj;
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv8 = (Function2) new DesktopPlayerPanelsKt$PlayerPanel$1$1(close, null);
                close = close;
                $composer2.updateRememberedValue(value$iv8);
                obj2 = value$iv8;
            } else {
                obj2 = objRememberedValue;
            }
            EffectsKt.LaunchedEffect(close, (Function2) obj2, $composer2, 6);
            Modifier modifier$iv6 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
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
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            modifier = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            function1 = function0;
            if (($dirty & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv = z2;
            Object it$iv6 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv9 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerPanelsKt$PlayerPanel$2$1$1
                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                        Function0<Unit> function2 = function0;
                        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v1) -> {
                            return invoke$lambda$0(r4, v1);
                        }, continuation, 7, (Object) null);
                        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                    }

                    private static final Unit invoke$lambda$0(Function0 $onDismiss, Offset it) {
                        $onDismiss.invoke();
                        return Unit.INSTANCE;
                    }
                };
                modifier = modifier;
                function1 = function1;
                $composer2.updateRememberedValue(value$iv9);
                obj3 = value$iv9;
            } else {
                Object value$iv10 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerPanelsKt$PlayerPanel$2$1$1
                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                        Function0<Unit> function2 = function0;
                        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v1) -> {
                            return invoke$lambda$0(r4, v1);
                        }, continuation, 7, (Object) null);
                        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                    }

                    private static final Unit invoke$lambda$0(Function0 $onDismiss, Offset it) {
                        $onDismiss.invoke();
                        return Unit.INSTANCE;
                    }
                };
                modifier = modifier;
                function1 = function1;
                $composer2.updateRememberedValue(value$iv10);
                obj3 = value$iv10;
            }
            BoxKt.Box(SuspendingPointerInputFilterKt.pointerInput(modifier, function1, (PointerInputEventHandler) obj3), $composer2, 0);
            modifierPlayerPanelStyle = PlayerPanelStyleKt.playerPanelStyle(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), 0.0f, width, 1, (Object) null), 0.0f, 1, (Object) null));
            unit = Unit.INSTANCE;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv11 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerPanelsKt$PlayerPanel$2$2$1
                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, DesktopPlayerPanelsKt$PlayerPanel$2$2$1::invoke$lambda$0, continuation, 7, (Object) null);
                        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                    }

                    private static final Unit invoke$lambda$0(Offset it) {
                        return Unit.INSTANCE;
                    }
                };
                modifierPlayerPanelStyle = modifierPlayerPanelStyle;
                unit = unit;
                $composer2.updateRememberedValue(value$iv11);
                obj4 = value$iv11;
            } else {
                obj4 = it$iv2;
            }
            modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierPlayerPanelStyle, unit, (PointerInputEventHandler) obj4);
            z3 = false;
            if (($dirty & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            invalid$iv2 = z4;
            Object it$iv7 = $composer2.rememberedValue();
            if (!invalid$iv2) {
                Object value$iv12 = (v1) -> {
                    return PlayerPanel_TN_CM5M$lambda$2$2$0(r0, v1);
                };
                modifierPointerInput = modifierPointerInput;
                z3 = false;
                $composer2.updateRememberedValue(value$iv12);
                obj5 = value$iv12;
            } else {
                Object value$iv13 = (v1) -> {
                    return PlayerPanel_TN_CM5M$lambda$2$2$0(r0, v1);
                };
                modifierPointerInput = modifierPointerInput;
                z3 = false;
                $composer2.updateRememberedValue(value$iv13);
                obj5 = value$iv13;
            }
            modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierPointerInput, z3, (Function1) obj5, 1, (Object) null);
            it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv14 = DesktopPlayerPanelsKt::PlayerPanel_TN_CM5M$lambda$2$3$0;
                modifierSemantics$default = modifierSemantics$default;
                $composer2.updateRememberedValue(value$iv14);
                obj6 = value$iv14;
            } else {
                obj6 = it$iv3;
            }
            Modifier modifier$iv7 = PaddingKt.padding-3ABfNKs(FocusableKt.focusGroup(FocusPropertiesKt.focusProperties(modifierSemantics$default, (Function1) obj6)), Dp.constructor-impl(24.0f));
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(16.0f));
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 6);
            int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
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
            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            Modifier modifier$iv8 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer2, 48);
            int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
            Modifier modifier$iv9 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
            Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, 6);
            int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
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
            Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(title, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(24), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 0, 262058);
            TextKt.Text-Nvy7gAk(subtitle, (Modifier) null, PlayerPanelStyleKt.getPlayerPanelMuted(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & ($dirty >> 3)), 0, 262122);
            $composer2.endNode();
            KeyCapKt.KeyCap("Esc", null, 11.0f, $composer2, 390, 2);
            Modifier modifierFocusRequester2 = FocusRequesterModifierKt.focusRequester(Modifier.Companion, close);
            ComposableSingletons$DesktopPlayerPanelsKt composableSingletons$DesktopPlayerPanelsKt2 = ComposableSingletons$DesktopPlayerPanelsKt.INSTANCE;
            IconButtonKt.IconButton(function0, modifierFocusRequester2, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$DesktopPlayerPanelsKt.lambda$395579876, $composer2, 1572864 | (14 & ($dirty >> 9)), 60);
            $composer2.endNode();
            Modifier modifier$iv10 = ScrollKt.verticalScroll$default(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(460.0f), 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            int $changed$iv2 = 48 | (7168 & ($dirty >> 3));
            Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
            int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv5);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
            function3.invoke(ColumnScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv2 >> 6))));
            $composer2.endNode();
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            float f2 = width;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return PlayerPanel_TN_CM5M$lambda$3(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final Unit PlayerPanel_TN_CM5M$lambda$2$2$0(String $title, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setPaneTitle($this$semantics, $title);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerPanel_TN_CM5M$lambda$2$3$0$0(FocusEnterExitScope focusEnterExitScope) {
        Intrinsics.checkNotNullParameter(focusEnterExitScope, "<this>");
        focusEnterExitScope.cancelFocusChange();
        return Unit.INSTANCE;
    }

    private static final Unit PlayerPanel_TN_CM5M$lambda$2$3$0(FocusProperties $this$focusProperties) {
        Intrinsics.checkNotNullParameter($this$focusProperties, "$this$focusProperties");
        $this$focusProperties.setOnExit(DesktopPlayerPanelsKt::PlayerPanel_TN_CM5M$lambda$2$3$0$0);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1634868089, startOffset = 7333, endOffset = 9616)
    @Composable
    private static final void DesktopCastPanel(DesktopCastUi cast, Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1634868089);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(cast) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1634868089, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopCastPanel (DesktopPlayerPanels.kt:172)");
            }
            CastDevicePreference castDevicePreference = CastDevicePreference.INSTANCE;
            CastDevicePreference.Choices choices = CastDevicePreference.choices(cast.getDevices(), cast.getLastDevice());
            List<CastDevice> devices = choices.getDevices();
            CastDevice last = choices.getLastDevice();
            CastDiscoveryState discovery = cast.getDiscovery();
            boolean unavailable = discovery.getChromecastStatus() == ChromecastDiscoveryStatus.UNAVAILABLE;
            String error = cast.getError();
            if (error == null) {
                error = discovery.getDlnaError();
                if (error == null) {
                    if (unavailable) {
                        error = "No se pudo iniciar Chromecast. Pulsa «Buscar de nuevo».";
                    } else {
                        error = null;
                    }
                }
            }
            String error2 = error;
            m1500PlayerPanelTN_CM5M("Transmitir a", discovery.getSearching() ? "Buscando en tu red…" : "Selecciona un dispositivo de tu red", 0.0f, function0, ComposableLambdaKt.rememberComposableLambda(-1320975125, true, (v6, v7, v8) -> {
                return DesktopCastPanel$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
            }, $composer2, 54), $composer2, 24582 | (7168 & ($dirty << 6)), 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return DesktopCastPanel$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1320975125, startOffset = 8021, endOffset = 9614)
    @Composable
    private static final Unit DesktopCastPanel$lambda$0(String $error, CastDevice $last, List $devices, DesktopCastUi $cast, CastDiscoveryState $discovery, boolean $unavailable, ColumnScope $this$PlayerPanel, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$PlayerPanel, "$this$PlayerPanel");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$PlayerPanel) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1320975125, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopCastPanel.<anonymous> (DesktopPlayerPanels.kt:186)");
            }
            if ($error != null) {
                $composer.startReplaceGroup(1853225473);
                TextKt.Text-Nvy7gAk($error, (Modifier) null, PlayerPanelStyleKt.getPlayerPanelGold(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24576, 0, 262122);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1615466711);
                $composer.endReplaceGroup();
            }
            if ($last != null) {
                $composer.startReplaceGroup(1615502361);
                TextKt.Text-Nvy7gAk("Último usado", (Modifier) null, PlayerPanelStyleKt.getPlayerPanelMuted(), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597446, 0, 262058);
                Iterator it = $devices.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        CastDevice it2 = (CastDevice) element$iv;
                        if (Intrinsics.areEqual(it2.getStableId(), $last.getStableId()) && it2.getType() == $last.getType()) {
                            obj = element$iv;
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                CastDevice online = (CastDevice) obj;
                if (online == null) {
                    online = $last;
                }
                CastPanelDevice(online, online != null, $cast, $composer, CastDevice.$stable);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1615777207);
                $composer.endReplaceGroup();
            }
            $composer.startReplaceGroup(1853240342);
            List $this$filterNotTo$iv$iv = $devices;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
                CastDevice it3 = (CastDevice) element$iv$iv;
                if (!(Intrinsics.areEqual(it3.getStableId(), $last != null ? $last.getStableId() : null) && it3.getType() == $last.getType())) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            for (CastDevice castDevice : (List) destination$iv$iv) {
                int i = CastDevice.$stable;
                CastPanelDevice(castDevice, true, $cast, $composer, 48);
            }
            $composer.endReplaceGroup();
            if ($discovery.getSearching()) {
                $composer.startReplaceGroup(1615962835);
                Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 54);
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
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), CastAccent, Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer, 438, 56);
                TextKt.Text-Nvy7gAk($devices.isEmpty() ? "Buscando televisores…" : "Buscando más…", (Modifier) null, PlayerPanelStyleKt.getPlayerPanelMuted(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262138);
                $composer.endNode();
                $composer.endReplaceGroup();
            } else if ($devices.isEmpty()) {
                $composer.startReplaceGroup(1616372128);
                TextKt.Text-Nvy7gAk("No encontramos dispositivos", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1573254, 0, 262074);
                TextKt.Text-Nvy7gAk("Comprueba que la TV esté encendida y conectada a la misma red local.", (Modifier) null, PlayerPanelStyleKt.getPlayerPanelMuted(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24582, 0, 262122);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1616609495);
                $composer.endReplaceGroup();
            }
            Function0<Unit> onRetrySearch = $cast.getOnRetrySearch();
            boolean z = ($discovery.getSearching() && $discovery.getDlnaError() == null && !$unavailable) ? false : true;
            Modifier modifierAlign = $this$PlayerPanel.align(Modifier.Companion, Alignment.Companion.getEnd());
            ComposableSingletons$DesktopPlayerPanelsKt composableSingletons$DesktopPlayerPanelsKt = ComposableSingletons$DesktopPlayerPanelsKt.INSTANCE;
            ButtonKt.TextButton(onRetrySearch, modifierAlign, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$DesktopPlayerPanelsKt.f73lambda$1335455282, $composer, 805306368, 504);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 654706242, startOffset = 9638, endOffset = 10723)
    @Composable
    private static final void CastPanelDevice(CastDevice device, boolean online, DesktopCastUi cast, Composer $composer, int $changed) {
        String strJoinToString$default;
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(654706242);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(device) : $composer2.changedInstance(device) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(online) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(cast) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(654706242, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CastPanelDevice (DesktopPlayerPanels.kt:215)");
            }
            boolean z = device.getType() == CastDevice.DeviceType.CHROMECAST;
            boolean chromecast = z;
            String protocol = z ? "Chromecast" : "DLNA";
            if (online) {
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{protocol, device.getModel(), device.getAddress()}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            } else if (chromecast && cast.getDiscovery().getChromecastStatus() == ChromecastDiscoveryStatus.INITIALIZING) {
                strJoinToString$default = "Preparando Chromecast…";
            } else if (chromecast && cast.getDiscovery().getChromecastStatus() == ChromecastDiscoveryStatus.UNAVAILABLE) {
                strJoinToString$default = "Chromecast no disponible";
            } else {
                strJoinToString$default = cast.getDiscovery().getSearching() ? "Buscando " + protocol + "…" : protocol + " no encontrado en esta búsqueda";
            }
            String detail = strJoinToString$default;
            ImageVector icon = chromecast ? CastKt.getCast(Icons.Rounded.INSTANCE) : TvKt.getTv(Icons.Rounded.INSTANCE);
            long j = CastAccent;
            Modifier modifier = null;
            Boolean bool = null;
            boolean z2 = online;
            boolean invalid$iv = (($dirty & 896) == 256) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(device)));
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object it$iv2 = () -> {
                    return CastPanelDevice$lambda$0$0(r0, r1);
                };
                j = j;
                modifier = null;
                bool = null;
                z2 = z2;
                $composer2.updateRememberedValue(it$iv2);
                obj = it$iv2;
            } else {
                obj = it$iv;
            }
            PlayerPanelStyleKt.m1514PlayerPanelRowZPw9REg(j, modifier, bool, z2, (Function0) obj, ComposableLambdaKt.rememberComposableLambda(750554611, true, (v4, v5, v6) -> {
                return CastPanelDevice$lambda$1(r7, r8, r9, r10, v4, v5, v6);
            }, $composer2, 54), $composer2, 196614 | (7168 & ($dirty << 6)), 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return CastPanelDevice$lambda$2(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final Unit CastPanelDevice$lambda$0$0(DesktopCastUi $cast, CastDevice $device) {
        $cast.getOnSelectDevice().invoke($device);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -987314259, startOffset = 10544, endOffset = 10586)
    @Composable
    private static final Unit CastPanelDevice$lambda$1$0(ImageVector $icon, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-987314259, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CastPanelDevice.<anonymous>.<anonymous> (DesktopPlayerPanels.kt:227)");
            }
            IconKt.Icon-ww6aTOc($icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(21.0f)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 750554611, startOffset = 10512, endOffset = 10721)
    @Composable
    private static final Unit CastPanelDevice$lambda$1(CastDevice $device, String $detail, boolean $online, ImageVector $icon, RowScope $this$PlayerPanelRow, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$PlayerPanelRow, "$this$PlayerPanelRow");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$PlayerPanelRow) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(750554611, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CastPanelDevice.<anonymous> (DesktopPlayerPanels.kt:227)");
            }
            PlayerPanelStyleKt.m1515PanelTileIv8Zu3U(CastAccent, ComposableLambdaKt.rememberComposableLambda(-987314259, true, (v1, v2) -> {
                return CastPanelDevice$lambda$1$0(r3, v1, v2);
            }, $composer, 54), $composer, 54);
            PlayerPanelStyleKt.PanelRowText($device.getName(), $detail, RowScope.weight$default($this$PlayerPanelRow, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer, 0, 0);
            if ($online) {
                $composer.startReplaceGroup(172874703);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-271519425);
                PlayerPanelStyleKt.m1516PanelBadgeRPmYEkk("No disponible", PlayerPanelStyleKt.getPlayerPanelGold(), $composer, 6);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -625330871, startOffset = 10745, endOffset = 11305)
    @Composable
    private static final void ShortcutColumn(String title, List<Pair<String, String>> list, Modifier modifier, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-625330871);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(modifier) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-625330871, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ShortcutColumn (DesktopPlayerPanels.kt:234)");
            }
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            int $changed$iv = 48 | (14 & ($dirty >> 6));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            String upperCase = title.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            TextKt.Text-Nvy7gAk(upperCase, (Modifier) null, PlayerPanelStyleKt.getPlayerPanelMuted(), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.2d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102260736, 0, 261802);
            $composer2.startReplaceGroup(-1608883458);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                String keys = (String) pair.component1();
                String action = (String) pair.component2();
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(5.0f));
                Modifier modifier$iv = Modifier.Companion;
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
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
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                KeyCapKt.KeyCap(keys, null, 13.0f, $composer2, 384, 2);
                TextKt.Text-Nvy7gAk(action, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
                $composer2.endNode();
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return ShortcutColumn$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }
}
