package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.ArrowBackKt;
import androidx.compose.material.icons.rounded.DeleteForeverKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.cache.CacheUsage;
import com.darkdeveloper.kawaiianimes.di.PlatformHttpClient_desktopKt;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.ui.branding.SeasonalBrandingKt;
import com.darkdeveloper.kawaiianimes.ui.components.ConfirmContent;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopConfirmModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenControlsKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopToastKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.components.RailFocusKt;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: DesktopSettingsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/DesktopSettingsScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a5\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t\u001a-\u0010\u000e\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u000f\u001a\"\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002\u001a\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001aX\u008a\u0084\u0002²\u0006\f\u0010\u001f\u001a\u0004\u0018\u00010 X\u008a\u0084\u0002²\u0006\n\u0010!\u001a\u00020\u001aX\u008a\u0084\u0002²\u0006\f\u0010\"\u001a\u0004\u0018\u00010\u0012X\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010$\u001a\u0004\u0018\u00010\u001aX\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u001aX\u008a\u008e\u0002"}, d2 = {"Danger", "Landroidx/compose/ui/graphics/Color;", "J", "DesktopSettingsScreen", "", "onBack", "Lkotlin/Function0;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel;", "(Lkotlin/jvm/functions/Function0;Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SettingsHero", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "lazyIndexes", "", "", "", "groups", "", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroup;", "clearContent", "Lcom/darkdeveloper/kawaiianimes/ui/components/ConfirmContent;", "episodes", "", "KawaiiAnimesKMP:composeApp", "settings", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "canUsePremium", "cacheUsage", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheUsage;", "cacheBusy", "cacheMessage", "focusedId", "clearTarget", "confirmFocused"})
@SourceDebugExtension({"SMAP\nDesktopSettingsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSettingsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/DesktopSettingsScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,237:1\n75#2:238\n75#2:275\n1047#3,6:239\n1047#3,6:245\n1047#3,6:251\n1047#3,6:257\n1047#3,6:263\n1047#3,6:269\n1047#3,6:276\n1047#3,6:283\n1047#3,6:289\n1047#3,6:295\n1047#3,6:333\n1047#3,6:339\n1047#3,6:345\n1047#3,6:351\n1#4:282\n70#5:301\n67#5,9:302\n77#5:360\n81#6,6:311\n88#6,6:326\n96#6:359\n81#6,6:369\n88#6,6:384\n81#6,6:403\n88#6,6:418\n96#6:427\n96#6:431\n402#7,9:317\n411#7:332\n412#7,2:357\n402#7,9:375\n411#7:390\n402#7,9:409\n411#7,3:424\n412#7,2:429\n142#8:361\n142#8:362\n142#8:391\n142#8:453\n142#8:454\n99#9,6:363\n106#9:432\n87#10:392\n83#10,10:393\n94#10:428\n2199#11:433\n2199#11,2:434\n2200#11:436\n296#11,2:451\n2199#11:455\n2200#11:469\n85#12:437\n85#12:438\n85#12:439\n85#12:440\n85#12:441\n85#12:442\n117#12,2:443\n85#12:445\n117#12,2:446\n85#12:448\n117#12,2:449\n169#13,13:456\n*S KotlinDebug\n*F\n+ 1 DesktopSettingsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/DesktopSettingsScreenKt\n*L\n58#1:238\n85#1:275\n61#1:239,6\n62#1:245,6\n63#1:251,6\n65#1:257,6\n66#1:263,6\n68#1:269,6\n86#1:276,6\n101#1:283,6\n103#1:289,6\n152#1:295,6\n154#1:333,6\n182#1:339,6\n186#1:345,6\n188#1:351,6\n147#1:301\n147#1:302,9\n147#1:360\n147#1:311,6\n147#1:326,6\n147#1:359\n194#1:369,6\n194#1:384,6\n203#1:403,6\n203#1:418,6\n203#1:427\n194#1:431\n147#1:317,9\n147#1:332\n147#1:357,2\n194#1:375,9\n194#1:390\n203#1:409,9\n203#1:424,3\n194#1:429,2\n198#1:361\n199#1:362\n203#1:391\n170#1:453\n175#1:454\n194#1:363,6\n194#1:432\n203#1:392\n203#1:393,10\n203#1:428\n213#1:433\n215#1:434,2\n213#1:436\n134#1:451,2\n156#1:455\n156#1:469\n53#1:437\n54#1:438\n55#1:439\n56#1:440\n57#1:441\n61#1:442\n61#1:443,2\n62#1:445\n62#1:446,2\n63#1:448\n63#1:449,2\n158#1:456,13\n*E\n"})
public final class DesktopSettingsScreenKt {
    private static final long Danger = ColorKt.Color(4293874512L);

