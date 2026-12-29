/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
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
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.unit.Dp
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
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
 *  kotlin.jvm.internal.Intrinsics$Kotlin
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KFunction
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DesktopDownloadsScreenKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.DeleteRequest;
import com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreenKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadActions;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadFilterCycle;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadRow;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadRowViewsKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadRows;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsCommand;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsCursor;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsFilterBarKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsFormat;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsHeroKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsKeyMap;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsOverlaysKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsPalette;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsSummary;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsZone;
import com.darkdeveloper.kawaiianimes.ui.downloads.HeroActions;
import com.darkdeveloper.kawaiianimes.ui.downloads.RowAction;
import com.darkdeveloper.kawaiianimes.ui.downloads.SpeedSnapshot;
import com.darkdeveloper.kawaiianimes.ui.downloads.SpeedTracker;
import java.lang.runtime.SwitchBootstraps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000v\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u001aK\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0002\u0010\f\u001a \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015*\b\u0012\u0004\u0012\u00020\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0013\u00a8\u0006\u0017\u00b2\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002\u00b2\u0006\u0010\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015X\u008a\u008e\u0002\u00b2\u0006\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u008a\u0084\u0002\u00b2\u0006\n\u0010 \u001a\u00020!X\u008a\u008e\u0002\u00b2\u0006\f\u0010\"\u001a\u0004\u0018\u00010#X\u008a\u008e\u0002\u00b2\u0006\n\u0010$\u001a\u00020%X\u008a\u008e\u0002\u00b2\u0006\n\u0010&\u001a\u00020'X\u008a\u008e\u0002\u00b2\u0006\n\u0010(\u001a\u00020)X\u008a\u008e\u0002"}, d2={"LEADING_ITEMS", "", "REVEAL_MARGIN", "DesktopDownloadsScreen", "", "onNavigateBack", "Lkotlin/Function0;", "onPlayEpisode", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "BOTTOM_SPACE", "Landroidx/compose/ui/unit/Dp;", "F", "toggle", "", "id", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadsUiState;", "summary", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "toggled", "rows", "", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow;", "cursor", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCursor;", "deleteRequest", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DeleteRequest;", "filterCursor", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;", "confirmFocused", "", "speed", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/SpeedSnapshot;"})
@SourceDebugExtension(value={"SMAP\nDesktopDownloadsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDownloadsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DesktopDownloadsScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,242:1\n1047#2,6:243\n1047#2,6:249\n1047#2,6:255\n1047#2,6:261\n1047#2,6:267\n1047#2,6:273\n1047#2,6:279\n1047#2,6:285\n1047#2,6:291\n1047#2,6:297\n1047#2,6:303\n1047#2,6:309\n1047#2,6:315\n1047#2,6:321\n1047#2,6:359\n1047#2,6:365\n1047#2,6:371\n1047#2,6:415\n1047#2,6:421\n1047#2,6:427\n1047#2,6:433\n1047#2,6:439\n1047#2,6:445\n1047#2,6:451\n70#3:327\n67#3,9:328\n77#3:380\n81#4,6:337\n88#4,6:352\n96#4:379\n402#5,9:343\n411#5:358\n412#5,2:377\n85#6:381\n85#6:382\n85#6:383\n117#6,2:384\n85#6:386\n85#6:387\n117#6,2:388\n85#6:390\n117#6,2:391\n85#6:393\n117#6,2:394\n85#6:396\n117#6,2:397\n85#6:399\n117#6,2:400\n1745#7:402\n1820#7,3:403\n1745#7:406\n1820#7,3:407\n2199#7,2:410\n2199#7,2:412\n2199#7,2:457\n1#8:414\n142#9:459\n*S KotlinDebug\n*F\n+ 1 DesktopDownloadsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DesktopDownloadsScreenKt\n*L\n39#1:243,6\n40#1:249,6\n41#1:255,6\n44#1:261,6\n45#1:267,6\n46#1:273,6\n47#1:279,6\n48#1:285,6\n49#1:291,6\n51#1:297,6\n52#1:303,6\n53#1:309,6\n58#1:315,6\n146#1:321,6\n178#1:359,6\n230#1:365,6\n234#1:371,6\n172#1:415,6\n183#1:421,6\n194#1:427,6\n204#1:433,6\n208#1:439,6\n216#1:445,6\n220#1:451,6\n141#1:327\n141#1:328,9\n141#1:380\n141#1:337,6\n141#1:352,6\n141#1:379\n141#1:343,9\n141#1:358\n141#1:377,2\n37#1:381\n39#1:382\n40#1:383\n40#1:384,2\n41#1:386\n44#1:387\n44#1:388,2\n45#1:390\n45#1:391,2\n46#1:393\n46#1:394,2\n48#1:396\n48#1:397,2\n52#1:399\n52#1:400,2\n68#1:402\n68#1:403,3\n89#1:406\n89#1:407,3\n102#1:410,2\n103#1:412,2\n231#1:457,2\n239#1:459\n*E\n"})
public final class DesktopDownloadsScreenKt {
    private static final int LEADING_ITEMS = 2;
    private static final int REVEAL_MARGIN = 24;
    private static final float BOTTOM_SPACE = Dp.constructor-impl((float)72.0f);

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=876909955, startOffset=1326, endOffset=12152)
    public static final void DesktopDownloadsScreen(Function0<Unit> onNavigateBack, Function1<? super DownloadedEpisode, Unit> onPlayEpisode, DownloadsViewModel viewModel, Composer $composer, int $changed) {
        void var3_3;
        Intrinsics.checkNotNullParameter(onNavigateBack, (String)"onNavigateBack");
        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
        $composer = $composer.startRestartGroup(876909955);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changedInstance(onNavigateBack) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onPlayEpisode) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= (($changed & 0x200) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            Function0 function0;
            Object object;
            Function0 function02;
            Object value$iv;
            Function0 function03;
            DeleteRequest deleteRequest;
            void $this$cache$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Function2 function2;
            Function2 function22;
            Function2 value$iv2;
            Object object2;
            Object object3;
            Object object4;
            Object value$iv3;
            Object object5;
            MutableState mutableState;
            Object object6;
            Object object7;
            Object object8;
            Object object9;
            MutableState value$iv4;
            Object object10;
            Object object11;
            State value$iv5;
            Object object12;
            State state2;
            Object object13;
            State value$iv6;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)876909955, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreen (DesktopDownloadsScreen.kt:35)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            boolean showVipNotice2 = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)state$delegate).getShowVipNotice();
            Composer $this$cache$iv2 = $composer;
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv6 = SnapshotStateKt.derivedStateOf(() -> DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$1$0(state$delegate));
                $this$cache$iv2.updateRememberedValue((Object)value$iv6);
                object13 = value$iv6;
            } else {
                object13 = it$iv;
            }
            State summary$delegate = state2 = (State)object13;
            Composer $this$cache$iv3 = $composer;
            Object it$iv2 = $this$cache$iv3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv6 = SnapshotStateKt.mutableStateOf$default((Object)SetsKt.emptySet(), null, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv6);
                object12 = value$iv6;
            } else {
                object12 = it$iv2;
            }
            $this$cache$iv2 = (MutableState)object12;
            MutableState toggled$delegate = $this$cache$iv2;
            Composer $this$cache$iv4 = $composer;
            Object it$iv3 = $this$cache$iv4.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv5 = SnapshotStateKt.derivedStateOf(() -> DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$6$0(state$delegate, toggled$delegate));
                $this$cache$iv4.updateRememberedValue((Object)value$iv5);
                object11 = value$iv5;
            } else {
                object11 = it$iv3;
            }
            $this$cache$iv3 = (State)object11;
            State rows$delegate = $this$cache$iv3;
            Composer $this$cache$iv5 = $composer;
            Object it$iv4 = $this$cache$iv5.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                value$iv5 = SnapshotStateKt.mutableStateOf$default((Object)DownloadsCursor.Companion.getStart(), null, (int)2, null);
                $this$cache$iv5.updateRememberedValue((Object)value$iv5);
                object10 = value$iv5;
            } else {
                object10 = it$iv4;
            }
            $this$cache$iv4 = (MutableState)object10;
            MutableState cursor$delegate = $this$cache$iv4;
            Composer $this$cache$iv6 = $composer;
            Object it$iv5 = $this$cache$iv6.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                value$iv4 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv6.updateRememberedValue((Object)value$iv4);
                object9 = value$iv4;
            } else {
                object9 = it$iv5;
            }
            $this$cache$iv5 = (MutableState)object9;
            MutableState deleteRequest$delegate = $this$cache$iv5;
            Composer $this$cache$iv7 = $composer;
            Object it$iv6 = $this$cache$iv7.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                value$iv4 = SnapshotStateKt.mutableStateOf$default((Object)((Object)DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)state$delegate).getSelectedFilter()), null, (int)2, null);
                $this$cache$iv7.updateRememberedValue((Object)value$iv4);
                object8 = value$iv4;
            } else {
                object8 = it$iv6;
            }
            $this$cache$iv6 = (MutableState)object8;
            MutableState filterCursor$delegate = $this$cache$iv6;
            DownloadsViewModel.DownloadFilter downloadFilter = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)state$delegate).getSelectedFilter();
            $this$cache$iv7 = $composer;
            boolean invalid$iv = $composer.changed((Object)state$delegate);
            it$iv6 = $this$cache$iv7.rememberedValue();
            if (invalid$iv || it$iv6 == Composer.Companion.getEmpty()) {
                downloadFilter = object7 = downloadFilter;
                value$iv4 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((State<DownloadsViewModel.DownloadsUiState>)state$delegate, (MutableState<DownloadsViewModel.DownloadFilter>)filterCursor$delegate, null){
                    private int label;
                    private /* synthetic */ State<DownloadsViewModel.DownloadsUiState> $state$delegate;
                    private /* synthetic */ MutableState<DownloadsViewModel.DownloadFilter> $filterCursor$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$state$delegate = var1_1;
                        this.$filterCursor$delegate = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$lambda$16(this.$filterCursor$delegate, DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$lambda$0(this.$state$delegate).getSelectedFilter());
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
                $this$cache$iv7.updateRememberedValue((Object)value$iv4);
                object6 = value$iv4;
            } else {
                object6 = it$iv6;
            }
            $this$cache$iv6 = (Function2)object6;
            EffectsKt.LaunchedEffect((Object)((Object)downloadFilter), (Function2)$this$cache$iv6, (Composer)$composer, (int)0);
            Composer $this$cache$iv8 = $composer;
            Object it$iv7 = $this$cache$iv8.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                value$iv4 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv8.updateRememberedValue((Object)value$iv4);
                mutableState = value$iv4;
            } else {
                mutableState = value$iv4;
            }
            $this$cache$iv7 = mutableState;
            MutableState confirmFocused$delegate = mutableState;
            Object object14 = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$12((MutableState<DeleteRequest>)deleteRequest$delegate);
            $this$cache$iv8 = $composer;
            it$iv7 = $this$cache$iv8.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                object7 = object14;
                object14 = object7;
                Function2 value$iv7 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((MutableState<Boolean>)confirmFocused$delegate, null){
                    private int label;
                    private /* synthetic */ MutableState<Boolean> $confirmFocused$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$confirmFocused$delegate = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$lambda$20(this.$confirmFocused$delegate, false);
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
                $this$cache$iv8.updateRememberedValue((Object)value$iv7);
                object5 = value$iv7;
            } else {
                object5 = it$iv7;
            }
            $this$cache$iv7 = (Function2)object5;
            EffectsKt.LaunchedEffect((Object)object14, (Function2)$this$cache$iv7, (Composer)$composer, (int)DeleteRequest.$stable);
            LazyListState listState = LazyListStateKt.rememberLazyListState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
            Composer $this$cache$iv9 = $composer;
            it$iv7 = $this$cache$iv9.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                value$iv3 = new SpeedTracker(null, 1);
                $this$cache$iv9.updateRememberedValue(value$iv3);
                object4 = value$iv3;
            } else {
                object4 = it$iv7;
            }
            it$iv5 = (SpeedTracker)object4;
            SpeedTracker tracker = it$iv5;
            Object $this$cache$iv10 = $composer;
            Object it$iv8 = $this$cache$iv10.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                MutableState value$iv8 = SnapshotStateKt.mutableStateOf$default((Object)SpeedSnapshot.Companion.getEmpty(), null, (int)2, null);
                $this$cache$iv10.updateRememberedValue((Object)value$iv8);
                object3 = value$iv8;
            } else {
                object3 = it$iv8;
            }
            $this$cache$iv9 = (MutableState)object3;
            MutableState speed$delegate = $this$cache$iv9;
            List<DownloadedEpisode> list = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)state$delegate).getDownloads();
            $this$cache$iv10 = $composer;
            boolean invalid$iv2 = $composer.changedInstance((Object)tracker) | $composer.changed((Object)state$delegate);
            it$iv8 = $this$cache$iv10.rememberedValue();
            if (invalid$iv2 || it$iv8 == Composer.Companion.getEmpty()) {
                list = invalid$iv2 = list;
                value$iv3 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(tracker, (State<DownloadsViewModel.DownloadsUiState>)state$delegate, (MutableState<SpeedSnapshot>)speed$delegate, null){
                    private int label;
                    private /* synthetic */ SpeedTracker $tracker;
                    private /* synthetic */ State<DownloadsViewModel.DownloadsUiState> $state$delegate;
                    private /* synthetic */ MutableState<SpeedSnapshot> $speed$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$tracker = var1_1;
                        this.$state$delegate = var2_2;
                        this.$speed$delegate = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$lambda$25(this.$speed$delegate, this.$tracker.update(DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$lambda$0(this.$state$delegate).getDownloads()));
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
                $this$cache$iv10.updateRememberedValue(value$iv3);
                object2 = value$iv3;
            } else {
                object2 = it$iv8;
            }
            $this$cache$iv9 = (Function2)object2;
            EffectsKt.LaunchedEffect(list, (Function2)$this$cache$iv9, (Composer)$composer, (int)0);
            int safeIndex = DownloadRows.clamp(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9((MutableState<DownloadsCursor>)cursor$delegate).getIndex(), DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7((State<? extends List<? extends DownloadRow>>)rows$delegate));
            DownloadRow downloadRow = (DownloadRow)CollectionsKt.getOrNull(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7((State<? extends List<? extends DownloadRow>>)rows$delegate), (int)safeIndex);
            $this$cache$iv10 = downloadRow != null ? downloadRow.getKey() : null;
            Object object15 = $this$cache$iv10;
            Object object16 = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9((MutableState<DownloadsCursor>)cursor$delegate).getZone();
            $this$cache$iv10 = $composer;
            boolean invalid$iv32 = $composer.changed(safeIndex) | $composer.changed((Object)listState);
            Object it$iv9 = $this$cache$iv10.rememberedValue();
            if (invalid$iv32 || it$iv9 == Composer.Companion.getEmpty()) {
                value$iv3 = object16;
                it$iv9 = object15;
                Function2 invalid$iv32 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(safeIndex, listState, (MutableState<DownloadsCursor>)cursor$delegate, null){
                    private int I$0;
                    private int I$1;
                    private Object L$0;
                    private Object L$1;
                    private int label;
                    private /* synthetic */ int $safeIndex;
                    private /* synthetic */ LazyListState $listState;
                    private /* synthetic */ MutableState<DownloadsCursor> $cursor$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$safeIndex = var1_1;
                        this.$listState = var2_2;
                        this.$cursor$delegate = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var6_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                target = DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$lambda$9(this.$cursor$delegate).getZone() == DownloadsZone.Filters ? 0 : this.$safeIndex + 2;
                                info = this.$listState.getLayoutInfo();
                                var4_5 = info.getVisibleItemsInfo();
                                var3_7 = var4_5.iterator();
                                while (var3_7.hasNext()) {
                                    element$iv = var3_7.next();
                                    var5_8 = (LazyListItemInfo)element$iv;
                                    if (!(var5_8.getIndex() == target)) continue;
                                    v0 = element$iv;
                                    ** GOTO lbl16
                                }
                                v0 = null;
lbl16:
                                // 2 sources

                                item = v0;
                                var4_6 = item == null || item.getOffset() < 0 || item.getOffset() + item.getSize() > info.getViewportEndOffset();
                                if (var4_6) {
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_4);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(var3_7);
                                    this.I$0 = var1_2;
                                    this.I$1 = 1;
                                    this.label = 1;
                                    if (this.$listState.animateScrollToItem(target, -24, (Continuation)this) == var6_3) {
                                        return var6_3;
                                    }
                                }
                                ** GOTO lbl35
                            }
                            case 1: {
                                (LazyListItemInfo)this.L$1;
                                (LazyListLayoutInfo)this.L$0;
                                ResultKt.throwOnFailure((Object)var1_1);
lbl35:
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
                object15 = it$iv9;
                object16 = value$iv3;
                value$iv2 = invalid$iv32;
                $this$cache$iv10.updateRememberedValue((Object)value$iv2);
                function22 = value$iv2;
            } else {
                function22 = value$iv2;
            }
            value$iv2 = function22;
            EffectsKt.LaunchedEffect((Object)object15, (Object)object16, (Function2)value$iv2, (Composer)$composer, (int)0);
            Object object17 = KeyboardFocusGuardKt.keyboardFocusGuard(BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)DownloadsPalette.INSTANCE.getPage-0d7_KjU(), null, (int)2, null), DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$12((MutableState<DeleteRequest>)deleteRequest$delegate) == null, !showVipNotice2, $composer, 0, 0);
            $this$cache$iv10 = $composer;
            boolean invalid$iv4 = $composer.changed(showVipNotice2) | (($dirty & 0x380) == 256 || ($dirty & 0x200) != 0 && $composer.changedInstance((Object)viewModel)) | $composer.changed(safeIndex) | $composer.changed((Object)state$delegate) | ($dirty & 0x70) == 32 | ($dirty & 0xE) == 4;
            it$iv9 = $this$cache$iv10.rememberedValue();
            if (invalid$iv4 || it$iv9 == Composer.Companion.getEmpty()) {
                it$iv9 = object17;
                object17 = it$iv9;
                value$iv2 = (Function1)new Function1<KeyEvent, Boolean>(showVipNotice2, viewModel, (MutableState<DeleteRequest>)deleteRequest$delegate, (MutableState<Boolean>)confirmFocused$delegate, safeIndex, onNavigateBack, (State<? extends List<? extends DownloadRow>>)rows$delegate, (MutableState<DownloadsCursor>)cursor$delegate, (State<DownloadsViewModel.DownloadsUiState>)state$delegate, (State<DownloadsSummary>)summary$delegate, (MutableState<DownloadsViewModel.DownloadFilter>)filterCursor$delegate, (MutableState<Set<Integer>>)toggled$delegate, onPlayEpisode){
                    private /* synthetic */ boolean $showVipNotice;
                    private /* synthetic */ DownloadsViewModel $viewModel;
                    private /* synthetic */ MutableState<DeleteRequest> $deleteRequest$delegate;
                    private /* synthetic */ MutableState<Boolean> $confirmFocused$delegate;
                    private /* synthetic */ int $safeIndex;
                    private /* synthetic */ Function0<Unit> $onNavigateBack;
                    private /* synthetic */ State<List<DownloadRow>> $rows$delegate;
                    private /* synthetic */ MutableState<DownloadsCursor> $cursor$delegate;
                    private /* synthetic */ State<DownloadsViewModel.DownloadsUiState> $state$delegate;
                    private /* synthetic */ State<DownloadsSummary> $summary$delegate;
                    private /* synthetic */ MutableState<DownloadsViewModel.DownloadFilter> $filterCursor$delegate;
                    private /* synthetic */ MutableState<Set<Integer>> $toggled$delegate;
                    private /* synthetic */ Function1<DownloadedEpisode, Unit> $onPlayEpisode;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$showVipNotice = var1_1;
                        this.$viewModel = var2_2;
                        this.$deleteRequest$delegate = var3_3;
                        this.$confirmFocused$delegate = $confirmFocused$delegate;
                        this.$safeIndex = $safeIndex;
                        this.$onNavigateBack = $onNavigateBack;
                        this.$rows$delegate = $rows$delegate;
                        this.$cursor$delegate = $cursor$delegate;
                        this.$state$delegate = $state$delegate;
                        this.$summary$delegate = $summary$delegate;
                        this.$filterCursor$delegate = $filterCursor$delegate;
                        this.$toggled$delegate = $toggled$delegate;
                        this.$onPlayEpisode = $onPlayEpisode;
                    }

                    private Boolean invoke-ZmokQxo(Object event) {
                        Iterator<T> iterator;
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        DownloadsCommand downloadsCommand = DownloadsKeyMap.resolve-odU-Sow(KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), KeyEvent_desktopKt.isShiftPressed-ZmokQxo((Object)event));
                        if (downloadsCommand == null) {
                            return Boolean.FALSE;
                        }
                        Object command = downloadsCommand;
                        if (this.$showVipNotice && command != DownloadsCommand.Back) {
                            return Boolean.FALSE;
                        }
                        if (DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$lambda$12(this.$deleteRequest$delegate) != null) {
                            switch (DesktopDownloadsScreen.5.WhenMappings.$EnumSwitchMapping$0[command.ordinal()]) {
                                case 1: 
                                case 2: 
                                case 3: 
                                case 4: 
                                case 5: 
                                case 6: {
                                    DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$lambda$20(this.$confirmFocused$delegate, !DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$lambda$19(this.$confirmFocused$delegate));
                                    break;
                                }
                                case 7: {
                                    Object object;
                                    if (DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$lambda$19(this.$confirmFocused$delegate) && (object = DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$lambda$12(this.$deleteRequest$delegate)) != null && (object = ((DeleteRequest)object).getIds()) != null) {
                                        command = (Iterable)object;
                                        DownloadsViewModel downloadsViewModel = this.$viewModel;
                                        iterator = iterator.iterator();
                                        while (iterator.hasNext()) {
                                            T t = iterator.next();
                                            String p0 = (String)t;
                                            downloadsViewModel.onDeleteDownload((String)t);
                                        }
                                    }
                                    DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$lambda$13(this.$deleteRequest$delegate, null);
                                    break;
                                }
                                case 8: {
                                    DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$lambda$13(this.$deleteRequest$delegate, null);
                                }
                            }
                            return Boolean.TRUE;
                        }
                        DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$handle(this.$safeIndex, this.$viewModel, this.$onNavigateBack, this.$rows$delegate, this.$cursor$delegate, this.$state$delegate, this.$summary$delegate, this.$filterCursor$delegate, this.$toggled$delegate, this.$onPlayEpisode, this.$deleteRequest$delegate, (DownloadsCommand)((Object)iterator));
                        return Boolean.TRUE;
                    }
                };
                $this$cache$iv10.updateRememberedValue((Object)value$iv2);
                function2 = value$iv2;
            } else {
                function2 = value$iv2;
            }
            value$iv2 = (Function1)function2;
            value$iv2 = KeyInputModifierKt.onPreviewKeyEvent((Modifier)object17, (Function1)value$iv2);
            Composer $composer$iv = $composer;
            $this$cache$iv10 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv10, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function04 = ComposeUiNode.Companion.getConstructor();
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
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            if (!DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)state$delegate).isLoading() && DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$2((State<DownloadsSummary>)summary$delegate).getTotal() == 0) {
                $composer2.startReplaceGroup(675273421);
                DownloadsOverlaysKt.DownloadsEmpty(showVipNotice2, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-158268972, (boolean)true, (arg_0, arg_1) -> DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$34$0(onNavigateBack, state$delegate, viewModel, summary$delegate, speed$delegate, deleteRequest$delegate, arg_0, arg_1), (Composer)$composer2, (int)54)), (Composer)$composer2, 48);
                $composer2.endReplaceGroup();
            } else {
                Object object18;
                void $this$cache$iv11;
                $composer2.startReplaceGroup(675812945);
                Object object19 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                LazyListState lazyListState = listState;
                Object v23 = null;
                boolean bl = false;
                Object v25 = null;
                Object v26 = null;
                Object v27 = null;
                boolean bl2 = false;
                Object v29 = null;
                Object v30 = null;
                void showVipNotice2 = $composer2;
                boolean invalid$iv5 = ($dirty & 0xE) == 4 | $composer.changed((Object)state$delegate) | (($dirty & 0x380) == 256 || ($dirty & 0x200) != 0 && $composer.changedInstance((Object)viewModel)) | $composer.changed(safeIndex) | ($dirty & 0x70) == 32;
                it$iv9 = $this$cache$iv11.rememberedValue();
                if (invalid$iv5 || it$iv9 == Composer.Companion.getEmpty()) {
                    LazyListState lazyListState2 = lazyListState;
                    it$iv9 = object19;
                    state$delegate = arg_0 -> DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$34$1$0(onNavigateBack, state$delegate, viewModel, summary$delegate, speed$delegate, deleteRequest$delegate, filterCursor$delegate, cursor$delegate, rows$delegate, safeIndex, onPlayEpisode, toggled$delegate, arg_0);
                    object19 = it$iv9;
                    lazyListState = lazyListState2;
                    v23 = null;
                    bl = false;
                    v25 = null;
                    v26 = null;
                    v27 = null;
                    bl2 = false;
                    v29 = null;
                    v30 = null;
                    State value$iv9 = state$delegate;
                    $this$cache$iv11.updateRememberedValue((Object)value$iv9);
                    object18 = value$iv9;
                } else {
                    object18 = it$iv9;
                }
                summary$delegate = (Function1)object18;
                LazyDslKt.LazyColumn((Modifier)object19, (LazyListState)lazyListState, v23, (boolean)bl, v25, v26, v27, (boolean)bl2, v29, v30, (Function1)summary$delegate, (Composer)$composer2, (int)6, (int)0, (int)1020);
                $composer2.endReplaceGroup();
            }
            DeleteRequest deleteRequest2 = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$12((MutableState<DeleteRequest>)deleteRequest$delegate);
            boolean bl = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$19((MutableState<Boolean>)confirmFocused$delegate);
            summary$delegate = $composer2;
            boolean invalid$iv6 = ($dirty & 0x380) == 256 || ($dirty & 0x200) != 0 && $composer.changedInstance((Object)viewModel);
            Object it$iv10 = $this$cache$iv.rememberedValue();
            if (invalid$iv6 || it$iv10 == Composer.Companion.getEmpty()) {
                boolean bl3 = bl;
                deleteRequest = deleteRequest2;
                function03 = () -> DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$34$2$0(viewModel, deleteRequest$delegate);
                deleteRequest2 = deleteRequest;
                bl = bl3;
                value$iv = function03;
                $this$cache$iv.updateRememberedValue(value$iv);
                function02 = value$iv;
            } else {
                function02 = value$iv;
            }
            Function0 function05 = value$iv = (Function0)function02;
            $this$cache$iv = $composer2;
            it$iv10 = $this$cache$iv.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                function03 = function05;
                boolean bl4 = bl;
                deleteRequest = deleteRequest2;
                it$iv10 = () -> DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$34$3$0(deleteRequest$delegate);
                deleteRequest2 = deleteRequest;
                bl = bl4;
                function05 = function03;
                value$iv = it$iv10;
                $this$cache$iv.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                object = function0;
            }
            function0 = object;
            DownloadsOverlaysKt.DeleteConfirmModal(deleteRequest2, bl, (Function0<Unit>)function05, (Function0<Unit>)function0, (Composer)$composer2, 0xC00 | DeleteRequest.$stable);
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
            Function0<Unit> function0;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$35(function0, (Function1)var1_1, (DownloadsViewModel)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Set<Integer> toggle(Set<Integer> $this$toggle, int id) {
        void var1_1;
        Set<Integer> set;
        if ($this$toggle.contains(id)) {
            return SetsKt.minus($this$toggle, (Object)id);
        }
        return SetsKt.plus(set, (Object)((int)var1_1));
    }

    private static final DownloadsViewModel.DownloadsUiState DesktopDownloadsScreen$lambda$0(State<DownloadsViewModel.DownloadsUiState> $state$delegate) {
        State<DownloadsViewModel.DownloadsUiState> state2 = $state$delegate;
        return (DownloadsViewModel.DownloadsUiState)state2.getValue();
    }

    private static final DownloadsSummary DesktopDownloadsScreen$lambda$2(State<DownloadsSummary> $summary$delegate) {
        State<DownloadsSummary> state2 = $summary$delegate;
        return (DownloadsSummary)state2.getValue();
    }

    private static final Set<Integer> DesktopDownloadsScreen$lambda$4(MutableState<Set<Integer>> $toggled$delegate) {
        State state2 = (State)$toggled$delegate;
        return (Set)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopDownloadsScreen$lambda$5(MutableState<Set<Integer>> $toggled$delegate, Set<Integer> set) {
        void var1_1;
        MutableState<Set<Integer>> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final List<DownloadRow> DesktopDownloadsScreen$lambda$7(State<? extends List<? extends DownloadRow>> $rows$delegate) {
        State<? extends List<? extends DownloadRow>> state2 = $rows$delegate;
        return (List)state2.getValue();
    }

    private static final DownloadsCursor DesktopDownloadsScreen$lambda$9(MutableState<DownloadsCursor> $cursor$delegate) {
        State state2 = (State)$cursor$delegate;
        return (DownloadsCursor)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopDownloadsScreen$lambda$10(MutableState<DownloadsCursor> $cursor$delegate, DownloadsCursor downloadsCursor) {
        void var1_1;
        MutableState<DownloadsCursor> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final DeleteRequest DesktopDownloadsScreen$lambda$12(MutableState<DeleteRequest> $deleteRequest$delegate) {
        State state2 = (State)$deleteRequest$delegate;
        return (DeleteRequest)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopDownloadsScreen$lambda$13(MutableState<DeleteRequest> $deleteRequest$delegate, DeleteRequest deleteRequest) {
        void var1_1;
        MutableState<DeleteRequest> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final DownloadsViewModel.DownloadFilter DesktopDownloadsScreen$lambda$15(MutableState<DownloadsViewModel.DownloadFilter> $filterCursor$delegate) {
        State state2 = (State)$filterCursor$delegate;
        return (DownloadsViewModel.DownloadFilter)((Object)state2.getValue());
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopDownloadsScreen$lambda$16(MutableState<DownloadsViewModel.DownloadFilter> $filterCursor$delegate, DownloadsViewModel.DownloadFilter downloadFilter) {
        void var1_1;
        MutableState<DownloadsViewModel.DownloadFilter> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean DesktopDownloadsScreen$lambda$19(MutableState<Boolean> $confirmFocused$delegate) {
        State state2 = (State)$confirmFocused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopDownloadsScreen$lambda$20(MutableState<Boolean> $confirmFocused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final SpeedSnapshot DesktopDownloadsScreen$lambda$24(MutableState<SpeedSnapshot> $speed$delegate) {
        State state2 = (State)$speed$delegate;
        return (SpeedSnapshot)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopDownloadsScreen$lambda$25(MutableState<SpeedSnapshot> $speed$delegate, SpeedSnapshot speedSnapshot) {
        void var1_1;
        MutableState<SpeedSnapshot> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final void DesktopDownloadsScreen$requestDelete(MutableState<DeleteRequest> deleteRequest$delegate, DownloadRow row) {
        MutableState<DeleteRequest> mutableState = deleteRequest$delegate;
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$13(mutableState, switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{DownloadRow.Anime.class, DownloadRow.Episode.class, DownloadRow.Section.class}, (Object)row, 0)) {
            case 0 -> {
                Object $this$map$iv;
                deleteRequest$delegate = ((DownloadRow.Anime)row).getEpisodes();
                MutableState<DeleteRequest> var4_2 = mutableState;
                Object var2_3 = $this$map$iv;
                Object destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, (int)10));
                var2_3 = var2_3.iterator();
                while (var2_3.hasNext()) {
                    void var3_4;
                    Object item$iv$iv = var2_3.next();
                    item$iv$iv = (DownloadedEpisode)item$iv$iv;
                    MutableState<DeleteRequest> var5_5 = destination$iv$iv;
                    var5_5.add((DeleteRequest)((Object)var3_4.getId()));
                }
                mutableState = var4_2;
                Object var0 = ((DownloadRow.Anime)row).getName();
                row = (List)var0;
                yield new DeleteRequest((List)row, (String)var0, false, 4);
            }
            case 1 -> {
                void var1_1;
                yield new DeleteRequest(CollectionsKt.listOf((Object)((DownloadRow.Episode)row).getDownload().getId()), ((DownloadRow.Episode)row).getDownload().getAnimeName() + " \u00b7 Episodio " + ((DownloadRow.Episode)var1_1).getDownload().getEpisodeNumber(), false, 4);
            }
            case -1, 2 -> null;
            default -> throw new NoWhenBranchMatchedException();
        });
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopDownloadsScreen$act(Function1<? super DownloadedEpisode, Unit> $onPlayEpisode, DownloadsViewModel $viewModel, DownloadedEpisode download2) {
        switch (WhenMappings.$EnumSwitchMapping$0[DownloadActions.primary(download2.getDownloadStatus()).ordinal()]) {
            case 1: {
                Function1<? super DownloadedEpisode, Unit> function1;
                Function1<? super DownloadedEpisode, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke((Object)download2);
                    return Unit.INSTANCE;
                }
                return null;
            }
            case 2: {
                $viewModel.onPauseDownload(download2.getId());
                return Unit.INSTANCE;
            }
            case 3: 
            case 4: {
                void var2_2;
                void var1_1;
                var1_1.onResumeDownload(var2_2.getId());
                return Unit.INSTANCE;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopDownloadsScreen$toggle(DownloadsViewModel $viewModel, DownloadedEpisode download2) {
        RowAction rowAction = DownloadActions.toggleTarget(download2.getDownloadStatus());
        switch (rowAction == null ? -1 : WhenMappings.$EnumSwitchMapping$0[rowAction.ordinal()]) {
            case 2: {
                $viewModel.onPauseDownload(download2.getId());
                return;
            }
            case 3: {
                void var1_1;
                DownloadsViewModel downloadsViewModel;
                downloadsViewModel.onResumeDownload(var1_1.getId());
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopDownloadsScreen$requestDeleteAll(State<DownloadsViewModel.DownloadsUiState> state$delegate, MutableState<DeleteRequest> deleteRequest$delegate) {
        if (!((Collection)DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0(state$delegate).getDownloads()).isEmpty()) {
            List list;
            Object object;
            void $this$map$iv;
            MutableState<DeleteRequest> mutableState = deleteRequest$delegate;
            deleteRequest$delegate = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0(state$delegate).getDownloads();
            MutableState<DeleteRequest> mutableState2 = mutableState;
            Iterator iterator = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                void var3_4;
                Object item$iv$iv = iterator.next();
                item$iv$iv = (DownloadedEpisode)item$iv$iv;
                Collection collection = destination$iv$iv;
                collection.add(var3_4.getId());
            }
            object = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0(object).getDownloads().size() + " cap\u00edtulos en total";
            list = list;
            DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$13(mutableState2, new DeleteRequest(list, (String)object, true));
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopDownloadsScreen$requestDeleteWatched(State<DownloadsViewModel.DownloadsUiState> state$delegate, MutableState<DeleteRequest> deleteRequest$delegate) {
        List watchedIds = CollectionsKt.toList((Iterable)DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0(state$delegate).getWatchedDownloadIds());
        if (!((Collection)watchedIds).isEmpty()) {
            State<DownloadsViewModel.DownloadsUiState> state2;
            void var1_1;
            void var2_2;
            void v0 = var2_2;
            DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$13((MutableState<DeleteRequest>)var1_1, new DeleteRequest((List)v0, v0.size() + " cap\u00edtulos ya vistos (" + DownloadsFormat.bytes(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0(state2).getWatchedDownloadsBytes()) + ")", false, 4));
        }
    }

    private static final void DesktopDownloadsScreen$pauseAll(DownloadsViewModel $viewModel, State<DownloadsViewModel.DownloadsUiState> state$delegate) {
        Object object;
        object = DownloadActions.pausable(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)object).getDownloads());
        object = object.iterator();
        while (object.hasNext()) {
            Object e = object.next();
            String p0 = (String)e;
            $viewModel.onPauseDownload((String)e);
        }
    }

    private static final void DesktopDownloadsScreen$resumeAll(DownloadsViewModel $viewModel, State<DownloadsViewModel.DownloadsUiState> state$delegate) {
        Object object;
        object = DownloadActions.resumable(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)object).getDownloads());
        object = object.iterator();
        while (object.hasNext()) {
            Object e = object.next();
            String p0 = (String)e;
            $viewModel.onResumeDownload((String)e);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopDownloadsScreen$handle(int safeIndex, DownloadsViewModel $viewModel, Function0<Unit> $onNavigateBack, State<? extends List<? extends DownloadRow>> rows$delegate, MutableState<DownloadsCursor> cursor$delegate, State<DownloadsViewModel.DownloadsUiState> state$delegate, State<DownloadsSummary> summary$delegate, MutableState<DownloadsViewModel.DownloadFilter> filterCursor$delegate, MutableState<Set<Integer>> toggled$delegate, Function1<? super DownloadedEpisode, Unit> $onPlayEpisode, MutableState<DeleteRequest> deleteRequest$delegate, DownloadsCommand command) {
        DownloadRow row = (DownloadRow)CollectionsKt.getOrNull(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7(rows$delegate), (int)safeIndex);
        block0 : switch (WhenMappings.$EnumSwitchMapping$1[command.ordinal()]) {
            case 1: 
            case 2: {
                DownloadsCursor downloadsCursor;
                MutableState<DownloadsCursor> mutableState = cursor$delegate;
                if (DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9(mutableState).getZone() == DownloadsZone.Filters) {
                    downloadsCursor = command == DownloadsCommand.Down && !((Collection)DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7(rows$delegate)).isEmpty() ? new DownloadsCursor(DownloadsZone.List, DownloadRows.clamp(0, DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7(rows$delegate))) : DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9(cursor$delegate);
                } else if (command == DownloadsCommand.Up) {
                    Integer n = DownloadRows.step(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7(rows$delegate), safeIndex, -1);
                    if (n != null) {
                        it = ((Number)n).intValue();
                        $viewModel = mutableState;
                        downloadsCursor = new DownloadsCursor(DownloadsZone.List, it);
                        mutableState = $viewModel;
                    } else {
                        downloadsCursor = new DownloadsCursor(DownloadsZone.Filters, 0);
                    }
                } else {
                    Integer n = DownloadRows.step(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7(rows$delegate), it, 1);
                    if (n != null) {
                        it = ((Number)n).intValue();
                        $viewModel = mutableState;
                        downloadsCursor = new DownloadsCursor(DownloadsZone.List, it);
                        mutableState = $viewModel;
                    } else {
                        downloadsCursor = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9(cursor$delegate);
                    }
                }
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$10(mutableState, downloadsCursor);
                return;
            }
            case 3: 
            case 4: {
                if (DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9(cursor$delegate).getZone() == DownloadsZone.Filters) {
                    void var1_4;
                    List<DownloadsViewModel.DownloadFilter> options = DownloadFilterCycle.visible(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0(state$delegate).getSelectedFilter(), DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$2(summary$delegate));
                    int at = RangesKt.coerceAtLeast((int)options.indexOf((Object)DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$15(filterCursor$delegate)), (int)0);
                    DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$16(filterCursor$delegate, options.get(RangesKt.coerceIn((int)(var1_4 + (command == DownloadsCommand.Right ? 1 : -1)), (int)0, (int)CollectionsKt.getLastIndex(options))));
                    return;
                }
                if (!(row instanceof DownloadRow.Anime) || ((DownloadRow.Anime)row).getCollapsed() != (command == DownloadsCommand.Right)) break;
                MutableState<Set<Integer>> mutableState = toggled$delegate;
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$5(mutableState, DesktopDownloadsScreenKt.toggle(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$4(mutableState), ((DownloadRow.Anime)row).getAnimeId()));
                return;
            }
            case 5: {
                DownloadedEpisode downloadedEpisode;
                if (DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9(cursor$delegate).getZone() == DownloadsZone.Filters) {
                    void var3_6;
                    if (DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$15(filterCursor$delegate) != DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0(state$delegate).getSelectedFilter()) {
                        ((DownloadsViewModel)((Object)downloadedEpisode)).selectFilter(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$15(filterCursor$delegate));
                        return;
                    }
                    DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$10(cursor$delegate, new DownloadsCursor(DownloadsZone.List, DownloadRows.clamp(0, DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7((State<? extends List<? extends DownloadRow>>)var3_6))));
                    return;
                }
                if (row instanceof DownloadRow.Anime) {
                    MutableState<Set<Integer>> mutableState = toggled$delegate;
                    DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$5(mutableState, DesktopDownloadsScreenKt.toggle(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$4(mutableState), ((DownloadRow.Anime)row).getAnimeId()));
                    return;
                }
                if (!(row instanceof DownloadRow.Episode)) break;
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$act($onPlayEpisode, (DownloadsViewModel)((Object)downloadedEpisode), ((DownloadRow.Episode)row).getDownload());
                return;
            }
            case 6: {
                DownloadedEpisode downloadedEpisode;
                DownloadRow.Episode episode = row instanceof DownloadRow.Episode ? (DownloadRow.Episode)row : null;
                if (episode != null) {
                    void var0_2;
                    DownloadRow.Episode it = episode;
                    void v7 = downloadedEpisode;
                    downloadedEpisode = var0_2.getDownload();
                    var0_2 = v7;
                    RowAction rowAction = DownloadActions.toggleTarget(downloadedEpisode.getDownloadStatus());
                    switch (rowAction == null ? -1 : WhenMappings.$EnumSwitchMapping$0[rowAction.ordinal()]) {
                        case 2: {
                            var0_2.onPauseDownload(downloadedEpisode.getId());
                            break block0;
                        }
                        case 3: {
                            var0_2.onResumeDownload(downloadedEpisode.getId());
                        }
                    }
                    return;
                }
                return;
            }
            case 7: {
                if (DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9(cursor$delegate).getZone() != DownloadsZone.List) break;
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$requestDelete(deleteRequest$delegate, row);
                return;
            }
            case 8: {
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$requestDeleteWatched(state$delegate, deleteRequest$delegate);
                return;
            }
            case 9: {
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$requestDeleteAll(state$delegate, deleteRequest$delegate);
                return;
            }
            case 10: {
                DownloadedEpisode downloadedEpisode;
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$pauseAll((DownloadsViewModel)((Object)downloadedEpisode), state$delegate);
                return;
            }
            case 11: {
                DownloadedEpisode downloadedEpisode;
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$resumeAll((DownloadsViewModel)((Object)downloadedEpisode), state$delegate);
                return;
            }
            case 12: {
                DownloadedEpisode downloadedEpisode;
                ((DownloadsViewModel)((Object)downloadedEpisode)).selectFilter(DownloadFilterCycle.next(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0(state$delegate).getSelectedFilter(), 1));
                return;
            }
            case 13: {
                DownloadedEpisode downloadedEpisode;
                ((DownloadsViewModel)((Object)downloadedEpisode)).selectFilter(DownloadFilterCycle.next(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0(state$delegate).getSelectedFilter(), -1));
                return;
            }
            case 14: {
                void var2_5;
                var2_5.invoke();
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private static final DownloadsSummary DesktopDownloadsScreen$lambda$1$0(State $state$delegate) {
        State state2;
        return DownloadsSummary.Companion.from(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)state2).getDownloads());
    }

    /*
     * WARNING - void declaration
     */
    private static final List DesktopDownloadsScreen$lambda$6$0(State $state$delegate, MutableState $toggled$delegate) {
        void var1_1;
        State state2;
        return DownloadRows.flatten(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)$state$delegate).getGroups(), DownloadRows.collapsed(DownloadRows.defaultCollapsed(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)state2).getGroups()), DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$4((MutableState<Set<Integer>>)var1_1)));
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-158268972, startOffset=8889, endOffset=9279)
    private static final Unit DesktopDownloadsScreen$lambda$34$0(Function0 $onNavigateBack, State $state$delegate, DownloadsViewModel $viewModel, State $summary$delegate, MutableState $speed$delegate, MutableState $deleteRequest$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var1_1;
            Object object;
            Function0 function0;
            KFunction kFunction;
            Object object2;
            KFunction kFunction2;
            Object object3;
            KFunction kFunction3;
            Object object4;
            KFunction kFunction4;
            Function0 $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-158268972, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreen.<anonymous>.<anonymous> (DesktopDownloadsScreen.kt:168)");
            }
            DownloadsSummary downloadsSummary = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$2((State<DownloadsSummary>)$summary$delegate);
            Object object5 = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$24((MutableState<SpeedSnapshot>)$speed$delegate);
            Function0 function02 = $onNavigateBack;
            $onNavigateBack = $composer;
            boolean invalid$iv2 = $composer.changed((Object)$state$delegate) | $composer.changedInstance((Object)$viewModel);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                Function0 function03 = function02;
                it$iv = object5;
                DownloadsSummary invalid$iv2 = downloadsSummary;
                kFunction4 = (KFunction)new Function0<Unit>($viewModel, (State<DownloadsViewModel.DownloadsUiState>)$state$delegate){
                    private /* synthetic */ DownloadsViewModel $viewModel;
                    private /* synthetic */ State<DownloadsViewModel.DownloadsUiState> $state$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$viewModel = var1_1;
                        this.$state$delegate = var2_2;
                        super(0, Intrinsics.Kotlin.class, "pauseAll", "DesktopDownloadsScreen$pauseAll(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;Landroidx/compose/runtime/State;)V", 0);
                    }

                    private void invoke() {
                        DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$pauseAll(this.$viewModel, this.$state$delegate);
                    }
                };
                downloadsSummary = invalid$iv2;
                object5 = it$iv;
                function02 = function03;
                KFunction value$iv = kFunction4;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv;
            }
            $this$cache$iv = (KFunction)object4;
            Function0 function04 = $this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv32 = $composer.changed((Object)$state$delegate) | $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv32 || it$iv == Composer.Companion.getEmpty()) {
                kFunction4 = function04;
                Function0 function05 = function02;
                it$iv = object5;
                DownloadsSummary invalid$iv32 = downloadsSummary;
                kFunction3 = (KFunction)new Function0<Unit>((DownloadsViewModel)kFunction3, (State<DownloadsViewModel.DownloadsUiState>)$state$delegate){
                    private /* synthetic */ DownloadsViewModel $viewModel;
                    private /* synthetic */ State<DownloadsViewModel.DownloadsUiState> $state$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$viewModel = var1_1;
                        this.$state$delegate = var2_2;
                        super(0, Intrinsics.Kotlin.class, "resumeAll", "DesktopDownloadsScreen$resumeAll(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;Landroidx/compose/runtime/State;)V", 0);
                    }

                    private void invoke() {
                        DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$resumeAll(this.$viewModel, this.$state$delegate);
                    }
                };
                downloadsSummary = invalid$iv32;
                object5 = it$iv;
                function02 = function05;
                function04 = kFunction4;
                KFunction value$iv = kFunction3;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            $this$cache$iv = (KFunction)object3;
            Function0 function06 = $this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv42 = $composer.changed((Object)$state$delegate);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv42 || it$iv == Composer.Companion.getEmpty()) {
                kFunction3 = function06;
                kFunction4 = function04;
                Function0 function07 = function02;
                it$iv = object5;
                DownloadsSummary invalid$iv42 = downloadsSummary;
                kFunction2 = (KFunction)new Function0<Unit>((State<DownloadsViewModel.DownloadsUiState>)$state$delegate, (MutableState<DeleteRequest>)$deleteRequest$delegate){
                    private /* synthetic */ State<DownloadsViewModel.DownloadsUiState> $state$delegate;
                    private /* synthetic */ MutableState<DeleteRequest> $deleteRequest$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$state$delegate = var1_1;
                        this.$deleteRequest$delegate = var2_2;
                        super(0, Intrinsics.Kotlin.class, "requestDeleteAll", "DesktopDownloadsScreen$requestDeleteAll(Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;)V", 0);
                    }

                    private void invoke() {
                        DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$requestDeleteAll(this.$state$delegate, this.$deleteRequest$delegate);
                    }
                };
                downloadsSummary = invalid$iv42;
                object5 = it$iv;
                function02 = function07;
                function04 = kFunction4;
                function06 = kFunction3;
                KFunction value$iv = kFunction2;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            $this$cache$iv = (KFunction)object2;
            Function0 function08 = $this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv52 = $composer.changed((Object)$state$delegate);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv52 || it$iv == Composer.Companion.getEmpty()) {
                void var3_11;
                kFunction2 = function08;
                kFunction3 = function06;
                kFunction4 = function04;
                Function0 function09 = function02;
                it$iv = object5;
                DownloadsSummary invalid$iv52 = downloadsSummary;
                kFunction = (KFunction)new Function0<Unit>((State<DownloadsViewModel.DownloadsUiState>)$state$delegate, (MutableState<DeleteRequest>)$deleteRequest$delegate){
                    private /* synthetic */ State<DownloadsViewModel.DownloadsUiState> $state$delegate;
                    private /* synthetic */ MutableState<DeleteRequest> $deleteRequest$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$state$delegate = var1_1;
                        this.$deleteRequest$delegate = var2_2;
                        super(0, Intrinsics.Kotlin.class, "requestDeleteWatched", "DesktopDownloadsScreen$requestDeleteWatched(Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;)V", 0);
                    }

                    private void invoke() {
                        DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$requestDeleteWatched(this.$state$delegate, this.$deleteRequest$delegate);
                    }
                };
                downloadsSummary = invalid$iv52;
                object5 = it$iv;
                function02 = function09;
                function04 = kFunction4;
                function06 = kFunction3;
                function08 = kFunction2;
                KFunction value$iv = kFunction;
                function0.updateRememberedValue((Object)value$iv);
                object = var3_11;
            } else {
                object = it$iv;
            }
            function0 = (KFunction)object;
            function0 = function0;
            kFunction3 = function08;
            Function0 function010 = function06;
            Function0 function011 = function04;
            kFunction = function02;
            DownloadsHeroKt.DownloadsHero(downloadsSummary, (SpeedSnapshot)object5, new HeroActions((Function0<Unit>)kFunction, (Function0<Unit>)function011, (Function0<Unit>)function010, (Function0<Unit>)kFunction3, (Function0<Unit>)function0), DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)$state$delegate).getAvailableFreeBytes(), DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)var1_1).getWatchedDownloadIds().size(), null, $composer, DownloadsSummary.$stable | SpeedSnapshot.$stable << 3, 32);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1279021574, startOffset=9411, endOffset=9833)
    private static final Unit DesktopDownloadsScreen$lambda$34$1$0$0(Function0 $onNavigateBack, State $state$delegate, DownloadsViewModel $viewModel, State $summary$delegate, MutableState $speed$delegate, MutableState $deleteRequest$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var1_1;
            Object object;
            Function0 function0;
            KFunction kFunction;
            Object object2;
            KFunction kFunction2;
            Object object3;
            KFunction kFunction3;
            Object object4;
            Function0 function02;
            Function0 $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1279021574, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopDownloadsScreen.kt:179)");
            }
            DownloadsSummary downloadsSummary = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$2((State<DownloadsSummary>)$summary$delegate);
            Object object5 = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$24((MutableState<SpeedSnapshot>)$speed$delegate);
            Function0 function03 = $onNavigateBack;
            $onNavigateBack = $composer;
            boolean invalid$iv2 = $composer.changed((Object)$state$delegate) | $composer.changedInstance((Object)$viewModel);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                function02 = function03;
                it$iv = object5;
                DownloadsSummary invalid$iv2 = downloadsSummary;
                KFunction kFunction4 = (KFunction)new Function0<Unit>($viewModel, (State<DownloadsViewModel.DownloadsUiState>)$state$delegate){
                    private /* synthetic */ DownloadsViewModel $viewModel;
                    private /* synthetic */ State<DownloadsViewModel.DownloadsUiState> $state$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$viewModel = var1_1;
                        this.$state$delegate = var2_2;
                        super(0, Intrinsics.Kotlin.class, "pauseAll", "DesktopDownloadsScreen$pauseAll(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;Landroidx/compose/runtime/State;)V", 0);
                    }

                    private void invoke() {
                        DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$pauseAll(this.$viewModel, this.$state$delegate);
                    }
                };
                downloadsSummary = invalid$iv2;
                object5 = it$iv;
                function03 = function02;
                KFunction value$iv = kFunction4;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv;
            }
            $this$cache$iv = (KFunction)object4;
            Function0 function04 = $this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv32 = $composer.changed((Object)$state$delegate) | $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv32 || it$iv == Composer.Companion.getEmpty()) {
                Function0 function05 = function04;
                function02 = function03;
                it$iv = object5;
                DownloadsSummary invalid$iv32 = downloadsSummary;
                kFunction3 = (KFunction)new Function0<Unit>((DownloadsViewModel)kFunction3, (State<DownloadsViewModel.DownloadsUiState>)$state$delegate){
                    private /* synthetic */ DownloadsViewModel $viewModel;
                    private /* synthetic */ State<DownloadsViewModel.DownloadsUiState> $state$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$viewModel = var1_1;
                        this.$state$delegate = var2_2;
                        super(0, Intrinsics.Kotlin.class, "resumeAll", "DesktopDownloadsScreen$resumeAll(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;Landroidx/compose/runtime/State;)V", 0);
                    }

                    private void invoke() {
                        DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$resumeAll(this.$viewModel, this.$state$delegate);
                    }
                };
                downloadsSummary = invalid$iv32;
                object5 = it$iv;
                function03 = function02;
                function04 = function05;
                KFunction value$iv = kFunction3;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            $this$cache$iv = (KFunction)object3;
            Function0 function06 = $this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv42 = $composer.changed((Object)$state$delegate);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv42 || it$iv == Composer.Companion.getEmpty()) {
                kFunction3 = function06;
                Function0 function07 = function04;
                function02 = function03;
                it$iv = object5;
                DownloadsSummary invalid$iv42 = downloadsSummary;
                kFunction2 = (KFunction)new Function0<Unit>((State<DownloadsViewModel.DownloadsUiState>)$state$delegate, (MutableState<DeleteRequest>)$deleteRequest$delegate){
                    private /* synthetic */ State<DownloadsViewModel.DownloadsUiState> $state$delegate;
                    private /* synthetic */ MutableState<DeleteRequest> $deleteRequest$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$state$delegate = var1_1;
                        this.$deleteRequest$delegate = var2_2;
                        super(0, Intrinsics.Kotlin.class, "requestDeleteAll", "DesktopDownloadsScreen$requestDeleteAll(Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;)V", 0);
                    }

                    private void invoke() {
                        DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$requestDeleteAll(this.$state$delegate, this.$deleteRequest$delegate);
                    }
                };
                downloadsSummary = invalid$iv42;
                object5 = it$iv;
                function03 = function02;
                function04 = function07;
                function06 = kFunction3;
                KFunction value$iv = kFunction2;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            $this$cache$iv = (KFunction)object2;
            Function0 function08 = $this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv52 = $composer.changed((Object)$state$delegate);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv52 || it$iv == Composer.Companion.getEmpty()) {
                void var3_11;
                kFunction2 = function08;
                kFunction3 = function06;
                Function0 function09 = function04;
                function02 = function03;
                it$iv = object5;
                DownloadsSummary invalid$iv52 = downloadsSummary;
                kFunction = (KFunction)new Function0<Unit>((State<DownloadsViewModel.DownloadsUiState>)$state$delegate, (MutableState<DeleteRequest>)$deleteRequest$delegate){
                    private /* synthetic */ State<DownloadsViewModel.DownloadsUiState> $state$delegate;
                    private /* synthetic */ MutableState<DeleteRequest> $deleteRequest$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$state$delegate = var1_1;
                        this.$deleteRequest$delegate = var2_2;
                        super(0, Intrinsics.Kotlin.class, "requestDeleteWatched", "DesktopDownloadsScreen$requestDeleteWatched(Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;)V", 0);
                    }

                    private void invoke() {
                        DesktopDownloadsScreenKt.access$DesktopDownloadsScreen$requestDeleteWatched(this.$state$delegate, this.$deleteRequest$delegate);
                    }
                };
                downloadsSummary = invalid$iv52;
                object5 = it$iv;
                function03 = function02;
                function04 = function09;
                function06 = kFunction3;
                function08 = kFunction2;
                KFunction value$iv = kFunction;
                function0.updateRememberedValue((Object)value$iv);
                object = var3_11;
            } else {
                object = it$iv;
            }
            function0 = (KFunction)object;
            function0 = function0;
            kFunction3 = function08;
            Function0 function010 = function06;
            Function0 function011 = function04;
            kFunction = function03;
            DownloadsHeroKt.DownloadsHero(downloadsSummary, (SpeedSnapshot)object5, new HeroActions((Function0<Unit>)kFunction, (Function0<Unit>)function011, (Function0<Unit>)function010, (Function0<Unit>)kFunction3, (Function0<Unit>)function0), DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)$state$delegate).getAvailableFreeBytes(), DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)var1_1).getWatchedDownloadIds().size(), null, $composer, DownloadsSummary.$stable | SpeedSnapshot.$stable << 3, 32);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=414767855, startOffset=9872, endOffset=10240)
    private static final Unit DesktopDownloadsScreen$lambda$34$1$0$1(DownloadsViewModel $viewModel, State $state$delegate, MutableState $filterCursor$delegate, State $summary$delegate, MutableState $cursor$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            DownloadsViewModel downloadsViewModel;
            DownloadsViewModel downloadsViewModel2;
            void var2_3;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)414767855, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopDownloadsScreen.kt:188)");
            }
            DownloadsViewModel.DownloadFilter downloadFilter = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)$state$delegate).getSelectedFilter();
            Object object = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$15((MutableState<DownloadsViewModel.DownloadFilter>)$filterCursor$delegate);
            DownloadsSummary downloadsSummary = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$2((State<DownloadsSummary>)$summary$delegate);
            boolean bl = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9((MutableState<DownloadsCursor>)$cursor$delegate).getZone() == DownloadsZone.Filters;
            $state$delegate = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)$viewModel);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (var2_3 != false || it$iv == Composer.Companion.getEmpty()) {
                DownloadsViewModel value$iv;
                void var1_1;
                boolean bl2 = bl;
                DownloadsSummary downloadsSummary2 = downloadsSummary;
                it$iv = object;
                DownloadsViewModel.DownloadFilter downloadFilter2 = downloadFilter;
                $viewModel = (KFunction)new Function1<DownloadsViewModel.DownloadFilter, Unit>($viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(DownloadsViewModel.DownloadFilter p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)((Object)p0), (String)"p0");
                        ((DownloadsViewModel)((Object)((CallableReference)this).receiver)).selectFilter((DownloadsViewModel.DownloadFilter)var1_1);
                    }
                };
                downloadFilter = downloadFilter2;
                object = it$iv;
                downloadsSummary = downloadsSummary2;
                bl = bl2;
                var1_1.updateRememberedValue((Object)value$iv);
                downloadsViewModel = downloadsViewModel2;
            } else {
                void var3_5;
                downloadsViewModel = var3_5;
            }
            downloadsViewModel2 = (KFunction)downloadsViewModel;
            DownloadsFilterBarKt.DownloadsFilterBar(downloadFilter, object, downloadsSummary, bl, (Function1<? super DownloadsViewModel.DownloadFilter, Unit>)((Function1)downloadsViewModel2), null, $composer, 0, 32);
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
    private static final Object DesktopDownloadsScreen$lambda$34$1$0$2(State $rows$delegate, int it) {
        void var1_1;
        return DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7((State<? extends List<? extends DownloadRow>>)$rows$delegate).get((int)var1_1).getKey();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopDownloadsScreen$lambda$34$1$0$3$0$0(int $index, DownloadRow $row, MutableState $cursor$delegate, MutableState $toggled$delegate) {
        void var1_1;
        void var3_3;
        int n;
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$10((MutableState<DownloadsCursor>)$cursor$delegate, new DownloadsCursor(DownloadsZone.List, n));
        void v0 = var3_3;
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$5((MutableState<Set<Integer>>)v0, DesktopDownloadsScreenKt.toggle(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$4((MutableState<Set<Integer>>)v0), ((DownloadRow.Anime)var1_1).getAnimeId()));
        return Unit.INSTANCE;
    }

    private static final Unit DesktopDownloadsScreen$lambda$34$1$0$3$1$0(DownloadRow $row, MutableState $deleteRequest$delegate) {
        DownloadRow downloadRow;
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$requestDelete((MutableState<DeleteRequest>)$deleteRequest$delegate, downloadRow);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopDownloadsScreen$lambda$34$1$0$3$2$0(int $index, DownloadRow $row, MutableState $cursor$delegate, Function1 $onPlayEpisode, DownloadsViewModel $viewModel) {
        void var1_1;
        void var3_3;
        int n;
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$10((MutableState<DownloadsCursor>)$cursor$delegate, new DownloadsCursor(DownloadsZone.List, n));
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$act((Function1<? super DownloadedEpisode, Unit>)var3_3, $viewModel, ((DownloadRow.Episode)var1_1).getDownload());
        return Unit.INSTANCE;
    }

    private static final Unit DesktopDownloadsScreen$lambda$34$1$0$3$3$0(DownloadRow $row, MutableState $deleteRequest$delegate) {
        DownloadRow downloadRow;
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$requestDelete((MutableState<DeleteRequest>)$deleteRequest$delegate, downloadRow);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1664416157, startOffset=10298, endOffset=11714)
    private static final Unit DesktopDownloadsScreen$lambda$34$1$0$3(int $safeIndex, Function1 $onPlayEpisode, DownloadsViewModel $viewModel, MutableState $cursor$delegate, State $rows$delegate, MutableState $toggled$delegate, MutableState $deleteRequest$delegate, State $state$delegate, MutableState $speed$delegate, LazyItemScope $this$items, int index, Composer $composer, int $changed) {
        int $dirty22;
        Intrinsics.checkNotNullParameter((Object)$this$items, (String)"$this$items");
        void $dirty22 = $changed;
        if (($changed & 0x30) == 0) {
            $dirty22 = $dirty22 | ($composer.changed((int)index) ? 32 : 16);
        }
        if ($composer.shouldExecute(($dirty22 & 0x91) != 144, $dirty22 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1664416157, (int)$dirty22, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopDownloadsScreen.kt:197)");
            }
            int focused22 = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9((MutableState<DownloadsCursor>)$cursor$delegate).getZone() == DownloadsZone.List && index == $safeIndex ? 1 : 0;
            DownloadRow row = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7((State<? extends List<? extends DownloadRow>>)$rows$delegate).get((int)index);
            switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{DownloadRow.Section.class, DownloadRow.Anime.class, DownloadRow.Episode.class}, (Object)row, 0)) {
                case 0: {
                    $composer.startReplaceGroup(1776099268);
                    DownloadRowViewsKt.SectionHeaderView(((DownloadRow.Section)row).getTitle(), ((DownloadRow.Section)row).getCount(), (Composer)$composer, 0);
                    $composer.endReplaceGroup();
                    break;
                }
                case 1: {
                    Object object;
                    DownloadedEpisode value$iv2;
                    Object object2;
                    Function0 value$iv;
                    void $this$cache$iv;
                    $composer.startReplaceGroup(1776102459);
                    DownloadRow.Anime anime = (DownloadRow.Anime)row;
                    boolean bl = focused22;
                    $state$delegate = $composer;
                    boolean invalid$iv = ($dirty22 & 0x70) == 32 | $composer.changedInstance((Object)row);
                    Object it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        boolean $dirty22 = bl;
                        $speed$delegate = anime;
                        $toggled$delegate = () -> DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$34$1$0$3$0$0((int)index, row, $cursor$delegate, $toggled$delegate);
                        anime = $speed$delegate;
                        bl = $dirty22;
                        value$iv = $toggled$delegate;
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        object2 = value$iv;
                    } else {
                        object2 = it$iv;
                    }
                    Function0 function0 = value$iv = (Function0)object2;
                    $this$cache$iv = $composer;
                    invalid$iv = $composer.changedInstance((Object)row);
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = function0;
                        boolean $dirty22 = bl;
                        $speed$delegate = anime;
                        Function0 function02 = () -> DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$34$1$0$3$1$0(row, $deleteRequest$delegate);
                        anime = $speed$delegate;
                        bl = $dirty22;
                        function0 = value$iv;
                        value$iv2 = function02;
                        $this$cache$iv.updateRememberedValue((Object)value$iv2);
                        object = value$iv2;
                    } else {
                        object = it$iv;
                    }
                    value$iv2 = (Function0)object;
                    DownloadRowViewsKt.AnimeRowView(anime, bl, (Function0<Unit>)function0, (Function0<Unit>)value$iv2, null, (Composer)$composer, DownloadRow.Anime.$stable, 16);
                    $composer.endReplaceGroup();
                    break;
                }
                case 2: {
                    Object object;
                    Function0 function0;
                    Object object3;
                    Function0 value$iv;
                    Function0 function02;
                    double d;
                    Function0 $this$cache$iv;
                    void var7_9;
                    $composer.startReplaceGroup(-774930920);
                    DownloadedEpisode value$iv2 = ((DownloadRow.Episode)row).getDownload();
                    boolean bl2 = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)var7_9).getWatchedDownloadIds().contains(((DownloadRow.Episode)row).getDownload().getId());
                    boolean bl = ((DownloadRow.Episode)row).getShowAnime();
                    double d2 = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$24((MutableState<SpeedSnapshot>)$speed$delegate).of(((DownloadRow.Episode)row).getDownload().getId());
                    Object object4 = value$iv2;
                    boolean bl4 = focused22;
                    bl4 = bl;
                    double d3 = d2;
                    void focused22 = $composer;
                    boolean invalid$iv = ($dirty22 & 0x70) == 32 | $composer.changed((Object)$onPlayEpisode) | $composer.changedInstance((Object)$viewModel) | $composer.changedInstance((Object)row);
                    Object it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        void var3_4;
                        d = d3;
                        invalid$iv = bl4;
                        boolean bl5 = bl3;
                        it$iv = object4;
                        $onPlayEpisode = () -> DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$34$1$0$3$2$0((int)index, row, (MutableState)var3_4, $onPlayEpisode, (DownloadsViewModel)function02);
                        object4 = it$iv;
                        boolean bl4 = bl5;
                        bl4 = invalid$iv;
                        d3 = d;
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        object3 = value$iv;
                    } else {
                        object3 = it$iv;
                    }
                    Function0 function03 = $this$cache$iv = (Function0)object3;
                    $this$cache$iv = $composer;
                    invalid$iv = $composer.changedInstance((Object)row);
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        void var1_2;
                        value$iv = function03;
                        d = d3;
                        boolean bl6 = bl4;
                        boolean bl7 = bl3;
                        it$iv = object4;
                        function02 = () -> DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$34$1$0$3$3$0(row, $deleteRequest$delegate);
                        object4 = it$iv;
                        boolean bl4 = bl7;
                        bl4 = bl6;
                        d3 = d;
                        function03 = value$iv;
                        value$iv = function02;
                        function0.updateRememberedValue((Object)value$iv);
                        object = var1_2;
                    } else {
                        object = it$iv;
                    }
                    function0 = (Function0)object;
                    DownloadRowViewsKt.EpisodeRowView((DownloadedEpisode)object4, bl3, bl4, d3, (Function0<Unit>)function03, (Function0<Unit>)function0, bl2, null, (Composer)$composer, DownloadedEpisode.$stable, 128);
                    $composer.endReplaceGroup();
                    break;
                }
                default: {
                    $composer.startReplaceGroup(1776097914);
                    $composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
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
    private static final Unit DesktopDownloadsScreen$lambda$34$1$0(Function0 $onNavigateBack, State $state$delegate, DownloadsViewModel $viewModel, State $summary$delegate, MutableState $speed$delegate, MutableState $deleteRequest$delegate, MutableState $filterCursor$delegate, MutableState $cursor$delegate, State $rows$delegate, int $safeIndex, Function1 $onPlayEpisode, MutableState $toggled$delegate, LazyListScope $this$LazyColumn) {
        void var1_1;
        void var2_2;
        void var3_3;
        Function0 function0;
        Intrinsics.checkNotNullParameter((Object)$this$LazyColumn, (String)"$this$LazyColumn");
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"hero", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)1279021574, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$34$1$0$0(function0, $state$delegate, $viewModel, $summary$delegate, $speed$delegate, $deleteRequest$delegate, arg_0, arg_1, arg_2))), (int)2, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"filters", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)414767855, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$34$1$0$1($viewModel, $state$delegate, $filterCursor$delegate, (State)var3_3, $cursor$delegate, arg_0, arg_1, arg_2))), (int)2, null);
        LazyListScope.items$default((LazyListScope)$this$LazyColumn, (int)DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7((State<? extends List<? extends DownloadRow>>)$rows$delegate).size(), arg_0 -> DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$34$1$0$2($rows$delegate, arg_0), null, (Function4)((Function4)ComposableLambdaKt.composableLambdaInstance((int)1664416157, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$34$1$0$3($safeIndex, $onPlayEpisode, (DownloadsViewModel)var2_2, $cursor$delegate, $rows$delegate, $toggled$delegate, $deleteRequest$delegate, (State)var1_1, $speed$delegate, arg_0, arg_1, arg_2, arg_3))), (int)4, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"bottom-space", null, ComposableSingletons$DesktopDownloadsScreenKt.INSTANCE.getLambda$-2000672818$KawaiiAnimesKMP_composeApp(), (int)2, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopDownloadsScreen$lambda$34$2$0(DownloadsViewModel $viewModel, MutableState $deleteRequest$delegate) {
        void var1_1;
        Object object = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$12((MutableState<DeleteRequest>)$deleteRequest$delegate);
        if (object != null && (object = ((DeleteRequest)object).getIds()) != null) {
            Object object2 = (Iterable)object;
            object2 = object2.iterator();
            while (object2.hasNext()) {
                Object e = object2.next();
                String p0 = (String)e;
                $viewModel.onDeleteDownload((String)e);
            }
        }
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$13((MutableState<DeleteRequest>)var1_1, null);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopDownloadsScreen$lambda$34$3$0(MutableState $deleteRequest$delegate) {
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$13((MutableState<DeleteRequest>)$deleteRequest$delegate, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopDownloadsScreen$lambda$35(Function0 $onNavigateBack, Function1 $onPlayEpisode, DownloadsViewModel $viewModel, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopDownloadsScreenKt.DesktopDownloadsScreen((Function0<Unit>)$onNavigateBack, (Function1<? super DownloadedEpisode, Unit>)var1_1, (DownloadsViewModel)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ float access$getBOTTOM_SPACE$p() {
        return BOTTOM_SPACE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopDownloadsScreen$lambda$16(MutableState $filterCursor$delegate, DownloadsViewModel.DownloadFilter downloadFilter) {
        void var1_1;
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$16((MutableState<DownloadsViewModel.DownloadFilter>)$filterCursor$delegate, (DownloadsViewModel.DownloadFilter)var1_1);
    }

    public static final /* synthetic */ DownloadsViewModel.DownloadsUiState access$DesktopDownloadsScreen$lambda$0(State $state$delegate) {
        return DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)$state$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopDownloadsScreen$lambda$20(MutableState $confirmFocused$delegate, boolean bl) {
        void var1_1;
        MutableState mutableState = $confirmFocused$delegate;
        Boolean bl2 = (boolean)var1_1;
        mutableState.setValue((Object)bl2);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopDownloadsScreen$lambda$25(MutableState $speed$delegate, SpeedSnapshot speedSnapshot) {
        void var1_1;
        MutableState mutableState = $speed$delegate;
        mutableState.setValue((Object)var1_1);
    }

    public static final /* synthetic */ DownloadsCursor access$DesktopDownloadsScreen$lambda$9(MutableState $cursor$delegate) {
        return DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9((MutableState<DownloadsCursor>)$cursor$delegate);
    }

    public static final /* synthetic */ DeleteRequest access$DesktopDownloadsScreen$lambda$12(MutableState $deleteRequest$delegate) {
        return DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$12((MutableState<DeleteRequest>)$deleteRequest$delegate);
    }

    public static final /* synthetic */ boolean access$DesktopDownloadsScreen$lambda$19(MutableState $confirmFocused$delegate) {
        return DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$19((MutableState<Boolean>)$confirmFocused$delegate);
    }

    public static final /* synthetic */ void access$DesktopDownloadsScreen$lambda$13(MutableState $deleteRequest$delegate, DeleteRequest deleteRequest) {
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$13((MutableState<DeleteRequest>)$deleteRequest$delegate, null);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopDownloadsScreen$handle(int safeIndex, DownloadsViewModel $viewModel, Function0 $onNavigateBack, State rows$delegate, MutableState cursor$delegate, State state$delegate, State summary$delegate, MutableState filterCursor$delegate, MutableState toggled$delegate, Function1 $onPlayEpisode, MutableState deleteRequest$delegate, DownloadsCommand command) {
        void var3_6;
        DownloadsCommand downloadsCommand = command;
        MutableState mutableState = deleteRequest$delegate;
        Function1 function1 = $onPlayEpisode;
        MutableState mutableState2 = toggled$delegate;
        MutableState mutableState3 = filterCursor$delegate;
        State state2 = summary$delegate;
        State state3 = state$delegate;
        MutableState mutableState4 = cursor$delegate;
        int n = safeIndex;
        DownloadRow downloadRow = (DownloadRow)CollectionsKt.getOrNull(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7((State<? extends List<? extends DownloadRow>>)var3_6), (int)n);
        block0 : switch (WhenMappings.$EnumSwitchMapping$1[downloadsCommand.ordinal()]) {
            case 1: 
            case 2: {
                DownloadedEpisode downloadedEpisode;
                DownloadsCursor downloadsCursor;
                Object object = mutableState4;
                if (DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9((MutableState<DownloadsCursor>)object).getZone() == DownloadsZone.Filters) {
                    downloadsCursor = downloadsCommand == DownloadsCommand.Down && !((Collection)DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7((State<? extends List<? extends DownloadRow>>)var3_6)).isEmpty() ? new DownloadsCursor(DownloadsZone.List, DownloadRows.clamp(0, DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7((State<? extends List<? extends DownloadRow>>)var3_6))) : DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9((MutableState<DownloadsCursor>)mutableState4);
                } else if (downloadsCommand == DownloadsCommand.Up) {
                    Integer n2 = DownloadRows.step(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7((State<? extends List<? extends DownloadRow>>)var3_6), n, -1);
                    if (n2 != null) {
                        n = ((Number)n2).intValue();
                        downloadedEpisode = object;
                        downloadsCursor = new DownloadsCursor(DownloadsZone.List, n);
                        object = downloadedEpisode;
                    } else {
                        downloadsCursor = new DownloadsCursor(DownloadsZone.Filters, 0);
                    }
                } else {
                    Integer n3 = DownloadRows.step(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7((State<? extends List<? extends DownloadRow>>)var3_6), n, 1);
                    if (n3 != null) {
                        n = ((Number)n3).intValue();
                        downloadedEpisode = object;
                        downloadsCursor = new DownloadsCursor(DownloadsZone.List, n);
                        object = downloadedEpisode;
                    } else {
                        downloadsCursor = DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9((MutableState<DownloadsCursor>)mutableState4);
                    }
                }
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$10((MutableState<DownloadsCursor>)object, downloadsCursor);
                return;
            }
            case 3: 
            case 4: {
                if (DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9((MutableState<DownloadsCursor>)mutableState4).getZone() == DownloadsZone.Filters) {
                    List<DownloadsViewModel.DownloadFilter> list = DownloadFilterCycle.visible(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)state3).getSelectedFilter(), DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$2((State<DownloadsSummary>)state2));
                    int n4 = RangesKt.coerceAtLeast((int)list.indexOf((Object)DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$15((MutableState<DownloadsViewModel.DownloadFilter>)mutableState3)), (int)0);
                    DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$16((MutableState<DownloadsViewModel.DownloadFilter>)mutableState3, list.get(RangesKt.coerceIn((int)(n4 + (downloadsCommand == DownloadsCommand.Right ? 1 : -1)), (int)0, (int)CollectionsKt.getLastIndex(list))));
                    return;
                }
                if (!(downloadRow instanceof DownloadRow.Anime) || ((DownloadRow.Anime)downloadRow).getCollapsed() != (downloadsCommand == DownloadsCommand.Right)) break;
                MutableState mutableState5 = mutableState2;
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$5((MutableState<Set<Integer>>)mutableState5, DesktopDownloadsScreenKt.toggle(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$4((MutableState<Set<Integer>>)mutableState5), ((DownloadRow.Anime)downloadRow).getAnimeId()));
                return;
            }
            case 5: {
                DownloadedEpisode downloadedEpisode;
                if (DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9((MutableState<DownloadsCursor>)mutableState4).getZone() == DownloadsZone.Filters) {
                    if (DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$15((MutableState<DownloadsViewModel.DownloadFilter>)mutableState3) != DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)state3).getSelectedFilter()) {
                        ((DownloadsViewModel)((Object)downloadedEpisode)).selectFilter(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$15((MutableState<DownloadsViewModel.DownloadFilter>)mutableState3));
                        return;
                    }
                    DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$10((MutableState<DownloadsCursor>)mutableState4, new DownloadsCursor(DownloadsZone.List, DownloadRows.clamp(0, DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$7((State<? extends List<? extends DownloadRow>>)var3_6))));
                    return;
                }
                if (downloadRow instanceof DownloadRow.Anime) {
                    MutableState mutableState6 = mutableState2;
                    DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$5((MutableState<Set<Integer>>)mutableState6, DesktopDownloadsScreenKt.toggle(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$4((MutableState<Set<Integer>>)mutableState6), ((DownloadRow.Anime)downloadRow).getAnimeId()));
                    return;
                }
                if (!(downloadRow instanceof DownloadRow.Episode)) break;
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$act((Function1<? super DownloadedEpisode, Unit>)function1, (DownloadsViewModel)((Object)downloadedEpisode), ((DownloadRow.Episode)downloadRow).getDownload());
                return;
            }
            case 6: {
                DownloadedEpisode downloadedEpisode;
                DownloadRow.Episode episode = downloadRow instanceof DownloadRow.Episode ? (DownloadRow.Episode)downloadRow : null;
                if (episode != null) {
                    DownloadRow.Episode episode2 = episode;
                    void v7 = downloadedEpisode;
                    downloadedEpisode = episode2.getDownload();
                    episode2 = v7;
                    RowAction rowAction = DownloadActions.toggleTarget(downloadedEpisode.getDownloadStatus());
                    switch (rowAction == null ? -1 : WhenMappings.$EnumSwitchMapping$0[rowAction.ordinal()]) {
                        case 2: {
                            ((DownloadsViewModel)((Object)episode2)).onPauseDownload(downloadedEpisode.getId());
                            break block0;
                        }
                        case 3: {
                            ((DownloadsViewModel)((Object)episode2)).onResumeDownload(downloadedEpisode.getId());
                        }
                    }
                    return;
                }
                return;
            }
            case 7: {
                if (DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$9((MutableState<DownloadsCursor>)mutableState4).getZone() != DownloadsZone.List) break;
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$requestDelete((MutableState<DeleteRequest>)mutableState, downloadRow);
                return;
            }
            case 8: {
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$requestDeleteWatched((State<DownloadsViewModel.DownloadsUiState>)state3, (MutableState<DeleteRequest>)mutableState);
                return;
            }
            case 9: {
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$requestDeleteAll((State<DownloadsViewModel.DownloadsUiState>)state3, (MutableState<DeleteRequest>)mutableState);
                return;
            }
            case 10: {
                DownloadedEpisode downloadedEpisode;
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$pauseAll((DownloadsViewModel)((Object)downloadedEpisode), (State<DownloadsViewModel.DownloadsUiState>)state3);
                return;
            }
            case 11: {
                DownloadedEpisode downloadedEpisode;
                DesktopDownloadsScreenKt.DesktopDownloadsScreen$resumeAll((DownloadsViewModel)((Object)downloadedEpisode), (State<DownloadsViewModel.DownloadsUiState>)state3);
                return;
            }
            case 12: {
                DownloadedEpisode downloadedEpisode;
                ((DownloadsViewModel)((Object)downloadedEpisode)).selectFilter(DownloadFilterCycle.next(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)state3).getSelectedFilter(), 1));
                return;
            }
            case 13: {
                DownloadedEpisode downloadedEpisode;
                ((DownloadsViewModel)((Object)downloadedEpisode)).selectFilter(DownloadFilterCycle.next(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0((State<DownloadsViewModel.DownloadsUiState>)state3).getSelectedFilter(), -1));
                return;
            }
            case 14: {
                void var2_5;
                var2_5.invoke();
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopDownloadsScreen$pauseAll(DownloadsViewModel $viewModel, State state$delegate) {
        void var1_1;
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$pauseAll($viewModel, (State<DownloadsViewModel.DownloadsUiState>)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopDownloadsScreen$resumeAll(DownloadsViewModel $viewModel, State state$delegate) {
        void var1_1;
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$resumeAll($viewModel, (State<DownloadsViewModel.DownloadsUiState>)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopDownloadsScreen$requestDeleteAll(State state$delegate, MutableState deleteRequest$delegate) {
        void var1_1;
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$requestDeleteAll((State<DownloadsViewModel.DownloadsUiState>)state$delegate, (MutableState<DeleteRequest>)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopDownloadsScreen$requestDeleteWatched(State state$delegate, MutableState deleteRequest$delegate) {
        void var1_1;
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$requestDeleteWatched((State<DownloadsViewModel.DownloadsUiState>)state$delegate, (MutableState<DeleteRequest>)var1_1);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] nArray = new int[RowAction.values().length];
            try {
                nArray[RowAction.Play.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[RowAction.Pause.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[RowAction.Resume.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[RowAction.Retry.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
            nArray = new int[DownloadsCommand.values().length];
            try {
                nArray[DownloadsCommand.Up.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsCommand.Down.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsCommand.Left.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsCommand.Right.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsCommand.Activate.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsCommand.Toggle.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsCommand.Delete.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsCommand.DeleteWatched.ordinal()] = 8;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsCommand.DeleteAll.ordinal()] = 9;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsCommand.PauseAll.ordinal()] = 10;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsCommand.ResumeAll.ordinal()] = 11;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsCommand.NextFilter.ordinal()] = 12;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsCommand.PreviousFilter.ordinal()] = 13;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadsCommand.Back.ordinal()] = 14;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$1 = nArray;
        }
    }
}

