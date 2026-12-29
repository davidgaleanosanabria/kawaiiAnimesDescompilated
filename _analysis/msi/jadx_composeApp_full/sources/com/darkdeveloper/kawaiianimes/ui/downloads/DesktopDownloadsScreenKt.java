package com.darkdeveloper.kawaiianimes.ui.downloads;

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
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: DesktopDownloadsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DesktopDownloadsScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000v\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u001aK\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010\f\u001a \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015*\b\u0012\u0004\u0012\u00020\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\u0010\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015X\u008a\u008e\u0002²\u0006\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u008e\u0002²\u0006\f\u0010\"\u001a\u0004\u0018\u00010#X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020%X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020'X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020)X\u008a\u008e\u0002"}, d2 = {"LEADING_ITEMS", "", "REVEAL_MARGIN", "DesktopDownloadsScreen", "", "onNavigateBack", "Lkotlin/Function0;", "onPlayEpisode", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "BOTTOM_SPACE", "Landroidx/compose/ui/unit/Dp;", "F", "toggle", "", "id", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadsUiState;", "summary", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "toggled", "rows", "", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow;", "cursor", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCursor;", "deleteRequest", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DeleteRequest;", "filterCursor", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;", "confirmFocused", "", "speed", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot;"})
@SourceDebugExtension({"SMAP\nDesktopDownloadsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDownloadsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DesktopDownloadsScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,242:1\n1047#2,6:243\n1047#2,6:249\n1047#2,6:255\n1047#2,6:261\n1047#2,6:267\n1047#2,6:273\n1047#2,6:279\n1047#2,6:285\n1047#2,6:291\n1047#2,6:297\n1047#2,6:303\n1047#2,6:309\n1047#2,6:315\n1047#2,6:321\n1047#2,6:359\n1047#2,6:365\n1047#2,6:371\n1047#2,6:415\n1047#2,6:421\n1047#2,6:427\n1047#2,6:433\n1047#2,6:439\n1047#2,6:445\n1047#2,6:451\n70#3:327\n67#3,9:328\n77#3:380\n81#4,6:337\n88#4,6:352\n96#4:379\n402#5,9:343\n411#5:358\n412#5,2:377\n85#6:381\n85#6:382\n85#6:383\n117#6,2:384\n85#6:386\n85#6:387\n117#6,2:388\n85#6:390\n117#6,2:391\n85#6:393\n117#6,2:394\n85#6:396\n117#6,2:397\n85#6:399\n117#6,2:400\n1745#7:402\n1820#7,3:403\n1745#7:406\n1820#7,3:407\n2199#7,2:410\n2199#7,2:412\n2199#7,2:457\n1#8:414\n142#9:459\n*S KotlinDebug\n*F\n+ 1 DesktopDownloadsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DesktopDownloadsScreenKt\n*L\n39#1:243,6\n40#1:249,6\n41#1:255,6\n44#1:261,6\n45#1:267,6\n46#1:273,6\n47#1:279,6\n48#1:285,6\n49#1:291,6\n51#1:297,6\n52#1:303,6\n53#1:309,6\n58#1:315,6\n146#1:321,6\n178#1:359,6\n230#1:365,6\n234#1:371,6\n172#1:415,6\n183#1:421,6\n194#1:427,6\n204#1:433,6\n208#1:439,6\n216#1:445,6\n220#1:451,6\n141#1:327\n141#1:328,9\n141#1:380\n141#1:337,6\n141#1:352,6\n141#1:379\n141#1:343,9\n141#1:358\n141#1:377,2\n37#1:381\n39#1:382\n40#1:383\n40#1:384,2\n41#1:386\n44#1:387\n44#1:388,2\n45#1:390\n45#1:391,2\n46#1:393\n46#1:394,2\n48#1:396\n48#1:397,2\n52#1:399\n52#1:400,2\n68#1:402\n68#1:403,3\n89#1:406\n89#1:407,3\n102#1:410,2\n103#1:412,2\n231#1:457,2\n239#1:459\n*E\n"})
public final class DesktopDownloadsScreenKt {
    private static final int LEADING_ITEMS = 2;
    private static final int REVEAL_MARGIN = 24;
    private static final float BOTTOM_SPACE = Dp.constructor-impl(72.0f);

