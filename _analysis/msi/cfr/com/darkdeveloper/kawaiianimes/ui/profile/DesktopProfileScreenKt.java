/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListItemInfo
 *  androidx.compose.foundation.lazy.LazyListLayoutInfo
 *  androidx.compose.foundation.lazy.LazyListScope
 *  androidx.compose.foundation.lazy.LazyListState
 *  androidx.compose.foundation.lazy.LazyListStateKt
 *  androidx.compose.material.icons.Icons$AutoMirrored$Filled
 *  androidx.compose.material.icons.automirrored.filled.ExitToAppKt
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.IntState
 *  androidx.compose.runtime.MutableIntState
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotIntStateKt
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.SolidColor
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.unit.Dp
 *  androidx.lifecycle.compose.FlowExtKt
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  io.github.vinceglb.filekit.FileKit
 *  io.github.vinceglb.filekit.PlatformFile
 *  io.github.vinceglb.filekit.PlatformFile_nonWebKt
 *  io.github.vinceglb.filekit.dialogs.FileKitKt
 *  io.github.vinceglb.filekit.dialogs.FileKitType
 *  io.github.vinceglb.filekit.dialogs.FileKitType$Image
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.EmptyCoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Intrinsics$Kotlin
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KFunction
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ExitToAppKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.compose.FlowExtKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasDecorKt;
import com.darkdeveloper.kawaiianimes.ui.components.ConfirmContent;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopConfirmModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.components.RailFocusKt;
import com.darkdeveloper.kawaiianimes.ui.profile.AppearanceEditState;
import com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$DesktopProfileScreenKt;
import com.darkdeveloper.kawaiianimes.ui.profile.DeviceRow;
import com.darkdeveloper.kawaiianimes.ui.profile.DevicesCursor;
import com.darkdeveloper.kawaiianimes.ui.profile.DevicesLogic;
import com.darkdeveloper.kawaiianimes.ui.profile.EditState;
import com.darkdeveloper.kawaiianimes.ui.profile.PremiumDevicesModalKt;
import com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionUiState;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileAction;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileActions;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileCursor;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileEditModalKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileGrid;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileHeroKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileLibrary;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileLibraryKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileLibraryStats;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileMove;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileNavigation;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileOnboardingKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfilePremiumCardKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreenKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileShelf;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileText;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileUiState;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceCallbacks;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceEditorState;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceModalKt;
import io.github.vinceglb.filekit.FileKit;
import io.github.vinceglb.filekit.PlatformFile;
import io.github.vinceglb.filekit.PlatformFile_nonWebKt;
import io.github.vinceglb.filekit.dialogs.FileKitKt;
import io.github.vinceglb.filekit.dialogs.FileKitType;
import java.lang.constant.Constable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000h\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\u001a/\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\t\u001a?\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\u0013\u001a\b\u0010\u0014\u001a\u00020\u0015H\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u00a8\u0006\u0016\u00b2\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u008e\u0002\u00b2\u0006\n\u0010!\u001a\u00020 X\u008a\u008e\u0002\u00b2\u0006\n\u0010\"\u001a\u00020 X\u008a\u008e\u0002\u00b2\u0006\n\u0010#\u001a\u00020 X\u008a\u008e\u0002\u00b2\u0006\n\u0010$\u001a\u00020%X\u008a\u008e\u0002\u00b2\u0006\n\u0010&\u001a\u00020'X\u008a\u008e\u0002"}, d2={"LogoutAccent", "Landroidx/compose/ui/graphics/Color;", "J", "DesktopProfileScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;", "navigation", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileNavigation;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileNavigation;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ProfileContent", "state", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileUiState;", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileNavigation;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileUiState;Lcom/darkdeveloper/kawaiianimes/domain/model/User;Landroidx/compose/runtime/Composer;I)V", "logoutContent", "Lcom/darkdeveloper/kawaiianimes/ui/components/ConfirmContent;", "KawaiiAnimesKMP:composeApp", "editState", "Lcom/darkdeveloper/kawaiianimes/ui/profile/EditState;", "premiumSession", "Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionUiState;", "appearanceState", "Lcom/darkdeveloper/kawaiianimes/ui/profile/AppearanceEditState;", "cursor", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor;", "confirmLogout", "", "logoutConfirmFocused", "devicesOpen", "benefitsOpen", "selectedBenefit", "", "devicesCursor", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DevicesCursor;"})
@SourceDebugExtension(value={"SMAP\nDesktopProfileScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileScreenKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 13 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,359:1\n70#2:360\n67#2,9:361\n77#2:395\n70#2:537\n67#2,9:538\n77#2:633\n81#3,6:370\n88#3,6:385\n96#3:394\n81#3,6:547\n88#3,6:562\n96#3:632\n402#4,9:376\n411#4,3:391\n402#4,9:553\n411#4:568\n412#4,2:630\n75#5:396\n869#6:397\n866#6,6:398\n1047#7,3:404\n1050#7,3:408\n1047#7,6:411\n1047#7,6:417\n1047#7,6:423\n1047#7,6:429\n1047#7,6:435\n1047#7,6:441\n1047#7,6:447\n1047#7,6:453\n1047#7,6:459\n1047#7,6:465\n1047#7,6:471\n1047#7,6:477\n1047#7,6:483\n1047#7,6:489\n1047#7,6:495\n1047#7,6:501\n1047#7,6:507\n1047#7,6:513\n1047#7,6:519\n1047#7,6:525\n1047#7,6:531\n1047#7,6:570\n1047#7,6:576\n1047#7,6:582\n1047#7,6:588\n1047#7,6:594\n1047#7,6:600\n1047#7,6:606\n1047#7,6:612\n1047#7,6:618\n1047#7,6:624\n1047#7,6:660\n1047#7,6:666\n1047#7,6:672\n1047#7,6:678\n1047#7,6:684\n1047#7,6:690\n867#8:407\n142#9:569\n85#10:634\n85#10:635\n85#10:636\n85#10:637\n85#10:638\n117#10,2:639\n85#10:641\n117#10,2:642\n85#10:644\n117#10,2:645\n85#10:647\n117#10,2:648\n85#10:650\n117#10,2:651\n85#10:656\n117#10,2:657\n78#11:653\n111#11,2:654\n1#12:659\n2208#13,3:696\n*S KotlinDebug\n*F\n+ 1 DesktopProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileScreenKt\n*L\n66#1:360\n66#1:361,9\n66#1:395\n258#1:537\n258#1:538,9\n258#1:633\n66#1:370,6\n66#1:385,6\n66#1:394\n258#1:547,6\n258#1:562,6\n258#1:632\n66#1:376,9\n66#1:391,3\n258#1:553,9\n258#1:568\n258#1:630,2\n81#1:396\n82#1:397\n82#1:398,6\n82#1:404,3\n82#1:408,3\n86#1:411,6\n89#1:417,6\n90#1:423,6\n91#1:429,6\n92#1:435,6\n94#1:441,6\n95#1:447,6\n96#1:453,6\n97#1:459,6\n98#1:465,6\n99#1:471,6\n100#1:477,6\n101#1:483,6\n106#1:489,6\n109#1:495,6\n110#1:501,6\n111#1:507,6\n132#1:513,6\n133#1:519,6\n134#1:525,6\n262#1:531,6\n264#1:570,6\n312#1:576,6\n313#1:582,6\n329#1:588,6\n333#1:594,6\n334#1:600,6\n335#1:606,6\n337#1:612,6\n341#1:618,6\n345#1:624,6\n272#1:660,6\n278#1:666,6\n273#1:672,6\n277#1:678,6\n288#1:684,6\n299#1:690,6\n82#1:407\n264#1:569\n59#1:634\n78#1:635\n79#1:636\n80#1:637\n94#1:638\n94#1:639,2\n95#1:641\n95#1:642,2\n96#1:644\n96#1:645,2\n97#1:647\n97#1:648,2\n98#1:650\n98#1:651,2\n101#1:656\n101#1:657,2\n99#1:653\n99#1:654,2\n292#1:696,3\n*E\n"})
public final class DesktopProfileScreenKt {
    private static final long LogoutAccent = ColorKt.Color((long)4293874512L);

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1306554603, startOffset=2762, endOffset=3636)
    public static final void DesktopProfileScreen(ProfileViewModel viewModel, ProfileNavigation navigation2, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
        Intrinsics.checkNotNullParameter((Object)navigation2, (String)"navigation");
        $composer = $composer.startRestartGroup(-1306554603);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)navigation2) : $composer.changedInstance((Object)navigation2)) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Brush brush;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1306554603, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.DesktopProfileScreen (DesktopProfileScreen.kt:57)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            User user = DesktopProfileScreenKt.DesktopProfileScreen$lambda$0((State<ProfileUiState>)state$delegate).getUser();
            if (!(DesktopProfileScreenKt.DesktopProfileScreen$lambda$0((State<ProfileUiState>)state$delegate).isLoading() || DesktopProfileScreenKt.DesktopProfileScreen$lambda$0((State<ProfileUiState>)state$delegate).isLoggedIn() && user != null)) {
                Object[] objectArray = new Color[2];
                Object[] objectArray2 = objectArray;
                objectArray[0] = Color.box-impl((long)ColorKt.Color((long)4279968832L));
                objectArray2[1] = Color.box-impl((long)ColorKt.Color((long)4278782220L));
                brush = Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (float)0.0f, (float)0.0f, (int)0, (int)14, null);
            } else {
                brush = (Brush)new SolidColor(ColorKt.Color((long)4278782220L), null);
            }
            Brush background = brush;
            background = BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)background, null, (float)0.0f, (int)6, null);
            Composer $composer$iv = $composer;
            Alignment alignment = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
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
            BoxScope $this$DesktopProfileScreen_u24lambda_u241 = (BoxScope)BoxScopeInstance.INSTANCE;
            ChristmasDecorKt.ChristmasBethlehemSky($this$DesktopProfileScreen_u24lambda_u241.matchParentSize((Modifier)Modifier.Companion), 0.0f, (Composer)$composer2, 0, 2);
            if (DesktopProfileScreenKt.DesktopProfileScreen$lambda$0((State<ProfileUiState>)state$delegate).isLoading()) {
                $composer2.startReplaceGroup(1550310732);
                long l = Color.Companion.getWhite-0d7_KjU();
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)$this$DesktopProfileScreen_u24lambda_u241.align((Modifier)Modifier.Companion, Alignment.Companion.getCenter()), (long)l, (float)0.0f, (long)0L, (int)0, (float)0.0f, (Composer)$composer2, (int)48, (int)60);
                $composer2.endReplaceGroup();
            } else if (DesktopProfileScreenKt.DesktopProfileScreen$lambda$0((State<ProfileUiState>)state$delegate).isLoggedIn() && user != null) {
                $composer2.startReplaceGroup(1547003559);
                $composer2.startMovableGroup(-1612553506, (Object)user.getId());
                DesktopProfileScreenKt.ProfileContent(viewModel, navigation2, DesktopProfileScreenKt.DesktopProfileScreen$lambda$0((State<ProfileUiState>)state$delegate), user, (Composer)$composer2, ProfileViewModel.$stable | 0xE & $dirty | 0x70 & $dirty | ProfileUiState.$stable << 6 | User.$stable << 9);
                $composer2.endMovableGroup();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1612550697);
                ProfileOnboardingKt.ProfileOnboarding(navigation2.getOnLogin(), navigation2.getOnRegister(), (Composer)$composer2, 0);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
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
            ProfileViewModel profileViewModel;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopProfileScreenKt.DesktopProfileScreen$lambda$2(profileViewModel, (ProfileNavigation)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-711686475, startOffset=3658, endOffset=16284)
    private static final void ProfileContent(ProfileViewModel viewModel, ProfileNavigation navigation2, ProfileUiState state2, User user, Composer $composer, int $changed) {
        ScopeUpdateScope scopeUpdateScope;
        $composer = $composer.startRestartGroup(-711686475);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)navigation2) : $composer.changedInstance((Object)navigation2)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= (($changed & 0x200) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= (($changed & 0x1000) == 0 ? $composer.changed((Object)user) : $composer.changedInstance((Object)user)) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            Object object;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            Object object6;
            Object object7;
            Object object8;
            Object object9;
            Object object10;
            KFunction kFunction;
            Object object11;
            Object object12;
            Object object13;
            Function1 $this$cache$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            KFunction kFunction2;
            KFunction kFunction3;
            KFunction kFunction4;
            KFunction kFunction5;
            KFunction kFunction6;
            KFunction value$iv;
            KFunction kFunction7;
            Composer $this$cache$iv2;
            Object object14;
            Object object15;
            Object object16;
            Object object17;
            Function2 function2;
            Constable constable;
            Composer $this$cache$iv3;
            Object object18;
            Object object19;
            Function2 $this$cache$iv4;
            Object object20;
            MutableIntState value$iv2;
            void $this$cache$iv422;
            Object object21;
            MutableIntState $this$cache$iv322;
            Object object22;
            Object object23;
            Object object24;
            Object object25;
            Object object26;
            List<ProfileAction> list;
            List $this$cache$iv5;
            List<ProfileShelf> list2;
            List $this$cache$iv6;
            Object object27;
            List $this$cache$iv7;
            ProfileLibrary profileLibrary;
            Object object28;
            Object value$iv3;
            void $this$cache$iv8;
            CoroutineScope coroutineScope;
            Object object29;
            Composer $composer$iv;
            void this_$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-711686475, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ProfileContent (DesktopProfileScreen.kt:76)");
            }
            State editState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getEditState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            State premiumSession$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getPremiumSession(), null, null, null, (Composer)$composer, (int)0, (int)7);
            State appearanceState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getAppearanceState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            CompositionLocal compositionLocal = (CompositionLocal)RailFocusKt.getLocalFocusNavigationRail();
            Composer composer = $composer;
            List<ProfileAnimeItem> list3 = composer.consume((CompositionLocal)this_$iv);
            Function0 leaveToRail = (Function0)list3;
            Object composer$iv = $composer$iv = $composer;
            Object $this$cache$iv$iv = $composer$iv;
            Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                CoroutineScope value$iv$iv = EffectsKt.createCompositionCoroutineScope((CoroutineContext)((CoroutineContext)EmptyCoroutineContext.INSTANCE), (Composer)composer$iv);
                $this$cache$iv$iv.updateRememberedValue((Object)value$iv$iv);
                object29 = value$iv$iv;
            } else {
                object29 = it$iv$iv;
            }
            CoroutineScope coroutineScope2 = coroutineScope = (CoroutineScope)object29;
            CoroutineScope scope = coroutineScope;
            LazyListState listState = LazyListStateKt.rememberLazyListState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
            boolean premium = user.isPremium() > 0;
            list3 = state2.getFavorites();
            composer$iv = state2.getWatching();
            $this$cache$iv$iv = state2.getViews();
            List<ProfileAnimeItem> list4 = state2.getWatchLater();
            it$iv$iv = $composer;
            boolean invalid$iv = $composer.changed(list3) | $composer.changed(composer$iv) | $composer.changed($this$cache$iv$iv) | $composer.changed(list4);
            Object it$iv = $this$cache$iv8.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                value$iv3 = new ProfileLibrary(state2.getFavorites(), state2.getWatching(), state2.getViews(), state2.getWatchLater());
                $this$cache$iv8.updateRememberedValue(value$iv3);
                object28 = value$iv3;
            } else {
                object28 = it$iv;
            }
            ProfileLibrary library = profileLibrary = (ProfileLibrary)object28;
            $this$cache$iv$iv = $composer;
            boolean invalid$iv22 = $composer.changed((Object)library);
            Object it$iv2 = $this$cache$iv7.rememberedValue();
            if (invalid$iv22 || it$iv2 == Composer.Companion.getEmpty()) {
                ProfileLibraryStats value$iv4 = ProfileScreenKt.calculateLibraryStats(library.getFavorites(), library.getWatching(), library.getCompleted(), library.getWatchLater());
                $this$cache$iv7.updateRememberedValue(value$iv4);
                object27 = value$iv4;
            } else {
                object27 = it$iv2;
            }
            composer$iv = (ProfileLibraryStats)object27;
            ProfileLibraryStats stats = composer$iv;
            Composer invalid$iv22 = $composer;
            boolean invalid$iv32 = $composer.changed((Object)library);
            List<ProfileShelf> it$iv3 = $this$cache$iv6.rememberedValue();
            if (invalid$iv32 || it$iv3 == Composer.Companion.getEmpty()) {
                List<ProfileShelf> value$iv5 = library.getShelves();
                $this$cache$iv6.updateRememberedValue(value$iv5);
                list2 = value$iv5;
            } else {
                list2 = it$iv3;
            }
            List shelves = $this$cache$iv7 = (List)list2;
            Composer invalid$iv32 = $composer;
            boolean invalid$iv42 = $composer.changed(premium);
            List<ProfileAction> it$iv4 = $this$cache$iv5.rememberedValue();
            if (invalid$iv42 || it$iv4 == Composer.Companion.getEmpty()) {
                List<ProfileAction> value$iv6 = ProfileActions.visible(premium);
                $this$cache$iv5.updateRememberedValue(value$iv6);
                list = value$iv6;
            } else {
                list = it$iv4;
            }
            List actions2 = $this$cache$iv6 = (List)list;
            Composer invalid$iv42 = $composer;
            invalid$iv = $composer.changed((Object)actions2) | $composer.changed((Object)shelves) | $composer.changed(premium);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                value$iv3 = ProfileGrid.rowSizes(actions2.size() + (premium ? 0 : 1), shelves);
                $this$cache$iv.updateRememberedValue(value$iv3);
                object26 = value$iv3;
            } else {
                object26 = it$iv;
            }
            List sizes = $this$cache$iv5 = (List)object26;
            Composer $this$cache$iv9 = $composer;
            Object it$iv5 = $this$cache$iv9.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)ProfileCursor.Companion.getStart(), null, (int)2, null);
                $this$cache$iv9.updateRememberedValue(value$iv3);
                object25 = value$iv3;
            } else {
                object25 = it$iv5;
            }
            MutableState cursor$delegate = $this$cache$iv = (MutableState)object25;
            Composer $this$cache$iv10 = $composer;
            Object it$iv222 = $this$cache$iv10.rememberedValue();
            if (it$iv222 == Composer.Companion.getEmpty()) {
                MutableState value$iv7 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv10.updateRememberedValue((Object)value$iv7);
                object24 = value$iv7;
            } else {
                object24 = it$iv222;
            }
            $this$cache$iv9 = (MutableState)object24;
            MutableState confirmLogout$delegate = $this$cache$iv9;
            Composer $this$cache$iv11 = $composer;
            Object it$iv6 = $this$cache$iv11.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                MutableState value$iv8 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv11.updateRememberedValue((Object)value$iv8);
                object23 = value$iv8;
            } else {
                object23 = it$iv6;
            }
            $this$cache$iv10 = (MutableState)object23;
            MutableState logoutConfirmFocused$delegate = $this$cache$iv10;
            Composer $this$cache$iv222 = $composer;
            Object it$iv7 = $this$cache$iv222.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                MutableState value$iv9 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv222.updateRememberedValue((Object)value$iv9);
                object22 = value$iv9;
            } else {
                object22 = it$iv7;
            }
            $this$cache$iv11 = (MutableState)object22;
            MutableState devicesOpen$delegate = $this$cache$iv11;
            int $this$cache$iv222 = user.getId();
            it$iv6 = $composer;
            boolean invalid$iv52 = $composer.changed($this$cache$iv222);
            Object it$iv8 = $this$cache$iv322.rememberedValue();
            if (invalid$iv52 || it$iv8 == Composer.Companion.getEmpty()) {
                MutableState value$iv10 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv322.updateRememberedValue((Object)value$iv10);
                object21 = value$iv10;
            } else {
                object21 = it$iv8;
            }
            it$iv222 = (MutableState)object21;
            MutableState benefitsOpen$delegate = it$iv222;
            int it$iv222 = user.getId();
            Composer invalid$iv52 = $composer;
            boolean invalid$iv6 = $composer.changed(it$iv222);
            Object it$iv9 = $this$cache$iv422.rememberedValue();
            if (invalid$iv6 || it$iv9 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotIntStateKt.mutableIntStateOf((int)0);
                $this$cache$iv422.updateRememberedValue((Object)value$iv2);
                object20 = value$iv2;
            } else {
                object20 = it$iv9;
            }
            MutableIntState selectedBenefit$delegate = $this$cache$iv322 = (MutableIntState)object20;
            int $this$cache$iv322 = user.getId();
            boolean $this$cache$iv422 = DesktopProfileScreenKt.ProfileContent$lambda$2((State<AppearanceEditState>)appearanceState$delegate).getOpen();
            it$iv8 = $composer;
            boolean invalid$iv622 = $composer.changed($this$cache$iv322) | $composer.changed(premium) | $composer.changed($this$cache$iv422);
            Object it$iv10 = $this$cache$iv4.rememberedValue();
            if (invalid$iv622 || it$iv10 == Composer.Companion.getEmpty()) {
                boolean bl = premium;
                AppearanceEditorState value$iv11 = new AppearanceEditorState(user, bl, bl);
                $this$cache$iv4.updateRememberedValue((Object)value$iv11);
                object19 = value$iv11;
            } else {
                object19 = it$iv10;
            }
            AppearanceEditorState editor = invalid$iv6 = (AppearanceEditorState)object19;
            Composer $this$cache$iv12 = $composer;
            Object it$iv11 = $this$cache$iv12.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)new DevicesCursor(0, null, false, 7), null, (int)2, null);
                $this$cache$iv12.updateRememberedValue((Object)value$iv2);
                object18 = value$iv2;
            } else {
                object18 = it$iv11;
            }
            MutableState devicesCursor$delegate = $this$cache$iv422 = (MutableState)object18;
            ProfileCursor safeCursor = ProfileGrid.clamp(DesktopProfileScreenKt.ProfileContent$lambda$9((MutableState<ProfileCursor>)cursor$delegate), sizes);
            boolean modalOpen = DesktopProfileScreenKt.ProfileContent$lambda$12((MutableState<Boolean>)confirmLogout$delegate) || DesktopProfileScreenKt.ProfileContent$lambda$0((State<EditState>)editState$delegate).isEditing() || DesktopProfileScreenKt.ProfileContent$lambda$2((State<AppearanceEditState>)appearanceState$delegate).getOpen() || DesktopProfileScreenKt.ProfileContent$lambda$18((MutableState<Boolean>)devicesOpen$delegate) || DesktopProfileScreenKt.ProfileContent$lambda$21((MutableState<Boolean>)benefitsOpen$delegate);
            Integer n = user.getId();
            Composer invalid$iv622 = $composer;
            boolean invalid$iv7 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv10 = $this$cache$iv3.rememberedValue();
            if (invalid$iv7 || it$iv10 == Composer.Companion.getEmpty()) {
                constable = n;
                function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(viewModel, null){
                    private int label;
                    private /* synthetic */ ProfileViewModel $viewModel;
                    {
                        void var2_2;
                        void var1_1;
                        this.$viewModel = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.$viewModel.refreshProfileAppearance();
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
                n = constable;
                Function2 value$iv12 = function2;
                $this$cache$iv3.updateRememberedValue((Object)value$iv12);
                object17 = value$iv12;
            } else {
                object17 = it$iv10;
            }
            $this$cache$iv4 = (Function2)object17;
            EffectsKt.LaunchedEffect((Object)n, (Function2)$this$cache$iv4, (Composer)$composer, (int)0);
            Comparable<Boolean> comparable = DesktopProfileScreenKt.ProfileContent$lambda$12((MutableState<Boolean>)confirmLogout$delegate);
            $this$cache$iv3 = $composer;
            it$iv10 = $this$cache$iv3.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                constable = comparable;
                function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((MutableState<Boolean>)logoutConfirmFocused$delegate, null){
                    private int label;
                    private /* synthetic */ MutableState<Boolean> $logoutConfirmFocused$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$logoutConfirmFocused$delegate = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        DesktopProfileScreenKt.access$ProfileContent$lambda$16(this.$logoutConfirmFocused$delegate, false);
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
                comparable = constable;
                Function2 value$iv13 = function2;
                $this$cache$iv3.updateRememberedValue((Object)value$iv13);
                object16 = value$iv13;
            } else {
                object16 = it$iv10;
            }
            $this$cache$iv4 = (Function2)object16;
            EffectsKt.LaunchedEffect((Object)comparable, (Function2)$this$cache$iv4, (Composer)$composer, (int)0);
            Comparable<Boolean> comparable2 = premium;
            $this$cache$iv3 = $composer;
            invalid$iv = $composer.changed(premium) | $composer.changed((Object)benefitsOpen$delegate);
            it$iv10 = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv10 == Composer.Companion.getEmpty()) {
                constable = comparable2;
                function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(premium, (MutableState<Boolean>)benefitsOpen$delegate, null){
                    private int label;
                    private /* synthetic */ boolean $premium;
                    private /* synthetic */ MutableState<Boolean> $benefitsOpen$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$premium = var1_1;
                        this.$benefitsOpen$delegate = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        if (!this.$premium) {
                            DesktopProfileScreenKt.access$ProfileContent$lambda$22(this.$benefitsOpen$delegate, false);
                        }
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
                comparable2 = constable;
                Function2 value$iv14 = function2;
                $this$cache$iv3.updateRememberedValue((Object)value$iv14);
                object15 = value$iv14;
            } else {
                object15 = it$iv10;
            }
            $this$cache$iv4 = (Function2)object15;
            EffectsKt.LaunchedEffect((Object)comparable2, (Function2)$this$cache$iv4, (Composer)$composer, (int)0);
            Integer n2 = safeCursor.getRow();
            $this$cache$iv3 = $composer;
            invalid$iv = $composer.changedInstance((Object)safeCursor) | $composer.changed((Object)listState);
            it$iv10 = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv10 == Composer.Companion.getEmpty()) {
                constable = n2;
                function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(safeCursor, listState, null){
                    private int I$0;
                    private int I$1;
                    private Object L$0;
                    private Object L$1;
                    private int label;
                    private /* synthetic */ ProfileCursor $safeCursor;
                    private /* synthetic */ LazyListState $listState;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$safeCursor = var1_1;
                        this.$listState = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var6_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                var2_4 = this.$safeCursor.getRow();
                                $result = ProfileGrid.INSTANCE;
                                target = var2_4 < 2 ? var2_4 : 2 + ProfileGrid.shelfIndex(var2_4);
                                info = this.$listState.getLayoutInfo();
                                var4_6 = info.getVisibleItemsInfo();
                                var3_8 = var4_6.iterator();
                                while (var3_8.hasNext()) {
                                    element$iv = var3_8.next();
                                    var5_9 = (LazyListItemInfo)element$iv;
                                    if (!(var5_9.getIndex() == target)) continue;
                                    v0 = element$iv;
                                    ** GOTO lbl18
                                }
                                v0 = null;
lbl18:
                                // 2 sources

                                item = v0;
                                var4_7 = item == null || item.getOffset() < 0 || item.getOffset() + item.getSize() > info.getViewportEndOffset();
                                if (var4_7) {
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_5);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(var3_8);
                                    this.I$0 = var1_2;
                                    this.I$1 = 1;
                                    this.label = 1;
                                    if (LazyListState.animateScrollToItem$default((LazyListState)this.$listState, (int)target, (int)0, (Continuation)((Continuation)this), (int)2, null) == var6_3) {
                                        return var6_3;
                                    }
                                }
                                ** GOTO lbl37
                            }
                            case 1: {
                                (LazyListItemInfo)this.L$1;
                                (LazyListLayoutInfo)this.L$0;
                                ResultKt.throwOnFailure((Object)var1_1);
lbl37:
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
                n2 = constable;
                Function2 value$iv15 = function2;
                $this$cache$iv3.updateRememberedValue((Object)value$iv15);
                object14 = value$iv15;
            } else {
                object14 = it$iv10;
            }
            $this$cache$iv4 = (Function2)object14;
            EffectsKt.LaunchedEffect((Object)n2, (Function2)$this$cache$iv4, (Composer)$composer, (int)0);
            Composer value$iv15 = $composer;
            boolean invalid$iv8 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv8 || it$iv == Composer.Companion.getEmpty()) {
                value$iv = kFunction7 = (KFunction)new Function1<ProfileAppearance, Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(ProfileAppearance p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                        ((ProfileViewModel)((Object)((CallableReference)this).receiver)).saveAppearance((ProfileAppearance)var1_1);
                    }
                };
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                kFunction6 = value$iv;
            } else {
                kFunction6 = value$iv;
            }
            value$iv = kFunction6;
            Function1 function1 = (Function1)value$iv;
            $this$cache$iv2 = $composer;
            invalid$iv8 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv8 || it$iv == Composer.Companion.getEmpty()) {
                kFunction7 = function1;
                kFunction5 = (KFunction)new Function0<Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((ProfileViewModel)((Object)((CallableReference)this).receiver)).closeAppearance();
                    }
                };
                function1 = kFunction7;
                value$iv = kFunction5;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                kFunction4 = value$iv;
            } else {
                kFunction4 = value$iv;
            }
            value$iv = kFunction4;
            Function0 function0 = (Function0)kFunction4;
            $this$cache$iv2 = $composer;
            invalid$iv8 = $composer.changedInstance((Object)scope) | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel));
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv8 || it$iv == Composer.Companion.getEmpty()) {
                kFunction5 = function0;
                kFunction7 = function1;
                KFunction kFunction8 = (KFunction)new Function0<Unit>(scope, viewModel){
                    private /* synthetic */ CoroutineScope $scope;
                    private /* synthetic */ ProfileViewModel $viewModel;
                    {
                        void var2_2;
                        void var1_1;
                        this.$scope = var1_1;
                        this.$viewModel = var2_2;
                        super(0, Intrinsics.Kotlin.class, "chooseAvatar", "ProfileContent$chooseAvatar(Lkotlinx/coroutines/CoroutineScope;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;)V", 0);
                    }

                    private void invoke() {
                        DesktopProfileScreenKt.access$ProfileContent$chooseAvatar(this.$scope, this.$viewModel);
                    }
                };
                function1 = kFunction7;
                function0 = kFunction5;
                value$iv = kFunction8;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                kFunction3 = value$iv;
            } else {
                kFunction3 = value$iv;
            }
            value$iv = kFunction3;
            Function0 function02 = (Function0)kFunction3;
            Function0 function03 = function0;
            Function1 function12 = function1;
            AppearanceCallbacks appearanceCallbacks2 = new AppearanceCallbacks((Function1<? super ProfileAppearance, Unit>)function12, (Function0<Unit>)function03, (Function0<Unit>)function02);
            Object object30 = KeyboardFocusGuardKt.keyboardFocusGuard(SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), modalOpen, !DesktopProfileScreenKt.ProfileContent$lambda$0((State<EditState>)editState$delegate).isEditing() && editor.getPicking() == null, $composer, 6, 0);
            $this$cache$iv2 = $composer;
            invalid$iv8 = $composer.changed((Object)benefitsOpen$delegate) | $composer.changed((Object)selectedBenefit$delegate) | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel)) | $composer.changed((Object)premiumSession$delegate) | $composer.changed((Object)appearanceState$delegate) | $composer.changedInstance((Object)editor) | $composer.changed((Object)editState$delegate) | $composer.changedInstance((Object)appearanceCallbacks2) | $composer.changed(premium) | $composer.changedInstance((Object)safeCursor) | $composer.changed((Object)leaveToRail) | $composer.changedInstance((Object)sizes) | $composer.changedInstance((Object)actions2) | (($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)navigation2)) | $composer.changedInstance((Object)shelves);
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv8 || it$iv == Composer.Companion.getEmpty()) {
                constable = object30;
                function2 = (KFunction)new Function1<KeyEvent, Boolean>(editor, appearanceCallbacks2, premium, (MutableState<Boolean>)benefitsOpen$delegate, selectedBenefit$delegate, (MutableState<Boolean>)confirmLogout$delegate, viewModel, (MutableState<Boolean>)logoutConfirmFocused$delegate, (MutableState<Boolean>)devicesOpen$delegate, (State<PremiumSessionUiState>)premiumSession$delegate, (MutableState<DevicesCursor>)devicesCursor$delegate, (State<AppearanceEditState>)appearanceState$delegate, (State<EditState>)editState$delegate, safeCursor, (Function0<Unit>)leaveToRail, (List<Integer>)sizes, (MutableState<ProfileCursor>)cursor$delegate, (List<? extends ProfileAction>)actions2, navigation2, (List<ProfileShelf>)shelves){
                    private /* synthetic */ AppearanceEditorState $editor;
                    private /* synthetic */ AppearanceCallbacks $appearanceCallbacks;
                    private /* synthetic */ boolean $premium;
                    private /* synthetic */ MutableState<Boolean> $benefitsOpen$delegate;
                    private /* synthetic */ MutableIntState $selectedBenefit$delegate;
                    private /* synthetic */ MutableState<Boolean> $confirmLogout$delegate;
                    private /* synthetic */ ProfileViewModel $viewModel;
                    private /* synthetic */ MutableState<Boolean> $logoutConfirmFocused$delegate;
                    private /* synthetic */ MutableState<Boolean> $devicesOpen$delegate;
                    private /* synthetic */ State<PremiumSessionUiState> $premiumSession$delegate;
                    private /* synthetic */ MutableState<DevicesCursor> $devicesCursor$delegate;
                    private /* synthetic */ State<AppearanceEditState> $appearanceState$delegate;
                    private /* synthetic */ State<EditState> $editState$delegate;
                    private /* synthetic */ ProfileCursor $safeCursor;
                    private /* synthetic */ Function0<Unit> $leaveToRail;
                    private /* synthetic */ List<Integer> $sizes;
                    private /* synthetic */ MutableState<ProfileCursor> $cursor$delegate;
                    private /* synthetic */ List<ProfileAction> $actions;
                    private /* synthetic */ ProfileNavigation $navigation;
                    private /* synthetic */ List<ProfileShelf> $shelves;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$editor = var1_1;
                        this.$appearanceCallbacks = var2_2;
                        this.$premium = var3_3;
                        this.$benefitsOpen$delegate = $benefitsOpen$delegate;
                        this.$selectedBenefit$delegate = $selectedBenefit$delegate;
                        this.$confirmLogout$delegate = $confirmLogout$delegate;
                        this.$viewModel = $viewModel;
                        this.$logoutConfirmFocused$delegate = $logoutConfirmFocused$delegate;
                        this.$devicesOpen$delegate = $devicesOpen$delegate;
                        this.$premiumSession$delegate = $premiumSession$delegate;
                        this.$devicesCursor$delegate = $devicesCursor$delegate;
                        this.$appearanceState$delegate = $appearanceState$delegate;
                        this.$editState$delegate = $editState$delegate;
                        this.$safeCursor = $safeCursor;
                        this.$leaveToRail = $leaveToRail;
                        this.$sizes = $sizes;
                        this.$cursor$delegate = $cursor$delegate;
                        this.$actions = $actions;
                        this.$navigation = $navigation;
                        this.$shelves = $shelves;
                        super(1, Intrinsics.Kotlin.class, "handleKey", "ProfileContent$handleKey(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCallbacks;ZLandroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableState;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor;Lkotlin/jvm/functions/Function0;Ljava/util/List;Landroidx/compose/runtime/MutableState;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileNavigation;Ljava/util/List;Ljava/lang/Object;)Z", 0);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Boolean invoke-ZmokQxo(Object p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                        return DesktopProfileScreenKt.access$ProfileContent$handleKey(this.$editor, this.$appearanceCallbacks, this.$premium, this.$benefitsOpen$delegate, this.$selectedBenefit$delegate, this.$confirmLogout$delegate, this.$viewModel, this.$logoutConfirmFocused$delegate, this.$devicesOpen$delegate, this.$premiumSession$delegate, this.$devicesCursor$delegate, this.$appearanceState$delegate, this.$editState$delegate, this.$safeCursor, this.$leaveToRail, this.$sizes, this.$cursor$delegate, this.$actions, this.$navigation, this.$shelves, var1_1);
                    }
                };
                object30 = constable;
                value$iv = function2;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                kFunction2 = value$iv;
            } else {
                kFunction2 = value$iv;
            }
            value$iv = kFunction2;
            value$iv = KeyInputModifierKt.onKeyEvent((Modifier)object30, (Function1)((Function1)kFunction2));
            Composer $composer$iv2 = $composer;
            $this$cache$iv2 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv2, (boolean)false);
            leaveToRail = measurePolicy$iv;
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            measurePolicy$iv = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            Modifier compositeKeyHash$iv$iv22 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            localMap$iv$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)18.0f));
            Modifier modifier = compositeKeyHash$iv$iv22;
            LazyListState lazyListState = listState;
            Object v32 = null;
            boolean bl = false;
            Arrangement.Vertical vertical = (Arrangement.Vertical)localMap$iv$iv;
            Object v35 = null;
            Object v36 = null;
            boolean bl2 = false;
            Object v38 = null;
            Object v39 = null;
            listState = $composer2;
            boolean invalid$iv92 = $composer.changedInstance((Object)stats) | $composer.changed((Object)editState$delegate) | $composer.changedInstance((Object)safeCursor) | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel)) | (($dirty & 0x1C00) == 2048 || ($dirty & 0x1000) != 0 && $composer.changedInstance((Object)user)) | $composer.changedInstance((Object)actions2) | $composer.changed(premium) | (($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)navigation2)) | $composer.changed((Object)selectedBenefit$delegate) | $composer.changed((Object)benefitsOpen$delegate) | $composer.changedInstance((Object)library) | $composer.changedInstance((Object)shelves);
            Object it$iv12 = $this$cache$iv.rememberedValue();
            if (invalid$iv92 || it$iv12 == Composer.Companion.getEmpty()) {
                Arrangement.Vertical invalid$iv92 = vertical;
                object13 = lazyListState;
                Modifier modifier2 = modifier;
                library = arg_0 -> DesktopProfileScreenKt.ProfileContent$lambda$41$0$0(library, shelves, stats, safeCursor, viewModel, user, actions2, premium, navigation2, selectedBenefit$delegate, benefitsOpen$delegate, editState$delegate, cursor$delegate, devicesCursor$delegate, devicesOpen$delegate, confirmLogout$delegate, arg_0);
                modifier = modifier2;
                lazyListState = object13;
                v32 = null;
                bl = false;
                vertical = invalid$iv92;
                v35 = null;
                v36 = null;
                bl2 = false;
                v38 = null;
                v39 = null;
                ProfileLibrary value$iv16 = library;
                $this$cache$iv.updateRememberedValue((Object)value$iv16);
                object12 = value$iv16;
            } else {
                object12 = it$iv12;
            }
            $this$cache$iv = (Function1)object12;
            LazyDslKt.LazyColumn((Modifier)modifier, (LazyListState)lazyListState, v32, (boolean)bl, (Arrangement.Vertical)vertical, v35, v36, (boolean)bl2, v38, v39, (Function1)$this$cache$iv, (Composer)$composer2, (int)24582, (int)0, (int)1004);
            boolean bl3 = DesktopProfileScreenKt.ProfileContent$lambda$0((State<EditState>)editState$delegate).isEditing();
            String string2 = user.getName();
            String string3 = user.getEmail();
            boolean bl4 = DesktopProfileScreenKt.ProfileContent$lambda$0((State<EditState>)editState$delegate).isLoading();
            Object object31 = DesktopProfileScreenKt.ProfileContent$lambda$0((State<EditState>)editState$delegate).getError();
            it$iv12 = $composer2;
            boolean invalid$iv10 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            Object it$iv13 = $this$cache$iv52.rememberedValue();
            if (invalid$iv10 || it$iv13 == Composer.Companion.getEmpty()) {
                it$iv13 = object31;
                boolean bl5 = bl4;
                object11 = string3;
                object13 = string2;
                boolean bl6 = bl3;
                kFunction = (KFunction)new Function4<String, String, String, String, Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(String p0, String p1, String p2, String p3) {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        ((ProfileViewModel)((Object)((CallableReference)this).receiver)).updateProfile((String)var1_1, (String)var2_2, (String)var3_3, p3);
                    }
                };
                bl3 = bl6;
                string2 = object13;
                string3 = object11;
                bl4 = bl5;
                object31 = it$iv13;
                KFunction value$iv17 = kFunction;
                $this$cache$iv52.updateRememberedValue((Object)value$iv17);
                object10 = value$iv17;
            } else {
                object10 = it$iv13;
            }
            it$iv13 = (KFunction)object10;
            Function4 function4 = (Function4)it$iv13;
            void $this$cache$iv52 = $composer2;
            invalid$iv11 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv13 = $this$cache$iv52.rememberedValue();
            if (invalid$iv11 || it$iv13 == Composer.Companion.getEmpty()) {
                kFunction = function4;
                it$iv13 = object31;
                boolean bl7 = bl4;
                object11 = string3;
                object13 = string2;
                boolean bl8 = bl3;
                KFunction invalid$iv11 = (KFunction)new Function0<Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((ProfileViewModel)((Object)((CallableReference)this).receiver)).cancelEditing();
                    }
                };
                bl3 = bl8;
                string2 = object13;
                string3 = object11;
                bl4 = bl7;
                object31 = it$iv13;
                function4 = kFunction;
                KFunction value$iv18 = invalid$iv11;
                $this$cache$iv52.updateRememberedValue((Object)value$iv18);
                object9 = value$iv18;
            } else {
                object9 = it$iv13;
            }
            it$iv13 = (KFunction)object9;
            ProfileEditModalKt.ProfileEditModal(bl3, string2, string3, bl4, (String)object31, (Function4<? super String, ? super String, ? super String, ? super String, Unit>)function4, (Function0<Unit>)((Function0)it$iv13), ComposableSingletons$DesktopProfileScreenKt.INSTANCE.getLambda$-1406845655$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, 0xC00000);
            boolean bl9 = DesktopProfileScreenKt.ProfileContent$lambda$2((State<AppearanceEditState>)appearanceState$delegate).getOpen();
            boolean bl10 = DesktopProfileScreenKt.ProfileContent$lambda$2((State<AppearanceEditState>)appearanceState$delegate).getSaving();
            boolean bl11 = DesktopProfileScreenKt.ProfileContent$lambda$0((State<EditState>)editState$delegate).getAvatarLoading();
            String string4 = DesktopProfileScreenKt.ProfileContent$lambda$2((State<AppearanceEditState>)appearanceState$delegate).getError();
            if (string4 == null) {
                string4 = DesktopProfileScreenKt.ProfileContent$lambda$0((State<EditState>)editState$delegate).getError();
            }
            AppearanceModalKt.AppearanceModal(bl9, user, editor, bl10, bl11, string4, appearanceCallbacks2, (Composer)$composer2, User.$stable << 3 | 0x70 & $dirty >> 6 | AppearanceEditorState.$stable << 6);
            boolean bl12 = DesktopProfileScreenKt.ProfileContent$lambda$18((MutableState<Boolean>)devicesOpen$delegate);
            PremiumSessionUiState premiumSessionUiState = DesktopProfileScreenKt.ProfileContent$lambda$1((State<PremiumSessionUiState>)premiumSession$delegate);
            Object object32 = DesktopProfileScreenKt.ProfileContent$lambda$28((MutableState<DevicesCursor>)devicesCursor$delegate);
            $this$cache$iv52 = $composer2;
            boolean invalid$iv12 = $composer.changed((Object)premiumSession$delegate) | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel));
            it$iv13 = $this$cache$iv52.rememberedValue();
            if (invalid$iv12 || it$iv13 == Composer.Companion.getEmpty()) {
                object11 = object32;
                object13 = premiumSessionUiState;
                boolean bl13 = bl12;
                Function1 function13 = arg_0 -> DesktopProfileScreenKt.ProfileContent$lambda$41$3$0(devicesCursor$delegate, viewModel, premiumSession$delegate, arg_0);
                bl12 = bl13;
                premiumSessionUiState = object13;
                object32 = object11;
                Function1 value$iv19 = function13;
                $this$cache$iv52.updateRememberedValue((Object)value$iv19);
                object8 = value$iv19;
            } else {
                object8 = it$iv13;
            }
            it$iv13 = (Function1)object8;
            Object object33 = it$iv13;
            $this$cache$iv52 = $composer2;
            invalid$iv = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv13 = $this$cache$iv52.rememberedValue();
            if (invalid$iv || it$iv13 == Composer.Companion.getEmpty()) {
                Function1 function14 = object33;
                object11 = object32;
                object13 = premiumSessionUiState;
                boolean bl14 = bl12;
                it$iv13 = (KFunction)new Function0<Unit>((MutableState<DevicesCursor>)devicesCursor$delegate, viewModel){
                    private /* synthetic */ MutableState<DevicesCursor> $devicesCursor$delegate;
                    private /* synthetic */ ProfileViewModel $viewModel;
                    {
                        void var2_2;
                        void var1_1;
                        this.$devicesCursor$delegate = var1_1;
                        this.$viewModel = var2_2;
                        super(0, Intrinsics.Kotlin.class, "revokeConfirming", "ProfileContent$revokeConfirming(Landroidx/compose/runtime/MutableState;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;)V", 0);
                    }

                    private void invoke() {
                        DesktopProfileScreenKt.access$ProfileContent$revokeConfirming(this.$devicesCursor$delegate, this.$viewModel);
                    }
                };
                bl12 = bl14;
                premiumSessionUiState = object13;
                object32 = object11;
                object33 = function14;
                Object value$iv20 = it$iv13;
                $this$cache$iv52.updateRememberedValue(value$iv20);
                object7 = value$iv20;
            } else {
                object7 = it$iv13;
            }
            it$iv13 = (KFunction)object7;
            Object object34 = (Function0)it$iv13;
            $this$cache$iv52 = $composer2;
            it$iv13 = $this$cache$iv52.rememberedValue();
            if (it$iv13 == Composer.Companion.getEmpty()) {
                it$iv13 = object34;
                Function1 function15 = object33;
                object11 = object32;
                object13 = premiumSessionUiState;
                boolean bl15 = bl12;
                kFunction = () -> DesktopProfileScreenKt.ProfileContent$lambda$41$5$0(devicesCursor$delegate);
                bl12 = bl15;
                premiumSessionUiState = object13;
                object32 = object11;
                object33 = function15;
                object34 = it$iv13;
                KFunction value$iv21 = kFunction;
                $this$cache$iv52.updateRememberedValue((Object)value$iv21);
                object6 = value$iv21;
            } else {
                object6 = it$iv13;
            }
            it$iv13 = (Function0)object6;
            Object object35 = it$iv13;
            $this$cache$iv52 = $composer2;
            it$iv13 = $this$cache$iv52.rememberedValue();
            if (it$iv13 == Composer.Companion.getEmpty()) {
                kFunction = object35;
                it$iv13 = object34;
                Function1 function16 = object33;
                object11 = object32;
                object13 = premiumSessionUiState;
                boolean bl16 = bl12;
                Function0 value$iv21 = () -> DesktopProfileScreenKt.ProfileContent$lambda$41$6$0(devicesOpen$delegate);
                bl12 = bl16;
                premiumSessionUiState = object13;
                object32 = object11;
                object33 = function16;
                object34 = it$iv13;
                object35 = kFunction;
                $this$cache$iv52.updateRememberedValue((Object)value$iv21);
                object5 = value$iv21;
            } else {
                object5 = it$iv13;
            }
            it$iv13 = (Function0)object5;
            PremiumDevicesModalKt.PremiumDevicesModal(bl12, premiumSessionUiState, (DevicesCursor)object32, (Function1<? super Integer, Unit>)object33, (Function0<Unit>)object34, (Function0<Unit>)object35, (Function0<Unit>)it$iv13, (Composer)$composer2, 0x1B0000 | PremiumSessionUiState.$stable << 3 | DevicesCursor.$stable << 6);
            boolean bl17 = DesktopProfileScreenKt.ProfileContent$lambda$21((MutableState<Boolean>)benefitsOpen$delegate) && premium;
            int n3 = DesktopProfileScreenKt.ProfileContent$lambda$24(selectedBenefit$delegate);
            $this$cache$iv52 = $composer2;
            invalid$iv = $composer2.changed((Object)selectedBenefit$delegate);
            it$iv13 = $this$cache$iv52.rememberedValue();
            if (invalid$iv || it$iv13 == Composer.Companion.getEmpty()) {
                int n4 = n3;
                boolean bl18 = bl17;
                object11 = arg_0 -> DesktopProfileScreenKt.ProfileContent$lambda$41$7$0(selectedBenefit$delegate, arg_0);
                bl17 = bl18;
                n3 = n4;
                Object value$iv22 = object11;
                $this$cache$iv52.updateRememberedValue(value$iv22);
                object4 = value$iv22;
            } else {
                object4 = it$iv13;
            }
            it$iv13 = (Function1)object4;
            Object object36 = it$iv13;
            $this$cache$iv52 = $composer2;
            invalid$iv = $composer2.changed((Object)benefitsOpen$delegate);
            it$iv13 = $this$cache$iv52.rememberedValue();
            if (invalid$iv || it$iv13 == Composer.Companion.getEmpty()) {
                object11 = object36;
                int n5 = n3;
                boolean bl19 = bl17;
                Function0 function04 = () -> DesktopProfileScreenKt.ProfileContent$lambda$41$8$0(benefitsOpen$delegate);
                bl17 = bl19;
                n3 = n5;
                object36 = object11;
                Function0 value$iv23 = function04;
                $this$cache$iv52.updateRememberedValue((Object)value$iv23);
                object3 = value$iv23;
            } else {
                object3 = it$iv13;
            }
            it$iv13 = (Function0)object3;
            ProfilePremiumCardKt.PremiumBenefitsModal(bl17, n3, (Function1<? super Integer, Unit>)object36, (Function0<Unit>)it$iv13, (Composer)$composer2, 0);
            ConfirmContent confirmContent = DesktopProfileScreenKt.ProfileContent$lambda$12((MutableState<Boolean>)confirmLogout$delegate) ? DesktopProfileScreenKt.logoutContent() : null;
            boolean bl20 = DesktopProfileScreenKt.ProfileContent$lambda$15((MutableState<Boolean>)logoutConfirmFocused$delegate);
            $this$cache$iv52 = $composer2;
            invalid$iv = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv13 = $this$cache$iv52.rememberedValue();
            if (invalid$iv || it$iv13 == Composer.Companion.getEmpty()) {
                boolean bl21 = bl20;
                ConfirmContent confirmContent2 = confirmContent;
                object11 = () -> DesktopProfileScreenKt.ProfileContent$lambda$41$9$0(viewModel, confirmLogout$delegate);
                confirmContent = confirmContent2;
                bl20 = bl21;
                Object value$iv24 = object11;
                $this$cache$iv52.updateRememberedValue(value$iv24);
                object2 = value$iv24;
            } else {
                object2 = it$iv13;
            }
            it$iv13 = (Function0)object2;
            Object object37 = it$iv13;
            $this$cache$iv52 = $composer2;
            it$iv13 = $this$cache$iv52.rememberedValue();
            if (it$iv13 == Composer.Companion.getEmpty()) {
                object11 = object37;
                boolean bl22 = bl20;
                ConfirmContent confirmContent3 = confirmContent;
                Function0 function05 = () -> DesktopProfileScreenKt.ProfileContent$lambda$41$10$0(confirmLogout$delegate);
                confirmContent = confirmContent3;
                bl20 = bl22;
                object37 = object11;
                Function0 value$iv25 = function05;
                $this$cache$iv52.updateRememberedValue((Object)value$iv25);
                object = value$iv25;
            } else {
                object = it$iv13;
            }
            Function0 function06 = (Function0)object;
            DesktopConfirmModalKt.DesktopConfirmModal(confirmContent, bl20, (Function0<Unit>)object37, (Function0<Unit>)function06, (Composer)$composer2, 3072);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        if ((scopeUpdateScope = $composer.endRestartGroup()) != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            ProfileViewModel profileViewModel;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopProfileScreenKt.ProfileContent$lambda$42(profileViewModel, (ProfileNavigation)var1_1, (ProfileUiState)var2_2, (User)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final ConfirmContent logoutContent() {
        return new ConfirmContent(ExitToAppKt.getExitToApp((Icons.AutoMirrored.Filled)Icons.AutoMirrored.Filled.INSTANCE), LogoutAccent, "\u00bfCerrar sesi\u00f3n?", null, "Tendr\u00e1s que volver a iniciar sesi\u00f3n para ver tus listas", "Cerrar sesi\u00f3n", "Quedarme", 0);
    }

    private static final ProfileUiState DesktopProfileScreen$lambda$0(State<ProfileUiState> $state$delegate) {
        State<ProfileUiState> state2 = $state$delegate;
        return (ProfileUiState)state2.getValue();
    }

    private static final EditState ProfileContent$lambda$0(State<EditState> $editState$delegate) {
        State<EditState> state2 = $editState$delegate;
        return (EditState)state2.getValue();
    }

    private static final PremiumSessionUiState ProfileContent$lambda$1(State<PremiumSessionUiState> $premiumSession$delegate) {
        State<PremiumSessionUiState> state2 = $premiumSession$delegate;
        return (PremiumSessionUiState)state2.getValue();
    }

    private static final AppearanceEditState ProfileContent$lambda$2(State<AppearanceEditState> $appearanceState$delegate) {
        State<AppearanceEditState> state2 = $appearanceState$delegate;
        return (AppearanceEditState)state2.getValue();
    }

    private static final ProfileCursor ProfileContent$lambda$9(MutableState<ProfileCursor> $cursor$delegate) {
        State state2 = (State)$cursor$delegate;
        return (ProfileCursor)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileContent$lambda$10(MutableState<ProfileCursor> $cursor$delegate, ProfileCursor profileCursor) {
        void var1_1;
        MutableState<ProfileCursor> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean ProfileContent$lambda$12(MutableState<Boolean> $confirmLogout$delegate) {
        State state2 = (State)$confirmLogout$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileContent$lambda$13(MutableState<Boolean> $confirmLogout$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean ProfileContent$lambda$15(MutableState<Boolean> $logoutConfirmFocused$delegate) {
        State state2 = (State)$logoutConfirmFocused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileContent$lambda$16(MutableState<Boolean> $logoutConfirmFocused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean ProfileContent$lambda$18(MutableState<Boolean> $devicesOpen$delegate) {
        State state2 = (State)$devicesOpen$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileContent$lambda$19(MutableState<Boolean> $devicesOpen$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean ProfileContent$lambda$21(MutableState<Boolean> $benefitsOpen$delegate) {
        State state2 = (State)$benefitsOpen$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileContent$lambda$22(MutableState<Boolean> $benefitsOpen$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final int ProfileContent$lambda$24(MutableIntState $selectedBenefit$delegate) {
        MutableIntState mutableIntState = (IntState)$selectedBenefit$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileContent$lambda$25(MutableIntState $selectedBenefit$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    private static final DevicesCursor ProfileContent$lambda$28(MutableState<DevicesCursor> $devicesCursor$delegate) {
        State state2 = (State)$devicesCursor$delegate;
        return (DevicesCursor)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileContent$lambda$29(MutableState<DevicesCursor> $devicesCursor$delegate, DevicesCursor devicesCursor) {
        void var1_1;
        MutableState<DevicesCursor> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileContent$chooseAvatar(CoroutineScope scope, ProfileViewModel $viewModel) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((ProfileViewModel)var1_1, null){
            private Object L$0;
            private ProfileViewModel L$1$5f790d9c;
            private int label;
            private /* synthetic */ ProfileViewModel $viewModel;
            {
                void var2_2;
                void var1_1;
                this.$viewModel = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        v0 = FileKitKt.openFilePicker$default((FileKit)FileKit.INSTANCE, (FileKitType)((FileKitType)FileKitType.Image.INSTANCE), null, null, (Continuation)((Continuation)this), (int)6, null);
                        ** if (v0 != var3_3) goto lbl10
lbl9:
                        // 1 sources

                        return var3_3;
lbl10:
                        // 1 sources

                        ** GOTO lbl15
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl15:
                        // 2 sources

                        v1 = (PlatformFile)v0;
                        if (v1 == null) return Unit.INSTANCE;
                        $result = v1;
                        var2_4 = this.$viewModel;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)it);
                        this.L$1$5f790d9c = var2_4;
                        this.label = 2;
                        v2 = PlatformFile_nonWebKt.readBytes((PlatformFile)it, (Continuation)this);
                        ** if (v2 != var3_3) goto lbl25
lbl24:
                        // 1 sources

                        return var3_3;
lbl25:
                        // 1 sources

                        ** GOTO lbl33
                    }
                    case 2: {
                        var2_4 = this.L$1$5f790d9c;
                        (PlatformFile)this.L$0;
                        ResultKt.throwOnFailure((Object)it);
                        v2 = it;
lbl33:
                        // 2 sources

                        var2_4.updateAvatar((byte[])v2);
                        return Unit.INSTANCE;
                    }
                }
                catch (CancellationException v3) {
                    it = v3;
                    throw v3;
                }
                catch (Exception error) {
                    $this$iv = Logger.Companion.withTag("Avatar");
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Error;
                    if (var2_4.getConfig().getMinSeverity().compareTo((Enum)var3_3) > 0) return Unit.INSTANCE;
                    "No se pudo seleccionar el avatar: " + Reflection.getOrCreateKotlinClass(var1_2.getClass()).getSimpleName();
                }
                return Unit.INSTANCE;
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
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileContent$perform(boolean premium, ProfileViewModel $viewModel, ProfileNavigation $navigation, MutableState<DevicesCursor> devicesCursor$delegate, MutableState<Boolean> devicesOpen$delegate, MutableState<Boolean> confirmLogout$delegate, ProfileAction action) {
        boolean bl;
        if (action == ProfileAction.Points && bl) {
            return;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[action.ordinal()]) {
            case 1: {
                $viewModel.startEditing();
                return;
            }
            case 2: {
                $viewModel.openAppearance();
                return;
            }
            case 3: {
                void var1_1;
                void var3_3;
                DesktopProfileScreenKt.ProfileContent$lambda$29((MutableState<DevicesCursor>)var3_3, new DevicesCursor(0, null, false, 7));
                DesktopProfileScreenKt.ProfileContent$lambda$19(devicesOpen$delegate, true);
                var1_1.refreshPremiumSession();
                return;
            }
            case 4: {
                $navigation.getOnSettings().invoke();
                return;
            }
            case 5: {
                $navigation.getOnDownloads().invoke();
                return;
            }
            case 6: {
                void var2_2;
                var2_2.getOnPoints().invoke();
                return;
            }
            case 7: {
                DesktopProfileScreenKt.ProfileContent$lambda$13(confirmLogout$delegate, true);
                return;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileContent$activate(ProfileCursor safeCursor, List<? extends ProfileAction> actions2, boolean premium, ProfileNavigation $navigation, List<ProfileShelf> shelves, ProfileViewModel $viewModel, MutableState<DevicesCursor> devicesCursor$delegate, MutableState<Boolean> devicesOpen$delegate, MutableState<Boolean> confirmLogout$delegate) {
        ProfileAction point = safeCursor;
        if (((ProfileCursor)((Object)point)).getRow() == 0) {
            ProfileAction profileAction = (ProfileAction)((Object)CollectionsKt.getOrNull(actions2, (int)((ProfileCursor)((Object)point)).getCol()));
            if (profileAction != null) {
                p0 = profileAction;
                DesktopProfileScreenKt.ProfileContent$perform(premium, $viewModel, $navigation, devicesCursor$delegate, devicesOpen$delegate, confirmLogout$delegate, p0);
                return;
            }
            if (!premium) {
                void var2_2;
                DesktopProfileScreenKt.ProfileContent$perform((boolean)var2_2, $viewModel, $navigation, devicesCursor$delegate, devicesOpen$delegate, confirmLogout$delegate, ProfileAction.Points);
                return;
            }
        } else {
            if (((ProfileCursor)((Object)p0)).getRow() == 1) {
                $navigation.getOnList().invoke(ProfileListType.getEntries().get(((ProfileCursor)((Object)p0)).getCol()));
                return;
            }
            ProfileShelf profileShelf = (ProfileShelf)CollectionsKt.getOrNull(shelves, (int)ProfileGrid.shelfIndex(((ProfileCursor)((Object)p0)).getRow()));
            if (profileShelf != null) {
                ProfileShelf shelf = profileShelf;
                if (ProfileGrid.isHeaderRow(((ProfileCursor)((Object)p0)).getRow())) {
                    $navigation.getOnList().invoke((Object)shelf.getType());
                } else {
                    void var1_1;
                    ProfileAnimeItem profileAnimeItem = (ProfileAnimeItem)CollectionsKt.getOrNull(var1_1.getShown(), (int)((ProfileCursor)((Object)p0)).getCol());
                    if (profileAnimeItem != null) {
                        ProfileAction profileAction;
                        void var3_3;
                        ProfileAction it = profileAnimeItem;
                        var3_3.getOnAnime().invoke((Object)((ProfileAnimeItem)((Object)profileAction)).getAnimeId());
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileContent$move(ProfileCursor safeCursor, Function0<Unit> leaveToRail, List<Integer> sizes, MutableState<ProfileCursor> cursor$delegate, ProfileMove move2) {
        Object object;
        ProfileMove profileMove;
        void var3_3;
        ProfileCursor profileCursor;
        if (move2 == ProfileMove.Left && safeCursor.getCol() == 0) {
            profileCursor.invoke();
            return;
        }
        void v0 = var3_3;
        var3_3 = profileMove;
        profileMove = move2;
        profileCursor = object;
        object = ProfileGrid.INSTANCE;
        Intrinsics.checkNotNullParameter((Object)profileCursor, (String)"cursor");
        Intrinsics.checkNotNullParameter((Object)((Object)profileMove), (String)"move");
        Intrinsics.checkNotNullParameter((Object)var3_3, (String)"sizes");
        object = ProfileGrid.clamp(profileCursor, (List<Integer>)var3_3);
        DesktopProfileScreenKt.ProfileContent$lambda$10((MutableState<ProfileCursor>)v0, (ProfileCursor)(switch (ProfileGrid.WhenMappings.$EnumSwitchMapping$0[profileMove.ordinal()]) {
            case 1 -> ProfileCursor.copy$default$1cc07dc((ProfileCursor)object, 0, RangesKt.coerceAtLeast((int)(((ProfileCursor)object).getCol() - 1), (int)0), 1);
            case 2 -> ProfileCursor.copy$default$1cc07dc((ProfileCursor)object, 0, RangesKt.coerceAtMost((int)(((ProfileCursor)object).getCol() + 1), (int)(((Number)var3_3.get(((ProfileCursor)object).getRow())).intValue() - 1)), 1);
            case 3 -> {
                if (((ProfileCursor)object).getRow() == 0) {
                    yield object;
                }
                yield ProfileGrid.clamp(new ProfileCursor(((ProfileCursor)object).getRow() - 1, ((ProfileCursor)object).getCol()), (List<Integer>)var3_3);
            }
            case 4 -> {
                if (((ProfileCursor)object).getRow() >= CollectionsKt.getLastIndex((List)var3_3)) {
                    yield object;
                }
                yield ProfileGrid.clamp(new ProfileCursor(((ProfileCursor)object).getRow() + 1, ((ProfileCursor)object).getCol()), (List<Integer>)var3_3);
            }
            default -> throw new NoWhenBranchMatchedException();
        }));
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileContent$pickDevice(ProfileViewModel $viewModel, State<PremiumSessionUiState> premiumSession$delegate, MutableState<DevicesCursor> devicesCursor$delegate, int index) {
        DeviceRow deviceRow;
        DeviceRow deviceRow2 = (DeviceRow)CollectionsKt.getOrNull(DevicesLogic.rows(DesktopProfileScreenKt.ProfileContent$lambda$1(premiumSession$delegate).getStatus()), (int)index);
        if (deviceRow2 == null) {
            return;
        }
        DeviceRow row = deviceRow2;
        if (DesktopProfileScreenKt.ProfileContent$lambda$1((State<PremiumSessionUiState>)deviceRow).getLoading()) {
            return;
        }
        deviceRow = row;
        if (deviceRow instanceof DeviceRow.Device) {
            if (!((DeviceRow.Device)row).getDevice().getCurrent()) {
                void var3_3;
                void var2_2;
                void v1 = var2_2;
                DesktopProfileScreenKt.ProfileContent$lambda$28((MutableState<DevicesCursor>)v1);
                DesktopProfileScreenKt.ProfileContent$lambda$29((MutableState<DevicesCursor>)v1, DevicesCursor.copy((int)var3_3, ((DeviceRow.Device)row).getDevice(), false));
                return;
            }
        } else {
            if (Intrinsics.areEqual((Object)deviceRow, (Object)DeviceRow.Refresh.INSTANCE)) {
                $viewModel.refreshPremiumSession();
                return;
            }
            if (Intrinsics.areEqual((Object)deviceRow, (Object)DeviceRow.ActivateHere.INSTANCE)) {
                ProfileViewModel profileViewModel;
                profileViewModel.activatePremiumHere();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileContent$revokeConfirming(MutableState<DevicesCursor> devicesCursor$delegate, ProfileViewModel $viewModel) {
        MutableState<DevicesCursor> mutableState;
        PremiumDevice premiumDevice = DesktopProfileScreenKt.ProfileContent$lambda$28(devicesCursor$delegate).getConfirming();
        if (premiumDevice != null) {
            void var2_2;
            void var1_1;
            PremiumDevice it = premiumDevice;
            var1_1.revokePremiumDevice(var2_2.getDeviceId());
        }
        MutableState<DevicesCursor> mutableState2 = mutableState;
        DesktopProfileScreenKt.ProfileContent$lambda$29(mutableState2, DevicesCursor.copy$default$6da0a00f(DesktopProfileScreenKt.ProfileContent$lambda$28(mutableState2), 0, null, false, 1));
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean ProfileContent$handleDevices(ProfileViewModel $viewModel, State<PremiumSessionUiState> premiumSession$delegate, MutableState<DevicesCursor> devicesCursor$delegate, MutableState<Boolean> devicesOpen$delegate, Object event) {
        void var1_1;
        int size = DevicesLogic.rows(DesktopProfileScreenKt.ProfileContent$lambda$1(premiumSession$delegate).getStatus()).size();
        if (DesktopProfileScreenKt.ProfileContent$lambda$28(devicesCursor$delegate).getConfirming() != null) {
            long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
            if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getTab-EK5gGoQ())) {
                MutableState<DevicesCursor> mutableState = devicesCursor$delegate;
                DesktopProfileScreenKt.ProfileContent$lambda$29(mutableState, DevicesCursor.copy$default$6da0a00f(DesktopProfileScreenKt.ProfileContent$lambda$28(mutableState), 0, null, !DesktopProfileScreenKt.ProfileContent$lambda$28(devicesCursor$delegate).getConfirmFocused(), 3));
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                if (DesktopProfileScreenKt.ProfileContent$lambda$28(devicesCursor$delegate).getConfirmFocused() && !DesktopProfileScreenKt.ProfileContent$lambda$1(premiumSession$delegate).getLoading()) {
                    DesktopProfileScreenKt.ProfileContent$revokeConfirming(devicesCursor$delegate, $viewModel);
                } else {
                    MutableState<DevicesCursor> mutableState = devicesCursor$delegate;
                    DesktopProfileScreenKt.ProfileContent$lambda$29(mutableState, DevicesCursor.copy$default$6da0a00f(DesktopProfileScreenKt.ProfileContent$lambda$28(mutableState), 0, null, false, 1));
                }
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                MutableState<DevicesCursor> mutableState = devicesCursor$delegate;
                DesktopProfileScreenKt.ProfileContent$lambda$29(mutableState, DevicesCursor.copy$default$6da0a00f(DesktopProfileScreenKt.ProfileContent$lambda$28(mutableState), 0, null, false, 1));
            }
            return true;
        }
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            DesktopProfileScreenKt.ProfileContent$lambda$29(devicesCursor$delegate, DevicesLogic.move(DesktopProfileScreenKt.ProfileContent$lambda$28(devicesCursor$delegate), -1, size));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopProfileScreenKt.ProfileContent$lambda$29(devicesCursor$delegate, DevicesLogic.move(DesktopProfileScreenKt.ProfileContent$lambda$28(devicesCursor$delegate), 1, size));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
            void var2_2;
            void v3 = var2_2;
            DesktopProfileScreenKt.ProfileContent$pickDevice($viewModel, premiumSession$delegate, (MutableState<DevicesCursor>)v3, DesktopProfileScreenKt.ProfileContent$lambda$28((MutableState<DevicesCursor>)v3).getIndex());
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getR-EK5gGoQ())) {
            if (!DesktopProfileScreenKt.ProfileContent$lambda$1(premiumSession$delegate).getLoading()) {
                ProfileViewModel profileViewModel;
                profileViewModel.refreshPremiumSession();
            }
        } else if ((Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) && !DesktopProfileScreenKt.ProfileContent$lambda$1((State<PremiumSessionUiState>)var1_1).getLoading()) {
            void var3_3;
            DesktopProfileScreenKt.ProfileContent$lambda$19((MutableState<Boolean>)var3_3, false);
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean ProfileContent$handleLogout(ProfileViewModel $viewModel, MutableState<Boolean> logoutConfirmFocused$delegate, MutableState<Boolean> confirmLogout$delegate, Object event) {
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getTab-EK5gGoQ())) {
            MutableState<Boolean> mutableState = logoutConfirmFocused$delegate;
            DesktopProfileScreenKt.ProfileContent$lambda$16(mutableState, !DesktopProfileScreenKt.ProfileContent$lambda$15(mutableState));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
            void var1_1;
            if (DesktopProfileScreenKt.ProfileContent$lambda$15((MutableState<Boolean>)var1_1)) {
                ProfileViewModel profileViewModel;
                profileViewModel.logout();
            }
            DesktopProfileScreenKt.ProfileContent$lambda$13(confirmLogout$delegate, false);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
            void var2_2;
            DesktopProfileScreenKt.ProfileContent$lambda$13((MutableState<Boolean>)var2_2, false);
        } else {
            return true;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean ProfileContent$handleKey(AppearanceEditorState editor, AppearanceCallbacks appearanceCallbacks2, boolean premium2, MutableState<Boolean> benefitsOpen$delegate, MutableIntState selectedBenefit$delegate, MutableState<Boolean> confirmLogout$delegate, ProfileViewModel $viewModel, MutableState<Boolean> logoutConfirmFocused$delegate, MutableState<Boolean> devicesOpen$delegate, State<PremiumSessionUiState> premiumSession$delegate, MutableState<DevicesCursor> devicesCursor$delegate, State<AppearanceEditState> appearanceState$delegate, State<EditState> editState$delegate, ProfileCursor safeCursor, Function0<Unit> leaveToRail, List<Integer> sizes, MutableState<ProfileCursor> cursor$delegate, List<? extends ProfileAction> actions2, ProfileNavigation $navigation, List<ProfileShelf> shelves, Object event) {
        Object object;
        ProfileNavigation profileNavigation;
        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
            return false;
        }
        if (DesktopProfileScreenKt.ProfileContent$lambda$21(benefitsOpen$delegate)) {
            long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
            if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
                MutableIntState mutableIntState = selectedBenefit$delegate;
                DesktopProfileScreenKt.ProfileContent$lambda$25(mutableIntState, RangesKt.coerceAtLeast((int)(DesktopProfileScreenKt.ProfileContent$lambda$24(mutableIntState) - 1), (int)0));
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
                MutableIntState mutableIntState = selectedBenefit$delegate;
                DesktopProfileScreenKt.ProfileContent$lambda$25(mutableIntState, RangesKt.coerceAtMost((int)(DesktopProfileScreenKt.ProfileContent$lambda$24(mutableIntState) + 1), (int)CollectionsKt.getLastIndex(ProfilePremiumCardKt.getPremiumBenefits())));
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
                DesktopProfileScreenKt.ProfileContent$lambda$22(benefitsOpen$delegate, false);
            }
            return true;
        }
        if (DesktopProfileScreenKt.ProfileContent$lambda$12(confirmLogout$delegate)) {
            appearanceCallbacks2 = event;
            MutableState<Boolean> mutableState = confirmLogout$delegate;
            MutableState<Boolean> mutableState2 = logoutConfirmFocused$delegate;
            editor = $viewModel;
            long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)appearanceCallbacks2);
            if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getTab-EK5gGoQ())) {
                MutableState<Boolean> mutableState3 = mutableState2;
                DesktopProfileScreenKt.ProfileContent$lambda$16(mutableState3, !DesktopProfileScreenKt.ProfileContent$lambda$15(mutableState3));
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                if (DesktopProfileScreenKt.ProfileContent$lambda$15(mutableState2)) {
                    ((ProfileViewModel)((Object)editor)).logout();
                }
                DesktopProfileScreenKt.ProfileContent$lambda$13(mutableState, false);
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                DesktopProfileScreenKt.ProfileContent$lambda$13(mutableState, false);
            } else {
                return true;
            }
            return true;
        }
        if (DesktopProfileScreenKt.ProfileContent$lambda$18(devicesOpen$delegate)) {
            Object object2 = event;
            appearanceCallbacks2 = devicesOpen$delegate;
            MutableState<DevicesCursor> mutableState = devicesCursor$delegate;
            State<PremiumSessionUiState> state2 = premiumSession$delegate;
            editor = $viewModel;
            int n = DevicesLogic.rows(DesktopProfileScreenKt.ProfileContent$lambda$1(state2).getStatus()).size();
            if (DesktopProfileScreenKt.ProfileContent$lambda$28(mutableState).getConfirming() != null) {
                long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)object2);
                if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getTab-EK5gGoQ())) {
                    MutableState<DevicesCursor> mutableState4 = mutableState;
                    DesktopProfileScreenKt.ProfileContent$lambda$29(mutableState4, DevicesCursor.copy$default$6da0a00f(DesktopProfileScreenKt.ProfileContent$lambda$28(mutableState4), 0, null, !DesktopProfileScreenKt.ProfileContent$lambda$28(mutableState).getConfirmFocused(), 3));
                } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                    if (DesktopProfileScreenKt.ProfileContent$lambda$28(mutableState).getConfirmFocused() && !DesktopProfileScreenKt.ProfileContent$lambda$1(state2).getLoading()) {
                        DesktopProfileScreenKt.ProfileContent$revokeConfirming(mutableState, (ProfileViewModel)((Object)editor));
                    } else {
                        MutableState<DevicesCursor> mutableState5 = mutableState;
                        DesktopProfileScreenKt.ProfileContent$lambda$29(mutableState5, DevicesCursor.copy$default$6da0a00f(DesktopProfileScreenKt.ProfileContent$lambda$28(mutableState5), 0, null, false, 1));
                    }
                } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                    MutableState<DevicesCursor> mutableState6 = mutableState;
                    DesktopProfileScreenKt.ProfileContent$lambda$29(mutableState6, DevicesCursor.copy$default$6da0a00f(DesktopProfileScreenKt.ProfileContent$lambda$28(mutableState6), 0, null, false, 1));
                }
                return true;
            }
            long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)object2);
            if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                DesktopProfileScreenKt.ProfileContent$lambda$29(mutableState, DevicesLogic.move(DesktopProfileScreenKt.ProfileContent$lambda$28(mutableState), -1, n));
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                DesktopProfileScreenKt.ProfileContent$lambda$29(mutableState, DevicesLogic.move(DesktopProfileScreenKt.ProfileContent$lambda$28(mutableState), 1, n));
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
                MutableState<DevicesCursor> mutableState7 = mutableState;
                DesktopProfileScreenKt.ProfileContent$pickDevice((ProfileViewModel)((Object)editor), state2, mutableState7, DesktopProfileScreenKt.ProfileContent$lambda$28(mutableState7).getIndex());
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getR-EK5gGoQ())) {
                if (!DesktopProfileScreenKt.ProfileContent$lambda$1(state2).getLoading()) {
                    ((ProfileViewModel)((Object)editor)).refreshPremiumSession();
                }
            } else if ((Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) && !DesktopProfileScreenKt.ProfileContent$lambda$1(state2).getLoading()) {
                DesktopProfileScreenKt.ProfileContent$lambda$19(appearanceCallbacks2, false);
            }
            return true;
        }
        if (DesktopProfileScreenKt.ProfileContent$lambda$2(appearanceState$delegate).getOpen()) {
            return ((AppearanceEditorState)editor).handleKey-jhbQyNo(event, DesktopProfileScreenKt.ProfileContent$lambda$2(appearanceState$delegate).getSaving() || DesktopProfileScreenKt.ProfileContent$lambda$0(editState$delegate).getAvatarLoading(), 5, (AppearanceCallbacks)((Object)profileNavigation));
        }
        if (DesktopProfileScreenKt.ProfileContent$lambda$0(editState$delegate).isEditing()) {
            return false;
        }
        if (premium2 && Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), (long)Key.Companion.getB-EK5gGoQ())) {
            DesktopProfileScreenKt.ProfileContent$lambda$25(selectedBenefit$delegate, 0);
            DesktopProfileScreenKt.ProfileContent$lambda$22(object, true);
            return true;
        }
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            DesktopProfileScreenKt.ProfileContent$move(safeCursor, leaveToRail, sizes, cursor$delegate, ProfileMove.Left);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            DesktopProfileScreenKt.ProfileContent$move(safeCursor, leaveToRail, sizes, cursor$delegate, ProfileMove.Right);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            DesktopProfileScreenKt.ProfileContent$move(safeCursor, leaveToRail, sizes, cursor$delegate, ProfileMove.Up);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopProfileScreenKt.ProfileContent$move(safeCursor, leaveToRail, sizes, cursor$delegate, ProfileMove.Down);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
            ProfileCursor profileCursor = safeCursor;
            object = confirmLogout$delegate;
            MutableState<Boolean> mutableState = devicesOpen$delegate;
            MutableState<DevicesCursor> mutableState8 = devicesCursor$delegate;
            ProfileViewModel profileViewModel = $viewModel;
            List<ProfileShelf> list = shelves;
            profileNavigation = $navigation;
            boolean bl = premium2;
            List<? extends ProfileAction> list2 = actions2;
            editor = profileCursor;
            editor = profileCursor;
            if (profileCursor.getRow() == 0) {
                ProfileAction profileAction = (ProfileAction)((Object)CollectionsKt.getOrNull(list2, (int)((ProfileCursor)editor).getCol()));
                if (profileAction != null) {
                    editor = profileAction;
                    DesktopProfileScreenKt.ProfileContent$perform(bl, profileViewModel, profileNavigation, mutableState8, mutableState, object, (ProfileAction)((Object)editor));
                } else if (!bl) {
                    DesktopProfileScreenKt.ProfileContent$perform(bl, profileViewModel, profileNavigation, mutableState8, mutableState, object, ProfileAction.Points);
                }
            } else if (((ProfileCursor)editor).getRow() == 1) {
                profileNavigation.getOnList().invoke(ProfileListType.getEntries().get(((ProfileCursor)editor).getCol()));
            } else {
                ProfileShelf profileShelf = (ProfileShelf)CollectionsKt.getOrNull(list, (int)ProfileGrid.shelfIndex(((ProfileCursor)editor).getRow()));
                if (profileShelf != null) {
                    ProfileShelf premium2 = profileShelf;
                    if (ProfileGrid.isHeaderRow(((ProfileCursor)editor).getRow())) {
                        profileNavigation.getOnList().invoke((Object)premium2.getType());
                    } else {
                        ProfileAnimeItem profileAnimeItem = (ProfileAnimeItem)CollectionsKt.getOrNull(premium2.getShown(), (int)((ProfileCursor)editor).getCol());
                        if (profileAnimeItem != null) {
                            editor = profileAnimeItem;
                            profileNavigation.getOnAnime().invoke((Object)((ProfileAnimeItem)editor).getAnimeId());
                        }
                    }
                }
            }
        } else {
            Object object3;
            void var2_3;
            ProfileAction profileAction;
            boolean premium2;
            boolean bl = premium2;
            long l2 = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
            editor = ProfileActions.INSTANCE;
            if (!bl && Key.equals-impl0((long)l2, (long)ProfileAction.Points.getKey-EK5gGoQ())) {
                profileAction = ProfileAction.Points;
            } else {
                Object v12;
                block62: {
                    Iterable iterable = ProfileActions.visible(bl);
                    for (Object t : iterable) {
                        object = (ProfileAction)((Object)t);
                        if (!Key.equals-impl0((long)object.getKey-EK5gGoQ(), (long)l2)) continue;
                        v12 = t;
                        break block62;
                    }
                    v12 = null;
                }
                profileAction = v12;
            }
            if (profileAction == null) {
                return false;
            }
            Object action = profileAction;
            DesktopProfileScreenKt.ProfileContent$perform((boolean)var2_3, $viewModel, $navigation, devicesCursor$delegate, devicesOpen$delegate, confirmLogout$delegate, (ProfileAction)((Object)object3));
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopProfileScreen$lambda$2(ProfileViewModel $viewModel, ProfileNavigation $navigation, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        DesktopProfileScreenKt.DesktopProfileScreen($viewModel, (ProfileNavigation)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileContent$lambda$41$0$0$0$2$0(List $actions, MutableState $cursor$delegate, boolean $premium, ProfileViewModel $viewModel, ProfileNavigation $navigation, MutableState $devicesCursor$delegate, MutableState $devicesOpen$delegate, MutableState $confirmLogout$delegate, ProfileAction action) {
        void var3_3;
        void var2_2;
        List list;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)action), (String)"action");
        DesktopProfileScreenKt.ProfileContent$lambda$10((MutableState<ProfileCursor>)var1_1, new ProfileCursor(0, list.indexOf((Object)action)));
        DesktopProfileScreenKt.ProfileContent$perform((boolean)var2_2, (ProfileViewModel)var3_3, $navigation, (MutableState<DevicesCursor>)$devicesCursor$delegate, (MutableState<Boolean>)$devicesOpen$delegate, (MutableState<Boolean>)$confirmLogout$delegate, action);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileContent$lambda$41$0$0$0$3$0(List $actions, MutableState $cursor$delegate, boolean $premium, ProfileViewModel $viewModel, ProfileNavigation $navigation, MutableState $devicesCursor$delegate, MutableState $devicesOpen$delegate, MutableState $confirmLogout$delegate) {
        void var3_3;
        void var2_2;
        List list;
        DesktopProfileScreenKt.ProfileContent$lambda$10((MutableState<ProfileCursor>)$cursor$delegate, new ProfileCursor(0, list.size()));
        DesktopProfileScreenKt.ProfileContent$perform((boolean)var2_2, (ProfileViewModel)var3_3, $navigation, (MutableState<DevicesCursor>)$devicesCursor$delegate, (MutableState<Boolean>)$devicesOpen$delegate, (MutableState<Boolean>)$confirmLogout$delegate, ProfileAction.Points);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileContent$lambda$41$0$0$0$4$0(MutableIntState $selectedBenefit$delegate, MutableState $benefitsOpen$delegate, int it) {
        void var1_1;
        void var2_2;
        DesktopProfileScreenKt.ProfileContent$lambda$25($selectedBenefit$delegate, (int)var2_2);
        DesktopProfileScreenKt.ProfileContent$lambda$22((MutableState<Boolean>)var1_1, true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-86622444, startOffset=12714, endOffset=13626)
    private static final Unit ProfileContent$lambda$41$0$0$0(ProfileLibraryStats $stats, ProfileCursor $safeCursor, ProfileViewModel $viewModel, User $user, List $actions, boolean $premium, ProfileNavigation $navigation, MutableIntState $selectedBenefit$delegate, MutableState $benefitsOpen$delegate, State $editState$delegate, MutableState $cursor$delegate, MutableState $devicesCursor$delegate, MutableState $devicesOpen$delegate, MutableState $confirmLogout$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Object object;
            Object object2;
            Function0 function0;
            Object object3;
            Function1 function1;
            void var3_3;
            Object object4;
            KFunction $this$cache$iv;
            Object object5;
            Object object6;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-86622444, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ProfileContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopProfileScreen.kt:265)");
            }
            object6 = ProfileText.summary((ProfileLibraryStats)object6);
            boolean bl = DesktopProfileScreenKt.ProfileContent$lambda$0((State<EditState>)$editState$delegate).getAvatarLoading();
            $this$item = $safeCursor.getCol();
            ((Number)$this$item).intValue();
            object5 = object5.getRow() == 0 ? $this$item : null;
            $this$item = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)$viewModel);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                KFunction value$iv = (KFunction)new Function0<Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((ProfileViewModel)((Object)((CallableReference)this).receiver)).openAppearance();
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv;
            }
            $this$cache$iv = (KFunction)object4;
            Object object7 = var3_3;
            Object object8 = object6;
            boolean bl2 = bl;
            List list = $actions;
            Object object9 = object5;
            Object object10 = (Function0)$this$cache$iv;
            $this$cache$iv = $composer;
            invalid$iv2 = $composer.changedInstance((Object)$actions) | $composer.changed($premium) | $composer.changedInstance((Object)$viewModel) | $composer.changedInstance((Object)$navigation);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                it$iv = object10;
                Object invalid$iv2 = object9;
                List list2 = list;
                boolean bl3 = bl2;
                object5 = object8;
                object6 = object7;
                function1 = arg_0 -> DesktopProfileScreenKt.ProfileContent$lambda$41$0$0$0$2$0($actions, $cursor$delegate, $premium, $viewModel, $navigation, $devicesCursor$delegate, $devicesOpen$delegate, $confirmLogout$delegate, arg_0);
                object7 = object6;
                object8 = object5;
                bl2 = bl3;
                list = list2;
                object9 = invalid$iv2;
                object10 = it$iv;
                Function1 value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            $this$cache$iv = (Function1)object3;
            Function1 function12 = $this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv32 = $composer.changedInstance((Object)$actions) | $composer.changed($premium) | $composer.changedInstance((Object)$viewModel) | $composer.changedInstance((Object)$navigation);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv32 || it$iv == Composer.Companion.getEmpty()) {
                function1 = function12;
                it$iv = object10;
                Object invalid$iv32 = object9;
                List list3 = list;
                boolean bl4 = bl2;
                object5 = object8;
                object6 = object7;
                function0 = () -> DesktopProfileScreenKt.ProfileContent$lambda$41$0$0$0$3$0($actions, $cursor$delegate, $premium, (ProfileViewModel)function0, $navigation, $devicesCursor$delegate, $devicesOpen$delegate, $confirmLogout$delegate);
                object7 = object6;
                object8 = object5;
                bl2 = bl4;
                list = list3;
                object9 = invalid$iv32;
                object10 = it$iv;
                function12 = function1;
                Function0 value$iv = function0;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            $this$cache$iv = (Function0)object2;
            Function0 function02 = $this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv42 = $composer.changed((Object)$selectedBenefit$delegate) | $composer.changed((Object)$benefitsOpen$delegate);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv42 || it$iv == Composer.Companion.getEmpty()) {
                function0 = function02;
                function1 = function12;
                it$iv = object10;
                Object invalid$iv42 = object9;
                List list4 = list;
                boolean bl5 = bl2;
                object5 = object8;
                object6 = object7;
                Function1 function13 = arg_0 -> DesktopProfileScreenKt.ProfileContent$lambda$41$0$0$0$4$0($selectedBenefit$delegate, $benefitsOpen$delegate, arg_0);
                object7 = object6;
                object8 = object5;
                bl2 = bl5;
                list = list4;
                object9 = invalid$iv42;
                object10 = it$iv;
                function12 = function1;
                function02 = function0;
                Function1 value$iv = function13;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function1 function14 = (Function1)object;
            ProfileHeroKt.ProfileHero((User)object7, (String)object8, bl2, list, (Integer)object9, (Function0<Unit>)object10, (Function1<? super ProfileAction, Unit>)function12, (Function0<Unit>)function02, (Function1<? super Integer, Unit>)function14, null, $composer, User.$stable, 512);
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
    private static final Unit ProfileContent$lambda$41$0$0$1$1$0(ProfileNavigation $navigation, ProfileListType it) {
        void var1_1;
        ProfileNavigation profileNavigation;
        Intrinsics.checkNotNullParameter((Object)((Object)it), (String)"it");
        profileNavigation.getOnList().invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1103471741, startOffset=13659, endOffset=13925)
    private static final Unit ProfileContent$lambda$41$0$0$1(ProfileLibrary $library, ProfileCursor $safeCursor, ProfileNavigation $navigation, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void v3;
            ProfileLibrary profileLibrary;
            ProfileLibrary $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1103471741, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ProfileContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopProfileScreen.kt:284)");
            }
            ProfileLibrary profileLibrary2 = $library;
            $library = $safeCursor.getCol();
            ((Number)$library).intValue();
            $this$item = profileLibrary2;
            Object object = $this$item;
            Object object2 = Boolean.valueOf($safeCursor.getRow() == 1) != false ? $library : null;
            $library = $composer;
            boolean invalid$iv2 = $composer.changedInstance((Object)$navigation);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                void var1_3;
                Function1 function1;
                Object invalid$iv2 = object2;
                it$iv = object;
                function1 = arg_0 -> DesktopProfileScreenKt.ProfileContent$lambda$41$0$0$1$1$0((ProfileNavigation)function1, arg_0);
                object = it$iv;
                object2 = invalid$iv2;
                Function1 value$iv = function1;
                profileLibrary.updateRememberedValue(value$iv);
                v3 = var1_3;
            } else {
                void var3_5;
                v3 = var3_5;
            }
            profileLibrary = (Function1)v3;
            ProfileLibraryKt.ProfileListCards((ProfileLibrary)object, (Integer)object2, (Function1<? super ProfileListType, Unit>)profileLibrary, null, $composer, ProfileLibrary.$stable, 8);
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
    private static final Unit ProfileContent$lambda$41$0$0$2$0$1$0(ProfileNavigation $navigation, ProfileShelf $shelf) {
        void var1_1;
        $navigation.getOnList().invoke((Object)var1_1.getType());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=253638750, startOffset=14108, endOffset=14547)
    private static final Unit ProfileContent$lambda$41$0$0$2$0(ProfileShelf $shelf, ProfileCursor $safeCursor, int $index2, ProfileNavigation $navigation, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Object object;
            void var2_4;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)253638750, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ProfileContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopProfileScreen.kt:293)");
            }
            boolean bl = ((ProfileCursor)$safeCursor).getRow() == ProfileGrid.headerRow($index2);
            $this$item = ((ProfileCursor)$safeCursor).getCol();
            ((Number)$this$item).intValue();
            boolean bl2 = bl;
            ProfileShelf profileShelf = $shelf;
            int n = ((ProfileCursor)$safeCursor).getRow();
            $safeCursor = ProfileGrid.INSTANCE;
            Boolean $index2 = n == ProfileGrid.headerRow($index2) + 1;
            ProfileShelf profileShelf2 = profileShelf;
            boolean bl3 = bl2;
            Object object2 = $index2 != false ? $this$item : null;
            Function1<Integer, Unit> function1 = $navigation.getOnAnime();
            $safeCursor = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)$navigation) | $composer.changedInstance((Object)$shelf);
            Function1<Integer, Unit> it$iv = $this$cache$iv.rememberedValue();
            if (var2_4 != false || it$iv == Composer.Companion.getEmpty()) {
                ProfileShelf profileShelf3;
                ProfileShelf value$iv;
                void var1_1;
                void var3_6;
                it$iv = function1;
                Object object3 = object2;
                bl2 = bl3;
                profileShelf = profileShelf2;
                $shelf = () -> DesktopProfileScreenKt.ProfileContent$lambda$41$0$0$2$0$1$0((ProfileNavigation)var3_6, $shelf);
                profileShelf2 = profileShelf;
                bl3 = bl2;
                object2 = object3;
                function1 = it$iv;
                var1_1.updateRememberedValue((Object)value$iv);
                object = profileShelf3;
            } else {
                object = it$iv;
            }
            Function0 function0 = (Function0)object;
            ProfileLibraryKt.ProfileShelfRow(profileShelf2, bl3, (Integer)object2, function1, (Function0<Unit>)function0, null, $composer, ProfileShelf.$stable, 32);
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
    private static final Unit ProfileContent$lambda$41$0$0(ProfileLibrary $library, List $shelves, ProfileLibraryStats $stats, ProfileCursor $safeCursor, ProfileViewModel $viewModel, User $user, List $actions, boolean $premium, ProfileNavigation $navigation, MutableIntState $selectedBenefit$delegate, MutableState $benefitsOpen$delegate, State $editState$delegate, MutableState $cursor$delegate, MutableState $devicesCursor$delegate, MutableState $devicesOpen$delegate, MutableState $confirmLogout$delegate, LazyListScope $this$LazyColumn) {
        Iterator iterator;
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)$this$LazyColumn, (String)"$this$LazyColumn");
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"hero", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-86622444, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopProfileScreenKt.ProfileContent$lambda$41$0$0$0((ProfileLibraryStats)((Object)$stats), $safeCursor, (ProfileViewModel)((Object)$viewModel), $user, $actions, $premium, $navigation, $selectedBenefit$delegate, $benefitsOpen$delegate, $editState$delegate, $cursor$delegate, $devicesCursor$delegate, $devicesOpen$delegate, $confirmLogout$delegate, arg_0, arg_1, arg_2))), (int)2, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"lists", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)1103471741, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopProfileScreenKt.ProfileContent$lambda$41$0$0$1($library, $safeCursor, $navigation, arg_0, arg_1, arg_2))), (int)2, null);
        $stats = (Iterable)ProfileListType.getEntries();
        if (!($stats instanceof Collection) || !((Collection)((Object)$stats)).isEmpty()) {
            $stats = $stats.iterator();
            while ($stats.hasNext()) {
                $viewModel = $stats.next();
                if ($library.items((ProfileListType)((Object)($viewModel = (ProfileListType)((Object)$viewModel)))).isEmpty()) continue;
                bl = false;
                break;
            }
        } else {
            bl = true;
        }
        if (bl) {
            LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"empty", null, ComposableSingletons$DesktopProfileScreenKt.INSTANCE.getLambda$1206982617$KawaiiAnimesKMP_composeApp(), (int)2, null);
        }
        Iterator $this$forEachIndexed$iv = $shelves;
        int index$iv = 0;
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            void var2_3;
            void shelf;
            Object item$iv = iterator.next();
            if (($viewModel = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            item$iv = (ProfileShelf)item$iv;
            int index = $viewModel;
            LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)("shelf-" + shelf.getType()), null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)253638750, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopProfileScreenKt.ProfileContent$lambda$41$0$0$2$0((ProfileShelf)var2_3, $safeCursor, index, $navigation, arg_0, arg_1, arg_2))), (int)2, null);
        }
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"end", null, ComposableSingletons$DesktopProfileScreenKt.INSTANCE.getLambda$-1845741348$KawaiiAnimesKMP_composeApp(), (int)2, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileContent$lambda$41$3$0(MutableState $devicesCursor$delegate, ProfileViewModel $viewModel, State $premiumSession$delegate, int index) {
        void var3_3;
        MutableState mutableState;
        void var2_2;
        void var1_1;
        MutableState mutableState2 = $devicesCursor$delegate;
        DesktopProfileScreenKt.ProfileContent$lambda$29((MutableState<DevicesCursor>)mutableState2, DevicesCursor.copy$default$6da0a00f(DesktopProfileScreenKt.ProfileContent$lambda$28((MutableState<DevicesCursor>)mutableState2), index, null, false, 6));
        DesktopProfileScreenKt.ProfileContent$pickDevice((ProfileViewModel)var1_1, (State<PremiumSessionUiState>)var2_2, (MutableState<DevicesCursor>)mutableState, (int)var3_3);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$41$5$0(MutableState $devicesCursor$delegate) {
        MutableState mutableState = $devicesCursor$delegate;
        DesktopProfileScreenKt.ProfileContent$lambda$29((MutableState<DevicesCursor>)mutableState, DevicesCursor.copy$default$6da0a00f(DesktopProfileScreenKt.ProfileContent$lambda$28((MutableState<DevicesCursor>)mutableState), 0, null, false, 1));
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$41$6$0(MutableState $devicesOpen$delegate) {
        DesktopProfileScreenKt.ProfileContent$lambda$19((MutableState<Boolean>)$devicesOpen$delegate, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileContent$lambda$41$7$0(MutableIntState $selectedBenefit$delegate, int it) {
        void var1_1;
        DesktopProfileScreenKt.ProfileContent$lambda$25($selectedBenefit$delegate, (int)var1_1);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$41$8$0(MutableState $benefitsOpen$delegate) {
        DesktopProfileScreenKt.ProfileContent$lambda$22((MutableState<Boolean>)$benefitsOpen$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$41$9$0(ProfileViewModel $viewModel, MutableState $confirmLogout$delegate) {
        ProfileViewModel profileViewModel;
        DesktopProfileScreenKt.ProfileContent$lambda$13((MutableState<Boolean>)$confirmLogout$delegate, false);
        profileViewModel.logout();
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$41$10$0(MutableState $confirmLogout$delegate) {
        DesktopProfileScreenKt.ProfileContent$lambda$13((MutableState<Boolean>)$confirmLogout$delegate, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileContent$lambda$42(ProfileViewModel $viewModel, ProfileNavigation $navigation, ProfileUiState $state, User $user, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopProfileScreenKt.ProfileContent($viewModel, (ProfileNavigation)var1_1, (ProfileUiState)var2_2, (User)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$ProfileContent$lambda$16(MutableState $logoutConfirmFocused$delegate, boolean bl) {
        DesktopProfileScreenKt.ProfileContent$lambda$16((MutableState<Boolean>)$logoutConfirmFocused$delegate, false);
    }

    public static final /* synthetic */ void access$ProfileContent$lambda$22(MutableState $benefitsOpen$delegate, boolean bl) {
        DesktopProfileScreenKt.ProfileContent$lambda$22((MutableState<Boolean>)$benefitsOpen$delegate, false);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$ProfileContent$chooseAvatar(CoroutineScope scope, ProfileViewModel $viewModel) {
        void var1_1;
        CoroutineScope coroutineScope = scope;
        BuildersKt.launch$default((CoroutineScope)coroutineScope, null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final /* synthetic */ boolean access$ProfileContent$handleKey(AppearanceEditorState editor, AppearanceCallbacks appearanceCallbacks2, boolean premium, MutableState benefitsOpen$delegate, MutableIntState selectedBenefit$delegate, MutableState confirmLogout$delegate, ProfileViewModel $viewModel, MutableState logoutConfirmFocused$delegate, MutableState devicesOpen$delegate, State premiumSession$delegate, MutableState devicesCursor$delegate, State appearanceState$delegate, State editState$delegate, ProfileCursor safeCursor, Function0 leaveToRail, List sizes, MutableState cursor$delegate, List actions2, ProfileNavigation $navigation, List shelves, Object event) {
        ProfileAction profileAction;
        void var2_3;
        void var1_1;
        void var3_5;
        void var20_26 = event;
        void var19_25 = shelves;
        void var18_24 = $navigation;
        void var17_23 = actions2;
        void var16_22 = cursor$delegate;
        void var15_21 = sizes;
        void var14_20 = leaveToRail;
        void var13_19 = safeCursor;
        void var12_18 = editState$delegate;
        void var11_17 = appearanceState$delegate;
        void var10_16 = devicesCursor$delegate;
        void var9_15 = premiumSession$delegate;
        void var8_14 = devicesOpen$delegate;
        void var7_13 = logoutConfirmFocused$delegate;
        void var6_12 = $viewModel;
        void var5_11 = confirmLogout$delegate;
        void var4_10 = selectedBenefit$delegate;
        void var3_6 = var3_5;
        Object object = editor;
        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)var20_26), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
            return false;
        }
        if (DesktopProfileScreenKt.ProfileContent$lambda$21((MutableState<Boolean>)var3_6)) {
            long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)var20_26);
            if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
                void v0 = var4_10;
                DesktopProfileScreenKt.ProfileContent$lambda$25((MutableIntState)v0, RangesKt.coerceAtLeast((int)(DesktopProfileScreenKt.ProfileContent$lambda$24((MutableIntState)v0) - 1), (int)0));
                return true;
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
                void v1 = var4_10;
                DesktopProfileScreenKt.ProfileContent$lambda$25((MutableIntState)v1, RangesKt.coerceAtMost((int)(DesktopProfileScreenKt.ProfileContent$lambda$24((MutableIntState)v1) + 1), (int)CollectionsKt.getLastIndex(ProfilePremiumCardKt.getPremiumBenefits())));
                return true;
            } else {
                if (!Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                    if (!Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) return true;
                }
                DesktopProfileScreenKt.ProfileContent$lambda$22((MutableState<Boolean>)var3_6, false);
            }
            return true;
        }
        if (DesktopProfileScreenKt.ProfileContent$lambda$12((MutableState<Boolean>)var5_11)) {
            var1_1 = var20_26;
            void var47_29 = var5_11;
            void var46_32 = var7_13;
            object = var6_12;
            long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)var1_1);
            if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getTab-EK5gGoQ())) {
                void v2 = var46_32;
                DesktopProfileScreenKt.ProfileContent$lambda$16((MutableState<Boolean>)v2, !DesktopProfileScreenKt.ProfileContent$lambda$15((MutableState<Boolean>)v2));
                return true;
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                if (DesktopProfileScreenKt.ProfileContent$lambda$15((MutableState<Boolean>)var46_32)) {
                    ((ProfileViewModel)((Object)object)).logout();
                }
                DesktopProfileScreenKt.ProfileContent$lambda$13((MutableState<Boolean>)var47_29, false);
                return true;
            } else {
                if (!Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) return true;
                DesktopProfileScreenKt.ProfileContent$lambda$13((MutableState<Boolean>)var47_29, false);
            }
            return true;
        }
        if (DesktopProfileScreenKt.ProfileContent$lambda$18((MutableState<Boolean>)var8_14)) {
            void var49_37 = var20_26;
            var1_1 = var8_14;
            void var47_30 = var10_16;
            void var46_33 = var9_15;
            object = var6_12;
            int n = DevicesLogic.rows(DesktopProfileScreenKt.ProfileContent$lambda$1((State<PremiumSessionUiState>)var46_33).getStatus()).size();
            if (DesktopProfileScreenKt.ProfileContent$lambda$28((MutableState<DevicesCursor>)var47_30).getConfirming() != null) {
                long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)var49_37);
                if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getTab-EK5gGoQ())) {
                    void v3 = var47_30;
                    DesktopProfileScreenKt.ProfileContent$lambda$29((MutableState<DevicesCursor>)v3, DevicesCursor.copy$default$6da0a00f(DesktopProfileScreenKt.ProfileContent$lambda$28((MutableState<DevicesCursor>)v3), 0, null, !DesktopProfileScreenKt.ProfileContent$lambda$28((MutableState<DevicesCursor>)var47_30).getConfirmFocused(), 3));
                    return true;
                } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                    if (DesktopProfileScreenKt.ProfileContent$lambda$28((MutableState<DevicesCursor>)var47_30).getConfirmFocused() && !DesktopProfileScreenKt.ProfileContent$lambda$1((State<PremiumSessionUiState>)var46_33).getLoading()) {
                        DesktopProfileScreenKt.ProfileContent$revokeConfirming((MutableState<DevicesCursor>)var47_30, (ProfileViewModel)((Object)object));
                        return true;
                    } else {
                        void v4 = var47_30;
                        DesktopProfileScreenKt.ProfileContent$lambda$29((MutableState<DevicesCursor>)v4, DevicesCursor.copy$default$6da0a00f(DesktopProfileScreenKt.ProfileContent$lambda$28((MutableState<DevicesCursor>)v4), 0, null, false, 1));
                    }
                    return true;
                } else {
                    if (!Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) return true;
                    void v5 = var47_30;
                    DesktopProfileScreenKt.ProfileContent$lambda$29((MutableState<DevicesCursor>)v5, DevicesCursor.copy$default$6da0a00f(DesktopProfileScreenKt.ProfileContent$lambda$28((MutableState<DevicesCursor>)v5), 0, null, false, 1));
                }
                return true;
            }
            long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)var49_37);
            if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                DesktopProfileScreenKt.ProfileContent$lambda$29((MutableState<DevicesCursor>)var47_30, DevicesLogic.move(DesktopProfileScreenKt.ProfileContent$lambda$28((MutableState<DevicesCursor>)var47_30), -1, n));
                return true;
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                DesktopProfileScreenKt.ProfileContent$lambda$29((MutableState<DevicesCursor>)var47_30, DevicesLogic.move(DesktopProfileScreenKt.ProfileContent$lambda$28((MutableState<DevicesCursor>)var47_30), 1, n));
                return true;
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
                void v6 = var47_30;
                DesktopProfileScreenKt.ProfileContent$pickDevice((ProfileViewModel)((Object)object), (State<PremiumSessionUiState>)var46_33, (MutableState<DevicesCursor>)v6, DesktopProfileScreenKt.ProfileContent$lambda$28((MutableState<DevicesCursor>)v6).getIndex());
                return true;
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getR-EK5gGoQ())) {
                if (DesktopProfileScreenKt.ProfileContent$lambda$1((State<PremiumSessionUiState>)var46_33).getLoading()) return true;
                ((ProfileViewModel)((Object)object)).refreshPremiumSession();
                return true;
            } else {
                if (!Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                    if (!Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) return true;
                }
                if (DesktopProfileScreenKt.ProfileContent$lambda$1((State<PremiumSessionUiState>)var46_33).getLoading()) return true;
                DesktopProfileScreenKt.ProfileContent$lambda$19((MutableState<Boolean>)var1_1, false);
            }
            return true;
        }
        if (DesktopProfileScreenKt.ProfileContent$lambda$2((State<AppearanceEditState>)var11_17).getOpen()) {
            return ((AppearanceEditorState)object).handleKey-jhbQyNo(var20_26, DesktopProfileScreenKt.ProfileContent$lambda$2((State<AppearanceEditState>)var11_17).getSaving() || DesktopProfileScreenKt.ProfileContent$lambda$0((State<EditState>)var12_18).getAvatarLoading(), 5, (AppearanceCallbacks)var1_1);
        }
        if (DesktopProfileScreenKt.ProfileContent$lambda$0((State<EditState>)var12_18).isEditing()) {
            return false;
        }
        if (var2_3 != false && Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)var20_26), (long)Key.Companion.getB-EK5gGoQ())) {
            DesktopProfileScreenKt.ProfileContent$lambda$25((MutableIntState)var4_10, 0);
            DesktopProfileScreenKt.ProfileContent$lambda$22((MutableState<Boolean>)var3_6, true);
            return true;
        }
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)var20_26);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            DesktopProfileScreenKt.ProfileContent$move((ProfileCursor)var13_19, (Function0<Unit>)var14_20, (List<Integer>)var15_21, (MutableState<ProfileCursor>)var16_22, ProfileMove.Left);
            return true;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            DesktopProfileScreenKt.ProfileContent$move((ProfileCursor)var13_19, (Function0<Unit>)var14_20, (List<Integer>)var15_21, (MutableState<ProfileCursor>)var16_22, ProfileMove.Right);
            return true;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            DesktopProfileScreenKt.ProfileContent$move((ProfileCursor)var13_19, (Function0<Unit>)var14_20, (List<Integer>)var15_21, (MutableState<ProfileCursor>)var16_22, ProfileMove.Up);
            return true;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopProfileScreenKt.ProfileContent$move((ProfileCursor)var13_19, (Function0<Unit>)var14_20, (List<Integer>)var15_21, (MutableState<ProfileCursor>)var16_22, ProfileMove.Down);
            return true;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
            void v7 = var13_19;
            void var3_7 = var5_11;
            void var52_46 = var8_14;
            void var51_44 = var10_16;
            void var50_41 = var6_12;
            void var49_38 = var19_25;
            var1_1 = var18_24;
            void var47_31 = var2_3;
            void var46_34 = var17_23;
            object = v7;
            object = v7;
            if (v7.getRow() == 0) {
                ProfileAction profileAction2 = (ProfileAction)((Object)CollectionsKt.getOrNull((List)var46_34, (int)((ProfileCursor)object).getCol()));
                if (profileAction2 != null) {
                    object = profileAction2;
                    DesktopProfileScreenKt.ProfileContent$perform((boolean)var47_31, (ProfileViewModel)var50_41, (ProfileNavigation)var1_1, (MutableState<DevicesCursor>)var51_44, (MutableState<Boolean>)var52_46, (MutableState<Boolean>)var3_7, (ProfileAction)((Object)object));
                    return true;
                } else {
                    if (var47_31 != false) return true;
                    DesktopProfileScreenKt.ProfileContent$perform((boolean)var47_31, (ProfileViewModel)var50_41, (ProfileNavigation)var1_1, (MutableState<DevicesCursor>)var51_44, (MutableState<Boolean>)var52_46, (MutableState<Boolean>)var3_7, ProfileAction.Points);
                }
                return true;
            } else if (((ProfileCursor)object).getRow() == 1) {
                var1_1.getOnList().invoke(ProfileListType.getEntries().get(((ProfileCursor)object).getCol()));
                return true;
            } else {
                ProfileShelf profileShelf = (ProfileShelf)CollectionsKt.getOrNull((List)var49_38, (int)ProfileGrid.shelfIndex(((ProfileCursor)object).getRow()));
                if (profileShelf == null) return true;
                ProfileShelf profileShelf2 = profileShelf;
                if (ProfileGrid.isHeaderRow(((ProfileCursor)object).getRow())) {
                    var1_1.getOnList().invoke((Object)profileShelf2.getType());
                    return true;
                } else {
                    ProfileAnimeItem profileAnimeItem = (ProfileAnimeItem)CollectionsKt.getOrNull(profileShelf2.getShown(), (int)((ProfileCursor)object).getCol());
                    if (profileAnimeItem == null) return true;
                    object = profileAnimeItem;
                    var1_1.getOnAnime().invoke((Object)((ProfileAnimeItem)object).getAnimeId());
                }
            }
            return true;
        }
        void var1_2 = var2_3;
        long l2 = KeyEvent_desktopKt.getKey-ZmokQxo((Object)var20_26);
        object = ProfileActions.INSTANCE;
        if (var1_2 == false && Key.equals-impl0((long)l2, (long)ProfileAction.Points.getKey-EK5gGoQ())) {
            profileAction = ProfileAction.Points;
        } else {
            Object v12;
            block50: {
                Iterable iterable = ProfileActions.visible((boolean)var1_2);
                for (Object t : iterable) {
                    ProfileAction profileAction3 = (ProfileAction)((Object)t);
                    if (!Key.equals-impl0((long)profileAction3.getKey-EK5gGoQ(), (long)l2)) continue;
                    v12 = t;
                    break block50;
                }
                v12 = null;
            }
            profileAction = v12;
        }
        if (profileAction == null) {
            return false;
        }
        object = profileAction;
        DesktopProfileScreenKt.ProfileContent$perform((boolean)var2_3, (ProfileViewModel)var6_12, (ProfileNavigation)var18_24, (MutableState<DevicesCursor>)var10_16, (MutableState<Boolean>)var8_14, (MutableState<Boolean>)var5_11, (ProfileAction)((Object)object));
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$ProfileContent$revokeConfirming(MutableState devicesCursor$delegate, ProfileViewModel $viewModel) {
        void var1_1;
        DesktopProfileScreenKt.ProfileContent$revokeConfirming((MutableState<DevicesCursor>)devicesCursor$delegate, (ProfileViewModel)var1_1);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ProfileAction.values().length];
            try {
                nArray[ProfileAction.Edit.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileAction.Appearance.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileAction.Devices.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileAction.Settings.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileAction.Downloads.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileAction.Points.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileAction.Logout.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

