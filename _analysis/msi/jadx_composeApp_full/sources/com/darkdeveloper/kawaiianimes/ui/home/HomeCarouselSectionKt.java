package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeftKt;
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRightKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.FocusPropertiesKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter_skikoKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.components.CardFocusKt;
import com.darkdeveloper.kawaiianimes.ui.components.SectionHeaderKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: HomeCarouselSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeCarouselSectionKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a°\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u000e2;\u0010\u000f\u001a7\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0016H\u0001b\u0002\b\u0016b\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a¢\u0006\u0002\u0010\u0017\u001a1\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00142\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0001b\u0002\b\u0016b\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( ¢\u0006\u0002\u0010\u001d\u001aQ\u0010!\u001a\u00020\u0001*\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00142\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0001b\u0002\b\u0016b\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( ¢\u0006\u0002\u0010)\u001a<\u0010*\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0011\u0010+\u001a\r\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u0016H\u0001b\u0002\b\u0016b\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a¢\u0006\u0002\u0010,¨\u0006-²\u0006\n\u0010.\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u00100\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u00101\u001a\u000202X\u008a\u0084\u0002²\u0006\n\u00103\u001a\u000202X\u008a\u0084\u0002²\u0006\n\u0010.\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u00104\u001a\u000202X\u008a\u0084\u0002"}, d2 = {"DesktopCarouselSection", "", "T", "title", "", "items", "", "modifier", "Landroidx/compose/ui/Modifier;", "onViewAll", "Lkotlin/Function0;", "focus", "Lcom/darkdeveloper/kawaiianimes/ui/home/SectionFocus;", "onItemClick", "Lkotlin/Function1;", "itemContent", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "item", "", "focused", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lcom/darkdeveloper/kawaiianimes/ui/home/SectionFocus;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "SectionFocusMark", "visible", "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "CarouselArrow", "Landroidx/compose/foundation/layout/BoxScope;", "alignment", "Landroidx/compose/ui/Alignment;", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "description", "onClick", "(Landroidx/compose/foundation/layout/BoxScope;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DesktopHoverCard", "content", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "pointerInside", "canScrollLeft", "canScrollRight", "alpha", "", "progress", "hoverScale"})
@SourceDebugExtension({"SMAP\nHomeCarouselSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeCarouselSection.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeCarouselSectionKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 14 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,251:1\n869#2:252\n866#2,6:253\n1047#3,3:259\n1050#3,3:263\n1047#3,6:266\n1047#3,6:273\n1047#3,6:279\n1047#3,6:285\n1047#3,6:291\n1047#3,6:297\n1047#3,6:303\n1047#3,6:309\n1047#3,6:384\n1047#3,6:390\n1047#3,6:396\n1047#3,6:436\n1047#3,6:442\n1047#3,6:448\n1047#3,6:465\n1047#3,6:473\n1047#3,6:479\n1047#3,6:521\n1047#3,6:528\n1047#3,6:534\n1047#3,6:540\n867#4:262\n75#5:272\n75#5:527\n87#6:315\n84#6,9:316\n94#6:462\n87#6:546\n84#6,9:547\n94#6:581\n81#7,6:325\n88#7,6:340\n81#7,6:358\n88#7,6:373\n96#7:382\n81#7,6:412\n88#7,6:427\n96#7:456\n96#7:461\n81#7,6:494\n88#7,6:509\n96#7:519\n81#7,6:556\n88#7,6:571\n96#7:580\n402#8,9:331\n411#8:346\n402#8,9:364\n411#8,3:379\n402#8,9:418\n411#8:433\n412#8,2:454\n412#8,2:459\n402#8,9:500\n411#8:515\n412#8,2:517\n402#8,9:562\n411#8,3:577\n70#9:347\n66#9,10:348\n77#9:383\n70#9:402\n67#9,9:403\n77#9:457\n70#9:485\n68#9,8:486\n77#9:520\n142#10:434\n142#10:463\n142#10:464\n142#10:471\n142#10:472\n142#10:516\n61#11:435\n64#11:458\n85#12:582\n117#12,2:583\n85#12:585\n85#12:586\n85#12:587\n85#12:588\n85#12:589\n117#12,2:590\n85#12:592\n1#13:593\n205#14,13:594\n*S KotlinDebug\n*F\n+ 1 HomeCarouselSection.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeCarouselSectionKt\n*L\n72#1:252\n72#1:253,6\n72#1:259,3\n72#1:263,3\n73#1:266,6\n76#1:273,6\n79#1:279,6\n86#1:285,6\n100#1:291,6\n108#1:297,6\n109#1:303,6\n110#1:309,6\n122#1:384,6\n123#1:390,6\n124#1:396,6\n131#1:436,6\n142#1:442,6\n151#1:448,6\n185#1:465,6\n210#1:473,6\n217#1:479,6\n231#1:521,6\n241#1:528,6\n245#1:534,6\n246#1:540,6\n72#1:262\n74#1:272\n232#1:527\n114#1:315\n114#1:316,9\n114#1:462\n239#1:546\n239#1:547,9\n239#1:581\n114#1:325,6\n114#1:340,6\n115#1:358,6\n115#1:373,6\n115#1:382\n120#1:412,6\n120#1:427,6\n120#1:456\n114#1:461\n205#1:494,6\n205#1:509,6\n205#1:519\n239#1:556,6\n239#1:571,6\n239#1:580\n114#1:331,9\n114#1:346\n115#1:364,9\n115#1:379,3\n120#1:418,9\n120#1:433\n120#1:454,2\n114#1:459,2\n205#1:500,9\n205#1:515\n205#1:517,2\n239#1:562,9\n239#1:577,3\n115#1:347\n115#1:348,10\n115#1:383\n120#1:402\n120#1:403,9\n120#1:457\n205#1:485\n205#1:486,8\n205#1:520\n130#1:434\n183#1:463\n184#1:464\n208#1:471\n209#1:472\n221#1:516\n130#1:435\n157#1:458\n73#1:582\n73#1:583,2\n76#1:585\n79#1:586\n176#1:587\n199#1:588\n231#1:589\n231#1:590,2\n233#1:592\n132#1:594,13\n*E\n"})
public final class HomeCarouselSectionKt {
    private static final Unit DesktopCarouselSection$lambda$0(String $title, List $items, Modifier $modifier, Function0 $onViewAll, SectionFocus $focus, Function1 $onItemClick, Function4 $itemContent, int $$changed, int $$default, Composer $composer, int $force) {
        DesktopCarouselSection($title, $items, $modifier, $onViewAll, $focus, $onItemClick, $itemContent, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopCarouselSection$lambda$14(String $title, List $items, Modifier $modifier, Function0 $onViewAll, SectionFocus $focus, Function1 $onItemClick, Function4 $itemContent, int $$changed, int $$default, Composer $composer, int $force) {
        DesktopCarouselSection($title, $items, $modifier, $onViewAll, $focus, $onItemClick, $itemContent, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit SectionFocusMark$lambda$2(boolean $visible, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        SectionFocusMark($visible, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit CarouselArrow$lambda$1(BoxScope $this_CarouselArrow, Alignment $alignment, ImageVector $icon, String $description, boolean $visible, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        CarouselArrow($this_CarouselArrow, $alignment, $icon, $description, $visible, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit CarouselArrow$lambda$5(BoxScope $this_CarouselArrow, Alignment $alignment, ImageVector $icon, String $description, boolean $visible, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        CarouselArrow($this_CarouselArrow, $alignment, $icon, $description, $visible, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit DesktopHoverCard$lambda$8(boolean $focused, Function2 $content, int $$changed, int $$default, Composer $composer, int $force) {
        DesktopHoverCard($focused, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final void DesktopCarouselSection$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean DesktopCarouselSection$lambda$4$0(LazyListState $listState) {
        return $listState.getFirstVisibleItemIndex() > 0 || $listState.getFirstVisibleItemScrollOffset() > 0;
    }

    private static final boolean DesktopCarouselSection$lambda$6$0(LazyListState $listState, List $items) {
        LazyListItemInfo lastVisibleItem = (LazyListItemInfo) CollectionsKt.lastOrNull($listState.getLayoutInfo().getVisibleItemsInfo());
        return lastVisibleItem != null && lastVisibleItem.getIndex() < $items.size() - 1;
    }

    private static final Unit DesktopCarouselSection$lambda$8$0(CoroutineScope $scope, LazyListState $listState, List $items, int direction) {
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new HomeCarouselSectionKt$DesktopCarouselSection$scrollByPage$1$1$1(direction, $listState, $items, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopCarouselSection$lambda$9$0(State $indexState, State $itemsState, SectionFocus $focus, CoroutineScope $scope, LazyListState $listState, int direction) {
        int current = ((Number) $indexState.getValue()).intValue();
        int next = RangesKt.coerceIn(current + direction, 0, CollectionsKt.getLastIndex((List) $itemsState.getValue()));
        if (next != current) {
            $focus.getOnIndexChange().invoke(Integer.valueOf(next));
            BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new HomeCarouselSectionKt$DesktopCarouselSection$move$1$1$1($listState, next, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopCarouselSection$lambda$10$0(State $itemsState, State $indexState, State $clickState) {
        Object it = CollectionsKt.getOrNull((List) $itemsState.getValue(), ((Number) $indexState.getValue()).intValue());
        if (it != null) {
            ((Function1) $clickState.getValue()).invoke(it);
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopCarouselSection$lambda$13$1$0(MutableState $pointerInside$delegate, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        Intrinsics.checkNotNullParameter($this$onPointerEvent, "$this$onPointerEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        DesktopCarouselSection$lambda$3($pointerInside$delegate, true);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopCarouselSection$lambda$13$2$0(SectionFocus $focus, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        Intrinsics.checkNotNullParameter($this$onPointerEvent, "$this$onPointerEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        $focus.getOnFocus().invoke();
        return Unit.INSTANCE;
    }

    private static final Unit DesktopCarouselSection$lambda$13$3$0(MutableState $pointerInside$delegate, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        Intrinsics.checkNotNullParameter($this$onPointerEvent, "$this$onPointerEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        DesktopCarouselSection$lambda$3($pointerInside$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopCarouselSection$lambda$13$4$0$0(final List $items, final Function4 $itemContent, final SectionFocus $focus, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        $this$LazyRow.items($items.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.home.HomeCarouselSectionKt$DesktopCarouselSection$lambda$13$4$0$0$$inlined$itemsIndexed$default$2
            private Object invoke(int index) {
                $items.get(index);
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                $items.get(((Number) p1).intValue());
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.home.HomeCarouselSectionKt$DesktopCarouselSection$lambda$13$4$0$0$$inlined$itemsIndexed$default$3
            @FunctionKeyMeta(key = 2039820996, startOffset = 10821, endOffset = 10863)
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
                    ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                }
                Object item = $items.get(it);
                int $changed2 = (14 & $dirty) | (112 & $dirty);
                $composer.startReplaceGroup(-850452018);
                $itemContent.invoke(item, Boolean.valueOf($focus.getActive() && $focus.getKeyboardMode() && it == $focus.getFocusedIndex()), $composer, Integer.valueOf(14 & ($changed2 >> 6)));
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
                        ComposerKt.traceEventStart(2039820996, i, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                    }
                    Object obj = $items.get(iIntValue);
                    int i2 = (14 & i) | (112 & i);
                    composer.startReplaceGroup(-850452018);
                    $itemContent.invoke(obj, Boolean.valueOf($focus.getActive() && $focus.getKeyboardMode() && iIntValue == $focus.getFocusedIndex()), composer, Integer.valueOf(14 & (i2 >> 6)));
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    private static final Unit DesktopCarouselSection$lambda$13$4$1$0(SectionFocus $focus, Function1 $scrollByPage) {
        $focus.getOnFocus().invoke();
        $scrollByPage.invoke(-1);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopCarouselSection$lambda$13$4$2$0(SectionFocus $focus, Function1 $scrollByPage) {
        $focus.getOnFocus().invoke();
        $scrollByPage.invoke(1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:34:0x0094  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:44:0x0142  */
    /* JADX WARN: Code duplicated, block: B:47:0x0152  */
    /* JADX WARN: Code duplicated, block: B:50:0x0163 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1735449564, startOffset = 7510, endOffset = 8042)
    @Composable
    private static void SectionFocusMark(boolean visible, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float f;
        State alpha$delegate;
        Modifier modifier2;
        boolean invalid$iv;
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(1735449564);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(visible) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1735449564, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.SectionFocusMark (HomeCarouselSection.kt:174)");
                }
                if (visible) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                alpha$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(220, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "sectionFocusMark", (Function1) null, $composer2, 3072, 20);
                modifier2 = SizeKt.size-VpY3zN4(OffsetKt.offset-VpY3zN4$default(modifier, Dp.constructor-impl(-12.0f), 0.0f, 2, (Object) null), Dp.constructor-impl(3.0f), Dp.constructor-impl(20.0f));
                invalid$iv = $composer2.changed(alpha$delegate);
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (v1) -> {
                        return SectionFocusMark$lambda$1$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj), RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), (Shape) null, 2, (Object) null), $composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return SectionFocusMark$lambda$2(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1735449564, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.SectionFocusMark (HomeCarouselSection.kt:174)");
            }
            if (visible) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            alpha$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(220, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "sectionFocusMark", (Function1) null, $composer2, 3072, 20);
            modifier2 = SizeKt.size-VpY3zN4(OffsetKt.offset-VpY3zN4$default(modifier, Dp.constructor-impl(-12.0f), 0.0f, 2, (Object) null), Dp.constructor-impl(3.0f), Dp.constructor-impl(20.0f));
            invalid$iv = $composer2.changed(alpha$delegate);
            Object it$iv2 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv2 = (v1) -> {
                    return SectionFocusMark$lambda$1$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv2);
                obj = value$iv2;
            } else {
                Object value$iv3 = (v1) -> {
                    return SectionFocusMark$lambda$1$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            }
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj), RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), (Shape) null, 2, (Object) null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier4 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return SectionFocusMark$lambda$2(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 742440013, startOffset = 8065, endOffset = 9132)
    @Composable
    private static void CarouselArrow(BoxScope $this$CarouselArrow, Alignment alignment, ImageVector icon, String description, boolean visible, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$CarouselArrow, "<this>");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer2 = $composer.startRestartGroup(742440013);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed($this$CarouselArrow) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(alignment) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(icon) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(description) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(visible) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        if (!$composer2.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(742440013, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.CarouselArrow (HomeCarouselSection.kt:197)");
            }
            State progress$delegate = AnimateAsStateKt.animateFloatAsState(visible ? 1.0f : 0.0f, AnimationSpecKt.tween$default(320, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "carouselArrow", (Function1) null, $composer2, 3072, 20);
            if (CarouselArrow$lambda$0(progress$delegate) > 0.01f || visible) {
                Modifier modifier = SizeKt.size-3ABfNKs(PaddingKt.padding-VpY3zN4$default($this$CarouselArrow.align(Modifier.Companion, alignment), Dp.constructor-impl(10.0f), 0.0f, 2, (Object) null), Dp.constructor-impl(46.0f));
                boolean invalid$iv = $composer2.changed(progress$delegate);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (v1) -> {
                        return CarouselArrow$lambda$2$0(r0, v1);
                    };
                    modifier = modifier;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Modifier modifier2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                Object objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv2 = HomeCarouselSectionKt::CarouselArrow$lambda$3$0;
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = objRememberedValue;
                }
                Modifier modifier$iv = ClickableKt.clickable-oSLSa3U$default(FocusPropertiesKt.focusProperties(modifier2, (Function1) obj2), visible, (String) null, (Role) null, (MutableInteractionSource) null, function0, 14, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                IconKt.Icon-ww6aTOc(icon, description, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3456 | (14 & ($dirty >> 6)) | (112 & ($dirty >> 6)), 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return CarouselArrow$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                    return;
                }
                return;
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                return CarouselArrow$lambda$5(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final float CarouselArrow$lambda$0(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit CarouselArrow$lambda$2$0(State $progress$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(CarouselArrow$lambda$0($progress$delegate));
        $this$graphicsLayer.setScaleX(0.85f + (0.15f * CarouselArrow$lambda$0($progress$delegate)));
        $this$graphicsLayer.setScaleY(0.85f + (0.15f * CarouselArrow$lambda$0($progress$delegate)));
        return Unit.INSTANCE;
    }

    private static final Unit CarouselArrow$lambda$3$0(FocusProperties $this$focusProperties) {
        Intrinsics.checkNotNullParameter($this$focusProperties, "$this$focusProperties");
        $this$focusProperties.setCanFocus(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00db  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:42:0x0123  */
    /* JADX WARN: Code duplicated, block: B:43:0x0127  */
    /* JADX WARN: Code duplicated, block: B:45:0x0135  */
    /* JADX WARN: Code duplicated, block: B:49:0x0154  */
    /* JADX WARN: Code duplicated, block: B:50:0x0159  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:60:0x020c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0236  */
    /* JADX WARN: Code duplicated, block: B:64:0x025a  */
    /* JADX WARN: Code duplicated, block: B:67:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:75:0x037e  */
    /* JADX WARN: Code duplicated, block: B:78:0x038e  */
    /* JADX WARN: Code duplicated, block: B:81:0x039f A[RETURN] */
    @FunctionKeyMeta(key = 1177297444, startOffset = 9195, endOffset = 10024)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void DesktopHoverCard(boolean focused, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        State state;
        boolean z2;
        boolean z3;
        CompositionLocal this_$iv;
        boolean z4;
        float f;
        State hoverScale$delegate;
        Modifier modifier;
        boolean invalid$iv;
        Object obj2;
        Modifier modifierGraphicsLayer;
        int i4;
        PointerEventPass pointerEventPass;
        Object it$iv2;
        Object obj3;
        Modifier modifier2;
        int i5;
        PointerEventPass pointerEventPass2;
        Object it$iv3;
        Object obj4;
        Function0 factory$iv$iv$iv;
        int i6;
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(1177297444);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(focused) ? 4 : 2;
            }
            if (($changed & 48) == 0) {
                int i7 = $dirty;
                if ($composer2.changedInstance(function2)) {
                    i6 = 32;
                } else {
                    i6 = 16;
                }
                $dirty = i7 | i6;
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 1) != 0) {
                    focused = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1177297444, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.DesktopHoverCard (HomeCarouselSection.kt:229)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                state = (MutableState) obj;
                if (focused) {
                    $composer2.startReplaceGroup(165385156);
                    $composer2.endReplaceGroup();
                    z3 = true;
                } else {
                    $composer2.startReplaceGroup(1806450703);
                    if (((Boolean) state.getValue()).booleanValue()) {
                        $composer2.startReplaceGroup(1806451230);
                        this_$iv = KeyboardModeKt.getLocalKeyboardMode();
                        if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        $composer2.endReplaceGroup();
                        z2 = z4;
                    } else {
                        $composer2.startReplaceGroup(165414519);
                        $composer2.endReplaceGroup();
                        z2 = false;
                    }
                    $composer2.endReplaceGroup();
                    z3 = z2;
                }
                if (z3) {
                    f = 1.05f;
                } else {
                    f = 1.0f;
                }
                hoverScale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(320, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "hoverScale", (Function1) null, $composer2, 3072, 20);
                modifier = Modifier.Companion;
                invalid$iv = $composer2.changed(hoverScale$delegate);
                Object it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (v1) -> {
                        return DesktopHoverCard$lambda$4$0(r0, v1);
                    };
                    modifier = modifier;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv4;
                }
                modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj2);
                i4 = PointerEventType.Companion.getEnter-7fucELk();
                pointerEventPass = null;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object it$iv5 = (v1, v2) -> {
                        return DesktopHoverCard$lambda$5$0(r0, v1, v2);
                    };
                    modifierGraphicsLayer = modifierGraphicsLayer;
                    i4 = i4;
                    pointerEventPass = null;
                    $composer2.updateRememberedValue(it$iv5);
                    obj3 = it$iv5;
                } else {
                    obj3 = it$iv2;
                }
                modifier2 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifierGraphicsLayer, i4, pointerEventPass, (Function2) obj3, 2, (Object) null);
                i5 = PointerEventType.Companion.getExit-7fucELk();
                pointerEventPass2 = null;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object it$iv6 = (v1, v2) -> {
                        return DesktopHoverCard$lambda$6$0(r0, v1, v2);
                    };
                    modifier2 = modifier2;
                    i5 = i5;
                    pointerEventPass2 = null;
                    $composer2.updateRememberedValue(it$iv6);
                    obj4 = it$iv6;
                } else {
                    obj4 = it$iv3;
                }
                Modifier modifier$iv = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier2, i5, pointerEventPass2, (Function2) obj4, 2, (Object) null);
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
                CompositionLocalKt.CompositionLocalProvider(CardFocusKt.getLocalCardFocused().provides(Boolean.valueOf(focused)), ComposableLambdaKt.rememberComposableLambda(1459136558, true, (v1, v2) -> {
                    return DesktopHoverCard$lambda$7$0(r3, v1, v2);
                }, $composer2, 54), $composer2, 48 | ProvidedValue.$stable);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z5 = focused;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return DesktopHoverCard$lambda$8(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if (($changed & 48) == 0) {
            int i8 = $dirty;
            if ($composer2.changedInstance(function2)) {
                i6 = 32;
            } else {
                i6 = 16;
            }
            $dirty = i8 | i6;
        }
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 1) != 0) {
                focused = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1177297444, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.DesktopHoverCard (HomeCarouselSection.kt:229)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            } else {
                obj = it$iv;
            }
            state = (MutableState) obj;
            if (focused) {
                $composer2.startReplaceGroup(165385156);
                $composer2.endReplaceGroup();
                z3 = true;
            } else {
                $composer2.startReplaceGroup(1806450703);
                if (((Boolean) state.getValue()).booleanValue()) {
                    $composer2.startReplaceGroup(1806451230);
                    this_$iv = KeyboardModeKt.getLocalKeyboardMode();
                    if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    $composer2.endReplaceGroup();
                    z2 = z4;
                } else {
                    $composer2.startReplaceGroup(165414519);
                    $composer2.endReplaceGroup();
                    z2 = false;
                }
                $composer2.endReplaceGroup();
                z3 = z2;
            }
            if (z3) {
                f = 1.05f;
            } else {
                f = 1.0f;
            }
            hoverScale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(320, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "hoverScale", (Function1) null, $composer2, 3072, 20);
            modifier = Modifier.Companion;
            invalid$iv = $composer2.changed(hoverScale$delegate);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv4 = (v1) -> {
                    return DesktopHoverCard$lambda$4$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv4);
                obj2 = value$iv4;
            } else {
                Object value$iv5 = (v1) -> {
                    return DesktopHoverCard$lambda$4$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            }
            modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj2);
            i4 = PointerEventType.Companion.getEnter-7fucELk();
            pointerEventPass = null;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object it$iv8 = (v1, v2) -> {
                    return DesktopHoverCard$lambda$5$0(r0, v1, v2);
                };
                modifierGraphicsLayer = modifierGraphicsLayer;
                i4 = i4;
                pointerEventPass = null;
                $composer2.updateRememberedValue(it$iv8);
                obj3 = it$iv8;
            } else {
                obj3 = it$iv2;
            }
            modifier2 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifierGraphicsLayer, i4, pointerEventPass, (Function2) obj3, 2, (Object) null);
            i5 = PointerEventType.Companion.getExit-7fucELk();
            pointerEventPass2 = null;
            it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object it$iv9 = (v1, v2) -> {
                    return DesktopHoverCard$lambda$6$0(r0, v1, v2);
                };
                modifier2 = modifier2;
                i5 = i5;
                pointerEventPass2 = null;
                $composer2.updateRememberedValue(it$iv9);
                obj4 = it$iv9;
            } else {
                obj4 = it$iv3;
            }
            Modifier modifier$iv2 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier2, i5, pointerEventPass2, (Function2) obj4, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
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
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            CompositionLocalKt.CompositionLocalProvider(CardFocusKt.getLocalCardFocused().provides(Boolean.valueOf(focused)), ComposableLambdaKt.rememberComposableLambda(1459136558, true, (v1, v2) -> {
                return DesktopHoverCard$lambda$7$0(r3, v1, v2);
            }, $composer2, 54), $composer2, 48 | ProvidedValue.$stable);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z6 = focused;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return DesktopHoverCard$lambda$8(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final void DesktopHoverCard$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final float DesktopHoverCard$lambda$3(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit DesktopHoverCard$lambda$4$0(State $hoverScale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(DesktopHoverCard$lambda$3($hoverScale$delegate));
        $this$graphicsLayer.setScaleY(DesktopHoverCard$lambda$3($hoverScale$delegate));
        return Unit.INSTANCE;
    }

    private static final Unit DesktopHoverCard$lambda$5$0(MutableState $pointerInside$delegate, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        Intrinsics.checkNotNullParameter($this$onPointerEvent, "$this$onPointerEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        DesktopHoverCard$lambda$2($pointerInside$delegate, true);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopHoverCard$lambda$6$0(MutableState $pointerInside$delegate, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        Intrinsics.checkNotNullParameter($this$onPointerEvent, "$this$onPointerEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        DesktopHoverCard$lambda$2($pointerInside$delegate, false);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1459136558, startOffset = 10003, endOffset = 10016)
    @Composable
    private static final Unit DesktopHoverCard$lambda$7$0(Function2 $content, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1459136558, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.home.DesktopHoverCard.<anonymous>.<anonymous> (HomeCarouselSection.kt:247)");
            }
            $content.invoke($composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:102:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:105:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x0317  */
    /* JADX WARN: Code duplicated, block: B:109:0x0342  */
    /* JADX WARN: Code duplicated, block: B:113:0x0355  */
    /* JADX WARN: Code duplicated, block: B:117:0x036b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0376  */
    /* JADX WARN: Code duplicated, block: B:123:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:124:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:127:0x0416  */
    /* JADX WARN: Code duplicated, block: B:129:0x0421  */
    /* JADX WARN: Code duplicated, block: B:133:0x047b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0486  */
    /* JADX WARN: Code duplicated, block: B:139:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:140:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:143:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:145:0x0500  */
    /* JADX WARN: Code duplicated, block: B:149:0x054d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0551  */
    /* JADX WARN: Code duplicated, block: B:153:0x056c  */
    /* JADX WARN: Code duplicated, block: B:155:0x0577  */
    /* JADX WARN: Code duplicated, block: B:159:0x0627  */
    /* JADX WARN: Code duplicated, block: B:162:0x063b  */
    /* JADX WARN: Code duplicated, block: B:163:0x0647  */
    /* JADX WARN: Code duplicated, block: B:166:0x0700  */
    /* JADX WARN: Code duplicated, block: B:169:0x0714  */
    /* JADX WARN: Code duplicated, block: B:170:0x0720  */
    /* JADX WARN: Code duplicated, block: B:173:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:174:0x0804  */
    /* JADX WARN: Code duplicated, block: B:177:0x0827  */
    /* JADX WARN: Code duplicated, block: B:178:0x082b  */
    /* JADX WARN: Code duplicated, block: B:181:0x083c  */
    /* JADX WARN: Code duplicated, block: B:184:0x0848  */
    /* JADX WARN: Code duplicated, block: B:188:0x0897  */
    /* JADX WARN: Code duplicated, block: B:189:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:192:0x091d  */
    /* JADX WARN: Code duplicated, block: B:195:0x0931  */
    /* JADX WARN: Code duplicated, block: B:196:0x093d  */
    /* JADX WARN: Code duplicated, block: B:199:0x0a22  */
    /* JADX WARN: Code duplicated, block: B:203:0x0a35  */
    /* JADX WARN: Code duplicated, block: B:207:0x0a44  */
    /* JADX WARN: Code duplicated, block: B:208:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:211:0x0a55  */
    /* JADX WARN: Code duplicated, block: B:212:0x0a59  */
    /* JADX WARN: Code duplicated, block: B:215:0x0a6b  */
    /* JADX WARN: Code duplicated, block: B:218:0x0a7b  */
    /* JADX WARN: Code duplicated, block: B:222:0x0ae1  */
    /* JADX WARN: Code duplicated, block: B:225:0x0afb  */
    /* JADX WARN: Code duplicated, block: B:228:0x0b0b  */
    /* JADX WARN: Code duplicated, block: B:229:0x0b0f  */
    /* JADX WARN: Code duplicated, block: B:232:0x0b2a  */
    /* JADX WARN: Code duplicated, block: B:234:0x0b35  */
    /* JADX WARN: Code duplicated, block: B:238:0x0b94  */
    /* JADX WARN: Code duplicated, block: B:241:0x0bae  */
    /* JADX WARN: Code duplicated, block: B:244:0x0bbe  */
    /* JADX WARN: Code duplicated, block: B:245:0x0bc2  */
    /* JADX WARN: Code duplicated, block: B:248:0x0bdd  */
    /* JADX WARN: Code duplicated, block: B:250:0x0be8  */
    /* JADX WARN: Code duplicated, block: B:255:0x0c62  */
    /* JADX WARN: Code duplicated, block: B:258:0x0c77  */
    /* JADX WARN: Code duplicated, block: B:261:0x0c91 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:48:0x010d  */
    /* JADX WARN: Code duplicated, block: B:50:0x011b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0120  */
    /* JADX WARN: Code duplicated, block: B:55:0x012d  */
    /* JADX WARN: Code duplicated, block: B:57:0x013b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0140  */
    /* JADX WARN: Code duplicated, block: B:62:0x0151  */
    /* JADX WARN: Code duplicated, block: B:63:0x0155  */
    /* JADX WARN: Code duplicated, block: B:66:0x0162  */
    /* JADX WARN: Code duplicated, block: B:68:0x0169  */
    /* JADX WARN: Code duplicated, block: B:71:0x0178  */
    /* JADX WARN: Code duplicated, block: B:74:0x0180  */
    /* JADX WARN: Code duplicated, block: B:77:0x0193  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:82:0x01bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:89:0x0222  */
    /* JADX WARN: Code duplicated, block: B:90:0x023b  */
    /* JADX WARN: Code duplicated, block: B:93:0x025d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0286  */
    /* JADX WARN: Code duplicated, block: B:96:0x028a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0299  */
    @FunctionKeyMeta(key = 1087660973, startOffset = 2866, endOffset = 7089)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final <T> void DesktopCarouselSection(String title, List<? extends T> list, Modifier modifier, Function0<Unit> function0, SectionFocus focus, Function1<? super T, Unit> function1, Function4<? super T, ? super Boolean, ? super Composer, ? super Integer, Unit> function4, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        LazyListState listState;
        Object it$iv$iv;
        Object obj;
        CoroutineScope scope;
        Object it$iv;
        Object obj2;
        State state;
        boolean z2;
        boolean isSectionHovered;
        Object it$iv2;
        Object obj3;
        Object it$iv3;
        Object obj4;
        boolean z3;
        boolean invalid$iv;
        Object obj5;
        Function1 scrollByPage;
        State indexState;
        State itemsState;
        State clickState;
        boolean z4;
        boolean invalid$iv2;
        Object obj6;
        Function1 move;
        boolean invalid$iv3;
        Object obj7;
        Function0 enter;
        Boolean boolValueOf;
        boolean z5;
        boolean invalid$iv4;
        Object obj8;
        Pair<Integer, Integer> scrollRequest;
        boolean z6;
        boolean invalid$iv5;
        Object obj9;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Modifier modifier2;
        int i6;
        PointerEventPass pointerEventPass;
        Object it$iv4;
        Object obj10;
        Modifier modifier3;
        int i7;
        PointerEventPass pointerEventPass2;
        boolean z7;
        boolean invalid$iv6;
        Object obj11;
        Modifier modifier4;
        int i8;
        PointerEventPass pointerEventPass3;
        Object it$iv5;
        Object obj12;
        Function0 factory$iv$iv$iv3;
        Modifier modifier5;
        LazyListState lazyListState;
        PaddingValues paddingValues;
        boolean z8;
        Arrangement.Horizontal horizontal;
        Alignment.Vertical vertical;
        FlingBehavior flingBehavior;
        boolean z9;
        OverscrollEffect overscrollEffect;
        LazyLayoutCacheWindow lazyLayoutCacheWindow;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean invalid$iv7;
        Object obj13;
        BoxScope boxScope;
        Alignment centerStart;
        ImageVector keyboardArrowLeft;
        String strStringResource;
        boolean z13;
        boolean z14;
        boolean invalid$iv8;
        Object obj14;
        BoxScope boxScope2;
        Alignment centerEnd;
        ImageVector keyboardArrowRight;
        String strStringResource2;
        boolean z15;
        boolean z16;
        boolean invalid$iv9;
        Object obj15;
        CompositionLocal this_$iv;
        boolean z17;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        int i9;
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(focus, "focus");
        Intrinsics.checkNotNullParameter(function1, "onItemClick");
        Intrinsics.checkNotNullParameter(function4, "itemContent");
        Composer $composer2 = $composer.startRestartGroup(1087660973);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i4 = $dirty;
                    if ($composer2.changedInstance(function0)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                }
                if (($changed & 24576) == 0) {
                    int i12 = $dirty;
                    if ($composer2.changed(focus)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    $dirty = i12 | i11;
                }
                if (($changed & 196608) == 0) {
                    int i13 = $dirty;
                    if ($composer2.changedInstance(function1)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    $dirty = i13 | i10;
                }
                if (($changed & 1572864) == 0) {
                    int i14 = $dirty;
                    if ($composer2.changedInstance(function4)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    $dirty = i14 | i9;
                }
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        function0 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1087660973, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.DesktopCarouselSection (HomeCarouselSection.kt:67)");
                    }
                    if (list.isEmpty()) {
                        scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            Modifier modifier6 = modifier;
                            Function0<Unit> function2 = function0;
                            scopeUpdateScopeEndRestartGroup2.updateScope((v9, v10) -> {
                                return DesktopCarouselSection$lambda$0(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                            });
                            return;
                        }
                        return;
                    }
                    listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                    it$iv$iv = $composer2.rememberedValue();
                    if (it$iv$iv == Composer.Companion.getEmpty()) {
                        Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                        $composer2.updateRememberedValue(value$iv$iv);
                        obj = value$iv$iv;
                    } else {
                        obj = it$iv$iv;
                    }
                    scope = (CoroutineScope) obj;
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv);
                        obj2 = value$iv;
                    } else {
                        obj2 = it$iv;
                    }
                    state = (MutableState) obj2;
                    if (((Boolean) state.getValue()).booleanValue()) {
                        $composer2.startReplaceGroup(1565157831);
                        this_$iv = KeyboardModeKt.getLocalKeyboardMode();
                        if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                            z17 = false;
                        } else {
                            z17 = true;
                        }
                        $composer2.endReplaceGroup();
                        z2 = z17;
                    } else {
                        $composer2.startReplaceGroup(1275253742);
                        $composer2.endReplaceGroup();
                        z2 = false;
                    }
                    isSectionHovered = z2;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = SnapshotStateKt.derivedStateOf(() -> {
                            return DesktopCarouselSection$lambda$4$0(r0);
                        });
                        $composer2.updateRememberedValue(value$iv2);
                        obj3 = value$iv2;
                    } else {
                        obj3 = it$iv2;
                    }
                    State canScrollLeft$delegate = (State) obj3;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = SnapshotStateKt.derivedStateOf(() -> {
                            return DesktopCarouselSection$lambda$6$0(r0, r1);
                        });
                        $composer2.updateRememberedValue(value$iv3);
                        obj4 = value$iv3;
                    } else {
                        obj4 = it$iv3;
                    }
                    State canScrollRight$delegate = (State) obj4;
                    boolean zChangedInstance = $composer2.changedInstance(scope) | $composer2.changed(listState);
                    if (($dirty & 112) != 32 || (($dirty & 64) != 0 && $composer2.changedInstance(list))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = zChangedInstance | z3;
                    Object it$iv6 = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv4 = (v3) -> {
                            return DesktopCarouselSection$lambda$8$0(r0, r1, r2, v3);
                        };
                        $composer2.updateRememberedValue(value$iv4);
                        obj5 = value$iv4;
                    } else {
                        obj5 = it$iv6;
                    }
                    scrollByPage = (Function1) obj5;
                    indexState = SnapshotStateKt.rememberUpdatedState(Integer.valueOf(focus.getFocusedIndex()), $composer2, 0);
                    itemsState = SnapshotStateKt.rememberUpdatedState(list, $composer2, 14 & ($dirty >> 3));
                    clickState = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 15));
                    boolean zChanged = $composer2.changed(indexState) | $composer2.changed(itemsState);
                    if (($dirty & 57344) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv2 = zChanged | z4 | $composer2.changedInstance(scope) | $composer2.changed(listState);
                    Object it$iv7 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv5 = (v5) -> {
                            return DesktopCarouselSection$lambda$9$0(r0, r1, r2, r3, r4, v5);
                        };
                        $composer2.updateRememberedValue(value$iv5);
                        obj6 = value$iv5;
                    } else {
                        obj6 = it$iv7;
                    }
                    move = (Function1) obj6;
                    invalid$iv3 = $composer2.changed(itemsState) | $composer2.changed(indexState) | $composer2.changed(clickState);
                    Object it$iv8 = $composer2.rememberedValue();
                    if (!invalid$iv3 || it$iv8 == Composer.Companion.getEmpty()) {
                        Object value$iv6 = () -> {
                            return DesktopCarouselSection$lambda$10$0(r0, r1, r2);
                        };
                        $composer2.updateRememberedValue(value$iv6);
                        obj7 = value$iv6;
                    } else {
                        obj7 = it$iv8;
                    }
                    enter = (Function0) obj7;
                    boolValueOf = Boolean.valueOf(focus.getActive());
                    if (($dirty & 57344) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    invalid$iv4 = z5 | $composer2.changed(move) | $composer2.changed(enter) | $composer2.changed(indexState);
                    Object it$iv9 = $composer2.rememberedValue();
                    if (!invalid$iv4 || it$iv9 == Composer.Companion.getEmpty()) {
                        Object value$iv7 = (Function2) new HomeCarouselSectionKt$DesktopCarouselSection$2$1(focus, move, enter, indexState, null);
                        boolValueOf = boolValueOf;
                        $composer2.updateRememberedValue(value$iv7);
                        obj8 = value$iv7;
                    } else {
                        obj8 = it$iv9;
                    }
                    EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj8, $composer2, 0);
                    scrollRequest = focus.getScrollRequest();
                    if (($dirty & 57344) == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    invalid$iv5 = z6 | $composer2.changed(listState);
                    Object it$iv10 = $composer2.rememberedValue();
                    if (!invalid$iv5 || it$iv10 == Composer.Companion.getEmpty()) {
                        Object value$iv8 = (Function2) new HomeCarouselSectionKt$DesktopCarouselSection$3$1(focus, listState, null);
                        scrollRequest = scrollRequest;
                        $composer2.updateRememberedValue(value$iv8);
                        obj9 = value$iv8;
                    } else {
                        obj9 = it$iv10;
                    }
                    EffectsKt.LaunchedEffect(scrollRequest, (Function2) obj9, $composer2, 0);
                    Modifier modifier$iv = modifier;
                    int $changed$iv = 14 & ($dirty >> 6);
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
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
                    Modifier modifier$iv2 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                    BoxScope $this$DesktopCarouselSection_u24lambda_u2413_u240 = BoxScopeInstance.INSTANCE;
                    SectionHeaderKt.SectionHeader(title, function0, null, $composer2, (14 & $dirty) | (112 & ($dirty >> 6)), 4);
                    SectionFocusMark(focus.getActive(), $this$DesktopCarouselSection_u24lambda_u2413_u240.align(Modifier.Companion, Alignment.Companion.getCenterStart()), $composer2, 0, 0);
                    $composer2.endNode();
                    modifier2 = Modifier.Companion;
                    i6 = PointerEventType.Companion.getEnter-7fucELk();
                    pointerEventPass = null;
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv9 = (v1, v2) -> {
                            return DesktopCarouselSection$lambda$13$1$0(r0, v1, v2);
                        };
                        modifier2 = modifier2;
                        i6 = i6;
                        pointerEventPass = null;
                        $composer2.updateRememberedValue(value$iv9);
                        obj10 = value$iv9;
                    } else {
                        obj10 = it$iv4;
                    }
                    modifier3 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier2, i6, pointerEventPass, (Function2) obj10, 2, (Object) null);
                    i7 = PointerEventType.Companion.getMove-7fucELk();
                    pointerEventPass2 = null;
                    if (($dirty & 57344) == 16384) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    invalid$iv6 = z7;
                    Object it$iv11 = $composer2.rememberedValue();
                    if (!invalid$iv6 || it$iv11 == Composer.Companion.getEmpty()) {
                        Object value$iv10 = (v1, v2) -> {
                            return DesktopCarouselSection$lambda$13$2$0(r0, v1, v2);
                        };
                        modifier3 = modifier3;
                        i7 = i7;
                        pointerEventPass2 = null;
                        $composer2.updateRememberedValue(value$iv10);
                        obj11 = value$iv10;
                    } else {
                        obj11 = it$iv11;
                    }
                    modifier4 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier3, i7, pointerEventPass2, (Function2) obj11, 2, (Object) null);
                    i8 = PointerEventType.Companion.getExit-7fucELk();
                    pointerEventPass3 = null;
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv11 = (v1, v2) -> {
                            return DesktopCarouselSection$lambda$13$3$0(r0, v1, v2);
                        };
                        modifier4 = modifier4;
                        i8 = i8;
                        pointerEventPass3 = null;
                        $composer2.updateRememberedValue(value$iv11);
                        obj12 = value$iv11;
                    } else {
                        obj12 = it$iv5;
                    }
                    Modifier modifier$iv3 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier4, i8, pointerEventPass3, (Function2) obj12, 2, (Object) null);
                    MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                    BoxScope $this$DesktopCarouselSection_u24lambda_u2413_u244 = BoxScopeInstance.INSTANCE;
                    Modifier modifierM1258bleedHorizontally3ABfNKs = HomeLayoutSupportKt.m1258bleedHorizontally3ABfNKs(Modifier.Companion, HomeScreenKt.getRING_BLEED());
                    Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dimens.INSTANCE.m1853itemSpacingchRvn1I($composer2, 6));
                    float arg0$iv = Dp.constructor-impl(4.0f);
                    float other$iv = HomeScreenKt.getRING_BLEED();
                    float f = Dp.constructor-impl(arg0$iv + other$iv + 0.0f);
                    float arg0$iv2 = HomeScreenKt.getRING_BLEED();
                    float other$iv2 = Dp.constructor-impl(22.0f);
                    PaddingValues paddingValues2 = PaddingKt.PaddingValues-a9UjIt4(f, HomeScreenKt.getHOVER_HEADROOM(), Dp.constructor-impl(arg0$iv2 + other$iv2 + 0.0f), HomeScreenKt.getHOVER_HEADROOM());
                    modifier5 = modifierM1258bleedHorizontally3ABfNKs;
                    lazyListState = listState;
                    paddingValues = paddingValues2;
                    z8 = false;
                    horizontal = horizontal2;
                    vertical = null;
                    flingBehavior = null;
                    z9 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    if (($dirty & 112) != 32 || (($dirty & 64) != 0 && $composer2.changedInstance(list))) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (($dirty & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z18 = z10 | z11;
                    if (($dirty & 57344) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    invalid$iv7 = z18 | z12;
                    Object it$iv12 = $composer2.rememberedValue();
                    if (!invalid$iv7 || it$iv12 == Composer.Companion.getEmpty()) {
                        Object value$iv12 = (v3) -> {
                            return DesktopCarouselSection$lambda$13$4$0$0(r0, r1, r2, v3);
                        };
                        modifier5 = modifier5;
                        lazyListState = lazyListState;
                        paddingValues = paddingValues;
                        z8 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z9 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer2.updateRememberedValue(value$iv12);
                        obj13 = value$iv12;
                    } else {
                        obj13 = it$iv12;
                    }
                    LazyDslKt.LazyRow(modifier5, lazyListState, paddingValues, z8, horizontal, vertical, flingBehavior, z9, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj13, $composer2, 0, 0, 1000);
                    boxScope = $this$DesktopCarouselSection_u24lambda_u2413_u244;
                    centerStart = Alignment.Companion.getCenterStart();
                    keyboardArrowLeft = KeyboardArrowLeftKt.getKeyboardArrowLeft(Icons.AutoMirrored.Rounded.INSTANCE);
                    strStringResource = StringResourcesKt.stringResource(String0_commonMainKt.getAction_previous(Res.string.INSTANCE), $composer2, 0);
                    if (isSectionHovered || !((Boolean) canScrollLeft$delegate.getValue()).booleanValue()) {
                        z13 = false;
                    } else {
                        z13 = true;
                    }
                    if (($dirty & 57344) == 16384) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    invalid$iv8 = z14 | $composer2.changed(scrollByPage);
                    Object it$iv13 = $composer2.rememberedValue();
                    if (!invalid$iv8 || it$iv13 == Composer.Companion.getEmpty()) {
                        Object value$iv13 = () -> {
                            return DesktopCarouselSection$lambda$13$4$1$0(r0, r1);
                        };
                        boxScope = boxScope;
                        centerStart = centerStart;
                        keyboardArrowLeft = keyboardArrowLeft;
                        strStringResource = strStringResource;
                        z13 = z13;
                        $composer2.updateRememberedValue(value$iv13);
                        obj14 = value$iv13;
                    } else {
                        obj14 = it$iv13;
                    }
                    CarouselArrow(boxScope, centerStart, keyboardArrowLeft, strStringResource, z13, (Function0) obj14, $composer2, 54);
                    boxScope2 = $this$DesktopCarouselSection_u24lambda_u2413_u244;
                    centerEnd = Alignment.Companion.getCenterEnd();
                    keyboardArrowRight = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Rounded.INSTANCE);
                    strStringResource2 = StringResourcesKt.stringResource(String0_commonMainKt.getAction_next(Res.string.INSTANCE), $composer2, 0);
                    if (isSectionHovered || !((Boolean) canScrollRight$delegate.getValue()).booleanValue()) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    if (($dirty & 57344) == 16384) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    invalid$iv9 = z16 | $composer2.changed(scrollByPage);
                    Object it$iv14 = $composer2.rememberedValue();
                    if (!invalid$iv9 || it$iv14 == Composer.Companion.getEmpty()) {
                        Object value$iv14 = () -> {
                            return DesktopCarouselSection$lambda$13$4$2$0(r0, r1);
                        };
                        boxScope2 = boxScope2;
                        centerEnd = centerEnd;
                        keyboardArrowRight = keyboardArrowRight;
                        strStringResource2 = strStringResource2;
                        z15 = z15;
                        $composer2.updateRememberedValue(value$iv14);
                        obj15 = value$iv14;
                    } else {
                        obj15 = it$iv14;
                    }
                    CarouselArrow(boxScope2, centerEnd, keyboardArrowRight, strStringResource2, z15, (Function0) obj15, $composer2, 54);
                    $composer2.endNode();
                    Modifier modifier7 = Modifier.Companion;
                    float arg0$iv3 = HomeScreenKt.getSECTION_GAP();
                    float other$iv3 = HomeScreenKt.getHOVER_HEADROOM();
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(modifier7, Dp.constructor-impl((arg0$iv3 - other$iv3) + 0.0f)), $composer2, 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier8 = modifier;
                    Function0<Unit> function3 = function0;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return DesktopCarouselSection$lambda$14(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i4 = $dirty;
            i5 = 3072;
            $dirty = i4 | i5;
            if (($changed & 24576) == 0) {
                int i15 = $dirty;
                if ($composer2.changed(focus)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                $dirty = i15 | i11;
            }
            if (($changed & 196608) == 0) {
                int i16 = $dirty;
                if ($composer2.changedInstance(function1)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                $dirty = i16 | i10;
            }
            if (($changed & 1572864) == 0) {
                int i17 = $dirty;
                if ($composer2.changedInstance(function4)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                $dirty = i17 | i9;
            }
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    function0 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1087660973, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.DesktopCarouselSection (HomeCarouselSection.kt:67)");
                }
                if (list.isEmpty()) {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier9 = modifier;
                        Function0<Unit> function5 = function0;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v9, v10) -> {
                            return DesktopCarouselSection$lambda$0(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                        return;
                    }
                    return;
                }
                listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                it$iv$iv = $composer2.rememberedValue();
                if (it$iv$iv == Composer.Companion.getEmpty()) {
                    Object value$iv$iv2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                    $composer2.updateRememberedValue(value$iv$iv2);
                    obj = value$iv$iv2;
                } else {
                    obj = it$iv$iv;
                }
                scope = (CoroutineScope) obj;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv15 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv15);
                    obj2 = value$iv15;
                } else {
                    obj2 = it$iv;
                }
                state = (MutableState) obj2;
                if (((Boolean) state.getValue()).booleanValue()) {
                    $composer2.startReplaceGroup(1565157831);
                    this_$iv = KeyboardModeKt.getLocalKeyboardMode();
                    if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    $composer2.endReplaceGroup();
                    z2 = z17;
                } else {
                    $composer2.startReplaceGroup(1275253742);
                    $composer2.endReplaceGroup();
                    z2 = false;
                }
                isSectionHovered = z2;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv16 = SnapshotStateKt.derivedStateOf(() -> {
                        return DesktopCarouselSection$lambda$4$0(r0);
                    });
                    $composer2.updateRememberedValue(value$iv16);
                    obj3 = value$iv16;
                } else {
                    obj3 = it$iv2;
                }
                State canScrollLeft$delegate2 = (State) obj3;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv17 = SnapshotStateKt.derivedStateOf(() -> {
                        return DesktopCarouselSection$lambda$6$0(r0, r1);
                    });
                    $composer2.updateRememberedValue(value$iv17);
                    obj4 = value$iv17;
                } else {
                    obj4 = it$iv3;
                }
                State canScrollRight$delegate2 = (State) obj4;
                boolean zChangedInstance2 = $composer2.changedInstance(scope) | $composer2.changed(listState);
                if (($dirty & 112) != 32) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv = zChangedInstance2 | z3;
                Object it$iv15 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv18 = (v3) -> {
                        return DesktopCarouselSection$lambda$8$0(r0, r1, r2, v3);
                    };
                    $composer2.updateRememberedValue(value$iv18);
                    obj5 = value$iv18;
                } else {
                    Object value$iv19 = (v3) -> {
                        return DesktopCarouselSection$lambda$8$0(r0, r1, r2, v3);
                    };
                    $composer2.updateRememberedValue(value$iv19);
                    obj5 = value$iv19;
                }
                scrollByPage = (Function1) obj5;
                indexState = SnapshotStateKt.rememberUpdatedState(Integer.valueOf(focus.getFocusedIndex()), $composer2, 0);
                itemsState = SnapshotStateKt.rememberUpdatedState(list, $composer2, 14 & ($dirty >> 3));
                clickState = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 15));
                boolean zChanged2 = $composer2.changed(indexState) | $composer2.changed(itemsState);
                if (($dirty & 57344) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv2 = zChanged2 | z4 | $composer2.changedInstance(scope) | $composer2.changed(listState);
                Object it$iv16 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv20 = (v5) -> {
                        return DesktopCarouselSection$lambda$9$0(r0, r1, r2, r3, r4, v5);
                    };
                    $composer2.updateRememberedValue(value$iv20);
                    obj6 = value$iv20;
                } else {
                    Object value$iv21 = (v5) -> {
                        return DesktopCarouselSection$lambda$9$0(r0, r1, r2, r3, r4, v5);
                    };
                    $composer2.updateRememberedValue(value$iv21);
                    obj6 = value$iv21;
                }
                move = (Function1) obj6;
                invalid$iv3 = $composer2.changed(itemsState) | $composer2.changed(indexState) | $composer2.changed(clickState);
                Object it$iv17 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv22 = () -> {
                        return DesktopCarouselSection$lambda$10$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv22);
                    obj7 = value$iv22;
                } else {
                    Object value$iv23 = () -> {
                        return DesktopCarouselSection$lambda$10$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv23);
                    obj7 = value$iv23;
                }
                enter = (Function0) obj7;
                boolValueOf = Boolean.valueOf(focus.getActive());
                if (($dirty & 57344) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv4 = z5 | $composer2.changed(move) | $composer2.changed(enter) | $composer2.changed(indexState);
                Object it$iv18 = $composer2.rememberedValue();
                if (invalid$iv4) {
                    Object value$iv24 = (Function2) new HomeCarouselSectionKt$DesktopCarouselSection$2$1(focus, move, enter, indexState, null);
                    boolValueOf = boolValueOf;
                    $composer2.updateRememberedValue(value$iv24);
                    obj8 = value$iv24;
                } else {
                    Object value$iv25 = (Function2) new HomeCarouselSectionKt$DesktopCarouselSection$2$1(focus, move, enter, indexState, null);
                    boolValueOf = boolValueOf;
                    $composer2.updateRememberedValue(value$iv25);
                    obj8 = value$iv25;
                }
                EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj8, $composer2, 0);
                scrollRequest = focus.getScrollRequest();
                if (($dirty & 57344) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                invalid$iv5 = z6 | $composer2.changed(listState);
                Object it$iv19 = $composer2.rememberedValue();
                if (invalid$iv5) {
                    Object value$iv26 = (Function2) new HomeCarouselSectionKt$DesktopCarouselSection$3$1(focus, listState, null);
                    scrollRequest = scrollRequest;
                    $composer2.updateRememberedValue(value$iv26);
                    obj9 = value$iv26;
                } else {
                    Object value$iv27 = (Function2) new HomeCarouselSectionKt$DesktopCarouselSection$3$1(focus, listState, null);
                    scrollRequest = scrollRequest;
                    $composer2.updateRememberedValue(value$iv27);
                    obj9 = value$iv27;
                }
                EffectsKt.LaunchedEffect(scrollRequest, (Function2) obj9, $composer2, 0);
                Modifier modifier$iv4 = modifier;
                int $changed$iv2 = 14 & ($dirty >> 6);
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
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
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                Modifier modifier$iv5 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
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
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$DesktopCarouselSection_u24lambda_u2413_u241 = BoxScopeInstance.INSTANCE;
                SectionHeaderKt.SectionHeader(title, function0, null, $composer2, (14 & $dirty) | (112 & ($dirty >> 6)), 4);
                SectionFocusMark(focus.getActive(), $this$DesktopCarouselSection_u24lambda_u2413_u241.align(Modifier.Companion, Alignment.Companion.getCenterStart()), $composer2, 0, 0);
                $composer2.endNode();
                modifier2 = Modifier.Companion;
                i6 = PointerEventType.Companion.getEnter-7fucELk();
                pointerEventPass = null;
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv28 = (v1, v2) -> {
                        return DesktopCarouselSection$lambda$13$1$0(r0, v1, v2);
                    };
                    modifier2 = modifier2;
                    i6 = i6;
                    pointerEventPass = null;
                    $composer2.updateRememberedValue(value$iv28);
                    obj10 = value$iv28;
                } else {
                    obj10 = it$iv4;
                }
                modifier3 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier2, i6, pointerEventPass, (Function2) obj10, 2, (Object) null);
                i7 = PointerEventType.Companion.getMove-7fucELk();
                pointerEventPass2 = null;
                if (($dirty & 57344) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                invalid$iv6 = z7;
                Object it$iv110 = $composer2.rememberedValue();
                if (invalid$iv6) {
                    Object value$iv110 = (v1, v2) -> {
                        return DesktopCarouselSection$lambda$13$2$0(r0, v1, v2);
                    };
                    modifier3 = modifier3;
                    i7 = i7;
                    pointerEventPass2 = null;
                    $composer2.updateRememberedValue(value$iv110);
                    obj11 = value$iv110;
                } else {
                    Object value$iv111 = (v1, v2) -> {
                        return DesktopCarouselSection$lambda$13$2$0(r0, v1, v2);
                    };
                    modifier3 = modifier3;
                    i7 = i7;
                    pointerEventPass2 = null;
                    $composer2.updateRememberedValue(value$iv111);
                    obj11 = value$iv111;
                }
                modifier4 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier3, i7, pointerEventPass2, (Function2) obj11, 2, (Object) null);
                i8 = PointerEventType.Companion.getExit-7fucELk();
                pointerEventPass3 = null;
                it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv112 = (v1, v2) -> {
                        return DesktopCarouselSection$lambda$13$3$0(r0, v1, v2);
                    };
                    modifier4 = modifier4;
                    i8 = i8;
                    pointerEventPass3 = null;
                    $composer2.updateRememberedValue(value$iv112);
                    obj12 = value$iv112;
                } else {
                    obj12 = it$iv5;
                }
                Modifier modifier$iv6 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier4, i8, pointerEventPass3, (Function2) obj12, 2, (Object) null);
                MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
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
                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$DesktopCarouselSection_u24lambda_u2413_u245 = BoxScopeInstance.INSTANCE;
                Modifier modifierM1258bleedHorizontally3ABfNKs2 = HomeLayoutSupportKt.m1258bleedHorizontally3ABfNKs(Modifier.Companion, HomeScreenKt.getRING_BLEED());
                Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dimens.INSTANCE.m1853itemSpacingchRvn1I($composer2, 6));
                float arg0$iv4 = Dp.constructor-impl(4.0f);
                float other$iv4 = HomeScreenKt.getRING_BLEED();
                float f2 = Dp.constructor-impl(arg0$iv4 + other$iv4 + 0.0f);
                float arg0$iv5 = HomeScreenKt.getRING_BLEED();
                float other$iv5 = Dp.constructor-impl(22.0f);
                PaddingValues paddingValues3 = PaddingKt.PaddingValues-a9UjIt4(f2, HomeScreenKt.getHOVER_HEADROOM(), Dp.constructor-impl(arg0$iv5 + other$iv5 + 0.0f), HomeScreenKt.getHOVER_HEADROOM());
                modifier5 = modifierM1258bleedHorizontally3ABfNKs2;
                lazyListState = listState;
                paddingValues = paddingValues3;
                z8 = false;
                horizontal = horizontal3;
                vertical = null;
                flingBehavior = null;
                z9 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                if (($dirty & 112) != 32) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (($dirty & 3670016) == 1048576) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z19 = z10 | z11;
                if (($dirty & 57344) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                invalid$iv7 = z19 | z12;
                Object it$iv111 = $composer2.rememberedValue();
                if (invalid$iv7) {
                    Object value$iv113 = (v3) -> {
                        return DesktopCarouselSection$lambda$13$4$0$0(r0, r1, r2, v3);
                    };
                    modifier5 = modifier5;
                    lazyListState = lazyListState;
                    paddingValues = paddingValues;
                    z8 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z9 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv113);
                    obj13 = value$iv113;
                } else {
                    Object value$iv114 = (v3) -> {
                        return DesktopCarouselSection$lambda$13$4$0$0(r0, r1, r2, v3);
                    };
                    modifier5 = modifier5;
                    lazyListState = lazyListState;
                    paddingValues = paddingValues;
                    z8 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z9 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv114);
                    obj13 = value$iv114;
                }
                LazyDslKt.LazyRow(modifier5, lazyListState, paddingValues, z8, horizontal, vertical, flingBehavior, z9, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj13, $composer2, 0, 0, 1000);
                boxScope = $this$DesktopCarouselSection_u24lambda_u2413_u245;
                centerStart = Alignment.Companion.getCenterStart();
                keyboardArrowLeft = KeyboardArrowLeftKt.getKeyboardArrowLeft(Icons.AutoMirrored.Rounded.INSTANCE);
                strStringResource = StringResourcesKt.stringResource(String0_commonMainKt.getAction_previous(Res.string.INSTANCE), $composer2, 0);
                if (isSectionHovered) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                if (($dirty & 57344) == 16384) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                invalid$iv8 = z14 | $composer2.changed(scrollByPage);
                Object it$iv112 = $composer2.rememberedValue();
                if (invalid$iv8) {
                    Object value$iv115 = () -> {
                        return DesktopCarouselSection$lambda$13$4$1$0(r0, r1);
                    };
                    boxScope = boxScope;
                    centerStart = centerStart;
                    keyboardArrowLeft = keyboardArrowLeft;
                    strStringResource = strStringResource;
                    z13 = z13;
                    $composer2.updateRememberedValue(value$iv115);
                    obj14 = value$iv115;
                } else {
                    Object value$iv116 = () -> {
                        return DesktopCarouselSection$lambda$13$4$1$0(r0, r1);
                    };
                    boxScope = boxScope;
                    centerStart = centerStart;
                    keyboardArrowLeft = keyboardArrowLeft;
                    strStringResource = strStringResource;
                    z13 = z13;
                    $composer2.updateRememberedValue(value$iv116);
                    obj14 = value$iv116;
                }
                CarouselArrow(boxScope, centerStart, keyboardArrowLeft, strStringResource, z13, (Function0) obj14, $composer2, 54);
                boxScope2 = $this$DesktopCarouselSection_u24lambda_u2413_u245;
                centerEnd = Alignment.Companion.getCenterEnd();
                keyboardArrowRight = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Rounded.INSTANCE);
                strStringResource2 = StringResourcesKt.stringResource(String0_commonMainKt.getAction_next(Res.string.INSTANCE), $composer2, 0);
                if (isSectionHovered) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                if (($dirty & 57344) == 16384) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                invalid$iv9 = z16 | $composer2.changed(scrollByPage);
                Object it$iv113 = $composer2.rememberedValue();
                if (invalid$iv9) {
                    Object value$iv117 = () -> {
                        return DesktopCarouselSection$lambda$13$4$2$0(r0, r1);
                    };
                    boxScope2 = boxScope2;
                    centerEnd = centerEnd;
                    keyboardArrowRight = keyboardArrowRight;
                    strStringResource2 = strStringResource2;
                    z15 = z15;
                    $composer2.updateRememberedValue(value$iv117);
                    obj15 = value$iv117;
                } else {
                    Object value$iv118 = () -> {
                        return DesktopCarouselSection$lambda$13$4$2$0(r0, r1);
                    };
                    boxScope2 = boxScope2;
                    centerEnd = centerEnd;
                    keyboardArrowRight = keyboardArrowRight;
                    strStringResource2 = strStringResource2;
                    z15 = z15;
                    $composer2.updateRememberedValue(value$iv118);
                    obj15 = value$iv118;
                }
                CarouselArrow(boxScope2, centerEnd, keyboardArrowRight, strStringResource2, z15, (Function0) obj15, $composer2, 54);
                $composer2.endNode();
                Modifier modifier10 = Modifier.Companion;
                float arg0$iv6 = HomeScreenKt.getSECTION_GAP();
                float other$iv6 = HomeScreenKt.getHOVER_HEADROOM();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(modifier10, Dp.constructor-impl((arg0$iv6 - other$iv6) + 0.0f)), $composer2, 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier11 = modifier;
                Function0<Unit> function6 = function0;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return DesktopCarouselSection$lambda$14(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if ((i & 8) != 0) {
            if (($changed & 3072) == 0) {
                i4 = $dirty;
                if ($composer2.changedInstance(function0)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
            }
            if (($changed & 24576) == 0) {
                int i18 = $dirty;
                if ($composer2.changed(focus)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                $dirty = i18 | i11;
            }
            if (($changed & 196608) == 0) {
                int i19 = $dirty;
                if ($composer2.changedInstance(function1)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                $dirty = i19 | i10;
            }
            if (($changed & 1572864) == 0) {
                int i110 = $dirty;
                if ($composer2.changedInstance(function4)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                $dirty = i110 | i9;
            }
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    function0 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1087660973, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.DesktopCarouselSection (HomeCarouselSection.kt:67)");
                }
                if (list.isEmpty()) {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier12 = modifier;
                        Function0<Unit> function7 = function0;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v9, v10) -> {
                            return DesktopCarouselSection$lambda$0(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                        return;
                    }
                    return;
                }
                listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                it$iv$iv = $composer2.rememberedValue();
                if (it$iv$iv == Composer.Companion.getEmpty()) {
                    Object value$iv$iv3 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                    $composer2.updateRememberedValue(value$iv$iv3);
                    obj = value$iv$iv3;
                } else {
                    obj = it$iv$iv;
                }
                scope = (CoroutineScope) obj;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv119 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv119);
                    obj2 = value$iv119;
                } else {
                    obj2 = it$iv;
                }
                state = (MutableState) obj2;
                if (((Boolean) state.getValue()).booleanValue()) {
                    $composer2.startReplaceGroup(1565157831);
                    this_$iv = KeyboardModeKt.getLocalKeyboardMode();
                    if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    $composer2.endReplaceGroup();
                    z2 = z17;
                } else {
                    $composer2.startReplaceGroup(1275253742);
                    $composer2.endReplaceGroup();
                    z2 = false;
                }
                isSectionHovered = z2;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv120 = SnapshotStateKt.derivedStateOf(() -> {
                        return DesktopCarouselSection$lambda$4$0(r0);
                    });
                    $composer2.updateRememberedValue(value$iv120);
                    obj3 = value$iv120;
                } else {
                    obj3 = it$iv2;
                }
                State canScrollLeft$delegate3 = (State) obj3;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv121 = SnapshotStateKt.derivedStateOf(() -> {
                        return DesktopCarouselSection$lambda$6$0(r0, r1);
                    });
                    $composer2.updateRememberedValue(value$iv121);
                    obj4 = value$iv121;
                } else {
                    obj4 = it$iv3;
                }
                State canScrollRight$delegate3 = (State) obj4;
                boolean zChangedInstance3 = $composer2.changedInstance(scope) | $composer2.changed(listState);
                if (($dirty & 112) != 32) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv = zChangedInstance3 | z3;
                Object it$iv114 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv122 = (v3) -> {
                        return DesktopCarouselSection$lambda$8$0(r0, r1, r2, v3);
                    };
                    $composer2.updateRememberedValue(value$iv122);
                    obj5 = value$iv122;
                } else {
                    Object value$iv123 = (v3) -> {
                        return DesktopCarouselSection$lambda$8$0(r0, r1, r2, v3);
                    };
                    $composer2.updateRememberedValue(value$iv123);
                    obj5 = value$iv123;
                }
                scrollByPage = (Function1) obj5;
                indexState = SnapshotStateKt.rememberUpdatedState(Integer.valueOf(focus.getFocusedIndex()), $composer2, 0);
                itemsState = SnapshotStateKt.rememberUpdatedState(list, $composer2, 14 & ($dirty >> 3));
                clickState = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 15));
                boolean zChanged3 = $composer2.changed(indexState) | $composer2.changed(itemsState);
                if (($dirty & 57344) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv2 = zChanged3 | z4 | $composer2.changedInstance(scope) | $composer2.changed(listState);
                Object it$iv115 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv29 = (v5) -> {
                        return DesktopCarouselSection$lambda$9$0(r0, r1, r2, r3, r4, v5);
                    };
                    $composer2.updateRememberedValue(value$iv29);
                    obj6 = value$iv29;
                } else {
                    Object value$iv210 = (v5) -> {
                        return DesktopCarouselSection$lambda$9$0(r0, r1, r2, r3, r4, v5);
                    };
                    $composer2.updateRememberedValue(value$iv210);
                    obj6 = value$iv210;
                }
                move = (Function1) obj6;
                invalid$iv3 = $composer2.changed(itemsState) | $composer2.changed(indexState) | $composer2.changed(clickState);
                Object it$iv116 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv211 = () -> {
                        return DesktopCarouselSection$lambda$10$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv211);
                    obj7 = value$iv211;
                } else {
                    Object value$iv212 = () -> {
                        return DesktopCarouselSection$lambda$10$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv212);
                    obj7 = value$iv212;
                }
                enter = (Function0) obj7;
                boolValueOf = Boolean.valueOf(focus.getActive());
                if (($dirty & 57344) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv4 = z5 | $composer2.changed(move) | $composer2.changed(enter) | $composer2.changed(indexState);
                Object it$iv117 = $composer2.rememberedValue();
                if (invalid$iv4) {
                    Object value$iv213 = (Function2) new HomeCarouselSectionKt$DesktopCarouselSection$2$1(focus, move, enter, indexState, null);
                    boolValueOf = boolValueOf;
                    $composer2.updateRememberedValue(value$iv213);
                    obj8 = value$iv213;
                } else {
                    Object value$iv214 = (Function2) new HomeCarouselSectionKt$DesktopCarouselSection$2$1(focus, move, enter, indexState, null);
                    boolValueOf = boolValueOf;
                    $composer2.updateRememberedValue(value$iv214);
                    obj8 = value$iv214;
                }
                EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj8, $composer2, 0);
                scrollRequest = focus.getScrollRequest();
                if (($dirty & 57344) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                invalid$iv5 = z6 | $composer2.changed(listState);
                Object it$iv118 = $composer2.rememberedValue();
                if (invalid$iv5) {
                    Object value$iv215 = (Function2) new HomeCarouselSectionKt$DesktopCarouselSection$3$1(focus, listState, null);
                    scrollRequest = scrollRequest;
                    $composer2.updateRememberedValue(value$iv215);
                    obj9 = value$iv215;
                } else {
                    Object value$iv216 = (Function2) new HomeCarouselSectionKt$DesktopCarouselSection$3$1(focus, listState, null);
                    scrollRequest = scrollRequest;
                    $composer2.updateRememberedValue(value$iv216);
                    obj9 = value$iv216;
                }
                EffectsKt.LaunchedEffect(scrollRequest, (Function2) obj9, $composer2, 0);
                Modifier modifier$iv7 = modifier;
                int $changed$iv3 = 14 & ($dirty >> 6);
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, (14 & ($changed$iv3 >> 3)) | (112 & ($changed$iv3 >> 3)));
                int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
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
                Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                Modifier modifier$iv8 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
                Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$DesktopCarouselSection_u24lambda_u2413_u242 = BoxScopeInstance.INSTANCE;
                SectionHeaderKt.SectionHeader(title, function0, null, $composer2, (14 & $dirty) | (112 & ($dirty >> 6)), 4);
                SectionFocusMark(focus.getActive(), $this$DesktopCarouselSection_u24lambda_u2413_u242.align(Modifier.Companion, Alignment.Companion.getCenterStart()), $composer2, 0, 0);
                $composer2.endNode();
                modifier2 = Modifier.Companion;
                i6 = PointerEventType.Companion.getEnter-7fucELk();
                pointerEventPass = null;
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv217 = (v1, v2) -> {
                        return DesktopCarouselSection$lambda$13$1$0(r0, v1, v2);
                    };
                    modifier2 = modifier2;
                    i6 = i6;
                    pointerEventPass = null;
                    $composer2.updateRememberedValue(value$iv217);
                    obj10 = value$iv217;
                } else {
                    obj10 = it$iv4;
                }
                modifier3 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier2, i6, pointerEventPass, (Function2) obj10, 2, (Object) null);
                i7 = PointerEventType.Companion.getMove-7fucELk();
                pointerEventPass2 = null;
                if (($dirty & 57344) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                invalid$iv6 = z7;
                Object it$iv119 = $composer2.rememberedValue();
                if (invalid$iv6) {
                    Object value$iv1110 = (v1, v2) -> {
                        return DesktopCarouselSection$lambda$13$2$0(r0, v1, v2);
                    };
                    modifier3 = modifier3;
                    i7 = i7;
                    pointerEventPass2 = null;
                    $composer2.updateRememberedValue(value$iv1110);
                    obj11 = value$iv1110;
                } else {
                    Object value$iv1111 = (v1, v2) -> {
                        return DesktopCarouselSection$lambda$13$2$0(r0, v1, v2);
                    };
                    modifier3 = modifier3;
                    i7 = i7;
                    pointerEventPass2 = null;
                    $composer2.updateRememberedValue(value$iv1111);
                    obj11 = value$iv1111;
                }
                modifier4 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier3, i7, pointerEventPass2, (Function2) obj11, 2, (Object) null);
                i8 = PointerEventType.Companion.getExit-7fucELk();
                pointerEventPass3 = null;
                it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv1112 = (v1, v2) -> {
                        return DesktopCarouselSection$lambda$13$3$0(r0, v1, v2);
                    };
                    modifier4 = modifier4;
                    i8 = i8;
                    pointerEventPass3 = null;
                    $composer2.updateRememberedValue(value$iv1112);
                    obj12 = value$iv1112;
                } else {
                    obj12 = it$iv5;
                }
                Modifier modifier$iv9 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier4, i8, pointerEventPass3, (Function2) obj12, 2, (Object) null);
                MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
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
                Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$DesktopCarouselSection_u24lambda_u2413_u246 = BoxScopeInstance.INSTANCE;
                Modifier modifierM1258bleedHorizontally3ABfNKs3 = HomeLayoutSupportKt.m1258bleedHorizontally3ABfNKs(Modifier.Companion, HomeScreenKt.getRING_BLEED());
                Arrangement.Horizontal horizontal4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dimens.INSTANCE.m1853itemSpacingchRvn1I($composer2, 6));
                float arg0$iv7 = Dp.constructor-impl(4.0f);
                float other$iv7 = HomeScreenKt.getRING_BLEED();
                float f3 = Dp.constructor-impl(arg0$iv7 + other$iv7 + 0.0f);
                float arg0$iv8 = HomeScreenKt.getRING_BLEED();
                float other$iv8 = Dp.constructor-impl(22.0f);
                PaddingValues paddingValues4 = PaddingKt.PaddingValues-a9UjIt4(f3, HomeScreenKt.getHOVER_HEADROOM(), Dp.constructor-impl(arg0$iv8 + other$iv8 + 0.0f), HomeScreenKt.getHOVER_HEADROOM());
                modifier5 = modifierM1258bleedHorizontally3ABfNKs3;
                lazyListState = listState;
                paddingValues = paddingValues4;
                z8 = false;
                horizontal = horizontal4;
                vertical = null;
                flingBehavior = null;
                z9 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                if (($dirty & 112) != 32) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (($dirty & 3670016) == 1048576) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z110 = z10 | z11;
                if (($dirty & 57344) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                invalid$iv7 = z110 | z12;
                Object it$iv1110 = $composer2.rememberedValue();
                if (invalid$iv7) {
                    Object value$iv1113 = (v3) -> {
                        return DesktopCarouselSection$lambda$13$4$0$0(r0, r1, r2, v3);
                    };
                    modifier5 = modifier5;
                    lazyListState = lazyListState;
                    paddingValues = paddingValues;
                    z8 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z9 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv1113);
                    obj13 = value$iv1113;
                } else {
                    Object value$iv1114 = (v3) -> {
                        return DesktopCarouselSection$lambda$13$4$0$0(r0, r1, r2, v3);
                    };
                    modifier5 = modifier5;
                    lazyListState = lazyListState;
                    paddingValues = paddingValues;
                    z8 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z9 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv1114);
                    obj13 = value$iv1114;
                }
                LazyDslKt.LazyRow(modifier5, lazyListState, paddingValues, z8, horizontal, vertical, flingBehavior, z9, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj13, $composer2, 0, 0, 1000);
                boxScope = $this$DesktopCarouselSection_u24lambda_u2413_u246;
                centerStart = Alignment.Companion.getCenterStart();
                keyboardArrowLeft = KeyboardArrowLeftKt.getKeyboardArrowLeft(Icons.AutoMirrored.Rounded.INSTANCE);
                strStringResource = StringResourcesKt.stringResource(String0_commonMainKt.getAction_previous(Res.string.INSTANCE), $composer2, 0);
                if (isSectionHovered) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                if (($dirty & 57344) == 16384) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                invalid$iv8 = z14 | $composer2.changed(scrollByPage);
                Object it$iv1111 = $composer2.rememberedValue();
                if (invalid$iv8) {
                    Object value$iv1115 = () -> {
                        return DesktopCarouselSection$lambda$13$4$1$0(r0, r1);
                    };
                    boxScope = boxScope;
                    centerStart = centerStart;
                    keyboardArrowLeft = keyboardArrowLeft;
                    strStringResource = strStringResource;
                    z13 = z13;
                    $composer2.updateRememberedValue(value$iv1115);
                    obj14 = value$iv1115;
                } else {
                    Object value$iv1116 = () -> {
                        return DesktopCarouselSection$lambda$13$4$1$0(r0, r1);
                    };
                    boxScope = boxScope;
                    centerStart = centerStart;
                    keyboardArrowLeft = keyboardArrowLeft;
                    strStringResource = strStringResource;
                    z13 = z13;
                    $composer2.updateRememberedValue(value$iv1116);
                    obj14 = value$iv1116;
                }
                CarouselArrow(boxScope, centerStart, keyboardArrowLeft, strStringResource, z13, (Function0) obj14, $composer2, 54);
                boxScope2 = $this$DesktopCarouselSection_u24lambda_u2413_u246;
                centerEnd = Alignment.Companion.getCenterEnd();
                keyboardArrowRight = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Rounded.INSTANCE);
                strStringResource2 = StringResourcesKt.stringResource(String0_commonMainKt.getAction_next(Res.string.INSTANCE), $composer2, 0);
                if (isSectionHovered) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                if (($dirty & 57344) == 16384) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                invalid$iv9 = z16 | $composer2.changed(scrollByPage);
                Object it$iv1112 = $composer2.rememberedValue();
                if (invalid$iv9) {
                    Object value$iv1117 = () -> {
                        return DesktopCarouselSection$lambda$13$4$2$0(r0, r1);
                    };
                    boxScope2 = boxScope2;
                    centerEnd = centerEnd;
                    keyboardArrowRight = keyboardArrowRight;
                    strStringResource2 = strStringResource2;
                    z15 = z15;
                    $composer2.updateRememberedValue(value$iv1117);
                    obj15 = value$iv1117;
                } else {
                    Object value$iv1118 = () -> {
                        return DesktopCarouselSection$lambda$13$4$2$0(r0, r1);
                    };
                    boxScope2 = boxScope2;
                    centerEnd = centerEnd;
                    keyboardArrowRight = keyboardArrowRight;
                    strStringResource2 = strStringResource2;
                    z15 = z15;
                    $composer2.updateRememberedValue(value$iv1118);
                    obj15 = value$iv1118;
                }
                CarouselArrow(boxScope2, centerEnd, keyboardArrowRight, strStringResource2, z15, (Function0) obj15, $composer2, 54);
                $composer2.endNode();
                Modifier modifier13 = Modifier.Companion;
                float arg0$iv9 = HomeScreenKt.getSECTION_GAP();
                float other$iv9 = HomeScreenKt.getHOVER_HEADROOM();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(modifier13, Dp.constructor-impl((arg0$iv9 - other$iv9) + 0.0f)), $composer2, 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier14 = modifier;
                Function0<Unit> function8 = function0;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return DesktopCarouselSection$lambda$14(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i4 = $dirty;
        i5 = 3072;
        $dirty = i4 | i5;
        if (($changed & 24576) == 0) {
            int i111 = $dirty;
            if ($composer2.changed(focus)) {
                i11 = 16384;
            } else {
                i11 = 8192;
            }
            $dirty = i111 | i11;
        }
        if (($changed & 196608) == 0) {
            int i112 = $dirty;
            if ($composer2.changedInstance(function1)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            $dirty = i112 | i10;
        }
        if (($changed & 1572864) == 0) {
            int i113 = $dirty;
            if ($composer2.changedInstance(function4)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            $dirty = i113 | i9;
        }
        if (($dirty & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 8) != 0) {
                function0 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1087660973, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.DesktopCarouselSection (HomeCarouselSection.kt:67)");
            }
            if (list.isEmpty()) {
                scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    Modifier modifier15 = modifier;
                    Function0<Unit> function9 = function0;
                    scopeUpdateScopeEndRestartGroup2.updateScope((v9, v10) -> {
                        return DesktopCarouselSection$lambda$0(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                    return;
                }
                return;
            }
            listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
            it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv4 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv4);
                obj = value$iv$iv4;
            } else {
                obj = it$iv$iv;
            }
            scope = (CoroutineScope) obj;
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv1119 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv1119);
                obj2 = value$iv1119;
            } else {
                obj2 = it$iv;
            }
            state = (MutableState) obj2;
            if (((Boolean) state.getValue()).booleanValue()) {
                $composer2.startReplaceGroup(1565157831);
                this_$iv = KeyboardModeKt.getLocalKeyboardMode();
                if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                $composer2.endReplaceGroup();
                z2 = z17;
            } else {
                $composer2.startReplaceGroup(1275253742);
                $composer2.endReplaceGroup();
                z2 = false;
            }
            isSectionHovered = z2;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv124 = SnapshotStateKt.derivedStateOf(() -> {
                    return DesktopCarouselSection$lambda$4$0(r0);
                });
                $composer2.updateRememberedValue(value$iv124);
                obj3 = value$iv124;
            } else {
                obj3 = it$iv2;
            }
            State canScrollLeft$delegate4 = (State) obj3;
            it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv125 = SnapshotStateKt.derivedStateOf(() -> {
                    return DesktopCarouselSection$lambda$6$0(r0, r1);
                });
                $composer2.updateRememberedValue(value$iv125);
                obj4 = value$iv125;
            } else {
                obj4 = it$iv3;
            }
            State canScrollRight$delegate4 = (State) obj4;
            boolean zChangedInstance4 = $composer2.changedInstance(scope) | $composer2.changed(listState);
            if (($dirty & 112) != 32) {
                z3 = true;
            } else {
                z3 = true;
            }
            invalid$iv = zChangedInstance4 | z3;
            Object it$iv1113 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv126 = (v3) -> {
                    return DesktopCarouselSection$lambda$8$0(r0, r1, r2, v3);
                };
                $composer2.updateRememberedValue(value$iv126);
                obj5 = value$iv126;
            } else {
                Object value$iv127 = (v3) -> {
                    return DesktopCarouselSection$lambda$8$0(r0, r1, r2, v3);
                };
                $composer2.updateRememberedValue(value$iv127);
                obj5 = value$iv127;
            }
            scrollByPage = (Function1) obj5;
            indexState = SnapshotStateKt.rememberUpdatedState(Integer.valueOf(focus.getFocusedIndex()), $composer2, 0);
            itemsState = SnapshotStateKt.rememberUpdatedState(list, $composer2, 14 & ($dirty >> 3));
            clickState = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 15));
            boolean zChanged4 = $composer2.changed(indexState) | $composer2.changed(itemsState);
            if (($dirty & 57344) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            invalid$iv2 = zChanged4 | z4 | $composer2.changedInstance(scope) | $composer2.changed(listState);
            Object it$iv1114 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv218 = (v5) -> {
                    return DesktopCarouselSection$lambda$9$0(r0, r1, r2, r3, r4, v5);
                };
                $composer2.updateRememberedValue(value$iv218);
                obj6 = value$iv218;
            } else {
                Object value$iv219 = (v5) -> {
                    return DesktopCarouselSection$lambda$9$0(r0, r1, r2, r3, r4, v5);
                };
                $composer2.updateRememberedValue(value$iv219);
                obj6 = value$iv219;
            }
            move = (Function1) obj6;
            invalid$iv3 = $composer2.changed(itemsState) | $composer2.changed(indexState) | $composer2.changed(clickState);
            Object it$iv1115 = $composer2.rememberedValue();
            if (invalid$iv3) {
                Object value$iv2110 = () -> {
                    return DesktopCarouselSection$lambda$10$0(r0, r1, r2);
                };
                $composer2.updateRememberedValue(value$iv2110);
                obj7 = value$iv2110;
            } else {
                Object value$iv2111 = () -> {
                    return DesktopCarouselSection$lambda$10$0(r0, r1, r2);
                };
                $composer2.updateRememberedValue(value$iv2111);
                obj7 = value$iv2111;
            }
            enter = (Function0) obj7;
            boolValueOf = Boolean.valueOf(focus.getActive());
            if (($dirty & 57344) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            invalid$iv4 = z5 | $composer2.changed(move) | $composer2.changed(enter) | $composer2.changed(indexState);
            Object it$iv1116 = $composer2.rememberedValue();
            if (invalid$iv4) {
                Object value$iv2112 = (Function2) new HomeCarouselSectionKt$DesktopCarouselSection$2$1(focus, move, enter, indexState, null);
                boolValueOf = boolValueOf;
                $composer2.updateRememberedValue(value$iv2112);
                obj8 = value$iv2112;
            } else {
                Object value$iv2113 = (Function2) new HomeCarouselSectionKt$DesktopCarouselSection$2$1(focus, move, enter, indexState, null);
                boolValueOf = boolValueOf;
                $composer2.updateRememberedValue(value$iv2113);
                obj8 = value$iv2113;
            }
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj8, $composer2, 0);
            scrollRequest = focus.getScrollRequest();
            if (($dirty & 57344) == 16384) {
                z6 = true;
            } else {
                z6 = false;
            }
            invalid$iv5 = z6 | $composer2.changed(listState);
            Object it$iv1117 = $composer2.rememberedValue();
            if (invalid$iv5) {
                Object value$iv2114 = (Function2) new HomeCarouselSectionKt$DesktopCarouselSection$3$1(focus, listState, null);
                scrollRequest = scrollRequest;
                $composer2.updateRememberedValue(value$iv2114);
                obj9 = value$iv2114;
            } else {
                Object value$iv2115 = (Function2) new HomeCarouselSectionKt$DesktopCarouselSection$3$1(focus, listState, null);
                scrollRequest = scrollRequest;
                $composer2.updateRememberedValue(value$iv2115);
                obj9 = value$iv2115;
            }
            EffectsKt.LaunchedEffect(scrollRequest, (Function2) obj9, $composer2, 0);
            Modifier modifier$iv10 = modifier;
            int $changed$iv4 = 14 & ($dirty >> 6);
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, (14 & ($changed$iv4 >> 3)) | (112 & ($changed$iv4 >> 3)));
            int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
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
            Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            Modifier modifier$iv11 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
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
            Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
            BoxScope $this$DesktopCarouselSection_u24lambda_u2413_u243 = BoxScopeInstance.INSTANCE;
            SectionHeaderKt.SectionHeader(title, function0, null, $composer2, (14 & $dirty) | (112 & ($dirty >> 6)), 4);
            SectionFocusMark(focus.getActive(), $this$DesktopCarouselSection_u24lambda_u2413_u243.align(Modifier.Companion, Alignment.Companion.getCenterStart()), $composer2, 0, 0);
            $composer2.endNode();
            modifier2 = Modifier.Companion;
            i6 = PointerEventType.Companion.getEnter-7fucELk();
            pointerEventPass = null;
            it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv2116 = (v1, v2) -> {
                    return DesktopCarouselSection$lambda$13$1$0(r0, v1, v2);
                };
                modifier2 = modifier2;
                i6 = i6;
                pointerEventPass = null;
                $composer2.updateRememberedValue(value$iv2116);
                obj10 = value$iv2116;
            } else {
                obj10 = it$iv4;
            }
            modifier3 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier2, i6, pointerEventPass, (Function2) obj10, 2, (Object) null);
            i7 = PointerEventType.Companion.getMove-7fucELk();
            pointerEventPass2 = null;
            if (($dirty & 57344) == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            invalid$iv6 = z7;
            Object it$iv1118 = $composer2.rememberedValue();
            if (invalid$iv6) {
                Object value$iv11110 = (v1, v2) -> {
                    return DesktopCarouselSection$lambda$13$2$0(r0, v1, v2);
                };
                modifier3 = modifier3;
                i7 = i7;
                pointerEventPass2 = null;
                $composer2.updateRememberedValue(value$iv11110);
                obj11 = value$iv11110;
            } else {
                Object value$iv11111 = (v1, v2) -> {
                    return DesktopCarouselSection$lambda$13$2$0(r0, v1, v2);
                };
                modifier3 = modifier3;
                i7 = i7;
                pointerEventPass2 = null;
                $composer2.updateRememberedValue(value$iv11111);
                obj11 = value$iv11111;
            }
            modifier4 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier3, i7, pointerEventPass2, (Function2) obj11, 2, (Object) null);
            i8 = PointerEventType.Companion.getExit-7fucELk();
            pointerEventPass3 = null;
            it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv11112 = (v1, v2) -> {
                    return DesktopCarouselSection$lambda$13$3$0(r0, v1, v2);
                };
                modifier4 = modifier4;
                i8 = i8;
                pointerEventPass3 = null;
                $composer2.updateRememberedValue(value$iv11112);
                obj12 = value$iv11112;
            } else {
                obj12 = it$iv5;
            }
            Modifier modifier$iv12 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default(modifier4, i8, pointerEventPass3, (Function2) obj12, 2, (Object) null);
            MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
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
            Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
            BoxScope $this$DesktopCarouselSection_u24lambda_u2413_u247 = BoxScopeInstance.INSTANCE;
            Modifier modifierM1258bleedHorizontally3ABfNKs4 = HomeLayoutSupportKt.m1258bleedHorizontally3ABfNKs(Modifier.Companion, HomeScreenKt.getRING_BLEED());
            Arrangement.Horizontal horizontal5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dimens.INSTANCE.m1853itemSpacingchRvn1I($composer2, 6));
            float arg0$iv10 = Dp.constructor-impl(4.0f);
            float other$iv10 = HomeScreenKt.getRING_BLEED();
            float f4 = Dp.constructor-impl(arg0$iv10 + other$iv10 + 0.0f);
            float arg0$iv11 = HomeScreenKt.getRING_BLEED();
            float other$iv11 = Dp.constructor-impl(22.0f);
            PaddingValues paddingValues5 = PaddingKt.PaddingValues-a9UjIt4(f4, HomeScreenKt.getHOVER_HEADROOM(), Dp.constructor-impl(arg0$iv11 + other$iv11 + 0.0f), HomeScreenKt.getHOVER_HEADROOM());
            modifier5 = modifierM1258bleedHorizontally3ABfNKs4;
            lazyListState = listState;
            paddingValues = paddingValues5;
            z8 = false;
            horizontal = horizontal5;
            vertical = null;
            flingBehavior = null;
            z9 = false;
            overscrollEffect = null;
            lazyLayoutCacheWindow = null;
            if (($dirty & 112) != 32) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (($dirty & 3670016) == 1048576) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z111 = z10 | z11;
            if (($dirty & 57344) == 16384) {
                z12 = true;
            } else {
                z12 = false;
            }
            invalid$iv7 = z111 | z12;
            Object it$iv1119 = $composer2.rememberedValue();
            if (invalid$iv7) {
                Object value$iv11113 = (v3) -> {
                    return DesktopCarouselSection$lambda$13$4$0$0(r0, r1, r2, v3);
                };
                modifier5 = modifier5;
                lazyListState = lazyListState;
                paddingValues = paddingValues;
                z8 = false;
                horizontal = horizontal;
                vertical = null;
                flingBehavior = null;
                z9 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv11113);
                obj13 = value$iv11113;
            } else {
                Object value$iv11114 = (v3) -> {
                    return DesktopCarouselSection$lambda$13$4$0$0(r0, r1, r2, v3);
                };
                modifier5 = modifier5;
                lazyListState = lazyListState;
                paddingValues = paddingValues;
                z8 = false;
                horizontal = horizontal;
                vertical = null;
                flingBehavior = null;
                z9 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv11114);
                obj13 = value$iv11114;
            }
            LazyDslKt.LazyRow(modifier5, lazyListState, paddingValues, z8, horizontal, vertical, flingBehavior, z9, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj13, $composer2, 0, 0, 1000);
            boxScope = $this$DesktopCarouselSection_u24lambda_u2413_u247;
            centerStart = Alignment.Companion.getCenterStart();
            keyboardArrowLeft = KeyboardArrowLeftKt.getKeyboardArrowLeft(Icons.AutoMirrored.Rounded.INSTANCE);
            strStringResource = StringResourcesKt.stringResource(String0_commonMainKt.getAction_previous(Res.string.INSTANCE), $composer2, 0);
            if (isSectionHovered) {
                z13 = false;
            } else {
                z13 = false;
            }
            if (($dirty & 57344) == 16384) {
                z14 = true;
            } else {
                z14 = false;
            }
            invalid$iv8 = z14 | $composer2.changed(scrollByPage);
            Object it$iv11110 = $composer2.rememberedValue();
            if (invalid$iv8) {
                Object value$iv11115 = () -> {
                    return DesktopCarouselSection$lambda$13$4$1$0(r0, r1);
                };
                boxScope = boxScope;
                centerStart = centerStart;
                keyboardArrowLeft = keyboardArrowLeft;
                strStringResource = strStringResource;
                z13 = z13;
                $composer2.updateRememberedValue(value$iv11115);
                obj14 = value$iv11115;
            } else {
                Object value$iv11116 = () -> {
                    return DesktopCarouselSection$lambda$13$4$1$0(r0, r1);
                };
                boxScope = boxScope;
                centerStart = centerStart;
                keyboardArrowLeft = keyboardArrowLeft;
                strStringResource = strStringResource;
                z13 = z13;
                $composer2.updateRememberedValue(value$iv11116);
                obj14 = value$iv11116;
            }
            CarouselArrow(boxScope, centerStart, keyboardArrowLeft, strStringResource, z13, (Function0) obj14, $composer2, 54);
            boxScope2 = $this$DesktopCarouselSection_u24lambda_u2413_u247;
            centerEnd = Alignment.Companion.getCenterEnd();
            keyboardArrowRight = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Rounded.INSTANCE);
            strStringResource2 = StringResourcesKt.stringResource(String0_commonMainKt.getAction_next(Res.string.INSTANCE), $composer2, 0);
            if (isSectionHovered) {
                z15 = false;
            } else {
                z15 = false;
            }
            if (($dirty & 57344) == 16384) {
                z16 = true;
            } else {
                z16 = false;
            }
            invalid$iv9 = z16 | $composer2.changed(scrollByPage);
            Object it$iv11111 = $composer2.rememberedValue();
            if (invalid$iv9) {
                Object value$iv11117 = () -> {
                    return DesktopCarouselSection$lambda$13$4$2$0(r0, r1);
                };
                boxScope2 = boxScope2;
                centerEnd = centerEnd;
                keyboardArrowRight = keyboardArrowRight;
                strStringResource2 = strStringResource2;
                z15 = z15;
                $composer2.updateRememberedValue(value$iv11117);
                obj15 = value$iv11117;
            } else {
                Object value$iv11118 = () -> {
                    return DesktopCarouselSection$lambda$13$4$2$0(r0, r1);
                };
                boxScope2 = boxScope2;
                centerEnd = centerEnd;
                keyboardArrowRight = keyboardArrowRight;
                strStringResource2 = strStringResource2;
                z15 = z15;
                $composer2.updateRememberedValue(value$iv11118);
                obj15 = value$iv11118;
            }
            CarouselArrow(boxScope2, centerEnd, keyboardArrowRight, strStringResource2, z15, (Function0) obj15, $composer2, 54);
            $composer2.endNode();
            Modifier modifier16 = Modifier.Companion;
            float arg0$iv12 = HomeScreenKt.getSECTION_GAP();
            float other$iv12 = HomeScreenKt.getHOVER_HEADROOM();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(modifier16, Dp.constructor-impl((arg0$iv12 - other$iv12) + 0.0f)), $composer2, 0);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier17 = modifier;
            Function0<Unit> function10 = function0;
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return DesktopCarouselSection$lambda$14(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    private static final Unit SectionFocusMark$lambda$1$0(State $alpha$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number) $alpha$delegate.getValue()).floatValue());
        return Unit.INSTANCE;
    }
}
