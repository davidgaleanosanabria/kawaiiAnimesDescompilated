/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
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
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListItemInfo
 *  androidx.compose.foundation.lazy.LazyListLayoutInfo
 *  androidx.compose.foundation.lazy.LazyListScope
 *  androidx.compose.foundation.lazy.LazyListState
 *  androidx.compose.foundation.lazy.LazyListStateKt
 *  androidx.compose.material.icons.Icons$AutoMirrored$Rounded
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.automirrored.rounded.ArrowBackKt
 *  androidx.compose.material.icons.rounded.DeleteForeverKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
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
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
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
 *  kotlin.jvm.internal.Intrinsics$Kotlin
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KFunction
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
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
import com.darkdeveloper.kawaiianimes.ui.settings.ComposableSingletons$DesktopSettingsScreenKt;
import com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreenKt$DesktopSettingsScreen$lambda$25$0$0$1$;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingRow;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsCommands;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsGroup;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsGroups;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsInput;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsNav;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsRowViewsKt;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel;
import java.lang.runtime.SwitchBootstraps;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a5\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\t\u001a-\u0010\u000e\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\u000f\u001a\"\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002\u001a\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u00a8\u0006\u001b\u00b2\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001e\u001a\u00020\u001aX\u008a\u0084\u0002\u00b2\u0006\f\u0010\u001f\u001a\u0004\u0018\u00010 X\u008a\u0084\u0002\u00b2\u0006\n\u0010!\u001a\u00020\u001aX\u008a\u0084\u0002\u00b2\u0006\f\u0010\"\u001a\u0004\u0018\u00010\u0012X\u008a\u0084\u0002\u00b2\u0006\f\u0010#\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002\u00b2\u0006\f\u0010$\u001a\u0004\u0018\u00010\u001aX\u008a\u008e\u0002\u00b2\u0006\n\u0010%\u001a\u00020\u001aX\u008a\u008e\u0002"}, d2={"Danger", "Landroidx/compose/ui/graphics/Color;", "J", "DesktopSettingsScreen", "", "onBack", "Lkotlin/Function0;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel;", "(Lkotlin/jvm/functions/Function0;Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SettingsHero", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "lazyIndexes", "", "", "", "groups", "", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroup;", "clearContent", "Lcom/darkdeveloper/kawaiianimes/ui/components/ConfirmContent;", "episodes", "", "KawaiiAnimesKMP:composeApp", "settings", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "canUsePremium", "cacheUsage", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheUsage;", "cacheBusy", "cacheMessage", "focusedId", "clearTarget", "confirmFocused"})
@SourceDebugExtension(value={"SMAP\nDesktopSettingsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSettingsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/DesktopSettingsScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,237:1\n75#2:238\n75#2:275\n1047#3,6:239\n1047#3,6:245\n1047#3,6:251\n1047#3,6:257\n1047#3,6:263\n1047#3,6:269\n1047#3,6:276\n1047#3,6:283\n1047#3,6:289\n1047#3,6:295\n1047#3,6:333\n1047#3,6:339\n1047#3,6:345\n1047#3,6:351\n1#4:282\n70#5:301\n67#5,9:302\n77#5:360\n81#6,6:311\n88#6,6:326\n96#6:359\n81#6,6:369\n88#6,6:384\n81#6,6:403\n88#6,6:418\n96#6:427\n96#6:431\n402#7,9:317\n411#7:332\n412#7,2:357\n402#7,9:375\n411#7:390\n402#7,9:409\n411#7,3:424\n412#7,2:429\n142#8:361\n142#8:362\n142#8:391\n142#8:453\n142#8:454\n99#9,6:363\n106#9:432\n87#10:392\n83#10,10:393\n94#10:428\n2199#11:433\n2199#11,2:434\n2200#11:436\n296#11,2:451\n2199#11:455\n2200#11:469\n85#12:437\n85#12:438\n85#12:439\n85#12:440\n85#12:441\n85#12:442\n117#12,2:443\n85#12:445\n117#12,2:446\n85#12:448\n117#12,2:449\n169#13,13:456\n*S KotlinDebug\n*F\n+ 1 DesktopSettingsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/DesktopSettingsScreenKt\n*L\n58#1:238\n85#1:275\n61#1:239,6\n62#1:245,6\n63#1:251,6\n65#1:257,6\n66#1:263,6\n68#1:269,6\n86#1:276,6\n101#1:283,6\n103#1:289,6\n152#1:295,6\n154#1:333,6\n182#1:339,6\n186#1:345,6\n188#1:351,6\n147#1:301\n147#1:302,9\n147#1:360\n147#1:311,6\n147#1:326,6\n147#1:359\n194#1:369,6\n194#1:384,6\n203#1:403,6\n203#1:418,6\n203#1:427\n194#1:431\n147#1:317,9\n147#1:332\n147#1:357,2\n194#1:375,9\n194#1:390\n203#1:409,9\n203#1:424,3\n194#1:429,2\n198#1:361\n199#1:362\n203#1:391\n170#1:453\n175#1:454\n194#1:363,6\n194#1:432\n203#1:392\n203#1:393,10\n203#1:428\n213#1:433\n215#1:434,2\n213#1:436\n134#1:451,2\n156#1:455\n156#1:469\n53#1:437\n54#1:438\n55#1:439\n56#1:440\n57#1:441\n61#1:442\n61#1:443,2\n62#1:445\n62#1:446,2\n63#1:448\n63#1:449,2\n158#1:456,13\n*E\n"})
public final class DesktopSettingsScreenKt {
    private static final long Danger = ColorKt.Color((long)4293874512L);

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1447243000, startOffset=2402, endOffset=8930)
    public static final void DesktopSettingsScreen(Function0<Unit> onBack, SettingsViewModel viewModel, Composer $composer, int $changed) {
        void var2_2;
        block47: {
            block44: {
                Object object;
                Object object2;
                Function0 value$iv9;
                Object object3;
                void $this$cache$iv;
                ConfirmContent confirmContent;
                Object object4;
                void $this$cache$iv22;
                void $composer2;
                void measurePolicy$iv$iv;
                void modifier$iv$iv;
                void modifier$iv;
                Object object5;
                Object object6;
                Object object7;
                Object value$iv2;
                Composer $this$cache$iv3;
                String string2;
                List groups;
                Object value$iv3;
                MutableState confirmFocused$delegate;
                MutableState clearTarget$delegate;
                MutableState focusedId$delegate;
                LazyListState listState;
                Function0 leaveToRail;
                Object object8;
                State cacheMessage$delegate;
                Object canUsePremium$delegate;
                Object settings$delegate;
                int $dirty;
                block46: {
                    block45: {
                        List<SettingsGroup> list;
                        void $this$cache$iv4;
                        void this_$iv;
                        Object object9;
                        Object value$iv4;
                        CompositionLocal $this$cache$iv5;
                        Object object10;
                        Object object11;
                        Object value$iv5;
                        Object object12;
                        Object value$iv3222;
                        Object object13;
                        MutableState mutableState;
                        Object object14;
                        void this_$iv2;
                        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
                        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
                        $composer = $composer.startRestartGroup(-1447243000);
                        $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer.changedInstance(onBack) ? 4 : 2;
                        }
                        if (($changed & 0x30) == 0) {
                            $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 32 : 16;
                        }
                        if (!$composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) break block44;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart((int)-1447243000, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreen (DesktopSettingsScreen.kt:51)");
                        }
                        settings$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), null, null, null, (Composer)$composer, (int)0, (int)7);
                        canUsePremium$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCanUsePremiumServer(), null, null, null, (Composer)$composer, (int)0, (int)7);
                        State cacheUsage$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCacheUsage(), null, null, null, (Composer)$composer, (int)0, (int)7);
                        State cacheBusy$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCacheBusy(), null, null, null, (Composer)$composer, (int)0, (int)7);
                        cacheMessage$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCacheMessage(), null, null, null, (Composer)$composer, (int)0, (int)7);
                        object8 = (CompositionLocal)RailFocusKt.getLocalFocusNavigationRail();
                        Composer composer = $composer;
                        Object object15 = composer.consume((CompositionLocal)this_$iv2);
                        leaveToRail = (Function0)object15;
                        listState = LazyListStateKt.rememberLazyListState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
                        Composer $this$cache$iv6 = $composer;
                        Object it$iv = $this$cache$iv6.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            MutableState value$iv6 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                            $this$cache$iv6.updateRememberedValue((Object)value$iv6);
                            object14 = value$iv6;
                        } else {
                            object14 = it$iv;
                        }
                        focusedId$delegate = mutableState = (MutableState)object14;
                        Object $this$cache$iv7 = $composer;
                        Object it$iv2 = $this$cache$iv7.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            MutableState value$iv7 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                            $this$cache$iv7.updateRememberedValue((Object)value$iv7);
                            object13 = value$iv7;
                        } else {
                            object13 = it$iv2;
                        }
                        $this$cache$iv6 = (MutableState)object13;
                        clearTarget$delegate = $this$cache$iv6;
                        Object $this$cache$iv8 = $composer;
                        Object it$iv3 = $this$cache$iv8.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            value$iv3222 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                            $this$cache$iv8.updateRememberedValue(value$iv3222);
                            object12 = value$iv3222;
                        } else {
                            object12 = it$iv3;
                        }
                        $this$cache$iv7 = (MutableState)object12;
                        confirmFocused$delegate = $this$cache$iv7;
                        SettingsViewModel settingsViewModel = viewModel;
                        $this$cache$iv8 = $composer;
                        boolean invalid$iv22 = ($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)viewModel);
                        it$iv3 = $this$cache$iv8.rememberedValue();
                        if (invalid$iv22 || it$iv3 == Composer.Companion.getEmpty()) {
                            $this$cache$iv7 = settingsViewModel;
                            settingsViewModel = $this$cache$iv7;
                            value$iv5 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(viewModel, null){
                                private int label;
                                private /* synthetic */ SettingsViewModel $viewModel;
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
                                    this.$viewModel.refreshCacheUsage();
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
                            $this$cache$iv8.updateRememberedValue(value$iv5);
                            object11 = value$iv5;
                        } else {
                            object11 = it$iv3;
                        }
                        value$iv5 = (Function2)object11;
                        EffectsKt.LaunchedEffect((Object)((Object)settingsViewModel), (Function2)value$iv5, (Composer)$composer, (int)(SettingsViewModel.$stable | 0xE & $dirty >> 3));
                        Boolean bl = DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$9((MutableState<Boolean>)clearTarget$delegate);
                        $this$cache$iv8 = $composer;
                        it$iv3 = $this$cache$iv8.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            value$iv5 = bl;
                            bl = value$iv5;
                            value$iv5 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((MutableState<Boolean>)confirmFocused$delegate, null){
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
                                    DesktopSettingsScreenKt.access$DesktopSettingsScreen$lambda$13(this.$confirmFocused$delegate, false);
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
                            $this$cache$iv8.updateRememberedValue(value$iv5);
                            object10 = value$iv5;
                        } else {
                            object10 = it$iv3;
                        }
                        value$iv5 = (Function2)object10;
                        EffectsKt.LaunchedEffect((Object)bl, (Function2)value$iv5, (Composer)$composer, (int)0);
                        Composer invalid$iv22 = $composer;
                        boolean invalid$iv32 = ($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changed((Object)viewModel);
                        Object it$iv4 = $this$cache$iv5.rememberedValue();
                        if (invalid$iv32 || it$iv4 == Composer.Companion.getEmpty()) {
                            value$iv4 = new SettingsCommands((Function1<? super Boolean, Unit>)((Function1)new Function1<Boolean, Unit>(viewModel){
                                {
                                    void var1_1;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private void invoke(boolean p0) {
                                    void var1_1;
                                    ((SettingsViewModel)((Object)((CallableReference)this).receiver)).setAutoPlayNextEpisode((boolean)var1_1);
                                }
                            }), (Function1<? super Boolean, Unit>)((Function1)new Function1<Boolean, Unit>(viewModel){
                                {
                                    void var1_1;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private void invoke(boolean p0) {
                                    void var1_1;
                                    ((SettingsViewModel)((Object)((CallableReference)this).receiver)).setShowCountdownOverlay((boolean)var1_1);
                                }
                            }), (Function1<? super Integer, Unit>)((Function1)new Function1<Integer, Unit>(viewModel){
                                {
                                    void var1_1;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private void invoke(int p0) {
                                    void var1_1;
                                    ((SettingsViewModel)((Object)((CallableReference)this).receiver)).setCountdownDuration((int)var1_1);
                                }
                            }), (Function1<? super String, Unit>)((Function1)new Function1<String, Unit>(viewModel){
                                {
                                    void var1_1;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private void invoke(String p0) {
                                    void var1_1;
                                    Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                                    ((SettingsViewModel)((Object)((CallableReference)this).receiver)).setPreferredServer((String)var1_1);
                                }
                            }), (Function1<? super String, Unit>)((Function1)new Function1<String, Unit>(viewModel){
                                {
                                    void var1_1;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private void invoke(String p0) {
                                    void var1_1;
                                    Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                                    ((SettingsViewModel)((Object)((CallableReference)this).receiver)).setPreferredLanguage((String)var1_1);
                                }
                            }), (Function1<? super Boolean, Unit>)((Function1)new Function1<Boolean, Unit>(viewModel){
                                {
                                    void var1_1;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private void invoke(boolean p0) {
                                    void var1_1;
                                    ((SettingsViewModel)((Object)((CallableReference)this).receiver)).setEnableDoH((boolean)var1_1);
                                }
                            }), (Function1<? super String, Unit>)((Function1)new Function1<String, Unit>(viewModel){
                                {
                                    void var1_1;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private void invoke(String p0) {
                                    void var1_1;
                                    Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                                    ((SettingsViewModel)((Object)((CallableReference)this).receiver)).setDnsProvider((String)var1_1);
                                }
                            }), (Function1<? super Integer, Unit>)((Function1)new Function1<Integer, Unit>(viewModel){
                                {
                                    void var1_1;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private void invoke(int p0) {
                                    void var1_1;
                                    ((SettingsViewModel)((Object)((CallableReference)this).receiver)).setTotalCacheSize((int)var1_1);
                                }
                            }), (Function0<Unit>)((Function0)() -> DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$16$0(clearTarget$delegate)), (Function0<Unit>)((Function0)() -> DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$16$1(clearTarget$delegate)), (Function1<? super Boolean, Unit>)((Function1)new Function1<Boolean, Unit>(viewModel){
                                {
                                    void var1_1;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private void invoke(boolean p0) {
                                    void var1_1;
                                    ((SettingsViewModel)((Object)((CallableReference)this).receiver)).setChristmasEffectsEnabled((boolean)var1_1);
                                }
                            }), (Function1<? super Boolean, Unit>)((Function1)new Function1<Boolean, Unit>(viewModel){
                                {
                                    void var1_1;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private void invoke(boolean p0) {
                                    void var1_1;
                                    ((SettingsViewModel)((Object)((CallableReference)this).receiver)).setChristmasSnowAnimated((boolean)var1_1);
                                }
                            }), (Function1<? super Boolean, Unit>)((Function1)new Function1<Boolean, Unit>(viewModel){
                                {
                                    void var1_1;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private void invoke(boolean p0) {
                                    void var1_1;
                                    ((SettingsViewModel)((Object)((CallableReference)this).receiver)).setShowBibleVerses((boolean)var1_1);
                                }
                            }));
                            $this$cache$iv5.updateRememberedValue(value$iv4);
                            object9 = value$iv4;
                        } else {
                            object9 = it$iv4;
                        }
                        $this$cache$iv8 = (SettingsCommands)object9;
                        Object commands2 = $this$cache$iv8;
                        $this$cache$iv5 = (CompositionLocal)SeasonalBrandingKt.getLocalChristmasSeason();
                        Object invalid$iv32 = $composer;
                        value$iv3222 = invalid$iv32.consume((CompositionLocal)this_$iv);
                        boolean showChristmasSettings = (Boolean)value$iv3222;
                        invalid$iv32 = DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$0((State<AppSettings>)settings$delegate);
                        boolean it$iv22 = DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$1((State<Boolean>)canUsePremium$delegate);
                        it$iv4 = DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$2((State<CacheUsage>)cacheUsage$delegate);
                        boolean value$iv3222 = DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$3((State<Boolean>)cacheBusy$delegate);
                        value$iv4 = $composer;
                        boolean invalid$iv = $composer.changed(invalid$iv32) | $composer.changed(it$iv22) | $composer.changed(it$iv4) | $composer.changed(value$iv3222) | $composer.changed(showChristmasSettings);
                        List<SettingsGroup> it$iv32 = $this$cache$iv4.rememberedValue();
                        if (invalid$iv || it$iv32 == Composer.Companion.getEmpty()) {
                            value$iv3 = SettingsGroups.build(new SettingsInput(DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$0((State<AppSettings>)settings$delegate), DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$1((State<Boolean>)canUsePremium$delegate), PlatformHttpClient_desktopKt.getPlatformSupportsAppDoh(), viewModel.getSupportsEpisodeCache(), DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$2((State<CacheUsage>)cacheUsage$delegate), DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$3((State<Boolean>)cacheBusy$delegate), showChristmasSettings), (SettingsCommands)commands2);
                            $this$cache$iv4.updateRememberedValue(value$iv3);
                            list = value$iv3;
                        } else {
                            list = it$iv32;
                        }
                        commands2 = list;
                        groups = commands2;
                        canUsePremium$delegate = focusedId$delegate;
                        cacheBusy$delegate = (State)canUsePremium$delegate;
                        string2 = (String)cacheBusy$delegate.getValue();
                        if (string2 == null) break block45;
                        String value$iv3222 = string2;
                        String it = string2;
                        string2 = SettingsNav.INSTANCE.enabledIds(groups).contains(it) ? value$iv3222 : null;
                        if (string2 != null) break block46;
                    }
                    string2 = (String)CollectionsKt.firstOrNull(SettingsNav.INSTANCE.enabledIds(groups));
                }
                String activeId = string2;
                Composer value$iv3222 = $composer;
                boolean invalid$iv2 = $composer.changed((Object)groups);
                Object it$iv = $this$cache$iv3.rememberedValue();
                if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                    canUsePremium$delegate = groups;
                    int cacheBusy$delegate = 1;
                    settings$delegate = new HashMap();
                    canUsePremium$delegate = (Iterable)canUsePremium$delegate;
                    canUsePremium$delegate = canUsePremium$delegate.iterator();
                    while (canUsePremium$delegate.hasNext()) {
                        value$iv3 = canUsePremium$delegate.next();
                        value$iv3 = (SettingsGroup)value$iv3;
                        ++cacheBusy$delegate;
                        Object invalid$iv2 = ((SettingsGroup)value$iv3).getRows();
                        invalid$iv2 = invalid$iv2.iterator();
                        while (invalid$iv2.hasNext()) {
                            Object object16 = invalid$iv2.next();
                            object16 = (SettingRow)object16;
                            ((Map)settings$delegate).put(object16.getId(), cacheBusy$delegate);
                            ++cacheBusy$delegate;
                        }
                        if (((SettingsGroup)value$iv3).getFooter() == null) continue;
                        ++cacheBusy$delegate;
                    }
                    value$iv2 = (Map)settings$delegate;
                    $this$cache$iv3.updateRememberedValue(value$iv2);
                    object7 = value$iv2;
                } else {
                    object7 = it$iv;
                }
                it$iv = (Map)object7;
                Map rowIndexes = it$iv;
                String string3 = activeId;
                Map map2 = rowIndexes;
                $this$cache$iv3 = $composer;
                boolean invalid$iv33 = $composer.changedInstance((Object)rowIndexes) | $composer.changed((Object)activeId) | $composer.changed((Object)listState);
                it$iv = $this$cache$iv3.rememberedValue();
                if (invalid$iv33 || it$iv == Composer.Companion.getEmpty()) {
                    value$iv2 = map2;
                    String invalid$iv33 = string3;
                    canUsePremium$delegate = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Map<String, Integer>)rowIndexes, activeId, listState, null){
                        private int I$0;
                        private int I$1;
                        private Object L$0;
                        private Object L$1;
                        private int label;
                        private /* synthetic */ Map<String, Integer> $rowIndexes;
                        private /* synthetic */ String $activeId;
                        private /* synthetic */ LazyListState $listState;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$rowIndexes = var1_1;
                            this.$activeId = var2_2;
                            this.$listState = var3_3;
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
                                    v0 = this.$rowIndexes.get(this.$activeId);
                                    if (v0 == null) {
                                        return Unit.INSTANCE;
                                    }
                                    target = v0;
                                    info = this.$listState.getLayoutInfo();
                                    var4_5 = info.getVisibleItemsInfo();
                                    var3_7 = var4_5.iterator();
                                    while (var3_7.hasNext()) {
                                        element$iv = var3_7.next();
                                        var5_8 = (LazyListItemInfo)element$iv;
                                        if (!(var5_8.getIndex() == target)) continue;
                                        v1 = element$iv;
                                        ** GOTO lbl19
                                    }
                                    v1 = null;
lbl19:
                                    // 2 sources

                                    item = v1;
                                    var4_6 = item == null || item.getOffset() < 0 || item.getOffset() + item.getSize() > info.getViewportEndOffset();
                                    if (var4_6) {
                                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_4);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(var3_7);
                                        this.I$0 = var1_2;
                                        this.I$1 = 1;
                                        this.label = 1;
                                        if (LazyListState.animateScrollToItem$default((LazyListState)this.$listState, (int)RangesKt.coerceAtLeast((int)(target - 1), (int)0), (int)0, (Continuation)((Continuation)this), (int)2, null) == var6_3) {
                                            return var6_3;
                                        }
                                    }
                                    ** GOTO lbl38
                                }
                                case 1: {
                                    (LazyListItemInfo)this.L$1;
                                    (LazyListLayoutInfo)this.L$0;
                                    ResultKt.throwOnFailure((Object)var1_1);
lbl38:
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
                    string3 = invalid$iv33;
                    map2 = value$iv2;
                    value$iv2 = canUsePremium$delegate;
                    $this$cache$iv3.updateRememberedValue(value$iv2);
                    object6 = value$iv2;
                } else {
                    object6 = it$iv;
                }
                it$iv = (Function2)object6;
                EffectsKt.LaunchedEffect((Object)string3, (Object)map2, (Function2)it$iv, (Composer)$composer, (int)0);
                Modifier modifier = KeyboardFocusGuardKt.keyboardFocusGuard(BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)ColorKt.Color((long)4278782220L), null, (int)2, null), DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$9((MutableState<Boolean>)clearTarget$delegate), false, $composer, 6, 2);
                $this$cache$iv3 = $composer;
                boolean invalid$iv42 = (($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)viewModel)) | $composer.changedInstance((Object)groups) | $composer.changed((Object)activeId) | $composer.changed((Object)leaveToRail) | ($dirty & 0xE) == 4;
                it$iv = $this$cache$iv3.rememberedValue();
                if (invalid$iv42 || it$iv == Composer.Companion.getEmpty()) {
                    modifier = invalid$iv42 = modifier;
                    value$iv2 = (KFunction)new Function1<KeyEvent, Boolean>((List<SettingsGroup>)groups, activeId, (Function0<Unit>)leaveToRail, onBack, (MutableState<Boolean>)clearTarget$delegate, (MutableState<Boolean>)confirmFocused$delegate, viewModel, (MutableState<String>)focusedId$delegate){
                        private /* synthetic */ List<SettingsGroup> $groups;
                        private /* synthetic */ String $activeId;
                        private /* synthetic */ Function0<Unit> $leaveToRail;
                        private /* synthetic */ Function0<Unit> $onBack;
                        private /* synthetic */ MutableState<Boolean> $clearTarget$delegate;
                        private /* synthetic */ MutableState<Boolean> $confirmFocused$delegate;
                        private /* synthetic */ SettingsViewModel $viewModel;
                        private /* synthetic */ MutableState<String> $focusedId$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$groups = var1_1;
                            this.$activeId = var2_2;
                            this.$leaveToRail = var3_3;
                            this.$onBack = $onBack;
                            this.$clearTarget$delegate = $clearTarget$delegate;
                            this.$confirmFocused$delegate = $confirmFocused$delegate;
                            this.$viewModel = $viewModel;
                            this.$focusedId$delegate = $focusedId$delegate;
                            super(1, Intrinsics.Kotlin.class, "handleKey", "DesktopSettingsScreen$handleKey(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel;Landroidx/compose/runtime/MutableState;Ljava/lang/Object;)Z", 0);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Boolean invoke-ZmokQxo(Object p0) {
                            void var1_1;
                            Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                            return DesktopSettingsScreenKt.access$DesktopSettingsScreen$handleKey(this.$groups, this.$activeId, this.$leaveToRail, this.$onBack, this.$clearTarget$delegate, this.$confirmFocused$delegate, this.$viewModel, this.$focusedId$delegate, var1_1);
                        }
                    };
                    $this$cache$iv3.updateRememberedValue(value$iv2);
                    object5 = value$iv2;
                } else {
                    object5 = it$iv;
                }
                it$iv = (KFunction)object5;
                it$iv = KeyInputModifierKt.onKeyEvent((Modifier)modifier, (Function1)((Function1)it$iv));
                Composer $composer$iv = $composer;
                Alignment alignment = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
                value$iv2 = modifier$iv;
                canUsePremium$delegate = measurePolicy$iv;
                Composer $composer$iv$iv = $composer$iv;
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                Function0 invalid$iv42 = ComposeUiNode.Companion.getConstructor();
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
                Modifier modifier2 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                Object object17 = listState;
                Object v18 = null;
                boolean bl = false;
                Object v20 = null;
                Object v21 = null;
                Object v22 = null;
                boolean bl2 = false;
                Object v24 = null;
                Object v25 = null;
                measurePolicy$iv$iv = $composer2;
                boolean invalid$iv52 = ($dirty & 0xE) == 4 | $composer.changedInstance((Object)groups) | $composer.changed((Object)activeId) | (($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)viewModel));
                Object it$iv5 = $this$cache$iv22.rememberedValue();
                if (invalid$iv52 || it$iv5 == Composer.Companion.getEmpty()) {
                    it$iv5 = object17;
                    object8 = modifier2;
                    Function1 invalid$iv52 = arg_0 -> DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$25$0$0(groups, onBack, activeId, focusedId$delegate, viewModel, arg_0);
                    modifier2 = object8;
                    object17 = it$iv5;
                    v18 = null;
                    bl = false;
                    v20 = null;
                    v21 = null;
                    v22 = null;
                    bl2 = false;
                    v24 = null;
                    v25 = null;
                    Function1 value$iv8 = invalid$iv52;
                    $this$cache$iv22.updateRememberedValue((Object)value$iv8);
                    object4 = value$iv8;
                } else {
                    object4 = it$iv5;
                }
                focusedId$delegate = (Function1)object4;
                LazyDslKt.LazyColumn((Modifier)modifier2, (LazyListState)object17, v18, (boolean)bl, v20, v21, v22, (boolean)bl2, v24, v25, (Function1)focusedId$delegate, (Composer)$composer2, (int)6, (int)0, (int)1020);
                Boolean bl3 = DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$9((MutableState<Boolean>)clearTarget$delegate);
                if (bl3 != null) {
                    boolean $this$cache$iv22 = bl3;
                    confirmContent = new ConfirmContent(DeleteForeverKt.getDeleteForever((Icons.Rounded)Icons.Rounded.INSTANCE), Danger, $this$cache$iv22 ? "\u00bfLimpiar cach\u00e9 de episodios?" : "\u00bfLimpiar cach\u00e9 de im\u00e1genes?", null, $this$cache$iv22 ? "Se eliminar\u00e1 el v\u00eddeo temporal. Al reproducirlo de nuevo se descargar\u00e1 otra vez. Tu cuenta, historial y descargas se conservan." : "Se eliminar\u00e1n im\u00e1genes y miniaturas temporales; volver\u00e1n a cargarse cuando las necesites. Tu cuenta, historial y descargas se conservan.", "Limpiar", "Cancelar", 0);
                } else {
                    confirmContent = null;
                }
                boolean bl4 = DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$12((MutableState<Boolean>)confirmFocused$delegate);
                focusedId$delegate = $composer2;
                boolean invalid$iv6 = ($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)viewModel);
                Object it$iv6 = $this$cache$iv.rememberedValue();
                if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                    boolean bl5 = bl4;
                    object8 = confirmContent;
                    it$iv6 = () -> DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$25$1$0(clearTarget$delegate, viewModel);
                    confirmContent = object8;
                    bl4 = bl5;
                    Object value$iv9 = it$iv6;
                    $this$cache$iv.updateRememberedValue(value$iv9);
                    object3 = value$iv9;
                } else {
                    object3 = it$iv6;
                }
                Object object18 = value$iv9 = (Function0)object3;
                $this$cache$iv = $composer2;
                it$iv6 = $this$cache$iv.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    it$iv6 = object18;
                    boolean bl6 = bl4;
                    object8 = confirmContent;
                    value$iv9 = () -> DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$25$2$0(clearTarget$delegate);
                    confirmContent = object8;
                    bl4 = bl6;
                    object18 = it$iv6;
                    $this$cache$iv.updateRememberedValue((Object)value$iv9);
                    object2 = value$iv9;
                } else {
                    object2 = it$iv6;
                }
                value$iv9 = (Function0)object2;
                DesktopConfirmModalKt.DesktopConfirmModal(confirmContent, bl4, (Function0<Unit>)object18, (Function0<Unit>)value$iv9, (Composer)$composer2, 3072);
                value$iv9 = cacheMessage$delegate;
                it$iv6 = value$iv9;
                String string4 = (String)value$iv9.getValue();
                $this$cache$iv = $composer2;
                invalid$iv = ($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)viewModel);
                it$iv6 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv6 == Composer.Companion.getEmpty()) {
                    object8 = string4;
                    string4 = object8;
                    KFunction value$iv10 = (KFunction)new Function0<Unit>(viewModel){
                        {
                            void var1_1;
                        }

                        private void invoke() {
                            ((SettingsViewModel)((Object)((CallableReference)this).receiver)).dismissCacheMessage();
                        }
                    };
                    $this$cache$iv.updateRememberedValue((Object)value$iv10);
                    object = value$iv10;
                } else {
                    object = it$iv6;
                }
                KFunction kFunction = (KFunction)object;
                DesktopToastKt.DesktopToast(string4, (Function0<Unit>)((Function0)kFunction), null, 0L, null, null, (Composer)$composer2, 0, 60);
                $composer$iv$iv$iv.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block47;
            }
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var1_1;
            Function0<Unit> function0;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$26(function0, (SettingsViewModel)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-271839391, startOffset=8952, endOffset=9768)
    private static final void SettingsHero(Function0<Unit> onBack, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(-271839391);
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer.changedInstance(onBack) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty2 & 3) != 2, $dirty2 & 1)) {
            void var3_4;
            void $composer2;
            void measurePolicy$iv$iv;
            void verticalArrangement$iv;
            void $composer3;
            ImageVector measurePolicy$iv$iv2;
            void factory$iv$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-271839391, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.SettingsHero (DesktopSettingsScreen.kt:192)");
            }
            Modifier modifier = new Color[2];
            Modifier modifier2 = modifier;
            modifier[0] = Color.box-impl((long)ColorKt.Color((long)4280230704L));
            modifier2[1] = Color.box-impl((long)ColorKt.Color((long)4278782220L));
            modifier2 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])modifier2), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (float)Dp.constructor-impl((float)40.0f), (float)Dp.constructor-impl((float)26.0f));
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)18.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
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
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = ArrowBackKt.getArrowBack((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE);
            DesktopScreenControlsKt.ControlChip-RFMEUTM("Volver", onBack, null, measurePolicy$iv$iv2, "Esc", false, 0L, (Composer)$composer3, 0x6006 | 0x70 & $dirty2 << 3, 100);
            Arrangement.Vertical $dirty2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)2.0f));
            void $composer$iv22 = $composer3;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv22, (int)6);
            horizontalAlignment$iv = modifier$iv;
            void $composer$iv$iv2 = $composer$iv22;
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv3 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"Ajustes", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)38), null, (FontWeight)FontWeight.Companion.getBlack(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262058);
            TextKt.Text-Nvy7gAk((String)"\u2191\u2193 para moverte \u00b7 \u21b5 para cambiar \u00b7 \u2190\u2192 para elegir valores", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)var3_4, (int)24966, (int)0, (int)262122);
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            Function0<Unit> function0;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopSettingsScreenKt.SettingsHero$lambda$1(function0, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Map<String, Integer> lazyIndexes(List<SettingsGroup> groups) {
        void var2_2;
        Object object;
        int index = 1;
        HashMap result2 = new HashMap();
        object = (Iterable)object;
        object = object.iterator();
        while (object.hasNext()) {
            Object e = object.next();
            SettingsGroup group = (SettingsGroup)e;
            ++index;
            Object object2 = group.getRows();
            object2 = object2.iterator();
            while (object2.hasNext()) {
                Object e2 = object2.next();
                SettingRow row = (SettingRow)e2;
                ((Map)result2).put(row.getId(), index);
                ++index;
            }
            if (((SettingsGroup)e).getFooter() == null) continue;
            ++index;
        }
        return (Map)var2_2;
    }

    private static final ConfirmContent clearContent(boolean episodes) {
        boolean bl;
        return new ConfirmContent(DeleteForeverKt.getDeleteForever((Icons.Rounded)Icons.Rounded.INSTANCE), Danger, episodes ? "\u00bfLimpiar cach\u00e9 de episodios?" : "\u00bfLimpiar cach\u00e9 de im\u00e1genes?", null, bl ? "Se eliminar\u00e1 el v\u00eddeo temporal. Al reproducirlo de nuevo se descargar\u00e1 otra vez. Tu cuenta, historial y descargas se conservan." : "Se eliminar\u00e1n im\u00e1genes y miniaturas temporales; volver\u00e1n a cargarse cuando las necesites. Tu cuenta, historial y descargas se conservan.", "Limpiar", "Cancelar", 0);
    }

    private static final AppSettings DesktopSettingsScreen$lambda$0(State<AppSettings> $settings$delegate) {
        State<AppSettings> state2 = $settings$delegate;
        return (AppSettings)state2.getValue();
    }

    private static final boolean DesktopSettingsScreen$lambda$1(State<Boolean> $canUsePremium$delegate) {
        State<Boolean> state2 = $canUsePremium$delegate;
        return (Boolean)state2.getValue();
    }

    private static final CacheUsage DesktopSettingsScreen$lambda$2(State<CacheUsage> $cacheUsage$delegate) {
        State<CacheUsage> state2 = $cacheUsage$delegate;
        return (CacheUsage)state2.getValue();
    }

    private static final boolean DesktopSettingsScreen$lambda$3(State<Boolean> $cacheBusy$delegate) {
        State<Boolean> state2 = $cacheBusy$delegate;
        return (Boolean)state2.getValue();
    }

    private static final String DesktopSettingsScreen$lambda$4(State<String> $cacheMessage$delegate) {
        State<String> state2 = $cacheMessage$delegate;
        return (String)state2.getValue();
    }

    private static final String DesktopSettingsScreen$lambda$6(MutableState<String> $focusedId$delegate) {
        State state2 = (State)$focusedId$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSettingsScreen$lambda$7(MutableState<String> $focusedId$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final Boolean DesktopSettingsScreen$lambda$9(MutableState<Boolean> $clearTarget$delegate) {
        State state2 = (State)$clearTarget$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSettingsScreen$lambda$10(MutableState<Boolean> $clearTarget$delegate, Boolean bl) {
        void var1_1;
        MutableState<Boolean> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean DesktopSettingsScreen$lambda$12(MutableState<Boolean> $confirmFocused$delegate) {
        State state2 = (State)$confirmFocused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSettingsScreen$lambda$13(MutableState<Boolean> $confirmFocused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final void DesktopSettingsScreen$activate(SettingRow row) {
        switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{SettingRow.Toggle.class, SettingRow.Choice.class, SettingRow.Action.class}, (Object)row, 0)) {
            case 0: {
                ((SettingRow.Toggle)row).getOnChange().invoke((Object)(!((SettingRow.Toggle)row).getChecked() ? 1 : 0));
                return;
            }
            case 1: {
                ((SettingRow.Choice)row).getOnSelect().invoke((Object)SettingsNav.cycled((SettingRow.Choice)row, 1));
                return;
            }
            case 2: {
                SettingRow settingRow;
                ((SettingRow.Action)settingRow).getOnRun().invoke();
                return;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean DesktopSettingsScreen$handleConfirm(MutableState<Boolean> confirmFocused$delegate, MutableState<Boolean> clearTarget$delegate, SettingsViewModel $viewModel, Object event) {
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getTab-EK5gGoQ())) {
            MutableState<Boolean> mutableState = confirmFocused$delegate;
            DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$13(mutableState, !DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$12(mutableState));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
            MutableState<Boolean> mutableState;
            if (DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$12(mutableState)) {
                Boolean bl = DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$9(clearTarget$delegate);
                if (bl != null) {
                    boolean bl2 = bl;
                    if (bl2) {
                        $viewModel.clearEpisodeCache();
                    } else {
                        void var2_3;
                        var2_3.clearAppCache();
                    }
                }
            }
            DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$10(clearTarget$delegate, null);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
            void var1_2;
            DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$10((MutableState<Boolean>)var1_2, null);
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean DesktopSettingsScreen$handleKey(List<SettingsGroup> groups22, String activeId, Function0<Unit> leaveToRail, Function0<Unit> $onBack, MutableState<Boolean> clearTarget$delegate, MutableState<Boolean> confirmFocused$delegate, SettingsViewModel $viewModel, MutableState<String> focusedId$delegate, Object event) {
        Object v2;
        List<SettingsGroup> groups22;
        block28: {
            if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                return false;
            }
            if (DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$9(clearTarget$delegate) != null) {
                $onBack = event;
                leaveToRail = $viewModel;
                activeId = clearTarget$delegate;
                groups22 = confirmFocused$delegate;
                long l = KeyEvent_desktopKt.getKey-ZmokQxo($onBack);
                if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getTab-EK5gGoQ())) {
                    List<SettingsGroup> list = groups22;
                    DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$13(list, !DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$12(list));
                } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                    if (DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$12(groups22)) {
                        Boolean bl = DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$9(activeId);
                        if (bl != null) {
                            boolean groups22 = bl;
                            if (groups22) {
                                ((SettingsViewModel)((Object)leaveToRail)).clearEpisodeCache();
                            } else {
                                ((SettingsViewModel)((Object)leaveToRail)).clearAppCache();
                            }
                        }
                    }
                    DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$10(activeId, null);
                } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                    DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$10(activeId, null);
                }
                return true;
            }
            Iterable iterable = SettingsNav.flat(groups22);
            for (Object element$iv : iterable) {
                SettingRow settingRow = (SettingRow)element$iv;
                if (!Intrinsics.areEqual((Object)settingRow.getId(), activeId)) continue;
                v2 = element$iv;
                break block28;
            }
            v2 = null;
        }
        SettingRow row = v2;
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$7(focusedId$delegate, SettingsNav.INSTANCE.step(groups22, (String)activeId, -1));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            void var1_2;
            List<SettingsGroup> list;
            DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$7(focusedId$delegate, SettingsNav.INSTANCE.step(list, (String)var1_2, 1));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (row instanceof SettingRow.Choice) {
                ((SettingRow.Choice)row).getOnSelect().invoke((Object)SettingsNav.cycled((SettingRow.Choice)row, -1));
            } else {
                void var2_3;
                var2_3.invoke();
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            if (row instanceof SettingRow.Choice) {
                ((SettingRow.Choice)row).getOnSelect().invoke((Object)SettingsNav.cycled((SettingRow.Choice)row, 1));
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
            SettingRow settingRow = row;
            if (settingRow != null) {
                SettingRow settingRow2 = settingRow;
                DesktopSettingsScreenKt.DesktopSettingsScreen$activate(settingRow);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
            void var3_4;
            var3_4.invoke();
        } else {
            return false;
        }
        return true;
    }

    private static final Unit DesktopSettingsScreen$lambda$16$0(MutableState $clearTarget$delegate) {
        DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$10((MutableState<Boolean>)$clearTarget$delegate, Boolean.TRUE);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSettingsScreen$lambda$16$1(MutableState $clearTarget$delegate) {
        DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$10((MutableState<Boolean>)$clearTarget$delegate, Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=317797671, startOffset=7315, endOffset=7339)
    private static final Unit DesktopSettingsScreen$lambda$25$0$0$0(Function0 $onBack, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Function0 function0;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)317797671, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopSettingsScreen.kt:154)");
            }
            DesktopSettingsScreenKt.SettingsHero((Function0<Unit>)function0, $composer, 0);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1816337790, startOffset=7429, endOffset=7459)
    private static final Unit DesktopSettingsScreen$lambda$25$0$0$1$0(SettingsGroup $group, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            SettingsGroup settingsGroup;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-1816337790, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopSettingsScreen.kt:156)");
            }
            SettingsRowViewsKt.SettingsGroupHeader(settingsGroup, $composer, SettingsGroup.$stable);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Object DesktopSettingsScreen$lambda$25$0$0$1$1(SettingRow it) {
        SettingRow settingRow;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return settingRow.getId();
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=892216226, startOffset=7940, endOffset=8124)
    private static final Unit DesktopSettingsScreen$lambda$25$0$0$1$3$0(String $footer, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)892216226, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopSettingsScreen.kt:169)");
            }
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l2 = TextUnitKt.getSp((int)12);
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)44.0f), (float)Dp.constructor-impl((float)8.0f)), (long)l, null, (long)l2, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)25008, (int)0, (int)262120);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-70036784, startOffset=8191, endOffset=8388)
    private static final Unit DesktopSettingsScreen$lambda$25$0$0$2(SettingsViewModel $viewModel, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Object object;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-70036784, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.DesktopSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopSettingsScreen.kt:174)");
            }
            object = "Versi\u00f3n " + object.getAppVersion();
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.45f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l2 = TextUnitKt.getSp((int)13);
            TextKt.Text-Nvy7gAk((String)object, (Modifier)PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)44.0f), (float)Dp.constructor-impl((float)28.0f)), (long)l, null, (long)l2, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)25008, (int)0, (int)262120);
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
    private static final Unit DesktopSettingsScreen$lambda$25$0$0(List $groups, Function0 $onBack, String $activeId, MutableState $focusedId$delegate, SettingsViewModel $viewModel, LazyListScope $this$LazyColumn) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)$this$LazyColumn, (String)"$this$LazyColumn");
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"hero", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)317797671, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$25$0$0$0((Function0)$onBack, arg_0, arg_1, arg_2))), (int)2, null);
        object = (Iterable)object;
        object = object.iterator();
        while (object.hasNext()) {
            String footer;
            void var1_1;
            void items$iv;
            void $this$items_u24default$iv;
            $onBack = object.next();
            SettingsGroup group = (SettingsGroup)$onBack;
            LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)("group-" + group.getTitle()), null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-1816337790, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$25$0$0$1$0(group, arg_0, arg_1, arg_2))), (int)2, null);
            LazyListScope lazyListScope = $this$LazyColumn;
            List<SettingRow> list = group.getRows();
            Function1 key$iv = DesktopSettingsScreenKt::DesktopSettingsScreen$lambda$25$0$0$1$1;
            Function1 contentType$iv = DesktopSettingsScreen$lambda$25$0$0$1$$inlined$items$default$1.INSTANCE;
            $this$items_u24default$iv.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>(key$iv, (List)items$iv){
                private /* synthetic */ Function1 $key;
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
                    return this.$key.invoke(this.$items.get((int)var1_1));
                }
            } : null, (Function1)new Function1<Integer, Object>(contentType$iv, (List)items$iv){
                private /* synthetic */ Function1 $contentType;
                private /* synthetic */ List $items;
                {
                    void var2_2;
                    void var1_1;
                    this.$contentType = var1_1;
                    this.$items = var2_2;
                }

                /*
                 * WARNING - void declaration
                 */
                private Object invoke(int index) {
                    void var1_1;
                    return this.$contentType.invoke(this.$items.get((int)var1_1));
                }
            }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)802480018, (boolean)true, (Object)new Function4<LazyItemScope, Integer, Composer, Integer, Unit>((List)items$iv, $activeId, $focusedId$delegate){
                private /* synthetic */ List $items;
                private /* synthetic */ String $activeId$inlined;
                private /* synthetic */ MutableState $focusedId$delegate$inlined;
                {
                    void var1_1;
                    this.$items = var1_1;
                    this.$activeId$inlined = string2;
                    this.$focusedId$delegate$inlined = mutableState;
                }

                /*
                 * WARNING - void declaration
                 */
                @Composable
                @FunctionKeyMeta(key=802480018, startOffset=8961, endOffset=8999)
                private void invoke(LazyItemScope $this$items2, int it2, Composer $composer, int $changed3) {
                    int $dirty = $changed3;
                    if (($changed3 & 6) == 0) {
                        $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                    }
                    if (($changed3 & 0x30) == 0) {
                        $dirty |= $composer.changed(it2) ? 32 : 16;
                    }
                    if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                        void var2_4;
                        void var1_2;
                        Object object;
                        void $this$cache$iv;
                        void $changed2;
                        void $composer2;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart((int)802480018, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                        }
                        int $this$items2 = 0xE & $dirty;
                        Composer it2 = $composer;
                        SettingRow row = (SettingRow)this.$items.get(it2);
                        $composer2.startReplaceGroup(1619676902);
                        SettingRow settingRow = row;
                        Object object2 = settingRow;
                        boolean bl = Intrinsics.areEqual((Object)settingRow.getId(), (Object)this.$activeId$inlined);
                        void $changed3 = $composer2;
                        boolean invalid$iv = ($changed2 & 0x70 ^ 0x30) > 32 && $composer2.changedInstance((Object)row) || ($changed2 & 0x30) == 32;
                        Object it$iv = $this$cache$iv.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            void value$iv;
                            boolean bl2 = bl;
                            it$iv = object2;
                            row = (Function0)new Function0<Unit>(row, (MutableState<String>)this.$focusedId$delegate$inlined){
                                private /* synthetic */ SettingRow $row;
                                private /* synthetic */ MutableState<String> $focusedId$delegate;
                                {
                                    void var2_2;
                                    void var1_1;
                                    this.$row = var1_1;
                                    this.$focusedId$delegate = var2_2;
                                }

                                private void invoke() {
                                    DesktopSettingsScreenKt.access$DesktopSettingsScreen$lambda$7(this.$focusedId$delegate, this.$row.getId());
                                    DesktopSettingsScreenKt.access$DesktopSettingsScreen$activate(this.$row);
                                }
                            };
                            object2 = it$iv;
                            bl = bl2;
                            $this$cache$iv.updateRememberedValue((Object)value$iv);
                            object = var3_5;
                        } else {
                            object = it$iv;
                        }
                        var3_5 = (Function0)object;
                        SettingsRowViewsKt.SettingsRowView((SettingRow)object2, bl, (Function0<Unit>)var3_5, (Composer)$composer2, 0xE & var1_2 >> 3);
                        var2_4.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            return;
                        }
                    } else {
                        var3_5.skipToGroupEnd();
                    }
                }
            }));
            if (group.getFooter() == null) continue;
            LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)("footer-" + var1_1.getTitle()), null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)892216226, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$25$0$0$1$3$0(footer, arg_0, arg_1, arg_2))), (int)2, null);
        }
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"version", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-70036784, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$25$0$0$2($viewModel, arg_0, arg_1, arg_2))), (int)2, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"end", null, ComposableSingletons$DesktopSettingsScreenKt.INSTANCE.getLambda$180064495$KawaiiAnimesKMP_composeApp(), (int)2, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopSettingsScreen$lambda$25$1$0(MutableState $clearTarget$delegate, SettingsViewModel $viewModel) {
        MutableState mutableState;
        Boolean bl = DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$9((MutableState<Boolean>)$clearTarget$delegate);
        if (bl != null) {
            boolean bl2 = bl;
            if (bl2) {
                $viewModel.clearEpisodeCache();
            } else {
                void var1_1;
                var1_1.clearAppCache();
            }
        }
        DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$10((MutableState<Boolean>)mutableState, null);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSettingsScreen$lambda$25$2$0(MutableState $clearTarget$delegate) {
        DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$10((MutableState<Boolean>)$clearTarget$delegate, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopSettingsScreen$lambda$26(Function0 $onBack, SettingsViewModel $viewModel, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        DesktopSettingsScreenKt.DesktopSettingsScreen((Function0<Unit>)$onBack, (SettingsViewModel)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SettingsHero$lambda$1(Function0 $onBack, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        DesktopSettingsScreenKt.SettingsHero((Function0<Unit>)$onBack, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$DesktopSettingsScreen$lambda$13(MutableState $confirmFocused$delegate, boolean bl) {
        DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$13((MutableState<Boolean>)$confirmFocused$delegate, false);
    }

    public static final /* synthetic */ boolean access$DesktopSettingsScreen$handleKey(List groups, String activeId, Function0 leaveToRail, Function0 $onBack, MutableState clearTarget$delegate, MutableState confirmFocused$delegate, SettingsViewModel $viewModel, MutableState focusedId$delegate, Object event) {
        Object object;
        MutableState mutableState;
        SettingsViewModel settingsViewModel;
        Object object2;
        List list;
        Object object3;
        Object object42;
        MutableState mutableState2;
        Object object5;
        block28: {
            object5 = event;
            mutableState2 = focusedId$delegate;
            Object object6 = $viewModel;
            object42 = confirmFocused$delegate;
            object3 = clearTarget$delegate;
            list = groups;
            if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)object5), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                return false;
            }
            if (DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$9((MutableState<Boolean>)object3) != null) {
                object2 = object5;
                settingsViewModel = object6;
                mutableState = object3;
                list = object42;
                long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)object2);
                if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getTab-EK5gGoQ())) {
                    List list2 = list;
                    DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$13((MutableState<Boolean>)list2, !DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$12((MutableState<Boolean>)list2));
                } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                    if (DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$12((MutableState<Boolean>)list)) {
                        Boolean bl = DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$9((MutableState<Boolean>)mutableState);
                        if (bl != null) {
                            boolean bl2 = bl;
                            if (bl2) {
                                settingsViewModel.clearEpisodeCache();
                            } else {
                                settingsViewModel.clearAppCache();
                            }
                        }
                    }
                    DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$10((MutableState<Boolean>)mutableState, null);
                } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                    DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$10((MutableState<Boolean>)mutableState, null);
                }
                return true;
            }
            Iterable iterable = SettingsNav.flat(list);
            for (Object object42 : iterable) {
                object6 = (SettingRow)object42;
                if (!Intrinsics.areEqual((Object)object6.getId(), (Object)mutableState)) continue;
                object = object42;
                break block28;
            }
            object = null;
        }
        object3 = (SettingRow)object;
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)object5);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$7((MutableState<String>)mutableState2, SettingsNav.INSTANCE.step(list, (String)mutableState, -1));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$7((MutableState<String>)mutableState2, SettingsNav.INSTANCE.step(list, (String)mutableState, 1));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (object3 instanceof SettingRow.Choice) {
                ((SettingRow.Choice)object3).getOnSelect().invoke((Object)SettingsNav.cycled((SettingRow.Choice)object3, -1));
            } else {
                settingsViewModel.invoke();
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            if (object3 instanceof SettingRow.Choice) {
                ((SettingRow.Choice)object3).getOnSelect().invoke((Object)SettingsNav.cycled((SettingRow.Choice)object3, 1));
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
            Object object7 = object3;
            if (object7 != null) {
                object42 = object7;
                DesktopSettingsScreenKt.DesktopSettingsScreen$activate((SettingRow)object7);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
            object2.invoke();
        } else {
            return false;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopSettingsScreen$lambda$7(MutableState $focusedId$delegate, String string2) {
        void var1_1;
        DesktopSettingsScreenKt.DesktopSettingsScreen$lambda$7((MutableState<String>)$focusedId$delegate, (String)var1_1);
    }

    public static final /* synthetic */ void access$DesktopSettingsScreen$activate(SettingRow row) {
        DesktopSettingsScreenKt.DesktopSettingsScreen$activate(row);
    }
}

