/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.OffsetKt
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListItemInfo
 *  androidx.compose.foundation.lazy.LazyListScope
 *  androidx.compose.foundation.lazy.LazyListState
 *  androidx.compose.foundation.lazy.LazyListStateKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$AutoMirrored$Rounded
 *  androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeftKt
 *  androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRightKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.ProvidedValue
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.focus.FocusProperties
 *  androidx.compose.ui.focus.FocusPropertiesKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.input.pointer.AwaitPointerEventScope
 *  androidx.compose.ui.input.pointer.PointerEvent
 *  androidx.compose.ui.input.pointer.PointerEventType
 *  androidx.compose.ui.input.pointer.SuspendingPointerInputFilter_skikoKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.EmptyCoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter_skikoKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.components.CardFocusKt;
import com.darkdeveloper.kawaiianimes.ui.components.SectionHeaderKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeCarouselSectionKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeLayoutSupportKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeScreenKt;
import com.darkdeveloper.kawaiianimes.ui.home.KeyboardModeKt;
import com.darkdeveloper.kawaiianimes.ui.home.SectionFocus;
import com.darkdeveloper.kawaiianimes.ui.home.SectionKeys;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import java.lang.invoke.LambdaMetafactory;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u00b0\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u000e2;\u0010\u000f\u001a7\u0012\u0013\u0012\u0011H\u0002\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0014\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00010\u0010\u00a2\u0006\u0002\b\u0016H\u0001b\u0002\b\u0016b\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u00a2\u0006\u0002\u0010\u0017\u001a1\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00142\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0001b\u0002\b\u0016b\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u00a2\u0006\u0002\u0010\u001d\u001aQ\u0010!\u001a\u00020\u0001*\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00142\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0001b\u0002\b\u0016b\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u00a2\u0006\u0002\u0010)\u001a<\u0010*\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0011\u0010+\u001a\r\u0012\u0004\u0012\u00020\u00010\n\u00a2\u0006\u0002\b\u0016H\u0001b\u0002\b\u0016b\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u00a2\u0006\u0002\u0010,\u00a8\u0006-\u00b2\u0006\n\u0010.\u001a\u00020\u0014X\u008a\u008e\u0002\u00b2\u0006\n\u0010/\u001a\u00020\u0014X\u008a\u0084\u0002\u00b2\u0006\n\u00100\u001a\u00020\u0014X\u008a\u0084\u0002\u00b2\u0006\n\u00101\u001a\u000202X\u008a\u0084\u0002\u00b2\u0006\n\u00103\u001a\u000202X\u008a\u0084\u0002\u00b2\u0006\n\u0010.\u001a\u00020\u0014X\u008a\u008e\u0002\u00b2\u0006\n\u00104\u001a\u000202X\u008a\u0084\u0002"}, d2={"DesktopCarouselSection", "", "T", "title", "", "items", "", "modifier", "Landroidx/compose/ui/Modifier;", "onViewAll", "Lkotlin/Function0;", "focus", "Lcom/darkdeveloper/kawaiianimes/ui/home/SectionFocus;", "onItemClick", "Lkotlin/Function1;", "itemContent", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "item", "", "focused", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lcom/darkdeveloper/kawaiianimes/ui/home/SectionFocus;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "SectionFocusMark", "visible", "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "CarouselArrow", "Landroidx/compose/foundation/layout/BoxScope;", "alignment", "Landroidx/compose/ui/Alignment;", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "description", "onClick", "(Landroidx/compose/foundation/layout/BoxScope;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DesktopHoverCard", "content", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "pointerInside", "canScrollLeft", "canScrollRight", "alpha", "", "progress", "hoverScale"})
@SourceDebugExtension(value={"SMAP\nHomeCarouselSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeCarouselSection.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeCarouselSectionKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 14 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,251:1\n869#2:252\n866#2,6:253\n1047#3,3:259\n1050#3,3:263\n1047#3,6:266\n1047#3,6:273\n1047#3,6:279\n1047#3,6:285\n1047#3,6:291\n1047#3,6:297\n1047#3,6:303\n1047#3,6:309\n1047#3,6:384\n1047#3,6:390\n1047#3,6:396\n1047#3,6:436\n1047#3,6:442\n1047#3,6:448\n1047#3,6:465\n1047#3,6:473\n1047#3,6:479\n1047#3,6:521\n1047#3,6:528\n1047#3,6:534\n1047#3,6:540\n867#4:262\n75#5:272\n75#5:527\n87#6:315\n84#6,9:316\n94#6:462\n87#6:546\n84#6,9:547\n94#6:581\n81#7,6:325\n88#7,6:340\n81#7,6:358\n88#7,6:373\n96#7:382\n81#7,6:412\n88#7,6:427\n96#7:456\n96#7:461\n81#7,6:494\n88#7,6:509\n96#7:519\n81#7,6:556\n88#7,6:571\n96#7:580\n402#8,9:331\n411#8:346\n402#8,9:364\n411#8,3:379\n402#8,9:418\n411#8:433\n412#8,2:454\n412#8,2:459\n402#8,9:500\n411#8:515\n412#8,2:517\n402#8,9:562\n411#8,3:577\n70#9:347\n66#9,10:348\n77#9:383\n70#9:402\n67#9,9:403\n77#9:457\n70#9:485\n68#9,8:486\n77#9:520\n142#10:434\n142#10:463\n142#10:464\n142#10:471\n142#10:472\n142#10:516\n61#11:435\n64#11:458\n85#12:582\n117#12,2:583\n85#12:585\n85#12:586\n85#12:587\n85#12:588\n85#12:589\n117#12,2:590\n85#12:592\n1#13:593\n205#14,13:594\n*S KotlinDebug\n*F\n+ 1 HomeCarouselSection.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeCarouselSectionKt\n*L\n72#1:252\n72#1:253,6\n72#1:259,3\n72#1:263,3\n73#1:266,6\n76#1:273,6\n79#1:279,6\n86#1:285,6\n100#1:291,6\n108#1:297,6\n109#1:303,6\n110#1:309,6\n122#1:384,6\n123#1:390,6\n124#1:396,6\n131#1:436,6\n142#1:442,6\n151#1:448,6\n185#1:465,6\n210#1:473,6\n217#1:479,6\n231#1:521,6\n241#1:528,6\n245#1:534,6\n246#1:540,6\n72#1:262\n74#1:272\n232#1:527\n114#1:315\n114#1:316,9\n114#1:462\n239#1:546\n239#1:547,9\n239#1:581\n114#1:325,6\n114#1:340,6\n115#1:358,6\n115#1:373,6\n115#1:382\n120#1:412,6\n120#1:427,6\n120#1:456\n114#1:461\n205#1:494,6\n205#1:509,6\n205#1:519\n239#1:556,6\n239#1:571,6\n239#1:580\n114#1:331,9\n114#1:346\n115#1:364,9\n115#1:379,3\n120#1:418,9\n120#1:433\n120#1:454,2\n114#1:459,2\n205#1:500,9\n205#1:515\n205#1:517,2\n239#1:562,9\n239#1:577,3\n115#1:347\n115#1:348,10\n115#1:383\n120#1:402\n120#1:403,9\n120#1:457\n205#1:485\n205#1:486,8\n205#1:520\n130#1:434\n183#1:463\n184#1:464\n208#1:471\n209#1:472\n221#1:516\n130#1:435\n157#1:458\n73#1:582\n73#1:583,2\n76#1:585\n79#1:586\n176#1:587\n199#1:588\n231#1:589\n231#1:590,2\n233#1:592\n132#1:594,13\n*E\n"})
public final class HomeCarouselSectionKt {
    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=1087660973, startOffset=2866, endOffset=7089)
    public static final <T> void DesktopCarouselSection(String title, List<? extends T> items, Modifier modifier, Function0<Unit> onViewAll, SectionFocus focus, Function1<? super T, Unit> onItemClick, Function4<? super T, ? super Boolean, ? super Composer, ? super Integer, Unit> itemContent, Composer $composer, int $changed, int var9_9) {
        block72: {
            block71: {
                block70: {
                    block69: {
                        block68: {
                            block67: {
                                block66: {
                                    block65: {
                                        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
                                        Intrinsics.checkNotNullParameter(items, (String)"items");
                                        Intrinsics.checkNotNullParameter((Object)focus, (String)"focus");
                                        Intrinsics.checkNotNullParameter(onItemClick, (String)"onItemClick");
                                        Intrinsics.checkNotNullParameter(itemContent, (String)"itemContent");
                                        $composer = $composer.startRestartGroup(1087660973);
                                        $dirty = $changed;
                                        if (($changed & 6) == 0) {
                                            $dirty |= $composer.changed((Object)title) != false ? 4 : 2;
                                        }
                                        if (($changed & 48) == 0) {
                                            $dirty |= (($changed & 64) == 0 ? $composer.changed(items) : $composer.changedInstance(items)) != false ? 32 : 16;
                                        }
                                        if ((var9_9 & 4) == 0) break block65;
                                        v0 = $dirty;
                                        v1 = 384;
                                        break block66;
                                    }
                                    if (($changed & 384) != 0) break block67;
                                    v0 = $dirty;
                                    v1 = $composer.changed((Object)modifier) != false ? 256 : 128;
                                }
                                $dirty = v0 | v1;
                            }
                            if ((var9_9 & 8) == 0) break block68;
                            v2 = $dirty;
                            v3 = 3072;
                            break block69;
                        }
                        if (($changed & 3072) != 0) break block70;
                        v2 = $dirty;
                        v3 = $composer.changedInstance(onViewAll) != false ? 2048 : 1024;
                    }
                    $dirty = v2 | v3;
                }
                if (($changed & 24576) == 0) {
                    $dirty |= $composer.changed((Object)focus) != false ? 16384 : 8192;
                }
                if (($changed & 196608) == 0) {
                    $dirty |= $composer.changedInstance(onItemClick) != false ? 131072 : 65536;
                }
                if (($changed & 0x180000) == 0) {
                    $dirty |= $composer.changedInstance(itemContent) != false ? 0x100000 : 524288;
                }
                if (!$composer.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) break block71;
                if ((var9_9 & 4) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if ((var9_9 & 8) != 0) {
                    onViewAll = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)1087660973, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.DesktopCarouselSection (HomeCarouselSection.kt:67)");
                }
                if (items.isEmpty()) {
                    var11_11 = $composer.endRestartGroup();
                    if (var11_11 != null) {
                        var11_11.updateScope((Function2)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, DesktopCarouselSection$lambda$0(java.lang.String java.util.List androidx.compose.ui.Modifier kotlin.jvm.functions.Function0 com.darkdeveloper.kawaiianimes.ui.home.SectionFocus kotlin.jvm.functions.Function1 kotlin.jvm.functions.Function4 int int androidx.compose.runtime.Composer int ), (Landroidx/compose/runtime/Composer;Ljava/lang/Integer;)Lkotlin/Unit;)((String)title, items, (Modifier)modifier, onViewAll, (SectionFocus)focus, onItemClick, itemContent, (int)$changed, (int)var9_9));
                        return;
                    }
                    return;
                }
                listState = LazyListStateKt.rememberLazyListState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
                composer$iv = $composer$iv = $composer;
                $this$cache$iv$iv = $composer$iv;
                it$iv$iv = $this$cache$iv$iv.rememberedValue();
                if (it$iv$iv == Composer.Companion.getEmpty()) {
                    value$iv$iv = EffectsKt.createCompositionCoroutineScope((CoroutineContext)((CoroutineContext)EmptyCoroutineContext.INSTANCE), (Composer)composer$iv);
                    $this$cache$iv$iv.updateRememberedValue((Object)value$iv$iv);
                    v4 = value$iv$iv;
                } else {
                    v4 = it$iv$iv;
                }
                var24_24 = (CoroutineScope)v4;
                it$iv$iv = var24_24;
                scope = var24_24;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv /* !! */  = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
                    v5 = value$iv /* !! */ ;
                } else {
                    v5 = it$iv;
                }
                $composer$iv = (MutableState)v5;
                pointerInside$delegate = $composer$iv;
                var79_43 = $composer$iv;
                var80_44 = (State)$composer$iv;
                if (((Boolean)var80_44.getValue()).booleanValue()) {
                    $composer.startReplaceGroup(1565157831);
                    var16_45 = (CompositionLocal)KeyboardModeKt.getLocalKeyboardMode();
                    composer$iv = $composer;
                    value$iv /* !! */  = composer$iv.consume((CompositionLocal)this_$iv);
                    $this$cache$iv = (Boolean)value$iv /* !! */  == false;
                    $composer.endReplaceGroup();
                    v6 = $this$cache$iv;
                } else {
                    $composer.startReplaceGroup(1275253742);
                    $composer.endReplaceGroup();
                    v6 = false;
                }
                isSectionHovered = v6;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.derivedStateOf((Function0)(Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, DesktopCarouselSection$lambda$4$0(androidx.compose.foundation.lazy.LazyListState ), ()Ljava/lang/Boolean;)((LazyListState)listState));
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v7 = value$iv;
                } else {
                    v7 = it$iv;
                }
                canScrollLeft$delegate = this_$iv = (State)v7;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.derivedStateOf((Function0)(Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, DesktopCarouselSection$lambda$6$0(androidx.compose.foundation.lazy.LazyListState java.util.List ), ()Ljava/lang/Boolean;)((LazyListState)listState, items));
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v8 = value$iv;
                } else {
                    v8 = it$iv;
                }
                $this$cache$iv = (State)v8;
                canScrollRight$delegate = $this$cache$iv;
                var19_53 = $composer;
                invalid$iv = $composer.changedInstance((Object)scope) | $composer.changed((Object)listState) | (($dirty & 112) == 32 || ($dirty & 64) != 0 && $composer.changedInstance(items) != false);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, DesktopCarouselSection$lambda$8$0(kotlinx.coroutines.CoroutineScope androidx.compose.foundation.lazy.LazyListState java.util.List int ), (Ljava/lang/Integer;)Lkotlin/Unit;)((CoroutineScope)scope, (LazyListState)listState, items);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v9 = value$iv;
                } else {
                    v9 = it$iv;
                }
                $this$cache$iv = (Function1)v9;
                scrollByPage = $this$cache$iv;
                indexState = SnapshotStateKt.rememberUpdatedState((Object)focus.getFocusedIndex(), (Composer)$composer, (int)0);
                itemsState = SnapshotStateKt.rememberUpdatedState(items, (Composer)$composer, (int)(14 & $dirty >> 3));
                clickState = SnapshotStateKt.rememberUpdatedState(onItemClick, (Composer)$composer, (int)(14 & $dirty >> 15));
                it$iv = $composer;
                invalid$iv = $composer.changed((Object)indexState) | $composer.changed((Object)itemsState) | ($dirty & 57344) == 16384 | $composer.changedInstance((Object)scope) | $composer.changed((Object)listState);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, DesktopCarouselSection$lambda$9$0(androidx.compose.runtime.State androidx.compose.runtime.State com.darkdeveloper.kawaiianimes.ui.home.SectionFocus kotlinx.coroutines.CoroutineScope androidx.compose.foundation.lazy.LazyListState int ), (Ljava/lang/Integer;)Lkotlin/Unit;)((State)indexState, (State)itemsState, (SectionFocus)focus, (CoroutineScope)scope, (LazyListState)listState);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v10 = value$iv;
                } else {
                    v10 = it$iv;
                }
                move = $this$cache$iv = (Function1)v10;
                invalid$iv = $composer;
                invalid$iv = $composer.changed((Object)itemsState) | $composer.changed((Object)indexState) | $composer.changed((Object)clickState);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, DesktopCarouselSection$lambda$10$0(androidx.compose.runtime.State androidx.compose.runtime.State androidx.compose.runtime.State ), ()Lkotlin/Unit;)((State)itemsState, (State)indexState, (State)clickState);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v11 = value$iv;
                } else {
                    v11 = it$iv;
                }
                $this$cache$iv = (Function0)v11;
                enter = $this$cache$iv;
                v12 = Boolean.valueOf(focus.getActive());
                $this$cache$iv = $composer;
                invalid$iv = ($dirty & 57344) == 16384 | $composer.changed((Object)move) | $composer.changed((Object)enter) | $composer.changed((Object)indexState);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var77_60 = v12;
                    var78_61 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(focus, (Function1<? super Integer, Unit>)move, (Function0<Unit>)enter, (State<Integer>)indexState, null){
                        private int label;
                        private /* synthetic */ SectionFocus $focus;
                        private /* synthetic */ Function1<Integer, Unit> $move;
                        private /* synthetic */ Function0<Unit> $enter;
                        private /* synthetic */ State<Integer> $indexState;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$focus = var1_1;
                            this.$move = var2_2;
                            this.$enter = var3_3;
                            this.$indexState = $indexState;
                            super(2, $completion);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            if (this.$focus.getActive()) {
                                this.$focus.getRegister().invoke((Object)new SectionKeys(this.$move, this.$enter, (Function0<Boolean>)((Function0)() -> DesktopCarouselSection.2.1.invokeSuspend$lambda$0(this.$indexState))));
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

                        private static final boolean invokeSuspend$lambda$0(State $indexState) {
                            return ((Number)$indexState.getValue()).intValue() == 0;
                        }
                    };
                    v12 = var77_60;
                    value$iv = var78_61;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v13 = value$iv;
                } else {
                    v13 = it$iv;
                }
                enter = (Function2)v13;
                EffectsKt.LaunchedEffect((Object)v12, (Function2)enter, (Composer)$composer, (int)0);
                v14 = focus.getScrollRequest();
                $this$cache$iv = $composer;
                invalid$iv = ($dirty & 57344) == 16384 | $composer.changed((Object)listState);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var77_60 = v14;
                    var78_61 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(focus, listState, null){
                        private int label;
                        private /* synthetic */ SectionFocus $focus;
                        private /* synthetic */ LazyListState $listState;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$focus = var1_1;
                            this.$listState = var2_2;
                            super(2, (Continuation)var3_3);
                        }

                        /*
                         * WARNING - void declaration
                         * Enabled force condition propagation
                         * Lifted jumps to return sites
                         */
                        public final Object invokeSuspend(Object $result) {
                            Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    Pair<Integer, Integer> pair = this.$focus.getScrollRequest();
                                    boolean bl = pair != null ? ((Number)pair.getFirst()).intValue() == this.$focus.getSlot() : false;
                                    if (!bl) return Unit.INSTANCE;
                                    this.label = 1;
                                    if (LazyListState.animateScrollToItem$default((LazyListState)this.$listState, (int)0, (int)0, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
                                    return object;
                                }
                                case 1: {
                                    void var1_1;
                                    ResultKt.throwOnFailure((Object)var1_1);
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
                    v14 = var77_60;
                    value$iv = var78_61;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v15 = value$iv;
                } else {
                    v15 = it$iv;
                }
                enter = (Function2)v15;
                EffectsKt.LaunchedEffect(v14, (Function2)enter, (Composer)$composer, (int)0);
                enter = modifier;
                move = $composer;
                $changed$iv = 14 & $dirty >> 6;
                verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                horizontalAlignment$iv = Alignment.Companion.getStart();
                measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)(14 & $changed$iv >> 3 | 112 & $changed$iv >> 3));
                value$iv = modifier$iv;
                $composer$iv$iv = $composer$iv;
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                modifier$iv = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv = $composer$iv$iv;
                if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv.startReusableNode();
                if ($composer$iv$iv$iv.getInserting()) {
                    $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv = $composer$iv$iv$iv;
                (ColumnScope)ColumnScopeInstance.INSTANCE;
                $composer$iv = $composer;
                modifier$iv = (Modifier)Modifier.Companion;
                localMap$iv$iv = Alignment.Companion.getTopStart();
                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)localMap$iv$iv, (boolean)false);
                $composer$iv$iv = $composer$iv;
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                horizontalAlignment$iv = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv = $composer$iv$iv;
                if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv.startReusableNode();
                if ($composer$iv$iv$iv.getInserting()) {
                    $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv = $composer$iv$iv$iv;
                $this$DesktopCarouselSection_u24lambda_u2413_u240 = (BoxScope)BoxScopeInstance.INSTANCE;
                SectionHeaderKt.SectionHeader(title, onViewAll, null, (Composer)$composer, 14 & $dirty | 112 & $dirty >> 6, 4);
                HomeCarouselSectionKt.SectionFocusMark(focus.getActive(), $this$DesktopCarouselSection_u24lambda_u2413_u240.align((Modifier)Modifier.Companion, Alignment.Companion.getCenterStart()), (Composer)$composer, 0, 0);
                $composer$iv$iv$iv.endNode();
                v16 = (Modifier)Modifier.Companion;
                v17 = PointerEventType.Companion.getEnter-7fucELk();
                v18 = null;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    it$iv = v17;
                    $composer = v16;
                    compositeKeyHash$iv$iv = (Function2)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, DesktopCarouselSection$lambda$13$1$0(androidx.compose.runtime.MutableState androidx.compose.ui.input.pointer.AwaitPointerEventScope androidx.compose.ui.input.pointer.PointerEvent ), (Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/ui/input/pointer/PointerEvent;)Lkotlin/Unit;)((MutableState)pointerInside$delegate);
                    v16 = $composer;
                    v17 = it$iv;
                    v18 = null;
                    value$iv = compositeKeyHash$iv$iv;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v19 = value$iv;
                } else {
                    v19 = it$iv;
                }
                value$iv = (Function2)v19;
                v20 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default((Modifier)v16, (int)v17, v18, (Function2)value$iv, (int)2, null);
                v21 = PointerEventType.Companion.getMove-7fucELk();
                v22 = null;
                $this$cache$iv = $composer;
                invalid$iv = ($dirty & 57344) == 16384;
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    it$iv = v21;
                    invalid$iv = v20;
                    compositeKeyHash$iv$iv = (Function2)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, DesktopCarouselSection$lambda$13$2$0(com.darkdeveloper.kawaiianimes.ui.home.SectionFocus androidx.compose.ui.input.pointer.AwaitPointerEventScope androidx.compose.ui.input.pointer.PointerEvent ), (Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/ui/input/pointer/PointerEvent;)Lkotlin/Unit;)((SectionFocus)focus);
                    v20 = invalid$iv;
                    v21 = it$iv;
                    v22 = null;
                    value$iv = compositeKeyHash$iv$iv;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v23 = value$iv;
                } else {
                    v23 = it$iv;
                }
                value$iv = (Function2)v23;
                v24 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default((Modifier)v20, (int)v21, v22, (Function2)value$iv, (int)2, null);
                v25 = PointerEventType.Companion.getExit-7fucELk();
                v26 = null;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    it$iv = v25;
                    value$iv = v24;
                    compositeKeyHash$iv$iv = (Function2)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, DesktopCarouselSection$lambda$13$3$0(androidx.compose.runtime.MutableState androidx.compose.ui.input.pointer.AwaitPointerEventScope androidx.compose.ui.input.pointer.PointerEvent ), (Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/ui/input/pointer/PointerEvent;)Lkotlin/Unit;)((MutableState)pointerInside$delegate);
                    v24 = value$iv;
                    v25 = it$iv;
                    v26 = null;
                    value$iv = compositeKeyHash$iv$iv;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v27 = value$iv;
                } else {
                    v27 = it$iv;
                }
                value$iv = (Function2)v27;
                value$iv = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default((Modifier)v24, (int)v25, v26, (Function2)value$iv, (int)2, null);
                $composer$iv = $composer;
                $this$cache$iv = Alignment.Companion.getTopStart();
                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv, (boolean)false);
                $composer$iv$iv = $composer$iv;
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                $this$Layout_u24lambda_u240$iv$iv = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv = $composer$iv$iv;
                if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv.startReusableNode();
                if ($composer$iv$iv$iv.getInserting()) {
                    $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv = $composer$iv$iv$iv;
                $this$DesktopCarouselSection_u24lambda_u2413_u244 = (BoxScope)BoxScopeInstance.INSTANCE;
                var13_42 = HomeLayoutSupportKt.bleedHorizontally-3ABfNKs((Modifier)Modifier.Companion, HomeScreenKt.getRING_BLEED());
                compositeKeyHash$iv$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dimens.INSTANCE.itemSpacing-chRvn1I((Composer)$composer, 6));
                localMap$iv$iv = Dp.constructor-impl((float)4.0f);
                other$iv = HomeScreenKt.getRING_BLEED();
                var66_64 = Dp.constructor-impl((float)(arg0$iv + other$iv + 0.0f));
                other$iv = HomeScreenKt.getRING_BLEED();
                other$iv = Dp.constructor-impl((float)22.0f);
                arg0$iv = Dp.constructor-impl((float)(arg0$iv + other$iv + 0.0f));
                arg0$iv = HomeScreenKt.getHOVER_HEADROOM();
                other$iv = HomeScreenKt.getHOVER_HEADROOM();
                var68_67 = PaddingKt.PaddingValues-a9UjIt4((float)var66_64, (float)arg0$iv, (float)arg0$iv, (float)other$iv);
                v28 = var13_42;
                v29 = listState;
                v30 = var68_67;
                v31 = false;
                v32 = (Arrangement.Horizontal)compositeKeyHash$iv$iv;
                v33 = null;
                v34 = null;
                v35 = false;
                v36 = null;
                v37 = null;
                arg0$iv = $composer;
                invalid$iv = (($dirty & 112) == 32 || ($dirty & 64) != 0 && $composer.changedInstance(items) != false) | ($dirty & 0x380000) == 0x100000 | ($dirty & 57344) == 16384;
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var70_70 = v32;
                    var72_73 = v30;
                    var73_74 = v29;
                    var74_75 = v28;
                    var75_76 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, DesktopCarouselSection$lambda$13$4$0$0(java.util.List kotlin.jvm.functions.Function4 com.darkdeveloper.kawaiianimes.ui.home.SectionFocus androidx.compose.foundation.lazy.LazyListScope ), (Landroidx/compose/foundation/lazy/LazyListScope;)Lkotlin/Unit;)(items, itemContent, (SectionFocus)focus);
                    v28 = var74_75;
                    v29 = var73_74;
                    v30 = var72_73;
                    v31 = false;
                    v32 = var70_70;
                    v33 = null;
                    v34 = null;
                    v35 = false;
                    v36 = null;
                    v37 = null;
                    value$iv = var75_76;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v38 = value$iv;
                } else {
                    v38 = it$iv;
                }
                var66_65 = (Function1)v38;
                LazyDslKt.LazyRow((Modifier)v28, (LazyListState)v29, (PaddingValues)v30, (boolean)v31, (Arrangement.Horizontal)v32, v33, v34, (boolean)v35, v36, v37, (Function1)var66_65, (Composer)$composer, (int)0, (int)0, (int)1000);
                v39 = $this$DesktopCarouselSection_u24lambda_u2413_u244;
                v40 = Alignment.Companion.getCenterStart();
                v41 = KeyboardArrowLeftKt.getKeyboardArrowLeft((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE);
                v42 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_previous(Res.string.INSTANCE), (Composer)$composer, (int)0);
                if (!isSectionHovered) ** GOTO lbl-1000
                var79_43 = canScrollLeft$delegate;
                var80_44 = var79_43;
                if (((Boolean)var79_43.getValue()).booleanValue()) {
                    v43 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v43 = false;
                }
                compositeKeyHash$iv$iv = $composer;
                invalid$iv = ($dirty & 57344) == 16384 | $composer.changed((Object)scrollByPage);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var70_71 = v43;
                    var71_78 = v42;
                    var72_73 = v41;
                    var73_74 = v40;
                    var74_75 = v39;
                    var69_79 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, DesktopCarouselSection$lambda$13$4$1$0(com.darkdeveloper.kawaiianimes.ui.home.SectionFocus kotlin.jvm.functions.Function1 ), ()Lkotlin/Unit;)((SectionFocus)focus, (Function1)scrollByPage);
                    v39 = var74_75;
                    v40 = var73_74;
                    v41 = var72_73;
                    v42 = var71_78;
                    v43 = var70_71;
                    value$iv = var69_79;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v44 = value$iv;
                } else {
                    v44 = it$iv;
                }
                var13_42 = (Function0)v44;
                HomeCarouselSectionKt.CarouselArrow(v39, v40, v41, v42, v43, (Function0<Unit>)var13_42, (Composer)$composer, 54);
                v45 = $this$DesktopCarouselSection_u24lambda_u2413_u244;
                v46 = Alignment.Companion.getCenterEnd();
                v47 = KeyboardArrowRightKt.getKeyboardArrowRight((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE);
                v48 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_next(Res.string.INSTANCE), (Composer)$composer, (int)0);
                if (!isSectionHovered) ** GOTO lbl-1000
                var79_43 = canScrollRight$delegate;
                var80_44 = var79_43;
                if (((Boolean)var79_43.getValue()).booleanValue()) {
                    v49 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v49 = false;
                }
                $this$cache$iv = $composer;
                invalid$iv = ($dirty & 57344) == 16384 | $composer.changed((Object)scrollByPage);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var70_72 = v49;
                    var71_78 = v48;
                    var72_73 = v47;
                    var73_74 = v46;
                    var74_75 = v45;
                    var69_79 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, DesktopCarouselSection$lambda$13$4$2$0(com.darkdeveloper.kawaiianimes.ui.home.SectionFocus kotlin.jvm.functions.Function1 ), ()Lkotlin/Unit;)((SectionFocus)focus, (Function1)scrollByPage);
                    v45 = var74_75;
                    v46 = var73_74;
                    v47 = var72_73;
                    v48 = var71_78;
                    v49 = var70_72;
                    value$iv = var69_79;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v50 = value$iv;
                } else {
                    v50 = it$iv;
                }
                var13_42 = (Function0)v50;
                HomeCarouselSectionKt.CarouselArrow(v45, v46, v47, v48, v49, (Function0<Unit>)var13_42, (Composer)$composer, 54);
                $composer$iv$iv$iv.endNode();
                $composer = HomeScreenKt.getSECTION_GAP();
                other$iv = HomeScreenKt.getHOVER_HEADROOM();
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(arg0$iv - other$iv + 0.0f))), (Composer)$composer, (int)0);
                $composer$iv$iv$iv.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block72;
            }
            $composer.skipToGroupEnd();
        }
        if ((var11_12 = $composer.endRestartGroup()) != null) {
            var11_12.updateScope((Function2)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, DesktopCarouselSection$lambda$14(java.lang.String java.util.List androidx.compose.ui.Modifier kotlin.jvm.functions.Function0 com.darkdeveloper.kawaiianimes.ui.home.SectionFocus kotlin.jvm.functions.Function1 kotlin.jvm.functions.Function4 int int androidx.compose.runtime.Composer int ), (Landroidx/compose/runtime/Composer;Ljava/lang/Integer;)Lkotlin/Unit;)((String)var0, (List)var1_1, (Modifier)var2_2, (Function0)var3_3, (SectionFocus)focus, onItemClick, itemContent, (int)$changed, (int)var9_9));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1735449564, startOffset=7510, endOffset=8042)
    private static void SectionFocusMark(boolean visible, Modifier modifier, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block15: {
            int n2;
            int n3;
            block14: {
                block13: {
                    $composer = $composer.startRestartGroup(1735449564);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed(visible) ? 4 : 2;
                    }
                    if ((n & 2) == 0) break block13;
                    n3 = $dirty;
                    n2 = 48;
                    break block14;
                }
                if (($changed & 0x30) != 0) break block15;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 32 : 16;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1735449564, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.SectionFocusMark (HomeCarouselSection.kt:174)");
            }
            State alpha$delegate = AnimateAsStateKt.animateFloatAsState((float)(visible ? 1.0f : 0.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"sectionFocusMark", null, (Composer)$composer, (int)3072, (int)20);
            Modifier modifier2 = SizeKt.size-VpY3zN4((Modifier)OffsetKt.offset-VpY3zN4$default((Modifier)modifier, (float)Dp.constructor-impl((float)-12.0f), (float)0.0f, (int)2, null), (float)Dp.constructor-impl((float)3.0f), (float)Dp.constructor-impl((float)20.0f));
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed((Object)alpha$delegate);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Modifier modifier3;
                modifier2 = modifier3 = modifier2;
                Function1 value$iv = arg_0 -> HomeCarouselSectionKt.SectionFocusMark$lambda$1$0(alpha$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function1 function1 = (Function1)object;
            BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier2, (Function1)function1), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU(), null, (int)2, null), (Composer)$composer, (int)0);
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> HomeCarouselSectionKt.SectionFocusMark$lambda$2(bl, (Modifier)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=742440013, startOffset=8065, endOffset=9132)
    private static void CarouselArrow(BoxScope $this$CarouselArrow, Alignment alignment, ImageVector icon, String description, boolean visible, Function0<Unit> onClick, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$CarouselArrow, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)alignment, (String)"alignment");
        Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
        $composer = $composer.startRestartGroup(742440013);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$CarouselArrow) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)alignment) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed((Object)icon) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed((Object)description) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changed(visible) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            MeasurePolicy contentAlignment$iv;
            MeasurePolicy measurePolicy$iv;
            Function1 function1;
            Object object;
            Function1 value$iv;
            Composer $this$cache$iv;
            State state2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)742440013, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.CarouselArrow (HomeCarouselSection.kt:197)");
            }
            State progress$delegate = AnimateAsStateKt.animateFloatAsState((float)(visible ? 1.0f : 0.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)320, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"carouselArrow", null, (Composer)$composer, (int)3072, (int)20);
            if (HomeCarouselSectionKt.CarouselArrow$lambda$0((State<Float>)state2) <= 0.01f && !visible) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> HomeCarouselSectionKt.CarouselArrow$lambda$1($this$CarouselArrow, alignment, icon, description, visible, onClick, $changed, arg_0, arg_1));
                    return;
                }
                return;
            }
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)PaddingKt.padding-VpY3zN4$default((Modifier)$this$CarouselArrow.align((Modifier)Modifier.Companion, alignment), (float)Dp.constructor-impl((float)10.0f), (float)0.0f, (int)2, null), (float)Dp.constructor-impl((float)46.0f));
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed((Object)progress$delegate);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                modifier = invalid$iv = modifier;
                value$iv = arg_0 -> HomeCarouselSectionKt.CarouselArrow$lambda$2$0(progress$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            value$iv = (Function1)object;
            Modifier modifier2 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier, (Function1)value$iv), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv = modifier2;
                value$iv = HomeCarouselSectionKt::CarouselArrow$lambda$3$0;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function1 = value$iv;
            } else {
                function1 = value$iv;
            }
            value$iv = function1;
            value$iv = ClickableKt.clickable-oSLSa3U$default((Modifier)FocusPropertiesKt.focusProperties((Modifier)modifier2, (Function1)value$iv), (boolean)visible, null, null, null, onClick, (int)14, null);
            $this$cache$iv = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            contentAlignment$iv = measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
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
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            long l = Color.Companion.getWhite-0d7_KjU();
            composer = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)28.0f));
            IconKt.Icon-ww6aTOc((ImageVector)icon, (String)description, (Modifier)composer, (long)l, (Composer)$composer2, (int)(0xD80 | 0xE & $dirty >> 6 | 0x70 & $dirty >> 6), (int)0);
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
            BoxScope boxScope;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> HomeCarouselSectionKt.CarouselArrow$lambda$5(boxScope, (Alignment)var1_1, (ImageVector)var2_2, (String)var3_3, visible, onClick, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=1177297444, startOffset=9195, endOffset=10024)
    public static final void DesktopHoverCard(boolean focused, Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block28: {
            int n2;
            int n3;
            block27: {
                block26: {
                    Intrinsics.checkNotNullParameter(content, (String)"content");
                    $composer = $composer.startRestartGroup(1177297444);
                    $dirty = $changed;
                    if ((n & 1) == 0) break block26;
                    n3 = $dirty;
                    n2 = 6;
                    break block27;
                }
                if (($changed & 6) != 0) break block28;
                n3 = $dirty;
                n2 = $composer.changed(focused) ? 4 : 2;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(content) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Object object;
            Object object2;
            Object object3;
            Object value$iv22;
            Composer $this$cache$iv;
            Composer this_$iv;
            boolean bl;
            Object object4;
            Object $this$cache$iv22;
            Object it$iv;
            if ((n & 1) != 0) {
                focused = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1177297444, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.DesktopHoverCard (HomeCarouselSection.kt:229)");
            }
            if ((it$iv = ($this$cache$iv22 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableState value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv22.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv;
            }
            $this$cache$iv22 = (MutableState)object4;
            MutableState pointerInside$delegate = $this$cache$iv22;
            if (focused) {
                $composer.startReplaceGroup(165385156);
                $composer.endReplaceGroup();
                bl = true;
            } else {
                boolean bl2;
                boolean $this$cache$iv22;
                $composer.startReplaceGroup(1806450703);
                $this$cache$iv22 = pointerInside$delegate;
                $this$cache$iv22 = (State)$this$cache$iv22;
                if (((Boolean)$this$cache$iv22.getValue()).booleanValue()) {
                    $composer.startReplaceGroup(1806451230);
                    CompositionLocal compositionLocal = (CompositionLocal)KeyboardModeKt.getLocalKeyboardMode();
                    it$iv = $composer;
                    $this$cache$iv22 = it$iv.consume((CompositionLocal)this_$iv);
                    $this$cache$iv22 = (Boolean)$this$cache$iv22 == false;
                    $composer.endReplaceGroup();
                    bl2 = $this$cache$iv22;
                } else {
                    $composer.startReplaceGroup(165414519);
                    $composer.endReplaceGroup();
                    bl2 = false;
                }
                $this$cache$iv22 = bl2;
                $composer.endReplaceGroup();
                bl = $this$cache$iv22;
            }
            boolean $this$cache$iv22 = bl;
            State hoverScale$delegate = AnimateAsStateKt.animateFloatAsState((float)(bl ? 1.05f : 1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)320, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"hoverScale", null, (Composer)$composer, (int)3072, (int)20);
            Modifier modifier = (Modifier)Modifier.Companion;
            this_$iv = $composer;
            boolean invalid$iv2 = $composer.changed((Object)hoverScale$delegate);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                modifier = invalid$iv2 = modifier;
                value$iv22 = arg_0 -> HomeCarouselSectionKt.DesktopHoverCard$lambda$4$0(hoverScale$delegate, arg_0);
                $this$cache$iv.updateRememberedValue(value$iv22);
                object3 = value$iv22;
            } else {
                object3 = it$iv2;
            }
            value$iv22 = (Function1)object3;
            Modifier modifier2 = GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier, (Function1)value$iv22);
            int n4 = PointerEventType.Companion.getEnter-7fucELk();
            Object v9 = null;
            $this$cache$iv = $composer;
            it$iv2 = $this$cache$iv.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                int value$iv22 = n4;
                Modifier invalid$iv2 = modifier2;
                it$iv2 = (arg_0, arg_1) -> HomeCarouselSectionKt.DesktopHoverCard$lambda$5$0(pointerInside$delegate, arg_0, arg_1);
                modifier2 = invalid$iv2;
                n4 = value$iv22;
                v9 = null;
                value$iv22 = it$iv2;
                $this$cache$iv.updateRememberedValue(value$iv22);
                object2 = value$iv22;
            } else {
                object2 = it$iv2;
            }
            value$iv22 = (Function2)object2;
            Modifier modifier3 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default((Modifier)modifier2, (int)n4, v9, (Function2)value$iv22, (int)2, null);
            int n5 = PointerEventType.Companion.getExit-7fucELk();
            Object v13 = null;
            $this$cache$iv = $composer;
            it$iv2 = $this$cache$iv.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                int value$iv = n5;
                Modifier invalid$iv2 = modifier3;
                it$iv2 = (arg_0, arg_1) -> HomeCarouselSectionKt.DesktopHoverCard$lambda$6$0(pointerInside$delegate, arg_0, arg_1);
                modifier3 = invalid$iv2;
                n5 = value$iv;
                v13 = null;
                value$iv22 = it$iv2;
                $this$cache$iv.updateRememberedValue(value$iv22);
                object = value$iv22;
            } else {
                object = it$iv2;
            }
            value$iv22 = (Function2)object;
            value$iv22 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default((Modifier)modifier3, (int)n5, v13, (Function2)value$iv22, (int)2, null);
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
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
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue)CardFocusKt.getLocalCardFocused().provides((Object)focused), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1459136558, (boolean)true, (arg_0, arg_1) -> HomeCarouselSectionKt.DesktopHoverCard$lambda$7$0(content, arg_0, arg_1), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0x30 | ProvidedValue.$stable));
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> HomeCarouselSectionKt.DesktopHoverCard$lambda$8(bl, (Function2)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    private static final boolean DesktopCarouselSection$lambda$2(MutableState<Boolean> $pointerInside$delegate) {
        State state2 = (State)$pointerInside$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopCarouselSection$lambda$3(MutableState<Boolean> $pointerInside$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean DesktopCarouselSection$lambda$5(State<Boolean> $canScrollLeft$delegate) {
        State<Boolean> state2 = $canScrollLeft$delegate;
        return (Boolean)state2.getValue();
    }

    private static final boolean DesktopCarouselSection$lambda$7(State<Boolean> $canScrollRight$delegate) {
        State<Boolean> state2 = $canScrollRight$delegate;
        return (Boolean)state2.getValue();
    }

    private static final float SectionFocusMark$lambda$0(State<Float> $alpha$delegate) {
        State<Float> state2 = $alpha$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final float CarouselArrow$lambda$0(State<Float> $progress$delegate) {
        State<Float> state2 = $progress$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final boolean DesktopHoverCard$lambda$1(MutableState<Boolean> $pointerInside$delegate) {
        State state2 = (State)$pointerInside$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopHoverCard$lambda$2(MutableState<Boolean> $pointerInside$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final float DesktopHoverCard$lambda$3(State<Float> $hoverScale$delegate) {
        State<Float> state2 = $hoverScale$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCarouselSection$lambda$0(String $title, List $items, Modifier $modifier, Function0 $onViewAll, SectionFocus $focus, Function1 $onItemClick, Function4 $itemContent, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        HomeCarouselSectionKt.DesktopCarouselSection($title, var1_1, (Modifier)var2_2, (Function0<Unit>)var3_3, $focus, $onItemClick, $itemContent, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    private static final boolean DesktopCarouselSection$lambda$4$0(LazyListState $listState) {
        LazyListState lazyListState;
        return $listState.getFirstVisibleItemIndex() > 0 || lazyListState.getFirstVisibleItemScrollOffset() > 0;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean DesktopCarouselSection$lambda$6$0(LazyListState $listState, List $items) {
        void var1_1;
        LazyListState lazyListState;
        LazyListState lastVisibleItem = (LazyListItemInfo)CollectionsKt.lastOrNull((List)$listState.getLayoutInfo().getVisibleItemsInfo());
        return lastVisibleItem != null && lazyListState.getIndex() < var1_1.size() - 1;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCarouselSection$lambda$8$0(CoroutineScope $scope, LazyListState $listState, List $items, int direction) {
        void var2_2;
        void var1_1;
        void var3_3;
        BuildersKt.launch$default((CoroutineScope)$scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((int)var3_3, (LazyListState)var1_1, var2_2, null){
            private int I$0;
            private int label;
            private /* synthetic */ int $direction;
            private /* synthetic */ LazyListState $listState;
            private /* synthetic */ List<T> $items;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$direction = var1_1;
                this.$listState = var2_2;
                this.$items = var3_3;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void var1_2;
                        ResultKt.throwOnFailure((Object)$result);
                        int target = this.$direction < 0 ? RangesKt.coerceAtLeast((int)(this.$listState.getFirstVisibleItemIndex() - 4), (int)0) : RangesKt.coerceAtMost((int)(this.$listState.getFirstVisibleItemIndex() + 4), (int)(this.$items.size() - 1));
                        this.I$0 = var1_2;
                        this.label = 1;
                        if (LazyListState.animateScrollToItem$default((LazyListState)this.$listState, (int)target, (int)0, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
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
        }), (int)3, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCarouselSection$lambda$9$0(State $indexState, State $itemsState, SectionFocus $focus, CoroutineScope $scope, LazyListState $listState, int direction) {
        void var0_1;
        int current = ((Number)$indexState.getValue()).intValue();
        int next = RangesKt.coerceIn((int)(current + direction), (int)0, (int)CollectionsKt.getLastIndex((List)((List)$itemsState.getValue())));
        if (next != var0_1) {
            void var1_3;
            void var3_5;
            void var2_4;
            var2_4.getOnIndexChange().invoke((Object)next);
            BuildersKt.launch$default((CoroutineScope)var3_5, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($listState, (int)var1_3, null){
                private int label;
                private /* synthetic */ LazyListState $listState;
                private /* synthetic */ int $next;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$listState = var1_1;
                    this.$next = var2_2;
                    super(2, (Continuation)var3_3);
                }

                /*
                 * WARNING - void declaration
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public final Object invokeSuspend(Object $result) {
                    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            this.label = 1;
                            if (HomeScreenKt.ensureItemVisible(this.$listState, this.$next, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                            return object;
                        }
                        case 1: {
                            void var1_1;
                            ResultKt.throwOnFailure((Object)var1_1);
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
            }), (int)3, null);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCarouselSection$lambda$10$0(State $itemsState, State $indexState, State $clickState) {
        block0: {
            Object object;
            void var2_2;
            void var1_1;
            Object object2 = CollectionsKt.getOrNull((List)((List)$itemsState.getValue()), (int)((Number)var1_1.getValue()).intValue());
            if (object2 == null) break block0;
            Object it = object2;
            ((Function1)var2_2.getValue()).invoke(object);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCarouselSection$lambda$13$1$0(MutableState $pointerInside$delegate, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        MutableState mutableState;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$onPointerEvent, (String)"$this$onPointerEvent");
        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
        HomeCarouselSectionKt.DesktopCarouselSection$lambda$3((MutableState<Boolean>)mutableState, true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCarouselSection$lambda$13$2$0(SectionFocus $focus, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        SectionFocus sectionFocus;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$onPointerEvent, (String)"$this$onPointerEvent");
        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
        sectionFocus.getOnFocus().invoke();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCarouselSection$lambda$13$3$0(MutableState $pointerInside$delegate, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        MutableState mutableState;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$onPointerEvent, (String)"$this$onPointerEvent");
        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
        HomeCarouselSectionKt.DesktopCarouselSection$lambda$3((MutableState<Boolean>)mutableState, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCarouselSection$lambda$13$4$0$0(List $items, Function4 $itemContent, SectionFocus $focus, LazyListScope $this$LazyRow) {
        void var2_2;
        void var1_1;
        List list;
        List items$iv;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)$this$LazyRow, (String)"$this$LazyRow");
        var3_3.items(items$iv.size(), null, (Function1)new Function1<Integer, Object>(items$iv){
            private /* synthetic */ List $items;
            {
                void var1_1;
                this.$items = var1_1;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                this.$items.get((int)var1_1);
                return null;
            }
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)2039820996, (boolean)true, (Object)new Function4<LazyItemScope, Integer, Composer, Integer, Unit>(list, (Function4)var1_1, (SectionFocus)var2_2){
            private /* synthetic */ List $items;
            private /* synthetic */ Function4 $itemContent$inlined;
            private /* synthetic */ SectionFocus $focus$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$itemContent$inlined = function4;
                this.$focus$inlined = sectionFocus;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=2039820996, startOffset=10821, endOffset=10863)
            private void invoke(LazyItemScope $this$items2, int it2, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                }
                if (($changed & 0x30) == 0) {
                    $dirty |= $composer.changed(it2) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var2_4;
                    void var1_2;
                    void $composer2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)2039820996, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                    }
                    int $this$items2 = 0xE & $dirty | 0x70 & $dirty;
                    Composer it2 = $composer;
                    $composer = this.$items.get(it2);
                    int index = it2;
                    $composer2.startReplaceGroup(-850452018);
                    this.$itemContent$inlined.invoke((Object)var3_5, (Object)(this.$focus$inlined.getActive() && this.$focus$inlined.getKeyboardMode() && index == this.$focus$inlined.getFocusedIndex() ? 1 : 0), (Object)$composer2, (Object)(0xE & var1_2 >> 6));
                    var2_4.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        return;
                    }
                } else {
                    var3_5.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCarouselSection$lambda$13$4$1$0(SectionFocus $focus, Function1 $scrollByPage) {
        void var1_1;
        $focus.getOnFocus().invoke();
        var1_1.invoke((Object)-1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCarouselSection$lambda$13$4$2$0(SectionFocus $focus, Function1 $scrollByPage) {
        void var1_1;
        $focus.getOnFocus().invoke();
        var1_1.invoke((Object)1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopCarouselSection$lambda$14(String $title, List $items, Modifier $modifier, Function0 $onViewAll, SectionFocus $focus, Function1 $onItemClick, Function4 $itemContent, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        HomeCarouselSectionKt.DesktopCarouselSection($title, var1_1, (Modifier)var2_2, (Function0<Unit>)var3_3, $focus, $onItemClick, $itemContent, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SectionFocusMark$lambda$1$0(State $alpha$delegate, GraphicsLayerScope $this$graphicsLayer) {
        void var1_1;
        State state2;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        State state3 = state2;
        state2 = state3;
        state2 = state3;
        var1_1.setAlpha(((Number)state3.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SectionFocusMark$lambda$2(boolean $visible, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        HomeCarouselSectionKt.SectionFocusMark($visible, (Modifier)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CarouselArrow$lambda$1(BoxScope $this_CarouselArrow, Alignment $alignment, ImageVector $icon, String $description, boolean $visible, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        HomeCarouselSectionKt.CarouselArrow($this_CarouselArrow, (Alignment)var1_1, (ImageVector)var2_2, (String)var3_3, $visible, (Function0<Unit>)$onClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CarouselArrow$lambda$2$0(State $progress$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(HomeCarouselSectionKt.CarouselArrow$lambda$0((State<Float>)$progress$delegate));
        $this$graphicsLayer.setScaleX(0.85f + 0.15f * HomeCarouselSectionKt.CarouselArrow$lambda$0((State<Float>)$progress$delegate));
        var1_1.setScaleY(0.85f + 0.15f * HomeCarouselSectionKt.CarouselArrow$lambda$0((State<Float>)state2));
        return Unit.INSTANCE;
    }

    private static final Unit CarouselArrow$lambda$3$0(FocusProperties $this$focusProperties) {
        FocusProperties focusProperties;
        Intrinsics.checkNotNullParameter((Object)$this$focusProperties, (String)"$this$focusProperties");
        focusProperties.setCanFocus(false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CarouselArrow$lambda$5(BoxScope $this_CarouselArrow, Alignment $alignment, ImageVector $icon, String $description, boolean $visible, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        HomeCarouselSectionKt.CarouselArrow($this_CarouselArrow, (Alignment)var1_1, (ImageVector)var2_2, (String)var3_3, $visible, (Function0<Unit>)$onClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopHoverCard$lambda$4$0(State $hoverScale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(HomeCarouselSectionKt.DesktopHoverCard$lambda$3((State<Float>)$hoverScale$delegate));
        var1_1.setScaleY(HomeCarouselSectionKt.DesktopHoverCard$lambda$3((State<Float>)state2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopHoverCard$lambda$5$0(MutableState $pointerInside$delegate, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        MutableState mutableState;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$onPointerEvent, (String)"$this$onPointerEvent");
        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
        HomeCarouselSectionKt.DesktopHoverCard$lambda$2((MutableState<Boolean>)mutableState, true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopHoverCard$lambda$6$0(MutableState $pointerInside$delegate, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        MutableState mutableState;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$onPointerEvent, (String)"$this$onPointerEvent");
        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
        HomeCarouselSectionKt.DesktopHoverCard$lambda$2((MutableState<Boolean>)mutableState, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1459136558, startOffset=10003, endOffset=10016)
    private static final Unit DesktopHoverCard$lambda$7$0(Function2 $content, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Function2 function2;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1459136558, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.DesktopHoverCard.<anonymous>.<anonymous> (HomeCarouselSection.kt:247)");
            }
            function2.invoke((Object)$composer, (Object)0);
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
    private static final Unit DesktopHoverCard$lambda$8(boolean $focused, Function2 $content, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        HomeCarouselSectionKt.DesktopHoverCard($focused, (Function2<? super Composer, ? super Integer, Unit>)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }
}

