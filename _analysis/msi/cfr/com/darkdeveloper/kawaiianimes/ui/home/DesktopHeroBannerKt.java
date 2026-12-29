/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.CrossfadeKt
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.animation.core.FiniteAnimationSpec
 *  androidx.compose.animation.core.TweenSpec
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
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
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$AutoMirrored$Filled
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeftKt
 *  androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt
 *  androidx.compose.material.icons.rounded.StarKt
 *  androidx.compose.material3.ButtonColors
 *  androidx.compose.material3.ButtonDefaults
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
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
 *  androidx.compose.runtime.IntState
 *  androidx.compose.runtime.MutableIntState
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotIntStateKt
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
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shadow
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.input.pointer.AwaitPointerEventScope
 *  androidx.compose.ui.input.pointer.PointerEvent
 *  androidx.compose.ui.input.pointer.PointerEventPass
 *  androidx.compose.ui.input.pointer.PointerEventType
 *  androidx.compose.ui.input.pointer.SuspendingPointerInputFilter_skikoKt
 *  androidx.compose.ui.layout.ContentScale
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  coil3.PlatformContext
 *  coil3.compose.LocalPlatformContext_nonAndroidKt
 *  coil3.compose.SingletonAsyncImageKt
 *  coil3.request.ImageRequest
 *  coil3.request.ImageRequest$Builder
 *  coil3.request.ImageRequests_nonAndroidKt
 *  coil3.size.Size
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.math.MathKt
 *  kotlin.ranges.ClosedRange
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeftKt;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.rounded.StarKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter_skikoKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import coil3.PlatformContext;
import coil3.compose.LocalPlatformContext_nonAndroidKt;
import coil3.compose.SingletonAsyncImageKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_nonAndroidKt;
import coil3.size.Size;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.home.ComposableSingletons$DesktopHeroBannerKt;
import com.darkdeveloper.kawaiianimes.ui.home.KeyboardModeKt;
import com.darkdeveloper.kawaiianimes.utils.GenreUtilsKt;
import java.lang.constant.Constable;
import java.lang.invoke.LambdaMetafactory;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000r\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\u001a\u00b3\u0001\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00032\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00162,\b\u0002\u0010\u0017\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0016\u0012\u0004\u0012\u00020\t0\u0018H\u0007b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u00a2\u0006\u0002\u0010\u0019\u001a;\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000eH\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u00a2\u0006\u0002\u0010 \u001a'\u0010!\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\fH\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u00a2\u0006\u0002\u0010\"\u001a'\u0010#\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\fH\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u00a2\u0006\u0002\u0010\"\u001aQ\u0010$\u001a\u00020\t*\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00142\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u0016H\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u00a2\u0006\u0002\u0010-\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006.\u00b2\u0006\n\u0010/\u001a\u00020\u0003X\u008a\u008e\u0002\u00b2\u0006\n\u00100\u001a\u00020\u0014X\u008a\u008e\u0002\u00b2\u0006\n\u00101\u001a\u000202X\u008a\u0084\u0002"}, d2={"ROTATE_MS", "", "FADE_MS", "", "MAX_GENRES", "TextShadow", "Landroidx/compose/ui/graphics/Shadow;", "SoftShadow", "DesktopHeroBanner", "", "animes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "initialIndex", "onIndexChange", "active", "", "onFocusRequest", "Lkotlin/Function0;", "onActivate", "Lkotlin/Function2;", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "HeroInfo", "anime", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "HeroMeta", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Landroidx/compose/runtime/Composer;I)V", "HeroImage", "HeroArrow", "Landroidx/compose/foundation/layout/BoxScope;", "alignment", "Landroidx/compose/ui/Alignment;", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "description", "", "emphasized", "(Landroidx/compose/foundation/layout/BoxScope;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "index", "pointerInside", "progress", ""})
@SourceDebugExtension(value={"SMAP\nDesktopHeroBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopHeroBanner.kt\ncom/darkdeveloper/kawaiianimes/ui/home/DesktopHeroBannerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 13 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 15 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 16 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,326:1\n1047#2,6:327\n1047#2,6:333\n1047#2,6:339\n1047#2,6:345\n1047#2,6:351\n1047#2,6:357\n1047#2,6:364\n1047#2,6:370\n1047#2,6:376\n1047#2,6:382\n1047#2,6:390\n1047#2,6:396\n1047#2,6:402\n1047#2,6:440\n1047#2,6:446\n1047#2,6:485\n1047#2,6:537\n1047#2,6:551\n1047#2,6:597\n1047#2,6:641\n1047#2,6:647\n75#3:363\n75#3:596\n142#4:388\n142#4:389\n142#4:452\n142#4:453\n142#4:484\n142#4:500\n142#4:501\n142#4:533\n142#4:535\n142#4:536\n142#4:543\n142#4:544\n142#4:557\n142#4:591\n142#4:639\n142#4:640\n142#4:684\n70#5:408\n67#5,9:409\n77#5:499\n70#5:603\n67#5,9:604\n77#5:638\n70#5:653\n68#5,8:654\n77#5:688\n81#6,6:418\n88#6,6:433\n81#6,6:460\n88#6,6:475\n96#6:494\n96#6:498\n81#6,6:511\n88#6,6:526\n96#6:547\n81#6,6:569\n88#6,6:584\n96#6:594\n81#6,6:613\n88#6,6:628\n96#6:637\n81#6,6:662\n88#6,6:677\n96#6:687\n402#7,9:424\n411#7:439\n402#7,9:466\n411#7:481\n412#7,2:492\n412#7,2:496\n402#7,9:517\n411#7:532\n412#7,2:545\n402#7,9:575\n411#7:590\n412#7,2:592\n402#7,9:619\n411#7,3:634\n402#7,9:668\n411#7:683\n412#7,2:685\n99#8,6:454\n106#8:495\n99#8:558\n95#8,10:559\n106#8:595\n2208#9,2:482\n2210#9:491\n87#10:502\n85#10,8:503\n94#10:548\n1#11:534\n1092#12,2:549\n78#13:689\n111#13,2:690\n85#14:692\n117#14,2:693\n85#14:695\n30#15:696\n30#15:700\n53#16,3:697\n53#16,3:701\n*S KotlinDebug\n*F\n+ 1 DesktopHeroBanner.kt\ncom/darkdeveloper/kawaiianimes/ui/home/DesktopHeroBannerKt\n*L\n85#1:327,6\n87#1:333,6\n88#1:339,6\n92#1:345,6\n93#1:351,6\n94#1:357,6\n98#1:364,6\n99#1:370,6\n100#1:376,6\n101#1:382,6\n114#1:390,6\n115#1:396,6\n119#1:402,6\n165#1:440,6\n169#1:446,6\n185#1:485,6\n231#1:537,6\n246#1:551,6\n274#1:597,6\n313#1:641,6\n320#1:647,6\n95#1:363\n273#1:596\n111#1:388\n112#1:389\n174#1:452\n175#1:453\n182#1:484\n198#1:500\n199#1:501\n215#1:533\n219#1:535\n229#1:536\n232#1:543\n234#1:544\n247#1:557\n249#1:591\n311#1:639\n312#1:640\n323#1:684\n108#1:408\n108#1:409,9\n108#1:499\n281#1:603\n281#1:604,9\n281#1:638\n308#1:653\n308#1:654,8\n308#1:688\n108#1:418,6\n108#1:433,6\n173#1:460,6\n173#1:475,6\n173#1:494\n108#1:498\n195#1:511,6\n195#1:526,6\n195#1:547\n247#1:569,6\n247#1:584,6\n247#1:594\n281#1:613,6\n281#1:628,6\n281#1:637\n308#1:662,6\n308#1:677,6\n308#1:687\n108#1:424,9\n108#1:439\n173#1:466,9\n173#1:481\n173#1:492,2\n108#1:496,2\n195#1:517,9\n195#1:532\n195#1:545,2\n247#1:575,9\n247#1:590\n247#1:592,2\n281#1:619,9\n281#1:634,3\n308#1:668,9\n308#1:683\n308#1:685,2\n173#1:454,6\n173#1:495\n247#1:558\n247#1:559,10\n247#1:595\n178#1:482,2\n178#1:491\n195#1:502\n195#1:503,8\n195#1:548\n245#1:549,2\n92#1:689\n92#1:690,2\n94#1:692\n94#1:693,2\n303#1:695\n75#1:696\n76#1:700\n75#1:697,3\n76#1:701,3\n*E\n"})
public final class DesktopHeroBannerKt {
    private static final long ROTATE_MS = 9000L;
    private static final int FADE_MS = 500;
    private static final int MAX_GENRES = 3;
    private static final Shadow TextShadow;
    private static final Shadow SoftShadow;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1779594123, startOffset=3633, endOffset=7972)
    public static final void DesktopHeroBanner(List<Anime> animes, Function1<? super Anime, Unit> onClick, Modifier modifier, int initialIndex, Function1<? super Integer, Unit> onIndexChange, boolean active, Function0<Unit> onFocusRequest, Function2<? super Function1<? super Integer, Unit>, ? super Function0<Unit>, Unit> onActivate, Composer $composer, int $changed, int n) {
        ScopeUpdateScope scopeUpdateScope;
        int $dirty;
        block102: {
            int n2;
            int n3;
            block101: {
                block100: {
                    block99: {
                        int n4;
                        int n5;
                        block98: {
                            block97: {
                                block96: {
                                    int n6;
                                    int n7;
                                    block95: {
                                        block94: {
                                            block93: {
                                                int n8;
                                                int n9;
                                                block92: {
                                                    block91: {
                                                        block90: {
                                                            int n10;
                                                            int n11;
                                                            block89: {
                                                                block88: {
                                                                    block87: {
                                                                        int n12;
                                                                        int n13;
                                                                        block86: {
                                                                            block85: {
                                                                                Intrinsics.checkNotNullParameter(animes, (String)"animes");
                                                                                Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                                                                                $composer = $composer.startRestartGroup(-1779594123);
                                                                                $dirty = $changed;
                                                                                if (($changed & 6) == 0) {
                                                                                    $dirty |= (($changed & 8) == 0 ? $composer.changed(animes) : $composer.changedInstance(animes)) ? 4 : 2;
                                                                                }
                                                                                if (($changed & 0x30) == 0) {
                                                                                    $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
                                                                                }
                                                                                if ((n & 4) == 0) break block85;
                                                                                n13 = $dirty;
                                                                                n12 = 384;
                                                                                break block86;
                                                                            }
                                                                            if (($changed & 0x180) != 0) break block87;
                                                                            n13 = $dirty;
                                                                            n12 = $composer.changed((Object)modifier) ? 256 : 128;
                                                                        }
                                                                        $dirty = n13 | n12;
                                                                    }
                                                                    if ((n & 8) == 0) break block88;
                                                                    n11 = $dirty;
                                                                    n10 = 3072;
                                                                    break block89;
                                                                }
                                                                if (($changed & 0xC00) != 0) break block90;
                                                                n11 = $dirty;
                                                                n10 = $composer.changed(initialIndex) ? 2048 : 1024;
                                                            }
                                                            $dirty = n11 | n10;
                                                        }
                                                        if ((n & 0x10) == 0) break block91;
                                                        n9 = $dirty;
                                                        n8 = 24576;
                                                        break block92;
                                                    }
                                                    if (($changed & 0x6000) != 0) break block93;
                                                    n9 = $dirty;
                                                    n8 = $composer.changedInstance(onIndexChange) ? 16384 : 8192;
                                                }
                                                $dirty = n9 | n8;
                                            }
                                            if ((n & 0x20) == 0) break block94;
                                            n7 = $dirty;
                                            n6 = 196608;
                                            break block95;
                                        }
                                        if (($changed & 0x30000) != 0) break block96;
                                        n7 = $dirty;
                                        n6 = $composer.changed(active) ? 131072 : 65536;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x40) == 0) break block97;
                                n5 = $dirty;
                                n4 = 0x180000;
                                break block98;
                            }
                            if (($changed & 0x180000) != 0) break block99;
                            n5 = $dirty;
                            n4 = $composer.changedInstance(onFocusRequest) ? 0x100000 : 524288;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x80) == 0) break block100;
                    n3 = $dirty;
                    n2 = 0xC00000;
                    break block101;
                }
                if (($changed & 0xC00000) != 0) break block102;
                n3 = $dirty;
                n2 = $composer.changedInstance(onActivate) ? 0x800000 : 0x400000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Object object;
            Object object2;
            Object object3;
            Function1 function1;
            Object object4;
            Function2 function2;
            Object object5;
            Object object6;
            Composer $this$cache$iv;
            Object object7;
            Function1 value$iv;
            Function1 $this$cache$iv2;
            void this_$iv;
            Object object8;
            Object object9;
            Object object10;
            Constable constable;
            Object object11;
            MutableIntState value$iv2;
            Function1 value$iv3;
            Object it$iv;
            Composer $this$cache$iv3;
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 8) != 0) {
                initialIndex = 0;
            }
            if ((n & 0x10) != 0) {
                Object object12;
                $this$cache$iv3 = $composer;
                it$iv = $this$cache$iv3.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv3 = DesktopHeroBannerKt::DesktopHeroBanner$lambda$0$0;
                    $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                    object12 = value$iv3;
                } else {
                    object12 = it$iv;
                }
                scopeUpdateScope = (Function1)object12;
                onIndexChange = scopeUpdateScope;
            }
            if ((n & 0x20) != 0) {
                active = false;
            }
            if ((n & 0x40) != 0) {
                Object object13;
                $this$cache$iv3 = $composer;
                it$iv = $this$cache$iv3.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv3 = DesktopHeroBannerKt::DesktopHeroBanner$lambda$1$0;
                    $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                    object13 = value$iv3;
                } else {
                    object13 = it$iv;
                }
                scopeUpdateScope = (Function0)object13;
                onFocusRequest = scopeUpdateScope;
            }
            if ((n & 0x80) != 0) {
                Object object14;
                $this$cache$iv3 = $composer;
                it$iv = $this$cache$iv3.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv3 = DesktopHeroBannerKt::DesktopHeroBanner$lambda$2$0;
                    $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                    object14 = value$iv3;
                } else {
                    object14 = it$iv;
                }
                scopeUpdateScope = (Function2)object14;
                onActivate = scopeUpdateScope;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1779594123, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.DesktopHeroBanner (DesktopHeroBanner.kt:88)");
            }
            if (animes.isEmpty()) {
                scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopHeroBannerKt.DesktopHeroBanner$lambda$3(animes, onClick, modifier, initialIndex, onIndexChange, active, onFocusRequest, onActivate, $changed, n, arg_0, arg_1));
                    return;
                }
                return;
            }
            Composer $this$cache$iv4 = $composer;
            Object it$iv2 = $this$cache$iv4.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotIntStateKt.mutableIntStateOf((int)RangesKt.coerceIn((int)initialIndex, (int)0, (int)RangesKt.coerceAtLeast((int)(animes.size() - 1), (int)0)));
                $this$cache$iv4.updateRememberedValue((Object)value$iv2);
                object11 = value$iv2;
            } else {
                object11 = it$iv2;
            }
            $this$cache$iv3 = (MutableIntState)object11;
            MutableIntState index$delegate = $this$cache$iv3;
            Integer n14 = DesktopHeroBannerKt.DesktopHeroBanner$lambda$5((MutableIntState)$this$cache$iv3);
            $this$cache$iv4 = $composer;
            boolean invalid$iv = ($dirty & 0xE000) == 16384;
            it$iv2 = $this$cache$iv4.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                constable = n14;
                object10 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Function1<? super Integer, Unit>)onIndexChange, index$delegate, null){
                    private int label;
                    private /* synthetic */ Function1<Integer, Unit> $onIndexChange;
                    private /* synthetic */ MutableIntState $index$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$onIndexChange = var1_1;
                        this.$index$delegate = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.$onIndexChange.invoke((Object)Boxing.boxInt((int)DesktopHeroBannerKt.access$DesktopHeroBanner$lambda$5(this.$index$delegate)));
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
                n14 = constable;
                value$iv2 = object10;
                $this$cache$iv4.updateRememberedValue((Object)value$iv2);
                object9 = value$iv2;
            } else {
                object9 = it$iv2;
            }
            $this$cache$iv3 = (Function2)object9;
            EffectsKt.LaunchedEffect((Object)n14, (Function2)$this$cache$iv3, (Composer)$composer, (int)0);
            Composer $this$cache$iv5 = $composer;
            Object it$iv3 = $this$cache$iv5.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv5.updateRememberedValue((Object)value$iv2);
                object8 = value$iv2;
            } else {
                object8 = it$iv3;
            }
            $this$cache$iv4 = (MutableState)object8;
            MutableState pointerInside$delegate = $this$cache$iv4;
            $this$cache$iv5 = (CompositionLocal)KeyboardModeKt.getLocalKeyboardMode();
            $this$cache$iv4 = $composer;
            it$iv3 = $this$cache$iv4.consume((CompositionLocal)this_$iv);
            boolean keyboardMode = (Boolean)it$iv3;
            MutableState mutableState = pointerInside$delegate;
            State state2 = (State)mutableState;
            boolean hovered = (Boolean)state2.getValue() != false && !keyboardMode;
            Anime current = animes.get(RangesKt.coerceIn((int)DesktopHeroBannerKt.DesktopHeroBanner$lambda$5(index$delegate), (ClosedRange)((ClosedRange)CollectionsKt.getIndices((Collection)animes))));
            it$iv3 = $composer;
            boolean invalid$iv22 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance(animes);
            Object it$iv4 = $this$cache$iv2.rememberedValue();
            if (invalid$iv22 || it$iv4 == Composer.Companion.getEmpty()) {
                value$iv = arg_0 -> DesktopHeroBannerKt.DesktopHeroBanner$lambda$11$0(animes, index$delegate, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object7 = value$iv;
            } else {
                object7 = it$iv4;
            }
            Function1 move2 = $this$cache$iv2 = (Function1)object7;
            Composer invalid$iv22 = $composer;
            boolean invalid$iv3 = ($dirty & 0x70) == 32 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance(animes));
            Object it$iv5 = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                value$iv3 = () -> DesktopHeroBannerKt.DesktopHeroBanner$lambda$12$0(onClick, animes, index$delegate);
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                object6 = value$iv3;
            } else {
                object6 = it$iv5;
            }
            value$iv3 = (Function0)object6;
            Function0 enter = value$iv3;
            Comparable<Boolean> comparable = active;
            $this$cache$iv = $composer;
            invalid$iv3 = ($dirty & 0x70000) == 131072 | ($dirty & 0x1C00000) == 0x800000 | $composer.changed((Object)move2) | $composer.changed((Object)enter);
            it$iv5 = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                constable = comparable;
                object10 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(active, (Function2<? super Function1<? super Integer, Unit>, ? super Function0<Unit>, Unit>)onActivate, (Function1<? super Integer, Unit>)move2, (Function0<Unit>)enter, null){
                    private int label;
                    private /* synthetic */ boolean $active;
                    private /* synthetic */ Function2<Function1<? super Integer, Unit>, Function0<Unit>, Unit> $onActivate;
                    private /* synthetic */ Function1<Integer, Unit> $move;
                    private /* synthetic */ Function0<Unit> $enter;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$active = var1_1;
                        this.$onActivate = var2_2;
                        this.$move = var3_3;
                        this.$enter = $enter;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        if (this.$active) {
                            this.$onActivate.invoke(this.$move, this.$enter);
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
                };
                comparable = constable;
                value$iv3 = object10;
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                object5 = value$iv3;
            } else {
                object5 = it$iv5;
            }
            value$iv3 = (Function2)object5;
            EffectsKt.LaunchedEffect((Object)comparable, (Function2)value$iv3, (Composer)$composer, (int)(0xE & $dirty >> 15));
            Integer n15 = animes.size();
            Integer n16 = DesktopHeroBannerKt.DesktopHeroBanner$lambda$5(index$delegate);
            Boolean bl = hovered;
            $this$cache$iv = $composer;
            invalid$iv3 = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance(animes)) | $composer.changed(hovered);
            it$iv5 = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                Boolean bl2 = bl;
                object10 = n16;
                constable = n15;
                function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(animes, hovered, index$delegate, null){
                    private int label;
                    private /* synthetic */ List<Anime> $animes;
                    private /* synthetic */ boolean $hovered;
                    private /* synthetic */ MutableIntState $index$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$animes = var1_1;
                        this.$hovered = var2_2;
                        this.$index$delegate = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                if (this.$animes.size() <= 1 || this.$hovered) ** GOTO lbl13
                                this.label = 1;
                                if (DelayKt.delay((long)9000L, (Continuation)((Continuation)this)) == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl12
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)var1_1);
lbl12:
                                // 2 sources

                                DesktopHeroBannerKt.access$DesktopHeroBanner$lambda$6(this.$index$delegate, (DesktopHeroBannerKt.access$DesktopHeroBanner$lambda$5(this.$index$delegate) + 1) % this.$animes.size());
