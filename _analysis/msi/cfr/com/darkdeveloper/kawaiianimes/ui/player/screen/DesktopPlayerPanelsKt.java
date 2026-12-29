/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.FocusableKt
 *  androidx.compose.foundation.ScrollKt
 *  androidx.compose.foundation.ScrollState
 *  androidx.compose.foundation.gestures.TapGestureDetectorKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.CastKt
 *  androidx.compose.material.icons.rounded.TvKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.focus.FocusEnterExitScope
 *  androidx.compose.ui.focus.FocusProperties
 *  androidx.compose.ui.focus.FocusPropertiesKt
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.focus.FocusRequesterModifierKt
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.input.pointer.PointerInputEventHandler
 *  androidx.compose.ui.input.pointer.PointerInputScope
 *  androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.semantics.SemanticsModifierKt
 *  androidx.compose.ui.semantics.SemanticsPropertiesKt
 *  androidx.compose.ui.semantics.SemanticsPropertyReceiver
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CastKt;
import androidx.compose.material.icons.rounded.TvKt;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevice;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevicePreference;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDiscoveryState;
import com.darkdeveloper.kawaiianimes.domain.cast.ChromecastDiscoveryStatus;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$DesktopPlayerPanelsKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopCastUi;
import com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerDialog;
import com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerPanelsKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialogKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerPanelStyleKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.ServerSelectionDialogKt;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerUiState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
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
import kotlinx.coroutines.CoroutineScope;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000~\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001am\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0001b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0002\u0010\u0012\u001ag\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00040\f\u00a2\u0006\u0002\b\u0013\u00a2\u0006\u0002\b\u001eH\u0003b\u0002\b\u0013b\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u00a2\u0006\u0004\b\u001f\u0010 \u001a5\u0010$\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0003b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0002\u0010%\u001a7\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010\t\u001a\u00020\nH\u0003b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0002\u0010+\u001aI\u0010,\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000f2\u0018\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0/0.2\u0006\u00100\u001a\u000201H\u0003b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0002\u00102\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u00a8\u00063"}, d2={"CastAccent", "Landroidx/compose/ui/graphics/Color;", "J", "DesktopPlayerPanel", "", "dialog", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;", "ui", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;", "cast", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;", "onSelectServer", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "onSelectLanguage", "", "onDismiss", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PlayerPanel", "title", "subtitle", "width", "Landroidx/compose/ui/unit/Dp;", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "PlayerPanel-TN_CM5M", "(Ljava/lang/String;Ljava/lang/String;FLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "DesktopCastPanel", "(Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CastPanelDevice", "device", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "online", "", "(Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;ZLcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;Landroidx/compose/runtime/Composer;I)V", "ShortcutColumn", "shortcuts", "", "Lkotlin/Pair;", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nDesktopPlayerPanels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopPlayerPanels.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerPanelsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,246:1\n142#2:247\n142#2:248\n142#2:298\n142#2:317\n142#2:318\n142#2:382\n142#2:422\n142#2:423\n142#2:473\n142#2:506\n142#2:549\n142#2:592\n142#2:621\n142#2:626\n1047#3,6:249\n1047#3,6:255\n1047#3,6:292\n1047#3,6:299\n1047#3,6:305\n1047#3,6:311\n1047#3,6:467\n70#4:261\n68#4,8:262\n77#4:466\n81#5,6:270\n88#5,6:285\n81#5,6:328\n88#5,6:343\n81#5,6:360\n88#5,6:375\n81#5,6:392\n88#5,6:407\n96#5:416\n96#5:420\n81#5,6:433\n88#5,6:448\n96#5:457\n96#5:461\n96#5:465\n81#5,6:483\n88#5,6:498\n81#5,6:518\n88#5,6:533\n96#5:542\n96#5:547\n81#5,6:559\n88#5,6:574\n96#5:583\n81#5,6:599\n88#5,6:614\n96#5:624\n402#6,9:276\n411#6:291\n402#6,9:334\n411#6:349\n402#6,9:366\n411#6:381\n402#6,9:398\n411#6,3:413\n412#6,2:418\n402#6,9:439\n411#6,3:454\n412#6,2:459\n412#6,2:463\n402#6,9:489\n411#6:504\n402#6,9:524\n411#6,3:539\n412#6,2:545\n402#6,9:565\n411#6,3:580\n402#6,9:605\n411#6:620\n412#6,2:622\n87#7:319\n85#7,8:320\n87#7:383\n85#7,8:384\n94#7:417\n87#7:424\n85#7,8:425\n94#7:458\n94#7:462\n87#7:474\n85#7,8:475\n87#7:507\n83#7,10:508\n94#7:543\n94#7:548\n99#8:350\n96#8,9:351\n106#8:421\n99#8:550\n97#8,8:551\n106#8:584\n99#8,6:593\n106#8:625\n2199#9:505\n2200#9:544\n296#9,2:585\n832#9:587\n862#9,2:588\n2199#9,2:590\n*S KotlinDebug\n*F\n+ 1 DesktopPlayerPanels.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerPanelsKt\n*L\n87#1:247\n132#1:248\n144#1:298\n150#1:317\n151#1:318\n154#1:382\n164#1:422\n165#1:423\n236#1:473\n239#1:506\n90#1:549\n196#1:592\n197#1:621\n228#1:626\n136#1:249,6\n137#1:255,6\n141#1:292,6\n146#1:299,6\n147#1:305,6\n148#1:311,6\n227#1:467,6\n138#1:261\n138#1:262,8\n138#1:466\n138#1:270,6\n138#1:285,6\n143#1:328,6\n143#1:343,6\n153#1:360,6\n153#1:375,6\n154#1:392,6\n154#1:407,6\n154#1:416\n153#1:420\n163#1:433,6\n163#1:448,6\n163#1:457\n143#1:461\n138#1:465\n236#1:483,6\n236#1:498,6\n239#1:518,6\n239#1:533,6\n239#1:542\n236#1:547\n90#1:559,6\n90#1:574,6\n90#1:583\n196#1:599,6\n196#1:614,6\n196#1:624\n138#1:276,9\n138#1:291\n143#1:334,9\n143#1:349\n153#1:366,9\n153#1:381\n154#1:398,9\n154#1:413,3\n153#1:418,2\n163#1:439,9\n163#1:454,3\n143#1:459,2\n138#1:463,2\n236#1:489,9\n236#1:504\n239#1:524,9\n239#1:539,3\n236#1:545,2\n90#1:565,9\n90#1:580,3\n196#1:605,9\n196#1:620\n196#1:622,2\n143#1:319\n143#1:320,8\n154#1:383\n154#1:384,8\n154#1:417\n163#1:424\n163#1:425,8\n163#1:458\n143#1:462\n236#1:474\n236#1:475,8\n239#1:507\n239#1:508,10\n239#1:543\n236#1:548\n153#1:350\n153#1:351,9\n153#1:421\n90#1:550\n90#1:551,8\n90#1:584\n196#1:593,6\n196#1:625\n238#1:505\n238#1:544\n190#1:585,2\n193#1:587\n193#1:588,2\n194#1:590,2\n*E\n"})
public final class DesktopPlayerPanelsKt {
    private static final long CastAccent = ColorKt.Color((long)4290358783L);

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1616266182, startOffset=2580, endOffset=5449)
    public static final void DesktopPlayerPanel(DesktopPlayerDialog dialog, PlayerUiState ui, DesktopCastUi cast, Function1<? super ResolvedServer, Unit> onSelectServer, Function1<? super String, Unit> onSelectLanguage, Function0<Unit> onDismiss, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)dialog, (String)"dialog");
        Intrinsics.checkNotNullParameter((Object)ui, (String)"ui");
        Intrinsics.checkNotNullParameter((Object)cast, (String)"cast");
        Intrinsics.checkNotNullParameter(onSelectServer, (String)"onSelectServer");
        Intrinsics.checkNotNullParameter(onSelectLanguage, (String)"onSelectLanguage");
        Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
        $composer = $composer.startRestartGroup(1616266182);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)dialog) : $composer.changedInstance((Object)dialog)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)ui) : $composer.changedInstance((Object)ui)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed((Object)cast) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onSelectServer) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onSelectLanguage) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            DesktopPlayerDialog desktopPlayerDialog;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1616266182, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerPanel (DesktopPlayerPanels.kt:62)");
            }
            if (Intrinsics.areEqual((Object)(desktopPlayerDialog = dialog), (Object)DesktopPlayerDialog.Server.INSTANCE)) {
                $composer.startReplaceGroup(-1546351007);
                DesktopPlayerPanelsKt.PlayerPanel-TN_CM5M("Seleccionar Servidor", "Elige de d\u00f3nde se reproduce el episodio", 0.0f, onDismiss, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1323698782, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopPlayerPanelsKt.DesktopPlayerPanel$lambda$0(ui, onSelectServer, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 0x6036 | 0x1C00 & $dirty >> 6, 4);
                $composer.endReplaceGroup();
            } else if (Intrinsics.areEqual((Object)desktopPlayerDialog, (Object)DesktopPlayerDialog.Language.INSTANCE)) {
                $composer.startReplaceGroup(-1546340510);
                DesktopPlayerPanelsKt.PlayerPanel-TN_CM5M("Seleccionar Idioma", "Se conserva el punto donde vas", 0.0f, onDismiss, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-598197493, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopPlayerPanelsKt.DesktopPlayerPanel$lambda$1(ui, onSelectLanguage, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 0x6036 | 0x1C00 & $dirty >> 6, 4);
                $composer.endReplaceGroup();
            } else if (Intrinsics.areEqual((Object)desktopPlayerDialog, (Object)DesktopPlayerDialog.Cast.INSTANCE)) {
                $composer.startReplaceGroup(-1546326521);
                DesktopPlayerPanelsKt.DesktopCastPanel(cast, onDismiss, $composer, 0xE & $dirty >> 6 | 0x70 & $dirty >> 12);
                $composer.endReplaceGroup();
            } else if (Intrinsics.areEqual((Object)desktopPlayerDialog, (Object)DesktopPlayerDialog.Help.INSTANCE)) {
                $composer.startReplaceGroup(-1546322622);
                DesktopPlayerPanelsKt.PlayerPanel-TN_CM5M("Atajos del reproductor", "Controla la reproducci\u00f3n con el teclado", Dp.constructor-impl((float)800.0f), onDismiss, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-111123767, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopPlayerPanelsKt.DesktopPlayerPanel$lambda$2(onDismiss, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 0x61B6 | 0x1C00 & $dirty >> 6, 0);
                $composer.endReplaceGroup();
            } else if (desktopPlayerDialog instanceof DesktopPlayerDialog.Points) {
                $composer.startReplaceGroup(-1546268822);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1546350377);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            DesktopPlayerDialog desktopPlayerDialog;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopPlayerPanelsKt.DesktopPlayerPanel$lambda$3(desktopPlayerDialog, (PlayerUiState)var1_1, (DesktopCastUi)var2_2, (Function1)var3_3, onSelectLanguage, onDismiss, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=-1755545626, startOffset=5471, endOffset=7311)
    private static final void PlayerPanel-TN_CM5M(String title, String subtitle, float width, Function0<Unit> onDismiss, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed, int n) {
        int $dirty;
        block43: {
            int n2;
            int n3;
            block42: {
                block41: {
                    $composer = $composer.startRestartGroup(-1755545626);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)title) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed((Object)subtitle) ? 32 : 16;
                    }
                    if ((n & 4) == 0) break block41;
                    n3 = $dirty;
                    n2 = 384;
                    break block42;
                }
                if (($changed & 0x180) != 0) break block43;
                n3 = $dirty;
                n2 = $composer.changed(width) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(content) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            void verticalArrangement$iv;
            void $composer2;
            void $composer$iv;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            void verticalArrangement$iv2;
            Modifier $composer3;
            RowScope measurePolicy$iv$iv2;
            void factory$iv$iv$iv;
            void modifier$iv$iv2;
            void verticalAlignment$iv;
            void $composer4;
            void modifier$iv$iv3;
            MeasurePolicy verticalArrangement$iv3;
            Object object;
            PointerInputEventHandler pointerInputEventHandler;
            Object object2;
            PointerInputEventHandler pointerInputEventHandler2;
            PointerInputEventHandler value$iv;
            void $composer5;
            void measurePolicy$iv$iv3;
            void modifier$iv$iv4;
            MeasurePolicy contentAlignment$iv;
            MeasurePolicy measurePolicy$iv;
            Function2 function2;
            Function2 value$iv2;
            FocusRequester close2;
            Object object3;
            Composer $this$cache$iv;
            Object it$iv;
            if ((n & 4) != 0) {
                width = Dp.constructor-impl((float)470.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1755545626, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerPanel (DesktopPlayerPanels.kt:134)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                FocusRequester value$iv3 = new FocusRequester();
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                object3 = value$iv3;
            } else {
                object3 = it$iv;
            }
            it$iv = (FocusRequester)object3;
            FocusRequester focusRequester = close2 = it$iv;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                FocusRequester focusRequester2;
                focusRequester = focusRequester2 = focusRequester;
                value$iv2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(close2, null){
                    private int label;
                    private /* synthetic */ FocusRequester $close;
                    {
                        void var2_2;
                        void var1_1;
                        this.$close = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)this.$close, (int)0, (int)1, null);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                function2 = value$iv2;
            } else {
                function2 = value$iv2;
            }
            value$iv2 = function2;
            EffectsKt.LaunchedEffect((Object)focusRequester, (Function2)value$iv2, (Composer)$composer, (int)6);
            value$iv2 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            $this$cache$iv = Alignment.Companion.getCenter();
            Composer $composer$iv2 = $composer;
            contentAlignment$iv = measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv4);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv2;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            Object object4 = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Function0<Unit> function02 = onDismiss;
            measurePolicy$iv$iv3 = $composer5;
            boolean invalid$iv2 = ($dirty & 0x1C00) == 2048;
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Function0<Unit> invalid$iv2 = function02;
                it$iv2 = object4;
                $this$Layout_u24lambda_u240$iv$iv = new PointerInputEventHandler(onDismiss){
                    private /* synthetic */ Function0<Unit> $onDismiss;
                    {
                        void var1_1;
                        this.$onDismiss = var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
                        void var2_2;
                        Object object = TapGestureDetectorKt.detectTapGestures$default((PointerInputScope)$this$invoke, null, null, null, arg_0 -> PlayerPanel.2.1.1.invoke$lambda$0(this.$onDismiss, arg_0), (Continuation)var2_2, (int)7, null);
                        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return object;
                        }
                        return Unit.INSTANCE;
                    }

                    private static final Unit invoke$lambda$0(Function0 $onDismiss, Offset it) {
                        $onDismiss.invoke();
                        return Unit.INSTANCE;
                    }
                };
                object4 = it$iv2;
                function02 = invalid$iv2;
                value$iv = $this$Layout_u24lambda_u240$iv$iv;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                pointerInputEventHandler2 = value$iv;
            } else {
                pointerInputEventHandler2 = value$iv;
            }
            value$iv = pointerInputEventHandler2;
            BoxKt.Box((Modifier)SuspendingPointerInputFilterKt.pointerInput((Modifier)object4, function02, (PointerInputEventHandler)value$iv), (Composer)$composer5, (int)0);
            Object object5 = PlayerPanelStyleKt.playerPanelStyle(SizeKt.fillMaxWidth$default((Modifier)SizeKt.widthIn-VpY3zN4$default((Modifier)PaddingKt.padding-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f)), (float)0.0f, (float)width, (int)1, null), (float)0.0f, (int)1, null));
            Unit unit = Unit.INSTANCE;
            $this$cache$iv = $composer5;
            it$iv2 = $this$cache$iv.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Unit invalid$iv2 = unit;
                it$iv2 = object5;
                $this$Layout_u24lambda_u240$iv$iv = PlayerPanel.2.2.1.INSTANCE;
                object5 = it$iv2;
                unit = invalid$iv2;
                Composer value$iv4 = $this$Layout_u24lambda_u240$iv$iv;
                $this$cache$iv.updateRememberedValue((Object)value$iv4);
                object2 = value$iv4;
            } else {
                object2 = it$iv2;
            }
            it$iv2 = (PointerInputEventHandler)object2;
            Object object6 = SuspendingPointerInputFilterKt.pointerInput((Modifier)object5, (Object)unit, (PointerInputEventHandler)it$iv2);
            boolean bl = false;
            $this$cache$iv = $composer5;
            boolean invalid$iv3 = ($dirty & 0xE) == 4;
            it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                it$iv2 = object6;
                $this$Layout_u24lambda_u240$iv$iv = arg_0 -> DesktopPlayerPanelsKt.PlayerPanel_TN_CM5M$lambda$2$2$0(title, arg_0);
                object6 = it$iv2;
                bl = false;
                value$iv = $this$Layout_u24lambda_u240$iv$iv;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                pointerInputEventHandler = value$iv;
            } else {
                pointerInputEventHandler = value$iv;
            }
            value$iv = (Function1)pointerInputEventHandler;
            Object object7 = SemanticsModifierKt.semantics$default((Modifier)object6, (boolean)bl, (Function1)value$iv, (int)1, null);
            $this$cache$iv = $composer5;
            it$iv2 = $this$cache$iv.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                it$iv2 = object7;
                object7 = it$iv2;
                Function1 value$iv5 = DesktopPlayerPanelsKt::PlayerPanel_TN_CM5M$lambda$2$3$0;
                $this$cache$iv.updateRememberedValue((Object)value$iv5);
                object = value$iv5;
            } else {
                object = it$iv2;
            }
            it$iv2 = (Function1)object;
            it$iv2 = PaddingKt.padding-3ABfNKs((Modifier)FocusableKt.focusGroup((Modifier)FocusPropertiesKt.focusProperties((Modifier)object7, (Function1)it$iv2)), (float)Dp.constructor-impl((float)24.0f));
            $this$cache$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)16.0f));
            $composer$iv3 = $composer5;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            verticalArrangement$iv3 = measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv3, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)6);
            Composer $composer$iv$iv2 = $composer$iv3;
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv3);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv3;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv3);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv4 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            Modifier compositeKeyHash$iv$iv2 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            materialized$iv$iv2 = Alignment.Companion.getCenterVertically();
            void $composer$iv5 = $composer4;
            $this$Layout_u24lambda_u240$iv$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)$this$Layout_u24lambda_u240$iv$iv2, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv5, (int)48);
            void $composer$iv$iv3 = $composer$iv5;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv2);
            Function0 function04 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv6 = $composer$iv$iv$iv3;
            measurePolicy$iv$iv2 = (RowScope)RowScopeInstance.INSTANCE;
            Modifier modifier = RowScope.weight$default((RowScope)measurePolicy$iv$iv2, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4.0f));
            void $composer$iv7 = $composer3;
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv7, (int)6);
            void var69_36 = modifier$iv;
            MeasurePolicy measurePolicy = measurePolicy$iv3;
            void $composer$iv$iv4 = $composer$iv7;
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
            CompositionLocalMap localMap$iv$iv4 = $composer$iv$iv4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv);
            Function0 function05 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv4 = $composer$iv$iv4;
            if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv4.startReusableNode();
            if ($composer$iv$iv$iv4.getInserting()) {
                void factory$iv$iv$iv4;
                $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv4);
            } else {
                $composer$iv$iv$iv4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv4, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var79_46 = $composer$iv = $composer$iv$iv$iv4;
            ColumnScope cfr_ignored_2 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)title, null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)24), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)0, (int)262058);
            TextKt.Text-Nvy7gAk((String)subtitle, null, (long)PlayerPanelStyleKt.getPlayerPanelMuted(), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x6000 | 0xE & $dirty >> 3), (int)0, (int)262122);
            $composer$iv$iv$iv4.endNode();
            KeyCapKt.KeyCap("Esc", null, 11.0f, (Composer)$composer3, 390, 2);
            IconButtonKt.IconButton(onDismiss, (Modifier)FocusRequesterModifierKt.focusRequester((Modifier)((Modifier)Modifier.Companion), (FocusRequester)close2), (boolean)false, null, null, null, ComposableSingletons$DesktopPlayerPanelsKt.INSTANCE.getLambda$395579876$KawaiiAnimesKMP_composeApp(), (Composer)$composer3, (int)(0x180000 | 0xE & $dirty >> 9), (int)60);
            $composer$iv$iv$iv3.endNode();
            $composer3 = ScrollKt.verticalScroll$default((Modifier)SizeKt.heightIn-VpY3zN4$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)0.0f, (float)Dp.constructor-impl((float)460.0f), (int)1, null), (ScrollState)ScrollKt.rememberScrollState((int)0, (Composer)$composer4, (int)0, (int)1), (boolean)false, null, (boolean)false, (int)14, null);
            Arrangement.Vertical compositeKeyHash$iv$iv32 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            $composer$iv$iv$iv3 = $composer4;
            int $changed$iv = 0x30 | 0x1C00 & $dirty >> 3;
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
            measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv3, (Composer)$composer$iv5, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
            $composer$iv$iv3 = $composer$iv5;
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv2);
            $this$Layout_u24lambda_u240$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv5, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv6 = $composer$iv$iv$iv3;
            content.invoke((Object)ColumnScopeInstance.INSTANCE, (Object)$composer$iv6, (Object)(6 | 0x70 & $changed$iv >> 6));
            $composer$iv$iv$iv3.endNode();
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopPlayerPanelsKt.PlayerPanel_TN_CM5M$lambda$3(string2, (String)var1_1, (float)var2_2, (Function0)var3_3, content, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1634868089, startOffset=7333, endOffset=9616)
    private static final void DesktopCastPanel(DesktopCastUi cast, Function0<Unit> onDismiss, Composer $composer, int $changed) {
        void var2_2;
        $composer = $composer.startRestartGroup(-1634868089);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)cast) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1634868089, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopCastPanel (DesktopPlayerPanels.kt:172)");
            }
            CastDevicePreference.Choices choices = CastDevicePreference.choices(cast.getDevices(), cast.getLastDevice());
            List<CastDevice> devices = choices.getDevices();
            CastDevice last = choices.getLastDevice();
            CastDiscoveryState discovery = cast.getDiscovery();
            boolean unavailable = discovery.getChromecastStatus() == ChromecastDiscoveryStatus.UNAVAILABLE;
            String string2 = cast.getError();
            if (string2 == null && (string2 = discovery.getDlnaError()) == null) {
                string2 = unavailable ? "No se pudo iniciar Chromecast. Pulsa \u00abBuscar de nuevo\u00bb." : null;
            }
            String error = string2;
            DesktopPlayerPanelsKt.PlayerPanel-TN_CM5M("Transmitir a", discovery.getSearching() ? "Buscando en tu red\u2026" : "Selecciona un dispositivo de tu red", 0.0f, onDismiss, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1320975125, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopPlayerPanelsKt.DesktopCastPanel$lambda$0(error, last, devices, cast, discovery, unavailable, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 0x6006 | 0x1C00 & $dirty << 6, 4);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var1_1;
            DesktopCastUi desktopCastUi;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopPlayerPanelsKt.DesktopCastPanel$lambda$1(desktopCastUi, (Function0)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=654706242, startOffset=9638, endOffset=10723)
    private static final void CastPanelDevice(CastDevice device, boolean online, DesktopCastUi cast, Composer $composer, int $changed) {
        void var3_3;
        $composer = $composer.startRestartGroup(654706242);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)device) : $composer.changedInstance((Object)device)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(online) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed((Object)cast) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            Object object2;
            String protocol;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)654706242, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CastPanelDevice (DesktopPlayerPanels.kt:215)");
            }
            boolean chromecast22 = device.getType() == CastDevice.DeviceType.CHROMECAST;
            String string2 = protocol = chromecast22 ? "Chromecast" : "DLNA";
            if (online) {
                Object[] objectArray = new String[3];
                Object[] objectArray2 = objectArray;
                objectArray[0] = protocol;
                objectArray2[1] = device.getModel();
                objectArray2[2] = device.getAddress();
                object2 = CollectionsKt.joinToString$default((Iterable)CollectionsKt.listOfNotNull((Object[])objectArray2), (CharSequence)" \u00b7 ", null, null, (int)0, null, null, (int)62, null);
            } else {
                object2 = chromecast22 && cast.getDiscovery().getChromecastStatus() == ChromecastDiscoveryStatus.INITIALIZING ? "Preparando Chromecast\u2026" : (chromecast22 && cast.getDiscovery().getChromecastStatus() == ChromecastDiscoveryStatus.UNAVAILABLE ? "Chromecast no disponible" : (cast.getDiscovery().getSearching() ? "Buscando " + protocol + "\u2026" : protocol + " no encontrado en esta b\u00fasqueda"));
            }
            String detail = object2;
            ImageVector icon = chromecast22 ? CastKt.getCast((Icons.Rounded)Icons.Rounded.INSTANCE) : TvKt.getTv((Icons.Rounded)Icons.Rounded.INSTANCE);
            long l = CastAccent;
            Modifier modifier = null;
            Boolean bl = null;
            boolean bl2 = online;
            Composer chromecast22 = $composer;
            boolean invalid$iv = ($dirty & 0x380) == 256 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)device));
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                invalid$iv = bl2;
                long l2 = l;
                it$iv = () -> DesktopPlayerPanelsKt.CastPanelDevice$lambda$0$0(cast, device);
                l = l2;
                modifier = null;
                bl = null;
                bl2 = invalid$iv;
                Object value$iv = it$iv;
                $this$cache$iv.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function0 function0 = (Function0)object;
            PlayerPanelStyleKt.PlayerPanelRow-ZPw9REg(l, modifier, bl, bl2, (Function0<Unit>)function0, (Function3<? super RowScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)750554611, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopPlayerPanelsKt.CastPanelDevice$lambda$1(device, detail, online, icon, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 0x30006 | 0x1C00 & $dirty << 6, 6);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            CastDevice castDevice;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopPlayerPanelsKt.CastPanelDevice$lambda$2(castDevice, (boolean)var1_1, (DesktopCastUi)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-625330871, startOffset=10745, endOffset=11305)
    private static final void ShortcutColumn(String title, List<Pair<String, String>> shortcuts, Modifier modifier, Composer $composer, int $changed) {
        void var3_3;
        $composer = $composer.startRestartGroup(-625330871);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)title) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed(shortcuts) : $composer.changedInstance(shortcuts)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed((Object)modifier) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-625330871, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.ShortcutColumn (DesktopPlayerPanels.kt:234)");
            }
            Object object = modifier;
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            Composer composer = $composer;
            int $changed$iv = 0x30 | 0xE & $dirty >> 6;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            String string2 = title.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toUpperCase(...)");
            TextKt.Text-Nvy7gAk((String)string2, null, (long)PlayerPanelStyleKt.getPlayerPanelMuted(), null, (long)TextUnitKt.getSp((int)12), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)TextUnitKt.getSp((double)1.2), null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)102260736, (int)0, (int)261802);
            $composer2.startReplaceGroup(-1608883458);
            object = shortcuts;
            object = object.iterator();
            while (object.hasNext()) {
                void $composer3;
                void measurePolicy$iv$iv2;
                void modifier$iv$iv2;
                void verticalArrangement$iv2;
                Object compositeKeyHash$iv$iv2 = object.next();
                compositeKeyHash$iv$iv2 = (Pair)compositeKeyHash$iv$iv2;
                String keys = (String)compositeKeyHash$iv$iv2.component1();
                String action = (String)compositeKeyHash$iv$iv2.component2();
                $this$Layout_u24lambda_u240$iv$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)5.0f));
                void $composer$iv3 = $composer2;
                Modifier modifier$iv = (Modifier)Modifier.Companion;
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv3, (int)6);
                horizontalAlignment$iv2 = modifier$iv;
                void $composer$iv$iv2 = $composer$iv3;
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv2 = $composer$iv$iv2;
                if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv2.startReusableNode();
                if ($composer$iv$iv$iv2.getInserting()) {
                    void factory$iv$iv$iv;
                    $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv4 = $composer$iv$iv$iv2;
                ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                KeyCapKt.KeyCap(keys, null, 13.0f, (Composer)$composer3, 384, 2);
                TextKt.Text-Nvy7gAk((String)action, null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)24960, (int)0, (int)262122);
                $composer$iv$iv$iv2.endNode();
            }
            $composer2.endReplaceGroup();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            String string3;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopPlayerPanelsKt.ShortcutColumn$lambda$1(string3, (List)var1_1, (Modifier)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1323698782, startOffset=3028, endOffset=3143)
    private static final Unit DesktopPlayerPanel$lambda$0(PlayerUiState $ui, Function1 $onSelectServer, ColumnScope $this$PlayerPanel, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$PlayerPanel, (String)"$this$PlayerPanel");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var1_1;
            PlayerUiState playerUiState;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1323698782, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerPanel.<anonymous> (DesktopPlayerPanels.kt:69)");
            }
            ServerSelectionDialogKt.PlayerServerOptions($ui.getAvailableServers(), playerUiState.getCurrentServer(), null, false, (Function1<? super ResolvedServer, Unit>)var1_1, $composer, ResolvedServer.$stable << 3, 12);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var3_3;
            var3_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-598197493, startOffset=3341, endOffset=3596)
    private static final Unit DesktopPlayerPanel$lambda$1(PlayerUiState $ui, Function1 $onSelectLanguage, ColumnScope $this$PlayerPanel, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$PlayerPanel, (String)"$this$PlayerPanel");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var1_1;
            PlayerUiState playerUiState;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-598197493, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerPanel.<anonymous> (DesktopPlayerPanels.kt:76)");
            }
            LanguageSelectionDialogKt.PlayerLanguageOptions($ui.getAvailableLanguages(), $ui.getSelectedLanguage(), $ui.getCachedLanguages(), false, playerUiState.getDownloadedLanguages(), (Function1<? super String, Unit>)var1_1, $composer, 0, 8);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var3_3;
            var3_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-111123767, startOffset=3901, endOffset=5395)
    private static final Unit DesktopPlayerPanel$lambda$2(Function0 $onDismiss, ColumnScope $this$PlayerPanel, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$PlayerPanel, (String)"$this$PlayerPanel");
        int $dirty2 = $changed2;
        if (($changed2 & 6) == 0) {
            $dirty2 |= $composer.changed((Object)$this$PlayerPanel) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x13) != 18, $dirty2 & 1)) {
            void var1_1;
            Function0 function0;
            void var3_4;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-111123767, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlayerPanel.<anonymous> (DesktopPlayerPanels.kt:89)");
            }
            Modifier $changed2 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Arrangement.Horizontal $dirty2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)22.0f));
            Composer $composer$iv = $composer;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)6);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope $this$DesktopPlayerPanel_u24lambda_u242_u240 = (RowScope)RowScopeInstance.INSTANCE;
            Object[] objectArray = new Pair[4];
            Object[] objectArray2 = objectArray;
            objectArray[0] = TuplesKt.to((Object)"Espacio", (Object)"Reproducir o pausar");
            objectArray2[1] = TuplesKt.to((Object)"F / F11", (Object)"Pantalla completa");
            objectArray2[2] = TuplesKt.to((Object)"\u2191 / \u2193", (Object)"Subir o bajar volumen");
            objectArray2[3] = TuplesKt.to((Object)"M", (Object)"Activar o quitar silencio");
            DesktopPlayerPanelsKt.ShortcutColumn("Reproducci\u00f3n", CollectionsKt.listOf((Object[])objectArray2), RowScope.weight$default((RowScope)$this$DesktopPlayerPanel_u24lambda_u242_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, 54);
            Pair[] pairArray = new Pair[4];
            objectArray2 = pairArray;
            pairArray[0] = TuplesKt.to((Object)"\u2190 / \u2192", (Object)"Retroceder o adelantar 10 s");
            objectArray2[1] = TuplesKt.to((Object)"Shift + \u2190/\u2192", (Object)"Retroceder o adelantar 30 s");
            objectArray2[2] = TuplesKt.to((Object)"O", (Object)"Saltar OP/ED (85 s)");
            objectArray2[3] = TuplesKt.to((Object)"N / P", (Object)"Episodio siguiente o anterior");
            DesktopPlayerPanelsKt.ShortcutColumn("Saltos", CollectionsKt.listOf((Object[])objectArray2), RowScope.weight$default((RowScope)$this$DesktopPlayerPanel_u24lambda_u242_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, 54);
            Pair[] pairArray2 = new Pair[4];
            objectArray2 = pairArray2;
            pairArray2[0] = TuplesKt.to((Object)"S", (Object)"Seleccionar servidor");
            objectArray2[1] = TuplesKt.to((Object)"L", (Object)"Seleccionar idioma");
            objectArray2[2] = TuplesKt.to((Object)"C", (Object)"Transmitir a TV");
            objectArray2[3] = TuplesKt.to((Object)"Esc", (Object)"Cerrar panel, salir de pantalla completa o volver");
            DesktopPlayerPanelsKt.ShortcutColumn("Paneles", CollectionsKt.listOf((Object[])objectArray2), RowScope.weight$default((RowScope)$this$DesktopPlayerPanel_u24lambda_u242_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)var3_4, 54);
            $composer$iv$iv$iv.endNode();
            ButtonKt.TextButton((Function0)function0, (Modifier)var1_1.align((Modifier)Modifier.Companion, Alignment.Companion.getEnd()), (boolean)false, null, null, null, null, null, null, ComposableSingletons$DesktopPlayerPanelsKt.INSTANCE.getLambda$-1234542228$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x30000000, (int)508);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopPlayerPanel$lambda$3(DesktopPlayerDialog $dialog, PlayerUiState $ui, DesktopCastUi $cast, Function1 $onSelectServer, Function1 $onSelectLanguage, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopPlayerPanelsKt.DesktopPlayerPanel($dialog, (PlayerUiState)var1_1, (DesktopCastUi)var2_2, (Function1<? super ResolvedServer, Unit>)var3_3, (Function1<? super String, Unit>)$onSelectLanguage, (Function0<Unit>)$onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerPanel_TN_CM5M$lambda$2$2$0(String $title, SemanticsPropertyReceiver $this$semantics) {
        String string2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$semantics, (String)"$this$semantics");
        SemanticsPropertiesKt.setPaneTitle((SemanticsPropertyReceiver)var1_1, (String)string2);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerPanel_TN_CM5M$lambda$2$3$0$0(FocusEnterExitScope focusEnterExitScope) {
        FocusEnterExitScope focusEnterExitScope2;
        Intrinsics.checkNotNullParameter((Object)focusEnterExitScope, (String)"<this>");
        focusEnterExitScope2.cancelFocusChange();
        return Unit.INSTANCE;
    }

    private static final Unit PlayerPanel_TN_CM5M$lambda$2$3$0(FocusProperties $this$focusProperties) {
        FocusProperties focusProperties;
        Intrinsics.checkNotNullParameter((Object)$this$focusProperties, (String)"$this$focusProperties");
        focusProperties.setOnExit(DesktopPlayerPanelsKt::PlayerPanel_TN_CM5M$lambda$2$3$0$0);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerPanel_TN_CM5M$lambda$3(String $title, String $subtitle, float $width, Function0 $onDismiss, Function3 $content, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopPlayerPanelsKt.PlayerPanel-TN_CM5M($title, (String)var1_1, (float)var2_2, (Function0<Unit>)var3_3, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)$content, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1320975125, startOffset=8021, endOffset=9614)
    private static final Unit DesktopCastPanel$lambda$0(String $error, CastDevice $last, List $devices, DesktopCastUi $cast, CastDiscoveryState $discovery, boolean $unavailable, ColumnScope $this$PlayerPanel, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$PlayerPanel, (String)"$this$PlayerPanel");
        int $dirty2 = $changed2;
        if (($changed2 & 6) == 0) {
            $dirty2 |= $composer.changed((Object)$this$PlayerPanel) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x13) != 18, $dirty2 & 1)) {
            void var3_3;
            void var2_2;
            Object object;
            Object it;
            void $this$filterNotTo$iv$iv;
            Object online;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1320975125, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopCastPanel.<anonymous> (DesktopPlayerPanels.kt:186)");
            }
            if ($error != null) {
                $composer.startReplaceGroup(1853225473);
                TextKt.Text-Nvy7gAk((String)$error, null, (long)PlayerPanelStyleKt.getPlayerPanelGold(), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)24576, (int)0, (int)262122);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1615466711);
                $composer.endReplaceGroup();
            }
            if ($last != null) {
                Modifier modifier;
                block20: {
                    $composer.startReplaceGroup(1615502361);
                    TextKt.Text-Nvy7gAk((String)"\u00daltimo usado", null, (long)PlayerPanelStyleKt.getPlayerPanelMuted(), null, (long)TextUnitKt.getSp((int)13), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)1597446, (int)0, (int)262058);
                    Iterable $changed2 = $devices;
                    for (Object element$iv : $changed2) {
                        CastDevice it2 = (CastDevice)element$iv;
                        if (!(Intrinsics.areEqual((Object)it2.getStableId(), (Object)$last.getStableId()) && it2.getType() == $last.getType())) continue;
                        modifier = element$iv;
                        break block20;
                    }
                    modifier = null;
                }
                online = (CastDevice)modifier;
                CastDevice castDevice = online;
                if (online == null) {
                    castDevice = $last;
                }
                DesktopPlayerPanelsKt.CastPanelDevice(castDevice, online != null, $cast, $composer, CastDevice.$stable);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1615777207);
                $composer.endReplaceGroup();
            }
            $composer.startReplaceGroup(1853240342);
            online = $devices;
            Iterable $dirty2 = online;
            Collection<Object> destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
                it = (CastDevice)element$iv$iv;
                CastDevice castDevice = $last;
                if (Intrinsics.areEqual((Object)it.getStableId(), (Object)(castDevice != null ? castDevice.getStableId() : null)) && it.getType() == $last.getType()) continue;
                destination$iv$iv2.add(element$iv$iv);
            }
            it = (List)destination$iv$iv2;
            for (Collection<Object> destination$iv$iv2 : it) {
                it = (CastDevice)((Object)destination$iv$iv2);
                DesktopPlayerPanelsKt.CastPanelDevice((CastDevice)it, true, $cast, $composer, 48);
            }
            $composer.endReplaceGroup();
            if ($discovery.getSearching()) {
                Object $composer2;
                void var1_1;
                Object modifier$iv$iv;
                void verticalAlignment$iv;
                void horizontalArrangement$iv;
                Object element$iv$iv;
                $composer.startReplaceGroup(1615962835);
                it = PaddingKt.padding-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f));
                Arrangement.Horizontal it2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
                element$iv$iv = Alignment.Companion.getCenterVertically();
                Composer $composer$iv = $composer;
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
                $last = measurePolicy$iv;
                Composer $composer$iv$iv = $composer$iv;
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                Object materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, modifier$iv$iv);
                Function0 function0 = ComposeUiNode.Companion.getConstructor();
                Composer $composer$iv$iv$iv = $composer$iv$iv;
                if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv.startReusableNode();
                if ($composer$iv$iv$iv.getInserting()) {
                    void factory$iv$iv$iv;
                    $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)var1_1, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                Object $composer$iv2 = $composer$iv$iv$iv;
                RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f)), (long)CastAccent, (float)Dp.constructor-impl((float)2.0f), (long)0L, (int)0, (float)0.0f, (Composer)$composer2, (int)438, (int)56);
                TextKt.Text-Nvy7gAk((String)($devices.isEmpty() ? "Buscando televisores\u2026" : "Buscando m\u00e1s\u2026"), null, (long)PlayerPanelStyleKt.getPlayerPanelMuted(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)object, (int)0, (int)0, (int)262138);
                $composer$iv$iv$iv.endNode();
                $composer.endReplaceGroup();
            } else if (var2_2.isEmpty()) {
                $composer.startReplaceGroup(1616372128);
                TextKt.Text-Nvy7gAk((String)"No encontramos dispositivos", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)0L, null, (FontWeight)FontWeight.Companion.getSemiBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)1573254, (int)0, (int)262074);
                TextKt.Text-Nvy7gAk((String)"Comprueba que la TV est\u00e9 encendida y conectada a la misma red local.", null, (long)PlayerPanelStyleKt.getPlayerPanelMuted(), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)24582, (int)0, (int)262122);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1616609495);
                $composer.endReplaceGroup();
            }
            object = var3_3.getOnRetrySearch();
            boolean bl = !$discovery.getSearching() || $discovery.getDlnaError() != null || $unavailable;
            Modifier modifier = $this$PlayerPanel.align((Modifier)Modifier.Companion, Alignment.Companion.getEnd());
            ButtonKt.TextButton(object, (Modifier)modifier, (boolean)bl, null, null, null, null, null, null, ComposableSingletons$DesktopPlayerPanelsKt.INSTANCE.getLambda$-1335455282$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x30000000, (int)504);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCastPanel$lambda$1(DesktopCastUi $cast, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        DesktopPlayerPanelsKt.DesktopCastPanel($cast, (Function0<Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastPanelDevice$lambda$0$0(DesktopCastUi $cast, CastDevice $device) {
        void var1_1;
        $cast.getOnSelectDevice().invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-987314259, startOffset=10544, endOffset=10586)
    private static final Unit CastPanelDevice$lambda$1$0(ImageVector $icon, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            ImageVector imageVector;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-987314259, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CastPanelDevice.<anonymous>.<anonymous> (DesktopPlayerPanels.kt:227)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, null, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)21.0f)), (long)0L, (Composer)$composer, (int)432, (int)8);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=750554611, startOffset=10512, endOffset=10721)
    private static final Unit CastPanelDevice$lambda$1(CastDevice $device, String $detail, boolean $online, ImageVector $icon, RowScope $this$PlayerPanelRow, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$PlayerPanelRow, (String)"$this$PlayerPanelRow");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$PlayerPanelRow) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void var2_2;
            void var1_1;
            CastDevice castDevice;
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)750554611, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CastPanelDevice.<anonymous> (DesktopPlayerPanels.kt:227)");
            }
            PlayerPanelStyleKt.PanelTile-Iv8Zu3U(CastAccent, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-987314259, (boolean)true, (arg_0, arg_1) -> DesktopPlayerPanelsKt.CastPanelDevice$lambda$1$0((ImageVector)var3_3, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 54);
            PlayerPanelStyleKt.PanelRowText(castDevice.getName(), (String)var1_1, RowScope.weight$default((RowScope)$this$PlayerPanelRow, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), $composer, 0, 0);
            if (var2_2 == false) {
                $composer.startReplaceGroup(-271519425);
                PlayerPanelStyleKt.PanelBadge-RPmYEkk("No disponible", PlayerPanelStyleKt.getPlayerPanelGold(), $composer, 6);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(172874703);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CastPanelDevice$lambda$2(CastDevice $device, boolean $online, DesktopCastUi $cast, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopPlayerPanelsKt.CastPanelDevice($device, (boolean)var1_1, (DesktopCastUi)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ShortcutColumn$lambda$1(String $title, List $shortcuts, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopPlayerPanelsKt.ShortcutColumn($title, (List<Pair<String, String>>)var1_1, (Modifier)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }
}