    private static final Unit DesktopSettingsScreen$lambda$26(Function0 $onBack, SettingsViewModel $viewModel, int $$changed, Composer $composer, int $force) {
        DesktopSettingsScreen($onBack, $viewModel, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit SettingsHero$lambda$1(Function0 $onBack, int $$changed, Composer $composer, int $force) {
        SettingsHero($onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final AppSettings DesktopSettingsScreen$lambda$0(State<AppSettings> state) {
        return (AppSettings) state.getValue();
    }

    private static final boolean DesktopSettingsScreen$lambda$1(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final CacheUsage DesktopSettingsScreen$lambda$2(State<CacheUsage> state) {
        return (CacheUsage) state.getValue();
    }

    private static final boolean DesktopSettingsScreen$lambda$3(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final String DesktopSettingsScreen$lambda$4(State<String> state) {
        return (String) state.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0452  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1447243000, startOffset = 2402, endOffset = 8930)
    @Composable
    public static final void DesktopSettingsScreen(Function0<Unit> function0, SettingsViewModel viewModel, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        String str;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        ConfirmContent confirmContent;
        Object obj12;
        Object obj13;
        Object obj14;
        String str2;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer $composer2 = $composer.startRestartGroup(-1447243000);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 32 : 16;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1447243000, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreen (DesktopSettingsScreen.kt:51)");
            }
            State settings$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State canUsePremium$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCanUsePremiumServer(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State cacheUsage$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCacheUsage(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State cacheBusy$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCacheBusy(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State cacheMessage$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCacheMessage(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            CompositionLocal this_$iv = RailFocusKt.getLocalFocusNavigationRail();
            Function0 leaveToRail = (Function0) $composer2.consume(this_$iv);
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            State state = (MutableState) obj;
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            MutableState clearTarget$delegate = (MutableState) obj2;
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            MutableState confirmFocused$delegate = (MutableState) obj3;
            SettingsViewModel settingsViewModel = viewModel;
            boolean invalid$iv = ($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (Function2) new DesktopSettingsScreenKt$DesktopSettingsScreen$1$1(viewModel, null);
                settingsViewModel = settingsViewModel;
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            EffectsKt.LaunchedEffect(settingsViewModel, (Function2) obj4, $composer2, SettingsViewModel.$stable | (14 & ($dirty >> 3)));
            Boolean boolDesktopSettingsScreen$lambda$9 = DesktopSettingsScreen$lambda$9(clearTarget$delegate);
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = (Function2) new DesktopSettingsScreenKt$DesktopSettingsScreen$2$1(confirmFocused$delegate, null);
                boolDesktopSettingsScreen$lambda$9 = boolDesktopSettingsScreen$lambda$9;
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            EffectsKt.LaunchedEffect(boolDesktopSettingsScreen$lambda$9, (Function2) obj5, $composer2, 0);
            boolean invalid$iv2 = ($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changed(viewModel));
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new SettingsCommands(new DesktopSettingsScreenKt$DesktopSettingsScreen$commands$1$1(viewModel), new DesktopSettingsScreenKt$DesktopSettingsScreen$commands$1$2(viewModel), new DesktopSettingsScreenKt$DesktopSettingsScreen$commands$1$3(viewModel), new DesktopSettingsScreenKt$DesktopSettingsScreen$commands$1$4(viewModel), new DesktopSettingsScreenKt$DesktopSettingsScreen$commands$1$5(viewModel), new DesktopSettingsScreenKt$DesktopSettingsScreen$commands$1$6(viewModel), new DesktopSettingsScreenKt$DesktopSettingsScreen$commands$1$7(viewModel), new DesktopSettingsScreenKt$DesktopSettingsScreen$commands$1$8(viewModel), () -> {
                    return DesktopSettingsScreen$lambda$16$0(r10);
                }, () -> {
                    return DesktopSettingsScreen$lambda$16$1(r11);
                }, new DesktopSettingsScreenKt$DesktopSettingsScreen$commands$1$11(viewModel), new DesktopSettingsScreenKt$DesktopSettingsScreen$commands$1$12(viewModel), new DesktopSettingsScreenKt$DesktopSettingsScreen$commands$1$13(viewModel));
                $composer2.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv6;
            }
            SettingsCommands commands = (SettingsCommands) obj6;
            CompositionLocal this_$iv2 = SeasonalBrandingKt.getLocalChristmasSeason();
            boolean showChristmasSettings = ((Boolean) $composer2.consume(this_$iv2)).booleanValue();
            boolean invalid$iv3 = $composer2.changed(DesktopSettingsScreen$lambda$0(settings$delegate)) | $composer2.changed(DesktopSettingsScreen$lambda$1(canUsePremium$delegate)) | $composer2.changed(DesktopSettingsScreen$lambda$2(cacheUsage$delegate)) | $composer2.changed(DesktopSettingsScreen$lambda$3(cacheBusy$delegate)) | $composer2.changed(showChristmasSettings);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv7 == Composer.Companion.getEmpty()) {
                SettingsGroups settingsGroups = SettingsGroups.INSTANCE;
                Object value$iv7 = SettingsGroups.build(new SettingsInput(DesktopSettingsScreen$lambda$0(settings$delegate), DesktopSettingsScreen$lambda$1(canUsePremium$delegate), PlatformHttpClient_desktopKt.getPlatformSupportsAppDoh(), viewModel.getSupportsEpisodeCache(), DesktopSettingsScreen$lambda$2(cacheUsage$delegate), DesktopSettingsScreen$lambda$3(cacheBusy$delegate), showChristmasSettings), commands);
                $composer2.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv7;
            }
            List<SettingsGroup> list = (List) obj7;
            String it = (String) state.getValue();
            if (it == null) {
                str = (String) CollectionsKt.firstOrNull(SettingsNav.INSTANCE.enabledIds(list));
            } else {
                str = SettingsNav.INSTANCE.enabledIds(list).contains(it) ? it : null;
                if (str == null) {
                    str = (String) CollectionsKt.firstOrNull(SettingsNav.INSTANCE.enabledIds(list));
                }
            }
            String activeId = str;
            boolean invalid$iv4 = $composer2.changed(list);
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv8 == Composer.Companion.getEmpty()) {
                int i = 1;
                Object map = new HashMap();
                for (SettingsGroup settingsGroup : list) {
                    i++;
                    Iterator<T> it2 = settingsGroup.getRows().iterator();
                    while (it2.hasNext()) {
                        ((Map) map).put(((SettingRow) it2.next()).getId(), Integer.valueOf(i));
                        i++;
                    }
                    if (settingsGroup.getFooter() != null) {
                        i++;
                    }
                }
                Object value$iv8 = (Map) map;
                $composer2.updateRememberedValue(value$iv8);
                obj8 = value$iv8;
            } else {
                obj8 = it$iv8;
            }
            Map rowIndexes = (Map) obj8;
            String str3 = activeId;
            Map map2 = rowIndexes;
            boolean invalid$iv5 = $composer2.changedInstance(rowIndexes) | $composer2.changed(activeId) | $composer2.changed(listState);
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv9 = (Function2) new DesktopSettingsScreenKt$DesktopSettingsScreen$3$1(rowIndexes, activeId, listState, null);
                str3 = str3;
                map2 = map2;
                $composer2.updateRememberedValue(value$iv9);
                obj9 = value$iv9;
            } else {
                obj9 = it$iv9;
            }
            EffectsKt.LaunchedEffect(str3, map2, (Function2) obj9, $composer2, 0);
            Modifier modifierKeyboardFocusGuard = KeyboardFocusGuardKt.keyboardFocusGuard(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), ColorKt.Color(4278782220L), (Shape) null, 2, (Object) null), DesktopSettingsScreen$lambda$9(clearTarget$delegate), false, $composer2, 6, 2);
            boolean invalid$iv6 = (($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(viewModel))) | $composer2.changedInstance(list) | $composer2.changed(activeId) | $composer2.changed(leaveToRail) | (($dirty & 14) == 4);
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv10 = (KFunction) new DesktopSettingsScreenKt$DesktopSettingsScreen$4$1(list, activeId, leaveToRail, function0, clearTarget$delegate, confirmFocused$delegate, viewModel, state);
                modifierKeyboardFocusGuard = modifierKeyboardFocusGuard;
                $composer2.updateRememberedValue(value$iv10);
                obj10 = value$iv10;
            } else {
                obj10 = it$iv10;
            }
            Modifier modifier$iv = KeyInputModifierKt.onKeyEvent(modifierKeyboardFocusGuard, (KFunction) obj10);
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
            Arrangement.Vertical vertical = null;
            Alignment.Horizontal horizontal = null;
            FlingBehavior flingBehavior = null;
            boolean z2 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv7 = (($dirty & 14) == 4) | $composer2.changedInstance(list) | $composer2.changed(activeId) | (($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv11 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv11 = (v5) -> {
                    return DesktopSettingsScreen$lambda$25$0$0(r0, r1, r2, r3, r4, v5);
                };
                modifierFillMaxSize$default = modifierFillMaxSize$default;
                lazyListState = lazyListState;
                paddingValues = null;
                z = false;
                vertical = null;
                horizontal = null;
                flingBehavior = null;
                z2 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv11);
                obj11 = value$iv11;
            } else {
                obj11 = it$iv11;
            }
            LazyDslKt.LazyColumn(modifierFillMaxSize$default, lazyListState, paddingValues, z, vertical, horizontal, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj11, $composer2, 6, 0, 1020);
            Boolean boolDesktopSettingsScreen$lambda$10 = DesktopSettingsScreen$lambda$9(clearTarget$delegate);
            if (boolDesktopSettingsScreen$lambda$10 != null) {
                boolean zBooleanValue = boolDesktopSettingsScreen$lambda$10.booleanValue();
                ImageVector deleteForever = DeleteForeverKt.getDeleteForever(Icons.Rounded.INSTANCE);
                long j = Danger;
                String str4 = zBooleanValue ? "¿Limpiar caché de episodios?" : "¿Limpiar caché de imágenes?";
                if (zBooleanValue) {
                    str2 = "Se eliminará el vídeo temporal. Al reproducirlo de nuevo se descargará otra vez. Tu cuenta, historial y descargas se conservan.";
                } else {
                    str2 = "Se eliminarán imágenes y miniaturas temporales; volverán a cargarse cuando las necesites. Tu cuenta, historial y descargas se conservan.";
                }
                confirmContent = new ConfirmContent(deleteForever, j, str4, (String) null, str2, "Limpiar", "Cancelar", (byte) 0);
            } else {
                confirmContent = null;
            }
            boolean zDesktopSettingsScreen$lambda$12 = DesktopSettingsScreen$lambda$12(confirmFocused$delegate);
            boolean invalid$iv8 = ($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv12 = $composer2.rememberedValue();
            if (invalid$iv8 || it$iv12 == Composer.Companion.getEmpty()) {
                ConfirmContent confirmContent2 = confirmContent;
                Object it$iv13 = () -> {
                    return DesktopSettingsScreen$lambda$25$1$0(r0, r1);
                };
                confirmContent = confirmContent2;
                zDesktopSettingsScreen$lambda$12 = zDesktopSettingsScreen$lambda$12;
                $composer2.updateRememberedValue(it$iv13);
                obj12 = it$iv13;
            } else {
                obj12 = it$iv12;
            }
            Function0 function1 = (Function0) obj12;
            Object it$iv14 = $composer2.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                ConfirmContent confirmContent3 = confirmContent;
                Object value$iv12 = () -> {
                    return DesktopSettingsScreen$lambda$25$2$0(r0);
                };
                confirmContent = confirmContent3;
                zDesktopSettingsScreen$lambda$12 = zDesktopSettingsScreen$lambda$12;
                function1 = function1;
                $composer2.updateRememberedValue(value$iv12);
                obj13 = value$iv12;
            } else {
                obj13 = it$iv14;
            }
            int i2 = ConfirmContent.$stable;
            DesktopConfirmModalKt.DesktopConfirmModal(confirmContent, zDesktopSettingsScreen$lambda$12, function1, (Function0) obj13, $composer2, 3072);
            String str5 = (String) cacheMessage$delegate.getValue();
            boolean invalid$iv9 = ($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv15 = $composer2.rememberedValue();
            if (invalid$iv9 || it$iv15 == Composer.Companion.getEmpty()) {
                Object value$iv13 = (KFunction) new DesktopSettingsScreenKt$DesktopSettingsScreen$5$5$1(viewModel);
                str5 = str5;
                $composer2.updateRememberedValue(value$iv13);
                obj14 = value$iv13;
            } else {
                obj14 = it$iv15;
            }
            DesktopToastKt.DesktopToast(str5, (KFunction) obj14, null, 0L, null, null, $composer2, 0, 60);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return DesktopSettingsScreen$lambda$26(r1, r2, r3, v3, v4);
            });
        }
    }

    private static final String DesktopSettingsScreen$lambda$6(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final Boolean DesktopSettingsScreen$lambda$9(MutableState<Boolean> mutableState) {
        return (Boolean) ((State) mutableState).getValue();
    }

    private static final boolean DesktopSettingsScreen$lambda$12(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DesktopSettingsScreen$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Unit DesktopSettingsScreen$lambda$16$0(MutableState $clearTarget$delegate) {
        $clearTarget$delegate.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSettingsScreen$lambda$16$1(MutableState $clearTarget$delegate) {
        $clearTarget$delegate.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void DesktopSettingsScreen$activate(SettingRow row) throws NoWhenBranchMatchedException {
        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), SettingRow.Toggle.class, SettingRow.Choice.class, SettingRow.Action.class).dynamicInvoker().invoke(row, 0) /* invoke-custom */) {
            case 0:
                ((SettingRow.Toggle) row).getOnChange().invoke(Boolean.valueOf(!((SettingRow.Toggle) row).getChecked()));
                return;
            case 1:
                Function1<Integer, Unit> onSelect = ((SettingRow.Choice) row).getOnSelect();
                SettingsNav settingsNav = SettingsNav.INSTANCE;
                onSelect.invoke(Integer.valueOf(SettingsNav.cycled((SettingRow.Choice) row, 1)));
                return;
            case 2:
                ((SettingRow.Action) row).getOnRun().invoke();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final boolean DesktopSettingsScreen$handleConfirm(MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, SettingsViewModel $viewModel, Object event) {
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (!Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getTab-EK5gGoQ())) {
            if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                if (DesktopSettingsScreen$lambda$12(mutableState)) {
                    Boolean boolDesktopSettingsScreen$lambda$9 = DesktopSettingsScreen$lambda$9(mutableState2);
                    if (boolDesktopSettingsScreen$lambda$9 != null) {
                        if (boolDesktopSettingsScreen$lambda$9.booleanValue()) {
                            $viewModel.clearEpisodeCache();
                        } else {
                            $viewModel.clearAppCache();
                        }
                    }
                }
                mutableState2.setValue(null);
                return true;
            }
            if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                return true;
            }
            mutableState2.setValue(null);
            return true;
        }
        DesktopSettingsScreen$lambda$13(mutableState, !DesktopSettingsScreen$lambda$12(mutableState));
        return true;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 317797671, startOffset = 7315, endOffset = 7339)
    @Composable
    private static final Unit DesktopSettingsScreen$lambda$25$0$0$0(Function0 $onBack, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(317797671, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopSettingsScreen.kt:154)");
            }
            SettingsHero($onBack, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSettingsScreen$lambda$25$0$0(List $groups, Function0 $onBack, final String $activeId, final MutableState $focusedId$delegate, SettingsViewModel $viewModel, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default($this$LazyColumn, "hero", (Object) null, ComposableLambdaKt.composableLambdaInstance(317797671, true, (v1, v2, v3) -> {
            return DesktopSettingsScreen$lambda$25$0$0$0(r5, v1, v2, v3);
        }), 2, (Object) null);
        Iterator it = $groups.iterator();
        while (it.hasNext()) {
            SettingsGroup group = (SettingsGroup) it.next();
            LazyListScope.item$default($this$LazyColumn, "group-" + group.getTitle(), (Object) null, ComposableLambdaKt.composableLambdaInstance(-1816337790, true, (v1, v2, v3) -> {
                return DesktopSettingsScreen$lambda$25$0$0$1$0(r5, v1, v2, v3);
            }), 2, (Object) null);
            final List<SettingRow> rows = group.getRows();
            final Function1 key$iv = DesktopSettingsScreenKt::DesktopSettingsScreen$lambda$25$0$0$1$1;
            final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreenKt$DesktopSettingsScreen$lambda$25$0$0$1$$inlined$items$default$1
                private static Void invoke$177114cc() {
                    return null;
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return null;
                }
            };
            $this$LazyColumn.items(rows.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreenKt$DesktopSettingsScreen$lambda$25$0$0$1$$inlined$items$default$2
                private Object invoke(int index) {
                    return key$iv.invoke(rows.get(index));
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return key$iv.invoke(rows.get(((Number) p1).intValue()));
                }
            } : null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreenKt$DesktopSettingsScreen$lambda$25$0$0$1$$inlined$items$default$3
                private Object invoke(int index) {
                    return contentType$iv.invoke(rows.get(index));
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return contentType$iv.invoke(rows.get(((Number) p1).intValue()));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreenKt$DesktopSettingsScreen$lambda$25$0$0$1$$inlined$items$default$4
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @FunctionKeyMeta(key = 802480018, startOffset = 8961, endOffset = 8999)
                @Composable
                private void invoke(LazyItemScope $this$items, int it2, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
                    Object obj;
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed($this$items) ? 4 : 2;
                    }
                    if (($changed & 48) == 0) {
                        $dirty |= $composer.changed(it2) ? 32 : 16;
                    }
                    if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                    }
                    int $changed2 = 14 & $dirty;
                    SettingRow row = (SettingRow) rows.get(it2);
                    $composer.startReplaceGroup(1619676902);
                    SettingRow settingRow = row;
                    boolean zAreEqual = Intrinsics.areEqual(settingRow.getId(), $activeId);
                    boolean invalid$iv = ((($changed2 & 112) ^ 48) > 32 && $composer.changedInstance(row)) || ($changed2 & 48) == 32;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = (Function0) new DesktopSettingsScreenKt$DesktopSettingsScreen$5$1$1$2$3$1$1(row, $focusedId$delegate);
                        settingRow = settingRow;
                        zAreEqual = zAreEqual;
                        $composer.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    SettingsRowViewsKt.SettingsRowView(settingRow, zAreEqual, (Function0) obj, $composer, 14 & ($changed2 >> 3));
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) throws NoWhenBranchMatchedException {
                    Object obj;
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
                        Object obj2 = rows.get(iIntValue);
                        int i2 = 14 & i;
                        SettingRow settingRow = (SettingRow) obj2;
                        composer.startReplaceGroup(1619676902);
                        SettingRow settingRow2 = settingRow;
                        boolean zAreEqual = Intrinsics.areEqual(settingRow2.getId(), $activeId);
                        boolean z = (((i2 & 112) ^ 48) > 32 && composer.changedInstance(settingRow)) || (i2 & 48) == 32;
                        Object objRememberedValue = composer.rememberedValue();
                        if (z || objRememberedValue == Composer.Companion.getEmpty()) {
                            DesktopSettingsScreenKt$DesktopSettingsScreen$5$1$1$2$3$1$1 desktopSettingsScreenKt$DesktopSettingsScreen$5$1$1$2$3$1$1 = new DesktopSettingsScreenKt$DesktopSettingsScreen$5$1$1$2$3$1$1(settingRow, $focusedId$delegate);
                            settingRow2 = settingRow2;
                            zAreEqual = zAreEqual;
                            composer.updateRememberedValue(desktopSettingsScreenKt$DesktopSettingsScreen$5$1$1$2$3$1$1);
                            obj = desktopSettingsScreenKt$DesktopSettingsScreen$5$1$1$2$3$1$1;
                        } else {
                            obj = objRememberedValue;
                        }
                        SettingsRowViewsKt.SettingsRowView(settingRow2, zAreEqual, (Function0) obj, composer, 14 & (i2 >> 3));
                        composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    return Unit.INSTANCE;
                }
            }));
            String footer = group.getFooter();
            if (footer != null) {
                LazyListScope.item$default($this$LazyColumn, "footer-" + group.getTitle(), (Object) null, ComposableLambdaKt.composableLambdaInstance(892216226, true, (v1, v2, v3) -> {
                    return DesktopSettingsScreen$lambda$25$0$0$1$3$0(r5, v1, v2, v3);
                }), 2, (Object) null);
            }
        }
        LazyListScope.item$default($this$LazyColumn, "version", (Object) null, ComposableLambdaKt.composableLambdaInstance(-70036784, true, (v1, v2, v3) -> {
            return DesktopSettingsScreen$lambda$25$0$0$2(r5, v1, v2, v3);
        }), 2, (Object) null);
        ComposableSingletons$DesktopSettingsScreenKt composableSingletons$DesktopSettingsScreenKt = ComposableSingletons$DesktopSettingsScreenKt.INSTANCE;
        LazyListScope.item$default($this$LazyColumn, "end", (Object) null, ComposableSingletons$DesktopSettingsScreenKt.lambda$180064495, 2, (Object) null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1816337790, startOffset = 7429, endOffset = 7459)
    @Composable
    private static final Unit DesktopSettingsScreen$lambda$25$0$0$1$0(SettingsGroup $group, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1816337790, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopSettingsScreen.kt:156)");
            }
            SettingsRowViewsKt.SettingsGroupHeader($group, $composer, SettingsGroup.$stable);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Object DesktopSettingsScreen$lambda$25$0$0$1$1(SettingRow it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 892216226, startOffset = 7940, endOffset = 8124)
    @Composable
    private static final Unit DesktopSettingsScreen$lambda$25$0$0$1$3$0(String $footer, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(892216226, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopSettingsScreen.kt:169)");
            }
            TextKt.Text-Nvy7gAk($footer, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(44.0f), Dp.constructor-impl(8.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 25008, 0, 262120);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -70036784, startOffset = 8191, endOffset = 8388)
    @Composable
    private static final Unit DesktopSettingsScreen$lambda$25$0$0$2(SettingsViewModel $viewModel, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-70036784, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopSettingsScreen.kt:174)");
            }
            TextKt.Text-Nvy7gAk("Versión " + $viewModel.getAppVersion(), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(44.0f), Dp.constructor-impl(28.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 25008, 0, 262120);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSettingsScreen$lambda$25$1$0(MutableState $clearTarget$delegate, SettingsViewModel $viewModel) {
        Boolean boolDesktopSettingsScreen$lambda$9 = DesktopSettingsScreen$lambda$9($clearTarget$delegate);
        if (boolDesktopSettingsScreen$lambda$9 != null) {
            if (boolDesktopSettingsScreen$lambda$9.booleanValue()) {
                $viewModel.clearEpisodeCache();
            } else {
                $viewModel.clearAppCache();
            }
        }
        $clearTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSettingsScreen$lambda$25$2$0(MutableState $clearTarget$delegate) {
        $clearTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -271839391, startOffset = 8952, endOffset = 9768)
    @Composable
    private static final void SettingsHero(Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-271839391);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-271839391, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SettingsHero (DesktopSettingsScreen.kt:192)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4280230704L)), Color.box-impl(ColorKt.Color(4278782220L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(40.0f), Dp.constructor-impl(26.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(18.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            DesktopScreenControlsKt.m968ControlChipRFMEUTM("Volver", function0, null, ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Esc", false, 0L, $composer2, 24582 | (112 & ($dirty << 3)), 100);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
            Modifier modifier$iv2 = Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Ajustes", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(38), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
            TextKt.Text-Nvy7gAk("↑↓ para moverte · ↵ para cambiar · ←→ para elegir valores", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return SettingsHero$lambda$1(r1, r2, v2, v3);
            });
        }
    }

    private static final Map<String, Integer> lazyIndexes(List<SettingsGroup> list) {
        int index = 1;
        HashMap result = new HashMap();
        for (SettingsGroup group : list) {
            index++;
            for (SettingRow row : group.getRows()) {
                result.put(row.getId(), Integer.valueOf(index));
                index++;
            }
            if (group.getFooter() != null) {
                index++;
            }
        }
        return result;
    }

    private static final ConfirmContent clearContent(boolean episodes) {
        String str;
        ImageVector deleteForever = DeleteForeverKt.getDeleteForever(Icons.Rounded.INSTANCE);
        long j = Danger;
        String str2 = episodes ? "¿Limpiar caché de episodios?" : "¿Limpiar caché de imágenes?";
        if (episodes) {
            str = "Se eliminará el vídeo temporal. Al reproducirlo de nuevo se descargará otra vez. Tu cuenta, historial y descargas se conservan.";
        } else {
            str = "Se eliminarán imágenes y miniaturas temporales; volverán a cargarse cuando las necesites. Tu cuenta, historial y descargas se conservan.";
        }
        return new ConfirmContent(deleteForever, j, str2, (String) null, str, "Limpiar", "Cancelar", (byte) 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final boolean DesktopSettingsScreen$handleKey(List<SettingsGroup> list, String activeId, Function0<Unit> function0, Function0<Unit> function1, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, SettingsViewModel $viewModel, MutableState<String> mutableState3, Object event) throws NoWhenBranchMatchedException {
        Object obj;
        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
            return false;
        }
        if (DesktopSettingsScreen$lambda$9(mutableState) != null) {
            long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
            if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getTab-EK5gGoQ())) {
                DesktopSettingsScreen$lambda$13(mutableState2, !DesktopSettingsScreen$lambda$12(mutableState2));
                return true;
            }
            if (!Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                    return true;
                }
                mutableState.setValue(null);
                return true;
            }
            if (DesktopSettingsScreen$lambda$12(mutableState2)) {
                Boolean boolDesktopSettingsScreen$lambda$9 = DesktopSettingsScreen$lambda$9(mutableState);
                if (boolDesktopSettingsScreen$lambda$9 != null) {
                    if (boolDesktopSettingsScreen$lambda$9.booleanValue()) {
                        $viewModel.clearEpisodeCache();
                    } else {
                        $viewModel.clearAppCache();
                    }
                }
            }
            mutableState.setValue(null);
            return true;
        }
        SettingsNav settingsNav = SettingsNav.INSTANCE;
        Iterator<T> it = SettingsNav.flat(list).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            Object element$iv = it.next();
            if (Intrinsics.areEqual(((SettingRow) element$iv).getId(), activeId)) {
                obj = element$iv;
                break;
            }
        }
        SettingRow row = (SettingRow) obj;
        long j2 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j2, Key.Companion.getDirectionUp-EK5gGoQ())) {
            mutableState3.setValue(SettingsNav.INSTANCE.step(list, activeId, -1));
            return true;
        }
        if (Key.equals-impl0(j2, Key.Companion.getDirectionDown-EK5gGoQ())) {
            mutableState3.setValue(SettingsNav.INSTANCE.step(list, activeId, 1));
            return true;
        }
        if (Key.equals-impl0(j2, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (!(row instanceof SettingRow.Choice)) {
                function0.invoke();
                return true;
            }
            Function1<Integer, Unit> onSelect = ((SettingRow.Choice) row).getOnSelect();
            SettingsNav settingsNav2 = SettingsNav.INSTANCE;
            onSelect.invoke(Integer.valueOf(SettingsNav.cycled((SettingRow.Choice) row, -1)));
            return true;
        }
        if (Key.equals-impl0(j2, Key.Companion.getDirectionRight-EK5gGoQ())) {
            if (!(row instanceof SettingRow.Choice)) {
                return true;
            }
            Function1<Integer, Unit> onSelect2 = ((SettingRow.Choice) row).getOnSelect();
            SettingsNav settingsNav3 = SettingsNav.INSTANCE;
            onSelect2.invoke(Integer.valueOf(SettingsNav.cycled((SettingRow.Choice) row, 1)));
            return true;
        }
        if (Key.equals-impl0(j2, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j2, Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0(j2, Key.Companion.getSpacebar-EK5gGoQ())) {
            if (row == null) {
                return true;
            }
            DesktopSettingsScreen$activate(row);
            return true;
        }
        if (!Key.equals-impl0(j2, Key.Companion.getEscape-EK5gGoQ()) && !Key.equals-impl0(j2, Key.Companion.getBackspace-EK5gGoQ())) {
            return false;
        }
        function1.invoke();
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final /* synthetic */ boolean access$DesktopSettingsScreen$handleKey(List groups, String activeId, Function0 leaveToRail, Function0 $onBack, MutableState clearTarget$delegate, MutableState confirmFocused$delegate, SettingsViewModel $viewModel, MutableState focusedId$delegate, Object event) throws NoWhenBranchMatchedException {
        Object obj;
        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
            return false;
        }
        if (DesktopSettingsScreen$lambda$9(clearTarget$delegate) != null) {
            long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
            if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getTab-EK5gGoQ())) {
                DesktopSettingsScreen$lambda$13(confirmFocused$delegate, !DesktopSettingsScreen$lambda$12(confirmFocused$delegate));
                return true;
            }
            if (!Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                    return true;
                }
                clearTarget$delegate.setValue(null);
                return true;
            }
            if (DesktopSettingsScreen$lambda$12(confirmFocused$delegate)) {
                Boolean boolDesktopSettingsScreen$lambda$9 = DesktopSettingsScreen$lambda$9(clearTarget$delegate);
                if (boolDesktopSettingsScreen$lambda$9 != null) {
                    if (boolDesktopSettingsScreen$lambda$9.booleanValue()) {
                        $viewModel.clearEpisodeCache();
                    } else {
                        $viewModel.clearAppCache();
                    }
                }
            }
            clearTarget$delegate.setValue(null);
            return true;
        }
        SettingsNav settingsNav = SettingsNav.INSTANCE;
        Iterator<T> it = SettingsNav.flat(groups).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((SettingRow) next).getId(), activeId)) {
                obj = next;
                break;
            }
        }
        SettingRow settingRow = (SettingRow) obj;
        long j2 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j2, Key.Companion.getDirectionUp-EK5gGoQ())) {
            focusedId$delegate.setValue(SettingsNav.INSTANCE.step(groups, activeId, -1));
            return true;
        }
        if (Key.equals-impl0(j2, Key.Companion.getDirectionDown-EK5gGoQ())) {
            focusedId$delegate.setValue(SettingsNav.INSTANCE.step(groups, activeId, 1));
            return true;
        }
        if (Key.equals-impl0(j2, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (!(settingRow instanceof SettingRow.Choice)) {
                leaveToRail.invoke();
                return true;
            }
            Function1<Integer, Unit> onSelect = ((SettingRow.Choice) settingRow).getOnSelect();
            SettingsNav settingsNav2 = SettingsNav.INSTANCE;
            onSelect.invoke(Integer.valueOf(SettingsNav.cycled((SettingRow.Choice) settingRow, -1)));
            return true;
        }
        if (Key.equals-impl0(j2, Key.Companion.getDirectionRight-EK5gGoQ())) {
            if (!(settingRow instanceof SettingRow.Choice)) {
                return true;
            }
            Function1<Integer, Unit> onSelect2 = ((SettingRow.Choice) settingRow).getOnSelect();
            SettingsNav settingsNav3 = SettingsNav.INSTANCE;
            onSelect2.invoke(Integer.valueOf(SettingsNav.cycled((SettingRow.Choice) settingRow, 1)));
            return true;
        }
        if (Key.equals-impl0(j2, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j2, Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0(j2, Key.Companion.getSpacebar-EK5gGoQ())) {
            if (settingRow == null) {
                return true;
            }
            DesktopSettingsScreen$activate(settingRow);
            return true;
        }
        if (!Key.equals-impl0(j2, Key.Companion.getEscape-EK5gGoQ()) && !Key.equals-impl0(j2, Key.Companion.getBackspace-EK5gGoQ())) {
            return false;
        }
        $onBack.invoke();
        return true;
    }
}