lbl13:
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
                n15 = constable;
                n16 = object10;
                bl = bl2;
                value$iv3 = function2;
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                object4 = value$iv3;
            } else {
                object4 = it$iv5;
            }
            value$iv3 = (Function2)object4;
            EffectsKt.LaunchedEffect((Object)n15, (Object)n16, (Object)bl, (Function2)value$iv3, (Composer)$composer, (int)0);
            Object object15 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)500.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)20.0f)))), (long)Color.Companion.getBlack-0d7_KjU(), null, (int)2, null);
            $this$cache$iv = $composer;
            it$iv5 = $this$cache$iv.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                constable = object15;
                object10 = InteractionSourceKt.MutableInteractionSource();
                object15 = constable;
                value$iv = object10;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function1 = value$iv;
            } else {
                function1 = value$iv;
            }
            value$iv3 = (MutableInteractionSource)function1;
            MutableInteractionSource mutableInteractionSource = value$iv3;
            Object v30 = null;
            boolean bl3 = false;
            Object v32 = null;
            Object v33 = null;
            $this$cache$iv = $composer;
            invalid$iv3 = ($dirty & 0x70) == 32 | $composer.changedInstance((Object)current);
            it$iv5 = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                object10 = mutableInteractionSource;
                constable = object15;
                Function0 function0 = () -> DesktopHeroBannerKt.DesktopHeroBanner$lambda$16$0(onClick, current);
                object15 = constable;
                mutableInteractionSource = object10;
                v30 = null;
                bl3 = false;
                v32 = null;
                v33 = null;
                value$iv3 = function0;
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                object3 = value$iv3;
            } else {
                object3 = it$iv5;
            }
            value$iv3 = (Function0)object3;
            Object object16 = ClickableKt.clickable-O2vRcR0$default((Modifier)object15, (MutableInteractionSource)mutableInteractionSource, v30, (boolean)bl3, v32, v33, (Function0)value$iv3, (int)28, null);
            int n17 = PointerEventType.Companion.getEnter-7fucELk();
            PointerEventPass pointerEventPass = null;
            $this$cache$iv = $composer;
            invalid$iv3 = ($dirty & 0x380000) == 0x100000;
            it$iv5 = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                int n18 = n17;
                constable = object16;
                function2 = (arg_0, arg_1) -> DesktopHeroBannerKt.DesktopHeroBanner$lambda$17$0(onFocusRequest, pointerInside$delegate, arg_0, arg_1);
                object16 = constable;
                n17 = n18;
                pointerEventPass = null;
                value$iv3 = function2;
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                object2 = value$iv3;
            } else {
                object2 = it$iv5;
            }
            value$iv3 = (Function2)object2;
            Object object17 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default((Modifier)object16, (int)n17, pointerEventPass, (Function2)value$iv3, (int)2, null);
            int n19 = PointerEventType.Companion.getExit-7fucELk();
            Object v41 = null;
            $this$cache$iv = $composer;
            it$iv5 = $this$cache$iv.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                int n20 = n19;
                constable = object17;
                function2 = (arg_0, arg_1) -> DesktopHeroBannerKt.DesktopHeroBanner$lambda$18$0(pointerInside$delegate, arg_0, arg_1);
                object17 = constable;
                n19 = n20;
                v41 = null;
                value$iv3 = function2;
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                object = value$iv3;
            } else {
                object = it$iv5;
            }
            value$iv3 = (Function2)object;
            value$iv3 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default((Modifier)object17, (int)n19, v41, (Function2)value$iv3, (int)2, null);
            Composer $composer$iv = $composer;
            $this$cache$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv, (boolean)false);
            pointerInside$delegate = measurePolicy$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope $this$DesktopHeroBanner_u24lambda_u2419 = (BoxScope)BoxScopeInstance.INSTANCE;
            TweenSpec compositeKeyHash$iv$iv22 = AnimationSpecKt.tween$default((int)500, (int)0, null, (int)6, null);
            localMap$iv$iv = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            CrossfadeKt.Crossfade((Object)current, (Modifier)localMap$iv$iv, (FiniteAnimationSpec)((FiniteAnimationSpec)compositeKeyHash$iv$iv22), (String)"heroImage", ComposableSingletons$DesktopHeroBannerKt.INSTANCE.getLambda$2113791494$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)28080, (int)0);
            TweenSpec tweenSpec = new Pair[4];
            compositeKeyHash$iv$iv22 = tweenSpec;
            tweenSpec[0] = TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.92f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            compositeKeyHash$iv$iv22[1] = TuplesKt.to((Object)Float.valueOf(0.45f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.62f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            compositeKeyHash$iv$iv22[2] = TuplesKt.to((Object)Float.valueOf(0.8f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            compositeKeyHash$iv$iv22[3] = TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU()));
            BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.horizontalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (Pair[])compositeKeyHash$iv$iv22, (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (Composer)$composer2, (int)6);
            Pair[] pairArray = new Pair[4];
            compositeKeyHash$iv$iv22 = pairArray;
            pairArray[0] = TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.35f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            compositeKeyHash$iv$iv22[1] = TuplesKt.to((Object)Float.valueOf(0.3f), (Object)Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU()));
            compositeKeyHash$iv$iv22[2] = TuplesKt.to((Object)Float.valueOf(0.65f), (Object)Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU()));
            compositeKeyHash$iv$iv22[3] = TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (Pair[])compositeKeyHash$iv$iv22, (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (Composer)$composer2, (int)6);
            compositeKeyHash$iv$iv22 = AnimationSpecKt.tween$default((int)500, (int)0, null, (int)6, null);
            localMap$iv$iv = SizeKt.fillMaxHeight$default((Modifier)$this$DesktopHeroBanner_u24lambda_u2419.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomStart()), (float)0.0f, (int)1, null);
            CrossfadeKt.Crossfade((Object)current, (Modifier)localMap$iv$iv, (FiniteAnimationSpec)((FiniteAnimationSpec)compositeKeyHash$iv$iv22), (String)"heroInfo", (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1515865923, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopHeroBannerKt.DesktopHeroBanner$lambda$19$0(onClick, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)28032, (int)0);
            if (animes.size() > 1) {
                void $composer3;
                void measurePolicy$iv$iv2;
                Function0 modifier$iv$iv2;
                void verticalAlignment$iv;
                void horizontalArrangement$iv;
                Function0 function02;
                Function0 function03;
                Function0 value$iv4;
                Function0 function04;
                BoxScope boxScope;
                Alignment alignment;
                Arrangement.Horizontal $this$cache$iv6;
                $composer2.startReplaceGroup(-1149850770);
                BoxScope boxScope2 = $this$DesktopHeroBanner_u24lambda_u2419;
                Alignment alignment2 = Alignment.Companion.getCenterStart();
                ImageVector imageVector = KeyboardArrowLeftKt.getKeyboardArrowLeft((Icons.AutoMirrored.Filled)Icons.AutoMirrored.Filled.INSTANCE);
                Object object18 = "Anterior";
                boolean bl4 = hovered;
                localMap$iv$iv = $composer2;
                boolean invalid$iv4 = ($dirty & 0x380000) == 0x100000 | $composer.changed((Object)move2);
                it$iv = $this$cache$iv6.rememberedValue();
                if (invalid$iv4 || it$iv == Composer.Companion.getEmpty()) {
                    invalid$iv4 = bl4;
                    it$iv = object18;
                    function0 = imageVector;
                    alignment = alignment2;
                    boxScope = boxScope2;
                    function04 = () -> DesktopHeroBannerKt.DesktopHeroBanner$lambda$19$1$0(onFocusRequest, move2);
                    boxScope2 = boxScope;
                    alignment2 = alignment;
                    imageVector = function0;
                    object18 = it$iv;
                    bl4 = invalid$iv4;
                    value$iv4 = function04;
                    $this$cache$iv6.updateRememberedValue((Object)value$iv4);
                    function03 = value$iv4;
                } else {
                    function03 = value$iv4;
                }
                value$iv4 = function03;
                DesktopHeroBannerKt.HeroArrow(boxScope2, alignment2, imageVector, (String)object18, bl4, (Function0<Unit>)value$iv4, (Composer)$composer2, 3126);
                BoxScope boxScope3 = $this$DesktopHeroBanner_u24lambda_u2419;
                Alignment alignment3 = Alignment.Companion.getCenterEnd();
                ImageVector imageVector2 = KeyboardArrowRightKt.getKeyboardArrowRight((Icons.AutoMirrored.Filled)Icons.AutoMirrored.Filled.INSTANCE);
                Object object19 = "Siguiente";
                boolean bl5 = hovered;
                $this$cache$iv6 = $composer2;
                invalid$iv4 = ($dirty & 0x380000) == 0x100000 | $composer.changed((Object)move2);
                it$iv = $this$cache$iv6.rememberedValue();
                if (invalid$iv4 || it$iv == Composer.Companion.getEmpty()) {
                    invalid$iv4 = bl5;
                    it$iv = object19;
                    function0 = imageVector2;
                    alignment = alignment3;
                    boxScope = boxScope3;
                    function04 = () -> DesktopHeroBannerKt.DesktopHeroBanner$lambda$19$2$0(onFocusRequest, move2);
                    boxScope3 = boxScope;
                    alignment3 = alignment;
                    imageVector2 = function0;
                    object19 = it$iv;
                    bl5 = invalid$iv4;
                    value$iv4 = function04;
                    $this$cache$iv6.updateRememberedValue((Object)value$iv4);
                    function02 = value$iv4;
                } else {
                    function02 = value$iv4;
                }
                value$iv4 = function02;
                DesktopHeroBannerKt.HeroArrow(boxScope3, alignment3, imageVector2, (String)object19, bl5, (Function0<Unit>)function02, (Composer)$composer2, 3126);
                value$iv4 = PaddingKt.padding-qDBjuR0$default((Modifier)$this$DesktopHeroBanner_u24lambda_u2419.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomEnd()), (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)40.0f), (float)Dp.constructor-impl((float)40.0f), (int)3, null);
                $this$cache$iv6 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                Alignment.Vertical invalid$iv32 = Alignment.Companion.getCenterVertically();
                void $composer$iv3 = $composer2;
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)54);
                void $composer$iv$iv2 = $composer$iv3;
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
                modifier$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv2 = $composer$iv$iv2;
                if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv2.startReusableNode();
                if ($composer$iv$iv$iv2.getInserting()) {
                    void factory$iv$iv$iv;
                    $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv4 = $composer$iv$iv$iv2;
                RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
                $composer3.startReplaceGroup(-1377482937);
                Iterable $this$forEachIndexed$iv = animes;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    Object object20;
                    MutableInteractionSource mutableInteractionSource2;
                    Object object21;
                    Modifier modifier2;
                    int n21;
                    if ((n21 = index$iv++) < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Anime cfr_ignored_1 = (Anime)item$iv;
                    int position = n21;
                    boolean selected = position == DesktopHeroBannerKt.DesktopHeroBanner$lambda$5(index$delegate);
                    Modifier modifier3 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)(selected ? Dp.constructor-impl((float)28.0f) : Dp.constructor-impl((float)10.0f)), (float)Dp.constructor-impl((float)4.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(selected ? 0.95f : 0.38f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
                    void $this$cache$iv7 = $composer3;
                    Object it$iv6 = $this$cache$iv7.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        modifier3 = modifier2 = modifier3;
                        MutableInteractionSource value$iv5 = InteractionSourceKt.MutableInteractionSource();
                        $this$cache$iv7.updateRememberedValue((Object)value$iv5);
                        object21 = value$iv5;
                    } else {
                        object21 = it$iv6;
                    }
                    MutableInteractionSource mutableInteractionSource3 = mutableInteractionSource2 = (MutableInteractionSource)object21;
                    Object v60 = null;
                    boolean bl6 = false;
                    Object v62 = null;
                    Object v63 = null;
                    $this$cache$iv7 = $composer3;
                    boolean invalid$iv5 = $composer3.changed(position);
                    it$iv6 = $this$cache$iv7.rememberedValue();
                    if (invalid$iv5 || it$iv6 == Composer.Companion.getEmpty()) {
                        MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                        modifier2 = modifier3;
                        Function0 function05 = () -> DesktopHeroBannerKt.DesktopHeroBanner$lambda$19$3$0$1$0(position, index$delegate);
                        modifier3 = modifier2;
                        mutableInteractionSource3 = mutableInteractionSource4;
                        v60 = null;
                        bl6 = false;
                        v62 = null;
                        v63 = null;
                        Function0 value$iv6 = function05;
                        $this$cache$iv7.updateRememberedValue((Object)value$iv6);
                        object20 = value$iv6;
                    } else {
                        object20 = it$iv6;
                    }
                    mutableInteractionSource2 = (Function0)object20;
                    BoxKt.Box((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)modifier3, (MutableInteractionSource)mutableInteractionSource3, v60, (boolean)bl6, v62, v63, (Function0)mutableInteractionSource2, (int)28, null), (Composer)$composer3, (int)0);
                }
                $composer3.endReplaceGroup();
                $composer$iv$iv$iv2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1148658169);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        if ((scopeUpdateScope = $composer.endRestartGroup()) != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            List<Anime> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopHeroBannerKt.DesktopHeroBanner$lambda$20(list, (Function1)var1_1, (Modifier)var2_2, (int)var3_3, onIndexChange, active, onFocusRequest, onActivate, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1019471962, startOffset=7994, endOffset=9754)
    private static final void HeroInfo(Anime anime, Function1<? super Anime, Unit> onClick, Composer $composer, int $changed) {
        void var2_2;
        $composer = $composer.startRestartGroup(1019471962);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Function0 function0;
            void $this$cache$iv;
            Object object;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1019471962, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HeroInfo (DesktopHeroBanner.kt:193)");
            }
            Modifier modifier = PaddingKt.padding-qDBjuR0$default((Modifier)SizeKt.widthIn-VpY3zN4$default((Modifier)SizeKt.fillMaxHeight$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)0.0f, (float)Dp.constructor-impl((float)640.0f), (int)1, null), (float)Dp.constructor-impl((float)48.0f), (float)0.0f, (float)Dp.constructor-impl((float)48.0f), (float)Dp.constructor-impl((float)44.0f), (int)2, null);
            Object object2 = Arrangement.INSTANCE.getBottom();
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv222 = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv222, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            object2 = anime.getName();
            Object compositeKeyHash$iv$iv22 = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getDisplaySmall();
            long l = TextUnitKt.getSp((int)46);
            long l2 = TextUnitKt.getSp((int)52);
            localMap$iv$iv222 = FontWeight.Companion.getExtraBold();
            $this$Layout_u24lambda_u240$iv$iv = TextShadow;
            $this$Layout_u24lambda_u240$iv$iv = TextStyle.copy-p1EtxEg$default((TextStyle)compositeKeyHash$iv$iv22, (long)0L, (long)l, (FontWeight)localMap$iv$iv222, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)$this$Layout_u24lambda_u240$iv$iv, null, (int)0, (int)0, (long)l2, null, null, null, (int)0, (int)0, null, (int)0xFDDFF9, null);
            long l3 = Color.Companion.getWhite-0d7_KjU();
            int localMap$iv$iv222 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-Nvy7gAk((String)object2, null, (long)l3, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)localMap$iv$iv222, (boolean)false, (int)2, (int)0, null, (TextStyle)$this$Layout_u24lambda_u240$iv$iv, (Composer)$composer2, (int)384, (int)24960, (int)110586);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)14.0f)), (Composer)$composer2, (int)6);
            DesktopHeroBannerKt.HeroMeta(anime, (Composer)$composer2, Anime.$stable | 0xE & $dirty);
            String string2 = anime.getOverview();
            if (string2 != null) {
                compositeKeyHash$iv$iv22 = string2;
                object2 = string2;
                object = !StringsKt.isBlank((CharSequence)string2) ? compositeKeyHash$iv$iv22 : null;
            } else {
                object = object2 = null;
            }
            if (object == null) {
                $composer2.startReplaceGroup(889969699);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(889969700);
                Object overview = object2;
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)14.0f)), (Composer)$composer2, (int)6);
                object2 = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getBodyLarge();
                long l4 = TextUnitKt.getSp((int)24);
                $this$Layout_u24lambda_u240$iv$iv = SoftShadow;
                TextStyle localMap$iv$iv222 = TextStyle.copy-p1EtxEg$default((TextStyle)object2, (long)0L, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)$this$Layout_u24lambda_u240$iv$iv, null, (int)0, (int)0, (long)l4, null, null, null, (int)0, (int)0, null, (int)0xFDDFFF, null);
                long l5 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.88f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                int n = TextOverflow.Companion.getEllipsis-gIe3tQ8();
                TextKt.Text-Nvy7gAk((String)overview, null, (long)l5, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)n, (boolean)false, (int)3, (int)0, null, (TextStyle)localMap$iv$iv222, (Composer)$composer2, (int)384, (int)24960, (int)110586);
                $composer2.endReplaceGroup();
            }
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f)), (Composer)$composer2, (int)6);
            $this$Layout_u24lambda_u240$iv$iv = $composer2;
            boolean invalid$iv = ($dirty & 0x70) == 32 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)anime));
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Function0 value$iv = () -> DesktopHeroBannerKt.HeroInfo$lambda$0$2$0(onClick, anime);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function0 = value$iv;
            } else {
                void var9_17;
                function0 = var9_17;
            }
            Function0 function03 = function0;
            ButtonKt.Button((Function0)function03, null, (boolean)false, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f))), (ButtonColors)ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, (Composer)$composer2, 24630, 12), null, null, (PaddingValues)PaddingKt.PaddingValues-YgX7TsA((float)Dp.constructor-impl((float)28.0f), (float)Dp.constructor-impl((float)14.0f)), null, ComposableSingletons$DesktopHeroBannerKt.INSTANCE.getLambda$1101259956$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)0x30C00000, (int)358);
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
            Anime anime2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopHeroBannerKt.HeroInfo$lambda$1(anime2, (Function1)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-605613596, startOffset=9776, endOffset=11026)
    private static final void HeroMeta(Anime anime, Composer $composer, int $changed) {
        block20: {
            block17: {
                block19: {
                    block18: {
                        block16: {
                            $composer = $composer.startRestartGroup(-605613596);
                            $dirty = $changed;
                            if (($changed & 6) == 0) {
                                $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) != false ? 4 : 2;
                            }
                            if (!$composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) break block17;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart((int)-605613596, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HeroMeta (DesktopHeroBanner.kt:243)");
                            }
                            if ((v0 = anime.getAired()) == null || (v0 = StringsKt.take((String)v0, (int)4)) == null) break block18;
                            var4_5 = v0;
                            text = v0;
                            if (v0.length() != 4) ** GOTO lbl-1000
                            $this$all$iv = (CharSequence)text;
                            for (text = 0; text < $this$all$iv.length(); ++text) {
                                $dirty = $this$all$iv.charAt(text);
                                if (Character.isDigit(var6_11)) continue;
                                v1 = false;
                                break block16;
                            }
                            v1 = true;
                        }
                        if (v1) {
                            v2 = true;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v2 = false;
                        }
                        v3 /* !! */  = v2 ? var4_5 : null;
                        break block19;
                    }
                    v3 /* !! */  = null;
                }
                year = v3 /* !! */ ;
                v4 = CollectionsKt.take((Iterable)anime.getGenres(), (int)3);
                v5 = "  \u00b7  ";
                v6 = null;
                v7 = null;
                v8 = 0;
                v9 = null;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    var6_12 = v5;
                    text = v4;
                    it$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, HeroMeta$lambda$1$0(java.lang.String ), (Ljava/lang/String;)Ljava/lang/CharSequence;)();
                    v4 = text;
                    v5 = var6_12;
                    v6 = null;
                    v7 = null;
                    v8 = 0;
                    v9 = null;
                    value$iv = it$iv;
                    $this$cache$iv.updateRememberedValue(value$iv);
                    v10 = value$iv;
                } else {
                    v10 = it$iv;
                }
                value$iv = (Function1)v10;
                genres = CollectionsKt.joinToString$default((Iterable)v4, (CharSequence)v5, v6, v7, (int)v8, v9, (Function1)value$iv, (int)30, null);
                value$iv = Alignment.Companion.getCenterVertically();
                var6_13 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
                it$iv = value$iv;
                $composer$iv = $composer;
                modifier$iv = (Modifier)Modifier.Companion;
                measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
                $composer$iv$iv = $composer$iv;
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                var10_22 = ComposeUiNode.Companion.getConstructor();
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
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv /* !! */ , (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv = $composer$iv$iv$iv;
                (RowScope)RowScopeInstance.INSTANCE;
                if (anime.getVoteAverage() > 0.0) {
                    $composer.startReplaceGroup(1048503598);
                    measurePolicy$iv$iv /* !! */  = StarKt.getStar((Icons.Rounded)Icons.Rounded.INSTANCE);
                    var27_23 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer, 6).getSecondary-0d7_KjU();
                    compositeKeyHash$iv$iv = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
                    IconKt.Icon-ww6aTOc((ImageVector)measurePolicy$iv$iv /* !! */ , null, (Modifier)compositeKeyHash$iv$iv, (long)var27_23, (Composer)$composer, (int)432, (int)0);
                    measurePolicy$iv$iv /* !! */  = String.valueOf((double)MathKt.roundToInt((double)(anime.getVoteAverage() * 10.0)) / 10.0);
                    var9_21 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer, 6).getTitleSmall(), (long)0L, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)DesktopHeroBannerKt.SoftShadow, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFDFFF, null);
                    var32_24 = Color.Companion.getWhite-0d7_KjU();
                    compositeKeyHash$iv$iv = FontWeight.Companion.getBold();
                    TextKt.Text-Nvy7gAk((String)measurePolicy$iv$iv /* !! */ , null, (long)var32_24, null, (long)0L, null, (FontWeight)compositeKeyHash$iv$iv, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)var9_21, (Composer)$composer, (int)0x180180, (int)0, (int)131002);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(1048922594);
                    $composer.endReplaceGroup();
                }
                v11 = new String[2];
                var9_21 = v11;
                v11[0] = var3_4;
                compositeKeyHash$iv$iv = var3_4 = genres;
                var4_5 = var9_21;
                measurePolicy$iv$iv = StringsKt.isBlank((CharSequence)((CharSequence)it)) == false;
                var4_5[1] = measurePolicy$iv$iv != false ? var3_4 : null;
                details = CollectionsKt.joinToString$default((Iterable)CollectionsKt.listOfNotNull((Object[])var9_21), (CharSequence)"   |   ", null, null, (int)0, null, null, (int)62, null);
                if (StringsKt.isBlank((CharSequence)details) == false) {
                    $composer.startReplaceGroup(1049079919);
                    var9_21 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer, 6).getTitleSmall(), (long)0L, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)DesktopHeroBannerKt.SoftShadow, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFDFFF, null);
                    var32_24 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.82f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                    var8_20 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
                    TextKt.Text-Nvy7gAk((String)details, null, (long)var32_24, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)var8_20, (boolean)false, (int)1, (int)0, null, (TextStyle)var9_21, (Composer)$composer, (int)384, (int)24960, (int)110586);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(1049354114);
                    $composer.endReplaceGroup();
                }
                $composer$iv$iv$iv.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block20;
            }
            $composer.skipToGroupEnd();
        }
        v12 = var1_1.endRestartGroup();
        if (v12 != null) {
            v12.updateScope((Function2)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, HeroMeta$lambda$3(com.darkdeveloper.kawaiianimes.domain.model.Anime int androidx.compose.runtime.Composer int ), (Landroidx/compose/runtime/Composer;Ljava/lang/Integer;)Lkotlin/Unit;)((Anime)var0, (int)var2_2));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1845592746, startOffset=11048, endOffset=11740)
    private static final void HeroImage(Anime anime, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(1845592746);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            void var3_4;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Modifier it2;
            Object object;
            Alignment $this$cache$iv;
            void this_$iv;
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1845592746, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HeroImage (DesktopHeroBanner.kt:270)");
            }
            if ((string2 = anime.getBanner()) == null) {
                string2 = anime.getPoster();
            }
            String path = string2;
            CompositionLocal compositionLocal = (CompositionLocal)LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
            Composer composer = $composer;
            Object object2 = composer.consume((CompositionLocal)this_$iv);
            PlatformContext context = (PlatformContext)object2;
            Composer composer2 = $composer;
            boolean invalid$iv2 = $composer.changed((Object)path);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                String string3;
                Object object3 = new ImageRequest.Builder(context);
                String string4 = path;
                if (string4 != null) {
                    void it2;
                    String invalid$iv2 = string4;
                    path = object3;
                    string3 = "https://image.tmdb.org/t/p/w780" + (String)it2;
                    object3 = path;
                } else {
                    string3 = null;
                }
                ImageRequest value$iv = ImageRequests_nonAndroidKt.crossfade((ImageRequest.Builder)object3.data(string3).size(Size.ORIGINAL), (int)350).build();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Modifier request2 = it2 = (Modifier)object;
            Modifier modifier = new Color[2];
            it2 = modifier;
            modifier[0] = Color.box-impl((long)ColorKt.Color((long)4279505948L));
            it2[1] = Color.box-impl((long)ColorKt.Color((long)4278913808L));
            it2 = BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])it2), (long)0L, (long)0L, (int)0, (int)14, null), null, (float)0.0f, (int)6, null);
            Composer $composer$iv = $composer;
            $this$cache$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv, (boolean)false);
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
            String string5 = anime.getName();
            ContentScale contentScale = ContentScale.Companion.getCrop();
            Modifier modifier2 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            SingletonAsyncImageKt.AsyncImage-10Xjiaw((Object)request2, (String)string5, (Modifier)modifier2, null, null, null, (ContentScale)contentScale, (float)0.0f, null, (int)0, (boolean)false, (Composer)var3_4, (int)0x180180, (int)0, (int)1976);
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
            Anime anime2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopHeroBannerKt.HeroImage$lambda$2(anime2, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1831457813, startOffset=11762, endOffset=12804)
    private static final void HeroArrow(BoxScope $this$HeroArrow, Alignment alignment, ImageVector icon, String description, boolean emphasized, Function0<Unit> onClick, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-1831457813);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$HeroArrow) ? 4 : 2;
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
            $dirty |= $composer.changed(emphasized) ? 16384 : 8192;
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
            MutableInteractionSource mutableInteractionSource;
            Object object;
            Function1 value$iv;
            Composer $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1831457813, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HeroArrow (DesktopHeroBanner.kt:301)");
            }
            State progress$delegate = AnimateAsStateKt.animateFloatAsState((float)(emphasized ? 1.0f : 0.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)350, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"heroArrow", null, (Composer)$composer, (int)3072, (int)20);
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)PaddingKt.padding-VpY3zN4$default((Modifier)$this$HeroArrow.align((Modifier)Modifier.Companion, alignment), (float)Dp.constructor-impl((float)16.0f), (float)0.0f, (int)2, null), (float)Dp.constructor-impl((float)48.0f));
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed((Object)progress$delegate);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                modifier = invalid$iv = modifier;
                value$iv = arg_0 -> DesktopHeroBannerKt.HeroArrow$lambda$1$0(progress$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            value$iv = (Function1)object;
            Modifier modifier2 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier, (Function1)value$iv), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.45f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv = modifier2;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                mutableInteractionSource = value$iv;
            } else {
                mutableInteractionSource = value$iv;
            }
            value$iv = mutableInteractionSource;
            value$iv = ClickableKt.clickable-O2vRcR0$default((Modifier)modifier2, (MutableInteractionSource)value$iv, null, (boolean)false, null, null, onClick, (int)28, null);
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
            composer = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)30.0f));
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopHeroBannerKt.HeroArrow$lambda$4(boxScope, (Alignment)var1_1, (ImageVector)var2_2, (String)var3_3, emphasized, onClick, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final int DesktopHeroBanner$lambda$5(MutableIntState $index$delegate) {
        MutableIntState mutableIntState = (IntState)$index$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopHeroBanner$lambda$6(MutableIntState $index$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    private static final boolean DesktopHeroBanner$lambda$9(MutableState<Boolean> $pointerInside$delegate) {
        State state2 = (State)$pointerInside$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopHeroBanner$lambda$10(MutableState<Boolean> $pointerInside$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final float HeroArrow$lambda$0(State<Float> $progress$delegate) {
        State<Float> state2 = $progress$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final Unit DesktopHeroBanner$lambda$0$0(int it) {
        return Unit.INSTANCE;
    }

    private static final Unit DesktopHeroBanner$lambda$1$0() {
        return Unit.INSTANCE;
    }

    private static final Unit DesktopHeroBanner$lambda$2$0(Function1 function1, Function0 function0) {
        Intrinsics.checkNotNullParameter((Object)function1, (String)"<unused var>");
        Intrinsics.checkNotNullParameter((Object)function0, (String)"<unused var>");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopHeroBanner$lambda$3(List $animes, Function1 $onClick, Modifier $modifier, int $initialIndex, Function1 $onIndexChange, boolean $active, Function0 $onFocusRequest, Function2 $onActivate, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopHeroBannerKt.DesktopHeroBanner($animes, (Function1<? super Anime, Unit>)var1_1, (Modifier)var2_2, (int)var3_3, (Function1<? super Integer, Unit>)$onIndexChange, $active, (Function0<Unit>)$onFocusRequest, (Function2<? super Function1<? super Integer, Unit>, ? super Function0<Unit>, Unit>)$onActivate, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopHeroBanner$lambda$11$0(List $animes, MutableIntState $index$delegate, int direction) {
        List list;
        void var2_2;
        MutableIntState mutableIntState = $index$delegate;
        DesktopHeroBannerKt.DesktopHeroBanner$lambda$6(mutableIntState, (DesktopHeroBannerKt.DesktopHeroBanner$lambda$5(mutableIntState) + var2_2 + $animes.size()) % list.size());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopHeroBanner$lambda$12$0(Function1 $onClick, List $animes, MutableIntState $index$delegate) {
        void var1_1;
        void var2_2;
        $onClick.invoke($animes.get(RangesKt.coerceIn((int)DesktopHeroBannerKt.DesktopHeroBanner$lambda$5((MutableIntState)var2_2), (ClosedRange)((ClosedRange)CollectionsKt.getIndices((Collection)((Collection)var1_1))))));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopHeroBanner$lambda$16$0(Function1 $onClick, Anime $current) {
        void var1_1;
        $onClick.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopHeroBanner$lambda$17$0(Function0 $onFocusRequest, MutableState $pointerInside$delegate, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        Function0 function0;
        void var1_1;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)$this$onPointerEvent, (String)"$this$onPointerEvent");
        Intrinsics.checkNotNullParameter((Object)var3_3, (String)"it");
        DesktopHeroBannerKt.DesktopHeroBanner$lambda$10((MutableState<Boolean>)var1_1, true);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopHeroBanner$lambda$18$0(MutableState $pointerInside$delegate, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        MutableState mutableState;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$onPointerEvent, (String)"$this$onPointerEvent");
        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
        DesktopHeroBannerKt.DesktopHeroBanner$lambda$10((MutableState<Boolean>)mutableState, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1515865923, startOffset=6617, endOffset=6692)
    private static final Unit DesktopHeroBanner$lambda$19$0(Function1 $onClick, Anime anime, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            void var3_3;
            $dirty |= ((var3_3 & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Function1 function1;
            void var1_1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1515865923, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.DesktopHeroBanner.<anonymous>.<anonymous> (DesktopHeroBanner.kt:160)");
            }
            DesktopHeroBannerKt.HeroInfo((Anime)var1_1, (Function1<? super Anime, Unit>)function1, $composer, Anime.$stable | 0xE & $dirty);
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
    private static final Unit DesktopHeroBanner$lambda$19$1$0(Function0 $onFocusRequest, Function1 $move) {
        void var1_1;
        $onFocusRequest.invoke();
        var1_1.invoke((Object)-1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopHeroBanner$lambda$19$2$0(Function0 $onFocusRequest, Function1 $move) {
        void var1_1;
        $onFocusRequest.invoke();
        var1_1.invoke((Object)1);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopHeroBanner$lambda$19$3$0$1$0(int $position, MutableIntState $index$delegate) {
        int n;
        DesktopHeroBannerKt.DesktopHeroBanner$lambda$6($index$delegate, n);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopHeroBanner$lambda$20(List $animes, Function1 $onClick, Modifier $modifier, int $initialIndex, Function1 $onIndexChange, boolean $active, Function0 $onFocusRequest, Function2 $onActivate, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopHeroBannerKt.DesktopHeroBanner($animes, (Function1<? super Anime, Unit>)var1_1, (Modifier)var2_2, (int)var3_3, (Function1<? super Integer, Unit>)$onIndexChange, $active, (Function0<Unit>)$onFocusRequest, (Function2<? super Function1<? super Integer, Unit>, ? super Function0<Unit>, Unit>)$onActivate, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroInfo$lambda$0$2$0(Function1 $onClick, Anime $anime) {
        void var1_1;
        $onClick.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroInfo$lambda$1(Anime $anime, Function1 $onClick, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        DesktopHeroBannerKt.HeroInfo($anime, (Function1<? super Anime, Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    private static final CharSequence HeroMeta$lambda$1$0(String it) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return GenreUtilsKt.genreDisplayName(string2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroMeta$lambda$3(Anime $anime, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        DesktopHeroBannerKt.HeroMeta($anime, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroImage$lambda$2(Anime $anime, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        DesktopHeroBannerKt.HeroImage($anime, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroArrow$lambda$1$0(State $progress$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(0.18f + 0.82f * DesktopHeroBannerKt.HeroArrow$lambda$0((State<Float>)$progress$delegate));
        $this$graphicsLayer.setScaleX(0.9f + 0.1f * DesktopHeroBannerKt.HeroArrow$lambda$0((State<Float>)$progress$delegate));
        var1_1.setScaleY(0.9f + 0.1f * DesktopHeroBannerKt.HeroArrow$lambda$0((State<Float>)state2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroArrow$lambda$4(BoxScope $this_HeroArrow, Alignment $alignment, ImageVector $icon, String $description, boolean $emphasized, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopHeroBannerKt.HeroArrow($this_HeroArrow, (Alignment)var1_1, (ImageVector)var2_2, (String)var3_3, $emphasized, (Function0<Unit>)$onClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$HeroImage(Anime anime, Composer $composer, int $changed) {
        void var2_2;
        void var1_1;
        DesktopHeroBannerKt.HeroImage(anime, (Composer)var1_1, (int)var2_2);
    }

    public static final /* synthetic */ int access$DesktopHeroBanner$lambda$5(MutableIntState $index$delegate) {
        return DesktopHeroBannerKt.DesktopHeroBanner$lambda$5($index$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopHeroBanner$lambda$6(MutableIntState $index$delegate, int n) {
        void var1_1;
        DesktopHeroBannerKt.DesktopHeroBanner$lambda$6($index$delegate, (int)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    static {
        void var2_1;
        void var0;
        long v1$iv$iv = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv = Float.floatToRawIntBits(4.0f);
        TextShadow = new Shadow(Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.92f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 26.0f, null);
        v1$iv$iv = Float.floatToRawIntBits(0.0f);
        v2$iv$iv = Float.floatToRawIntBits(2.0f);
        SoftShadow = new Shadow(Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), Offset.constructor-impl((long)(var0 << 32 | var2_1 & 0xFFFFFFFFL)), 14.0f, null);
    }
}

