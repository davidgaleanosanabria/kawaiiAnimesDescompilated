/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListScope
 *  androidx.compose.foundation.lazy.LazyListState
 *  androidx.compose.foundation.lazy.LazyListStateKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.StarKt
 *  androidx.compose.material.icons.filled.TvKt
 *  androidx.compose.material.icons.filled.VisibilityKt
 *  androidx.compose.material3.AppBarKt
 *  androidx.compose.material3.ChipKt
 *  androidx.compose.material3.FilterChipDefaults
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.SelectableChipColors
 *  androidx.compose.material3.TextKt
 *  androidx.compose.material3.TopAppBarColors
 *  androidx.compose.material3.TopAppBarDefaults
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.runtime.saveable.RememberSaveableKt
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.lifecycle.ViewModelStore
 *  androidx.lifecycle.ViewModelStoreOwner
 *  androidx.lifecycle.compose.FlowExtKt
 *  androidx.lifecycle.viewmodel.CreationExtras
 *  androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.text.StringsKt
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.parameter.ParametersHolder
 *  org.koin.core.parameter.ParametersHolderKt
 *  org.koin.core.scope.Scope
 *  org.koin.viewmodel.CreationExtrasExtKt
 *  org.koin.viewmodel.GetViewModelKt
 */
package com.darkdeveloper.kawaiianimes.ui.explore;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.StarKt;
import androidx.compose.material.icons.filled.TvKt;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.FilterChipDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SelectableChipColors;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeIconKt;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeMetricsBadgesKt;
import com.darkdeveloper.kawaiianimes.ui.components.ListGenericWithFiltersKt;
import com.darkdeveloper.kawaiianimes.ui.components.SortOption;
import com.darkdeveloper.kawaiianimes.ui.components.UiStateContentKt;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.explore.ComposableSingletons$ExploreScreenKt;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreCategory;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreenKt$CategoryChips$lambda$1$0$;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreUiState;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreViewModel;
import com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt;
import com.darkdeveloper.kawaiianimes.ui.util.FormatUtilsKt;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\u001aw\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u00a2\u0006\u0002\u0010\u0010\u001a[\u0010\u0015\u001a\u00020\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u00a2\u0006\u0002\u0010\u001c\u00a8\u0006\u001d\u00b2\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0018\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2={"SharedExploreScreen", "", "initialCategory", "", "showChips", "", "showCalendarChip", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel;", "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "CategoryChips", "selectedCategory", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "showCalendar", "isCalendarSelected", "onCategorySelected", "onCalendarClick", "(Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreUiState;"})
@SourceDebugExtension(value={"SMAP\nExploreScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExploreScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,293:1\n1047#2,6:294\n1047#2,6:310\n1047#2,6:348\n1047#2,6:354\n1047#2,6:360\n1047#2,6:366\n1047#2,6:372\n1047#2,6:378\n1047#2,6:384\n1047#2,6:390\n1047#2,6:396\n1047#2,6:402\n1047#2,6:408\n1047#2,6:414\n1047#2,6:420\n1047#2,6:426\n1047#2,6:432\n1047#2,6:438\n1047#2,6:444\n1047#2,6:457\n54#3:300\n48#3,9:301\n87#4:316\n84#4,9:317\n94#4:453\n81#5,6:326\n88#5,6:341\n96#5:452\n402#6,9:332\n411#6:347\n412#6,2:450\n142#7:454\n142#7:455\n142#7:456\n85#8:463\n85#8:464\n117#8,2:465\n169#9,13:467\n*S KotlinDebug\n*F\n+ 1 ExploreScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreScreenKt\n*L\n80#1:294,6\n85#1:310,6\n124#1:348,6\n128#1:354,6\n137#1:360,6\n150#1:366,6\n151#1:372,6\n152#1:378,6\n153#1:384,6\n154#1:390,6\n181#1:396,6\n182#1:402,6\n188#1:408,6\n193#1:414,6\n206#1:420,6\n207#1:426,6\n208#1:432,6\n209#1:438,6\n212#1:444,6\n277#1:457,6\n78#1:300\n78#1:301,9\n87#1:316\n87#1:317,9\n87#1:453\n87#1:326,6\n87#1:341,6\n87#1:452\n87#1:332,9\n87#1:347\n87#1:450,2\n271#1:454\n272#1:455\n276#1:456\n82#1:463\n85#1:464\n85#1:465,2\n278#1:467,13\n*E\n"})
public final class ExploreScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1330272640, startOffset=3521, endOffset=11388)
    private static void SharedExploreScreen(String initialCategory, boolean showChips, boolean showCalendarChip, Function1<? super Anime, Unit> onAnimeClick, Function0<Unit> onBack, Modifier modifier, ExploreViewModel viewModel, Composer $composer, int $changed, int n) {
        ExploreViewModel exploreViewModel;
        int $dirty2;
        block108: {
            int n2;
            int n3;
            block107: {
                block106: {
                    block105: {
                        int n4;
                        int n5;
                        block104: {
                            block103: {
                                block102: {
                                    int n6;
                                    int n7;
                                    block101: {
                                        block100: {
                                            block99: {
                                                int n8;
                                                int n9;
                                                block98: {
                                                    block97: {
                                                        block96: {
                                                            int n10;
                                                            int n11;
                                                            block95: {
                                                                block94: {
                                                                    Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
                                                                    $composer = $composer.startRestartGroup(-1330272640);
                                                                    $dirty2 = $changed;
                                                                    if ((n & 1) == 0) break block94;
                                                                    n11 = $dirty2;
                                                                    n10 = 6;
                                                                    break block95;
                                                                }
                                                                if (($changed & 6) != 0) break block96;
                                                                n11 = $dirty2;
                                                                n10 = $composer.changed((Object)initialCategory) ? 4 : 2;
                                                            }
                                                            $dirty2 = n11 | n10;
                                                        }
                                                        if ((n & 2) == 0) break block97;
                                                        n9 = $dirty2;
                                                        n8 = 48;
                                                        break block98;
                                                    }
                                                    if (($changed & 0x30) != 0) break block99;
                                                    n9 = $dirty2;
                                                    n8 = $composer.changed(showChips) ? 32 : 16;
                                                }
                                                $dirty2 = n9 | n8;
                                            }
                                            if ((n & 4) == 0) break block100;
                                            n7 = $dirty2;
                                            n6 = 384;
                                            break block101;
                                        }
                                        if (($changed & 0x180) != 0) break block102;
                                        n7 = $dirty2;
                                        n6 = $composer.changed(showCalendarChip) ? 256 : 128;
                                    }
                                    $dirty2 = n7 | n6;
                                }
                                if (($changed & 0xC00) == 0) {
                                    $dirty2 |= $composer.changedInstance(onAnimeClick) ? 2048 : 1024;
                                }
                                if ((n & 0x10) == 0) break block103;
                                n5 = $dirty2;
                                n4 = 24576;
                                break block104;
                            }
                            if (($changed & 0x6000) != 0) break block105;
                            n5 = $dirty2;
                            n4 = $composer.changedInstance(onBack) ? 16384 : 8192;
                        }
                        $dirty2 = n5 | n4;
                    }
                    if ((n & 0x20) == 0) break block106;
                    n3 = $dirty2;
                    n2 = 196608;
                    break block107;
                }
                if (($changed & 0x30000) != 0) break block108;
                n3 = $dirty2;
                n2 = $composer.changed((Object)modifier) ? 131072 : 65536;
            }
            $dirty2 = n3 | n2;
        }
        if (($changed & 0x180000) == 0) {
            $dirty2 |= (n & 0x40) == 0 && (($changed & 0x200000) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 0x100000 : 524288;
        }
        if ($composer.shouldExecute(($dirty2 & 0x92493) != 599186, $dirty2 & 1)) {
            Function0 function0;
            Function0 value$iv;
            Function1 function1;
            Object object;
            Object it$iv;
            boolean invalid$iv3;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            MeasurePolicy modifier$iv;
            Function0 function02;
            Function0 key$iv;
            Object[] viewModelStoreOwner$iv;
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                if ((n & 1) != 0) {
                    initialCategory = "en_emision";
                }
                if ((n & 2) != 0) {
                    showChips = true;
                }
                if ((n & 4) != 0) {
                    showCalendarChip = false;
                }
                if ((n & 0x10) != 0) {
                    onBack = null;
                }
                if ((n & 0x20) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if ((n & 0x40) != 0) {
                    void parameters$iv;
                    Object object2;
                    void $this$cache$iv;
                    String string2 = "explore_" + initialCategory;
                    Composer composer = $composer;
                    boolean invalid$iv2 = ($dirty2 & 0xE) == 4;
                    Object it$iv2 = $this$cache$iv.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Function0 value$iv2 = () -> ExploreScreenKt.SharedExploreScreen$lambda$0$0(initialCategory);
                        $this$cache$iv.updateRememberedValue((Object)value$iv2);
                        object2 = value$iv2;
                    } else {
                        object2 = it$iv2;
                    }
                    Function0 function03 = (Function0)object2;
                    Composer $composer$iv = $composer;
                    Object[] objectArray = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
                    if (objectArray == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    viewModelStoreOwner$iv = objectArray;
                    CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)objectArray);
                    Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
                    extras$iv = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(ExploreViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), (String)key$iv, (CreationExtras)extras$iv, null, (Scope)scope$iv, (Function0)parameters$iv);
                    exploreViewModel = (ExploreViewModel)extras$iv;
                    $dirty2 &= 0xFFC7FFFF;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 0x40) != 0) {
                    $dirty2 &= 0xFFC7FFFF;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1330272640, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.SharedExploreScreen (ExploreScreen.kt:80)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(exploreViewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            Object[] objectArray = new Object[]{};
            Composer $this$cache$iv = $composer;
            Object it$iv3 = $this$cache$iv.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                objectArray = viewModelStoreOwner$iv = objectArray;
                value$iv = ExploreScreenKt::SharedExploreScreen$lambda$2$0;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function02 = value$iv;
            } else {
                function02 = value$iv;
            }
            key$iv = function02;
            MutableState showCalendar$delegate = (MutableState)RememberSaveableKt.rememberSaveable((Object[])objectArray, (Function0)key$iv, (Composer)$composer, (int)48);
            key$iv = WindowInsetsPadding_skikoKt.statusBarsPadding((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getBackground-0d7_KjU(), null, (int)2, null));
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            verticalArrangement$iv = modifier$iv;
            modifier$iv = measurePolicy$iv;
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
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            if (!showChips && onBack != null) {
                $composer2.startReplaceGroup(-1140508198);
                AppBarKt.TopAppBar-gNPyAyM((Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-787628147, (boolean)true, (arg_0, arg_1) -> ExploreScreenKt.SharedExploreScreen$lambda$5$0(state$delegate, arg_0, arg_1), (Composer)$composer2, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1129307061, (boolean)true, (arg_0, arg_1) -> ExploreScreenKt.SharedExploreScreen$lambda$5$1(onBack, arg_0, arg_1), (Composer)$composer2, (int)54)), null, (float)0.0f, null, (TopAppBarColors)TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getBackground-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, (Composer)$composer2, 0x180000, 62), null, null, (Composer)$composer2, (int)390, (int)442);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1139722100);
                $composer2.endReplaceGroup();
            }
            if (showChips) {
                Object object3;
                Object object4;
                $composer2.startReplaceGroup(-1139619428);
                Object object5 = ExploreScreenKt.SharedExploreScreen$lambda$3((MutableState<Boolean>)showCalendar$delegate) ? null : ExploreScreenKt.SharedExploreScreen$lambda$1((State<ExploreUiState>)state$delegate).getSelectedCategory();
                boolean bl = showCalendarChip;
                boolean bl2 = ExploreScreenKt.SharedExploreScreen$lambda$3((MutableState<Boolean>)showCalendar$delegate);
                materialized$iv$iv = $composer2;
                invalid$iv3 = $composer.changed((Object)showCalendar$delegate) | (($dirty2 & 0x380000 ^ 0x180000) > 0x100000 && $composer.changedInstance((Object)exploreViewModel) || ($dirty2 & 0x180000) == 0x100000);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv3 || it$iv == Composer.Companion.getEmpty()) {
                    invalid$iv3 = bl2;
                    boolean bl3 = bl;
                    object = object5;
                    function1 = arg_0 -> ExploreScreenKt.SharedExploreScreen$lambda$5$2$0(exploreViewModel, showCalendar$delegate, arg_0);
                    object5 = object;
                    bl = bl3;
                    bl2 = invalid$iv3;
                    value$iv = function1;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object4 = value$iv;
                } else {
                    object4 = it$iv;
                }
                $this$cache$iv = (Function1)object4;
                Function1 function12 = $this$cache$iv;
                $this$cache$iv = $composer2;
                invalid$iv3 = $composer2.changed((Object)showCalendar$delegate);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv3 || it$iv == Composer.Companion.getEmpty()) {
                    function1 = function12;
                    invalid$iv3 = bl2;
                    boolean bl4 = bl;
                    object = object5;
                    function0 = () -> ExploreScreenKt.SharedExploreScreen$lambda$5$3$0(showCalendar$delegate);
                    object5 = object;
                    bl = bl4;
                    bl2 = invalid$iv3;
                    function12 = function1;
                    value$iv = function0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object3 = value$iv;
                } else {
                    object3 = it$iv;
                }
                $this$cache$iv = (Function0)object3;
                ExploreScreenKt.CategoryChips(object5, bl, bl2, (Function1<? super ExploreCategory, Unit>)function12, (Function0<Unit>)$this$cache$iv, (Composer)$composer2, 0x70 & $dirty2 >> 3);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1139173524);
                $composer2.endReplaceGroup();
            }
            if (ExploreScreenKt.SharedExploreScreen$lambda$3((MutableState<Boolean>)showCalendar$delegate)) {
                Object object6;
                $composer2.startReplaceGroup(-1139112144);
                Function1<? super Anime, Unit> function13 = onAnimeClick;
                $this$cache$iv = $composer2;
                invalid$iv3 = $composer2.changed((Object)showCalendar$delegate);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv3 || it$iv == Composer.Companion.getEmpty()) {
                    function13 = object = function13;
                    value$iv = () -> ExploreScreenKt.SharedExploreScreen$lambda$5$4$0(showCalendar$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object6 = value$iv;
                } else {
                    object6 = it$iv;
                }
                $this$cache$iv = (Function0)object6;
                CalendarScreen_desktopKt.CalendarScreen(function13, (Function0<Unit>)$this$cache$iv, null, null, (Composer)$composer2, 0xE & $dirty2 >> 9, 12);
                $composer2.endReplaceGroup();
            } else if (ExploreScreenKt.SharedExploreScreen$lambda$1((State<ExploreUiState>)state$delegate).isLoading()) {
                $composer2.startReplaceGroup(-1138872545);
                UiStateContentKt.LoadingStateContent(null, null, (Composer)$composer2, 0, 3);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1138659637);
                ExploreCategory category = ExploreScreenKt.SharedExploreScreen$lambda$1((State<ExploreUiState>)state$delegate).getSelectedCategory();
                $composer2.startMovableGroup(-1006560276, (Object)category);
                switch (WhenMappings.$EnumSwitchMapping$0[category.ordinal()]) {
                    case 4: 
                    case 5: {
                        Object object7;
                        Object object8;
                        Object object9;
                        Object object10;
                        Object object11;
                        Function1 value$iv3;
                        $composer2.startReplaceGroup(-1138599838);
                        List<AnimeWithCount> list = ExploreScreenKt.SharedExploreScreen$lambda$1((State<ExploreUiState>)state$delegate).getAnimesWithCount();
                        void $this$cache$iv2 = $composer2;
                        Object it$iv4 = $this$cache$iv2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            object = list;
                            list = object;
                            value$iv3 = ExploreScreenKt::SharedExploreScreen$lambda$5$5$0;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                            object11 = value$iv3;
                        } else {
                            object11 = it$iv4;
                        }
                        Function1 function14 = $dirty2 = (Function1)object11;
                        $this$cache$iv2 = $composer2;
                        it$iv4 = $this$cache$iv2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Function1 function15 = function14;
                            object = list;
                            Function1 invalid$iv3 = ExploreScreenKt::SharedExploreScreen$lambda$5$6$0;
                            list = object;
                            function14 = function15;
                            value$iv3 = invalid$iv3;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                            object10 = value$iv3;
                        } else {
                            object10 = it$iv4;
                        }
                        Function1 function16 = $dirty2 = (Function1)object10;
                        $this$cache$iv2 = $composer2;
                        it$iv4 = $this$cache$iv2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Function1 invalid$iv3 = function16;
                            Function1 function17 = function14;
                            object = list;
                            function1 = ExploreScreenKt::SharedExploreScreen$lambda$5$7$0;
                            list = object;
                            function14 = function17;
                            function16 = invalid$iv3;
                            value$iv3 = function1;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                            object9 = value$iv3;
                        } else {
                            object9 = it$iv4;
                        }
                        Function1 function18 = $dirty2 = (Function1)object9;
                        $this$cache$iv2 = $composer2;
                        it$iv4 = $this$cache$iv2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            function1 = function18;
                            Function1 invalid$iv3 = function16;
                            Function1 function19 = function14;
                            object = list;
                            function0 = ExploreScreenKt::SharedExploreScreen$lambda$5$8$0;
                            list = object;
                            function14 = function19;
                            function16 = invalid$iv3;
                            function18 = function1;
                            value$iv3 = function0;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                            object8 = value$iv3;
                        } else {
                            object8 = it$iv4;
                        }
                        Function1 function110 = $dirty2 = (Function1)object8;
                        Function1 function111 = null;
                        Function1 function112 = null;
                        $this$cache$iv2 = $composer2;
                        it$iv4 = $this$cache$iv2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            function0 = function110;
                            function1 = function18;
                            Function1 invalid$iv3 = function16;
                            Function1 function113 = function14;
                            object = list;
                            Function1 function114 = ExploreScreenKt::SharedExploreScreen$lambda$5$9$0;
                            list = object;
                            function14 = function113;
                            function16 = invalid$iv3;
                            function18 = function1;
                            function110 = function0;
                            function111 = null;
                            function112 = null;
                            value$iv3 = function114;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                            object7 = value$iv3;
                        } else {
                            object7 = it$iv4;
                        }
                        Function1 $dirty2 = (Function1)object7;
                        ListGenericWithFiltersKt.ListGenericWithFilters(list, function14, function16, function18, function110, function111, function112, $dirty2, null, StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSearch_anime_placeholder(Res.string.INSTANCE), (Composer)$composer2, (int)0), (Function3)ComposableLambdaKt.rememberComposableLambda((int)-1474417576, (boolean)true, (arg_0, arg_1, arg_2) -> ExploreScreenKt.SharedExploreScreen$lambda$5$10(onAnimeClick, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54), (Composer)$composer2, 12610992, 6, 352);
                        $composer2.endReplaceGroup();
                        break;
                    }
                    default: {
                        Object object12;
                        Object object13;
                        Object object14;
                        Object object15;
                        Object object16;
                        Function1 function115;
                        Function1 ratingSelector;
                        SortOption defaultSort;
                        $composer2.startReplaceGroup(-1137159733);
                        switch (WhenMappings.$EnumSwitchMapping$0[category.ordinal()]) {
                            case 1: {
                                Function1 function116;
                                Function1 function117;
                                Function1 value$iv4;
                                $composer2.startReplaceGroup(-1136953738);
                                defaultSort = SortOption.RECENT_FIRST;
                                Function1 $this$cache$iv3 = $composer2;
                                Object it$iv5 = $this$cache$iv3.rememberedValue();
                                if (it$iv5 == Composer.Companion.getEmpty()) {
                                    value$iv4 = ExploreScreenKt::SharedExploreScreen$lambda$5$11$0;
                                    $this$cache$iv3.updateRememberedValue((Object)value$iv4);
                                    function117 = value$iv4;
                                } else {
                                    function117 = value$iv4;
                                }
                                ratingSelector = $this$cache$iv3 = (Function1)function117;
                                $this$cache$iv3 = $composer2;
                                it$iv5 = $this$cache$iv3.rememberedValue();
                                if (it$iv5 == Composer.Companion.getEmpty()) {
                                    value$iv4 = ExploreScreenKt::SharedExploreScreen$lambda$5$12$0;
                                    $this$cache$iv3.updateRememberedValue((Object)value$iv4);
                                    function116 = value$iv4;
                                } else {
                                    function116 = value$iv4;
                                }
                                $this$cache$iv3 = function116;
                                Function1 viewsSelector = function116;
                                $composer2.endReplaceGroup();
                                break;
                            }
                            case 2: {
                                Function1 function118;
                                $composer2.startReplaceGroup(-1136684317);
                                defaultSort = SortOption.VIEWS_DESC;
                                ratingSelector = null;
                                Function1 $this$cache$iv3 = $composer2;
                                Object it$iv6 = $this$cache$iv3.rememberedValue();
                                if (it$iv6 == Composer.Companion.getEmpty()) {
                                    value$iv = ExploreScreenKt::SharedExploreScreen$lambda$5$13$0;
                                    $this$cache$iv3.updateRememberedValue((Object)value$iv);
                                    function118 = value$iv;
                                } else {
                                    function118 = value$iv;
                                }
                                $this$cache$iv3 = function118;
                                $composer2.endReplaceGroup();
                                break;
                            }
                            case 3: {
                                Function1 function119;
                                $composer2.startReplaceGroup(-1136368458);
                                defaultSort = SortOption.RATING_DESC;
                                Function1 $this$cache$iv3 = $composer2;
                                Object it$iv7 = $this$cache$iv3.rememberedValue();
                                if (it$iv7 == Composer.Companion.getEmpty()) {
                                    value$iv = ExploreScreenKt::SharedExploreScreen$lambda$5$14$0;
                                    $this$cache$iv3.updateRememberedValue((Object)value$iv);
                                    function119 = value$iv;
                                } else {
                                    function119 = value$iv;
                                }
                                ratingSelector = function115 = (Function1)function119;
                                function115 = null;
                                $composer2.endReplaceGroup();
                                break;
                            }
                            default: {
                                $composer2.startReplaceGroup(-1136060442);
                                $composer2.endReplaceGroup();
                                defaultSort = SortOption.RECENT_FIRST;
                                ratingSelector = null;
                                function115 = null;
                            }
                        }
                        List<Anime> list = ExploreScreenKt.SharedExploreScreen$lambda$1((State<ExploreUiState>)state$delegate).getAnimes();
                        void $this$cache$iv4 = $composer2;
                        Object it$iv8 = $this$cache$iv4.rememberedValue();
                        if (it$iv8 == Composer.Companion.getEmpty()) {
                            object = list;
                            list = object;
                            Function1 value$iv5 = ExploreScreenKt::SharedExploreScreen$lambda$5$15$0;
                            $this$cache$iv4.updateRememberedValue((Object)value$iv5);
                            object16 = value$iv5;
                        } else {
                            object16 = it$iv8;
                        }
                        it$iv8 = (Function1)object16;
                        Object object17 = it$iv8;
                        $this$cache$iv4 = $composer2;
                        it$iv8 = $this$cache$iv4.rememberedValue();
                        if (it$iv8 == Composer.Companion.getEmpty()) {
                            Function1 function120 = object17;
                            object = list;
                            Function1 value$iv5 = ExploreScreenKt::SharedExploreScreen$lambda$5$16$0;
                            list = object;
                            object17 = function120;
                            $this$cache$iv4.updateRememberedValue((Object)value$iv5);
                            object15 = value$iv5;
                        } else {
                            object15 = it$iv8;
                        }
                        it$iv8 = (Function1)object15;
                        Object object18 = it$iv8;
                        $this$cache$iv4 = $composer2;
                        it$iv8 = $this$cache$iv4.rememberedValue();
                        if (it$iv8 == Composer.Companion.getEmpty()) {
                            Function1 value$iv6 = object18;
                            Function1 function121 = object17;
                            object = list;
                            function1 = ExploreScreenKt::SharedExploreScreen$lambda$5$17$0;
                            list = object;
                            object17 = function121;
                            object18 = value$iv6;
                            value$iv6 = function1;
                            $this$cache$iv4.updateRememberedValue((Object)value$iv6);
                            object14 = value$iv6;
                        } else {
                            object14 = it$iv8;
                        }
                        it$iv8 = (Function1)object14;
                        Object object19 = it$iv8;
                        $this$cache$iv4 = $composer2;
                        it$iv8 = $this$cache$iv4.rememberedValue();
                        if (it$iv8 == Composer.Companion.getEmpty()) {
                            function1 = object19;
                            Function1 value$iv7 = object18;
                            Function1 function122 = object17;
                            object = list;
                            function0 = ExploreScreenKt::SharedExploreScreen$lambda$5$18$0;
                            list = object;
                            object17 = function122;
                            object18 = value$iv7;
                            object19 = function1;
                            value$iv7 = function0;
                            $this$cache$iv4.updateRememberedValue((Object)value$iv7);
                            object13 = value$iv7;
                        } else {
                            object13 = it$iv8;
                        }
                        it$iv8 = (Function1)object13;
                        Object object20 = it$iv8;
                        Function1 function123 = ratingSelector;
                        Object object21 = function115;
                        $this$cache$iv4 = $composer2;
                        it$iv8 = $this$cache$iv4.rememberedValue();
                        if (it$iv8 == Composer.Companion.getEmpty()) {
                            it$iv8 = object21;
                            function115 = function123;
                            function0 = object20;
                            function1 = object19;
                            Function1 value$iv8 = object18;
                            Function1 function124 = object17;
                            object = list;
                            Function1 function125 = ExploreScreenKt::SharedExploreScreen$lambda$5$19$0;
                            list = object;
                            object17 = function124;
                            object18 = value$iv8;
                            object19 = function1;
                            object20 = function0;
                            function123 = function115;
                            object21 = it$iv8;
                            value$iv8 = function125;
                            $this$cache$iv4.updateRememberedValue((Object)value$iv8);
                            object12 = value$iv8;
                        } else {
                            object12 = it$iv8;
                        }
                        Function1 function126 = (Function1)object12;
                        ListGenericWithFiltersKt.ListGenericWithFilters(list, object17, object18, object19, object20, function123, object21, function126, defaultSort, StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSearch_anime_placeholder(Res.string.INSTANCE), (Composer)$composer2, (int)0), (Function3)ComposableLambdaKt.rememberComposableLambda((int)1654307718, (boolean)true, (arg_0, arg_1, arg_2) -> ExploreScreenKt.SharedExploreScreen$lambda$5$20(onAnimeClick, category, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54), (Composer)$composer2, 12610992, 6, 0);
                        $composer2.endReplaceGroup();
                    }
                }
                $composer2.endMovableGroup();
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
            String string3;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ExploreScreenKt.SharedExploreScreen$lambda$6(string3, (boolean)var1_1, (boolean)var2_2, (Function1)var3_3, onBack, modifier, exploreViewModel, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1978194915, startOffset=11471, endOffset=13151)
    private static final void CategoryChips(ExploreCategory selectedCategory, boolean showCalendar, boolean isCalendarSelected, Function1<? super ExploreCategory, Unit> onCategorySelected, Function0<Unit> onCalendarClick, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(1978194915);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            ExploreCategory exploreCategory = selectedCategory;
            $dirty |= $composer.changed(exploreCategory == null ? -1 : ((Enum)exploreCategory).ordinal()) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(showCalendar) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(isCalendarSelected) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onCategorySelected) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onCalendarClick) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            List list;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1978194915, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.CategoryChips (ExploreScreen.kt:259)");
            }
            List $this$CategoryChips_u24lambda_u240 = list = CollectionsKt.createListBuilder();
            list.add(CollectionsKt.first(ExploreCategory.Companion.getTabs()));
            if (showCalendar) {
                $this$CategoryChips_u24lambda_u240.add(null);
            }
            $this$CategoryChips_u24lambda_u240.addAll(CollectionsKt.drop((Iterable)ExploreCategory.Companion.getTabs(), (int)1));
            List chips = CollectionsKt.build((List)list);
            LazyListState listState = LazyListStateKt.rememberLazyListState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
            $this$CategoryChips_u24lambda_u240 = PaddingKt.PaddingValues-YgX7TsA$default((float)Dp.constructor-impl((float)16.0f), (float)0.0f, (int)2, null);
            Object object2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Modifier modifier = PaddingKt.padding-VpY3zN4$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)DesktopKeyboardScrollKt.desktopKeyboardScroll$default$73df9cb3((Modifier)Modifier.Companion, listState, chips.size(), true, false, 8), (float)0.0f, (int)1, null), (float)0.0f, (float)Dp.constructor-impl((float)8.0f), (int)1, null);
            Object object3 = listState;
            List list2 = $this$CategoryChips_u24lambda_u240;
            boolean bl = false;
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)object2;
            Object v6 = null;
            Object v7 = null;
            boolean bl2 = false;
            Object v9 = null;
            Object v10 = null;
            listState = $composer;
            boolean invalid$iv2 = $composer.changedInstance((Object)chips) | ($dirty & 0xE) == 4 | ($dirty & 0x380) == 256 | ($dirty & 0x1C00) == 2048 | ($dirty & 0xE000) == 16384;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                Arrangement.Horizontal horizontal2 = horizontal;
                object2 = list2;
                it$iv = object3;
                Modifier invalid$iv2 = modifier;
                Function1 function1 = arg_0 -> ExploreScreenKt.CategoryChips$lambda$1$0(chips, selectedCategory, isCalendarSelected, onCategorySelected, onCalendarClick, arg_0);
                modifier = invalid$iv2;
                object3 = it$iv;
                list2 = object2;
                bl = false;
                horizontal = horizontal2;
                v6 = null;
                v7 = null;
                bl2 = false;
                v9 = null;
                v10 = null;
                Function1 value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function1 function1 = (Function1)object;
            LazyDslKt.LazyRow((Modifier)modifier, (LazyListState)object3, (PaddingValues)list2, (boolean)bl, (Arrangement.Horizontal)horizontal, v6, v7, (boolean)bl2, v9, v10, (Function1)function1, (Composer)$composer, (int)24960, (int)0, (int)1000);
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
            ExploreCategory exploreCategory;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ExploreScreenKt.CategoryChips$lambda$2(exploreCategory, (boolean)var1_1, (boolean)var2_2, (Function1)var3_3, onCalendarClick, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final ExploreUiState SharedExploreScreen$lambda$1(State<ExploreUiState> $state$delegate) {
        State<ExploreUiState> state2 = $state$delegate;
        return (ExploreUiState)state2.getValue();
    }

    private static final boolean SharedExploreScreen$lambda$3(MutableState<Boolean> $showCalendar$delegate) {
        State state2 = (State)$showCalendar$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void SharedExploreScreen$lambda$4(MutableState<Boolean> $showCalendar$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final ParametersHolder SharedExploreScreen$lambda$0$0(String $initialCategory) {
        String string2;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = string2;
        return ParametersHolderKt.parametersOf((Object[])objectArray2);
    }

    private static final MutableState SharedExploreScreen$lambda$2$0() {
        return SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-787628147, startOffset=4424, endOffset=4650)
    private static final Unit SharedExploreScreen$lambda$5$0(State $state$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Object object;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-787628147, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.SharedExploreScreen.<anonymous>.<anonymous> (ExploreScreen.kt:96)");
            }
            object = ExploreScreenKt.SharedExploreScreen$lambda$1((State<ExploreUiState>)object).getSelectedCategory().getDisplayName();
            FontWeight fontWeight = FontWeight.Companion.getBold();
            long l = Color.Companion.getWhite-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)object, null, (long)l, null, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0x180180, (int)0, (int)262074);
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
    @FunctionKeyMeta(key=-1129307061, startOffset=4685, endOffset=5014)
    private static final Unit SharedExploreScreen$lambda$5$1(Function0 $onBack, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Function0 function0;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-1129307061, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.SharedExploreScreen.<anonymous>.<anonymous> (ExploreScreen.kt:103)");
            }
            IconButtonKt.IconButton((Function0)function0, null, (boolean)false, null, null, null, ComposableSingletons$ExploreScreenKt.INSTANCE.getLambda$1831480045$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x180000, (int)62);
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
    private static final Unit SharedExploreScreen$lambda$5$2$0(ExploreViewModel $viewModel, MutableState $showCalendar$delegate, ExploreCategory category) {
        void var2_2;
        ExploreViewModel exploreViewModel;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)category), (String)"category");
        ExploreScreenKt.SharedExploreScreen$lambda$4((MutableState<Boolean>)var1_1, false);
        exploreViewModel.selectCategory((ExploreCategory)var2_2);
        return Unit.INSTANCE;
    }

    private static final Unit SharedExploreScreen$lambda$5$3$0(MutableState $showCalendar$delegate) {
        ExploreScreenKt.SharedExploreScreen$lambda$4((MutableState<Boolean>)$showCalendar$delegate, true);
        return Unit.INSTANCE;
    }

    private static final Unit SharedExploreScreen$lambda$5$4$0(MutableState $showCalendar$delegate) {
        ExploreScreenKt.SharedExploreScreen$lambda$4((MutableState<Boolean>)$showCalendar$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Object SharedExploreScreen$lambda$5$5$0(AnimeWithCount it) {
        AnimeWithCount animeWithCount;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return animeWithCount.getAnime().getId();
    }

    private static final String SharedExploreScreen$lambda$5$6$0(AnimeWithCount it) {
        AnimeWithCount animeWithCount;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return animeWithCount.getAnime().getName();
    }

    private static final String SharedExploreScreen$lambda$5$7$0(AnimeWithCount it) {
        AnimeWithCount animeWithCount;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return animeWithCount.getAnime().getNameAlternative();
    }

    private static final String SharedExploreScreen$lambda$5$8$0(AnimeWithCount it) {
        AnimeWithCount animeWithCount;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return StringsKt.padStart((String)String.valueOf(animeWithCount.getAnime().getId()), (int)10, (char)'0');
    }

    private static final int SharedExploreScreen$lambda$5$9$0(AnimeWithCount it) {
        AnimeWithCount animeWithCount;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return animeWithCount.getEpisodeCount();
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-440128165, startOffset=7172, endOffset=7529)
    private static final Unit SharedExploreScreen$lambda$5$10$0(AnimeWithCount $item, BoxScope $this$AnimeCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimeCard, (String)"$this$AnimeCard");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            AnimeWithCount animeWithCount;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-440128165, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.SharedExploreScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ExploreScreen.kt:161)");
            }
            AnimeIconKt.AnimeIcon-8V94_ZQ(TvKt.getTv((Icons.Filled)Icons.INSTANCE.getDefault()), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSecondary-0d7_KjU(), animeWithCount.getEpisodeCount() + " Capitulos", null, false, $composer, 0, 24);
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
    @FunctionKeyMeta(key=-1474417576, startOffset=6923, endOffset=7618)
    private static final Unit SharedExploreScreen$lambda$5$10(Function1 $onAnimeClick, AnimeWithCount item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)item, (String)"item");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            void var3_3;
            $dirty |= ((var3_3 & 8) == 0 ? $composer.changed((Object)item) : $composer.changedInstance((Object)item)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Function1 function1;
            Function1 function12;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1474417576, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.SharedExploreScreen.<anonymous>.<anonymous>.<anonymous> (ExploreScreen.kt:156)");
            }
            Anime anime = item.getAnime();
            Function1 function13 = function12;
            if (item.getEpisodeCount() > 0) {
                void var1_1;
                $composer.startReplaceGroup(256755909);
                function12 = (Function3)ComposableLambdaKt.rememberComposableLambda((int)-440128165, (boolean)true, (arg_0, arg_1, arg_2) -> ExploreScreenKt.SharedExploreScreen$lambda$5$10$0((AnimeWithCount)var1_1, arg_0, arg_1, arg_2), (Composer)$composer, (int)54);
                $composer.endReplaceGroup();
                function1 = function12;
            } else {
                $composer.startReplaceGroup(257166565);
                $composer.endReplaceGroup();
                function1 = null;
            }
            AnimeCardKt.AnimeCard(anime, (Function1<? super Anime, Unit>)function13, null, 0.0f, function1, $composer, Anime.$stable, 12);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final double SharedExploreScreen$lambda$5$11$0(Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return anime.getVoteAverage();
    }

    private static final long SharedExploreScreen$lambda$5$12$0(Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return anime.getViews();
    }

    private static final long SharedExploreScreen$lambda$5$13$0(Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return anime.getViews();
    }

    private static final double SharedExploreScreen$lambda$5$14$0(Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return anime.getVoteAverage();
    }

    private static final Object SharedExploreScreen$lambda$5$15$0(Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return anime.getId();
    }

    private static final String SharedExploreScreen$lambda$5$16$0(Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return anime.getName();
    }

    private static final String SharedExploreScreen$lambda$5$17$0(Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return anime.getNameAlternative();
    }

    private static final String SharedExploreScreen$lambda$5$18$0(Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return StringsKt.padStart((String)String.valueOf(anime.getId()), (int)10, (char)'0');
    }

    private static final int SharedExploreScreen$lambda$5$19$0(Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return anime.getEpisodeCount();
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-683214592, startOffset=10112, endOffset=10164)
    private static final Unit SharedExploreScreen$lambda$5$20$0(Anime $anime, BoxScope $this$AnimeCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimeCard, (String)"$this$AnimeCard");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Anime anime;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-683214592, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.SharedExploreScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ExploreScreen.kt:219)");
            }
            AnimeMetricsBadgesKt.AnimeMetricsBadges(anime, null, true, $composer, 384, 2);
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
    @FunctionKeyMeta(key=-989069463, startOffset=10268, endOffset=10654)
    private static final Unit SharedExploreScreen$lambda$5$20$1(Anime $anime, BoxScope $this$AnimeCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimeCard, (String)"$this$AnimeCard");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Anime anime;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-989069463, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.SharedExploreScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ExploreScreen.kt:222)");
            }
            AnimeIconKt.AnimeIcon-8V94_ZQ(VisibilityKt.getVisibility((Icons.Filled)Icons.INSTANCE.getDefault()), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), FormatUtilsKt.compactDecimalFormat(anime.getViews()), null, false, $composer, 0, 24);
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
    @FunctionKeyMeta(key=819204296, startOffset=10787, endOffset=11166)
    private static final Unit SharedExploreScreen$lambda$5$20$2(Anime $anime, BoxScope $this$AnimeCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimeCard, (String)"$this$AnimeCard");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Anime anime;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)819204296, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.SharedExploreScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ExploreScreen.kt:231)");
            }
            AnimeIconKt.AnimeIcon-8V94_ZQ(StarKt.getStar((Icons.Filled)Icons.INSTANCE.getDefault()), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSecondary-0d7_KjU(), String.valueOf(anime.getVoteAverage()), null, false, $composer, 0, 24);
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
    @FunctionKeyMeta(key=1654307718, startOffset=9850, endOffset=11324)
    private static final Unit SharedExploreScreen$lambda$5$20(Function1 $onAnimeClick, ExploreCategory $category, Anime anime, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void var1_1;
            Function1 function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1654307718, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.SharedExploreScreen.<anonymous>.<anonymous>.<anonymous> (ExploreScreen.kt:215)");
            }
            Function1 function12 = function1;
            AnimeCardKt.AnimeCard(anime, (Function1<? super Anime, Unit>)function12, null, 0.0f, switch (WhenMappings.$EnumSwitchMapping$0[var1_1.ordinal()]) {
                case 1 -> {
                    $composer.startReplaceGroup(-1268235004);
                    function1 = (Function3)ComposableLambdaKt.rememberComposableLambda((int)-683214592, (boolean)true, (arg_0, arg_1, arg_2) -> ExploreScreenKt.SharedExploreScreen$lambda$5$20$0(anime, arg_0, arg_1, arg_2), (Composer)$composer, (int)54);
                    $composer.endReplaceGroup();
                    yield function1;
                }
                case 2 -> {
                    $composer.startReplaceGroup(-1268103502);
                    function1 = (Function3)ComposableLambdaKt.rememberComposableLambda((int)-989069463, (boolean)true, (arg_0, arg_1, arg_2) -> ExploreScreenKt.SharedExploreScreen$lambda$5$20$1(anime, arg_0, arg_1, arg_2), (Composer)$composer, (int)54);
                    $composer.endReplaceGroup();
                    yield function1;
                }
                case 3 -> {
                    void var2_2;
                    $composer.startReplaceGroup(-1267588871);
                    function1 = (Function3)ComposableLambdaKt.rememberComposableLambda((int)819204296, (boolean)true, (arg_0, arg_1, arg_2) -> ExploreScreenKt.SharedExploreScreen$lambda$5$20$2((Anime)var2_2, arg_0, arg_1, arg_2), (Composer)$composer, (int)54);
                    $composer.endReplaceGroup();
                    yield function1;
                }
                default -> {
                    $composer.startReplaceGroup(-1267114665);
                    $composer.endReplaceGroup();
                    yield null;
                }
            }, $composer, Anime.$stable | 0xE & $dirty, 12);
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
    private static final Unit SharedExploreScreen$lambda$6(String $initialCategory, boolean $showChips, boolean $showCalendarChip, Function1 $onAnimeClick, Function0 $onBack, Modifier $modifier, ExploreViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        block108: {
            boolean bl;
            boolean bl2;
            int n;
            void var3_3;
            String string2;
            Function0 function0;
            Modifier modifier;
            ExploreViewModel exploreViewModel;
            Composer composer;
            int n2;
            int n3;
            block107: {
                int n4;
                int n5;
                block106: {
                    block105: {
                        block104: {
                            int n6;
                            int n7;
                            block103: {
                                block102: {
                                    block101: {
                                        int n8;
                                        int n9;
                                        block100: {
                                            block99: {
                                                block98: {
                                                    int n10;
                                                    int n11;
                                                    block97: {
                                                        block96: {
                                                            block95: {
                                                                int n12;
                                                                int n13;
                                                                block94: {
                                                                    block93: {
                                                                        n3 = $$default;
                                                                        n2 = RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1));
                                                                        composer = $composer;
                                                                        exploreViewModel = $viewModel;
                                                                        modifier = $modifier;
                                                                        function0 = $onBack;
                                                                        string2 = $initialCategory;
                                                                        Intrinsics.checkNotNullParameter((Object)var3_3, (String)"onAnimeClick");
                                                                        composer = composer.startRestartGroup(-1330272640);
                                                                        n = n2;
                                                                        if ((n3 & 1) == 0) break block93;
                                                                        n13 = n;
                                                                        n12 = 6;
                                                                        break block94;
                                                                    }
                                                                    if ((n2 & 6) != 0) break block95;
                                                                    n13 = n;
                                                                    n12 = composer.changed((Object)string2) ? 4 : 2;
                                                                }
                                                                n = n13 | n12;
                                                            }
                                                            if ((n3 & 2) == 0) break block96;
                                                            n11 = n;
                                                            n10 = 48;
                                                            break block97;
                                                        }
                                                        if ((n2 & 0x30) != 0) break block98;
                                                        n11 = n;
                                                        n10 = composer.changed(bl2) ? 32 : 16;
                                                    }
                                                    n = n11 | n10;
                                                }
                                                if ((n3 & 4) == 0) break block99;
                                                n9 = n;
                                                n8 = 384;
                                                break block100;
                                            }
                                            if ((n2 & 0x180) != 0) break block101;
                                            n9 = n;
                                            n8 = composer.changed(bl) ? 256 : 128;
                                        }
                                        n = n9 | n8;
                                    }
                                    if ((n2 & 0xC00) == 0) {
                                        n |= composer.changedInstance((Object)var3_3) ? 2048 : 1024;
                                    }
                                    if ((n3 & 0x10) == 0) break block102;
                                    n7 = n;
                                    n6 = 24576;
                                    break block103;
                                }
                                if ((n2 & 0x6000) != 0) break block104;
                                n7 = n;
                                n6 = composer.changedInstance((Object)function0) ? 16384 : 8192;
                            }
                            n = n7 | n6;
                        }
                        if ((n3 & 0x20) == 0) break block105;
                        n5 = n;
                        n4 = 196608;
                        break block106;
                    }
                    if ((n2 & 0x30000) != 0) break block107;
                    n5 = n;
                    n4 = composer.changed((Object)modifier) ? 131072 : 65536;
                }
                n = n5 | n4;
            }
            if ((n2 & 0x180000) == 0) {
                n |= (n3 & 0x40) == 0 && ((n2 & 0x200000) == 0 ? composer.changed((Object)exploreViewModel) : composer.changedInstance((Object)exploreViewModel)) ? 0x100000 : 524288;
            }
            if (composer.shouldExecute((n & 0x92493) != 599186, n & 1)) {
                Function0 function02;
                Object object;
                Function1 function1;
                Object object2;
                Object object3;
                Object object4;
                Object object5;
                Object object6;
                String string3;
                composer.startDefaults();
                if ((n2 & 1) == 0 || composer.getDefaultsInvalid()) {
                    if ((n3 & 1) != 0) {
                        string2 = "en_emision";
                    }
                    if ((n3 & 2) != 0) {
                        bl2 = true;
                    }
                    if ((n3 & 4) != 0) {
                        bl = false;
                    }
                    if ((n3 & 0x10) != 0) {
                        function0 = null;
                    }
                    if ((n3 & 0x20) != 0) {
                        modifier = (Modifier)Modifier.Companion;
                    }
                    if ((n3 & 0x40) != 0) {
                        Function0 function03;
                        Object object7;
                        string3 = "explore_" + string2;
                        object6 = composer;
                        boolean bl3 = (n & 0xE) == 4;
                        object5 = object6.rememberedValue();
                        if (bl3 || object5 == Composer.Companion.getEmpty()) {
                            Function0 function04 = () -> ExploreScreenKt.SharedExploreScreen$lambda$0$0(string2);
                            object6.updateRememberedValue((Object)function04);
                            object7 = function04;
                        } else {
                            object7 = object5;
                        }
                        Function0 bl4 = function03 = (Function0)object7;
                        object6 = composer;
                        ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent(object6, LocalViewModelStoreOwner.$stable);
                        if (viewModelStoreOwner == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        object4 = viewModelStoreOwner;
                        object5 = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
                        object6 = KoinApplicationKt.currentKoinScope((Composer)object6, (int)0);
                        object5 = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(ExploreViewModel.class), (ViewModelStore)object4.getViewModelStore(), (String)string3, (CreationExtras)object5, null, (Scope)object6, (Function0)bl4);
                        exploreViewModel = (ExploreViewModel)((Object)object5);
                        n &= 0xFFC7FFFF;
                    }
                } else {
                    composer.skipToGroupEnd();
                    if ((n3 & 0x40) != 0) {
                        n &= 0xFFC7FFFF;
                    }
                }
                composer.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-1330272640, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.SharedExploreScreen (ExploreScreen.kt:80)");
                }
                Object object8 = FlowExtKt.collectAsStateWithLifecycle(exploreViewModel.getUiState(), null, null, null, (Composer)composer, (int)0, (int)7);
                Object[] objectArray = new Object[]{};
                object5 = composer;
                object6 = object5.rememberedValue();
                if (object6 == Composer.Companion.getEmpty()) {
                    Object[] objectArray2;
                    objectArray = objectArray2 = objectArray;
                    object6 = ExploreScreenKt::SharedExploreScreen$lambda$2$0;
                    object5.updateRememberedValue(object6);
                    object3 = object6;
                } else {
                    object3 = object6;
                }
                string3 = (Function0)object3;
                object4 = (MutableState)RememberSaveableKt.rememberSaveable((Object[])objectArray, (Function0)string3, (Composer)composer, (int)48);
                string3 = WindowInsetsPadding_skikoKt.statusBarsPadding((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (long)MaterialTheme.INSTANCE.getColorScheme(composer, 6).getBackground-0d7_KjU(), null, (int)2, null));
                Composer function15 = composer;
                object5 = Arrangement.INSTANCE.getTop();
                object6 = Alignment.Companion.getStart();
                object6 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)object5, (Alignment.Horizontal)object6, (Composer)function15, (int)0);
                object5 = string3;
                string3 = object6;
                object6 = function15;
                int function17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)object6, (int)0));
                Object object9 = object6.getCurrentCompositionLocalMap();
                object5 = ComposedModifierKt.materializeModifier((Composer)object6, (Modifier)object5);
                Function0 function03 = ComposeUiNode.Companion.getConstructor();
                if (!(object6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                object6.startReusableNode();
                if (object6.getInserting()) {
                    object6.createNode(function03);
                } else {
                    object6.useNode();
                }
                function03 = Updater.constructor-impl((Composer)object6);
                Updater.set-impl((Composer)function03, (Object)string3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function03, (Object)object9, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function03, (Object)function17, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function03, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function03, (Object)object5, (Function2)ComposeUiNode.Companion.getSetModifier());
                string3 = object6;
                ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                if (!bl2 && function0 != null) {
                    string3.startReplaceGroup(-1140508198);
                    AppBarKt.TopAppBar-gNPyAyM((Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-787628147, (boolean)true, (arg_0, arg_1) -> ExploreScreenKt.SharedExploreScreen$lambda$5$0((State)object8, arg_0, arg_1), (Composer)string3, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1129307061, (boolean)true, (arg_0, arg_1) -> ExploreScreenKt.SharedExploreScreen$lambda$5$1(function0, arg_0, arg_1), (Composer)string3, (int)54)), null, (float)0.0f, null, (TopAppBarColors)TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(MaterialTheme.INSTANCE.getColorScheme((Composer)string3, 6).getBackground-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, (Composer)string3, 0x180000, 62), null, null, (Composer)string3, (int)390, (int)442);
                    string3.endReplaceGroup();
                } else {
                    string3.startReplaceGroup(-1139722100);
                    string3.endReplaceGroup();
                }
                if (bl2) {
                    Object object10;
                    Object object11;
                    string3.startReplaceGroup(-1139619428);
                    ExploreCategory exploreCategory = ExploreScreenKt.SharedExploreScreen$lambda$3((MutableState<Boolean>)object4) ? null : ExploreScreenKt.SharedExploreScreen$lambda$1((State<ExploreUiState>)object8).getSelectedCategory();
                    boolean bl3 = bl;
                    boolean bl4 = ExploreScreenKt.SharedExploreScreen$lambda$3((MutableState<Boolean>)object4);
                    object5 = string3;
                    boolean function110 = composer.changed(object4) | ((n & 0x380000 ^ 0x180000) > 0x100000 && composer.changedInstance((Object)exploreViewModel) || (n & 0x180000) == 0x100000);
                    object9 = object5.rememberedValue();
                    if (function110 || object9 == Composer.Companion.getEmpty()) {
                        boolean function115 = bl4;
                        boolean bl5 = bl3;
                        object2 = exploreCategory;
                        function1 = arg_0 -> ExploreScreenKt.SharedExploreScreen$lambda$5$2$0(exploreViewModel, (MutableState)object4, arg_0);
                        exploreCategory = object2;
                        bl3 = bl5;
                        bl4 = function115;
                        object = function1;
                        object5.updateRememberedValue(object);
                        object11 = object;
                    } else {
                        object11 = object9;
                    }
                    object5 = (Function1)object11;
                    Object object12 = object5;
                    object5 = string3;
                    boolean object27 = string3.changed(object4);
                    object9 = object5.rememberedValue();
                    if (object27 || object9 == Composer.Companion.getEmpty()) {
                        function1 = object12;
                        boolean object29 = bl4;
                        boolean bl6 = bl3;
                        object2 = exploreCategory;
                        function02 = () -> ExploreScreenKt.SharedExploreScreen$lambda$5$3$0((MutableState)object4);
                        exploreCategory = object2;
                        bl3 = bl6;
                        bl4 = object29;
                        object12 = function1;
                        object = function02;
                        object5.updateRememberedValue(object);
                        object10 = object;
                    } else {
                        object10 = object9;
                    }
                    object5 = (Function0)object10;
                    ExploreScreenKt.CategoryChips(exploreCategory, bl3, bl4, (Function1<? super ExploreCategory, Unit>)object12, (Function0<Unit>)object5, (Composer)string3, 0x70 & n >> 3);
                    string3.endReplaceGroup();
                } else {
                    string3.startReplaceGroup(-1139173524);
                    string3.endReplaceGroup();
                }
                if (ExploreScreenKt.SharedExploreScreen$lambda$3((MutableState<Boolean>)object4)) {
                    Object object13;
                    string3.startReplaceGroup(-1139112144);
                    void v20 = var3_3;
                    object5 = string3;
                    boolean object31 = string3.changed(object4);
                    object9 = object5.rememberedValue();
                    if (object31 || object9 == Composer.Companion.getEmpty()) {
                        object2 = v20;
                        v20 = object2;
                        object = () -> ExploreScreenKt.SharedExploreScreen$lambda$5$4$0((MutableState)object4);
                        object5.updateRememberedValue(object);
                        object13 = object;
                    } else {
                        object13 = object9;
                    }
                    object5 = (Function0)object13;
                    CalendarScreen_desktopKt.CalendarScreen((Function1<? super Anime, Unit>)v20, (Function0<Unit>)object5, null, null, (Composer)string3, 0xE & n >> 9, 12);
                    string3.endReplaceGroup();
                } else if (ExploreScreenKt.SharedExploreScreen$lambda$1((State<ExploreUiState>)object8).isLoading()) {
                    string3.startReplaceGroup(-1138872545);
                    UiStateContentKt.LoadingStateContent(null, null, (Composer)string3, 0, 3);
                    string3.endReplaceGroup();
                } else {
                    string3.startReplaceGroup(-1138659637);
                    object5 = ExploreScreenKt.SharedExploreScreen$lambda$1((State<ExploreUiState>)object8).getSelectedCategory();
                    string3.startMovableGroup(-1006560276, object5);
                    switch (WhenMappings.$EnumSwitchMapping$0[((Enum)object5).ordinal()]) {
                        case 4: 
                        case 5: {
                            Object object14;
                            Object object15;
                            Object object16;
                            Object object17;
                            Function1 function12;
                            Object object18;
                            string3.startReplaceGroup(-1138599838);
                            Object object19 = ExploreScreenKt.SharedExploreScreen$lambda$1((State<ExploreUiState>)object8).getAnimesWithCount();
                            object9 = string3;
                            object = object9.rememberedValue();
                            if (object == Composer.Companion.getEmpty()) {
                                object2 = object19;
                                object19 = object2;
                                object4 = ExploreScreenKt::SharedExploreScreen$lambda$5$5$0;
                                object9.updateRememberedValue(object4);
                                object18 = object4;
                            } else {
                                object18 = object;
                            }
                            Function1 function13 = function12 = (Function1)object18;
                            object9 = string3;
                            object = object9.rememberedValue();
                            if (object == Composer.Companion.getEmpty()) {
                                Function1 function14 = function13;
                                object2 = object19;
                                Function1 function118 = ExploreScreenKt::SharedExploreScreen$lambda$5$6$0;
                                object19 = object2;
                                function13 = function14;
                                object4 = function118;
                                object9.updateRememberedValue(object4);
                                object17 = object4;
                            } else {
                                object17 = object;
                            }
                            Function1 function16 = function12 = (Function1)object17;
                            object9 = string3;
                            object = object9.rememberedValue();
                            if (object == Composer.Companion.getEmpty()) {
                                Function1 function121 = function16;
                                Function1 function18 = function13;
                                object2 = object19;
                                function1 = ExploreScreenKt::SharedExploreScreen$lambda$5$7$0;
                                object19 = object2;
                                function13 = function18;
                                function16 = function121;
                                object4 = function1;
                                object9.updateRememberedValue(object4);
                                object16 = object4;
                            } else {
                                object16 = object;
                            }
                            Function1 function19 = function12 = (Function1)object16;
                            object9 = string3;
                            object = object9.rememberedValue();
                            if (object == Composer.Companion.getEmpty()) {
                                function1 = function19;
                                Function1 function123 = function16;
                                Function1 function110 = function13;
                                object2 = object19;
                                function02 = ExploreScreenKt::SharedExploreScreen$lambda$5$8$0;
                                object19 = object2;
                                function13 = function110;
                                function16 = function123;
                                function19 = function1;
                                object4 = function02;
                                object9.updateRememberedValue(object4);
                                object15 = object4;
                            } else {
                                object15 = object;
                            }
                            Function1 function111 = function12 = (Function1)object15;
                            Function1 function112 = null;
                            Function1 function113 = null;
                            object9 = string3;
                            object = object9.rememberedValue();
                            if (object == Composer.Companion.getEmpty()) {
                                function02 = function111;
                                function1 = function19;
                                Function1 function126 = function16;
                                Function1 function114 = function13;
                                object2 = object19;
                                Function1 function115 = ExploreScreenKt::SharedExploreScreen$lambda$5$9$0;
                                object19 = object2;
                                function13 = function114;
                                function16 = function126;
                                function19 = function1;
                                function111 = function02;
                                function112 = null;
                                function113 = null;
                                object4 = function115;
                                object9.updateRememberedValue(object4);
                                object14 = object4;
                            } else {
                                object14 = object;
                            }
                            function12 = (Function1)object14;
                            ListGenericWithFiltersKt.ListGenericWithFilters(object19, function13, function16, function19, function111, function112, function113, function12, null, StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSearch_anime_placeholder(Res.string.INSTANCE), (Composer)string3, (int)0), (Function3)ComposableLambdaKt.rememberComposableLambda((int)-1474417576, (boolean)true, (arg_0, arg_1, arg_2) -> ExploreScreenKt.SharedExploreScreen$lambda$5$10((Function1)var3_3, arg_0, arg_1, arg_2), (Composer)string3, (int)54), (Composer)string3, 12610992, 6, 352);
                            string3.endReplaceGroup();
                            break;
                        }
                        default: {
                            Object object20;
                            Object object21;
                            Object object22;
                            Object object23;
                            Object object24;
                            SortOption sortOption;
                            string3.startReplaceGroup(-1137159733);
                            switch (WhenMappings.$EnumSwitchMapping$0[((Enum)object5).ordinal()]) {
                                case 1: {
                                    Object object25;
                                    Object object26;
                                    string3.startReplaceGroup(-1136953738);
                                    sortOption = SortOption.RECENT_FIRST;
                                    object4 = string3;
                                    Object function129 = object4.rememberedValue();
                                    if (function129 == Composer.Companion.getEmpty()) {
                                        Function1 function116 = ExploreScreenKt::SharedExploreScreen$lambda$5$11$0;
                                        object4.updateRememberedValue((Object)function116);
                                        object26 = function116;
                                    } else {
                                        object26 = function129;
                                    }
                                    object4 = (Function1)object26;
                                    object9 = object4;
                                    object4 = string3;
                                    Object object27 = object4.rememberedValue();
                                    if (object27 == Composer.Companion.getEmpty()) {
                                        Function1 function117 = ExploreScreenKt::SharedExploreScreen$lambda$5$12$0;
                                        object4.updateRememberedValue((Object)function117);
                                        object25 = function117;
                                    } else {
                                        object25 = object27;
                                    }
                                    object4 = (Function1)object25;
                                    string3.endReplaceGroup();
                                    break;
                                }
                                case 2: {
                                    Object object28;
                                    string3.startReplaceGroup(-1136684317);
                                    sortOption = SortOption.VIEWS_DESC;
                                    object9 = null;
                                    object4 = string3;
                                    Object object29 = object4.rememberedValue();
                                    if (object29 == Composer.Companion.getEmpty()) {
                                        Function1 function118 = ExploreScreenKt::SharedExploreScreen$lambda$5$13$0;
                                        object4.updateRememberedValue((Object)function118);
                                        object28 = function118;
                                    } else {
                                        object28 = object29;
                                    }
                                    object4 = (Function1)object28;
                                    string3.endReplaceGroup();
                                    break;
                                }
                                case 3: {
                                    Object object30;
                                    string3.startReplaceGroup(-1136368458);
                                    sortOption = SortOption.RATING_DESC;
                                    object4 = string3;
                                    Object object31 = object4.rememberedValue();
                                    if (object31 == Composer.Companion.getEmpty()) {
                                        Function1 function119 = ExploreScreenKt::SharedExploreScreen$lambda$5$14$0;
                                        object4.updateRememberedValue((Object)function119);
                                        object30 = function119;
                                    } else {
                                        object30 = object31;
                                    }
                                    object4 = (Function1)object30;
                                    object9 = object4;
                                    object4 = null;
                                    string3.endReplaceGroup();
                                    break;
                                }
                                default: {
                                    string3.startReplaceGroup(-1136060442);
                                    string3.endReplaceGroup();
                                    sortOption = SortOption.RECENT_FIRST;
                                    object9 = null;
                                    object4 = null;
                                }
                            }
                            Object object32 = ExploreScreenKt.SharedExploreScreen$lambda$1((State<ExploreUiState>)object8).getAnimes();
                            object = string3;
                            object8 = object.rememberedValue();
                            if (object8 == Composer.Companion.getEmpty()) {
                                object2 = object32;
                                object32 = object2;
                                Function1 function120 = ExploreScreenKt::SharedExploreScreen$lambda$5$15$0;
                                object.updateRememberedValue((Object)function120);
                                object24 = function120;
                            } else {
                                object24 = object8;
                            }
                            object8 = (Function1)object24;
                            Function1 function121 = object8;
                            object = string3;
                            object8 = object.rememberedValue();
                            if (object8 == Composer.Companion.getEmpty()) {
                                Function1 function122 = function121;
                                object2 = object32;
                                Function1 function123 = ExploreScreenKt::SharedExploreScreen$lambda$5$16$0;
                                object32 = object2;
                                function121 = function122;
                                Function1 function124 = function123;
                                object.updateRememberedValue((Object)function124);
                                object23 = function124;
                            } else {
                                object23 = object8;
                            }
                            object8 = (Function1)object23;
                            Function1 function125 = object8;
                            object = string3;
                            object8 = object.rememberedValue();
                            if (object8 == Composer.Companion.getEmpty()) {
                                Function1 function126 = function125;
                                Function1 function127 = function121;
                                object2 = object32;
                                function1 = ExploreScreenKt::SharedExploreScreen$lambda$5$17$0;
                                object32 = object2;
                                function121 = function127;
                                function125 = function126;
                                Function1 function128 = function1;
                                object.updateRememberedValue((Object)function128);
                                object22 = function128;
                            } else {
                                object22 = object8;
                            }
                            object8 = (Function1)object22;
                            Function1 function129 = object8;
                            object = string3;
                            object8 = object.rememberedValue();
                            if (object8 == Composer.Companion.getEmpty()) {
                                function1 = function129;
                                Function1 function130 = function125;
                                Function1 function131 = function121;
                                object2 = object32;
                                function02 = ExploreScreenKt::SharedExploreScreen$lambda$5$18$0;
                                object32 = object2;
                                function121 = function131;
                                function125 = function130;
                                function129 = function1;
                                Function0 function04 = function02;
                                object.updateRememberedValue((Object)function04);
                                object21 = function04;
                            } else {
                                object21 = object8;
                            }
                            object8 = (Function1)object21;
                            Function1 function132 = object8;
                            Object object33 = object9;
                            Object object34 = object4;
                            object = string3;
                            object8 = object.rememberedValue();
                            if (object8 == Composer.Companion.getEmpty()) {
                                object8 = object34;
                                object4 = object33;
                                function02 = function132;
                                function1 = function129;
                                Function1 function133 = function125;
                                Function1 function134 = function121;
                                object2 = object32;
                                Function1 function135 = ExploreScreenKt::SharedExploreScreen$lambda$5$19$0;
                                object32 = object2;
                                function121 = function134;
                                function125 = function133;
                                function129 = function1;
                                function132 = function02;
                                object33 = object4;
                                object34 = object8;
                                Function1 function136 = function135;
                                object.updateRememberedValue((Object)function136);
                                object20 = function136;
                            } else {
                                object20 = object8;
                            }
                            object8 = (Function1)object20;
                            ListGenericWithFiltersKt.ListGenericWithFilters(object32, function121, function125, function129, function132, object33, object34, object8, sortOption, StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSearch_anime_placeholder(Res.string.INSTANCE), (Composer)string3, (int)0), (Function3)ComposableLambdaKt.rememberComposableLambda((int)1654307718, (boolean)true, (arg_0, arg_1, arg_2) -> ExploreScreenKt.SharedExploreScreen$lambda$5$20((Function1)var3_3, (ExploreCategory)((Object)object5), arg_0, arg_1, arg_2), (Composer)string3, (int)54), (Composer)string3, 12610992, 6, 0);
                            string3.endReplaceGroup();
                        }
                    }
                    string3.endMovableGroup();
                    string3.endReplaceGroup();
                }
                object6.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block108;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ExploreScreenKt.SharedExploreScreen$lambda$6(string2, bl2, bl, (Function1)var3_3, function0, modifier, exploreViewModel, n2, n3, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CategoryChips$lambda$1$0(List $chips, ExploreCategory $selectedCategory, boolean $isCalendarSelected, Function1 $onCategorySelected, Function0 $onCalendarClick, LazyListScope $this$LazyRow) {
        void var3_3;
        void var2_2;
        void var1_1;
        List list;
        List items$iv;
        void $this$items_u24default$iv;
        Intrinsics.checkNotNullParameter((Object)$this$LazyRow, (String)"$this$LazyRow");
        Function1 contentType$iv = CategoryChips$lambda$1$0$$inlined$items$default$1.INSTANCE;
        $this$items_u24default$iv.items(items$iv.size(), null, (Function1)new Function1<Integer, Object>(contentType$iv, items$iv){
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
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)802480018, (boolean)true, (Object)new Function4<LazyItemScope, Integer, Composer, Integer, Unit>(list, (ExploreCategory)var1_1, (boolean)var2_2, (Function1)var3_3, $onCalendarClick){
            private /* synthetic */ List $items;
            private /* synthetic */ ExploreCategory $selectedCategory$inlined;
            private /* synthetic */ boolean $isCalendarSelected$inlined;
            private /* synthetic */ Function1 $onCategorySelected$inlined;
            private /* synthetic */ Function0 $onCalendarClick$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$selectedCategory$inlined = exploreCategory;
                this.$isCalendarSelected$inlined = bl;
                this.$onCategorySelected$inlined = function1;
                this.$onCalendarClick$inlined = function0;
            }

            /*
             * Unable to fully structure code
             */
            @Composable
            @FunctionKeyMeta(key=802480018, startOffset=8961, endOffset=8999)
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                block12: {
                    block10: {
                        block11: {
                            $dirty = $changed;
                            if (($changed & 6) == 0) {
                                $dirty |= $composer.changed((Object)$this$items) != false ? 4 : 2;
                            }
                            if (($changed & 48) == 0) {
                                $dirty |= $composer.changed(it) != false ? 32 : 16;
                            }
                            if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) break block10;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart((int)802480018, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                            }
                            $this$items = 14 & $dirty;
                            it = $composer;
                            category = (ExploreCategory)this.$items.get(it);
                            $composer.startReplaceGroup(-732603257);
                            if (category != null) {
                                v0 = this.$selectedCategory$inlined;
                                v1 = (v0 != null ? v0.getTabCategory() : null) == category;
                            } else {
                                v1 = this.$isCalendarSelected$inlined;
                            }
                            $changed = $composer;
                            if (($changed & 112 ^ 48) <= 32) break block11;
                            v2 = category;
                            if ($composer.changed(v2 == null ? -1 : ((Enum)v2).ordinal())) ** GOTO lbl-1000
                        }
                        if (($changed & 48) == 32) lbl-1000:
                        // 2 sources

                        {
                            v3 = true;
                        } else {
                            v3 = false;
                        }
                        invalid$iv = v3 | $composer.changed((Object)this.$onCategorySelected$inlined) | $composer.changed((Object)this.$onCalendarClick$inlined);
                        it$iv = $this$cache$iv.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            invalid$iv = v1;
                            it$iv = (Function0)new Function0<Unit>(category, (Function1<? super ExploreCategory, Unit>)this.$onCategorySelected$inlined, (Function0<Unit>)this.$onCalendarClick$inlined){
                                private /* synthetic */ ExploreCategory $category;
                                private /* synthetic */ Function1<ExploreCategory, Unit> $onCategorySelected;
                                private /* synthetic */ Function0<Unit> $onCalendarClick;
                                {
                                    void var3_3;
                                    void var2_2;
                                    void var1_1;
                                    this.$category = var1_1;
                                    this.$onCategorySelected = var2_2;
                                    this.$onCalendarClick = var3_3;
                                }

                                private void invoke() {
                                    if (this.$category != null) {
                                        this.$onCategorySelected.invoke((Object)((Object)this.$category));
                                        return;
                                    }
                                    this.$onCalendarClick.invoke();
                                }
                            };
                            v1 = invalid$iv;
                            value$iv = it$iv;
                            $this$cache$iv.updateRememberedValue(value$iv);
                            v4 = var1_3;
                        } else {
                            v4 = it$iv;
                        }
                        v5 = (Function0)v4;
                        var1_4 = v5;
                        var1_4 = FilterChipDefaults.INSTANCE;
                        var16_12 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer, 6).getError-0d7_KjU();
                        var18_13 = Color.Companion.getWhite-0d7_KjU();
                        var20_14 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer, 6).getSurface-0d7_KjU();
                        var22_15 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                        ChipKt.FilterChip((boolean)v1, (Function0)v5, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)663833228, (boolean)true, (Object)new Function2<Composer, Integer, Unit>((ExploreCategory)var3_7){
                            private /* synthetic */ ExploreCategory $category;
                            {
                                void var1_1;
                                this.$category = var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            @Composable
                            @ComposableTarget(applier="androidx.compose.ui.UiComposable")
                            @FunctionKeyMeta(key=663833228, startOffset=12721, endOffset=12768)
                            private void invoke(Composer $composer, int $changed) {
                                if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
                                    Object object;
                                    if (ComposerKt.isTraceInProgress()) {
                                        void var2_2;
                                        ComposerKt.traceEventStart((int)663833228, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.CategoryChips.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ExploreScreen.kt:281)");
                                    }
                                    if ((object = this.$category) == null || (object = object.getDisplayName()) == null) {
                                        object = "Calendario";
                                    }
                                    TextKt.Text-Nvy7gAk((String)object, null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
                                    if (ComposerKt.isTraceInProgress()) {
                                        return;
                                    }
                                } else {
                                    void var1_1;
                                    var1_1.skipToGroupEnd();
                                }
                            }
                        }, (Composer)$composer, (int)54)), null, (boolean)false, null, null, null, (SelectableChipColors)var1_4.filterChipColors-XqyqHi0(var20_14, var22_15, 0L, 0L, 0L, 0L, 0L, var16_12, 0L, var18_13, 0L, 0L, (Composer)$composer, 0x30000030, 384, 3452), null, null, null, null, null, (Composer)$composer, (int)384, (int)0, (int)16120);
                        var2_6.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            return;
                        }
                        break block12;
                    }
                    var3_7.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CategoryChips$lambda$2(ExploreCategory $selectedCategory, boolean $showCalendar, boolean $isCalendarSelected, Function1 $onCategorySelected, Function0 $onCalendarClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ExploreScreenKt.CategoryChips($selectedCategory, (boolean)var1_1, (boolean)var2_2, (Function1<? super ExploreCategory, Unit>)var3_3, (Function0<Unit>)$onCalendarClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ExploreCategory.values().length];
            try {
                nArray[ExploreCategory.ANIMES.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ExploreCategory.MOST_VIEWED.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ExploreCategory.POPULARS.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ExploreCategory.LATINOS.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ExploreCategory.CASTELLANOS.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

