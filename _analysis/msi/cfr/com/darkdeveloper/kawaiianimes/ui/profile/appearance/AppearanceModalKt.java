/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.FlowLayoutKt
 *  androidx.compose.foundation.layout.FlowRowScope
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.lazy.grid.GridCells
 *  androidx.compose.foundation.lazy.grid.GridCells$Fixed
 *  androidx.compose.foundation.lazy.grid.LazyGridDslKt
 *  androidx.compose.foundation.lazy.grid.LazyGridItemInfo
 *  androidx.compose.foundation.lazy.grid.LazyGridItemScope
 *  androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo
 *  androidx.compose.foundation.lazy.grid.LazyGridScope
 *  androidx.compose.foundation.lazy.grid.LazyGridState
 *  androidx.compose.foundation.lazy.grid.LazyGridStateKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.draw.ShadowKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.IntOffset
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KFunction
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopColors;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopShapes;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.PremiumProfileImageKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.PremiumUserBadgeKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.ProfileUsernameKt;
import com.darkdeveloper.kawaiianimes.ui.profile.AppearanceEditorKt;
import com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialogKt;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceCallbacks;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceControl;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceControlsKt;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceCursor;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceEditorState;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceLayout;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceModalKt;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceTarget;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceZone;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.ColorPickerModalKt;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.ComposableSingletons$AppearanceModalKt;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.ControlGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000V\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aY\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0001b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u00a2\u0006\u0002\u0010\u0010\u001aY\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u00a2\u0006\u0002\u0010\u001a\u001a]\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00052\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0003b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u00a2\u0006\u0002\u0010!\u001aG\u0010\"\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0003b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u00a2\u0006\u0002\u0010#\u001aG\u0010$\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0003b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u00a2\u0006\u0002\u0010#\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\u00a8\u0006%\u00b2\u0006\n\u0010&\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2={"FRAME_GRID_COLUMNS", "", "AppearanceModal", "", "visible", "", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "editor", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState;", "saving", "avatarLoading", "error", "", "callbacks", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCallbacks;", "(ZLcom/darkdeveloper/kawaiianimes/domain/model/User;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState;ZZLjava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCallbacks;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PreviewPane", "layout", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;", "cursor", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;ZLjava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCallbacks;Landroidx/compose/runtime/Composer;I)V", "FramesPane", "busy", "onRemoteFrames", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "ControlsPane", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;ZLcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCallbacks;Landroidx/compose/runtime/Composer;I)V", "FooterBar", "KawaiiAnimesKMP:composeApp", "showRemoteFrames"})
@SourceDebugExtension(value={"SMAP\nAppearanceModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppearanceModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModalKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n*L\n1#1,236:1\n1047#2,6:237\n1047#2,6:274\n1047#2,6:285\n1047#2,6:326\n1047#2,6:447\n1047#2,6:462\n1047#2,6:472\n1047#2,6:542\n1047#2,6:556\n1047#2,6:562\n1047#2,6:568\n1047#2,6:594\n142#3:243\n142#3:244\n142#3:273\n142#3:291\n142#3:323\n142#3:324\n142#3:325\n142#3:336\n142#3:337\n142#3:370\n142#3:372\n142#3:379\n142#3:380\n142#3:453\n142#3:468\n142#3:469\n142#3:470\n142#3:471\n87#4,6:245\n94#4:284\n87#4:292\n85#4,8:293\n94#4:335\n87#4:338\n85#4,8:339\n94#4:378\n87#4:478\n84#4,9:479\n94#4:555\n81#5,6:251\n88#5,6:266\n96#5:283\n81#5,6:301\n88#5,6:316\n96#5:334\n81#5,6:347\n88#5,6:362\n96#5:377\n81#5,6:387\n88#5,6:402\n81#5,6:419\n88#5,6:434\n96#5:443\n96#5:457\n81#5,6:488\n88#5,6:503\n81#5,6:520\n88#5,6:535\n96#5:550\n96#5:554\n402#6,9:257\n411#6:272\n412#6,2:281\n402#6,9:307\n411#6:322\n412#6,2:332\n402#6,9:353\n411#6:368\n412#6,2:375\n402#6,9:393\n411#6:408\n402#6,9:425\n411#6,3:440\n412#6,2:455\n402#6,9:494\n411#6:509\n402#6,9:526\n411#6:541\n412#6,2:548\n412#6,2:552\n1#7:280\n2199#8:369\n2199#8:371\n2200#8:373\n2200#8:374\n2208#8,2:445\n2210#8:454\n2208#8,2:592\n2210#8:600\n99#9,6:381\n99#9:409\n96#9,9:410\n106#9:444\n106#9:458\n99#9:510\n96#9,9:511\n106#9:551\n85#10:459\n117#10,2:460\n706#11,18:574\n*S KotlinDebug\n*F\n+ 1 AppearanceModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModalKt\n*L\n66#1:237,6\n135#1:274,6\n151#1:285,6\n168#1:326,6\n227#1:447,6\n68#1:462,6\n81#1:472,6\n85#1:542,6\n93#1:556,6\n94#1:562,6\n96#1:568,6\n196#1:594,6\n117#1:243\n119#1:244\n123#1:273\n158#1:291\n164#1:323\n165#1:324\n166#1:325\n184#1:336\n185#1:337\n188#1:370\n191#1:372\n211#1:379\n212#1:380\n231#1:453\n73#1:468\n76#1:469\n77#1:470\n80#1:471\n116#1:245,6\n116#1:284\n158#1:292\n158#1:293,8\n158#1:335\n183#1:338\n183#1:339,8\n183#1:378\n71#1:478\n71#1:479,9\n71#1:555\n116#1:251,6\n116#1:266,6\n116#1:283\n158#1:301,6\n158#1:316,6\n158#1:334\n183#1:347,6\n183#1:362,6\n183#1:377\n210#1:387,6\n210#1:402,6\n221#1:419,6\n221#1:434,6\n221#1:443\n210#1:457\n71#1:488,6\n71#1:503,6\n83#1:520,6\n83#1:535,6\n83#1:550\n71#1:554\n116#1:257,9\n116#1:272\n116#1:281,2\n158#1:307,9\n158#1:322\n158#1:332,2\n183#1:353,9\n183#1:368\n183#1:375,2\n210#1:393,9\n210#1:408\n221#1:425,9\n221#1:440,3\n210#1:455,2\n71#1:494,9\n71#1:509\n83#1:526,9\n83#1:541\n83#1:548,2\n71#1:552,2\n187#1:369\n189#1:371\n189#1:373\n187#1:374\n222#1:445,2\n222#1:454\n192#1:592,2\n192#1:600\n210#1:381,6\n221#1:409\n221#1:410,9\n221#1:444\n210#1:458\n83#1:510\n83#1:511,9\n83#1:551\n68#1:459\n68#1:460,2\n169#1:574,18\n*E\n"})
public final class AppearanceModalKt {
    private static int FRAME_GRID_COLUMNS = 5;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1351938881, startOffset=2742, endOffset=4852)
    public static final void AppearanceModal(boolean visible, User user, AppearanceEditorState editor, boolean saving, boolean avatarLoading, String error, AppearanceCallbacks callbacks, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        Intrinsics.checkNotNullParameter((Object)editor, (String)"editor");
        Intrinsics.checkNotNullParameter((Object)callbacks, (String)"callbacks");
        $composer = $composer.startRestartGroup(1351938881);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(visible) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)user) : $composer.changedInstance((Object)user)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= (($changed & 0x200) == 0 ? $composer.changed((Object)editor) : $composer.changedInstance((Object)editor)) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(saving) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changed(avatarLoading) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changed((Object)error) ? 131072 : 65536;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= (($changed & 0x200000) == 0 ? $composer.changed((Object)callbacks) : $composer.changedInstance((Object)callbacks)) ? 0x100000 : 524288;
        }
        if ($composer.shouldExecute(($dirty & 0x92493) != 599186, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1351938881, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceModal (AppearanceModal.kt:64)");
            }
            boolean bl = visible;
            Composer composer = $composer;
            boolean invalid$iv = ($dirty & 0x1C00) == 2048 | ($dirty & 0xE000) == 16384 | (($dirty & 0x380000) == 0x100000 || ($dirty & 0x200000) != 0 && $composer.changedInstance((Object)callbacks));
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                invalid$iv = bl;
                it$iv = () -> AppearanceModalKt.AppearanceModal$lambda$0$0(saving, avatarLoading, callbacks);
                bl = invalid$iv;
                Object value$iv = it$iv;
                $this$cache$iv.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            composer = (Function0)object;
            DesktopScreenModalKt.ModalScrim(bl, (Function0<Unit>)composer, SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-2134838038, (boolean)true, (arg_0, arg_1) -> AppearanceModalKt.AppearanceModal$lambda$1(saving, avatarLoading, user, editor, callbacks, error, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0xD80 | 0xE & $dirty, 0);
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AppearanceModalKt.AppearanceModal$lambda$2(bl, (User)var1_1, (AppearanceEditorState)var2_2, (boolean)var3_3, avatarLoading, error, callbacks, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1343327684, startOffset=4874, endOffset=6640)
    private static final void PreviewPane(User user, AppearanceEditorState editor, AppearanceLayout layout, AppearanceCursor cursor, boolean avatarLoading, String error, AppearanceCallbacks callbacks, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-1343327684);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)user) : $composer.changedInstance((Object)user)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)editor) : $composer.changedInstance((Object)editor)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= (($changed & 0x200) == 0 ? $composer.changed((Object)layout) : $composer.changedInstance((Object)layout)) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= (($changed & 0x1000) == 0 ? $composer.changed((Object)cursor) : $composer.changedInstance((Object)cursor)) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changed(avatarLoading) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changed((Object)error) ? 131072 : 65536;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= (($changed & 0x200000) == 0 ? $composer.changed((Object)callbacks) : $composer.changedInstance((Object)callbacks)) ? 0x100000 : 524288;
        }
        if ($composer.shouldExecute(($dirty & 0x92493) != 599186, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1343327684, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.appearance.PreviewPane (AppearanceModal.kt:111)");
            }
            Object draft = editor.getDraft();
            boolean premium = editor.getPremium();
            User previewUser = User.copy$default$5a04726d(user, 0, null, null, null, 0, 0, null, ((ProfileAppearance)draft).forMembership(premium), 127);
            Modifier modifier = PaddingKt.padding-3ABfNKs((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxHeight$default((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)260.0f)), (float)0.0f, (int)1, null), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.04f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)22.0f));
            Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl((float)14.0f), Alignment.Companion.getCenterVertically());
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)(premium ? "Tu estilo Premium" : "Tu apariencia"), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)18), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262058);
            ProfileUsernameKt.ProfileUsername-nW1ISZY(previewUser, TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleLarge(), (long)0L, (long)0L, (FontWeight)FontWeight.Companion.getBold(), null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFB, null), null, TextAlign.box-impl((int)TextAlign.Companion.getCenter-e0LSkKk()), 0, (Composer)$composer2, User.$stable, 20);
            PremiumProfileImageKt.AccountProfileAvatar-TN_CM5M(user.getAvatar(), premium, Dp.constructor-impl((float)124.0f), (ProfileAppearance)draft, null, (Composer)$composer2, 0x180 | ProfileAppearance.$stable << 9, 16);
            PremiumUserBadgeKt.UserMembershipBadge(premium, null, (Composer)$composer2, 0, 2);
            TextKt.Text-Nvy7gAk((String)AppearanceEditorKt.profileFrameDescription(previewUser.getAppearance(), (Composer)$composer2, ProfileAppearance.$stable), null, (long)ColorKt.Color((long)4290688203L), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)TextAlign.Companion.getCenter-e0LSkKk()), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)261098);
            draft = layout.getPhoto();
            if (draft == null) {
                $composer2.startReplaceGroup(247454056);
                $composer2.endReplaceGroup();
            } else {
                Object object;
                void $this$cache$iv;
                $composer2.startReplaceGroup(247454057);
                Object photo = draft;
                Object object2 = AppearanceControl.copy$default$7dce8d25((AppearanceControl)photo, null, null, avatarLoading ? "Guardando imagen\u2026" : ((AppearanceControl)photo).getLabel(), false, false, null, 59);
                boolean bl = cursor.getZone() == AppearanceZone.Photo;
                photo = $composer2;
                boolean invalid$iv = (($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)editor)) | (($dirty & 0x380000) == 0x100000 || ($dirty & 0x200000) != 0 && $composer.changedInstance((Object)callbacks));
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    invalid$iv = bl;
                    it$iv = object2;
                    Function0 function02 = () -> AppearanceModalKt.PreviewPane$lambda$0$0$0$0(editor, callbacks);
                    object2 = it$iv;
                    bl = invalid$iv;
                    Function0 value$iv = function02;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                Function0 function03 = (Function0)object;
                AppearanceControlsKt.ChipControl((AppearanceControl)object2, bl, (Function0<Unit>)function03, null, (Composer)$composer2, AppearanceControl.$stable, 8);
                $composer2.endReplaceGroup();
            }
            if (error == null) {
                $composer2.startReplaceGroup(247848500);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(247848501);
                String string2 = error;
                TextKt.Text-Nvy7gAk((String)string2, null, (long)ColorKt.Color((long)4293874512L), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)TextAlign.Companion.getCenter-e0LSkKk()), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)261098);
                $composer2.endReplaceGroup();
            }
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
            User user2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AppearanceModalKt.PreviewPane$lambda$1(user2, (AppearanceEditorState)var1_1, (AppearanceLayout)var2_2, (AppearanceCursor)var3_3, avatarLoading, error, callbacks, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-726468238, startOffset=6662, endOffset=8507)
    private static final void FramesPane(User user, AppearanceEditorState editor, AppearanceLayout layout, AppearanceCursor cursor, boolean busy, Function0<Unit> onRemoteFrames, Modifier modifier, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-726468238);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)user) : $composer.changedInstance((Object)user)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)editor) : $composer.changedInstance((Object)editor)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= (($changed & 0x200) == 0 ? $composer.changed((Object)layout) : $composer.changedInstance((Object)layout)) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= (($changed & 0x1000) == 0 ? $composer.changed((Object)cursor) : $composer.changedInstance((Object)cursor)) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changed(busy) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onRemoteFrames) ? 131072 : 65536;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= $composer.changed((Object)modifier) ? 0x100000 : 524288;
        }
        if ($composer.shouldExecute(($dirty & 0x92493) != 599186, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            void $composer2;
            GridCells.Fixed measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            Function2 function2;
            Function2 value$iv;
            Arrangement.Vertical $this$cache$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-726468238, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.appearance.FramesPane (AppearanceModal.kt:148)");
            }
            LazyGridState gridState = LazyGridStateKt.rememberLazyGridState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
            Object object2 = cursor.getZone();
            Integer n = cursor.getCol();
            Composer composer = $composer;
            boolean invalid$iv2 = (($dirty & 0x1C00) == 2048 || ($dirty & 0x1000) != 0 && $composer.changedInstance((Object)cursor)) | $composer.changed((Object)gridState);
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                Integer invalid$iv2 = n;
                it$iv = object2;
                Function2 function22 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(cursor, gridState, null){
                    private Object L$0;
                    private Object L$1;
                    private int I$0;
                    private int label;
                    private /* synthetic */ AppearanceCursor $cursor;
                    private /* synthetic */ LazyGridState $gridState;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$cursor = var1_1;
                        this.$gridState = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                if (this.$cursor.getZone() != AppearanceZone.Frames) {
                                    return Unit.INSTANCE;
                                }
                                info = this.$gridState.getLayoutInfo();
                                var3_3 = info.getVisibleItemsInfo();
                                var5_5 = this.$cursor;
                                var2_7 = var3_3.iterator();
                                while (var2_7.hasNext()) {
                                    element$iv = var2_7.next();
                                    var9_10 = (LazyGridItemInfo)element$iv;
                                    if (!(var9_10.getIndex() == var5_5.getCol())) continue;
                                    v0 = element$iv;
                                    ** GOTO lbl18
                                }
                                v0 = null;
lbl18:
                                // 2 sources

                                shown = v0;
                                if (shown == null || IntOffset.getY-impl((long)shown.getOffset-nOcc-ac()) < 0) ** GOTO lbl-1000
                                var8_9 = var5_6 = shown.getSize-YbymL2g();
                                if (IntOffset.getY-impl((long)shown.getOffset-nOcc-ac()) + (int)var5_6 > info.getViewportEndOffset()) lbl-1000:
                                // 2 sources

                                {
                                    v1 = true;
                                } else {
                                    v1 = var3_4 = false;
                                }
                                if (v1) {
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(var2_7);
                                    this.I$0 = 1;
                                    this.label = 1;
                                    if (LazyGridState.animateScrollToItem$default((LazyGridState)this.$gridState, (int)RangesKt.coerceAtLeast((int)(this.$cursor.getCol() - 5), (int)0), (int)0, (Continuation)((Continuation)this), (int)2, null) == var4_2) {
                                        return var4_2;
                                    }
                                }
                                ** GOTO lbl40
                            }
                            case 1: {
                                (LazyGridItemInfo)this.L$1;
                                (LazyGridLayoutInfo)this.L$0;
                                ResultKt.throwOnFailure((Object)var1_1);
lbl40:
                                // 2 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
                object2 = it$iv;
                n = invalid$iv2;
                value$iv = function22;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                function2 = value$iv;
            } else {
                function2 = value$iv;
            }
            value$iv = function2;
            EffectsKt.LaunchedEffect((Object)object2, (Object)n, (Function2)value$iv, (Composer)$composer, (int)0);
            value$iv = PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxHeight$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)22.0f), (float)Dp.constructor-impl((float)20.0f));
            $this$cache$iv2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"Marco del avatar", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)16), null, (FontWeight)FontWeight.Companion.getExtraBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262058);
            if (editor.getPremium()) {
                $composer2.startReplaceGroup(-1844744529);
                ButtonKt.TextButton(onRemoteFrames, null, (!busy ? 1 : 0) != 0, null, null, null, null, null, null, ComposableSingletons$AppearanceModalKt.INSTANCE.getLambda$-1341918236$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)(0x30000000 | 0xE & $dirty >> 15), (int)506);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1352425786);
                $composer2.endReplaceGroup();
            }
            measurePolicy$iv$iv = new GridCells.Fixed(5);
            function0 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default((float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)8.0f), (int)7, null);
            Modifier modifier2 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            GridCells gridCells = (GridCells)measurePolicy$iv$iv;
            Modifier modifier3 = modifier2;
            LazyGridState lazyGridState = gridState;
            PaddingValues paddingValues2 = paddingValues;
            boolean bl = false;
            Object object3 = (Arrangement.Vertical)horizontalOrVertical;
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)function0;
            Object v10 = null;
            boolean bl2 = false;
            Object v12 = null;
            Object v13 = null;
            gridState = $composer2;
            boolean invalid$iv32 = (($dirty & 0x380) == 256 || ($dirty & 0x200) != 0 && $composer.changedInstance((Object)layout)) | (($dirty & 0x1C00) == 2048 || ($dirty & 0x1000) != 0 && $composer.changedInstance((Object)cursor)) | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)user)) | (($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)editor));
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv32 || it$iv2 == Composer.Companion.getEmpty()) {
                Arrangement.Horizontal invalid$iv32 = horizontal;
                it$iv2 = object3;
                horizontalOrVertical = paddingValues2;
                paddingValues = lazyGridState;
                function0 = modifier3;
                modifier2 = gridCells;
                Function1 function1 = arg_0 -> AppearanceModalKt.FramesPane$lambda$1$0$0(layout, cursor, user, editor, arg_0);
                gridCells = modifier2;
                modifier3 = function0;
                lazyGridState = paddingValues;
                paddingValues2 = horizontalOrVertical;
                bl = false;
                object3 = it$iv2;
                horizontal = invalid$iv32;
                v10 = null;
                bl2 = false;
                v12 = null;
                v13 = null;
                Function1 value$iv2 = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv2;
            }
            Function1 function1 = (Function1)object;
            LazyGridDslKt.LazyVerticalGrid((GridCells)gridCells, (Modifier)modifier3, (LazyGridState)lazyGridState, (PaddingValues)paddingValues2, (boolean)bl, (Arrangement.Vertical)object3, (Arrangement.Horizontal)horizontal, v10, (boolean)bl2, v12, v13, (Function1)function1, (Composer)$composer2, (int)1772592, (int)0, (int)1936);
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
            User user2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AppearanceModalKt.FramesPane$lambda$2(user2, (AppearanceEditorState)var1_1, (AppearanceLayout)var2_2, (AppearanceCursor)var3_3, busy, onRemoteFrames, modifier, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2024547432, startOffset=8566, endOffset=9964)
    private static final void ControlsPane(AppearanceEditorState editor, AppearanceLayout layout, AppearanceCursor cursor, boolean busy, AppearanceCallbacks callbacks, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-2024547432);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)editor) : $composer.changedInstance((Object)editor)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)layout) : $composer.changedInstance((Object)layout)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= (($changed & 0x200) == 0 ? $composer.changed((Object)cursor) : $composer.changedInstance((Object)cursor)) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(busy) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= (($changed & 0x8000) == 0 ? $composer.changed((Object)callbacks) : $composer.changedInstance((Object)callbacks)) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2024547432, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.appearance.ControlsPane (AppearanceModal.kt:180)");
            }
            int rowIndex = 0;
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxHeight$default((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)330.0f)), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)22.0f), (float)Dp.constructor-impl((float)20.0f));
            Object object = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            Object localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(2006048600);
            object = layout.getGroups();
            object = object.iterator();
            while (object.hasNext()) {
                Object compositeKeyHash$iv$iv2 = object.next();
                ControlGroup group = (ControlGroup)compositeKeyHash$iv$iv2;
                localMap$iv$iv = group.getTitle();
                if (localMap$iv$iv == null) {
                    $composer2.startReplaceGroup(614316317);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(614316318);
                    Object it = localMap$iv$iv;
                    long l = Color.Companion.getWhite-0d7_KjU();
                    long l2 = TextUnitKt.getSp((int)14);
                    function0 = FontWeight.Companion.getExtraBold();
                    TextKt.Text-Nvy7gAk((String)it, (Modifier)PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)4.0f), (float)0.0f, (float)0.0f, (int)13, null), (long)l, null, (long)l2, null, (FontWeight)function0, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597872, (int)0, (int)262056);
                    $composer2.endReplaceGroup();
                }
                $composer2.startReplaceGroup(2006054759);
                Object object2 = group.getRows();
                object2 = object2.iterator();
                while (object2.hasNext()) {
                    group = object2.next();
                    List controls = (List)((Object)group);
                    int n = rowIndex;
                    rowIndex = n + 1;
                    int currentRow = n;
                    Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                    function0 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                    FlowLayoutKt.FlowRow((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Arrangement.Horizontal)((Arrangement.Horizontal)horizontalOrVertical), (Arrangement.Vertical)((Arrangement.Vertical)function0), null, (int)0, (int)0, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)516505913, (boolean)true, (arg_0, arg_1, arg_2) -> AppearanceModalKt.ControlsPane$lambda$0$0$1$0(controls, cursor, currentRow, editor, busy, callbacks, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)1573302, (int)56);
                }
                $composer2.endReplaceGroup();
            }
            $composer2.endReplaceGroup();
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
            AppearanceEditorState appearanceEditorState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AppearanceModalKt.ControlsPane$lambda$1(appearanceEditorState, (AppearanceLayout)var1_1, (AppearanceCursor)var2_2, (boolean)var3_3, callbacks, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=320737974, startOffset=9986, endOffset=11335)
    private static final void FooterBar(AppearanceEditorState editor, AppearanceLayout layout, AppearanceCursor cursor, boolean busy, AppearanceCallbacks callbacks, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(320737974);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)editor) : $composer.changedInstance((Object)editor)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)layout) : $composer.changedInstance((Object)layout)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= (($changed & 0x200) == 0 ? $composer.changed((Object)cursor) : $composer.changedInstance((Object)cursor)) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(busy) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= (($changed & 0x8000) == 0 ? $composer.changed((Object)callbacks) : $composer.changedInstance((Object)callbacks)) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            AppearanceControl measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer2;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)320737974, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.appearance.FooterBar (AppearanceModal.kt:208)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.25f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)24.0f), (float)Dp.constructor-impl((float)14.0f));
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope $this$FooterBar_u24lambda_u240 = (RowScope)RowScopeInstance.INSTANCE;
            KeyCapKt.KeyCap("\u2190\u2191\u2193\u2192", null, 11.0f, (Composer)$composer2, 390, 2);
            TextKt.Text-Nvy7gAk((String)"mover", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24966, (int)0, (int)262122);
            KeyCapKt.KeyCap("\u21b5", null, 11.0f, (Composer)$composer2, 390, 2);
            TextKt.Text-Nvy7gAk((String)"elegir", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24966, (int)0, (int)262122);
            KeyCapKt.KeyCap("Esc", null, 11.0f, (Composer)$composer2, 390, 2);
            TextKt.Text-Nvy7gAk((String)"cerrar", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24966, (int)0, (int)262122);
            $this$FooterBar_u24lambda_u240 = RowScope.weight$default((RowScope)$this$FooterBar_u24lambda_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            void $composer$iv22 = $composer2;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv2, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv22, (int)0);
            void $composer$iv$iv2 = $composer$iv22;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            $composer$iv$iv$iv2.endNode();
            $composer2.startReplaceGroup(-395391791);
            Iterable $this$forEachIndexed$iv = layout.getFooter();
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                Object object;
                void $this$cache$iv;
                void control;
                if ((measurePolicy$iv$iv = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                measurePolicy$iv$iv = (AppearanceControl)item$iv;
                int col2 = measurePolicy$iv$iv;
                void v0 = control;
                boolean bl = cursor.getZone() == AppearanceZone.Footer && cursor.getCol() == col2;
                boolean bl2 = busy;
                $composer$iv$iv2 = $composer2;
                boolean invalid$iv = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)editor)) | $composer.changed(col2) | ($dirty & 0x1C00) == 2048 | (($dirty & 0xE000) == 16384 || ($dirty & 0x8000) != 0 && $composer.changedInstance((Object)callbacks));
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    boolean bl3 = bl2;
                    boolean bl4 = bl;
                    void var18_27 = v0;
                    Function0 col2 = () -> AppearanceModalKt.FooterBar$lambda$0$1$0$0(editor, col2, busy, callbacks);
                    v0 = var18_27;
                    bl = bl4;
                    bl2 = bl3;
                    Function0 value$iv = col2;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                horizontal = (Function0)object;
                AppearanceControlsKt.FooterButton((AppearanceControl)v0, bl, bl2, (Function0<Unit>)horizontal, SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)(control.getTarget() == AppearanceTarget.Save ? Dp.constructor-impl((float)170.0f) : Dp.constructor-impl((float)130.0f))), (Composer)$composer2, AppearanceControl.$stable | 0x380 & $dirty >> 3);
            }
            $composer2.endReplaceGroup();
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
            AppearanceEditorState appearanceEditorState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AppearanceModalKt.FooterBar$lambda$1(appearanceEditorState, (AppearanceLayout)var1_1, (AppearanceCursor)var2_2, (boolean)var3_3, callbacks, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final boolean AppearanceModal$lambda$1$1(MutableState<Boolean> $showRemoteFrames$delegate) {
        State state2 = (State)$showRemoteFrames$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void AppearanceModal$lambda$1$2(MutableState<Boolean> $showRemoteFrames$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AppearanceModal$lambda$0$0(boolean $saving, boolean $avatarLoading, AppearanceCallbacks $callbacks) {
        void var1_1;
        if (!$saving && var1_1 == false) {
            void var2_2;
            var2_2.getOnDismiss().invoke();
        }
        return Unit.INSTANCE;
    }

    private static final Unit AppearanceModal$lambda$1$4$0() {
        return Unit.INSTANCE;
    }

    private static final Unit AppearanceModal$lambda$1$5$0$0$0(MutableState $showRemoteFrames$delegate) {
        AppearanceModalKt.AppearanceModal$lambda$1$2((MutableState<Boolean>)$showRemoteFrames$delegate, true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AppearanceModal$lambda$1$7$0(AppearanceEditorState $editor, String color) {
        block0: {
            void var1_1;
            void var2_2;
            AppearanceEditorState appearanceEditorState;
            Intrinsics.checkNotNullParameter((Object)color, (String)"color");
            Integer n = $editor.getPicking();
            if (n == null) break block0;
            int it = ((Number)n).intValue();
            appearanceEditorState.chooseColor((int)var2_2, (String)var1_1);
        }
        return Unit.INSTANCE;
    }

    private static final Unit AppearanceModal$lambda$1$9$0(MutableState $showRemoteFrames$delegate) {
        AppearanceModalKt.AppearanceModal$lambda$1$2((MutableState<Boolean>)$showRemoteFrames$delegate, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AppearanceModal$lambda$1$10$0(AppearanceEditorState $editor, MutableState $showRemoteFrames$delegate, String id) {
        void var1_1;
        void var2_2;
        AppearanceEditorState appearanceEditorState;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        appearanceEditorState.selectRemoteFrame((String)var2_2);
        AppearanceModalKt.AppearanceModal$lambda$1$2((MutableState<Boolean>)var1_1, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2134838038, startOffset=3084, endOffset=4850)
    private static final Unit AppearanceModal$lambda$1(boolean $saving, boolean $avatarLoading2, User $user, AppearanceEditorState $editor, AppearanceCallbacks $callbacks, String $error, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Function1 function1;
            Function1 function12;
            Function1 value$iv;
            String string2;
            String string3;
            boolean bl;
            Object object;
            Function0 function0;
            void $this$cache$iv;
            Composer $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Integer $composer3;
            ColumnScope measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            Object object2;
            Object object3;
            Object value$iv2;
            MutableState mutableState;
            Object object4;
            Object[] $this$cache$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2134838038, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceModal.<anonymous> (AppearanceModal.kt:66)");
            }
            boolean busy = $saving || $avatarLoading2;
            int n = $user.getId();
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed(n);
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                MutableState value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                object4 = value$iv3;
            } else {
                object4 = it$iv;
            }
            MutableState showRemoteFrames$delegate = mutableState = (MutableState)object4;
            AppearanceLayout layout = $editor.layout(busy);
            AppearanceCursor cursor = $editor.getCursor();
            Object[] objectArray = new Color[2];
            $this$cache$iv2 = objectArray;
            objectArray[0] = Color.box-impl((long)ColorKt.Color((long)4280097579L));
            $this$cache$iv2[1] = Color.box-impl((long)ColorKt.Color((long)4279242775L));
            Object object5 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background$default((Modifier)ClipKt.clip((Modifier)ShadowKt.shadow-s4CzXII$default((Modifier)PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxHeight((Modifier)SizeKt.fillMaxWidth$default((Modifier)SizeKt.widthIn-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)1200.0f), (int)1, null), (float)0.0f, (int)1, null), (float)0.9f), (float)Dp.constructor-impl((float)24.0f)), (float)Dp.constructor-impl((float)40.0f), (Shape)((Shape)DesktopShapes.INSTANCE.getHero()), (boolean)false, (long)Color.Companion.getBlack-0d7_KjU(), (long)DesktopColors.INSTANCE.getViolet-0d7_KjU(), (int)4, null), (Shape)((Shape)DesktopShapes.INSTANCE.getHero())), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])$this$cache$iv2), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)DesktopShapes.INSTANCE.getHero()));
            Composer $this$cache$iv3 = $composer;
            Object it$iv2 = $this$cache$iv3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                it$iv2 = object5;
                object5 = it$iv2;
                value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv3.updateRememberedValue(value$iv2);
                object3 = value$iv2;
            } else {
                object3 = it$iv2;
            }
            it$iv2 = (MutableInteractionSource)object3;
            Object object6 = it$iv2;
            Object v5 = null;
            boolean bl2 = false;
            Object v7 = null;
            Object v8 = null;
            $this$cache$iv3 = $composer;
            it$iv2 = $this$cache$iv3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = object6;
                it$iv2 = object5;
                it$iv = AppearanceModalKt::AppearanceModal$lambda$1$4$0;
                object5 = it$iv2;
                object6 = value$iv2;
                v5 = null;
                bl2 = false;
                v7 = null;
                v8 = null;
                value$iv2 = it$iv;
                $this$cache$iv3.updateRememberedValue(value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv2;
            }
            it$iv2 = (Function0)object2;
            it$iv2 = ClickableKt.clickable-O2vRcR0$default((Modifier)object5, (MutableInteractionSource)object6, v5, (boolean)bl2, v7, v8, (Function0)it$iv2, (int)28, null);
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            verticalArrangement$iv = measurePolicy$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv3 = $composer$iv$iv;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv3;
            measurePolicy$iv$iv2 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = SizeKt.fillMaxWidth$default((Modifier)ColumnScope.weight$default((ColumnScope)measurePolicy$iv$iv2, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (float)0.0f, (int)1, null);
            void $composer$iv22 = $composer3;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv22, (int)0);
            void $composer$iv$iv2 = $composer$iv22;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Object object7 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv3 = $composer$iv$iv$iv2;
            RowScope $this$AppearanceModal_u24lambda_u241_u245_u240 = (RowScope)RowScopeInstance.INSTANCE;
            AppearanceModalKt.PreviewPane($user, $editor, layout, cursor, $avatarLoading2, $error, $callbacks, $composer2, User.$stable | AppearanceEditorState.$stable << 3);
            User user = $user;
            AppearanceEditorState appearanceEditorState = $editor;
            AppearanceLayout appearanceLayout = layout;
            Object object8 = cursor;
            boolean bl3 = busy;
            void $avatarLoading2 = $composer2;
            boolean invalid$iv2 = $composer2.changed((Object)showRemoteFrames$delegate);
            Object it$iv3 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                void var2_7;
                invalid$iv2 = bl3;
                it$iv3 = object8;
                AppearanceLayout appearanceLayout2 = appearanceLayout;
                AppearanceEditorState appearanceEditorState2 = appearanceEditorState;
                object7 = user;
                Function0 function03 = () -> AppearanceModalKt.AppearanceModal$lambda$1$5$0$0$0(showRemoteFrames$delegate);
                user = object7;
                appearanceEditorState = appearanceEditorState2;
                appearanceLayout = appearanceLayout2;
                object8 = it$iv3;
                bl3 = invalid$iv2;
                Function0 value$iv4 = function03;
                function0.updateRememberedValue((Object)value$iv4);
                object = var2_7;
            } else {
                object = it$iv3;
            }
            function0 = (Function0)object;
            AppearanceModalKt.FramesPane(user, appearanceEditorState, appearanceLayout, (AppearanceCursor)object8, bl3, (Function0<Unit>)function0, RowScope.weight$default((RowScope)$this$AppearanceModal_u24lambda_u241_u245_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), $composer2, User.$stable | AppearanceEditorState.$stable << 3);
            AppearanceModalKt.ControlsPane($editor, layout, cursor, busy, $callbacks, $composer2, AppearanceEditorState.$stable);
            $composer$iv$iv$iv2.endNode();
            AppearanceModalKt.FooterBar($editor, layout, cursor, bl, $callbacks, (Composer)$composer3, AppearanceEditorState.$stable);
            $composer$iv$iv$iv3.endNode();
            Object object9 = $editor.getPicking();
            Integer n2 = $editor.getPicking();
            if (n2 != null) {
                void it;
                int $composer$iv$iv$iv3 = ((Number)n2).intValue();
                $composer3 = object9;
                string3 = (String)CollectionsKt.getOrNull($editor.getDraft().getNameColors(), (int)it);
                object9 = $composer3;
            } else {
                string3 = string2 = null;
            }
            if (string3 == null) {
                string2 = "";
            }
            $composer2 = $composer;
            boolean invalid$iv32 = $composer.changedInstance((Object)$editor);
            it$iv2 = $this$cache$iv3.rememberedValue();
            if (invalid$iv32 || it$iv2 == Composer.Companion.getEmpty()) {
                String invalid$iv32 = string2;
                it$iv2 = object9;
                Function1 function13 = arg_0 -> AppearanceModalKt.AppearanceModal$lambda$1$7$0($editor, arg_0);
                object9 = it$iv2;
                string2 = invalid$iv32;
                value$iv = function13;
                $this$cache$iv3.updateRememberedValue((Object)value$iv);
                function12 = value$iv;
            } else {
                function12 = value$iv;
            }
            Function1 function14 = value$iv = (Function1)function12;
            $this$cache$iv3 = $composer;
            boolean invalid$iv42 = $composer.changedInstance((Object)$editor);
            it$iv2 = $this$cache$iv3.rememberedValue();
            if (invalid$iv42 || it$iv2 == Composer.Companion.getEmpty()) {
                Function1 function15 = function14;
                String invalid$iv42 = string2;
                it$iv2 = object9;
                function0 = (KFunction)new Function0<Unit>($editor){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((AppearanceEditorState)((CallableReference)this).receiver).closePicker();
                    }
                };
                object9 = it$iv2;
                string2 = invalid$iv42;
                function14 = function15;
                value$iv = function0;
                $this$cache$iv3.updateRememberedValue((Object)value$iv);
                function1 = value$iv;
            } else {
                function1 = value$iv;
            }
            value$iv = (KFunction)function1;
            ColorPickerModalKt.ColorPickerModal((Integer)object9, string2, (Function1<? super String, Unit>)function14, (Function0<Unit>)((Function0)value$iv), $composer, 0);
            MutableState mutableState2 = showRemoteFrames$delegate;
            State state2 = (State)mutableState2;
            if (((Boolean)state2.getValue()).booleanValue()) {
                Composer composer2;
                Function1 function16;
                $composer.startReplaceGroup(1415064454);
                $this$cache$iv3 = $composer;
                boolean invalid$iv5 = $composer.changed((Object)showRemoteFrames$delegate);
                it$iv2 = $this$cache$iv3.rememberedValue();
                if (invalid$iv5 || it$iv2 == Composer.Companion.getEmpty()) {
                    value$iv = () -> AppearanceModalKt.AppearanceModal$lambda$1$9$0(showRemoteFrames$delegate);
                    $this$cache$iv3.updateRememberedValue((Object)value$iv);
                    function16 = value$iv;
                } else {
                    function16 = value$iv;
                }
                value$iv = (Function0)function16;
                Object object10 = value$iv;
                $this$cache$iv3 = $composer;
                invalid$iv5 = $composer.changedInstance((Object)$editor) | $composer.changed((Object)showRemoteFrames$delegate);
                it$iv2 = $this$cache$iv3.rememberedValue();
                if (invalid$iv5 || it$iv2 == Composer.Companion.getEmpty()) {
                    void var3_8;
                    it$iv2 = object10;
                    object10 = it$iv2;
                    value$iv = arg_0 -> AppearanceModalKt.AppearanceModal$lambda$1$10$0((AppearanceEditorState)var3_8, showRemoteFrames$delegate, arg_0);
                    $this$cache$iv3.updateRememberedValue((Object)value$iv);
                    composer2 = value$iv;
                } else {
                    composer2 = composer;
                }
                composer = (Function1)composer2;
                RemoteFramesDialogKt.RemoteFramesDialog((Function0<Unit>)object10, (Function1<? super String, Unit>)composer, $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(917475032);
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
    private static final Unit AppearanceModal$lambda$2(boolean $visible, User $user, AppearanceEditorState $editor, boolean $saving, boolean $avatarLoading, String $error, AppearanceCallbacks $callbacks, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AppearanceModalKt.AppearanceModal($visible, (User)var1_1, (AppearanceEditorState)var2_2, (boolean)var3_3, $avatarLoading, $error, $callbacks, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PreviewPane$lambda$0$0$0$0(AppearanceEditorState $editor, AppearanceCallbacks $callbacks) {
        void var1_1;
        AppearanceEditorState appearanceEditorState;
        $editor.focus(AppearanceZone.Photo, 0, 0);
        appearanceEditorState.activate(false, (AppearanceCallbacks)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PreviewPane$lambda$1(User $user, AppearanceEditorState $editor, AppearanceLayout $layout, AppearanceCursor $cursor, boolean $avatarLoading, String $error, AppearanceCallbacks $callbacks, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AppearanceModalKt.PreviewPane($user, (AppearanceEditorState)var1_1, (AppearanceLayout)var2_2, (AppearanceCursor)var3_3, $avatarLoading, $error, $callbacks, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object FramesPane$lambda$1$0$0$0(int n, AppearanceControl control) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)control, (String)"control");
        return var1_1.getId();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FramesPane$lambda$1$0$0(AppearanceLayout $layout, AppearanceCursor $cursor, User $user, AppearanceEditorState $editor, LazyGridScope $this$LazyVerticalGrid) {
        void var3_3;
        void var2_2;
        void var1_1;
        AppearanceLayout appearanceLayout;
        AppearanceLayout items$iv;
        void $this$itemsIndexed_u24default$iv;
        Intrinsics.checkNotNullParameter((Object)$this$LazyVerticalGrid, (String)"$this$LazyVerticalGrid");
        $layout = ((AppearanceLayout)$layout).getFrames();
        Function2 key$iv = AppearanceModalKt::FramesPane$lambda$1$0$0$0;
        $this$itemsIndexed_u24default$iv.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>(key$iv, (List)((Object)items$iv)){
            private /* synthetic */ Function2 $key;
            private /* synthetic */ List $items;
            {
                void var2_2;
                void var1_1;
                this.$key = var1_1;
                this.$items = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                return this.$key.invoke((Object)index, this.$items.get((int)var1_1));
            }
        } : null, null, (Function1)new Function1<Integer, Object>((List)((Object)items$iv)){
            private /* synthetic */ List $items;
            {
                void var1_1;
                this.$items = var1_1;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                this.$items.get((int)var1_1);
                return null;
            }
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)-1942245546, (boolean)true, (Object)new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>((List)((Object)appearanceLayout), (AppearanceCursor)var1_1, (User)var2_2, (AppearanceEditorState)var3_3){
            private /* synthetic */ List $items;
            private /* synthetic */ AppearanceCursor $cursor$inlined;
            private /* synthetic */ User $user$inlined;
            private /* synthetic */ AppearanceEditorState $editor$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$cursor$inlined = appearanceCursor;
                this.$user$inlined = user;
                this.$editor$inlined = appearanceEditorState;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=-1942245546, startOffset=33345, endOffset=33387)
            private void invoke(LazyGridItemScope $this$items2, int it2, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                }
                if (($changed & 0x30) == 0) {
                    $dirty |= $composer.changed(it2) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var2_4;
                    void var1_2;
                    Object object;
                    void $this$cache$iv;
                    void $changed2;
                    void control;
                    void $composer2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)-1942245546, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:721)");
                    }
                    int $this$items2 = 0xE & $dirty | 0x70 & $dirty;
                    Composer it2 = $composer;
                    $composer = (AppearanceControl)this.$items.get(it2);
                    int index2 = it2;
                    $composer2.startReplaceGroup(695669879);
                    void v0 = control;
                    boolean bl = this.$cursor$inlined.getZone() == AppearanceZone.Frames && this.$cursor$inlined.getCol() == index2;
                    String string2 = this.$user$inlined.getAvatar();
                    Object object2 = this.$editor$inlined.getDraft();
                    Modifier modifier = (Modifier)Modifier.Companion;
                    control = $composer2;
                    boolean invalid$iv = $composer2.changedInstance((Object)this.$editor$inlined) | (($changed2 & 0x70 ^ 0x30) > 32 && $composer2.changed(index2) || ($changed2 & 0x30) == 32);
                    Object it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Modifier modifier2 = modifier;
                        it$iv = object2;
                        String string3 = string2;
                        boolean bl2 = bl;
                        void var9_13 = v0;
                        Function0 index2 = (Function0)new Function0<Unit>(this.$editor$inlined, index2){
                            private /* synthetic */ AppearanceEditorState $editor;
                            private /* synthetic */ int $index;
                            {
                                void var2_2;
                                void var1_1;
                                this.$editor = var1_1;
                                this.$index = var2_2;
                            }

                            private void invoke() {
                                this.$editor.focus(AppearanceZone.Frames, 0, this.$index);
                                this.$editor.activate(false, new AppearanceCallbacks((Function1<? super ProfileAppearance, Unit>)((Function1)FramesPane.2.1.1.2.1.1.INSTANCE), (Function0<Unit>)((Function0)FramesPane.2.1.1.2.1.2.INSTANCE), (Function0<Unit>)((Function0)FramesPane.2.1.1.2.1.3.INSTANCE)));
                            }
                        };
                        v0 = var9_13;
                        bl = bl2;
                        string2 = string3;
                        object2 = it$iv;
                        modifier = modifier2;
                        Function0 value$iv = index2;
                        var3_5.updateRememberedValue((Object)value$iv);
                        object = value$iv;
                    } else {
                        object = it$iv;
                    }
                    var3_5 = (Function0)object;
                    AppearanceControlsKt.FrameCard((AppearanceControl)v0, bl, string2, (ProfileAppearance)object2, modifier, (Function0<Unit>)var3_5, (Composer)$composer2, 0x6000 | 0xE & var1_2 >> 6 | ProfileAppearance.$stable << 9);
                    var2_4.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        return;
                    }
                } else {
                    var3_5.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FramesPane$lambda$2(User $user, AppearanceEditorState $editor, AppearanceLayout $layout, AppearanceCursor $cursor, boolean $busy, Function0 $onRemoteFrames, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AppearanceModalKt.FramesPane($user, (AppearanceEditorState)var1_1, (AppearanceLayout)var2_2, (AppearanceCursor)var3_3, $busy, (Function0<Unit>)$onRemoteFrames, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ControlsPane$lambda$0$0$1$0$0$0$0(AppearanceEditorState $editor, int $currentRow, int $col, boolean $busy, AppearanceCallbacks $callbacks) {
        void var3_3;
        AppearanceEditorState appearanceEditorState;
        void var2_2;
        void var1_1;
        $editor.focus(AppearanceZone.Controls, (int)var1_1, (int)var2_2);
        appearanceEditorState.activate((boolean)var3_3, $callbacks);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=516505913, startOffset=9369, endOffset=9932)
    private static final Unit ControlsPane$lambda$0$0$1$0(List $controls, AppearanceCursor $cursor, int $currentRow, AppearanceEditorState $editor, boolean $busy, AppearanceCallbacks $callbacks, FlowRowScope $this$FlowRow, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$FlowRow, (String)"$this$FlowRow");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Iterable iterable;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)516505913, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.appearance.ControlsPane.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppearanceModal.kt:191)");
            }
            Iterable $this$forEachIndexed$iv = $controls;
            int index$iv = 0;
            iterable = iterable.iterator();
            while (iterable.hasNext()) {
                Object object;
                void $this$cache$iv;
                Composer control;
                int n;
                Object item$iv = iterable.next();
                if ((n = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (AppearanceControl)item$iv;
                int col2 = n;
                Object object2 = control;
                boolean bl = $cursor.getZone() == AppearanceZone.Controls && $cursor.getRow() == $currentRow && $cursor.getCol() == col2;
                control = $composer;
                boolean invalid$iv = $composer.changedInstance((Object)$editor) | $composer.changed($currentRow) | $composer.changed(col2) | $composer.changed($busy) | $composer.changedInstance((Object)$callbacks);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    boolean bl2 = bl;
                    it$iv = object2;
                    Function0 col2 = () -> AppearanceModalKt.ControlsPane$lambda$0$0$1$0$0$0$0($editor, $currentRow, col2, $busy, $callbacks);
                    object2 = it$iv;
                    bl = bl2;
                    Function0 value$iv = col2;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                Function0 function0 = (Function0)object;
                AppearanceControlsKt.ChipControl((AppearanceControl)object2, bl, (Function0<Unit>)function0, null, $composer, AppearanceControl.$stable, 8);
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
    private static final Unit ControlsPane$lambda$1(AppearanceEditorState $editor, AppearanceLayout $layout, AppearanceCursor $cursor, boolean $busy, AppearanceCallbacks $callbacks, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AppearanceModalKt.ControlsPane($editor, (AppearanceLayout)var1_1, (AppearanceCursor)var2_2, (boolean)var3_3, $callbacks, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FooterBar$lambda$0$1$0$0(AppearanceEditorState $editor, int $col, boolean $busy, AppearanceCallbacks $callbacks) {
        void var3_3;
        void var2_2;
        AppearanceEditorState appearanceEditorState;
        void var1_1;
        $editor.focus(AppearanceZone.Footer, 0, (int)var1_1);
        appearanceEditorState.activate((boolean)var2_2, (AppearanceCallbacks)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FooterBar$lambda$1(AppearanceEditorState $editor, AppearanceLayout $layout, AppearanceCursor $cursor, boolean $busy, AppearanceCallbacks $callbacks, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AppearanceModalKt.FooterBar($editor, (AppearanceLayout)var1_1, (AppearanceCursor)var2_2, (boolean)var3_3, $callbacks, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }
}

