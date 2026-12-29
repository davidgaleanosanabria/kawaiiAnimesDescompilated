package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: LanguageSelectionScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionScreen_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001ai\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b¨\u0006\u0010²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u0084\u0002"}, d2 = {"LanguageSelectionScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel;", "onLanguageSelected", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "onBack", "Lkotlin/Function0;", "onNavigateToAnime", "onNavigateToDownloads", "(Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;"})
@SourceDebugExtension({"SMAP\nLanguageSelectionScreen.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionScreen_desktopKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Inject.kt\norg/koin/compose/InjectKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,64:1\n1047#2,6:65\n1128#2,3:76\n1131#2,3:80\n1047#2,6:83\n1047#2,6:89\n1047#2,6:95\n1047#2,6:101\n1047#2,6:139\n1047#2,6:145\n1047#2,6:151\n90#3:71\n88#3,4:72\n92#3:79\n70#4:107\n67#4,9:108\n77#4:161\n81#5,6:117\n88#5,6:132\n96#5:160\n402#6,9:123\n411#6:138\n412#6,2:158\n142#7:157\n85#8:162\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionScreen_desktopKt\n*L\n64#1:65,6\n29#1:76,3\n29#1:80,3\n30#1:83,6\n31#1:89,6\n35#1:95,6\n41#1:101,6\n48#1:139,6\n49#1:145,6\n53#1:151,6\n29#1:71\n29#1:72,4\n29#1:79\n45#1:107\n45#1:108,9\n45#1:161\n45#1:117,6\n45#1:132,6\n45#1:160\n45#1:123,9\n45#1:138\n45#1:158,2\n60#1:157\n28#1:162\n*E\n"})
public final class LanguageSelectionScreen_desktopKt {
    private static final Unit LanguageSelectionScreen$lambda$8(LanguageSelectionViewModel $viewModel, Function1 $onLanguageSelected, Function0 $onBack, Function0 $onNavigateToAnime, Function0 $onNavigateToDownloads, int $$changed, int $$default, Composer $composer, int $force) {
        LanguageSelectionScreen($viewModel, $onLanguageSelected, $onBack, $onNavigateToAnime, $onNavigateToDownloads, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0318  */
    /* JADX WARN: Code duplicated, block: B:105:0x0323  */
    /* JADX WARN: Code duplicated, block: B:109:0x036d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0380  */
    /* JADX WARN: Code duplicated, block: B:117:0x0395  */
    /* JADX WARN: Code duplicated, block: B:119:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:123:0x0436  */
    /* JADX WARN: Code duplicated, block: B:126:0x044a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0456  */
    /* JADX WARN: Code duplicated, block: B:130:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:134:0x04da  */
    /* JADX WARN: Code duplicated, block: B:138:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:139:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:142:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:144:0x050a  */
    /* JADX WARN: Code duplicated, block: B:148:0x053b  */
    /* JADX WARN: Code duplicated, block: B:152:0x054e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0563  */
    /* JADX WARN: Code duplicated, block: B:158:0x056e  */
    /* JADX WARN: Code duplicated, block: B:162:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:166:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:170:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:172:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:177:0x0683  */
    /* JADX WARN: Code duplicated, block: B:180:0x0695  */
    /* JADX WARN: Code duplicated, block: B:183:0x06ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:48:0x0105  */
    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x0116  */
    /* JADX WARN: Code duplicated, block: B:54:0x011e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0134  */
    /* JADX WARN: Code duplicated, block: B:57:0x0149  */
    /* JADX WARN: Code duplicated, block: B:61:0x015a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0170  */
    /* JADX WARN: Code duplicated, block: B:64:0x0185  */
    /* JADX WARN: Code duplicated, block: B:68:0x0195  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:77:0x0227  */
    /* JADX WARN: Code duplicated, block: B:81:0x023a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0259  */
    /* JADX WARN: Code duplicated, block: B:87:0x0264  */
    /* JADX WARN: Code duplicated, block: B:91:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:92:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:95:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:99:0x0303  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1878812881, startOffset = 839, endOffset = 2350)
    @Composable
    public static final void LanguageSelectionScreen(LanguageSelectionViewModel viewModel, Function1<? super AnimeLanguage, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, Function0<Unit> function3, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Scope scope$iv;
        boolean invalid$iv$iv;
        Object obj;
        UserListsRepository userLists;
        Object it$iv;
        UserListsRepository userListsRepository;
        boolean z2;
        boolean invalid$iv;
        Object obj2;
        Object it$iv2;
        Object obj3;
        String downloadMessage;
        boolean z3;
        boolean invalid$iv2;
        Object obj4;
        String spendMessage;
        boolean z4;
        boolean invalid$iv3;
        Object obj5;
        Function0 factory$iv$iv$iv;
        LanguageSelectionViewModel.LanguageUiState languageUiStateLanguageSelectionScreen$lambda$2;
        boolean z5;
        boolean z6;
        boolean invalid$iv4;
        Object obj6;
        Function1 function4;
        boolean z7;
        boolean invalid$iv5;
        Object obj7;
        Function1 function5;
        Function0<Unit> function6;
        Function0<Unit> function7;
        Function0<Unit> function8;
        boolean z8;
        boolean invalid$iv6;
        Object obj8;
        Object it$iv3;
        Object obj9;
        Object it$iv4;
        Object obj10;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function1, "onLanguageSelected");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-1878812881);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changedInstance(function2) ? 2048 : 1024;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i4 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                }
                if (($dirty & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv = LanguageSelectionScreen_desktopKt::LanguageSelectionScreen$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv);
                            obj10 = value$iv;
                        } else {
                            obj10 = it$iv4;
                        }
                        function2 = (Function0) obj10;
                    }
                    if ((i & 16) != 0) {
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv2 = LanguageSelectionScreen_desktopKt::LanguageSelectionScreen$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv2);
                            obj9 = value$iv2;
                        } else {
                            obj9 = it$iv3;
                        }
                        function3 = (Function0) obj9;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1878812881, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionScreen (LanguageSelectionScreen.desktop.kt:26)");
                    }
                    State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                    scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                    invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
                    Object it$iv$iv = $composer2.rememberedValue();
                    if (!invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                        Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                        $composer2.updateRememberedValue(value$iv$iv);
                        obj = value$iv$iv;
                    } else {
                        obj = it$iv$iv;
                    }
                    userLists = (UserListsRepository) obj;
                    it$iv = viewModel;
                    userListsRepository = userLists;
                    if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2 | $composer2.changedInstance(userLists);
                    Object it$iv5 = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = (Function2) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$3$1(viewModel, userLists, null);
                        it$iv = it$iv;
                        userListsRepository = userListsRepository;
                        $composer2.updateRememberedValue(value$iv3);
                        obj2 = value$iv3;
                    } else {
                        obj2 = it$iv5;
                    }
                    EffectsKt.LaunchedEffect(it$iv, userListsRepository, (Function2) obj2, $composer2, LanguageSelectionViewModel.$stable | (14 & $dirty));
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv4 = new SnackbarHostState();
                        $composer2.updateRememberedValue(value$iv4);
                        obj3 = value$iv4;
                    } else {
                        obj3 = it$iv2;
                    }
                    SnackbarHostState snackbarHostState = (SnackbarHostState) obj3;
                    downloadMessage = LanguageSelectionScreen$lambda$2(state$delegate).getDownloadMessage();
                    if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv2 = z3;
                    Object it$iv6 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv5 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$4$1(viewModel);
                        downloadMessage = downloadMessage;
                        $composer2.updateRememberedValue(value$iv5);
                        obj4 = value$iv5;
                    } else {
                        obj4 = it$iv6;
                    }
                    LanguageSelectionScreenKt.DownloadMessageHandler(downloadMessage, (KFunction) obj4, snackbarHostState, $composer2, 384);
                    spendMessage = LanguageSelectionScreen$lambda$2(state$delegate).getSpendMessage();
                    if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv3 = z4;
                    Object it$iv7 = $composer2.rememberedValue();
                    if (!invalid$iv3 || it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv6 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$5$1(viewModel);
                        spendMessage = spendMessage;
                        $composer2.updateRememberedValue(value$iv6);
                        obj5 = value$iv6;
                    } else {
                        obj5 = it$iv7;
                    }
                    LanguageSelectionScreenKt.DownloadMessageHandler(spendMessage, (KFunction) obj5, snackbarHostState, $composer2, 384);
                    Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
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
                    BoxScope $this$LanguageSelectionScreen_u24lambda_u247 = BoxScopeInstance.INSTANCE;
                    languageUiStateLanguageSelectionScreen$lambda$2 = LanguageSelectionScreen$lambda$2(state$delegate);
                    if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (($dirty & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    invalid$iv4 = z5 | z6;
                    Object it$iv8 = $composer2.rememberedValue();
                    if (!invalid$iv4 || it$iv8 == Composer.Companion.getEmpty()) {
                        Object value$iv7 = (v2) -> {
                            return LanguageSelectionScreen$lambda$7$0$0(r0, r1, v2);
                        };
                        languageUiStateLanguageSelectionScreen$lambda$2 = languageUiStateLanguageSelectionScreen$lambda$2;
                        $composer2.updateRememberedValue(value$iv7);
                        obj6 = value$iv7;
                    } else {
                        obj6 = it$iv8;
                    }
                    function4 = (Function1) obj6;
                    if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    invalid$iv5 = z7;
                    Object it$iv9 = $composer2.rememberedValue();
                    if (!invalid$iv5 || it$iv9 == Composer.Companion.getEmpty()) {
                        LanguageSelectionViewModel.LanguageUiState languageUiState = languageUiStateLanguageSelectionScreen$lambda$2;
                        Object value$iv8 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$2$1(viewModel);
                        languageUiStateLanguageSelectionScreen$lambda$2 = languageUiState;
                        function4 = function4;
                        $composer2.updateRememberedValue(value$iv8);
                        obj7 = value$iv8;
                    } else {
                        obj7 = it$iv9;
                    }
                    function5 = (KFunction) obj7;
                    function6 = function0;
                    function7 = function2;
                    function8 = function3;
                    if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    invalid$iv6 = z8;
                    Object it$iv10 = $composer2.rememberedValue();
                    if (!invalid$iv6 || it$iv10 == Composer.Companion.getEmpty()) {
                        LanguageSelectionViewModel.LanguageUiState languageUiState2 = languageUiStateLanguageSelectionScreen$lambda$2;
                        Object value$iv9 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$3$1(viewModel);
                        languageUiStateLanguageSelectionScreen$lambda$2 = languageUiState2;
                        function4 = function4;
                        function5 = function5;
                        function6 = function6;
                        function7 = function7;
                        function8 = function8;
                        $composer2.updateRememberedValue(value$iv9);
                        obj8 = value$iv9;
                    } else {
                        obj8 = it$iv10;
                    }
                    DesktopLanguageScreenKt.DesktopLanguageScreen(languageUiStateLanguageSelectionScreen$lambda$2, function4, function5, function6, function7, function8, (KFunction) obj8, $composer2, LanguageSelectionViewModel.LanguageUiState.$stable | (7168 & ($dirty << 3)) | (57344 & ($dirty << 3)) | (458752 & ($dirty << 3)));
                    SnackbarHostKt.SnackbarHost(snackbarHostState, PaddingKt.padding-qDBjuR0$default($this$LanguageSelectionScreen_u24lambda_u247.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(16.0f), 7, (Object) null), (Function3) null, $composer2, 6, 4);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function0<Unit> function9 = function2;
                    Function0<Unit> function10 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return LanguageSelectionScreen$lambda$8(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i4 = $dirty;
            i5 = 24576;
            $dirty = i4 | i5;
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv10 = LanguageSelectionScreen_desktopKt::LanguageSelectionScreen$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv10);
                        obj10 = value$iv10;
                    } else {
                        obj10 = it$iv4;
                    }
                    function2 = (Function0) obj10;
                }
                if ((i & 16) != 0) {
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv11 = LanguageSelectionScreen_desktopKt::LanguageSelectionScreen$lambda$1$0;
                        $composer2.updateRememberedValue(value$iv11);
                        obj9 = value$iv11;
                    } else {
                        obj9 = it$iv3;
                    }
                    function3 = (Function0) obj9;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1878812881, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionScreen (LanguageSelectionScreen.desktop.kt:26)");
                }
                State state$delegate2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
                Object it$iv$iv2 = $composer2.rememberedValue();
                if (invalid$iv$iv) {
                    Object value$iv$iv2 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv2);
                    obj = value$iv$iv2;
                } else {
                    Object value$iv$iv3 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv3);
                    obj = value$iv$iv3;
                }
                userLists = (UserListsRepository) obj;
                it$iv = viewModel;
                userListsRepository = userLists;
                if (($dirty & 14) != 4) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                invalid$iv = z2 | $composer2.changedInstance(userLists);
                Object it$iv11 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv12 = (Function2) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$3$1(viewModel, userLists, null);
                    it$iv = it$iv;
                    userListsRepository = userListsRepository;
                    $composer2.updateRememberedValue(value$iv12);
                    obj2 = value$iv12;
                } else {
                    Object value$iv13 = (Function2) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$3$1(viewModel, userLists, null);
                    it$iv = it$iv;
                    userListsRepository = userListsRepository;
                    $composer2.updateRememberedValue(value$iv13);
                    obj2 = value$iv13;
                }
                EffectsKt.LaunchedEffect(it$iv, userListsRepository, (Function2) obj2, $composer2, LanguageSelectionViewModel.$stable | (14 & $dirty));
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv14 = new SnackbarHostState();
                    $composer2.updateRememberedValue(value$iv14);
                    obj3 = value$iv14;
                } else {
                    obj3 = it$iv2;
                }
                SnackbarHostState snackbarHostState2 = (SnackbarHostState) obj3;
                downloadMessage = LanguageSelectionScreen$lambda$2(state$delegate2).getDownloadMessage();
                if (($dirty & 14) != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv2 = z3;
                Object it$iv12 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv15 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$4$1(viewModel);
                    downloadMessage = downloadMessage;
                    $composer2.updateRememberedValue(value$iv15);
                    obj4 = value$iv15;
                } else {
                    Object value$iv16 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$4$1(viewModel);
                    downloadMessage = downloadMessage;
                    $composer2.updateRememberedValue(value$iv16);
                    obj4 = value$iv16;
                }
                LanguageSelectionScreenKt.DownloadMessageHandler(downloadMessage, (KFunction) obj4, snackbarHostState2, $composer2, 384);
                spendMessage = LanguageSelectionScreen$lambda$2(state$delegate2).getSpendMessage();
                if (($dirty & 14) != 4) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                invalid$iv3 = z4;
                Object it$iv13 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv17 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$5$1(viewModel);
                    spendMessage = spendMessage;
                    $composer2.updateRememberedValue(value$iv17);
                    obj5 = value$iv17;
                } else {
                    Object value$iv18 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$5$1(viewModel);
                    spendMessage = spendMessage;
                    $composer2.updateRememberedValue(value$iv18);
                    obj5 = value$iv18;
                }
                LanguageSelectionScreenKt.DownloadMessageHandler(spendMessage, (KFunction) obj5, snackbarHostState2, $composer2, 384);
                Modifier modifier$iv2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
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
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$LanguageSelectionScreen_u24lambda_u248 = BoxScopeInstance.INSTANCE;
                languageUiStateLanguageSelectionScreen$lambda$2 = LanguageSelectionScreen$lambda$2(state$delegate2);
                if (($dirty & 14) != 4) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (($dirty & 112) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                invalid$iv4 = z5 | z6;
                Object it$iv14 = $composer2.rememberedValue();
                if (invalid$iv4) {
                    Object value$iv19 = (v2) -> {
                        return LanguageSelectionScreen$lambda$7$0$0(r0, r1, v2);
                    };
                    languageUiStateLanguageSelectionScreen$lambda$2 = languageUiStateLanguageSelectionScreen$lambda$2;
                    $composer2.updateRememberedValue(value$iv19);
                    obj6 = value$iv19;
                } else {
                    Object value$iv110 = (v2) -> {
                        return LanguageSelectionScreen$lambda$7$0$0(r0, r1, v2);
                    };
                    languageUiStateLanguageSelectionScreen$lambda$2 = languageUiStateLanguageSelectionScreen$lambda$2;
                    $composer2.updateRememberedValue(value$iv110);
                    obj6 = value$iv110;
                }
                function4 = (Function1) obj6;
                if (($dirty & 14) != 4) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                invalid$iv5 = z7;
                Object it$iv15 = $composer2.rememberedValue();
                if (invalid$iv5) {
                    LanguageSelectionViewModel.LanguageUiState languageUiState3 = languageUiStateLanguageSelectionScreen$lambda$2;
                    Object value$iv20 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$2$1(viewModel);
                    languageUiStateLanguageSelectionScreen$lambda$2 = languageUiState3;
                    function4 = function4;
                    $composer2.updateRememberedValue(value$iv20);
                    obj7 = value$iv20;
                } else {
                    LanguageSelectionViewModel.LanguageUiState languageUiState4 = languageUiStateLanguageSelectionScreen$lambda$2;
                    Object value$iv21 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$2$1(viewModel);
                    languageUiStateLanguageSelectionScreen$lambda$2 = languageUiState4;
                    function4 = function4;
                    $composer2.updateRememberedValue(value$iv21);
                    obj7 = value$iv21;
                }
                function5 = (KFunction) obj7;
                function6 = function0;
                function7 = function2;
                function8 = function3;
                if (($dirty & 14) != 4) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                invalid$iv6 = z8;
                Object it$iv16 = $composer2.rememberedValue();
                if (invalid$iv6) {
                    LanguageSelectionViewModel.LanguageUiState languageUiState5 = languageUiStateLanguageSelectionScreen$lambda$2;
                    Object value$iv22 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$3$1(viewModel);
                    languageUiStateLanguageSelectionScreen$lambda$2 = languageUiState5;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    $composer2.updateRememberedValue(value$iv22);
                    obj8 = value$iv22;
                } else {
                    LanguageSelectionViewModel.LanguageUiState languageUiState6 = languageUiStateLanguageSelectionScreen$lambda$2;
                    Object value$iv23 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$3$1(viewModel);
                    languageUiStateLanguageSelectionScreen$lambda$2 = languageUiState6;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    $composer2.updateRememberedValue(value$iv23);
                    obj8 = value$iv23;
                }
                DesktopLanguageScreenKt.DesktopLanguageScreen(languageUiStateLanguageSelectionScreen$lambda$2, function4, function5, function6, function7, function8, (KFunction) obj8, $composer2, LanguageSelectionViewModel.LanguageUiState.$stable | (7168 & ($dirty << 3)) | (57344 & ($dirty << 3)) | (458752 & ($dirty << 3)));
                SnackbarHostKt.SnackbarHost(snackbarHostState2, PaddingKt.padding-qDBjuR0$default($this$LanguageSelectionScreen_u24lambda_u248.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(16.0f), 7, (Object) null), (Function3) null, $composer2, 6, 4);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0<Unit> function11 = function2;
                Function0<Unit> function12 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return LanguageSelectionScreen$lambda$8(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i4 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv111 = LanguageSelectionScreen_desktopKt::LanguageSelectionScreen$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv111);
                        obj10 = value$iv111;
                    } else {
                        obj10 = it$iv4;
                    }
                    function2 = (Function0) obj10;
                }
                if ((i & 16) != 0) {
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv112 = LanguageSelectionScreen_desktopKt::LanguageSelectionScreen$lambda$1$0;
                        $composer2.updateRememberedValue(value$iv112);
                        obj9 = value$iv112;
                    } else {
                        obj9 = it$iv3;
                    }
                    function3 = (Function0) obj9;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1878812881, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionScreen (LanguageSelectionScreen.desktop.kt:26)");
                }
                State state$delegate3 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
                Object it$iv$iv3 = $composer2.rememberedValue();
                if (invalid$iv$iv) {
                    Object value$iv$iv4 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv4);
                    obj = value$iv$iv4;
                } else {
                    Object value$iv$iv5 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv5);
                    obj = value$iv$iv5;
                }
                userLists = (UserListsRepository) obj;
                it$iv = viewModel;
                userListsRepository = userLists;
                if (($dirty & 14) != 4) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                invalid$iv = z2 | $composer2.changedInstance(userLists);
                Object it$iv17 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv113 = (Function2) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$3$1(viewModel, userLists, null);
                    it$iv = it$iv;
                    userListsRepository = userListsRepository;
                    $composer2.updateRememberedValue(value$iv113);
                    obj2 = value$iv113;
                } else {
                    Object value$iv114 = (Function2) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$3$1(viewModel, userLists, null);
                    it$iv = it$iv;
                    userListsRepository = userListsRepository;
                    $composer2.updateRememberedValue(value$iv114);
                    obj2 = value$iv114;
                }
                EffectsKt.LaunchedEffect(it$iv, userListsRepository, (Function2) obj2, $composer2, LanguageSelectionViewModel.$stable | (14 & $dirty));
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv115 = new SnackbarHostState();
                    $composer2.updateRememberedValue(value$iv115);
                    obj3 = value$iv115;
                } else {
                    obj3 = it$iv2;
                }
                SnackbarHostState snackbarHostState3 = (SnackbarHostState) obj3;
                downloadMessage = LanguageSelectionScreen$lambda$2(state$delegate3).getDownloadMessage();
                if (($dirty & 14) != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv2 = z3;
                Object it$iv18 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv116 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$4$1(viewModel);
                    downloadMessage = downloadMessage;
                    $composer2.updateRememberedValue(value$iv116);
                    obj4 = value$iv116;
                } else {
                    Object value$iv117 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$4$1(viewModel);
                    downloadMessage = downloadMessage;
                    $composer2.updateRememberedValue(value$iv117);
                    obj4 = value$iv117;
                }
                LanguageSelectionScreenKt.DownloadMessageHandler(downloadMessage, (KFunction) obj4, snackbarHostState3, $composer2, 384);
                spendMessage = LanguageSelectionScreen$lambda$2(state$delegate3).getSpendMessage();
                if (($dirty & 14) != 4) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                invalid$iv3 = z4;
                Object it$iv19 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv118 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$5$1(viewModel);
                    spendMessage = spendMessage;
                    $composer2.updateRememberedValue(value$iv118);
                    obj5 = value$iv118;
                } else {
                    Object value$iv119 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$5$1(viewModel);
                    spendMessage = spendMessage;
                    $composer2.updateRememberedValue(value$iv119);
                    obj5 = value$iv119;
                }
                LanguageSelectionScreenKt.DownloadMessageHandler(spendMessage, (KFunction) obj5, snackbarHostState3, $composer2, 384);
                Modifier modifier$iv3 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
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
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$LanguageSelectionScreen_u24lambda_u249 = BoxScopeInstance.INSTANCE;
                languageUiStateLanguageSelectionScreen$lambda$2 = LanguageSelectionScreen$lambda$2(state$delegate3);
                if (($dirty & 14) != 4) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (($dirty & 112) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                invalid$iv4 = z5 | z6;
                Object it$iv110 = $composer2.rememberedValue();
                if (invalid$iv4) {
                    Object value$iv1110 = (v2) -> {
                        return LanguageSelectionScreen$lambda$7$0$0(r0, r1, v2);
                    };
                    languageUiStateLanguageSelectionScreen$lambda$2 = languageUiStateLanguageSelectionScreen$lambda$2;
                    $composer2.updateRememberedValue(value$iv1110);
                    obj6 = value$iv1110;
                } else {
                    Object value$iv1111 = (v2) -> {
                        return LanguageSelectionScreen$lambda$7$0$0(r0, r1, v2);
                    };
                    languageUiStateLanguageSelectionScreen$lambda$2 = languageUiStateLanguageSelectionScreen$lambda$2;
                    $composer2.updateRememberedValue(value$iv1111);
                    obj6 = value$iv1111;
                }
                function4 = (Function1) obj6;
                if (($dirty & 14) != 4) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                invalid$iv5 = z7;
                Object it$iv111 = $composer2.rememberedValue();
                if (invalid$iv5) {
                    LanguageSelectionViewModel.LanguageUiState languageUiState7 = languageUiStateLanguageSelectionScreen$lambda$2;
                    Object value$iv24 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$2$1(viewModel);
                    languageUiStateLanguageSelectionScreen$lambda$2 = languageUiState7;
                    function4 = function4;
                    $composer2.updateRememberedValue(value$iv24);
                    obj7 = value$iv24;
                } else {
                    LanguageSelectionViewModel.LanguageUiState languageUiState8 = languageUiStateLanguageSelectionScreen$lambda$2;
                    Object value$iv25 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$2$1(viewModel);
                    languageUiStateLanguageSelectionScreen$lambda$2 = languageUiState8;
                    function4 = function4;
                    $composer2.updateRememberedValue(value$iv25);
                    obj7 = value$iv25;
                }
                function5 = (KFunction) obj7;
                function6 = function0;
                function7 = function2;
                function8 = function3;
                if (($dirty & 14) != 4) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                invalid$iv6 = z8;
                Object it$iv112 = $composer2.rememberedValue();
                if (invalid$iv6) {
                    LanguageSelectionViewModel.LanguageUiState languageUiState9 = languageUiStateLanguageSelectionScreen$lambda$2;
                    Object value$iv26 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$3$1(viewModel);
                    languageUiStateLanguageSelectionScreen$lambda$2 = languageUiState9;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    $composer2.updateRememberedValue(value$iv26);
                    obj8 = value$iv26;
                } else {
                    LanguageSelectionViewModel.LanguageUiState languageUiState10 = languageUiStateLanguageSelectionScreen$lambda$2;
                    Object value$iv27 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$3$1(viewModel);
                    languageUiStateLanguageSelectionScreen$lambda$2 = languageUiState10;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    $composer2.updateRememberedValue(value$iv27);
                    obj8 = value$iv27;
                }
                DesktopLanguageScreenKt.DesktopLanguageScreen(languageUiStateLanguageSelectionScreen$lambda$2, function4, function5, function6, function7, function8, (KFunction) obj8, $composer2, LanguageSelectionViewModel.LanguageUiState.$stable | (7168 & ($dirty << 3)) | (57344 & ($dirty << 3)) | (458752 & ($dirty << 3)));
                SnackbarHostKt.SnackbarHost(snackbarHostState3, PaddingKt.padding-qDBjuR0$default($this$LanguageSelectionScreen_u24lambda_u249.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(16.0f), 7, (Object) null), (Function3) null, $composer2, 6, 4);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0<Unit> function13 = function2;
                Function0<Unit> function14 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return LanguageSelectionScreen$lambda$8(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i4 = $dirty;
        i5 = 24576;
        $dirty = i4 | i5;
        if (($dirty & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 8) != 0) {
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv1112 = LanguageSelectionScreen_desktopKt::LanguageSelectionScreen$lambda$0$0;
                    $composer2.updateRememberedValue(value$iv1112);
                    obj10 = value$iv1112;
                } else {
                    obj10 = it$iv4;
                }
                function2 = (Function0) obj10;
            }
            if ((i & 16) != 0) {
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv1113 = LanguageSelectionScreen_desktopKt::LanguageSelectionScreen$lambda$1$0;
                    $composer2.updateRememberedValue(value$iv1113);
                    obj9 = value$iv1113;
                } else {
                    obj9 = it$iv3;
                }
                function3 = (Function0) obj9;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1878812881, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionScreen (LanguageSelectionScreen.desktop.kt:26)");
            }
            State state$delegate4 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
            invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
            Object it$iv$iv4 = $composer2.rememberedValue();
            if (invalid$iv$iv) {
                Object value$iv$iv6 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv6);
                obj = value$iv$iv6;
            } else {
                Object value$iv$iv7 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(UserListsRepository.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv7);
                obj = value$iv$iv7;
            }
            userLists = (UserListsRepository) obj;
            it$iv = viewModel;
            userListsRepository = userLists;
            if (($dirty & 14) != 4) {
                z2 = true;
            } else {
                z2 = true;
            }
            invalid$iv = z2 | $composer2.changedInstance(userLists);
            Object it$iv113 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv1114 = (Function2) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$3$1(viewModel, userLists, null);
                it$iv = it$iv;
                userListsRepository = userListsRepository;
                $composer2.updateRememberedValue(value$iv1114);
                obj2 = value$iv1114;
            } else {
                Object value$iv1115 = (Function2) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$3$1(viewModel, userLists, null);
                it$iv = it$iv;
                userListsRepository = userListsRepository;
                $composer2.updateRememberedValue(value$iv1115);
                obj2 = value$iv1115;
            }
            EffectsKt.LaunchedEffect(it$iv, userListsRepository, (Function2) obj2, $composer2, LanguageSelectionViewModel.$stable | (14 & $dirty));
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv1116 = new SnackbarHostState();
                $composer2.updateRememberedValue(value$iv1116);
                obj3 = value$iv1116;
            } else {
                obj3 = it$iv2;
            }
            SnackbarHostState snackbarHostState4 = (SnackbarHostState) obj3;
            downloadMessage = LanguageSelectionScreen$lambda$2(state$delegate4).getDownloadMessage();
            if (($dirty & 14) != 4) {
                z3 = true;
            } else {
                z3 = true;
            }
            invalid$iv2 = z3;
            Object it$iv114 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv1117 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$4$1(viewModel);
                downloadMessage = downloadMessage;
                $composer2.updateRememberedValue(value$iv1117);
                obj4 = value$iv1117;
            } else {
                Object value$iv1118 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$4$1(viewModel);
                downloadMessage = downloadMessage;
                $composer2.updateRememberedValue(value$iv1118);
                obj4 = value$iv1118;
            }
            LanguageSelectionScreenKt.DownloadMessageHandler(downloadMessage, (KFunction) obj4, snackbarHostState4, $composer2, 384);
            spendMessage = LanguageSelectionScreen$lambda$2(state$delegate4).getSpendMessage();
            if (($dirty & 14) != 4) {
                z4 = true;
            } else {
                z4 = true;
            }
            invalid$iv3 = z4;
            Object it$iv115 = $composer2.rememberedValue();
            if (invalid$iv3) {
                Object value$iv1119 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$5$1(viewModel);
                spendMessage = spendMessage;
                $composer2.updateRememberedValue(value$iv1119);
                obj5 = value$iv1119;
            } else {
                Object value$iv11110 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$5$1(viewModel);
                spendMessage = spendMessage;
                $composer2.updateRememberedValue(value$iv11110);
                obj5 = value$iv11110;
            }
            LanguageSelectionScreenKt.DownloadMessageHandler(spendMessage, (KFunction) obj5, snackbarHostState4, $composer2, 384);
            Modifier modifier$iv4 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope $this$LanguageSelectionScreen_u24lambda_u2410 = BoxScopeInstance.INSTANCE;
            languageUiStateLanguageSelectionScreen$lambda$2 = LanguageSelectionScreen$lambda$2(state$delegate4);
            if (($dirty & 14) != 4) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (($dirty & 112) == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            invalid$iv4 = z5 | z6;
            Object it$iv116 = $composer2.rememberedValue();
            if (invalid$iv4) {
                Object value$iv11111 = (v2) -> {
                    return LanguageSelectionScreen$lambda$7$0$0(r0, r1, v2);
                };
                languageUiStateLanguageSelectionScreen$lambda$2 = languageUiStateLanguageSelectionScreen$lambda$2;
                $composer2.updateRememberedValue(value$iv11111);
                obj6 = value$iv11111;
            } else {
                Object value$iv11112 = (v2) -> {
                    return LanguageSelectionScreen$lambda$7$0$0(r0, r1, v2);
                };
                languageUiStateLanguageSelectionScreen$lambda$2 = languageUiStateLanguageSelectionScreen$lambda$2;
                $composer2.updateRememberedValue(value$iv11112);
                obj6 = value$iv11112;
            }
            function4 = (Function1) obj6;
            if (($dirty & 14) != 4) {
                z7 = true;
            } else {
                z7 = true;
            }
            invalid$iv5 = z7;
            Object it$iv117 = $composer2.rememberedValue();
            if (invalid$iv5) {
                LanguageSelectionViewModel.LanguageUiState languageUiState11 = languageUiStateLanguageSelectionScreen$lambda$2;
                Object value$iv28 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$2$1(viewModel);
                languageUiStateLanguageSelectionScreen$lambda$2 = languageUiState11;
                function4 = function4;
                $composer2.updateRememberedValue(value$iv28);
                obj7 = value$iv28;
            } else {
                LanguageSelectionViewModel.LanguageUiState languageUiState12 = languageUiStateLanguageSelectionScreen$lambda$2;
                Object value$iv29 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$2$1(viewModel);
                languageUiStateLanguageSelectionScreen$lambda$2 = languageUiState12;
                function4 = function4;
                $composer2.updateRememberedValue(value$iv29);
                obj7 = value$iv29;
            }
            function5 = (KFunction) obj7;
            function6 = function0;
            function7 = function2;
            function8 = function3;
            if (($dirty & 14) != 4) {
                z8 = true;
            } else {
                z8 = true;
            }
            invalid$iv6 = z8;
            Object it$iv118 = $composer2.rememberedValue();
            if (invalid$iv6) {
                LanguageSelectionViewModel.LanguageUiState languageUiState13 = languageUiStateLanguageSelectionScreen$lambda$2;
                Object value$iv210 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$3$1(viewModel);
                languageUiStateLanguageSelectionScreen$lambda$2 = languageUiState13;
                function4 = function4;
                function5 = function5;
                function6 = function6;
                function7 = function7;
                function8 = function8;
                $composer2.updateRememberedValue(value$iv210);
                obj8 = value$iv210;
            } else {
                LanguageSelectionViewModel.LanguageUiState languageUiState14 = languageUiStateLanguageSelectionScreen$lambda$2;
                Object value$iv211 = (KFunction) new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$3$1(viewModel);
                languageUiStateLanguageSelectionScreen$lambda$2 = languageUiState14;
                function4 = function4;
                function5 = function5;
                function6 = function6;
                function7 = function7;
                function8 = function8;
                $composer2.updateRememberedValue(value$iv211);
                obj8 = value$iv211;
            }
            DesktopLanguageScreenKt.DesktopLanguageScreen(languageUiStateLanguageSelectionScreen$lambda$2, function4, function5, function6, function7, function8, (KFunction) obj8, $composer2, LanguageSelectionViewModel.LanguageUiState.$stable | (7168 & ($dirty << 3)) | (57344 & ($dirty << 3)) | (458752 & ($dirty << 3)));
            SnackbarHostKt.SnackbarHost(snackbarHostState4, PaddingKt.padding-qDBjuR0$default($this$LanguageSelectionScreen_u24lambda_u2410.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(16.0f), 7, (Object) null), (Function3) null, $composer2, 6, 4);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function0<Unit> function15 = function2;
            Function0<Unit> function16 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return LanguageSelectionScreen$lambda$8(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final LanguageSelectionViewModel.LanguageUiState LanguageSelectionScreen$lambda$2(State<LanguageSelectionViewModel.LanguageUiState> state) {
        return (LanguageSelectionViewModel.LanguageUiState) state.getValue();
    }

    private static final Unit LanguageSelectionScreen$lambda$7$0$0(LanguageSelectionViewModel $viewModel, Function1 $onLanguageSelected, AnimeLanguage language) {
        Intrinsics.checkNotNullParameter(language, "language");
        $viewModel.selectLanguage(language, $onLanguageSelected);
        return Unit.INSTANCE;
    }

    private static final Unit LanguageSelectionScreen$lambda$0$0() {
        return Unit.INSTANCE;
    }

    private static final Unit LanguageSelectionScreen$lambda$1$0() {
        return Unit.INSTANCE;
    }
}
