package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasDecorKt;
import com.darkdeveloper.kawaiianimes.ui.components.ConfirmContent;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopConfirmModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.components.RailFocusKt;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceCallbacks;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceEditorState;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceModalKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000h\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\u001a/\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t\u001a?\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u0013\u001a\b\u0010\u0014\u001a\u00020\u0015H\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u0016²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020 X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020 X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020 X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020%X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020'X\u008a\u008e\u0002"}, d2 = {"LogoutAccent", "Landroidx/compose/ui/graphics/Color;", "J", "DesktopProfileScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;", "navigation", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileNavigation;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileNavigation;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ProfileContent", "state", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileUiState;", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileNavigation;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileUiState;Lcom/darkdeveloper/kawaiianimes/domain/model/User;Landroidx/compose/runtime/Composer;I)V", "logoutContent", "Lcom/darkdeveloper/kawaiianimes/ui/components/ConfirmContent;", "KawaiiAnimesKMP:composeApp", "editState", "Lcom/darkdeveloper/kawaiianimes/ui/profile/EditState;", "premiumSession", "Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionUiState;", "appearanceState", "Lcom/darkdeveloper/kawaiianimes/ui/profile/AppearanceEditState;", "cursor", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor;", "confirmLogout", "", "logoutConfirmFocused", "devicesOpen", "benefitsOpen", "selectedBenefit", "", "devicesCursor", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DevicesCursor;"})
@SourceDebugExtension({"SMAP\nDesktopProfileScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileScreenKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 13 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,359:1\n70#2:360\n67#2,9:361\n77#2:395\n70#2:537\n67#2,9:538\n77#2:633\n81#3,6:370\n88#3,6:385\n96#3:394\n81#3,6:547\n88#3,6:562\n96#3:632\n402#4,9:376\n411#4,3:391\n402#4,9:553\n411#4:568\n412#4,2:630\n75#5:396\n869#6:397\n866#6,6:398\n1047#7,3:404\n1050#7,3:408\n1047#7,6:411\n1047#7,6:417\n1047#7,6:423\n1047#7,6:429\n1047#7,6:435\n1047#7,6:441\n1047#7,6:447\n1047#7,6:453\n1047#7,6:459\n1047#7,6:465\n1047#7,6:471\n1047#7,6:477\n1047#7,6:483\n1047#7,6:489\n1047#7,6:495\n1047#7,6:501\n1047#7,6:507\n1047#7,6:513\n1047#7,6:519\n1047#7,6:525\n1047#7,6:531\n1047#7,6:570\n1047#7,6:576\n1047#7,6:582\n1047#7,6:588\n1047#7,6:594\n1047#7,6:600\n1047#7,6:606\n1047#7,6:612\n1047#7,6:618\n1047#7,6:624\n1047#7,6:660\n1047#7,6:666\n1047#7,6:672\n1047#7,6:678\n1047#7,6:684\n1047#7,6:690\n867#8:407\n142#9:569\n85#10:634\n85#10:635\n85#10:636\n85#10:637\n85#10:638\n117#10,2:639\n85#10:641\n117#10,2:642\n85#10:644\n117#10,2:645\n85#10:647\n117#10,2:648\n85#10:650\n117#10,2:651\n85#10:656\n117#10,2:657\n78#11:653\n111#11,2:654\n1#12:659\n2208#13,3:696\n*S KotlinDebug\n*F\n+ 1 DesktopProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileScreenKt\n*L\n66#1:360\n66#1:361,9\n66#1:395\n258#1:537\n258#1:538,9\n258#1:633\n66#1:370,6\n66#1:385,6\n66#1:394\n258#1:547,6\n258#1:562,6\n258#1:632\n66#1:376,9\n66#1:391,3\n258#1:553,9\n258#1:568\n258#1:630,2\n81#1:396\n82#1:397\n82#1:398,6\n82#1:404,3\n82#1:408,3\n86#1:411,6\n89#1:417,6\n90#1:423,6\n91#1:429,6\n92#1:435,6\n94#1:441,6\n95#1:447,6\n96#1:453,6\n97#1:459,6\n98#1:465,6\n99#1:471,6\n100#1:477,6\n101#1:483,6\n106#1:489,6\n109#1:495,6\n110#1:501,6\n111#1:507,6\n132#1:513,6\n133#1:519,6\n134#1:525,6\n262#1:531,6\n264#1:570,6\n312#1:576,6\n313#1:582,6\n329#1:588,6\n333#1:594,6\n334#1:600,6\n335#1:606,6\n337#1:612,6\n341#1:618,6\n345#1:624,6\n272#1:660,6\n278#1:666,6\n273#1:672,6\n277#1:678,6\n288#1:684,6\n299#1:690,6\n82#1:407\n264#1:569\n59#1:634\n78#1:635\n79#1:636\n80#1:637\n94#1:638\n94#1:639,2\n95#1:641\n95#1:642,2\n96#1:644\n96#1:645,2\n97#1:647\n97#1:648,2\n98#1:650\n98#1:651,2\n101#1:656\n101#1:657,2\n99#1:653\n99#1:654,2\n292#1:696,3\n*E\n"})
public final class DesktopProfileScreenKt {
    private static final long LogoutAccent = ColorKt.Color(4293874512L);

