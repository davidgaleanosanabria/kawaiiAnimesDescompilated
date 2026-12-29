package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SelectableChipColors;
import androidx.compose.material3.SelectableChipElevation;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSpecialDay;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.UiStateContentKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import java.util.ArrayList;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.compose.resources.StringResourcesKt;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* JADX INFO: compiled from: CalendarScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001aU\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0001b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b\u001a}\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00160\u00032\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00180\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u001b¨\u0006\u001c²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002"}, d2 = {"CalendarScreenContent", "", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DaySection", "dayName", "", "animes", "", "episodeLabel", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarEpisodeLabel;", "isFollowed", "", "specialDay", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarUiState;"})
@SourceDebugExtension({"SMAP\nCalendarScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarScreenKt\n+ 2 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,267:1\n54#2:268\n48#2,9:269\n70#3:278\n67#3,9:279\n77#3:483\n81#4,6:288\n88#4,6:303\n81#4,6:320\n88#4,6:335\n81#4,6:350\n88#4,6:365\n96#4:386\n81#4,6:396\n88#4,6:411\n96#4:421\n81#4,6:435\n88#4,6:450\n96#4:474\n96#4:478\n96#4:482\n81#4,6:495\n88#4,6:510\n81#4,6:525\n88#4,6:540\n96#4:551\n96#4:564\n402#5,9:294\n411#5:309\n402#5,9:326\n411#5:341\n402#5,9:356\n411#5:371\n412#5,2:384\n402#5,9:402\n411#5:417\n412#5,2:419\n402#5,9:441\n411#5:456\n412#5,2:472\n412#5,2:476\n412#5,2:480\n402#5,9:501\n411#5:516\n402#5,9:531\n411#5:546\n412#5,2:549\n412#5,2:562\n87#6:310\n84#6,9:311\n87#6,6:390\n94#6:422\n87#6:426\n85#6,8:427\n94#6:475\n94#6:479\n87#6:484\n83#6,10:485\n94#6:565\n142#7:342\n142#7:343\n142#7:388\n142#7:389\n142#7:418\n142#7:424\n142#7:425\n142#7:517\n142#7:518\n142#7:547\n142#7:548\n142#7:553\n142#7:554\n142#7:555\n99#8,6:344\n106#8:387\n99#8,6:519\n106#8:552\n1047#9,6:372\n1047#9,6:378\n1047#9,6:459\n1047#9,6:465\n1047#9,6:556\n75#10:423\n2208#11,2:457\n2210#11:471\n85#12:566\n169#13,13:567\n*S KotlinDebug\n*F\n+ 1 CalendarScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarScreenKt\n*L\n78#1:268\n78#1:269,9\n82#1:278\n82#1:279,9\n82#1:483\n82#1:288,6\n82#1:303,6\n87#1:320,6\n87#1:335,6\n117#1:350,6\n117#1:365,6\n117#1:386\n139#1:396,6\n139#1:411,6\n139#1:421\n154#1:435,6\n154#1:450,6\n154#1:474\n87#1:478\n82#1:482\n194#1:495,6\n194#1:510,6\n195#1:525,6\n195#1:540,6\n195#1:551\n194#1:564\n82#1:294,9\n82#1:309\n87#1:326,9\n87#1:341\n117#1:356,9\n117#1:371\n117#1:384,2\n139#1:402,9\n139#1:417\n139#1:419,2\n154#1:441,9\n154#1:456\n154#1:472,2\n87#1:476,2\n82#1:480,2\n194#1:501,9\n194#1:516\n195#1:531,9\n195#1:546\n195#1:549,2\n194#1:562,2\n87#1:310\n87#1:311,9\n139#1:390,6\n139#1:422\n154#1:426\n154#1:427,8\n154#1:475\n87#1:479\n194#1:484\n194#1:485,10\n194#1:565\n120#1:342\n121#1:343\n142#1:388\n144#1:389\n146#1:418\n158#1:424\n159#1:425\n196#1:517\n198#1:518\n218#1:547\n219#1:548\n224#1:553\n230#1:554\n236#1:555\n117#1:344,6\n117#1:387\n195#1:519,6\n195#1:552\n126#1:372,6\n131#1:378,6\n166#1:459,6\n167#1:465,6\n237#1:556,6\n153#1:423\n161#1:457,2\n161#1:471\n80#1:566\n238#1:567,13\n*E\n"})
public final class CalendarScreenKt {
    private static final Unit DaySection$lambda$1(String $dayName, List $animes, Function1 $onAnimeClick, Function1 $episodeLabel, Function1 $isFollowed, ChristmasSpecialDay $specialDay, int $$changed, int $$default, Composer $composer, int $force) {
        DaySection($dayName, $animes, $onAnimeClick, $episodeLabel, $isFollowed, $specialDay, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final CalendarUiState CalendarScreenContent$lambda$0(State<CalendarUiState> state) {
        return (CalendarUiState) state.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -498489841, startOffset = 4028, endOffset = 4357)
    @Composable
    private static final Unit CalendarScreenContent$lambda$1$0$0(Function0 $onBack, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-498489841, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreenContent.<anonymous>.<anonymous>.<anonymous> (CalendarScreen.kt:100)");
            }
            ComposableSingletons$CalendarScreenKt composableSingletons$CalendarScreenKt = ComposableSingletons$CalendarScreenKt.INSTANCE;
            IconButtonKt.IconButton($onBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$CalendarScreenKt.lambda$1968831149, $composer, 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit CalendarScreenContent$lambda$1$0$1$0$0(CalendarViewModel $viewModel) {
        $viewModel.setOnlyFollowed(false);
        return Unit.INSTANCE;
    }

    private static final Unit CalendarScreenContent$lambda$1$0$1$1$0(CalendarViewModel $viewModel) {
        $viewModel.toggleOnlyFollowed();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 190016471, startOffset = 5281, endOffset = 5379)
    @Composable
    private static final Unit CalendarScreenContent$lambda$1$0$1$2(State $state$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(190016471, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CalendarScreen.kt:132)");
            }
            TextKt.Text-Nvy7gAk("★ Siguiendo (" + CalendarScreenContent$lambda$0($state$delegate).getTotalFollowedInWeek() + ")", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final CalendarEpisodeLabel CalendarScreenContent$lambda$1$0$3$0$0$0(int $index, State $state$delegate, Anime anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        return CalendarScreenContent$lambda$0($state$delegate).episodeLabel($index + 1, anime.getId());
    }

    private static final boolean CalendarScreenContent$lambda$1$0$3$0$1$0(State $state$delegate, Anime anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        return CalendarScreenContent$lambda$0($state$delegate).isFollowed(anime.getId());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0555  */
    /* JADX WARN: Code duplicated, block: B:102:0x0559  */
    /* JADX WARN: Code duplicated, block: B:108:0x057b  */
    /* JADX WARN: Code duplicated, block: B:114:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:117:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:120:0x0603 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0100  */
    /* JADX WARN: Code duplicated, block: B:53:0x0104  */
    /* JADX WARN: Code duplicated, block: B:56:0x0111  */
    /* JADX WARN: Code duplicated, block: B:58:0x0119  */
    /* JADX WARN: Code duplicated, block: B:61:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x0194  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x029a  */
    /* JADX WARN: Code duplicated, block: B:74:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:75:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:78:0x0368  */
    /* JADX WARN: Code duplicated, block: B:79:0x041a  */
    /* JADX WARN: Code duplicated, block: B:82:0x044f  */
    /* JADX WARN: Code duplicated, block: B:83:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:89:0x0521  */
    /* JADX WARN: Code duplicated, block: B:93:0x0532  */
    /* JADX WARN: Code duplicated, block: B:94:0x0536  */
    /* JADX WARN: Code duplicated, block: B:97:0x0543  */
    /* JADX WARN: Code duplicated, block: B:98:0x0547  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 75906926, startOffset = 7428, endOffset = 10712)
    @Composable
    private static final void DaySection(String dayName, List<Anime> list, Function1<? super Anime, Unit> function1, Function1<? super Anime, CalendarEpisodeLabel> function2, Function1<? super Anime, Boolean> function3, ChristmasSpecialDay specialDay, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Modifier modifier;
        LazyListState lazyListState;
        PaddingValues paddingValues;
        boolean z2;
        Arrangement.Horizontal horizontal;
        Alignment.Vertical vertical;
        FlingBehavior flingBehavior;
        boolean z3;
        OverscrollEffect overscrollEffect;
        LazyLayoutCacheWindow lazyLayoutCacheWindow;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean invalid$iv;
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(75906926);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(dayName) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 16384 : 8192;
        }
        if ((i & 32) == 0) {
            if (($changed & 196608) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(specialDay) ? 131072 : 65536;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 32) != 0) {
                    specialDay = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(75906926, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DaySection (CalendarScreen.kt:192)");
                }
                Modifier modifier$iv = Modifier.Companion;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16.0f), 0.0f, 2, (Object) null);
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(dayName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 1572864 | (14 & $dirty), 0, 131002);
                if (specialDay != null) {
                    $composer2.startReplaceGroup(-1805893394);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1806572821);
                    Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
                    TextKt.Text-Nvy7gAk(specialDay.getBadgeText(), PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, shapeRoundedCornerShape), ColorKt.Color(4281017104L), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(ColorKt.Color(4294956367L), 0.42f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shapeRoundedCornerShape), Dp.constructor-impl(9.0f), Dp.constructor-impl(3.0f)), ColorKt.Color(4294959234L), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelSmall(), $composer2, 1573248, 24960, 110520);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                if (list.isEmpty()) {
                    $composer2.startReplaceGroup(-957261223);
                    TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getCalendar_no_broadcasts(Res.string.INSTANCE), $composer2, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(16.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 432, 0, 262136);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-956984331);
                    Modifier modifierFocusable$default = FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null);
                    Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dimens.INSTANCE.m1853itemSpacingchRvn1I($composer2, 6));
                    modifier = modifierFocusable$default;
                    lazyListState = null;
                    paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl(16.0f), 0.0f, 2, (Object) null);
                    z2 = false;
                    horizontal = horizontal2;
                    vertical = null;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    if (($dirty & 112) != 32 || (($dirty & 64) != 0 && $composer2.changedInstance(list))) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (($dirty & 7168) == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z8 = z4 | z5;
                    if (($dirty & 57344) == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z9 = z8 | z6;
                    if (($dirty & 896) == 256) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    invalid$iv = z9 | z7;
                    Object it$iv = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = (v4) -> {
                            return DaySection$lambda$0$1$0(r0, r1, r2, r3, v4);
                        };
                        modifier = modifier;
                        lazyListState = null;
                        paddingValues = paddingValues;
                        z2 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z2, horizontal, vertical, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 390, 0, 1002);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                ChristmasSpecialDay christmasSpecialDay = specialDay;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return DaySection$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 196608;
        $dirty = i2 | i3;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 32) != 0) {
                specialDay = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(75906926, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DaySection (CalendarScreen.kt:192)");
            }
            Modifier modifier$iv3 = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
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
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16.0f), 0.0f, 2, (Object) null);
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(dayName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 1572864 | (14 & $dirty), 0, 131002);
            if (specialDay != null) {
                $composer2.startReplaceGroup(-1805893394);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1806572821);
                Shape shapeRoundedCornerShape2 = RoundedCornerShapeKt.RoundedCornerShape(50);
                TextKt.Text-Nvy7gAk(specialDay.getBadgeText(), PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, shapeRoundedCornerShape2), ColorKt.Color(4281017104L), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(ColorKt.Color(4294956367L), 0.42f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shapeRoundedCornerShape2), Dp.constructor-impl(9.0f), Dp.constructor-impl(3.0f)), ColorKt.Color(4294959234L), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelSmall(), $composer2, 1573248, 24960, 110520);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            if (list.isEmpty()) {
                $composer2.startReplaceGroup(-957261223);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getCalendar_no_broadcasts(Res.string.INSTANCE), $composer2, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(16.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 432, 0, 262136);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-956984331);
                Modifier modifierFocusable$default2 = FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null);
                Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dimens.INSTANCE.m1853itemSpacingchRvn1I($composer2, 6));
                modifier = modifierFocusable$default2;
                lazyListState = null;
                paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl(16.0f), 0.0f, 2, (Object) null);
                z2 = false;
                horizontal = horizontal3;
                vertical = null;
                flingBehavior = null;
                z3 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                if (($dirty & 112) != 32) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (($dirty & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z10 = z4 | z5;
                if (($dirty & 57344) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z11 = z10 | z6;
                if (($dirty & 896) == 256) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                invalid$iv = z11 | z7;
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv2 = (v4) -> {
                        return DaySection$lambda$0$1$0(r0, r1, r2, r3, v4);
                    };
                    modifier = modifier;
                    lazyListState = null;
                    paddingValues = paddingValues;
                    z2 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv2);
                    obj = value$iv2;
                } else {
                    Object value$iv3 = (v4) -> {
                        return DaySection$lambda$0$1$0(r0, r1, r2, r3, v4);
                    };
                    modifier = modifier;
                    lazyListState = null;
                    paddingValues = paddingValues;
                    z2 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv3);
                    obj = value$iv3;
                }
                LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z2, horizontal, vertical, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 390, 0, 1002);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ChristmasSpecialDay christmasSpecialDay2 = specialDay;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return DaySection$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Object DaySection$lambda$0$1$0$0(Anime it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getId());
    }

    private static final Unit DaySection$lambda$0$1$0(final List $animes, final Function1 $episodeLabel, final Function1 $isFollowed, final Function1 $onAnimeClick, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final Function1 key$iv = CalendarScreenKt::DaySection$lambda$0$1$0$0;
        final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreenKt$DaySection$lambda$0$1$0$$inlined$items$default$1
            private static Void invoke$177114cc() {
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return null;
            }
        };
        $this$LazyRow.items($animes.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreenKt$DaySection$lambda$0$1$0$$inlined$items$default$2
            private Object invoke(int index) {
                return key$iv.invoke($animes.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return key$iv.invoke($animes.get(((Number) p1).intValue()));
            }
        } : null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreenKt$DaySection$lambda$0$1$0$$inlined$items$default$3
            private Object invoke(int index) {
                return contentType$iv.invoke($animes.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return contentType$iv.invoke($animes.get(((Number) p1).intValue()));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreenKt$DaySection$lambda$0$1$0$$inlined$items$default$4
            @FunctionKeyMeta(key = 802480018, startOffset = 8961, endOffset = 8999)
            @Composable
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                }
                int $changed2 = 14 & $dirty;
                Anime anime = (Anime) $animes.get(it);
                $composer.startReplaceGroup(-835988111);
                CalendarEpisodeLabel release = (CalendarEpisodeLabel) $episodeLabel.invoke(anime);
                boolean followed = ((Boolean) $isFollowed.invoke(anime)).booleanValue();
                Modifier modifier$iv = SizeKt.width-3ABfNKs(Modifier.Companion, Dimens.INSTANCE.m1850calendarItemWidthchRvn1I($composer, 6));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                AnimeCardKt.AnimeCard(anime, $onAnimeClick, null, 0.0f, null, $composer, Anime.$stable | (14 & ($changed2 >> 3)), 28);
                if (followed) {
                    $composer.startReplaceGroup(1582941596);
                    TextKt.Text-Nvy7gAk("★ Siguiendo", (Modifier) null, ColorKt.Color(4294956367L), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelSmall(), $composer, 1573254, 24960, 110522);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(1583350827);
                    $composer.endReplaceGroup();
                }
                TextKt.Text-Nvy7gAk(release.getText(), (Modifier) null, release.getReleased() ? ColorKt.Color(4286695300L) : ColorKt.Color(4290688203L), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), $composer, 0, 0, 131066);
                $composer.endNode();
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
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
                    Object obj = $animes.get(iIntValue);
                    int i2 = 14 & i;
                    Anime anime = (Anime) obj;
                    composer.startReplaceGroup(-835988111);
                    CalendarEpisodeLabel calendarEpisodeLabel = (CalendarEpisodeLabel) $episodeLabel.invoke(anime);
                    boolean zBooleanValue = ((Boolean) $isFollowed.invoke(anime)).booleanValue();
                    Modifier modifier = SizeKt.width-3ABfNKs(Modifier.Companion, Dimens.INSTANCE.m1850calendarItemWidthchRvn1I(composer, 6));
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f)), Alignment.Companion.getStart(), composer, 6);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifier);
                    Function0 constructor = ComposeUiNode.Companion.getConstructor();
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor);
                    } else {
                        composer.useNode();
                    }
                    Composer composer2 = Updater.constructor-impl(composer);
                    Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    AnimeCardKt.AnimeCard(anime, $onAnimeClick, null, 0.0f, null, composer, Anime.$stable | (14 & (i2 >> 3)), 28);
                    if (zBooleanValue) {
                        composer.startReplaceGroup(1582941596);
                        TextKt.Text-Nvy7gAk("★ Siguiendo", (Modifier) null, ColorKt.Color(4294956367L), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), composer, 1573254, 24960, 110522);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(1583350827);
                        composer.endReplaceGroup();
                    }
                    TextKt.Text-Nvy7gAk(calendarEpisodeLabel.getText(), (Modifier) null, calendarEpisodeLabel.getReleased() ? ColorKt.Color(4286695300L) : ColorKt.Color(4290688203L), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 0, 0, 131066);
                    composer.endNode();
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x054d  */
    /* JADX WARN: Code duplicated, block: B:118:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:132:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:134:0x0873  */
    /* JADX WARN: Code duplicated, block: B:137:0x0887  */
    /* JADX WARN: Code duplicated, block: B:138:0x0893  */
    /* JADX WARN: Code duplicated, block: B:142:0x0939  */
    /* JADX WARN: Code duplicated, block: B:144:0x096e  */
    /* JADX WARN: Code duplicated, block: B:149:0x09a0  */
    /* JADX WARN: Code duplicated, block: B:151:0x09b4  */
    /* JADX WARN: Code duplicated, block: B:154:0x0a02  */
    /* JADX WARN: Code duplicated, block: B:156:0x0a0d  */
    /* JADX WARN: Code duplicated, block: B:160:0x0a5b  */
    /* JADX WARN: Code duplicated, block: B:162:0x0a66  */
    /* JADX WARN: Code duplicated, block: B:166:0x0a9e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0ab0  */
    /* JADX WARN: Code duplicated, block: B:173:0x0af6  */
    /* JADX WARN: Code duplicated, block: B:176:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:179:0x0b1c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:182:0x0971 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code duplicated, block: B:53:0x0113  */
    /* JADX WARN: Code duplicated, block: B:55:0x0127  */
    /* JADX WARN: Code duplicated, block: B:57:0x0134  */
    /* JADX WARN: Code duplicated, block: B:63:0x018e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0218  */
    /* JADX WARN: Code duplicated, block: B:69:0x022c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0238  */
    /* JADX WARN: Code duplicated, block: B:73:0x0307  */
    /* JADX WARN: Code duplicated, block: B:76:0x031b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0327  */
    /* JADX WARN: Code duplicated, block: B:80:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:81:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:83:0x0474  */
    /* JADX WARN: Code duplicated, block: B:86:0x0488  */
    /* JADX WARN: Code duplicated, block: B:87:0x0494  */
    /* JADX WARN: Code duplicated, block: B:90:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:91:0x0501  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2104019771, startOffset = 3206, endOffset = 7333)
    @Composable
    private static void CalendarScreenContent(Function1<? super Anime, Unit> function1, Function0<Unit> function0, Modifier modifier, CalendarViewModel viewModel, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        ViewModelStoreOwner viewModelStoreOwner$iv;
        State state$delegate;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        boolean z2;
        boolean invalid$iv;
        Object obj;
        boolean onlyFollowed;
        boolean invalid$iv2;
        Object obj2;
        boolean christmasDecorations;
        Function0 factory$iv$iv$iv4;
        CalendarUiState calendarUiStateCalendarScreenContent$lambda$0;
        ArrayList arrayList;
        IntIterator it;
        int index$iv;
        int index;
        String str;
        List list;
        Function1<? super Anime, Unit> function2;
        boolean invalid$iv3;
        Object obj3;
        Function1 function3;
        boolean invalid$iv4;
        Object obj4;
        ChristmasSpecialDay christmasSpecialDayCalendarDaySpecial;
        List<Anime> listEmptyList;
        int i4;
        boolean zChangedInstance;
        Intrinsics.checkNotNullParameter(function1, "onAnimeClick");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-2104019771);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if (($changed & 3072) == 0) {
                int i5 = $dirty;
                if ((i & 8) != 0) {
                    i4 = 1024;
                } else {
                    if (($changed & 4096) == 0) {
                        zChangedInstance = $composer2.changed(viewModel);
                    } else {
                        zChangedInstance = $composer2.changedInstance(viewModel);
                    }
                    if (zChangedInstance) {
                        i4 = 2048;
                    } else {
                        i4 = 1024;
                    }
                }
                $dirty = i5 | i4;
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.startDefaults();
                if (($changed & 1) != 0 || $composer2.getDefaultsInvalid()) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                        if (viewModelStoreOwner$iv == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                        viewModel = (CalendarViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CalendarViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, (Function0) null);
                        $dirty &= -7169;
                    }
                } else {
                    $composer2.skipToGroupEnd();
                    if ((i & 8) != 0) {
                        $dirty &= -7169;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2104019771, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreenContent (CalendarScreen.kt:78)");
                }
                state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                Modifier modifier$iv2 = WindowInsetsPadding_skikoKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
                ComposableSingletons$CalendarScreenKt composableSingletons$CalendarScreenKt = ComposableSingletons$CalendarScreenKt.INSTANCE;
                AppBarKt.TopAppBar-gNPyAyM(ComposableSingletons$CalendarScreenKt.lambda$1601841677, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-498489841, true, (v1, v2) -> {
                    return CalendarScreenContent$lambda$1$0$0(r4, v1, v2);
                }, $composer2, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, $composer2, 1572870, 62), (TopAppBarScrollBehavior) null, (PaddingValues) null, $composer2, 390, 442);
                if (CalendarScreenContent$lambda$0(state$delegate).isLoading()) {
                    $composer2.startReplaceGroup(1166847788);
                    UiStateContentKt.LoadingStateContent(null, null, $composer2, 0, 3);
                } else {
                    $composer2.startReplaceGroup(1166981491);
                    Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(4.0f));
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    if (CalendarScreenContent$lambda$0(state$delegate).getOnlyFollowed()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    invalid$iv = ((($dirty & 7168) ^ 3072) <= 2048 && $composer2.changedInstance(viewModel)) || ($dirty & 3072) == 2048;
                    Object it$iv = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        boolean z3 = z2;
                        CalendarViewModel calendarViewModel = viewModel;
                        Object value$iv = () -> {
                            return CalendarScreenContent$lambda$1$0$1$0$0(r0);
                        };
                        z2 = z3;
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    ComposableSingletons$CalendarScreenKt composableSingletons$CalendarScreenKt2 = ComposableSingletons$CalendarScreenKt.INSTANCE;
                    ChipKt.FilterChip(z2, (Function0) obj, ComposableSingletons$CalendarScreenKt.f25lambda$1777042322, (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, $composer2, 384, 0, 16376);
                    onlyFollowed = CalendarScreenContent$lambda$0(state$delegate).getOnlyFollowed();
                    invalid$iv2 = ((($dirty & 7168) ^ 3072) <= 2048 && $composer2.changedInstance(viewModel)) || ($dirty & 3072) == 2048;
                    Object it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        CalendarViewModel calendarViewModel2 = viewModel;
                        Object value$iv2 = () -> {
                            return CalendarScreenContent$lambda$1$0$1$1$0(r0);
                        };
                        onlyFollowed = onlyFollowed;
                        $composer2.updateRememberedValue(value$iv2);
                        obj2 = value$iv2;
                    } else {
                        obj2 = it$iv2;
                    }
                    ChipKt.FilterChip(onlyFollowed, (Function0) obj2, ComposableLambdaKt.rememberComposableLambda(190016471, true, (v1, v2) -> {
                        return CalendarScreenContent$lambda$1$0$1$2(r4, v1, v2);
                    }, $composer2, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, $composer2, 384, 0, 16376);
                    $composer2.endNode();
                    if (CalendarScreenContent$lambda$0(state$delegate).getOnlyFollowed() || CalendarScreenContent$lambda$0(state$delegate).getTotalFollowedInWeek() != 0) {
                        $composer2.startReplaceGroup(1168477458);
                        CompositionLocal this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                        christmasDecorations = ((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations();
                        Modifier modifier$iv4 = PaddingKt.padding-qDBjuR0$default(KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), false, null, false, $composer2, 6, 7), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(24.0f), 7, (Object) null);
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20.0f));
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
                        int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                        factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv4);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        $composer2.startReplaceGroup(1101681138);
                        calendarUiStateCalendarScreenContent$lambda$0 = CalendarScreenContent$lambda$0(state$delegate);
                        Iterable intRange = new IntRange(1, 7);
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
                        it = intRange.iterator();
                        while (it.hasNext()) {
                            int iNextInt = it.nextInt();
                            Object obj5 = CalendarViewModelKt.DAY_NAMES.get(iNextInt - 1);
                            listEmptyList = calendarUiStateCalendarScreenContent$lambda$0.getVisibleDayMap().get(Integer.valueOf(iNextInt));
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            arrayList.add(TuplesKt.to(obj5, listEmptyList));
                        }
                        ArrayList $this$forEachIndexed$iv = arrayList;
                        index$iv = 0;
                        for (Object item$iv : $this$forEachIndexed$iv) {
                            index = index$iv;
                            index$iv++;
                            if (index < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            Pair pair = (Pair) item$iv;
                            String dayName = (String) pair.component1();
                            List animes = (List) pair.component2();
                            str = dayName;
                            list = animes;
                            function2 = function1;
                            invalid$iv3 = $composer2.changed(state$delegate) | $composer2.changed(index);
                            Object it$iv3 = $composer2.rememberedValue();
                            if (!invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv3 = (v2) -> {
                                    return CalendarScreenContent$lambda$1$0$3$0$0$0(r0, r1, v2);
                                };
                                str = str;
                                list = list;
                                function2 = function2;
                                $composer2.updateRememberedValue(value$iv3);
                                obj3 = value$iv3;
                            } else {
                                obj3 = it$iv3;
                            }
                            function3 = (Function1) obj3;
                            invalid$iv4 = $composer2.changed(state$delegate);
                            Object it$iv4 = $composer2.rememberedValue();
                            if (!invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                                String str2 = str;
                                Object value$iv4 = (v1) -> {
                                    return CalendarScreenContent$lambda$1$0$3$0$1$0(r0, v1);
                                };
                                str = str2;
                                list = list;
                                function2 = function2;
                                function3 = function3;
                                $composer2.updateRememberedValue(value$iv4);
                                obj4 = value$iv4;
                            } else {
                                obj4 = it$iv4;
                            }
                            Function1 function4 = (Function1) obj4;
                            if (christmasDecorations) {
                                christmasSpecialDayCalendarDaySpecial = CalendarEpisodeKt.calendarDaySpecial(index + 1, CalendarScreenContent$lambda$0(state$delegate).getUtcEpochDay());
                            } else {
                                christmasSpecialDayCalendarDaySpecial = null;
                            }
                            DaySection(str, list, function2, function3, function4, christmasSpecialDayCalendarDaySpecial, $composer2, 896 & ($dirty << 6), 0);
                        }
                        $composer2.endReplaceGroup();
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1167822025);
                        Modifier modifier$iv5 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(24.0f), Dp.constructor-impl(32.0f));
                        Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getCenterHorizontally();
                        Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                        MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 54);
                        int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                        Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv5);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                        ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                        StateMascotKt.m928StateMascot6a0pyJM(StateMascotPose.EmptyBox, null, Dp.constructor-impl(128.0f), $composer2, 390, 2);
                        TextKt.Text-Nvy7gAk("Aún no tienes animes en emisión dentro de Viendo o Ver después.", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 390, 0, 262138);
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    }
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                CalendarViewModel calendarViewModel3 = viewModel;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return CalendarScreenContent$lambda$2(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if (($changed & 3072) == 0) {
            int i6 = $dirty;
            if ((i & 8) != 0) {
                i4 = 1024;
            } else {
                if (($changed & 4096) == 0) {
                    zChangedInstance = $composer2.changed(viewModel);
                } else {
                    zChangedInstance = $composer2.changedInstance(viewModel);
                }
                if (zChangedInstance) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
            }
            $dirty = i6 | i4;
        }
        if (($dirty & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.startDefaults();
            if (($changed & 1) != 0) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner$iv == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras extras$iv2 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                    Scope scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
                    viewModel = (CalendarViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CalendarViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv2, (Qualifier) null, scope$iv2, (Function0) null);
                    $dirty &= -7169;
                }
            } else {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner$iv == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras extras$iv3 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                    Scope scope$iv3 = KoinApplicationKt.currentKoinScope($composer2, 0);
                    viewModel = (CalendarViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CalendarViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv3, (Qualifier) null, scope$iv3, (Function0) null);
                    $dirty &= -7169;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2104019771, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreenContent (CalendarScreen.kt:78)");
            }
            state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            Modifier modifier$iv6 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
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
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            Modifier modifier$iv7 = WindowInsetsPadding_skikoKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null));
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 0);
            int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            ComposableSingletons$CalendarScreenKt composableSingletons$CalendarScreenKt3 = ComposableSingletons$CalendarScreenKt.INSTANCE;
            AppBarKt.TopAppBar-gNPyAyM(ComposableSingletons$CalendarScreenKt.lambda$1601841677, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-498489841, true, (v1, v2) -> {
                return CalendarScreenContent$lambda$1$0$0(r4, v1, v2);
            }, $composer2, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, $composer2, 1572870, 62), (TopAppBarScrollBehavior) null, (PaddingValues) null, $composer2, 390, 442);
            if (CalendarScreenContent$lambda$0(state$delegate).isLoading()) {
                $composer2.startReplaceGroup(1166847788);
                UiStateContentKt.LoadingStateContent(null, null, $composer2, 0, 3);
            } else {
                $composer2.startReplaceGroup(1166981491);
                Modifier modifier$iv8 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(4.0f));
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
                int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                if (CalendarScreenContent$lambda$0(state$delegate).getOnlyFollowed()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = ((($dirty & 7168) ^ 3072) <= 2048 && $composer2.changedInstance(viewModel)) || ($dirty & 3072) == 2048;
                Object it$iv5 = $composer2.rememberedValue();
                if (invalid$iv) {
                    boolean z4 = z2;
                    CalendarViewModel calendarViewModel4 = viewModel;
                    Object value$iv5 = () -> {
                        return CalendarScreenContent$lambda$1$0$1$0$0(r0);
                    };
                    z2 = z4;
                    $composer2.updateRememberedValue(value$iv5);
                    obj = value$iv5;
                } else {
                    boolean z5 = z2;
                    CalendarViewModel calendarViewModel5 = viewModel;
                    Object value$iv6 = () -> {
                        return CalendarScreenContent$lambda$1$0$1$0$0(r0);
                    };
                    z2 = z5;
                    $composer2.updateRememberedValue(value$iv6);
                    obj = value$iv6;
                }
                ComposableSingletons$CalendarScreenKt composableSingletons$CalendarScreenKt4 = ComposableSingletons$CalendarScreenKt.INSTANCE;
                ChipKt.FilterChip(z2, (Function0) obj, ComposableSingletons$CalendarScreenKt.f25lambda$1777042322, (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, $composer2, 384, 0, 16376);
                onlyFollowed = CalendarScreenContent$lambda$0(state$delegate).getOnlyFollowed();
                invalid$iv2 = ((($dirty & 7168) ^ 3072) <= 2048 && $composer2.changedInstance(viewModel)) || ($dirty & 3072) == 2048;
                Object it$iv6 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    CalendarViewModel calendarViewModel6 = viewModel;
                    Object value$iv7 = () -> {
                        return CalendarScreenContent$lambda$1$0$1$1$0(r0);
                    };
                    onlyFollowed = onlyFollowed;
                    $composer2.updateRememberedValue(value$iv7);
                    obj2 = value$iv7;
                } else {
                    CalendarViewModel calendarViewModel7 = viewModel;
                    Object value$iv8 = () -> {
                        return CalendarScreenContent$lambda$1$0$1$1$0(r0);
                    };
                    onlyFollowed = onlyFollowed;
                    $composer2.updateRememberedValue(value$iv8);
                    obj2 = value$iv8;
                }
                ChipKt.FilterChip(onlyFollowed, (Function0) obj2, ComposableLambdaKt.rememberComposableLambda(190016471, true, (v1, v2) -> {
                    return CalendarScreenContent$lambda$1$0$1$2(r4, v1, v2);
                }, $composer2, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, $composer2, 384, 0, 16376);
                $composer2.endNode();
                if (CalendarScreenContent$lambda$0(state$delegate).getOnlyFollowed()) {
                    $composer2.startReplaceGroup(1168477458);
                    CompositionLocal this_$iv2 = ChristmasEffectsKt.getLocalChristmasEffects();
                    christmasDecorations = ((ChristmasEffects) $composer2.consume(this_$iv2)).getDecorations();
                    Modifier modifier$iv9 = PaddingKt.padding-qDBjuR0$default(KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), false, null, false, $composer2, 6, 7), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(24.0f), 7, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20.0f));
                    Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, 6);
                    int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                    $composer2.startReplaceGroup(1101681138);
                    calendarUiStateCalendarScreenContent$lambda$0 = CalendarScreenContent$lambda$0(state$delegate);
                    Iterable intRange2 = new IntRange(1, 7);
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange2, 10));
                    it = intRange2.iterator();
                    while (it.hasNext()) {
                        int iNextInt2 = it.nextInt();
                        Object obj6 = CalendarViewModelKt.DAY_NAMES.get(iNextInt2 - 1);
                        listEmptyList = calendarUiStateCalendarScreenContent$lambda$0.getVisibleDayMap().get(Integer.valueOf(iNextInt2));
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        arrayList.add(TuplesKt.to(obj6, listEmptyList));
                    }
                    ArrayList $this$forEachIndexed$iv2 = arrayList;
                    index$iv = 0;
                    while (r0.hasNext()) {
                        index = index$iv;
                        index$iv++;
                        if (index < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Pair pair2 = (Pair) item$iv;
                        String dayName2 = (String) pair2.component1();
                        List animes2 = (List) pair2.component2();
                        str = dayName2;
                        list = animes2;
                        function2 = function1;
                        invalid$iv3 = $composer2.changed(state$delegate) | $composer2.changed(index);
                        Object it$iv7 = $composer2.rememberedValue();
                        if (invalid$iv3) {
                            Object value$iv9 = (v2) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$0$0(r0, r1, v2);
                            };
                            str = str;
                            list = list;
                            function2 = function2;
                            $composer2.updateRememberedValue(value$iv9);
                            obj3 = value$iv9;
                        } else {
                            Object value$iv10 = (v2) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$0$0(r0, r1, v2);
                            };
                            str = str;
                            list = list;
                            function2 = function2;
                            $composer2.updateRememberedValue(value$iv10);
                            obj3 = value$iv10;
                        }
                        function3 = (Function1) obj3;
                        invalid$iv4 = $composer2.changed(state$delegate);
                        Object it$iv8 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                            String str3 = str;
                            Object value$iv11 = (v1) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$1$0(r0, v1);
                            };
                            str = str3;
                            list = list;
                            function2 = function2;
                            function3 = function3;
                            $composer2.updateRememberedValue(value$iv11);
                            obj4 = value$iv11;
                        } else {
                            String str4 = str;
                            Object value$iv12 = (v1) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$1$0(r0, v1);
                            };
                            str = str4;
                            list = list;
                            function2 = function2;
                            function3 = function3;
                            $composer2.updateRememberedValue(value$iv12);
                            obj4 = value$iv12;
                        }
                        Function1 function5 = (Function1) obj4;
                        if (christmasDecorations) {
                            christmasSpecialDayCalendarDaySpecial = CalendarEpisodeKt.calendarDaySpecial(index + 1, CalendarScreenContent$lambda$0(state$delegate).getUtcEpochDay());
                        } else {
                            christmasSpecialDayCalendarDaySpecial = null;
                        }
                        DaySection(str, list, function2, function3, function5, christmasSpecialDayCalendarDaySpecial, $composer2, 896 & ($dirty << 6), 0);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1168477458);
                    CompositionLocal this_$iv3 = ChristmasEffectsKt.getLocalChristmasEffects();
                    christmasDecorations = ((ChristmasEffects) $composer2.consume(this_$iv3)).getDecorations();
                    Modifier modifier$iv10 = PaddingKt.padding-qDBjuR0$default(KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), false, null, false, $composer2, 6, 7), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(24.0f), 7, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20.0f));
                    Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer2, 6);
                    int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                    $composer2.startReplaceGroup(1101681138);
                    calendarUiStateCalendarScreenContent$lambda$0 = CalendarScreenContent$lambda$0(state$delegate);
                    Iterable intRange3 = new IntRange(1, 7);
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange3, 10));
                    it = intRange3.iterator();
                    while (it.hasNext()) {
                        int iNextInt3 = it.nextInt();
                        Object obj7 = CalendarViewModelKt.DAY_NAMES.get(iNextInt3 - 1);
                        listEmptyList = calendarUiStateCalendarScreenContent$lambda$0.getVisibleDayMap().get(Integer.valueOf(iNextInt3));
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        arrayList.add(TuplesKt.to(obj7, listEmptyList));
                    }
                    ArrayList $this$forEachIndexed$iv3 = arrayList;
                    index$iv = 0;
                    while (r0.hasNext()) {
                        index = index$iv;
                        index$iv++;
                        if (index < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Pair pair3 = (Pair) item$iv;
                        String dayName3 = (String) pair3.component1();
                        List animes3 = (List) pair3.component2();
                        str = dayName3;
                        list = animes3;
                        function2 = function1;
                        invalid$iv3 = $composer2.changed(state$delegate) | $composer2.changed(index);
                        Object it$iv9 = $composer2.rememberedValue();
                        if (invalid$iv3) {
                            Object value$iv13 = (v2) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$0$0(r0, r1, v2);
                            };
                            str = str;
                            list = list;
                            function2 = function2;
                            $composer2.updateRememberedValue(value$iv13);
                            obj3 = value$iv13;
                        } else {
                            Object value$iv14 = (v2) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$0$0(r0, r1, v2);
                            };
                            str = str;
                            list = list;
                            function2 = function2;
                            $composer2.updateRememberedValue(value$iv14);
                            obj3 = value$iv14;
                        }
                        function3 = (Function1) obj3;
                        invalid$iv4 = $composer2.changed(state$delegate);
                        Object it$iv10 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                            String str5 = str;
                            Object value$iv15 = (v1) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$1$0(r0, v1);
                            };
                            str = str5;
                            list = list;
                            function2 = function2;
                            function3 = function3;
                            $composer2.updateRememberedValue(value$iv15);
                            obj4 = value$iv15;
                        } else {
                            String str6 = str;
                            Object value$iv16 = (v1) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$1$0(r0, v1);
                            };
                            str = str6;
                            list = list;
                            function2 = function2;
                            function3 = function3;
                            $composer2.updateRememberedValue(value$iv16);
                            obj4 = value$iv16;
                        }
                        Function1 function6 = (Function1) obj4;
                        if (christmasDecorations) {
                            christmasSpecialDayCalendarDaySpecial = CalendarEpisodeKt.calendarDaySpecial(index + 1, CalendarScreenContent$lambda$0(state$delegate).getUtcEpochDay());
                        } else {
                            christmasSpecialDayCalendarDaySpecial = null;
                        }
                        DaySection(str, list, function2, function3, function6, christmasSpecialDayCalendarDaySpecial, $composer2, 896 & ($dirty << 6), 0);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            CalendarViewModel calendarViewModel8 = viewModel;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return CalendarScreenContent$lambda$2(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0566  */
    /* JADX WARN: Code duplicated, block: B:118:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:132:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:134:0x088c  */
    /* JADX WARN: Code duplicated, block: B:137:0x08a0  */
    /* JADX WARN: Code duplicated, block: B:138:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:142:0x0952  */
    /* JADX WARN: Code duplicated, block: B:144:0x0987  */
    /* JADX WARN: Code duplicated, block: B:149:0x09b9  */
    /* JADX WARN: Code duplicated, block: B:151:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:154:0x0a1b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0a26  */
    /* JADX WARN: Code duplicated, block: B:160:0x0a74  */
    /* JADX WARN: Code duplicated, block: B:162:0x0a7f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:167:0x0ac9  */
    /* JADX WARN: Code duplicated, block: B:173:0x0b0f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0b21  */
    /* JADX WARN: Code duplicated, block: B:182:0x098a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:48:0x0116  */
    /* JADX WARN: Code duplicated, block: B:50:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x012c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0140  */
    /* JADX WARN: Code duplicated, block: B:57:0x014d  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x0231  */
    /* JADX WARN: Code duplicated, block: B:69:0x0245  */
    /* JADX WARN: Code duplicated, block: B:70:0x0251  */
    /* JADX WARN: Code duplicated, block: B:73:0x0320  */
    /* JADX WARN: Code duplicated, block: B:76:0x0334  */
    /* JADX WARN: Code duplicated, block: B:77:0x0340  */
    /* JADX WARN: Code duplicated, block: B:80:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:81:0x0400  */
    /* JADX WARN: Code duplicated, block: B:83:0x048d  */
    /* JADX WARN: Code duplicated, block: B:86:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:87:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:90:0x0516  */
    /* JADX WARN: Code duplicated, block: B:91:0x051a  */
    private static final Unit CalendarScreenContent$lambda$2(Function1 $onAnimeClick, Function0 $onBack, Modifier $modifier, CalendarViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        ViewModelStoreOwner current;
        State stateCollectAsStateWithLifecycle;
        Function0 constructor;
        Function0 constructor2;
        Function0 constructor3;
        boolean z2;
        boolean z3;
        Object obj;
        boolean onlyFollowed;
        boolean z4;
        Object obj2;
        boolean decorations;
        Function0 constructor4;
        CalendarUiState calendarUiStateCalendarScreenContent$lambda$0;
        ArrayList arrayList;
        IntIterator it;
        int i3;
        int i4;
        String str;
        List list;
        Function1 function1;
        boolean zChanged;
        Object obj3;
        Function1 function2;
        boolean zChanged2;
        Object obj4;
        ChristmasSpecialDay christmasSpecialDayCalendarDaySpecial;
        List<Anime> listEmptyList;
        int i5;
        boolean zChangedInstance;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        CalendarViewModel calendarViewModel = $viewModel;
        Modifier modifier = $modifier;
        Intrinsics.checkNotNullParameter($onAnimeClick, "onAnimeClick");
        Intrinsics.checkNotNullParameter($onBack, "onBack");
        Composer composerStartRestartGroup = $composer.startRestartGroup(-2104019771);
        int i6 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i6 |= composerStartRestartGroup.changedInstance($onAnimeClick) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i6 |= composerStartRestartGroup.changedInstance($onBack) ? 32 : 16;
        }
        if (($$default & 4) == 0) {
            if ((iUpdateChangedFlags & 384) == 0) {
                i = i6;
                i2 = composerStartRestartGroup.changed(modifier) ? 256 : 128;
            }
            if ((iUpdateChangedFlags & 3072) == 0) {
                int i7 = i6;
                if (($$default & 8) != 0) {
                    i5 = 1024;
                } else {
                    if ((iUpdateChangedFlags & 4096) == 0) {
                        zChangedInstance = composerStartRestartGroup.changed(calendarViewModel);
                    } else {
                        zChangedInstance = composerStartRestartGroup.changedInstance(calendarViewModel);
                    }
                    if (zChangedInstance) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                }
                i6 = i7 | i5;
            }
            if ((i6 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((iUpdateChangedFlags & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (($$default & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (($$default & 8) != 0) {
                        current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composerStartRestartGroup, LocalViewModelStoreOwner.$stable);
                        if (current == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        calendarViewModel = (CalendarViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CalendarViewModel.class), current.getViewModelStore(), (String) null, CreationExtrasExtKt.defaultExtras(current), (Qualifier) null, KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0), (Function0) null);
                        i6 &= -7169;
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if (($$default & 8) != 0) {
                        i6 &= -7169;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2104019771, i6, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreenContent (CalendarScreen.kt:78)");
                }
                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(calendarViewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                Modifier modifier2 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier2);
                constructor = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                Modifier modifierStatusBarsPadding = WindowInsetsPadding_skikoKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null));
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierStatusBarsPadding);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                ComposableSingletons$CalendarScreenKt composableSingletons$CalendarScreenKt = ComposableSingletons$CalendarScreenKt.INSTANCE;
                AppBarKt.TopAppBar-gNPyAyM(ComposableSingletons$CalendarScreenKt.lambda$1601841677, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-498489841, true, (v1, v2) -> {
                    return CalendarScreenContent$lambda$1$0$0(r4, v1, v2);
                }, composerStartRestartGroup, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 1572870, 62), (TopAppBarScrollBehavior) null, (PaddingValues) null, composerStartRestartGroup, 390, 442);
                if (CalendarScreenContent$lambda$0(stateCollectAsStateWithLifecycle).isLoading()) {
                    composerStartRestartGroup.startReplaceGroup(1166847788);
                    UiStateContentKt.LoadingStateContent(null, null, composerStartRestartGroup, 0, 3);
                } else {
                    composerStartRestartGroup.startReplaceGroup(1166981491);
                    Modifier modifier3 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(4.0f));
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f)), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
                    constructor3 = ComposeUiNode.Companion.getConstructor();
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer3, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer3, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer3, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    if (CalendarScreenContent$lambda$0(stateCollectAsStateWithLifecycle).getOnlyFollowed()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    z3 = (((i6 & 7168) ^ 3072) <= 2048 && composerStartRestartGroup.changedInstance(calendarViewModel)) || (i6 & 3072) == 2048;
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z3 || objRememberedValue == Composer.Companion.getEmpty()) {
                        boolean z5 = z2;
                        CalendarViewModel calendarViewModel2 = calendarViewModel;
                        Function0 function0 = () -> {
                            return CalendarScreenContent$lambda$1$0$1$0$0(r0);
                        };
                        z2 = z5;
                        composerStartRestartGroup.updateRememberedValue(function0);
                        obj = function0;
                    } else {
                        obj = objRememberedValue;
                    }
                    ComposableSingletons$CalendarScreenKt composableSingletons$CalendarScreenKt2 = ComposableSingletons$CalendarScreenKt.INSTANCE;
                    ChipKt.FilterChip(z2, (Function0) obj, ComposableSingletons$CalendarScreenKt.f25lambda$1777042322, (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, composerStartRestartGroup, 384, 0, 16376);
                    onlyFollowed = CalendarScreenContent$lambda$0(stateCollectAsStateWithLifecycle).getOnlyFollowed();
                    z4 = (((i6 & 7168) ^ 3072) <= 2048 && composerStartRestartGroup.changedInstance(calendarViewModel)) || (i6 & 3072) == 2048;
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z4 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        CalendarViewModel calendarViewModel3 = calendarViewModel;
                        Function0 function3 = () -> {
                            return CalendarScreenContent$lambda$1$0$1$1$0(r0);
                        };
                        onlyFollowed = onlyFollowed;
                        composerStartRestartGroup.updateRememberedValue(function3);
                        obj2 = function3;
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    ChipKt.FilterChip(onlyFollowed, (Function0) obj2, ComposableLambdaKt.rememberComposableLambda(190016471, true, (v1, v2) -> {
                        return CalendarScreenContent$lambda$1$0$1$2(r4, v1, v2);
                    }, composerStartRestartGroup, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, composerStartRestartGroup, 384, 0, 16376);
                    composerStartRestartGroup.endNode();
                    if (CalendarScreenContent$lambda$0(stateCollectAsStateWithLifecycle).getOnlyFollowed() || CalendarScreenContent$lambda$0(stateCollectAsStateWithLifecycle).getTotalFollowedInWeek() != 0) {
                        composerStartRestartGroup.startReplaceGroup(1168477458);
                        decorations = ((ChristmasEffects) composerStartRestartGroup.consume(ChristmasEffectsKt.getLocalChristmasEffects())).getDecorations();
                        Modifier modifier4 = PaddingKt.padding-qDBjuR0$default(KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), false, null, false, composerStartRestartGroup, 6, 7), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(24.0f), 7, (Object) null);
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20.0f)), Alignment.Companion.getStart(), composerStartRestartGroup, 6);
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                        constructor4 = ComposeUiNode.Companion.getConstructor();
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor4);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composer4 = Updater.constructor-impl(composerStartRestartGroup);
                        Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer4, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl(composer4, Integer.valueOf(iHashCode4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl(composer4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl(composer4, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(1101681138);
                        calendarUiStateCalendarScreenContent$lambda$0 = CalendarScreenContent$lambda$0(stateCollectAsStateWithLifecycle);
                        Iterable intRange = new IntRange(1, 7);
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
                        it = intRange.iterator();
                        while (it.hasNext()) {
                            int iNextInt = it.nextInt();
                            Object obj5 = CalendarViewModelKt.DAY_NAMES.get(iNextInt - 1);
                            listEmptyList = calendarUiStateCalendarScreenContent$lambda$0.getVisibleDayMap().get(Integer.valueOf(iNextInt));
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            arrayList.add(TuplesKt.to(obj5, listEmptyList));
                        }
                        i3 = 0;
                        for (Object obj6 : arrayList) {
                            i4 = i3;
                            i3++;
                            if (i4 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            Pair pair = (Pair) obj6;
                            str = (String) pair.component1();
                            list = (List) pair.component2();
                            function1 = $onAnimeClick;
                            zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changed(i4);
                            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged || objRememberedValue3 == Composer.Companion.getEmpty()) {
                                Function1 function4 = (v2) -> {
                                    return CalendarScreenContent$lambda$1$0$3$0$0$0(r0, r1, v2);
                                };
                                str = str;
                                list = list;
                                function1 = function1;
                                composerStartRestartGroup.updateRememberedValue(function4);
                                obj3 = function4;
                            } else {
                                obj3 = objRememberedValue3;
                            }
                            function2 = (Function1) obj3;
                            zChanged2 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
                            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                                String str2 = str;
                                Function1 function5 = (v1) -> {
                                    return CalendarScreenContent$lambda$1$0$3$0$1$0(r0, v1);
                                };
                                str = str2;
                                list = list;
                                function1 = function1;
                                function2 = function2;
                                composerStartRestartGroup.updateRememberedValue(function5);
                                obj4 = function5;
                            } else {
                                obj4 = objRememberedValue4;
                            }
                            Function1 function6 = (Function1) obj4;
                            if (decorations) {
                                christmasSpecialDayCalendarDaySpecial = CalendarEpisodeKt.calendarDaySpecial(i4 + 1, CalendarScreenContent$lambda$0(stateCollectAsStateWithLifecycle).getUtcEpochDay());
                            } else {
                                christmasSpecialDayCalendarDaySpecial = null;
                            }
                            DaySection(str, list, function1, function2, function6, christmasSpecialDayCalendarDaySpecial, composerStartRestartGroup, 896 & (i6 << 6), 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1167822025);
                        Modifier modifier5 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(24.0f), Dp.constructor-impl(32.0f));
                        MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f)), Alignment.Companion.getCenterHorizontally(), composerStartRestartGroup, 54);
                        int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier5);
                        Function0 constructor5 = ComposeUiNode.Companion.getConstructor();
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor5);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composer5 = Updater.constructor-impl(composerStartRestartGroup);
                        Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer5, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl(composer5, Integer.valueOf(iHashCode5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl(composer5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl(composer5, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                        ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                        StateMascotKt.m928StateMascot6a0pyJM(StateMascotPose.EmptyBox, null, Dp.constructor-impl(128.0f), composerStartRestartGroup, 390, 2);
                        TextKt.Text-Nvy7gAk("Aún no tienes animes en emisión dentro de Viendo o Ver después.", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 390, 0, 262138);
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceGroup();
                    }
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier6 = modifier;
                CalendarViewModel calendarViewModel4 = calendarViewModel;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return CalendarScreenContent$lambda$2(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
            return Unit.INSTANCE;
        }
        i = i6;
        i2 = 384;
        i6 = i | i2;
        if ((iUpdateChangedFlags & 3072) == 0) {
            int i8 = i6;
            if (($$default & 8) != 0) {
                i5 = 1024;
            } else {
                if ((iUpdateChangedFlags & 4096) == 0) {
                    zChangedInstance = composerStartRestartGroup.changed(calendarViewModel);
                } else {
                    zChangedInstance = composerStartRestartGroup.changedInstance(calendarViewModel);
                }
                if (zChangedInstance) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
            }
            i6 = i8 | i5;
        }
        if ((i6 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((iUpdateChangedFlags & 1) != 0) {
                if (($$default & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (($$default & 8) != 0) {
                    current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composerStartRestartGroup, LocalViewModelStoreOwner.$stable);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    calendarViewModel = (CalendarViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CalendarViewModel.class), current.getViewModelStore(), (String) null, CreationExtrasExtKt.defaultExtras(current), (Qualifier) null, KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0), (Function0) null);
                    i6 &= -7169;
                }
            } else {
                if (($$default & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (($$default & 8) != 0) {
                    current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composerStartRestartGroup, LocalViewModelStoreOwner.$stable);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    calendarViewModel = (CalendarViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CalendarViewModel.class), current.getViewModelStore(), (String) null, CreationExtrasExtKt.defaultExtras(current), (Qualifier) null, KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0), (Function0) null);
                    i6 &= -7169;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2104019771, i6, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreenContent (CalendarScreen.kt:78)");
            }
            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(calendarViewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            Modifier modifier7 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier7);
            constructor = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer6 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer6, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer6, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer6, Integer.valueOf(iHashCode6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer6, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            Modifier modifierStatusBarsPadding2 = WindowInsetsPadding_skikoKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null));
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierStatusBarsPadding2);
            constructor2 = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer7 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer7, measurePolicyColumnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer7, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer7, Integer.valueOf(iHashCode7), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer7, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            ComposableSingletons$CalendarScreenKt composableSingletons$CalendarScreenKt3 = ComposableSingletons$CalendarScreenKt.INSTANCE;
            AppBarKt.TopAppBar-gNPyAyM(ComposableSingletons$CalendarScreenKt.lambda$1601841677, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-498489841, true, (v1, v2) -> {
                return CalendarScreenContent$lambda$1$0$0(r4, v1, v2);
            }, composerStartRestartGroup, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 1572870, 62), (TopAppBarScrollBehavior) null, (PaddingValues) null, composerStartRestartGroup, 390, 442);
            if (CalendarScreenContent$lambda$0(stateCollectAsStateWithLifecycle).isLoading()) {
                composerStartRestartGroup.startReplaceGroup(1166847788);
                UiStateContentKt.LoadingStateContent(null, null, composerStartRestartGroup, 0, 3);
            } else {
                composerStartRestartGroup.startReplaceGroup(1166981491);
                Modifier modifier8 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(4.0f));
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f)), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier8);
                constructor3 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer8 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer8, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer8, currentCompositionLocalMap8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer8, Integer.valueOf(iHashCode8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer8, modifierMaterializeModifier8, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                if (CalendarScreenContent$lambda$0(stateCollectAsStateWithLifecycle).getOnlyFollowed()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = (((i6 & 7168) ^ 3072) <= 2048 && composerStartRestartGroup.changedInstance(calendarViewModel)) || (i6 & 3072) == 2048;
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (z3) {
                    boolean z6 = z2;
                    CalendarViewModel calendarViewModel5 = calendarViewModel;
                    Function0 function7 = () -> {
                        return CalendarScreenContent$lambda$1$0$1$0$0(r0);
                    };
                    z2 = z6;
                    composerStartRestartGroup.updateRememberedValue(function7);
                    obj = function7;
                } else {
                    boolean z7 = z2;
                    CalendarViewModel calendarViewModel6 = calendarViewModel;
                    Function0 function8 = () -> {
                        return CalendarScreenContent$lambda$1$0$1$0$0(r0);
                    };
                    z2 = z7;
                    composerStartRestartGroup.updateRememberedValue(function8);
                    obj = function8;
                }
                ComposableSingletons$CalendarScreenKt composableSingletons$CalendarScreenKt4 = ComposableSingletons$CalendarScreenKt.INSTANCE;
                ChipKt.FilterChip(z2, (Function0) obj, ComposableSingletons$CalendarScreenKt.f25lambda$1777042322, (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, composerStartRestartGroup, 384, 0, 16376);
                onlyFollowed = CalendarScreenContent$lambda$0(stateCollectAsStateWithLifecycle).getOnlyFollowed();
                z4 = (((i6 & 7168) ^ 3072) <= 2048 && composerStartRestartGroup.changedInstance(calendarViewModel)) || (i6 & 3072) == 2048;
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (z4) {
                    CalendarViewModel calendarViewModel7 = calendarViewModel;
                    Function0 function9 = () -> {
                        return CalendarScreenContent$lambda$1$0$1$1$0(r0);
                    };
                    onlyFollowed = onlyFollowed;
                    composerStartRestartGroup.updateRememberedValue(function9);
                    obj2 = function9;
                } else {
                    CalendarViewModel calendarViewModel8 = calendarViewModel;
                    Function0 function10 = () -> {
                        return CalendarScreenContent$lambda$1$0$1$1$0(r0);
                    };
                    onlyFollowed = onlyFollowed;
                    composerStartRestartGroup.updateRememberedValue(function10);
                    obj2 = function10;
                }
                ChipKt.FilterChip(onlyFollowed, (Function0) obj2, ComposableLambdaKt.rememberComposableLambda(190016471, true, (v1, v2) -> {
                    return CalendarScreenContent$lambda$1$0$1$2(r4, v1, v2);
                }, composerStartRestartGroup, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, composerStartRestartGroup, 384, 0, 16376);
                composerStartRestartGroup.endNode();
                if (CalendarScreenContent$lambda$0(stateCollectAsStateWithLifecycle).getOnlyFollowed()) {
                    composerStartRestartGroup.startReplaceGroup(1168477458);
                    decorations = ((ChristmasEffects) composerStartRestartGroup.consume(ChristmasEffectsKt.getLocalChristmasEffects())).getDecorations();
                    Modifier modifier9 = PaddingKt.padding-qDBjuR0$default(KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), false, null, false, composerStartRestartGroup, 6, 7), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(24.0f), 7, (Object) null);
                    MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20.0f)), Alignment.Companion.getStart(), composerStartRestartGroup, 6);
                    int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier9);
                    constructor4 = ComposeUiNode.Companion.getConstructor();
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor4);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composer9 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer9, measurePolicyColumnMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer9, currentCompositionLocalMap9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer9, Integer.valueOf(iHashCode9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer9, modifierMaterializeModifier9, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(1101681138);
                    calendarUiStateCalendarScreenContent$lambda$0 = CalendarScreenContent$lambda$0(stateCollectAsStateWithLifecycle);
                    Iterable intRange2 = new IntRange(1, 7);
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange2, 10));
                    it = intRange2.iterator();
                    while (it.hasNext()) {
                        int iNextInt2 = it.nextInt();
                        Object obj7 = CalendarViewModelKt.DAY_NAMES.get(iNextInt2 - 1);
                        listEmptyList = calendarUiStateCalendarScreenContent$lambda$0.getVisibleDayMap().get(Integer.valueOf(iNextInt2));
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        arrayList.add(TuplesKt.to(obj7, listEmptyList));
                    }
                    i3 = 0;
                    while (r0.hasNext()) {
                        i4 = i3;
                        i3++;
                        if (i4 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Pair pair2 = (Pair) obj6;
                        str = (String) pair2.component1();
                        list = (List) pair2.component2();
                        function1 = $onAnimeClick;
                        zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changed(i4);
                        Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            Function1 function11 = (v2) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$0$0(r0, r1, v2);
                            };
                            str = str;
                            list = list;
                            function1 = function1;
                            composerStartRestartGroup.updateRememberedValue(function11);
                            obj3 = function11;
                        } else {
                            Function1 function12 = (v2) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$0$0(r0, r1, v2);
                            };
                            str = str;
                            list = list;
                            function1 = function1;
                            composerStartRestartGroup.updateRememberedValue(function12);
                            obj3 = function12;
                        }
                        function2 = (Function1) obj3;
                        zChanged2 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
                        Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (zChanged2) {
                            String str3 = str;
                            Function1 function13 = (v1) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$1$0(r0, v1);
                            };
                            str = str3;
                            list = list;
                            function1 = function1;
                            function2 = function2;
                            composerStartRestartGroup.updateRememberedValue(function13);
                            obj4 = function13;
                        } else {
                            String str4 = str;
                            Function1 function14 = (v1) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$1$0(r0, v1);
                            };
                            str = str4;
                            list = list;
                            function1 = function1;
                            function2 = function2;
                            composerStartRestartGroup.updateRememberedValue(function14);
                            obj4 = function14;
                        }
                        Function1 function15 = (Function1) obj4;
                        if (decorations) {
                            christmasSpecialDayCalendarDaySpecial = CalendarEpisodeKt.calendarDaySpecial(i4 + 1, CalendarScreenContent$lambda$0(stateCollectAsStateWithLifecycle).getUtcEpochDay());
                        } else {
                            christmasSpecialDayCalendarDaySpecial = null;
                        }
                        DaySection(str, list, function1, function2, function15, christmasSpecialDayCalendarDaySpecial, composerStartRestartGroup, 896 & (i6 << 6), 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1168477458);
                    decorations = ((ChristmasEffects) composerStartRestartGroup.consume(ChristmasEffectsKt.getLocalChristmasEffects())).getDecorations();
                    Modifier modifier10 = PaddingKt.padding-qDBjuR0$default(KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), false, null, false, composerStartRestartGroup, 6, 7), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(24.0f), 7, (Object) null);
                    MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20.0f)), Alignment.Companion.getStart(), composerStartRestartGroup, 6);
                    int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier10);
                    constructor4 = ComposeUiNode.Companion.getConstructor();
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor4);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composer10 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer10, currentCompositionLocalMap10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer10, Integer.valueOf(iHashCode10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer10, modifierMaterializeModifier10, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(1101681138);
                    calendarUiStateCalendarScreenContent$lambda$0 = CalendarScreenContent$lambda$0(stateCollectAsStateWithLifecycle);
                    Iterable intRange3 = new IntRange(1, 7);
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange3, 10));
                    it = intRange3.iterator();
                    while (it.hasNext()) {
                        int iNextInt3 = it.nextInt();
                        Object obj8 = CalendarViewModelKt.DAY_NAMES.get(iNextInt3 - 1);
                        listEmptyList = calendarUiStateCalendarScreenContent$lambda$0.getVisibleDayMap().get(Integer.valueOf(iNextInt3));
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        arrayList.add(TuplesKt.to(obj8, listEmptyList));
                    }
                    i3 = 0;
                    while (r0.hasNext()) {
                        i4 = i3;
                        i3++;
                        if (i4 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Pair pair3 = (Pair) obj6;
                        str = (String) pair3.component1();
                        list = (List) pair3.component2();
                        function1 = $onAnimeClick;
                        zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changed(i4);
                        Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            Function1 function16 = (v2) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$0$0(r0, r1, v2);
                            };
                            str = str;
                            list = list;
                            function1 = function1;
                            composerStartRestartGroup.updateRememberedValue(function16);
                            obj3 = function16;
                        } else {
                            Function1 function17 = (v2) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$0$0(r0, r1, v2);
                            };
                            str = str;
                            list = list;
                            function1 = function1;
                            composerStartRestartGroup.updateRememberedValue(function17);
                            obj3 = function17;
                        }
                        function2 = (Function1) obj3;
                        zChanged2 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
                        Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (zChanged2) {
                            String str5 = str;
                            Function1 function18 = (v1) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$1$0(r0, v1);
                            };
                            str = str5;
                            list = list;
                            function1 = function1;
                            function2 = function2;
                            composerStartRestartGroup.updateRememberedValue(function18);
                            obj4 = function18;
                        } else {
                            String str6 = str;
                            Function1 function19 = (v1) -> {
                                return CalendarScreenContent$lambda$1$0$3$0$1$0(r0, v1);
                            };
                            str = str6;
                            list = list;
                            function1 = function1;
                            function2 = function2;
                            composerStartRestartGroup.updateRememberedValue(function19);
                            obj4 = function19;
                        }
                        Function1 function110 = (Function1) obj4;
                        if (decorations) {
                            christmasSpecialDayCalendarDaySpecial = CalendarEpisodeKt.calendarDaySpecial(i4 + 1, CalendarScreenContent$lambda$0(stateCollectAsStateWithLifecycle).getUtcEpochDay());
                        } else {
                            christmasSpecialDayCalendarDaySpecial = null;
                        }
                        DaySection(str, list, function1, function2, function110, christmasSpecialDayCalendarDaySpecial, composerStartRestartGroup, 896 & (i6 << 6), 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceGroup();
                }
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier11 = modifier;
            CalendarViewModel calendarViewModel9 = calendarViewModel;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return CalendarScreenContent$lambda$2(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
        return Unit.INSTANCE;
    }
}