    /* JADX INFO: compiled from: DesktopDownloadsScreen.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DesktopDownloadsScreenKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[RowAction.values().length];
            try {
                iArr[RowAction.Play.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RowAction.Pause.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RowAction.Resume.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RowAction.Retry.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DownloadsCommand.values().length];
            try {
                iArr2[DownloadsCommand.Up.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[DownloadsCommand.Down.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[DownloadsCommand.Left.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[DownloadsCommand.Right.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[DownloadsCommand.Activate.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[DownloadsCommand.Toggle.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[DownloadsCommand.Delete.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[DownloadsCommand.DeleteWatched.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[DownloadsCommand.DeleteAll.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[DownloadsCommand.PauseAll.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[DownloadsCommand.ResumeAll.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[DownloadsCommand.NextFilter.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[DownloadsCommand.PreviousFilter.ordinal()] = 13;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[DownloadsCommand.Back.ordinal()] = 14;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private static final Unit DesktopDownloadsScreen$lambda$35(Function0 $onNavigateBack, Function1 $onPlayEpisode, DownloadsViewModel $viewModel, int $$changed, Composer $composer, int $force) {
        DesktopDownloadsScreen($onNavigateBack, $onPlayEpisode, $viewModel, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 876909955, startOffset = 1326, endOffset = 12152)
    @Composable
    public static final void DesktopDownloadsScreen(final Function0<Unit> function0, final Function1<? super DownloadedEpisode, Unit> function1, final DownloadsViewModel viewModel, Composer $composer, int $changed) {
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
        Intrinsics.checkNotNullParameter(function0, "onNavigateBack");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer $composer2 = $composer.startRestartGroup(876909955);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(876909955, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreen (DesktopDownloadsScreen.kt:35)");
            }
            final State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final boolean showVipNotice = DesktopDownloadsScreen$lambda$0(state$delegate).getShowVipNotice();
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.derivedStateOf(() -> {
                    return DesktopDownloadsScreen$lambda$1$0(r0);
                });
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            final State summary$delegate = (State) obj;
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            final MutableState toggled$delegate = (MutableState) obj2;
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.derivedStateOf(() -> {
                    return DesktopDownloadsScreen$lambda$6$0(r0, r1);
                });
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            final State rows$delegate = (State) obj3;
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                DownloadsCursor.Companion companion = DownloadsCursor.INSTANCE;
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(DownloadsCursor.Companion.getStart(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            final MutableState cursor$delegate = (MutableState) obj4;
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            final MutableState deleteRequest$delegate = (MutableState) obj5;
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default(DesktopDownloadsScreen$lambda$0(state$delegate).getSelectedFilter(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv6;
            }
            final MutableState filterCursor$delegate = (MutableState) obj6;
            DownloadsViewModel.DownloadFilter selectedFilter = DesktopDownloadsScreen$lambda$0(state$delegate).getSelectedFilter();
            boolean invalid$iv = $composer2.changed(state$delegate);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = (Function2) new DesktopDownloadsScreenKt$DesktopDownloadsScreen$1$1(state$delegate, filterCursor$delegate, null);
                selectedFilter = selectedFilter;
                $composer2.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv7;
            }
            EffectsKt.LaunchedEffect(selectedFilter, (Function2) obj7, $composer2, 0);
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv8);
                obj8 = value$iv8;
            } else {
                obj8 = objRememberedValue;
            }
            final MutableState confirmFocused$delegate = (MutableState) obj8;
            DeleteRequest deleteRequestDesktopDownloadsScreen$lambda$12 = DesktopDownloadsScreen$lambda$12(deleteRequest$delegate);
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv9 = (Function2) new DesktopDownloadsScreenKt$DesktopDownloadsScreen$2$1(confirmFocused$delegate, null);
                deleteRequestDesktopDownloadsScreen$lambda$12 = deleteRequestDesktopDownloadsScreen$lambda$12;
                $composer2.updateRememberedValue(value$iv9);
                obj9 = value$iv9;
            } else {
                obj9 = it$iv8;
            }
            EffectsKt.LaunchedEffect(deleteRequestDesktopDownloadsScreen$lambda$12, (Function2) obj9, $composer2, DeleteRequest.$stable);
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
            Object it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv10 = new SpeedTracker(null, 1);
                $composer2.updateRememberedValue(value$iv10);
                obj10 = value$iv10;
            } else {
                obj10 = it$iv9;
            }
            SpeedTracker tracker = (SpeedTracker) obj10;
            Object it$iv10 = $composer2.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                SpeedSnapshot.Companion companion2 = SpeedSnapshot.INSTANCE;
                Object value$iv11 = SnapshotStateKt.mutableStateOf$default(SpeedSnapshot.Companion.getEmpty(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv11);
                obj11 = value$iv11;
            } else {
                obj11 = it$iv10;
            }
            MutableState speed$delegate = (MutableState) obj11;
            List<DownloadedEpisode> downloads = DesktopDownloadsScreen$lambda$0(state$delegate).getDownloads();
            boolean invalid$iv2 = $composer2.changedInstance(tracker) | $composer2.changed(state$delegate);
            Object it$iv11 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv12 = (Function2) new DesktopDownloadsScreenKt$DesktopDownloadsScreen$3$1(tracker, state$delegate, speed$delegate, null);
                downloads = downloads;
                $composer2.updateRememberedValue(value$iv12);
                obj12 = value$iv12;
            } else {
                obj12 = it$iv11;
            }
            EffectsKt.LaunchedEffect(downloads, (Function2) obj12, $composer2, 0);
            DownloadRows downloadRows = DownloadRows.INSTANCE;
            final int safeIndex = DownloadRows.clamp(DesktopDownloadsScreen$lambda$9(cursor$delegate).getIndex(), DesktopDownloadsScreen$lambda$7(rows$delegate));
            DownloadRow downloadRow = (DownloadRow) CollectionsKt.getOrNull(DesktopDownloadsScreen$lambda$7(rows$delegate), safeIndex);
            Object key = downloadRow != null ? downloadRow.getKey() : null;
            DownloadsZone zone = DesktopDownloadsScreen$lambda$9(cursor$delegate).getZone();
            boolean invalid$iv3 = $composer2.changed(safeIndex) | $composer2.changed(listState);
            Object it$iv12 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv12 == Composer.Companion.getEmpty()) {
                Object it$iv13 = key;
                Object value$iv13 = (Function2) new DesktopDownloadsScreenKt$DesktopDownloadsScreen$4$1(safeIndex, listState, cursor$delegate, null);
                key = it$iv13;
                zone = zone;
                $composer2.updateRememberedValue(value$iv13);
                obj13 = value$iv13;
            } else {
                obj13 = it$iv12;
            }
            EffectsKt.LaunchedEffect(key, zone, (Function2) obj13, $composer2, 0);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            DownloadsPalette downloadsPalette = DownloadsPalette.INSTANCE;
            Modifier modifierKeyboardFocusGuard = KeyboardFocusGuardKt.keyboardFocusGuard(BackgroundKt.background-bw27NRU$default(modifierFillMaxSize$default, DownloadsPalette.m1107getPage0d7_KjU(), (Shape) null, 2, (Object) null), Boolean.valueOf(DesktopDownloadsScreen$lambda$12(deleteRequest$delegate) == null), !showVipNotice, $composer2, 0, 0);
            boolean invalid$iv4 = $composer2.changed(showVipNotice) | (($dirty & 896) == 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) | $composer2.changed(safeIndex) | $composer2.changed(state$delegate) | (($dirty & 112) == 32) | (($dirty & 14) == 4);
            Object it$iv14 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv14 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreenKt$DesktopDownloadsScreen$5$1

                    /* JADX INFO: compiled from: DesktopDownloadsScreen.kt */
                    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DesktopDownloadsScreenKt$DesktopDownloadsScreen$5$1$WhenMappings.class */
                    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
                    public static final /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[DownloadsCommand.values().length];
                            try {
                                iArr[DownloadsCommand.Left.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[DownloadsCommand.Right.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[DownloadsCommand.Up.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            try {
                                iArr[DownloadsCommand.Down.ordinal()] = 4;
                            } catch (NoSuchFieldError unused4) {
                            }
                            try {
                                iArr[DownloadsCommand.NextFilter.ordinal()] = 5;
                            } catch (NoSuchFieldError unused5) {
                            }
                            try {
                                iArr[DownloadsCommand.PreviousFilter.ordinal()] = 6;
                            } catch (NoSuchFieldError unused6) {
                            }
                            try {
                                iArr[DownloadsCommand.Activate.ordinal()] = 7;
                            } catch (NoSuchFieldError unused7) {
                            }
                            try {
                                iArr[DownloadsCommand.Back.ordinal()] = 8;
                            } catch (NoSuchFieldError unused8) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m1072invokeZmokQxo(Object event) throws NoWhenBranchMatchedException {
                        Iterable ids;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        DownloadsKeyMap downloadsKeyMap = DownloadsKeyMap.INSTANCE;
                        DownloadsCommand command = DownloadsKeyMap.m1104resolveodUSow(KeyEvent_desktopKt.getKey-ZmokQxo(event), KeyEvent_desktopKt.isShiftPressed-ZmokQxo(event));
                        if (command == null) {
                            return Boolean.FALSE;
                        }
                        if (showVipNotice && command != DownloadsCommand.Back) {
                            return Boolean.FALSE;
                        }
                        if (DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$12(deleteRequest$delegate) == null) {
                            DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$handle(safeIndex, viewModel, function0, rows$delegate, cursor$delegate, state$delegate, summary$delegate, filterCursor$delegate, toggled$delegate, function1, deleteRequest$delegate, command);
                            return Boolean.TRUE;
                        }
                        switch (WhenMappings.$EnumSwitchMapping$0[command.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                confirmFocused$delegate.setValue(Boolean.valueOf(!DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$19(confirmFocused$delegate)));
                                break;
                            case 7:
                                if (DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$19(confirmFocused$delegate)) {
                                    DeleteRequest deleteRequestDesktopDownloadsScreen$lambda$13 = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$12(deleteRequest$delegate);
                                    if (deleteRequestDesktopDownloadsScreen$lambda$13 != null && (ids = deleteRequestDesktopDownloadsScreen$lambda$13.getIds()) != null) {
                                        Iterable<String> $this$forEach$iv = ids;
                                        DownloadsViewModel downloadsViewModel = viewModel;
                                        for (String p0 : $this$forEach$iv) {
                                            downloadsViewModel.onDeleteDownload(p0);
                                        }
                                    }
                                }
                                deleteRequest$delegate.setValue(null);
                                break;
                            case 8:
                                deleteRequest$delegate.setValue(null);
                                break;
                        }
                        return Boolean.TRUE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) throws NoWhenBranchMatchedException {
                        List<String> ids;
                        Object obj18 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj18, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj18), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        DownloadsKeyMap downloadsKeyMap = DownloadsKeyMap.INSTANCE;
                        DownloadsCommand downloadsCommandM1104resolveodUSow = DownloadsKeyMap.m1104resolveodUSow(KeyEvent_desktopKt.getKey-ZmokQxo(obj18), KeyEvent_desktopKt.isShiftPressed-ZmokQxo(obj18));
                        if (downloadsCommandM1104resolveodUSow == null) {
                            return Boolean.FALSE;
                        }
                        if (showVipNotice && downloadsCommandM1104resolveodUSow != DownloadsCommand.Back) {
                            return Boolean.FALSE;
                        }
                        if (DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$12(deleteRequest$delegate) == null) {
                            DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$handle(safeIndex, viewModel, function0, rows$delegate, cursor$delegate, state$delegate, summary$delegate, filterCursor$delegate, toggled$delegate, function1, deleteRequest$delegate, downloadsCommandM1104resolveodUSow);
                            return Boolean.TRUE;
                        }
                        switch (WhenMappings.$EnumSwitchMapping$0[downloadsCommandM1104resolveodUSow.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                confirmFocused$delegate.setValue(Boolean.valueOf(!DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$19(confirmFocused$delegate)));
                                break;
                            case 7:
                                if (DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$19(confirmFocused$delegate)) {
                                    DeleteRequest deleteRequestDesktopDownloadsScreen$lambda$13 = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$12(deleteRequest$delegate);
                                    if (deleteRequestDesktopDownloadsScreen$lambda$13 != null && (ids = deleteRequestDesktopDownloadsScreen$lambda$13.getIds()) != null) {
                                        List<String> list = ids;
                                        DownloadsViewModel downloadsViewModel = viewModel;
                                        Iterator<T> it = list.iterator();
                                        while (it.hasNext()) {
                                            downloadsViewModel.onDeleteDownload((String) it.next());
                                        }
                                    }
                                }
                                deleteRequest$delegate.setValue(null);
                                break;
                            case 8:
                                deleteRequest$delegate.setValue(null);
                                break;
                        }
                        return Boolean.TRUE;
                    }
                };
                modifierKeyboardFocusGuard = modifierKeyboardFocusGuard;
                $composer2.updateRememberedValue(value$iv14);
                obj14 = value$iv14;
            } else {
                obj14 = it$iv14;
            }
            Modifier modifier$iv = KeyInputModifierKt.onPreviewKeyEvent(modifierKeyboardFocusGuard, (Function1) obj14);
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
            if (DesktopDownloadsScreen$lambda$0(state$delegate).isLoading() || DesktopDownloadsScreen$lambda$2(summary$delegate).getTotal() != 0) {
                $composer2.startReplaceGroup(675812945);
                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                LazyListState lazyListState = listState;
                PaddingValues paddingValues = null;
                boolean z = false;
                Arrangement.Vertical vertical = null;
                Alignment.Horizontal horizontal = null;
                FlingBehavior flingBehavior = null;
                boolean z2 = false;
                OverscrollEffect overscrollEffect = null;
                LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
                boolean invalid$iv5 = (($dirty & 14) == 4) | $composer2.changed(state$delegate) | (($dirty & 896) == 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel))) | $composer2.changed(safeIndex) | (($dirty & 112) == 32);
                Object it$iv15 = $composer2.rememberedValue();
                if (invalid$iv5 || it$iv15 == Composer.Companion.getEmpty()) {
                    Object value$iv15 = (v12) -> {
                        return DesktopDownloadsScreen$lambda$34$1$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v12);
                    };
                    modifierFillMaxSize$default2 = modifierFillMaxSize$default2;
                    lazyListState = lazyListState;
                    paddingValues = null;
                    z = false;
                    vertical = null;
                    horizontal = null;
                    flingBehavior = null;
                    z2 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv15);
                    obj15 = value$iv15;
                } else {
                    obj15 = it$iv15;
                }
                LazyDslKt.LazyColumn(modifierFillMaxSize$default2, lazyListState, paddingValues, z, vertical, horizontal, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj15, $composer2, 6, 0, 1020);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(675273421);
                DownloadsOverlaysKt.DownloadsEmpty(showVipNotice, ComposableLambdaKt.rememberComposableLambda(-158268972, true, (v6, v7) -> {
                    return DesktopDownloadsScreen$lambda$34$0(r3, r4, r5, r6, r7, r8, v6, v7);
                }, $composer2, 54), $composer2, 48);
                $composer2.endReplaceGroup();
            }
            DeleteRequest deleteRequestDesktopDownloadsScreen$lambda$13 = DesktopDownloadsScreen$lambda$12(deleteRequest$delegate);
            boolean zDesktopDownloadsScreen$lambda$19 = DesktopDownloadsScreen$lambda$19(confirmFocused$delegate);
            boolean invalid$iv6 = ($dirty & 896) == 256 || (($dirty & 512) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv16 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv16 == Composer.Companion.getEmpty()) {
                Object value$iv16 = () -> {
                    return DesktopDownloadsScreen$lambda$34$2$0(r0, r1);
                };
                deleteRequestDesktopDownloadsScreen$lambda$13 = deleteRequestDesktopDownloadsScreen$lambda$13;
                zDesktopDownloadsScreen$lambda$19 = zDesktopDownloadsScreen$lambda$19;
                $composer2.updateRememberedValue(value$iv16);
                obj16 = value$iv16;
            } else {
                obj16 = it$iv16;
            }
            Function0 function2 = (Function0) obj16;
            Object objRememberedValue2 = $composer2.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                DeleteRequest deleteRequest = deleteRequestDesktopDownloadsScreen$lambda$13;
                Object it$iv17 = () -> {
                    return DesktopDownloadsScreen$lambda$34$3$0(r0);
                };
                deleteRequestDesktopDownloadsScreen$lambda$13 = deleteRequest;
                zDesktopDownloadsScreen$lambda$19 = zDesktopDownloadsScreen$lambda$19;
                function2 = function2;
                $composer2.updateRememberedValue(it$iv17);
                obj17 = it$iv17;
            } else {
                obj17 = objRememberedValue2;
            }
            DownloadsOverlaysKt.DeleteConfirmModal(deleteRequestDesktopDownloadsScreen$lambda$13, zDesktopDownloadsScreen$lambda$19, function2, (Function0) obj17, $composer2, 3072 | DeleteRequest.$stable);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return DesktopDownloadsScreen$lambda$35(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DownloadsViewModel.DownloadsUiState DesktopDownloadsScreen$lambda$0(State<DownloadsViewModel.DownloadsUiState> state) {
        return (DownloadsViewModel.DownloadsUiState) state.getValue();
    }

    private static final DownloadsSummary DesktopDownloadsScreen$lambda$2(State<DownloadsSummary> state) {
        return (DownloadsSummary) state.getValue();
    }

    private static final DownloadsSummary DesktopDownloadsScreen$lambda$1$0(State $state$delegate) {
        DownloadsSummary.Companion companion = DownloadsSummary.INSTANCE;
        return DownloadsSummary.Companion.from(DesktopDownloadsScreen$lambda$0($state$delegate).getDownloads());
    }

    private static final Set<Integer> DesktopDownloadsScreen$lambda$4(MutableState<Set<Integer>> mutableState) {
        return (Set) ((State) mutableState).getValue();
    }

    private static final List<DownloadRow> DesktopDownloadsScreen$lambda$7(State<? extends List<? extends DownloadRow>> state) {
        return (List) state.getValue();
    }

    private static final List DesktopDownloadsScreen$lambda$6$0(State $state$delegate, MutableState $toggled$delegate) {
        DownloadRows downloadRows = DownloadRows.INSTANCE;
        List<DownloadsViewModel.DownloadAnimeGroup> groups = DesktopDownloadsScreen$lambda$0($state$delegate).getGroups();
        DownloadRows downloadRows2 = DownloadRows.INSTANCE;
        DownloadRows downloadRows3 = DownloadRows.INSTANCE;
        return DownloadRows.flatten(groups, DownloadRows.collapsed(DownloadRows.defaultCollapsed(DesktopDownloadsScreen$lambda$0($state$delegate).getGroups()), DesktopDownloadsScreen$lambda$4($toggled$delegate)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DownloadsCursor DesktopDownloadsScreen$lambda$9(MutableState<DownloadsCursor> mutableState) {
        return (DownloadsCursor) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeleteRequest DesktopDownloadsScreen$lambda$12(MutableState<DeleteRequest> mutableState) {
        return (DeleteRequest) ((State) mutableState).getValue();
    }

    private static final DownloadsViewModel.DownloadFilter DesktopDownloadsScreen$lambda$15(MutableState<DownloadsViewModel.DownloadFilter> mutableState) {
        return (DownloadsViewModel.DownloadFilter) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DesktopDownloadsScreen$lambda$19(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void DesktopDownloadsScreen$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final SpeedSnapshot DesktopDownloadsScreen$lambda$24(MutableState<SpeedSnapshot> mutableState) {
        return (SpeedSnapshot) ((State) mutableState).getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DesktopDownloadsScreen$requestDelete(MutableState<DeleteRequest> mutableState, DownloadRow row) throws NoWhenBranchMatchedException {
        DeleteRequest deleteRequest;
        MutableState<DeleteRequest> mutableState2 = mutableState;
        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), DownloadRow.Anime.class, DownloadRow.Episode.class, DownloadRow.Section.class).dynamicInvoker().invoke(row, 0) /* invoke-custom */) {
            case -1:
            case 2:
                deleteRequest = null;
                break;
            case 0:
                Iterable $this$map$iv = ((DownloadRow.Anime) row).getEpisodes();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    DownloadedEpisode it = (DownloadedEpisode) item$iv$iv;
                    destination$iv$iv.add(it.getId());
                }
                ArrayList arrayList = (List) destination$iv$iv;
                mutableState2 = mutableState2;
                deleteRequest = new DeleteRequest(arrayList, ((DownloadRow.Anime) row).getName(), false, 4);
                break;
            case 1:
                deleteRequest = new DeleteRequest(CollectionsKt.listOf(((DownloadRow.Episode) row).getDownload().getId()), ((DownloadRow.Episode) row).getDownload().getAnimeName() + " · Episodio " + ((DownloadRow.Episode) row).getDownload().getEpisodeNumber(), false, 4);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        mutableState2.setValue(deleteRequest);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit DesktopDownloadsScreen$act(Function1<? super DownloadedEpisode, Unit> function1, DownloadsViewModel $viewModel, DownloadedEpisode download) throws NoWhenBranchMatchedException {
        DownloadActions downloadActions = DownloadActions.INSTANCE;
        switch (WhenMappings.$EnumSwitchMapping$0[DownloadActions.primary(download.getDownloadStatus()).ordinal()]) {
            case 1:
                if (function1 == null) {
                    return null;
                }
                function1.invoke(download);
                return Unit.INSTANCE;
            case 2:
                $viewModel.onPauseDownload(download.getId());
                return Unit.INSTANCE;
            case 3:
            case 4:
                $viewModel.onResumeDownload(download.getId());
                return Unit.INSTANCE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final void DesktopDownloadsScreen$toggle(DownloadsViewModel $viewModel, DownloadedEpisode download) {
        DownloadActions downloadActions = DownloadActions.INSTANCE;
        RowAction rowAction = DownloadActions.toggleTarget(download.getDownloadStatus());
        switch (rowAction == null ? -1 : WhenMappings.$EnumSwitchMapping$0[rowAction.ordinal()]) {
            case 2:
                $viewModel.onPauseDownload(download.getId());
                break;
            case 3:
                $viewModel.onResumeDownload(download.getId());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DesktopDownloadsScreen$requestDeleteAll(State<DownloadsViewModel.DownloadsUiState> state, MutableState<DeleteRequest> mutableState) {
        if (!(!DesktopDownloadsScreen$lambda$0(state).getDownloads().isEmpty())) {
            return;
        }
        Iterable $this$map$iv = DesktopDownloadsScreen$lambda$0(state).getDownloads();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            DownloadedEpisode it = (DownloadedEpisode) item$iv$iv;
            destination$iv$iv.add(it.getId());
        }
        mutableState.setValue(new DeleteRequest((List) destination$iv$iv, DesktopDownloadsScreen$lambda$0(state).getDownloads().size() + " capítulos en total", true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DesktopDownloadsScreen$requestDeleteWatched(State<DownloadsViewModel.DownloadsUiState> state, MutableState<DeleteRequest> mutableState) {
        List watchedIds = CollectionsKt.toList(DesktopDownloadsScreen$lambda$0(state).getWatchedDownloadIds());
        if (!watchedIds.isEmpty()) {
            int size = watchedIds.size();
            DownloadsFormat downloadsFormat = DownloadsFormat.INSTANCE;
            mutableState.setValue(new DeleteRequest(watchedIds, size + " capítulos ya vistos (" + DownloadsFormat.bytes(DesktopDownloadsScreen$lambda$0(state).getWatchedDownloadsBytes()) + ")", false, 4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DesktopDownloadsScreen$pauseAll(DownloadsViewModel $viewModel, State<DownloadsViewModel.DownloadsUiState> state) {
        DownloadActions downloadActions = DownloadActions.INSTANCE;
        for (String p0 : DownloadActions.pausable(DesktopDownloadsScreen$lambda$0(state).getDownloads())) {
            $viewModel.onPauseDownload(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DesktopDownloadsScreen$resumeAll(DownloadsViewModel $viewModel, State<DownloadsViewModel.DownloadsUiState> state) {
        DownloadActions downloadActions = DownloadActions.INSTANCE;
        for (String p0 : DownloadActions.resumable(DesktopDownloadsScreen$lambda$0(state).getDownloads())) {
            $viewModel.onResumeDownload(p0);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:14:0x00a3  */
    private static final void DesktopDownloadsScreen$handle(int safeIndex, DownloadsViewModel $viewModel, Function0<Unit> function0, State<? extends List<? extends DownloadRow>> state, MutableState<DownloadsCursor> mutableState, State<DownloadsViewModel.DownloadsUiState> state2, State<DownloadsSummary> state3, MutableState<DownloadsViewModel.DownloadFilter> mutableState2, MutableState<Set<Integer>> mutableState3, Function1<? super DownloadedEpisode, Unit> function1, MutableState<DeleteRequest> mutableState4, DownloadsCommand command) throws NoWhenBranchMatchedException {
        DownloadsCursor downloadsCursorDesktopDownloadsScreen$lambda$9;
        DownloadRow row = (DownloadRow) CollectionsKt.getOrNull(DesktopDownloadsScreen$lambda$7(state), safeIndex);
        switch (WhenMappings.$EnumSwitchMapping$1[command.ordinal()]) {
            case 1:
            case 2:
                MutableState<DownloadsCursor> mutableState5 = mutableState;
                if (DesktopDownloadsScreen$lambda$9(mutableState5).getZone() == DownloadsZone.Filters) {
                    if (command != DownloadsCommand.Down) {
                        downloadsCursorDesktopDownloadsScreen$lambda$9 = DesktopDownloadsScreen$lambda$9(mutableState);
                    } else {
                        if (!DesktopDownloadsScreen$lambda$7(state).isEmpty()) {
                            DownloadsZone downloadsZone = DownloadsZone.List;
                            DownloadRows downloadRows = DownloadRows.INSTANCE;
                            downloadsCursorDesktopDownloadsScreen$lambda$9 = new DownloadsCursor(downloadsZone, DownloadRows.clamp(0, DesktopDownloadsScreen$lambda$7(state)));
                        } else {
                            downloadsCursorDesktopDownloadsScreen$lambda$9 = DesktopDownloadsScreen$lambda$9(mutableState);
                        }
                    }
                } else if (command == DownloadsCommand.Up) {
                    DownloadRows downloadRows2 = DownloadRows.INSTANCE;
                    Integer numStep = DownloadRows.step(DesktopDownloadsScreen$lambda$7(state), safeIndex, -1);
                    if (numStep != null) {
                        int it = numStep.intValue();
                        mutableState5 = mutableState5;
                        downloadsCursorDesktopDownloadsScreen$lambda$9 = new DownloadsCursor(DownloadsZone.List, it);
                    } else {
                        downloadsCursorDesktopDownloadsScreen$lambda$9 = new DownloadsCursor(DownloadsZone.Filters, 0);
                    }
                } else {
                    DownloadRows downloadRows3 = DownloadRows.INSTANCE;
                    Integer numStep2 = DownloadRows.step(DesktopDownloadsScreen$lambda$7(state), safeIndex, 1);
                    if (numStep2 != null) {
                        int it2 = numStep2.intValue();
                        mutableState5 = mutableState5;
                        downloadsCursorDesktopDownloadsScreen$lambda$9 = new DownloadsCursor(DownloadsZone.List, it2);
                    } else {
                        downloadsCursorDesktopDownloadsScreen$lambda$9 = DesktopDownloadsScreen$lambda$9(mutableState);
                    }
                }
                mutableState5.setValue(downloadsCursorDesktopDownloadsScreen$lambda$9);
                return;
            case 3:
            case 4:
                if (DesktopDownloadsScreen$lambda$9(mutableState).getZone() == DownloadsZone.Filters) {
                    DownloadFilterCycle downloadFilterCycle = DownloadFilterCycle.INSTANCE;
                    List<DownloadsViewModel.DownloadFilter> listVisible = DownloadFilterCycle.visible(DesktopDownloadsScreen$lambda$0(state2).getSelectedFilter(), DesktopDownloadsScreen$lambda$2(state3));
                    int at = RangesKt.coerceAtLeast(listVisible.indexOf(DesktopDownloadsScreen$lambda$15(mutableState2)), 0);
                    mutableState2.setValue(listVisible.get(RangesKt.coerceIn(at + (command == DownloadsCommand.Right ? 1 : -1), 0, CollectionsKt.getLastIndex(listVisible))));
                    return;
                }
                if (row instanceof DownloadRow.Anime) {
                    if (((DownloadRow.Anime) row).getCollapsed() == (command == DownloadsCommand.Right)) {
                        mutableState3.setValue(toggle(DesktopDownloadsScreen$lambda$4(mutableState3), ((DownloadRow.Anime) row).getAnimeId()));
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (DesktopDownloadsScreen$lambda$9(mutableState).getZone() == DownloadsZone.Filters) {
                    if (DesktopDownloadsScreen$lambda$15(mutableState2) != DesktopDownloadsScreen$lambda$0(state2).getSelectedFilter()) {
                        $viewModel.selectFilter(DesktopDownloadsScreen$lambda$15(mutableState2));
                        return;
                    }
                    DownloadsZone downloadsZone2 = DownloadsZone.List;
                    DownloadRows downloadRows4 = DownloadRows.INSTANCE;
                    mutableState.setValue(new DownloadsCursor(downloadsZone2, DownloadRows.clamp(0, DesktopDownloadsScreen$lambda$7(state))));
                    return;
                }
                if (row instanceof DownloadRow.Anime) {
                    mutableState3.setValue(toggle(DesktopDownloadsScreen$lambda$4(mutableState3), ((DownloadRow.Anime) row).getAnimeId()));
                    return;
                } else {
                    if (row instanceof DownloadRow.Episode) {
                        DesktopDownloadsScreen$act(function1, $viewModel, ((DownloadRow.Episode) row).getDownload());
                        return;
                    }
                    return;
                }
            case 6:
                DownloadRow.Episode episode = row instanceof DownloadRow.Episode ? (DownloadRow.Episode) row : null;
                if (episode != null) {
                    DownloadRow.Episode it3 = episode;
                    DownloadedEpisode download = it3.getDownload();
                    DownloadActions downloadActions = DownloadActions.INSTANCE;
                    RowAction rowAction = DownloadActions.toggleTarget(download.getDownloadStatus());
                    switch (rowAction == null ? -1 : WhenMappings.$EnumSwitchMapping$0[rowAction.ordinal()]) {
                        case 2:
                            $viewModel.onPauseDownload(download.getId());
                            return;
                        case 3:
                            $viewModel.onResumeDownload(download.getId());
                            return;
                        default:
                            return;
                    }
                }
                return;
            case 7:
                if (DesktopDownloadsScreen$lambda$9(mutableState).getZone() == DownloadsZone.List) {
                    DesktopDownloadsScreen$requestDelete(mutableState4, row);
                    return;
                }
                return;
            case 8:
                DesktopDownloadsScreen$requestDeleteWatched(state2, mutableState4);
                return;
            case 9:
                DesktopDownloadsScreen$requestDeleteAll(state2, mutableState4);
                return;
            case 10:
                DesktopDownloadsScreen$pauseAll($viewModel, state2);
                return;
            case 11:
                DesktopDownloadsScreen$resumeAll($viewModel, state2);
                return;
            case 12:
                DownloadFilterCycle downloadFilterCycle2 = DownloadFilterCycle.INSTANCE;
                $viewModel.selectFilter(DownloadFilterCycle.next(DesktopDownloadsScreen$lambda$0(state2).getSelectedFilter(), 1));
                return;
            case 13:
                DownloadFilterCycle downloadFilterCycle3 = DownloadFilterCycle.INSTANCE;
                $viewModel.selectFilter(DownloadFilterCycle.next(DesktopDownloadsScreen$lambda$0(state2).getSelectedFilter(), -1));
                return;
            case 14:
                function0.invoke();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -158268972, startOffset = 8889, endOffset = 9279)
    @Composable
    private static final Unit DesktopDownloadsScreen$lambda$34$0(Function0 $onNavigateBack, State $state$delegate, DownloadsViewModel $viewModel, State $summary$delegate, MutableState $speed$delegate, MutableState $deleteRequest$delegate, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-158268972, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreen.<anonymous>.<anonymous> (DesktopDownloadsScreen.kt:168)");
            }
            DownloadsSummary downloadsSummaryDesktopDownloadsScreen$lambda$2 = DesktopDownloadsScreen$lambda$2($summary$delegate);
            SpeedSnapshot speedSnapshotDesktopDownloadsScreen$lambda$24 = DesktopDownloadsScreen$lambda$24($speed$delegate);
            Function0 function0 = $onNavigateBack;
            boolean invalid$iv = $composer.changed($state$delegate) | $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new DesktopDownloadsScreenKt$DesktopDownloadsScreen$6$1$1$1($viewModel, $state$delegate);
                downloadsSummaryDesktopDownloadsScreen$lambda$2 = downloadsSummaryDesktopDownloadsScreen$lambda$2;
                speedSnapshotDesktopDownloadsScreen$lambda$24 = speedSnapshotDesktopDownloadsScreen$lambda$24;
                function0 = function0;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function0 function1 = (KFunction) obj;
            boolean invalid$iv2 = $composer.changed($state$delegate) | $composer.changedInstance($viewModel);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                DownloadsSummary downloadsSummary = downloadsSummaryDesktopDownloadsScreen$lambda$2;
                Object value$iv2 = (KFunction) new DesktopDownloadsScreenKt$DesktopDownloadsScreen$6$1$2$1($viewModel, $state$delegate);
                downloadsSummaryDesktopDownloadsScreen$lambda$2 = downloadsSummary;
                speedSnapshotDesktopDownloadsScreen$lambda$24 = speedSnapshotDesktopDownloadsScreen$lambda$24;
                function0 = function0;
                function1 = function1;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Function0 function2 = (KFunction) obj2;
            boolean invalid$iv3 = $composer.changed($state$delegate);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                DownloadsSummary downloadsSummary2 = downloadsSummaryDesktopDownloadsScreen$lambda$2;
                Object value$iv3 = (KFunction) new DesktopDownloadsScreenKt$DesktopDownloadsScreen$6$1$3$1($state$delegate, $deleteRequest$delegate);
                downloadsSummaryDesktopDownloadsScreen$lambda$2 = downloadsSummary2;
                speedSnapshotDesktopDownloadsScreen$lambda$24 = speedSnapshotDesktopDownloadsScreen$lambda$24;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            Function0 function3 = (KFunction) obj3;
            boolean invalid$iv4 = $composer.changed($state$delegate);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                DownloadsSummary downloadsSummary3 = downloadsSummaryDesktopDownloadsScreen$lambda$2;
                Object value$iv4 = (KFunction) new DesktopDownloadsScreenKt$DesktopDownloadsScreen$6$1$4$1($state$delegate, $deleteRequest$delegate);
                downloadsSummaryDesktopDownloadsScreen$lambda$2 = downloadsSummary3;
                speedSnapshotDesktopDownloadsScreen$lambda$24 = speedSnapshotDesktopDownloadsScreen$lambda$24;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                function3 = function3;
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            Function0 function4 = function1;
            Function0 function5 = function0;
            HeroActions heroActions = new HeroActions(function5, function4, function2, function3, (KFunction) obj4);
            Long availableFreeBytes = DesktopDownloadsScreen$lambda$0($state$delegate).getAvailableFreeBytes();
            int size = DesktopDownloadsScreen$lambda$0($state$delegate).getWatchedDownloadIds().size();
            int i = DownloadsSummary.$stable | (SpeedSnapshot.$stable << 3);
            int i2 = HeroActions.$stable;
            DownloadsHeroKt.DownloadsHero(downloadsSummaryDesktopDownloadsScreen$lambda$2, speedSnapshotDesktopDownloadsScreen$lambda$24, heroActions, availableFreeBytes, size, null, $composer, i, 32);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopDownloadsScreen$lambda$34$1$0(Function0 $onNavigateBack, State $state$delegate, DownloadsViewModel $viewModel, State $summary$delegate, MutableState $speed$delegate, MutableState $deleteRequest$delegate, MutableState $filterCursor$delegate, MutableState $cursor$delegate, State $rows$delegate, int $safeIndex, Function1 $onPlayEpisode, MutableState $toggled$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default($this$LazyColumn, "hero", (Object) null, ComposableLambdaKt.composableLambdaInstance(1279021574, true, (v6, v7, v8) -> {
            return DesktopDownloadsScreen$lambda$34$1$0$0(r5, r6, r7, r8, r9, r10, v6, v7, v8);
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "filters", (Object) null, ComposableLambdaKt.composableLambdaInstance(414767855, true, (v5, v6, v7) -> {
            return DesktopDownloadsScreen$lambda$34$1$0$1(r5, r6, r7, r8, r9, v5, v6, v7);
        }), 2, (Object) null);
        LazyListScope.items$default($this$LazyColumn, DesktopDownloadsScreen$lambda$7($rows$delegate).size(), (v1) -> {
            return DesktopDownloadsScreen$lambda$34$1$0$2(r2, v1);
        }, (Function1) null, ComposableLambdaKt.composableLambdaInstance(1664416157, true, (v9, v10, v11, v12) -> {
            return DesktopDownloadsScreen$lambda$34$1$0$3(r6, r7, r8, r9, r10, r11, r12, r13, r14, v9, v10, v11, v12);
        }), 4, (Object) null);
        ComposableSingletons$DesktopDownloadsScreenKt composableSingletons$DesktopDownloadsScreenKt = ComposableSingletons$DesktopDownloadsScreenKt.INSTANCE;
        LazyListScope.item$default($this$LazyColumn, "bottom-space", (Object) null, ComposableSingletons$DesktopDownloadsScreenKt.f26lambda$2000672818, 2, (Object) null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1279021574, startOffset = 9411, endOffset = 9833)
    @Composable
    private static final Unit DesktopDownloadsScreen$lambda$34$1$0$0(Function0 $onNavigateBack, State $state$delegate, DownloadsViewModel $viewModel, State $summary$delegate, MutableState $speed$delegate, MutableState $deleteRequest$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1279021574, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopDownloadsScreen.kt:179)");
            }
            DownloadsSummary downloadsSummaryDesktopDownloadsScreen$lambda$2 = DesktopDownloadsScreen$lambda$2($summary$delegate);
            SpeedSnapshot speedSnapshotDesktopDownloadsScreen$lambda$24 = DesktopDownloadsScreen$lambda$24($speed$delegate);
            Function0 function0 = $onNavigateBack;
            boolean invalid$iv = $composer.changed($state$delegate) | $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new DesktopDownloadsScreenKt$DesktopDownloadsScreen$6$2$1$1$1$1($viewModel, $state$delegate);
                downloadsSummaryDesktopDownloadsScreen$lambda$2 = downloadsSummaryDesktopDownloadsScreen$lambda$2;
                speedSnapshotDesktopDownloadsScreen$lambda$24 = speedSnapshotDesktopDownloadsScreen$lambda$24;
                function0 = function0;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function0 function1 = (KFunction) obj;
            boolean invalid$iv2 = $composer.changed($state$delegate) | $composer.changedInstance($viewModel);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                DownloadsSummary downloadsSummary = downloadsSummaryDesktopDownloadsScreen$lambda$2;
                Object value$iv2 = (KFunction) new DesktopDownloadsScreenKt$DesktopDownloadsScreen$6$2$1$1$2$1($viewModel, $state$delegate);
                downloadsSummaryDesktopDownloadsScreen$lambda$2 = downloadsSummary;
                speedSnapshotDesktopDownloadsScreen$lambda$24 = speedSnapshotDesktopDownloadsScreen$lambda$24;
                function0 = function0;
                function1 = function1;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Function0 function2 = (KFunction) obj2;
            boolean invalid$iv3 = $composer.changed($state$delegate);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                DownloadsSummary downloadsSummary2 = downloadsSummaryDesktopDownloadsScreen$lambda$2;
                Object value$iv3 = (KFunction) new DesktopDownloadsScreenKt$DesktopDownloadsScreen$6$2$1$1$3$1($state$delegate, $deleteRequest$delegate);
                downloadsSummaryDesktopDownloadsScreen$lambda$2 = downloadsSummary2;
                speedSnapshotDesktopDownloadsScreen$lambda$24 = speedSnapshotDesktopDownloadsScreen$lambda$24;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            Function0 function3 = (KFunction) obj3;
            boolean invalid$iv4 = $composer.changed($state$delegate);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                DownloadsSummary downloadsSummary3 = downloadsSummaryDesktopDownloadsScreen$lambda$2;
                Object value$iv4 = (KFunction) new DesktopDownloadsScreenKt$DesktopDownloadsScreen$6$2$1$1$4$1($state$delegate, $deleteRequest$delegate);
                downloadsSummaryDesktopDownloadsScreen$lambda$2 = downloadsSummary3;
                speedSnapshotDesktopDownloadsScreen$lambda$24 = speedSnapshotDesktopDownloadsScreen$lambda$24;
                function0 = function0;
                function1 = function1;
                function2 = function2;
                function3 = function3;
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            Function0 function4 = function1;
            Function0 function5 = function0;
            HeroActions heroActions = new HeroActions(function5, function4, function2, function3, (KFunction) obj4);
            Long availableFreeBytes = DesktopDownloadsScreen$lambda$0($state$delegate).getAvailableFreeBytes();
            int size = DesktopDownloadsScreen$lambda$0($state$delegate).getWatchedDownloadIds().size();
            int i = DownloadsSummary.$stable | (SpeedSnapshot.$stable << 3);
            int i2 = HeroActions.$stable;
            DownloadsHeroKt.DownloadsHero(downloadsSummaryDesktopDownloadsScreen$lambda$2, speedSnapshotDesktopDownloadsScreen$lambda$24, heroActions, availableFreeBytes, size, null, $composer, i, 32);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 414767855, startOffset = 9872, endOffset = 10240)
    @Composable
    private static final Unit DesktopDownloadsScreen$lambda$34$1$0$1(DownloadsViewModel $viewModel, State $state$delegate, MutableState $filterCursor$delegate, State $summary$delegate, MutableState $cursor$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(414767855, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopDownloadsScreen.kt:188)");
            }
            DownloadsViewModel.DownloadFilter selectedFilter = DesktopDownloadsScreen$lambda$0($state$delegate).getSelectedFilter();
            DownloadsViewModel.DownloadFilter downloadFilterDesktopDownloadsScreen$lambda$15 = DesktopDownloadsScreen$lambda$15($filterCursor$delegate);
            DownloadsSummary downloadsSummaryDesktopDownloadsScreen$lambda$2 = DesktopDownloadsScreen$lambda$2($summary$delegate);
            boolean z = DesktopDownloadsScreen$lambda$9($cursor$delegate).getZone() == DownloadsZone.Filters;
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new DesktopDownloadsScreenKt$DesktopDownloadsScreen$6$2$1$2$1$1($viewModel);
                selectedFilter = selectedFilter;
                downloadFilterDesktopDownloadsScreen$lambda$15 = downloadFilterDesktopDownloadsScreen$lambda$15;
                downloadsSummaryDesktopDownloadsScreen$lambda$2 = downloadsSummaryDesktopDownloadsScreen$lambda$2;
                z = z;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            int i = DownloadsSummary.$stable;
            DownloadsFilterBarKt.DownloadsFilterBar(selectedFilter, downloadFilterDesktopDownloadsScreen$lambda$15, downloadsSummaryDesktopDownloadsScreen$lambda$2, z, (KFunction) obj, null, $composer, 0, 32);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Object DesktopDownloadsScreen$lambda$34$1$0$2(State $rows$delegate, int it) {
        return DesktopDownloadsScreen$lambda$7($rows$delegate).get(it).getKey();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1664416157, startOffset = 10298, endOffset = 11714)
    @Composable
    private static final Unit DesktopDownloadsScreen$lambda$34$1$0$3(int $safeIndex, Function1 $onPlayEpisode, DownloadsViewModel $viewModel, MutableState $cursor$delegate, State $rows$delegate, MutableState $toggled$delegate, MutableState $deleteRequest$delegate, State $state$delegate, MutableState $speed$delegate, LazyItemScope $this$items, int index, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter($this$items, "$this$items");
        int $dirty = $changed;
        if (($changed & 48) == 0) {
            $dirty |= $composer.changed(index) ? 32 : 16;
        }
        if (!$composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1664416157, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopDownloadsScreen.kt:197)");
            }
            boolean focused = DesktopDownloadsScreen$lambda$9($cursor$delegate).getZone() == DownloadsZone.List && index == $safeIndex;
            DownloadRow row = DesktopDownloadsScreen$lambda$7($rows$delegate).get(index);
            switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), DownloadRow.Section.class, DownloadRow.Anime.class, DownloadRow.Episode.class).dynamicInvoker().invoke(row, 0) /* invoke-custom */) {
                case 0:
                    $composer.startReplaceGroup(1776099268);
                    DownloadRowViewsKt.SectionHeaderView(((DownloadRow.Section) row).getTitle(), ((DownloadRow.Section) row).getCount(), $composer, 0);
                    $composer.endReplaceGroup();
                    break;
                case 1:
                    $composer.startReplaceGroup(1776102459);
                    DownloadRow.Anime anime = (DownloadRow.Anime) row;
                    boolean z = focused;
                    boolean invalid$iv = (($dirty & 112) == 32) | $composer.changedInstance(row);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = () -> {
                            return DesktopDownloadsScreen$lambda$34$1$0$3$0$0(r0, r1, r2, r3);
                        };
                        anime = anime;
                        z = z;
                        $composer.updateRememberedValue(value$iv);
                        obj3 = value$iv;
                    } else {
                        obj3 = it$iv;
                    }
                    Function0 function0 = (Function0) obj3;
                    boolean invalid$iv2 = $composer.changedInstance(row);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        DownloadRow.Anime anime2 = anime;
                        Object value$iv2 = () -> {
                            return DesktopDownloadsScreen$lambda$34$1$0$3$1$0(r0, r1);
                        };
                        anime = anime2;
                        z = z;
                        function0 = function0;
                        $composer.updateRememberedValue(value$iv2);
                        obj4 = value$iv2;
                    } else {
                        obj4 = it$iv2;
                    }
                    DownloadRowViewsKt.AnimeRowView(anime, z, function0, (Function0) obj4, null, $composer, DownloadRow.Anime.$stable, 16);
                    $composer.endReplaceGroup();
                    break;
                case 2:
                    $composer.startReplaceGroup(-774930920);
                    DownloadedEpisode download = ((DownloadRow.Episode) row).getDownload();
                    boolean zContains = DesktopDownloadsScreen$lambda$0($state$delegate).getWatchedDownloadIds().contains(((DownloadRow.Episode) row).getDownload().getId());
                    boolean showAnime = ((DownloadRow.Episode) row).getShowAnime();
                    double dOf = DesktopDownloadsScreen$lambda$24($speed$delegate).of(((DownloadRow.Episode) row).getDownload().getId());
                    DownloadedEpisode downloadedEpisode = download;
                    boolean z2 = focused;
                    boolean z3 = showAnime;
                    double d = dOf;
                    boolean invalid$iv3 = (($dirty & 112) == 32) | $composer.changed($onPlayEpisode) | $composer.changedInstance($viewModel) | $composer.changedInstance(row);
                    Object it$iv3 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = () -> {
                            return DesktopDownloadsScreen$lambda$34$1$0$3$2$0(r0, r1, r2, r3, r4);
                        };
                        downloadedEpisode = downloadedEpisode;
                        z2 = z2;
                        z3 = z3;
                        d = d;
                        $composer.updateRememberedValue(value$iv3);
                        obj = value$iv3;
                    } else {
                        obj = it$iv3;
                    }
                    Function0 function1 = (Function0) obj;
                    boolean invalid$iv4 = $composer.changedInstance(row);
                    Object it$iv4 = $composer.rememberedValue();
                    if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                        DownloadedEpisode downloadedEpisode2 = downloadedEpisode;
                        Object value$iv4 = () -> {
                            return DesktopDownloadsScreen$lambda$34$1$0$3$3$0(r0, r1);
                        };
                        downloadedEpisode = downloadedEpisode2;
                        z2 = z2;
                        z3 = z3;
                        d = d;
                        function1 = function1;
                        $composer.updateRememberedValue(value$iv4);
                        obj2 = value$iv4;
                    } else {
                        obj2 = it$iv4;
                    }
                    DownloadRowViewsKt.EpisodeRowView(downloadedEpisode, z2, z3, d, function1, (Function0) obj2, zContains, null, $composer, DownloadedEpisode.$stable, 128);
                    $composer.endReplaceGroup();
                    break;
                default:
                    $composer.startReplaceGroup(1776097914);
                    $composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopDownloadsScreen$lambda$34$1$0$3$0$0(int $index, DownloadRow $row, MutableState $cursor$delegate, MutableState $toggled$delegate) {
        $cursor$delegate.setValue(new DownloadsCursor(DownloadsZone.List, $index));
        $toggled$delegate.setValue(toggle(DesktopDownloadsScreen$lambda$4($toggled$delegate), ((DownloadRow.Anime) $row).getAnimeId()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit DesktopDownloadsScreen$lambda$34$1$0$3$1$0(DownloadRow $row, MutableState $deleteRequest$delegate) throws NoWhenBranchMatchedException {
        DesktopDownloadsScreen$requestDelete($deleteRequest$delegate, $row);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit DesktopDownloadsScreen$lambda$34$1$0$3$2$0(int $index, DownloadRow $row, MutableState $cursor$delegate, Function1 $onPlayEpisode, DownloadsViewModel $viewModel) throws NoWhenBranchMatchedException {
        $cursor$delegate.setValue(new DownloadsCursor(DownloadsZone.List, $index));
        DesktopDownloadsScreen$act($onPlayEpisode, $viewModel, ((DownloadRow.Episode) $row).getDownload());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit DesktopDownloadsScreen$lambda$34$1$0$3$3$0(DownloadRow $row, MutableState $deleteRequest$delegate) throws NoWhenBranchMatchedException {
        DesktopDownloadsScreen$requestDelete($deleteRequest$delegate, $row);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopDownloadsScreen$lambda$34$2$0(DownloadsViewModel $viewModel, MutableState $deleteRequest$delegate) {
        List<String> ids;
        DeleteRequest deleteRequestDesktopDownloadsScreen$lambda$12 = DesktopDownloadsScreen$lambda$12($deleteRequest$delegate);
        if (deleteRequestDesktopDownloadsScreen$lambda$12 != null && (ids = deleteRequestDesktopDownloadsScreen$lambda$12.getIds()) != null) {
            for (String p0 : ids) {
                $viewModel.onDeleteDownload(p0);
            }
        }
        $deleteRequest$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopDownloadsScreen$lambda$34$3$0(MutableState $deleteRequest$delegate) {
        $deleteRequest$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final Set<Integer> toggle(Set<Integer> set, int id) {
        return set.contains(Integer.valueOf(id)) ? SetsKt.minus(set, Integer.valueOf(id)) : SetsKt.plus(set, Integer.valueOf(id));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:14:0x00cb  */
    public static final /* synthetic */ void access$DesktopDownloadsScreen$handle(int safeIndex, DownloadsViewModel $viewModel, Function0 $onNavigateBack, State rows$delegate, MutableState cursor$delegate, State state$delegate, State summary$delegate, MutableState filterCursor$delegate, MutableState toggled$delegate, Function1 $onPlayEpisode, MutableState deleteRequest$delegate, DownloadsCommand command) throws NoWhenBranchMatchedException {
        DownloadsCursor downloadsCursorDesktopDownloadsScreen$lambda$9;
        DownloadRow downloadRow = (DownloadRow) CollectionsKt.getOrNull(DesktopDownloadsScreen$lambda$7(rows$delegate), safeIndex);
        switch (WhenMappings.$EnumSwitchMapping$1[command.ordinal()]) {
            case 1:
            case 2:
                MutableState mutableState = cursor$delegate;
                if (DesktopDownloadsScreen$lambda$9(mutableState).getZone() == DownloadsZone.Filters) {
                    if (command != DownloadsCommand.Down) {
                        downloadsCursorDesktopDownloadsScreen$lambda$9 = DesktopDownloadsScreen$lambda$9(cursor$delegate);
                    } else {
                        if (!DesktopDownloadsScreen$lambda$7(rows$delegate).isEmpty()) {
                            DownloadsZone downloadsZone = DownloadsZone.List;
                            DownloadRows downloadRows = DownloadRows.INSTANCE;
                            downloadsCursorDesktopDownloadsScreen$lambda$9 = new DownloadsCursor(downloadsZone, DownloadRows.clamp(0, DesktopDownloadsScreen$lambda$7(rows$delegate)));
                        } else {
                            downloadsCursorDesktopDownloadsScreen$lambda$9 = DesktopDownloadsScreen$lambda$9(cursor$delegate);
                        }
                    }
                } else if (command == DownloadsCommand.Up) {
                    DownloadRows downloadRows2 = DownloadRows.INSTANCE;
                    Integer numStep = DownloadRows.step(DesktopDownloadsScreen$lambda$7(rows$delegate), safeIndex, -1);
                    if (numStep != null) {
                        mutableState = mutableState;
                        downloadsCursorDesktopDownloadsScreen$lambda$9 = new DownloadsCursor(DownloadsZone.List, numStep.intValue());
                    } else {
                        downloadsCursorDesktopDownloadsScreen$lambda$9 = new DownloadsCursor(DownloadsZone.Filters, 0);
                    }
                } else {
                    DownloadRows downloadRows3 = DownloadRows.INSTANCE;
                    Integer numStep2 = DownloadRows.step(DesktopDownloadsScreen$lambda$7(rows$delegate), safeIndex, 1);
                    if (numStep2 != null) {
                        mutableState = mutableState;
                        downloadsCursorDesktopDownloadsScreen$lambda$9 = new DownloadsCursor(DownloadsZone.List, numStep2.intValue());
                    } else {
                        downloadsCursorDesktopDownloadsScreen$lambda$9 = DesktopDownloadsScreen$lambda$9(cursor$delegate);
                    }
                }
                mutableState.setValue(downloadsCursorDesktopDownloadsScreen$lambda$9);
                return;
            case 3:
            case 4:
                if (DesktopDownloadsScreen$lambda$9(cursor$delegate).getZone() == DownloadsZone.Filters) {
                    DownloadFilterCycle downloadFilterCycle = DownloadFilterCycle.INSTANCE;
                    List<DownloadsViewModel.DownloadFilter> listVisible = DownloadFilterCycle.visible(DesktopDownloadsScreen$lambda$0(state$delegate).getSelectedFilter(), DesktopDownloadsScreen$lambda$2(summary$delegate));
                    filterCursor$delegate.setValue(listVisible.get(RangesKt.coerceIn(RangesKt.coerceAtLeast(listVisible.indexOf(DesktopDownloadsScreen$lambda$15(filterCursor$delegate)), 0) + (command == DownloadsCommand.Right ? 1 : -1), 0, CollectionsKt.getLastIndex(listVisible))));
                    return;
                } else {
                    if (downloadRow instanceof DownloadRow.Anime) {
                        if (((DownloadRow.Anime) downloadRow).getCollapsed() != (command == DownloadsCommand.Right)) {
                            return;
                        }
                        toggled$delegate.setValue(toggle(DesktopDownloadsScreen$lambda$4(toggled$delegate), ((DownloadRow.Anime) downloadRow).getAnimeId()));
                        return;
                    }
                    return;
                }
            case 5:
                if (DesktopDownloadsScreen$lambda$9(cursor$delegate).getZone() == DownloadsZone.Filters) {
                    if (DesktopDownloadsScreen$lambda$15(filterCursor$delegate) != DesktopDownloadsScreen$lambda$0(state$delegate).getSelectedFilter()) {
                        $viewModel.selectFilter(DesktopDownloadsScreen$lambda$15(filterCursor$delegate));
                        return;
                    }
                    DownloadsZone downloadsZone2 = DownloadsZone.List;
                    DownloadRows downloadRows4 = DownloadRows.INSTANCE;
                    cursor$delegate.setValue(new DownloadsCursor(downloadsZone2, DownloadRows.clamp(0, DesktopDownloadsScreen$lambda$7(rows$delegate))));
                    return;
                }
                if (downloadRow instanceof DownloadRow.Anime) {
                    toggled$delegate.setValue(toggle(DesktopDownloadsScreen$lambda$4(toggled$delegate), ((DownloadRow.Anime) downloadRow).getAnimeId()));
                    return;
                } else {
                    if (downloadRow instanceof DownloadRow.Episode) {
                        DesktopDownloadsScreen$act($onPlayEpisode, $viewModel, ((DownloadRow.Episode) downloadRow).getDownload());
                        return;
                    }
                    return;
                }
            case 6:
                DownloadRow.Episode episode = downloadRow instanceof DownloadRow.Episode ? (DownloadRow.Episode) downloadRow : null;
                if (episode != null) {
                    DownloadedEpisode download = episode.getDownload();
                    DownloadActions downloadActions = DownloadActions.INSTANCE;
                    RowAction rowAction = DownloadActions.toggleTarget(download.getDownloadStatus());
                    switch (rowAction == null ? -1 : WhenMappings.$EnumSwitchMapping$0[rowAction.ordinal()]) {
                        case 2:
                            $viewModel.onPauseDownload(download.getId());
                            return;
                        case 3:
                            $viewModel.onResumeDownload(download.getId());
                            return;
                        default:
                            return;
                    }
                }
                return;
            case 7:
                if (DesktopDownloadsScreen$lambda$9(cursor$delegate).getZone() == DownloadsZone.List) {
                    DesktopDownloadsScreen$requestDelete(deleteRequest$delegate, downloadRow);
                    return;
                }
                return;
            case 8:
                DesktopDownloadsScreen$requestDeleteWatched(state$delegate, deleteRequest$delegate);
                return;
            case 9:
                DesktopDownloadsScreen$requestDeleteAll(state$delegate, deleteRequest$delegate);
                return;
            case 10:
                DesktopDownloadsScreen$pauseAll($viewModel, state$delegate);
                return;
            case 11:
                DesktopDownloadsScreen$resumeAll($viewModel, state$delegate);
                return;
            case 12:
                DownloadFilterCycle downloadFilterCycle2 = DownloadFilterCycle.INSTANCE;
                $viewModel.selectFilter(DownloadFilterCycle.next(DesktopDownloadsScreen$lambda$0(state$delegate).getSelectedFilter(), 1));
                return;
            case 13:
                DownloadFilterCycle downloadFilterCycle3 = DownloadFilterCycle.INSTANCE;
                $viewModel.selectFilter(DownloadFilterCycle.next(DesktopDownloadsScreen$lambda$0(state$delegate).getSelectedFilter(), -1));
                return;
            case 14:
                $onNavigateBack.invoke();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