    /* JADX INFO: compiled from: DesktopProfileScreen.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileScreenKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProfileAction.values().length];
            try {
                iArr[ProfileAction.Edit.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProfileAction.Appearance.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProfileAction.Devices.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProfileAction.Settings.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProfileAction.Downloads.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProfileAction.Points.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProfileAction.Logout.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Unit DesktopProfileScreen$lambda$2(ProfileViewModel $viewModel, ProfileNavigation $navigation, int $$changed, Composer $composer, int $force) {
        DesktopProfileScreen($viewModel, $navigation, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$42(ProfileViewModel $viewModel, ProfileNavigation $navigation, ProfileUiState $state, User $user, int $$changed, Composer $composer, int $force) {
        ProfileContent($viewModel, $navigation, $state, $user, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1306554603, startOffset = 2762, endOffset = 3636)
    @Composable
    public static final void DesktopProfileScreen(ProfileViewModel viewModel, ProfileNavigation navigation, Composer $composer, int $changed) {
        Brush solidColor;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(navigation, "navigation");
        Composer $composer2 = $composer.startRestartGroup(-1306554603);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(navigation) : $composer2.changedInstance(navigation) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1306554603, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.DesktopProfileScreen (DesktopProfileScreen.kt:57)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            User user = DesktopProfileScreen$lambda$0(state$delegate).getUser();
            if (!DesktopProfileScreen$lambda$0(state$delegate).isLoading() && (!DesktopProfileScreen$lambda$0(state$delegate).isLoggedIn() || user == null)) {
                solidColor = Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279968832L)), Color.box-impl(ColorKt.Color(4278782220L))}), 0.0f, 0.0f, 0, 14, (Object) null);
            } else {
                solidColor = new SolidColor(ColorKt.Color(4278782220L), (DefaultConstructorMarker) null);
            }
            Brush background = solidColor;
            Modifier modifier$iv = BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), background, (Shape) null, 0.0f, 6, (Object) null);
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope $this$DesktopProfileScreen_u24lambda_u241 = BoxScopeInstance.INSTANCE;
            ChristmasDecorKt.ChristmasBethlehemSky($this$DesktopProfileScreen_u24lambda_u241.matchParentSize(Modifier.Companion), 0.0f, $composer2, 0, 2);
            if (!DesktopProfileScreen$lambda$0(state$delegate).isLoading()) {
                if (!DesktopProfileScreen$lambda$0(state$delegate).isLoggedIn() || user == null) {
                    $composer2.startReplaceGroup(-1612550697);
                    ProfileOnboardingKt.ProfileOnboarding(navigation.getOnLogin(), navigation.getOnRegister(), $composer2, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1547003559);
                    $composer2.startMovableGroup(-1612553506, Integer.valueOf(user.getId()));
                    ProfileUiState profileUiStateDesktopProfileScreen$lambda$0 = DesktopProfileScreen$lambda$0(state$delegate);
                    int i = ProfileViewModel.$stable | (14 & $dirty);
                    int i2 = ProfileNavigation.$stable;
                    ProfileContent(viewModel, navigation, profileUiStateDesktopProfileScreen$lambda$0, user, $composer2, i | (112 & $dirty) | (ProfileUiState.$stable << 6) | (User.$stable << 9));
                    $composer2.endMovableGroup();
                    $composer2.endReplaceGroup();
                }
            } else {
                $composer2.startReplaceGroup(1550310732);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8($this$DesktopProfileScreen_u24lambda_u241.align(Modifier.Companion, Alignment.Companion.getCenter()), Color.Companion.getWhite-0d7_KjU(), 0.0f, 0L, 0, 0.0f, $composer2, 48, 60);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return DesktopProfileScreen$lambda$2(r1, r2, r3, v3, v4);
            });
        }
    }

    private static final ProfileUiState DesktopProfileScreen$lambda$0(State<ProfileUiState> state) {
        return (ProfileUiState) state.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -711686475, startOffset = 3658, endOffset = 16284)
    @Composable
    private static final void ProfileContent(ProfileViewModel viewModel, ProfileNavigation navigation, ProfileUiState state, User user, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        Object obj17;
        Object obj18;
        Object obj19;
        Object obj20;
        Object obj21;
        Object obj22;
        Object obj23;
        Object obj24;
        Object obj25;
        Object obj26;
        Object obj27;
        Object obj28;
        Object obj29;
        Object obj30;
        Object obj31;
        Object obj32;
        Object obj33;
        Composer $composer2 = $composer.startRestartGroup(-711686475);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(navigation) : $composer2.changedInstance(navigation) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= ($changed & 4096) == 0 ? $composer2.changed(user) : $composer2.changedInstance(user) ? 2048 : 1024;
        }
        if ($composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-711686475, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileContent (DesktopProfileScreen.kt:76)");
            }
            State editState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getEditState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State premiumSession$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getPremiumSession(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State appearanceState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getAppearanceState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            CompositionLocal this_$iv = RailFocusKt.getLocalFocusNavigationRail();
            Function0 leaveToRail = (Function0) $composer2.consume(this_$iv);
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                obj = value$iv$iv;
            } else {
                obj = it$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) obj;
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
            boolean premium = user.isPremium() > 0;
            boolean invalid$iv = $composer2.changed(state.getFavorites()) | $composer2.changed(state.getWatching()) | $composer2.changed(state.getViews()) | $composer2.changed(state.getWatchLater());
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new ProfileLibrary(state.getFavorites(), state.getWatching(), state.getViews(), state.getWatchLater());
                $composer2.updateRememberedValue(value$iv);
                obj2 = value$iv;
            } else {
                obj2 = it$iv;
            }
            ProfileLibrary library = (ProfileLibrary) obj2;
            boolean invalid$iv2 = $composer2.changed(library);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = ProfileScreenKt.calculateLibraryStats(library.getFavorites(), library.getWatching(), library.getCompleted(), library.getWatchLater());
                $composer2.updateRememberedValue(value$iv2);
                obj3 = value$iv2;
            } else {
                obj3 = it$iv2;
            }
            ProfileLibraryStats stats = (ProfileLibraryStats) obj3;
            boolean invalid$iv3 = $composer2.changed(library);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = library.getShelves();
                $composer2.updateRememberedValue(value$iv3);
                obj4 = value$iv3;
            } else {
                obj4 = it$iv3;
            }
            List shelves = (List) obj4;
            boolean invalid$iv4 = $composer2.changed(premium);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                ProfileActions profileActions = ProfileActions.INSTANCE;
                Object value$iv4 = ProfileActions.visible(premium);
                $composer2.updateRememberedValue(value$iv4);
                obj5 = value$iv4;
            } else {
                obj5 = it$iv4;
            }
            List actions = (List) obj5;
            boolean invalid$iv5 = $composer2.changed(actions) | $composer2.changed(shelves) | $composer2.changed(premium);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                ProfileGrid profileGrid = ProfileGrid.INSTANCE;
                Object value$iv5 = ProfileGrid.rowSizes(actions.size() + (premium ? 0 : 1), shelves);
                $composer2.updateRememberedValue(value$iv5);
                obj6 = value$iv5;
            } else {
                obj6 = it$iv5;
            }
            List sizes = (List) obj6;
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                ProfileCursor.Companion companion = ProfileCursor.INSTANCE;
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default(ProfileCursor.Companion.getStart(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv6);
                obj7 = value$iv6;
            } else {
                obj7 = it$iv6;
            }
            MutableState cursor$delegate = (MutableState) obj7;
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv7);
                obj8 = value$iv7;
            } else {
                obj8 = it$iv7;
            }
            MutableState confirmLogout$delegate = (MutableState) obj8;
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv8);
                obj9 = value$iv8;
            } else {
                obj9 = it$iv8;
            }
            MutableState logoutConfirmFocused$delegate = (MutableState) obj9;
            Object it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv9 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv9);
                obj10 = value$iv9;
            } else {
                obj10 = it$iv9;
            }
            MutableState devicesOpen$delegate = (MutableState) obj10;
            boolean invalid$iv6 = $composer2.changed(user.getId());
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv10 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv10);
                obj11 = value$iv10;
            } else {
                obj11 = it$iv10;
            }
            MutableState benefitsOpen$delegate = (MutableState) obj11;
            boolean invalid$iv7 = $composer2.changed(user.getId());
            Object it$iv11 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv11 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv11);
                obj12 = value$iv11;
            } else {
                obj12 = it$iv11;
            }
            MutableIntState selectedBenefit$delegate = (MutableIntState) obj12;
            boolean invalid$iv8 = $composer2.changed(user.getId()) | $composer2.changed(premium) | $composer2.changed(ProfileContent$lambda$2(appearanceState$delegate).getOpen());
            Object it$iv12 = $composer2.rememberedValue();
            if (invalid$iv8 || it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv12 = new AppearanceEditorState(user, premium, premium);
                $composer2.updateRememberedValue(value$iv12);
                obj13 = value$iv12;
            } else {
                obj13 = it$iv12;
            }
            AppearanceEditorState editor = (AppearanceEditorState) obj13;
            Object it$iv13 = $composer2.rememberedValue();
            if (it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv13 = SnapshotStateKt.mutableStateOf$default(new DevicesCursor(0, null, false, 7), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv13);
                obj14 = value$iv13;
            } else {
                obj14 = it$iv13;
            }
            MutableState devicesCursor$delegate = (MutableState) obj14;
            ProfileGrid profileGrid2 = ProfileGrid.INSTANCE;
            ProfileCursor safeCursor = ProfileGrid.clamp(ProfileContent$lambda$9(cursor$delegate), sizes);
            boolean modalOpen = ProfileContent$lambda$12(confirmLogout$delegate) || ProfileContent$lambda$0(editState$delegate).isEditing() || ProfileContent$lambda$2(appearanceState$delegate).getOpen() || ProfileContent$lambda$18(devicesOpen$delegate) || ProfileContent$lambda$21(benefitsOpen$delegate);
            Integer numValueOf = Integer.valueOf(user.getId());
            boolean invalid$iv9 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv14 = $composer2.rememberedValue();
            if (invalid$iv9 || it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv14 = (Function2) new DesktopProfileScreenKt$ProfileContent$1$1(viewModel, null);
                numValueOf = numValueOf;
                $composer2.updateRememberedValue(value$iv14);
                obj15 = value$iv14;
            } else {
                obj15 = it$iv14;
            }
            EffectsKt.LaunchedEffect(numValueOf, (Function2) obj15, $composer2, 0);
            Boolean boolValueOf = Boolean.valueOf(ProfileContent$lambda$12(confirmLogout$delegate));
            Object it$iv15 = $composer2.rememberedValue();
            if (it$iv15 == Composer.Companion.getEmpty()) {
                Object value$iv15 = (Function2) new DesktopProfileScreenKt$ProfileContent$2$1(logoutConfirmFocused$delegate, null);
                boolValueOf = boolValueOf;
                $composer2.updateRememberedValue(value$iv15);
                obj16 = value$iv15;
            } else {
                obj16 = it$iv15;
            }
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj16, $composer2, 0);
            Boolean boolValueOf2 = Boolean.valueOf(premium);
            boolean invalid$iv10 = $composer2.changed(premium) | $composer2.changed(benefitsOpen$delegate);
            Object it$iv16 = $composer2.rememberedValue();
            if (invalid$iv10 || it$iv16 == Composer.Companion.getEmpty()) {
                Object value$iv16 = (Function2) new DesktopProfileScreenKt$ProfileContent$3$1(premium, benefitsOpen$delegate, null);
                boolValueOf2 = boolValueOf2;
                $composer2.updateRememberedValue(value$iv16);
                obj17 = value$iv16;
            } else {
                obj17 = it$iv16;
            }
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2) obj17, $composer2, 0);
            Integer numValueOf2 = Integer.valueOf(safeCursor.getRow());
            boolean invalid$iv11 = $composer2.changedInstance(safeCursor) | $composer2.changed(listState);
            Object it$iv17 = $composer2.rememberedValue();
            if (invalid$iv11 || it$iv17 == Composer.Companion.getEmpty()) {
                Object value$iv17 = (Function2) new DesktopProfileScreenKt$ProfileContent$4$1(safeCursor, listState, null);
                numValueOf2 = numValueOf2;
                $composer2.updateRememberedValue(value$iv17);
                obj18 = value$iv17;
            } else {
                obj18 = it$iv17;
            }
            EffectsKt.LaunchedEffect(numValueOf2, (Function2) obj18, $composer2, 0);
            boolean invalid$iv12 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv18 = $composer2.rememberedValue();
            if (invalid$iv12 || it$iv18 == Composer.Companion.getEmpty()) {
                Object value$iv18 = (KFunction) new DesktopProfileScreenKt$ProfileContent$appearanceCallbacks$1$1(viewModel);
                $composer2.updateRememberedValue(value$iv18);
                obj19 = value$iv18;
            } else {
                obj19 = it$iv18;
            }
            Function1 function1 = (KFunction) obj19;
            boolean invalid$iv13 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv19 = $composer2.rememberedValue();
            if (invalid$iv13 || it$iv19 == Composer.Companion.getEmpty()) {
                Object value$iv19 = (KFunction) new DesktopProfileScreenKt$ProfileContent$appearanceCallbacks$2$1(viewModel);
                function1 = function1;
                $composer2.updateRememberedValue(value$iv19);
                obj20 = value$iv19;
            } else {
                obj20 = it$iv19;
            }
            Function0 function0 = (KFunction) obj20;
            boolean invalid$iv14 = $composer2.changedInstance(scope) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv20 = $composer2.rememberedValue();
            if (invalid$iv14 || it$iv20 == Composer.Companion.getEmpty()) {
                Function1 function2 = function1;
                Object value$iv20 = (KFunction) new DesktopProfileScreenKt$ProfileContent$appearanceCallbacks$3$1(scope, viewModel);
                function1 = function2;
                function0 = function0;
                $composer2.updateRememberedValue(value$iv20);
                obj21 = value$iv20;
            } else {
                obj21 = it$iv20;
            }
            AppearanceCallbacks appearanceCallbacks = new AppearanceCallbacks(function1, function0, (KFunction) obj21);
            Modifier modifierKeyboardFocusGuard = KeyboardFocusGuardKt.keyboardFocusGuard(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Boolean.valueOf(modalOpen), !ProfileContent$lambda$0(editState$delegate).isEditing() && editor.getPicking() == null, $composer2, 6, 0);
            boolean invalid$iv15 = $composer2.changed(benefitsOpen$delegate) | $composer2.changed(selectedBenefit$delegate) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) | $composer2.changed(premiumSession$delegate) | $composer2.changed(appearanceState$delegate) | $composer2.changedInstance(editor) | $composer2.changed(editState$delegate) | $composer2.changedInstance(appearanceCallbacks) | $composer2.changed(premium) | $composer2.changedInstance(safeCursor) | $composer2.changed(leaveToRail) | $composer2.changedInstance(sizes) | $composer2.changedInstance(actions) | (($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(navigation))) | $composer2.changedInstance(shelves);
            Object it$iv21 = $composer2.rememberedValue();
            if (invalid$iv15 || it$iv21 == Composer.Companion.getEmpty()) {
                Object value$iv21 = (KFunction) new DesktopProfileScreenKt$ProfileContent$5$1(editor, appearanceCallbacks, premium, benefitsOpen$delegate, selectedBenefit$delegate, confirmLogout$delegate, viewModel, logoutConfirmFocused$delegate, devicesOpen$delegate, premiumSession$delegate, devicesCursor$delegate, appearanceState$delegate, editState$delegate, safeCursor, leaveToRail, sizes, cursor$delegate, actions, navigation, shelves);
                modifierKeyboardFocusGuard = modifierKeyboardFocusGuard;
                $composer2.updateRememberedValue(value$iv21);
                obj22 = value$iv21;
            } else {
                obj22 = it$iv21;
            }
            Modifier modifier$iv = KeyInputModifierKt.onKeyEvent(modifierKeyboardFocusGuard, (KFunction) obj22);
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            LazyListState lazyListState = listState;
            PaddingValues paddingValues = null;
            boolean z = false;
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(18.0f));
            Alignment.Horizontal horizontal = null;
            FlingBehavior flingBehavior = null;
            boolean z2 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv16 = $composer2.changedInstance(stats) | $composer2.changed(editState$delegate) | $composer2.changedInstance(safeCursor) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) | (($dirty & 7168) == 2048 || (($dirty & 4096) != 0 && $composer2.changedInstance(user))) | $composer2.changedInstance(actions) | $composer2.changed(premium) | (($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(navigation))) | $composer2.changed(selectedBenefit$delegate) | $composer2.changed(benefitsOpen$delegate) | $composer2.changedInstance(library) | $composer2.changedInstance(shelves);
            Object it$iv22 = $composer2.rememberedValue();
            if (invalid$iv16 || it$iv22 == Composer.Companion.getEmpty()) {
                Object value$iv22 = (v16) -> {
                    return ProfileContent$lambda$41$0$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, v16);
                };
                modifierFillMaxSize$default = modifierFillMaxSize$default;
                lazyListState = lazyListState;
                paddingValues = null;
                z = false;
                vertical = vertical;
                horizontal = null;
                flingBehavior = null;
                z2 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv22);
                obj23 = value$iv22;
            } else {
                obj23 = it$iv22;
            }
            LazyDslKt.LazyColumn(modifierFillMaxSize$default, lazyListState, paddingValues, z, vertical, horizontal, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj23, $composer2, 24582, 0, 1004);
            boolean zIsEditing = ProfileContent$lambda$0(editState$delegate).isEditing();
            String name = user.getName();
            String email = user.getEmail();
            boolean zIsLoading = ProfileContent$lambda$0(editState$delegate).isLoading();
            String error = ProfileContent$lambda$0(editState$delegate).getError();
            boolean invalid$iv17 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv23 = $composer2.rememberedValue();
            if (invalid$iv17 || it$iv23 == Composer.Companion.getEmpty()) {
                Object value$iv23 = (KFunction) new DesktopProfileScreenKt$ProfileContent$6$2$1(viewModel);
                zIsEditing = zIsEditing;
                name = name;
                email = email;
                zIsLoading = zIsLoading;
                error = error;
                $composer2.updateRememberedValue(value$iv23);
                obj24 = value$iv23;
            } else {
                obj24 = it$iv23;
            }
            Function4 function4 = (KFunction) obj24;
            boolean invalid$iv18 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv24 = $composer2.rememberedValue();
            if (invalid$iv18 || it$iv24 == Composer.Companion.getEmpty()) {
                boolean z3 = zIsEditing;
                Object value$iv24 = (KFunction) new DesktopProfileScreenKt$ProfileContent$6$3$1(viewModel);
                zIsEditing = z3;
                name = name;
                email = email;
                zIsLoading = zIsLoading;
                error = error;
                function4 = function4;
                $composer2.updateRememberedValue(value$iv24);
                obj25 = value$iv24;
            } else {
                obj25 = it$iv24;
            }
            ComposableSingletons$DesktopProfileScreenKt composableSingletons$DesktopProfileScreenKt = ComposableSingletons$DesktopProfileScreenKt.INSTANCE;
            ProfileEditModalKt.ProfileEditModal(zIsEditing, name, email, zIsLoading, error, function4, (KFunction) obj25, ComposableSingletons$DesktopProfileScreenKt.f85lambda$1406845655, $composer2, User32.WS_CAPTION);
            boolean open = ProfileContent$lambda$2(appearanceState$delegate).getOpen();
            boolean saving = ProfileContent$lambda$2(appearanceState$delegate).getSaving();
            boolean avatarLoading = ProfileContent$lambda$0(editState$delegate).getAvatarLoading();
            String error2 = ProfileContent$lambda$2(appearanceState$delegate).getError();
            if (error2 == null) {
                error2 = ProfileContent$lambda$0(editState$delegate).getError();
            }
            int i = (User.$stable << 3) | (112 & ($dirty >> 6)) | (AppearanceEditorState.$stable << 6);
            int i2 = AppearanceCallbacks.$stable;
            AppearanceModalKt.AppearanceModal(open, user, editor, saving, avatarLoading, error2, appearanceCallbacks, $composer2, i);
            boolean zProfileContent$lambda$18 = ProfileContent$lambda$18(devicesOpen$delegate);
            PremiumSessionUiState premiumSessionUiStateProfileContent$lambda$1 = ProfileContent$lambda$1(premiumSession$delegate);
            DevicesCursor devicesCursorProfileContent$lambda$28 = ProfileContent$lambda$28(devicesCursor$delegate);
            boolean invalid$iv19 = $composer2.changed(premiumSession$delegate) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv25 = $composer2.rememberedValue();
            if (invalid$iv19 || it$iv25 == Composer.Companion.getEmpty()) {
                Object value$iv25 = (v3) -> {
                    return ProfileContent$lambda$41$3$0(r0, r1, r2, v3);
                };
                zProfileContent$lambda$18 = zProfileContent$lambda$18;
                premiumSessionUiStateProfileContent$lambda$1 = premiumSessionUiStateProfileContent$lambda$1;
                devicesCursorProfileContent$lambda$28 = devicesCursorProfileContent$lambda$28;
                $composer2.updateRememberedValue(value$iv25);
                obj26 = value$iv25;
            } else {
                obj26 = it$iv25;
            }
            Function1 function3 = (Function1) obj26;
            boolean invalid$iv20 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv26 = $composer2.rememberedValue();
            if (invalid$iv20 || it$iv26 == Composer.Companion.getEmpty()) {
                boolean z4 = zProfileContent$lambda$18;
                Object it$iv27 = (KFunction) new DesktopProfileScreenKt$ProfileContent$6$5$1(devicesCursor$delegate, viewModel);
                zProfileContent$lambda$18 = z4;
                premiumSessionUiStateProfileContent$lambda$1 = premiumSessionUiStateProfileContent$lambda$1;
                devicesCursorProfileContent$lambda$28 = devicesCursorProfileContent$lambda$28;
                function3 = function3;
                $composer2.updateRememberedValue(it$iv27);
                obj27 = it$iv27;
            } else {
                obj27 = it$iv26;
            }
            Function0 function5 = (KFunction) obj27;
            Object it$iv28 = $composer2.rememberedValue();
            if (it$iv28 == Composer.Companion.getEmpty()) {
                boolean z5 = zProfileContent$lambda$18;
                Object value$iv26 = () -> {
                    return ProfileContent$lambda$41$5$0(r0);
                };
                zProfileContent$lambda$18 = z5;
                premiumSessionUiStateProfileContent$lambda$1 = premiumSessionUiStateProfileContent$lambda$1;
                devicesCursorProfileContent$lambda$28 = devicesCursorProfileContent$lambda$28;
                function3 = function3;
                function5 = function5;
                $composer2.updateRememberedValue(value$iv26);
                obj28 = value$iv26;
            } else {
                obj28 = it$iv28;
            }
            Function0 function6 = (Function0) obj28;
            Object it$iv29 = $composer2.rememberedValue();
            if (it$iv29 == Composer.Companion.getEmpty()) {
                boolean z6 = zProfileContent$lambda$18;
                Object value$iv27 = () -> {
                    return ProfileContent$lambda$41$6$0(r0);
                };
                zProfileContent$lambda$18 = z6;
                premiumSessionUiStateProfileContent$lambda$1 = premiumSessionUiStateProfileContent$lambda$1;
                devicesCursorProfileContent$lambda$28 = devicesCursorProfileContent$lambda$28;
                function3 = function3;
                function5 = function5;
                function6 = function6;
                $composer2.updateRememberedValue(value$iv27);
                obj29 = value$iv27;
            } else {
                obj29 = it$iv29;
            }
            PremiumDevicesModalKt.PremiumDevicesModal(zProfileContent$lambda$18, premiumSessionUiStateProfileContent$lambda$1, devicesCursorProfileContent$lambda$28, function3, function5, function6, (Function0) obj29, $composer2, 1769472 | (PremiumSessionUiState.$stable << 3) | (DevicesCursor.$stable << 6));
            boolean z7 = ProfileContent$lambda$21(benefitsOpen$delegate) && premium;
            int iProfileContent$lambda$24 = ProfileContent$lambda$24(selectedBenefit$delegate);
            boolean invalid$iv21 = $composer2.changed(selectedBenefit$delegate);
            Object it$iv30 = $composer2.rememberedValue();
            if (invalid$iv21 || it$iv30 == Composer.Companion.getEmpty()) {
                boolean z8 = z7;
                Object value$iv28 = (v1) -> {
                    return ProfileContent$lambda$41$7$0(r0, v1);
                };
                z7 = z8;
                iProfileContent$lambda$24 = iProfileContent$lambda$24;
                $composer2.updateRememberedValue(value$iv28);
                obj30 = value$iv28;
            } else {
                obj30 = it$iv30;
            }
            Function1 function7 = (Function1) obj30;
            boolean invalid$iv22 = $composer2.changed(benefitsOpen$delegate);
            Object it$iv31 = $composer2.rememberedValue();
            if (invalid$iv22 || it$iv31 == Composer.Companion.getEmpty()) {
                boolean z9 = z7;
                Object value$iv29 = () -> {
                    return ProfileContent$lambda$41$8$0(r0);
                };
                z7 = z9;
                iProfileContent$lambda$24 = iProfileContent$lambda$24;
                function7 = function7;
                $composer2.updateRememberedValue(value$iv29);
                obj31 = value$iv29;
            } else {
                obj31 = it$iv31;
            }
            ProfilePremiumCardKt.PremiumBenefitsModal(z7, iProfileContent$lambda$24, function7, (Function0) obj31, $composer2, 0);
            ConfirmContent confirmContentLogoutContent = ProfileContent$lambda$12(confirmLogout$delegate) ? logoutContent() : null;
            boolean zProfileContent$lambda$15 = ProfileContent$lambda$15(logoutConfirmFocused$delegate);
            boolean invalid$iv23 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv32 = $composer2.rememberedValue();
            if (invalid$iv23 || it$iv32 == Composer.Companion.getEmpty()) {
                ConfirmContent confirmContent = confirmContentLogoutContent;
                Object value$iv30 = () -> {
                    return ProfileContent$lambda$41$9$0(r0, r1);
                };
                confirmContentLogoutContent = confirmContent;
                zProfileContent$lambda$15 = zProfileContent$lambda$15;
                $composer2.updateRememberedValue(value$iv30);
                obj32 = value$iv30;
            } else {
                obj32 = it$iv32;
            }
            Function0 function8 = (Function0) obj32;
            Object it$iv33 = $composer2.rememberedValue();
            if (it$iv33 == Composer.Companion.getEmpty()) {
                ConfirmContent confirmContent2 = confirmContentLogoutContent;
                Object value$iv31 = () -> {
                    return ProfileContent$lambda$41$10$0(r0);
                };
                confirmContentLogoutContent = confirmContent2;
                zProfileContent$lambda$15 = zProfileContent$lambda$15;
                function8 = function8;
                $composer2.updateRememberedValue(value$iv31);
                obj33 = value$iv31;
            } else {
                obj33 = it$iv33;
            }
            int i3 = ConfirmContent.$stable;
            DesktopConfirmModalKt.DesktopConfirmModal(confirmContentLogoutContent, zProfileContent$lambda$15, function8, (Function0) obj33, $composer2, 3072);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return ProfileContent$lambda$42(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final EditState ProfileContent$lambda$0(State<EditState> state) {
        return (EditState) state.getValue();
    }

    private static final PremiumSessionUiState ProfileContent$lambda$1(State<PremiumSessionUiState> state) {
        return (PremiumSessionUiState) state.getValue();
    }

    private static final AppearanceEditState ProfileContent$lambda$2(State<AppearanceEditState> state) {
        return (AppearanceEditState) state.getValue();
    }

    private static final ProfileCursor ProfileContent$lambda$9(MutableState<ProfileCursor> mutableState) {
        return (ProfileCursor) ((State) mutableState).getValue();
    }

    private static final boolean ProfileContent$lambda$12(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void ProfileContent$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean ProfileContent$lambda$15(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProfileContent$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean ProfileContent$lambda$18(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void ProfileContent$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean ProfileContent$lambda$21(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProfileContent$lambda$22(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final int ProfileContent$lambda$24(MutableIntState $selectedBenefit$delegate) {
        return ((IntState) $selectedBenefit$delegate).getIntValue();
    }

    private static final DevicesCursor ProfileContent$lambda$28(MutableState<DevicesCursor> mutableState) {
        return (DevicesCursor) ((State) mutableState).getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void ProfileContent$perform(boolean premium, ProfileViewModel $viewModel, ProfileNavigation $navigation, MutableState<DevicesCursor> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, ProfileAction action) throws NoWhenBranchMatchedException {
        if (action == ProfileAction.Points && premium) {
            return;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[action.ordinal()]) {
            case 1:
                $viewModel.startEditing();
                return;
            case 2:
                $viewModel.openAppearance();
                return;
            case 3:
                mutableState.setValue(new DevicesCursor(0, null, false, 7));
                ProfileContent$lambda$19(mutableState2, true);
                $viewModel.refreshPremiumSession();
                return;
            case 4:
                $navigation.getOnSettings().invoke();
                return;
            case 5:
                $navigation.getOnDownloads().invoke();
                return;
            case 6:
                $navigation.getOnPoints().invoke();
                return;
            case 7:
                ProfileContent$lambda$13(mutableState3, true);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void ProfileContent$activate(ProfileCursor safeCursor, List<? extends ProfileAction> list, boolean premium, ProfileNavigation $navigation, List<ProfileShelf> list2, ProfileViewModel $viewModel, MutableState<DevicesCursor> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3) throws NoWhenBranchMatchedException {
        if (safeCursor.getRow() == 0) {
            ProfileAction p0 = (ProfileAction) CollectionsKt.getOrNull(list, safeCursor.getCol());
            if (p0 != null) {
                ProfileContent$perform(premium, $viewModel, $navigation, mutableState, mutableState2, mutableState3, p0);
                return;
            } else {
                if (premium) {
                    return;
                }
                ProfileContent$perform(premium, $viewModel, $navigation, mutableState, mutableState2, mutableState3, ProfileAction.Points);
                return;
            }
        }
        if (safeCursor.getRow() == 1) {
            $navigation.getOnList().invoke(ProfileListType.getEntries().get(safeCursor.getCol()));
            return;
        }
        ProfileGrid profileGrid = ProfileGrid.INSTANCE;
        ProfileShelf shelf = (ProfileShelf) CollectionsKt.getOrNull(list2, ProfileGrid.shelfIndex(safeCursor.getRow()));
        if (shelf != null) {
            ProfileGrid profileGrid2 = ProfileGrid.INSTANCE;
            if (!ProfileGrid.isHeaderRow(safeCursor.getRow())) {
                ProfileAnimeItem it = (ProfileAnimeItem) CollectionsKt.getOrNull(shelf.getShown(), safeCursor.getCol());
                if (it == null) {
                    return;
                }
                $navigation.getOnAnime().invoke(Integer.valueOf(it.getAnimeId()));
                return;
            }
            $navigation.getOnList().invoke(shelf.getType());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void ProfileContent$pickDevice(ProfileViewModel $viewModel, State<PremiumSessionUiState> state, MutableState<DevicesCursor> mutableState, int index) throws NoWhenBranchMatchedException {
        DevicesLogic devicesLogic = DevicesLogic.INSTANCE;
        DeviceRow row = (DeviceRow) CollectionsKt.getOrNull(DevicesLogic.rows(ProfileContent$lambda$1(state).getStatus()), index);
        if (row == null || ProfileContent$lambda$1(state).getLoading()) {
            return;
        }
        if (row instanceof DeviceRow.Device) {
            if (((DeviceRow.Device) row).getDevice().getCurrent()) {
                return;
            }
            ProfileContent$lambda$28(mutableState);
            mutableState.setValue(DevicesCursor.copy(index, ((DeviceRow.Device) row).getDevice(), false));
            return;
        }
        if (Intrinsics.areEqual(row, DeviceRow.Refresh.INSTANCE)) {
            $viewModel.refreshPremiumSession();
        } else {
            if (!Intrinsics.areEqual(row, DeviceRow.ActivateHere.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            $viewModel.activatePremiumHere();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProfileContent$revokeConfirming(MutableState<DevicesCursor> mutableState, ProfileViewModel $viewModel) {
        PremiumDevice it = ProfileContent$lambda$28(mutableState).getConfirming();
        if (it != null) {
            $viewModel.revokePremiumDevice(it.getDeviceId());
        }
        mutableState.setValue(DevicesCursor.copy$default$6da0a00f(ProfileContent$lambda$28(mutableState), 0, null, false, 1));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Not initialized variable reg: 4, insn: MOVE (r3 I:??) = (r4 I:??), block:B:34:0x00f4 */
    private static final boolean ProfileContent$handleDevices(ProfileViewModel $viewModel, State<PremiumSessionUiState> state, MutableState<DevicesCursor> mutableState, MutableState<Boolean> mutableState2, Object event) throws NoWhenBranchMatchedException {
        DevicesLogic devicesLogic = DevicesLogic.INSTANCE;
        int size = DevicesLogic.rows(ProfileContent$lambda$1(state).getStatus()).size();
        if (ProfileContent$lambda$28(mutableState).getConfirming() != null) {
            long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
            if (!Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getTab-EK5gGoQ())) {
                if (!Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                    if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                        return true;
                    }
                    mutableState.setValue(DevicesCursor.copy$default$6da0a00f(ProfileContent$lambda$28(mutableState), 0, null, false, 1));
                    return true;
                }
                if (ProfileContent$lambda$28(mutableState).getConfirmFocused() && !ProfileContent$lambda$1(state).getLoading()) {
                    ProfileContent$revokeConfirming(mutableState, $viewModel);
                    return true;
                }
                mutableState.setValue(DevicesCursor.copy$default$6da0a00f(ProfileContent$lambda$28(mutableState), 0, null, false, 1));
                return true;
            }
            mutableState.setValue(DevicesCursor.copy$default$6da0a00f(ProfileContent$lambda$28(mutableState), 0, null, !ProfileContent$lambda$28(mutableState).getConfirmFocused(), 3));
            return true;
        }
        long j2 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (!Key.equals-impl0(j2, Key.Companion.getDirectionUp-EK5gGoQ())) {
            if (!Key.equals-impl0(j2, Key.Companion.getDirectionDown-EK5gGoQ())) {
                if (!Key.equals-impl0(j2, Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0(j2, Key.Companion.getNumPadEnter-EK5gGoQ()) && !Key.equals-impl0(j2, Key.Companion.getSpacebar-EK5gGoQ())) {
                    if (Key.equals-impl0(j2, Key.Companion.getR-EK5gGoQ())) {
                        if (!ProfileContent$lambda$1(state).getLoading()) {
                            $viewModel.refreshPremiumSession();
                            return true;
                        }
                        return true;
                    }
                    if ((Key.equals-impl0(j2, Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0(j2, Key.Companion.getBackspace-EK5gGoQ())) && !ProfileContent$lambda$1(state).getLoading()) {
                        ProfileContent$lambda$19(mutableState2, false);
                        return true;
                    }
                    return true;
                }
                ProfileContent$pickDevice($viewModel, state, mutableState, ProfileContent$lambda$28(mutableState).getIndex());
                return true;
            }
            DevicesLogic devicesLogic2 = DevicesLogic.INSTANCE;
            mutableState.setValue(DevicesLogic.move(ProfileContent$lambda$28(mutableState), 1, size));
            return true;
        }
        DevicesLogic devicesLogic3 = DevicesLogic.INSTANCE;
        mutableState.setValue(DevicesLogic.move(ProfileContent$lambda$28(mutableState), -1, size));
        return true;
    }

    private static final boolean ProfileContent$handleLogout(ProfileViewModel $viewModel, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Object event) {
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (!Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getTab-EK5gGoQ())) {
            if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                if (ProfileContent$lambda$15(mutableState)) {
                    $viewModel.logout();
                }
                ProfileContent$lambda$13(mutableState2, false);
                return true;
            }
            if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                return true;
            }
            ProfileContent$lambda$13(mutableState2, false);
            return true;
        }
        ProfileContent$lambda$16(mutableState, !ProfileContent$lambda$15(mutableState));
        return true;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -86622444, startOffset = 12714, endOffset = 13626)
    @Composable
    private static final Unit ProfileContent$lambda$41$0$0$0(ProfileLibraryStats $stats, ProfileCursor $safeCursor, ProfileViewModel $viewModel, User $user, List $actions, boolean $premium, ProfileNavigation $navigation, MutableIntState $selectedBenefit$delegate, MutableState $benefitsOpen$delegate, State $editState$delegate, MutableState $cursor$delegate, MutableState $devicesCursor$delegate, MutableState $devicesOpen$delegate, MutableState $confirmLogout$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-86622444, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopProfileScreen.kt:265)");
            }
            ProfileText profileText = ProfileText.INSTANCE;
            String strSummary = ProfileText.summary($stats);
            boolean avatarLoading = ProfileContent$lambda$0($editState$delegate).getAvatarLoading();
            Integer numValueOf = Integer.valueOf($safeCursor.getCol());
            numValueOf.intValue();
            Integer num = $safeCursor.getRow() == 0 ? numValueOf : null;
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new DesktopProfileScreenKt$ProfileContent$6$1$1$1$2$1($viewModel);
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function0 function0 = (KFunction) obj;
            User user = $user;
            String str = strSummary;
            boolean z = avatarLoading;
            List list = $actions;
            Integer num2 = num;
            Function0 function1 = function0;
            boolean invalid$iv2 = $composer.changedInstance($actions) | $composer.changed($premium) | $composer.changedInstance($viewModel) | $composer.changedInstance($navigation);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v8) -> {
                    return ProfileContent$lambda$41$0$0$0$2$0(r0, r1, r2, r3, r4, r5, r6, r7, v8);
                };
                user = user;
                str = str;
                z = z;
                list = list;
                num2 = num2;
                function1 = function1;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Function1 function2 = (Function1) obj2;
            boolean invalid$iv3 = $composer.changedInstance($actions) | $composer.changed($premium) | $composer.changedInstance($viewModel) | $composer.changedInstance($navigation);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                User user2 = user;
                Object value$iv3 = () -> {
                    return ProfileContent$lambda$41$0$0$0$3$0(r0, r1, r2, r3, r4, r5, r6, r7);
                };
                user = user2;
                str = str;
                z = z;
                list = list;
                num2 = num2;
                function1 = function1;
                function2 = function2;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            Function0 function3 = (Function0) obj3;
            boolean invalid$iv4 = $composer.changed($selectedBenefit$delegate) | $composer.changed($benefitsOpen$delegate);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                User user3 = user;
                Object value$iv4 = (v2) -> {
                    return ProfileContent$lambda$41$0$0$0$4$0(r0, r1, v2);
                };
                user = user3;
                str = str;
                z = z;
                list = list;
                num2 = num2;
                function1 = function1;
                function2 = function2;
                function3 = function3;
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            ProfileHeroKt.ProfileHero(user, str, z, list, num2, function1, function2, function3, (Function1) obj4, null, $composer, User.$stable, 512);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit ProfileContent$lambda$41$0$0$0$3$0(List $actions, MutableState $cursor$delegate, boolean $premium, ProfileViewModel $viewModel, ProfileNavigation $navigation, MutableState $devicesCursor$delegate, MutableState $devicesOpen$delegate, MutableState $confirmLogout$delegate) throws NoWhenBranchMatchedException {
        $cursor$delegate.setValue(new ProfileCursor(0, $actions.size()));
        ProfileContent$perform($premium, $viewModel, $navigation, $devicesCursor$delegate, $devicesOpen$delegate, $confirmLogout$delegate, ProfileAction.Points);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$41$0$0$0$4$0(MutableIntState $selectedBenefit$delegate, MutableState $benefitsOpen$delegate, int it) {
        $selectedBenefit$delegate.setIntValue(it);
        ProfileContent$lambda$22($benefitsOpen$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit ProfileContent$lambda$41$0$0$0$2$0(List $actions, MutableState $cursor$delegate, boolean $premium, ProfileViewModel $viewModel, ProfileNavigation $navigation, MutableState $devicesCursor$delegate, MutableState $devicesOpen$delegate, MutableState $confirmLogout$delegate, ProfileAction action) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(action, "action");
        $cursor$delegate.setValue(new ProfileCursor(0, $actions.indexOf(action)));
        ProfileContent$perform($premium, $viewModel, $navigation, $devicesCursor$delegate, $devicesOpen$delegate, $confirmLogout$delegate, action);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1103471741, startOffset = 13659, endOffset = 13925)
    @Composable
    private static final Unit ProfileContent$lambda$41$0$0$1(ProfileLibrary $library, ProfileCursor $safeCursor, ProfileNavigation $navigation, LazyItemScope $this$item, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1103471741, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopProfileScreen.kt:284)");
            }
            Integer numValueOf = Integer.valueOf($safeCursor.getCol());
            numValueOf.intValue();
            ProfileLibrary profileLibrary = $library;
            Integer num = Boolean.valueOf($safeCursor.getRow() == 1).booleanValue() ? numValueOf : null;
            boolean invalid$iv = $composer.changedInstance($navigation);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v1) -> {
                    return ProfileContent$lambda$41$0$0$1$1$0(r0, v1);
                };
                profileLibrary = profileLibrary;
                num = num;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ProfileLibraryKt.ProfileListCards(profileLibrary, num, (Function1) obj, null, $composer, ProfileLibrary.$stable, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$41$0$0$1$1$0(ProfileNavigation $navigation, ProfileListType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $navigation.getOnList().invoke(it);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$41$0$0$2$0$1$0(ProfileNavigation $navigation, ProfileShelf $shelf) {
        $navigation.getOnList().invoke($shelf.getType());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit ProfileContent$lambda$41$3$0(MutableState $devicesCursor$delegate, ProfileViewModel $viewModel, State $premiumSession$delegate, int index) throws NoWhenBranchMatchedException {
        $devicesCursor$delegate.setValue(DevicesCursor.copy$default$6da0a00f(ProfileContent$lambda$28($devicesCursor$delegate), index, null, false, 6));
        ProfileContent$pickDevice($viewModel, $premiumSession$delegate, $devicesCursor$delegate, index);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$41$5$0(MutableState $devicesCursor$delegate) {
        $devicesCursor$delegate.setValue(DevicesCursor.copy$default$6da0a00f(ProfileContent$lambda$28($devicesCursor$delegate), 0, null, false, 1));
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$41$6$0(MutableState $devicesOpen$delegate) {
        ProfileContent$lambda$19($devicesOpen$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$41$7$0(MutableIntState $selectedBenefit$delegate, int it) {
        $selectedBenefit$delegate.setIntValue(it);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$41$8$0(MutableState $benefitsOpen$delegate) {
        ProfileContent$lambda$22($benefitsOpen$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$41$9$0(ProfileViewModel $viewModel, MutableState $confirmLogout$delegate) {
        ProfileContent$lambda$13($confirmLogout$delegate, false);
        $viewModel.logout();
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$41$10$0(MutableState $confirmLogout$delegate) {
        ProfileContent$lambda$13($confirmLogout$delegate, false);
        return Unit.INSTANCE;
    }

    private static final ConfirmContent logoutContent() {
        return new ConfirmContent(ExitToAppKt.getExitToApp(Icons.AutoMirrored.Filled.INSTANCE), LogoutAccent, "¿Cerrar sesión?", (String) null, "Tendrás que volver a iniciar sesión para ver tus listas", "Cerrar sesión", "Quedarme", (byte) 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void ProfileContent$move(ProfileCursor safeCursor, Function0<Unit> function0, List<Integer> list, MutableState<ProfileCursor> mutableState, ProfileMove move) throws NoWhenBranchMatchedException {
        ProfileCursor profileCursorClamp;
        if (move == ProfileMove.Left && safeCursor.getCol() == 0) {
            function0.invoke();
            return;
        }
        ProfileGrid profileGrid = ProfileGrid.INSTANCE;
        Intrinsics.checkNotNullParameter(safeCursor, "cursor");
        Intrinsics.checkNotNullParameter(move, "move");
        Intrinsics.checkNotNullParameter(list, "sizes");
        ProfileCursor profileCursorClamp2 = ProfileGrid.clamp(safeCursor, list);
        switch (ProfileGrid.WhenMappings.$EnumSwitchMapping$0[move.ordinal()]) {
            case 1:
                profileCursorClamp = ProfileCursor.copy$default$1cc07dc(profileCursorClamp2, 0, RangesKt.coerceAtLeast(profileCursorClamp2.getCol() - 1, 0), 1);
                break;
            case 2:
                profileCursorClamp = ProfileCursor.copy$default$1cc07dc(profileCursorClamp2, 0, RangesKt.coerceAtMost(profileCursorClamp2.getCol() + 1, list.get(profileCursorClamp2.getRow()).intValue() - 1), 1);
                break;
            case 3:
                profileCursorClamp = profileCursorClamp2.getRow() != 0 ? ProfileGrid.clamp(new ProfileCursor(profileCursorClamp2.getRow() - 1, profileCursorClamp2.getCol()), list) : profileCursorClamp2;
                break;
            case 4:
                profileCursorClamp = profileCursorClamp2.getRow() < CollectionsKt.getLastIndex(list) ? ProfileGrid.clamp(new ProfileCursor(profileCursorClamp2.getRow() + 1, profileCursorClamp2.getCol()), list) : profileCursorClamp2;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        mutableState.setValue(profileCursorClamp);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final boolean ProfileContent$handleKey(AppearanceEditorState editor, AppearanceCallbacks appearanceCallbacks, boolean premium, MutableState<Boolean> mutableState, MutableIntState selectedBenefit$delegate, MutableState<Boolean> mutableState2, ProfileViewModel $viewModel, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, State<PremiumSessionUiState> state, MutableState<DevicesCursor> mutableState5, State<AppearanceEditState> state2, State<EditState> state3, ProfileCursor safeCursor, Function0<Unit> function0, List<Integer> list, MutableState<ProfileCursor> mutableState6, List<? extends ProfileAction> list2, ProfileNavigation $navigation, List<ProfileShelf> list3, Object event) throws NoWhenBranchMatchedException {
        Object obj;
        ProfileAction profileAction;
        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
            return false;
        }
        if (ProfileContent$lambda$21(mutableState)) {
            long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
            if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                selectedBenefit$delegate.setIntValue(RangesKt.coerceAtLeast(ProfileContent$lambda$24(selectedBenefit$delegate) - 1, 0));
                return true;
            }
            if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
                selectedBenefit$delegate.setIntValue(RangesKt.coerceAtMost(ProfileContent$lambda$24(selectedBenefit$delegate) + 1, CollectionsKt.getLastIndex(ProfilePremiumCardKt.getPremiumBenefits())));
                return true;
            }
            if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                return true;
            }
            ProfileContent$lambda$22(mutableState, false);
            return true;
        }
        if (ProfileContent$lambda$12(mutableState2)) {
            long j2 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
            if (Key.equals-impl0(j2, Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0(j2, Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0(j2, Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0(j2, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j2, Key.Companion.getTab-EK5gGoQ())) {
                ProfileContent$lambda$16(mutableState3, !ProfileContent$lambda$15(mutableState3));
                return true;
            }
            if (Key.equals-impl0(j2, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j2, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                if (ProfileContent$lambda$15(mutableState3)) {
                    $viewModel.logout();
                }
                ProfileContent$lambda$13(mutableState2, false);
                return true;
            }
            if (!Key.equals-impl0(j2, Key.Companion.getEscape-EK5gGoQ())) {
                return true;
            }
            ProfileContent$lambda$13(mutableState2, false);
            return true;
        }
        if (ProfileContent$lambda$18(mutableState4)) {
            DevicesLogic devicesLogic = DevicesLogic.INSTANCE;
            int size = DevicesLogic.rows(ProfileContent$lambda$1(state).getStatus()).size();
            if (ProfileContent$lambda$28(mutableState5).getConfirming() != null) {
                long j3 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                if (Key.equals-impl0(j3, Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getTab-EK5gGoQ())) {
                    mutableState5.setValue(DevicesCursor.copy$default$6da0a00f(ProfileContent$lambda$28(mutableState5), 0, null, !ProfileContent$lambda$28(mutableState5).getConfirmFocused(), 3));
                    return true;
                }
                if (!Key.equals-impl0(j3, Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0(j3, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                    if (!Key.equals-impl0(j3, Key.Companion.getEscape-EK5gGoQ())) {
                        return true;
                    }
                    mutableState5.setValue(DevicesCursor.copy$default$6da0a00f(ProfileContent$lambda$28(mutableState5), 0, null, false, 1));
                    return true;
                }
                if (!ProfileContent$lambda$28(mutableState5).getConfirmFocused() || ProfileContent$lambda$1(state).getLoading()) {
                    mutableState5.setValue(DevicesCursor.copy$default$6da0a00f(ProfileContent$lambda$28(mutableState5), 0, null, false, 1));
                    return true;
                }
                ProfileContent$revokeConfirming(mutableState5, $viewModel);
                return true;
            }
            long j4 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
            if (Key.equals-impl0(j4, Key.Companion.getDirectionUp-EK5gGoQ())) {
                DevicesLogic devicesLogic2 = DevicesLogic.INSTANCE;
                mutableState5.setValue(DevicesLogic.move(ProfileContent$lambda$28(mutableState5), -1, size));
                return true;
            }
            if (Key.equals-impl0(j4, Key.Companion.getDirectionDown-EK5gGoQ())) {
                DevicesLogic devicesLogic3 = DevicesLogic.INSTANCE;
                mutableState5.setValue(DevicesLogic.move(ProfileContent$lambda$28(mutableState5), 1, size));
                return true;
            }
            if (Key.equals-impl0(j4, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j4, Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0(j4, Key.Companion.getSpacebar-EK5gGoQ())) {
                ProfileContent$pickDevice($viewModel, state, mutableState5, ProfileContent$lambda$28(mutableState5).getIndex());
                return true;
            }
            if (Key.equals-impl0(j4, Key.Companion.getR-EK5gGoQ())) {
                if (ProfileContent$lambda$1(state).getLoading()) {
                    return true;
                }
                $viewModel.refreshPremiumSession();
                return true;
            }
            if ((!Key.equals-impl0(j4, Key.Companion.getEscape-EK5gGoQ()) && !Key.equals-impl0(j4, Key.Companion.getBackspace-EK5gGoQ())) || ProfileContent$lambda$1(state).getLoading()) {
                return true;
            }
            ProfileContent$lambda$19(mutableState4, false);
            return true;
        }
        if (ProfileContent$lambda$2(state2).getOpen()) {
            return editor.m1715handleKeyjhbQyNo(event, ProfileContent$lambda$2(state2).getSaving() || ProfileContent$lambda$0(state3).getAvatarLoading(), 5, appearanceCallbacks);
        }
        if (ProfileContent$lambda$0(state3).isEditing()) {
            return false;
        }
        if (premium && Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getB-EK5gGoQ())) {
            selectedBenefit$delegate.setIntValue(0);
            ProfileContent$lambda$22(mutableState, true);
            return true;
        }
        long j5 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j5, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            ProfileContent$move(safeCursor, function0, list, mutableState6, ProfileMove.Left);
            return true;
        }
        if (Key.equals-impl0(j5, Key.Companion.getDirectionRight-EK5gGoQ())) {
            ProfileContent$move(safeCursor, function0, list, mutableState6, ProfileMove.Right);
            return true;
        }
        if (Key.equals-impl0(j5, Key.Companion.getDirectionUp-EK5gGoQ())) {
            ProfileContent$move(safeCursor, function0, list, mutableState6, ProfileMove.Up);
            return true;
        }
        if (Key.equals-impl0(j5, Key.Companion.getDirectionDown-EK5gGoQ())) {
            ProfileContent$move(safeCursor, function0, list, mutableState6, ProfileMove.Down);
            return true;
        }
        if (!Key.equals-impl0(j5, Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0(j5, Key.Companion.getNumPadEnter-EK5gGoQ()) && !Key.equals-impl0(j5, Key.Companion.getSpacebar-EK5gGoQ())) {
            ProfileActions profileActions = ProfileActions.INSTANCE;
            long j6 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
            if (premium || !Key.equals-impl0(j6, ProfileAction.Points.m1652getKeyEK5gGoQ())) {
                Iterator<T> it = ProfileActions.visible(premium).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    Object next = it.next();
                    if (Key.equals-impl0(((ProfileAction) next).m1652getKeyEK5gGoQ(), j6)) {
                        obj = next;
                        break;
                    }
                }
                profileAction = (ProfileAction) obj;
            } else {
                profileAction = ProfileAction.Points;
            }
            if (profileAction == null) {
                return false;
            }
            ProfileAction action = profileAction;
            ProfileContent$perform(premium, $viewModel, $navigation, mutableState5, mutableState4, mutableState2, action);
            return true;
        }
        if (safeCursor.getRow() == 0) {
            ProfileAction profileAction2 = (ProfileAction) CollectionsKt.getOrNull(list2, safeCursor.getCol());
            if (profileAction2 != null) {
                ProfileContent$perform(premium, $viewModel, $navigation, mutableState5, mutableState4, mutableState2, profileAction2);
                return true;
            }
            if (premium) {
                return true;
            }
            ProfileContent$perform(premium, $viewModel, $navigation, mutableState5, mutableState4, mutableState2, ProfileAction.Points);
            return true;
        }
        if (safeCursor.getRow() == 1) {
            $navigation.getOnList().invoke(ProfileListType.getEntries().get(safeCursor.getCol()));
            return true;
        }
        ProfileGrid profileGrid = ProfileGrid.INSTANCE;
        ProfileShelf profileShelf = (ProfileShelf) CollectionsKt.getOrNull(list3, ProfileGrid.shelfIndex(safeCursor.getRow()));
        if (profileShelf == null) {
            return true;
        }
        ProfileGrid profileGrid2 = ProfileGrid.INSTANCE;
        if (ProfileGrid.isHeaderRow(safeCursor.getRow())) {
            $navigation.getOnList().invoke(profileShelf.getType());
            return true;
        }
        ProfileAnimeItem profileAnimeItem = (ProfileAnimeItem) CollectionsKt.getOrNull(profileShelf.getShown(), safeCursor.getCol());
        if (profileAnimeItem == null) {
            return true;
        }
        $navigation.getOnAnime().invoke(Integer.valueOf(profileAnimeItem.getAnimeId()));
        return true;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 253638750, startOffset = 14108, endOffset = 14547)
    @Composable
    private static final Unit ProfileContent$lambda$41$0$0$2$0(ProfileShelf $shelf, ProfileCursor $safeCursor, int $index, ProfileNavigation $navigation, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(253638750, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopProfileScreen.kt:293)");
            }
            int row = $safeCursor.getRow();
            ProfileGrid profileGrid = ProfileGrid.INSTANCE;
            boolean z = row == ProfileGrid.headerRow($index);
            Integer numValueOf = Integer.valueOf($safeCursor.getCol());
            numValueOf.intValue();
            boolean z2 = z;
            int row2 = $safeCursor.getRow();
            ProfileGrid profileGrid2 = ProfileGrid.INSTANCE;
            Boolean boolValueOf = Boolean.valueOf(row2 == ProfileGrid.headerRow($index) + 1);
            ProfileShelf profileShelf = $shelf;
            boolean z3 = z2;
            Integer num = boolValueOf.booleanValue() ? numValueOf : null;
            Function1<Integer, Unit> onAnime = $navigation.getOnAnime();
            boolean invalid$iv = $composer.changedInstance($navigation) | $composer.changedInstance($shelf);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return ProfileContent$lambda$41$0$0$2$0$1$0(r0, r1);
                };
                profileShelf = profileShelf;
                z3 = z3;
                num = num;
                onAnime = onAnime;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ProfileLibraryKt.ProfileShelfRow(profileShelf, z3, num, onAnime, (Function0) obj, null, $composer, ProfileShelf.$stable, 32);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit ProfileContent$lambda$41$0$0(ProfileLibrary $library, List $shelves, ProfileLibraryStats $stats, ProfileCursor $safeCursor, ProfileViewModel $viewModel, User $user, List $actions, boolean $premium, ProfileNavigation $navigation, MutableIntState $selectedBenefit$delegate, MutableState $benefitsOpen$delegate, State $editState$delegate, MutableState $cursor$delegate, MutableState $devicesCursor$delegate, MutableState $devicesOpen$delegate, MutableState $confirmLogout$delegate, LazyListScope $this$LazyColumn) {
        boolean z;
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default($this$LazyColumn, "hero", (Object) null, ComposableLambdaKt.composableLambdaInstance(-86622444, true, (v14, v15, v16) -> {
            return ProfileContent$lambda$41$0$0$0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, v14, v15, v16);
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "lists", (Object) null, ComposableLambdaKt.composableLambdaInstance(1103471741, true, (v3, v4, v5) -> {
            return ProfileContent$lambda$41$0$0$1(r5, r6, r7, v3, v4, v5);
        }), 2, (Object) null);
        Iterable entries = ProfileListType.getEntries();
        if (!(entries instanceof Collection) || !((Collection) entries).isEmpty()) {
            Iterator it = entries.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!$library.items((ProfileListType) it.next()).isEmpty()) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
            break;
        }
        if (z) {
            ComposableSingletons$DesktopProfileScreenKt composableSingletons$DesktopProfileScreenKt = ComposableSingletons$DesktopProfileScreenKt.INSTANCE;
            LazyListScope.item$default($this$LazyColumn, "empty", (Object) null, ComposableSingletons$DesktopProfileScreenKt.lambda$1206982617, 2, (Object) null);
        }
        List $this$forEachIndexed$iv = $shelves;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index = index$iv;
            index$iv++;
            if (index < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ProfileShelf shelf = (ProfileShelf) item$iv;
            LazyListScope.item$default($this$LazyColumn, "shelf-" + shelf.getType(), (Object) null, ComposableLambdaKt.composableLambdaInstance(253638750, true, (v4, v5, v6) -> {
                return ProfileContent$lambda$41$0$0$2$0(r5, r6, r7, r8, v4, v5, v6);
            }), 2, (Object) null);
        }
        ComposableSingletons$DesktopProfileScreenKt composableSingletons$DesktopProfileScreenKt2 = ComposableSingletons$DesktopProfileScreenKt.INSTANCE;
        LazyListScope.item$default($this$LazyColumn, "end", (Object) null, ComposableSingletons$DesktopProfileScreenKt.f84lambda$1845741348, 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final /* synthetic */ boolean access$ProfileContent$handleKey(AppearanceEditorState editor, AppearanceCallbacks appearanceCallbacks, boolean premium, MutableState benefitsOpen$delegate, MutableIntState selectedBenefit$delegate, MutableState confirmLogout$delegate, ProfileViewModel $viewModel, MutableState logoutConfirmFocused$delegate, MutableState devicesOpen$delegate, State premiumSession$delegate, MutableState devicesCursor$delegate, State appearanceState$delegate, State editState$delegate, ProfileCursor safeCursor, Function0 leaveToRail, List sizes, MutableState cursor$delegate, List actions, ProfileNavigation $navigation, List shelves, Object event) throws NoWhenBranchMatchedException {
        Object obj;
        ProfileAction profileAction;
        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
            return false;
        }
        if (ProfileContent$lambda$21(benefitsOpen$delegate)) {
            long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
            if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                selectedBenefit$delegate.setIntValue(RangesKt.coerceAtLeast(ProfileContent$lambda$24(selectedBenefit$delegate) - 1, 0));
                return true;
            }
            if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
                selectedBenefit$delegate.setIntValue(RangesKt.coerceAtMost(ProfileContent$lambda$24(selectedBenefit$delegate) + 1, CollectionsKt.getLastIndex(ProfilePremiumCardKt.getPremiumBenefits())));
                return true;
            }
            if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                return true;
            }
            ProfileContent$lambda$22(benefitsOpen$delegate, false);
            return true;
        }
        if (ProfileContent$lambda$12(confirmLogout$delegate)) {
            long j2 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
            if (Key.equals-impl0(j2, Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0(j2, Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0(j2, Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0(j2, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j2, Key.Companion.getTab-EK5gGoQ())) {
                ProfileContent$lambda$16(logoutConfirmFocused$delegate, !ProfileContent$lambda$15(logoutConfirmFocused$delegate));
                return true;
            }
            if (Key.equals-impl0(j2, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j2, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                if (ProfileContent$lambda$15(logoutConfirmFocused$delegate)) {
                    $viewModel.logout();
                }
                ProfileContent$lambda$13(confirmLogout$delegate, false);
                return true;
            }
            if (!Key.equals-impl0(j2, Key.Companion.getEscape-EK5gGoQ())) {
                return true;
            }
            ProfileContent$lambda$13(confirmLogout$delegate, false);
            return true;
        }
        if (ProfileContent$lambda$18(devicesOpen$delegate)) {
            DevicesLogic devicesLogic = DevicesLogic.INSTANCE;
            int size = DevicesLogic.rows(ProfileContent$lambda$1(premiumSession$delegate).getStatus()).size();
            if (ProfileContent$lambda$28(devicesCursor$delegate).getConfirming() != null) {
                long j3 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                if (Key.equals-impl0(j3, Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getTab-EK5gGoQ())) {
                    devicesCursor$delegate.setValue(DevicesCursor.copy$default$6da0a00f(ProfileContent$lambda$28(devicesCursor$delegate), 0, null, !ProfileContent$lambda$28(devicesCursor$delegate).getConfirmFocused(), 3));
                } else if (Key.equals-impl0(j3, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                    if (!ProfileContent$lambda$28(devicesCursor$delegate).getConfirmFocused() || ProfileContent$lambda$1(premiumSession$delegate).getLoading()) {
                        devicesCursor$delegate.setValue(DevicesCursor.copy$default$6da0a00f(ProfileContent$lambda$28(devicesCursor$delegate), 0, null, false, 1));
                    } else {
                        ProfileContent$revokeConfirming(devicesCursor$delegate, $viewModel);
                    }
                } else if (Key.equals-impl0(j3, Key.Companion.getEscape-EK5gGoQ())) {
                    devicesCursor$delegate.setValue(DevicesCursor.copy$default$6da0a00f(ProfileContent$lambda$28(devicesCursor$delegate), 0, null, false, 1));
                }
                return true;
            }
            long j4 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
            if (Key.equals-impl0(j4, Key.Companion.getDirectionUp-EK5gGoQ())) {
                DevicesLogic devicesLogic2 = DevicesLogic.INSTANCE;
                devicesCursor$delegate.setValue(DevicesLogic.move(ProfileContent$lambda$28(devicesCursor$delegate), -1, size));
                return true;
            }
            if (Key.equals-impl0(j4, Key.Companion.getDirectionDown-EK5gGoQ())) {
                DevicesLogic devicesLogic3 = DevicesLogic.INSTANCE;
                devicesCursor$delegate.setValue(DevicesLogic.move(ProfileContent$lambda$28(devicesCursor$delegate), 1, size));
                return true;
            }
            if (Key.equals-impl0(j4, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j4, Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0(j4, Key.Companion.getSpacebar-EK5gGoQ())) {
                ProfileContent$pickDevice($viewModel, premiumSession$delegate, devicesCursor$delegate, ProfileContent$lambda$28(devicesCursor$delegate).getIndex());
                return true;
            }
            if (Key.equals-impl0(j4, Key.Companion.getR-EK5gGoQ())) {
                if (ProfileContent$lambda$1(premiumSession$delegate).getLoading()) {
                    return true;
                }
                $viewModel.refreshPremiumSession();
                return true;
            }
            if ((!Key.equals-impl0(j4, Key.Companion.getEscape-EK5gGoQ()) && !Key.equals-impl0(j4, Key.Companion.getBackspace-EK5gGoQ())) || ProfileContent$lambda$1(premiumSession$delegate).getLoading()) {
                return true;
            }
            ProfileContent$lambda$19(devicesOpen$delegate, false);
            return true;
        }
        if (ProfileContent$lambda$2(appearanceState$delegate).getOpen()) {
            return editor.m1715handleKeyjhbQyNo(event, ProfileContent$lambda$2(appearanceState$delegate).getSaving() || ProfileContent$lambda$0(editState$delegate).getAvatarLoading(), 5, appearanceCallbacks);
        }
        if (ProfileContent$lambda$0(editState$delegate).isEditing()) {
            return false;
        }
        if (premium && Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getB-EK5gGoQ())) {
            selectedBenefit$delegate.setIntValue(0);
            ProfileContent$lambda$22(benefitsOpen$delegate, true);
        } else {
            long j5 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
            if (Key.equals-impl0(j5, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                ProfileContent$move(safeCursor, leaveToRail, sizes, cursor$delegate, ProfileMove.Left);
            } else if (Key.equals-impl0(j5, Key.Companion.getDirectionRight-EK5gGoQ())) {
                ProfileContent$move(safeCursor, leaveToRail, sizes, cursor$delegate, ProfileMove.Right);
            } else if (Key.equals-impl0(j5, Key.Companion.getDirectionUp-EK5gGoQ())) {
                ProfileContent$move(safeCursor, leaveToRail, sizes, cursor$delegate, ProfileMove.Up);
            } else if (Key.equals-impl0(j5, Key.Companion.getDirectionDown-EK5gGoQ())) {
                ProfileContent$move(safeCursor, leaveToRail, sizes, cursor$delegate, ProfileMove.Down);
            } else if (!Key.equals-impl0(j5, Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0(j5, Key.Companion.getNumPadEnter-EK5gGoQ()) && !Key.equals-impl0(j5, Key.Companion.getSpacebar-EK5gGoQ())) {
                ProfileActions profileActions = ProfileActions.INSTANCE;
                long j6 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                if (premium || !Key.equals-impl0(j6, ProfileAction.Points.m1652getKeyEK5gGoQ())) {
                    Iterator<T> it = ProfileActions.visible(premium).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        Object next = it.next();
                        if (Key.equals-impl0(((ProfileAction) next).m1652getKeyEK5gGoQ(), j6)) {
                            obj = next;
                            break;
                        }
                    }
                    profileAction = (ProfileAction) obj;
                } else {
                    profileAction = ProfileAction.Points;
                }
                if (profileAction == null) {
                    return false;
                }
                ProfileContent$perform(premium, $viewModel, $navigation, devicesCursor$delegate, devicesOpen$delegate, confirmLogout$delegate, profileAction);
            } else if (safeCursor.getRow() == 0) {
                ProfileAction profileAction2 = (ProfileAction) CollectionsKt.getOrNull(actions, safeCursor.getCol());
                if (profileAction2 != null) {
                    ProfileContent$perform(premium, $viewModel, $navigation, devicesCursor$delegate, devicesOpen$delegate, confirmLogout$delegate, profileAction2);
                } else if (!premium) {
                    ProfileContent$perform(premium, $viewModel, $navigation, devicesCursor$delegate, devicesOpen$delegate, confirmLogout$delegate, ProfileAction.Points);
                }
            } else if (safeCursor.getRow() == 1) {
                $navigation.getOnList().invoke(ProfileListType.getEntries().get(safeCursor.getCol()));
            } else {
                ProfileGrid profileGrid = ProfileGrid.INSTANCE;
                ProfileShelf profileShelf = (ProfileShelf) CollectionsKt.getOrNull(shelves, ProfileGrid.shelfIndex(safeCursor.getRow()));
                if (profileShelf != null) {
                    ProfileGrid profileGrid2 = ProfileGrid.INSTANCE;
                    if (ProfileGrid.isHeaderRow(safeCursor.getRow())) {
                        $navigation.getOnList().invoke(profileShelf.getType());
                    } else {
                        ProfileAnimeItem profileAnimeItem = (ProfileAnimeItem) CollectionsKt.getOrNull(profileShelf.getShown(), safeCursor.getCol());
                        if (profileAnimeItem != null) {
                            $navigation.getOnAnime().invoke(Integer.valueOf(profileAnimeItem.getAnimeId()));
                        }
                    }
                }
            }
        }
        return true;
    }
}
