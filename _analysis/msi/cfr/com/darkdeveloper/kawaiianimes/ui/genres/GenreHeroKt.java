/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.core.Animatable
 *  androidx.compose.animation.core.AnimatableKt
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.AnimationVector1D
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.BoxWithConstraintsKt
 *  androidx.compose.foundation.layout.BoxWithConstraintsScope
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.OffsetKt
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$AutoMirrored$Rounded
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.automirrored.rounded.ArrowBackKt
 *  androidx.compose.material.icons.rounded.StarKt
 *  androidx.compose.material3.IconKt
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
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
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
 *  androidx.compose.ui.draw.ShadowKt
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shadow
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.drawscope.DrawStyle
 *  androidx.compose.ui.graphics.drawscope.Stroke
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.ContentScale
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.DpKt
 *  androidx.compose.ui.unit.TextUnitKt
 *  coil3.PlatformContext
 *  coil3.compose.LocalPlatformContext_nonAndroidKt
 *  coil3.compose.SingletonAsyncImageKt
 *  coil3.request.ImageRequest
 *  coil3.request.ImageRequest$Builder
 *  coil3.request.ImageRequests_nonAndroidKt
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
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 */
package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.ArrowBackKt;
import androidx.compose.material.icons.rounded.StarKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.TextUnitKt;
import coil3.PlatformContext;
import coil3.compose.LocalPlatformContext_nonAndroidKt;
import coil3.compose.SingletonAsyncImageKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_nonAndroidKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenControlsKt;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreHeroStats;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreTileKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000h\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\u001as\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0001b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u00a2\u0006\u0002\u0010\u0019\u001aM\u0010\u001e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u00a2\u0006\u0002\u0010 \u001a'\u0010!\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u00a2\u0006\u0002\u0010\"\u001aU\u0010#\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u00a2\u0006\u0002\u0010$\u001a'\u0010%\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u00a2\u0006\u0002\u0010&\u001a9\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u0011H\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u00a2\u0006\u0002\u0010+\u001a7\u0010,\u001a\u00020\t2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u00a2\u0006\u0002\u0010.\u001a\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u00100\u001a\u00020\u000fH\u0000\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0010\u00101\u001a\u000202X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u00103\"\u0010\u00104\u001a\u000202X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u00103\"\u000e\u00105\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000\"\u0010\u00106\u001a\u000202X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u00103\"\u0010\u00107\u001a\u000202X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u00103\"\u0010\u00108\u001a\u000202X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u00103\"\u0010\u00109\u001a\u000202X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u00103\"\u000e\u0010:\u001a\u00020\u000fX\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010;\u001a\u00020\u000fX\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010<\u001a\u00020=X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006>\u00b2\u0006\n\u0010?\u001a\u00020\u0007X\u008a\u0084\u0002"}, d2={"PageColor", "Landroidx/compose/ui/graphics/Color;", "J", "PosterShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "POSTER_ROTATIONS", "", "", "GenreHero", "", "name", "", "stats", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats;", "visibleCount", "", "loading", "", "colors", "Lkotlin/Pair;", "collapsed", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats;IZLkotlin/Pair;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "CompactBar", "total", "(Ljava/lang/String;IILkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "Watermark", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "HeroText", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats;IZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "StatRow", "(Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats;Landroidx/compose/runtime/Composer;I)V", "StatPill", "value", "label", "star", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "PosterFan", "posters", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "rotationsFor", "count", "HERO_HEIGHT", "Landroidx/compose/ui/unit/Dp;", "F", "COMPACT_HEIGHT", "COMPACT_SHOW_BELOW", "POSTERS_MIN_WIDTH", "POSTER_WIDTH", "POSTER_HEIGHT", "POSTER_STEP", "TEXT_IN_MS", "POSTER_IN_MS", "POSTER_STAGGER_MS", "", "KawaiiAnimesKMP:composeApp", "progress"})
@SourceDebugExtension(value={"SMAP\nGenreHero.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenreHero.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 12 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 13 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 14 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 15 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,270:1\n30#2:271\n30#2:275\n30#2:367\n53#3,3:272\n53#3,3:276\n53#3,3:368\n142#4:279\n142#4:280\n142#4:313\n142#4:326\n142#4:365\n142#4:366\n142#4:371\n142#4:372\n142#4:377\n142#4:416\n142#4:417\n142#4:418\n142#4:447\n142#4:461\n142#4:520\n142#4:521\n142#4:608\n142#4:619\n142#4:620\n142#4:621\n142#4:622\n142#4:623\n142#4:624\n142#4:625\n99#5,6:281\n106#5:312\n99#5:378\n95#5,10:379\n106#5:415\n99#5,6:419\n106#5:451\n81#6,6:287\n88#6,6:302\n96#6:311\n81#6,6:343\n88#6,6:358\n96#6:375\n81#6,6:389\n88#6,6:404\n96#6:414\n81#6,6:425\n88#6,6:440\n96#6:450\n81#6,6:471\n88#6,6:486\n96#6:525\n81#6,6:544\n88#6,6:559\n96#6:568\n81#6,6:586\n88#6,6:601\n96#6:611\n402#7,9:293\n411#7,3:308\n402#7,9:349\n411#7:364\n412#7,2:373\n402#7,9:395\n411#7:410\n412#7,2:412\n402#7,9:431\n411#7:446\n412#7,2:448\n402#7,9:477\n411#7:492\n412#7,2:523\n402#7,9:550\n411#7,3:565\n402#7,9:592\n411#7:607\n412#7,2:609\n1047#8,6:314\n1047#8,6:320\n1047#8,6:327\n1047#8,6:453\n1047#8,6:495\n1047#8,6:501\n1047#8,6:507\n1047#8,6:514\n1047#8,6:528\n1047#8,6:570\n1047#8,6:613\n87#9:333\n84#9,9:334\n94#9:376\n1#10:411\n75#11:452\n85#12:459\n61#12:460\n85#12:513\n70#13:462\n68#13,8:463\n77#13:526\n70#13:534\n67#13,9:535\n77#13:569\n70#13:576\n67#13,9:577\n77#13:612\n2208#14,2:493\n2210#14:522\n85#15:527\n*S KotlinDebug\n*F\n+ 1 GenreHero.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroKt\n*L\n83#1:271\n84#1:275\n169#1:367\n83#1:272,3\n84#1:276,3\n169#1:368,3\n116#1:279\n117#1:280\n143#1:313\n153#1:326\n160#1:365\n162#1:366\n171#1:371\n183#1:372\n191#1:377\n204#1:416\n205#1:417\n206#1:418\n209#1:447\n220#1:461\n243#1:520\n245#1:521\n98#1:608\n58#1:619\n260#1:620\n261#1:621\n263#1:622\n264#1:623\n265#1:624\n266#1:625\n115#1:281,6\n115#1:312\n191#1:378\n191#1:379,10\n191#1:415\n200#1:419,6\n200#1:451\n115#1:287,6\n115#1:302,6\n115#1:311\n151#1:343,6\n151#1:358,6\n151#1:375\n191#1:389,6\n191#1:404,6\n191#1:414\n200#1:425,6\n200#1:440,6\n200#1:450\n220#1:471,6\n220#1:486,6\n220#1:525\n86#1:544,6\n86#1:559,6\n86#1:568\n95#1:586,6\n95#1:601,6\n95#1:611\n115#1:293,9\n115#1:308,3\n151#1:349,9\n151#1:364\n151#1:373,2\n191#1:395,9\n191#1:410\n191#1:412,2\n200#1:431,9\n200#1:446\n200#1:448,2\n220#1:477,9\n220#1:492\n220#1:523,2\n86#1:550,9\n86#1:565,3\n95#1:592,9\n95#1:607\n95#1:609,2\n149#1:314,6\n150#1:320,6\n154#1:327,6\n219#1:453,6\n222#1:495,6\n223#1:501,6\n227#1:507,6\n238#1:514,6\n86#1:528,6\n95#1:570,6\n107#1:613,6\n151#1:333\n151#1:334,9\n151#1:376\n217#1:452\n220#1:459\n220#1:460\n236#1:513\n220#1:462\n220#1:463,8\n220#1:526\n86#1:534\n86#1:535,9\n86#1:569\n95#1:576\n95#1:577,9\n95#1:612\n221#1:493,2\n221#1:522\n73#1:527\n*E\n"})
public final class GenreHeroKt {
    private static final long PageColor = ColorKt.Color((long)4278782220L);
    private static final RoundedCornerShape PosterShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)14.0f));
    private static final List<Float> POSTER_ROTATIONS;
    private static final float HERO_HEIGHT;
    private static final float COMPACT_HEIGHT;
    private static final float COMPACT_SHOW_BELOW = 0.98f;
    private static final float POSTERS_MIN_WIDTH;
    private static final float POSTER_WIDTH;
    private static final float POSTER_HEIGHT;
    private static final float POSTER_STEP;
    private static final int TEXT_IN_MS = 450;
    private static final int POSTER_IN_MS = 520;
    private static final long POSTER_STAGGER_MS = 90L;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-732190983, startOffset=2694, endOffset=4788)
    public static final void GenreHero(String name, GenreHeroStats stats, int visibleCount, boolean loading, Pair<Color, Color> colors, boolean collapsed, Function0<Unit> onBack, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block19: {
            int n2;
            int n3;
            block18: {
                block17: {
                    Intrinsics.checkNotNullParameter((Object)name, (String)"name");
                    Intrinsics.checkNotNullParameter((Object)stats, (String)"stats");
                    Intrinsics.checkNotNullParameter(colors, (String)"colors");
                    Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
                    $composer = $composer.startRestartGroup(-732190983);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)name) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)stats) : $composer.changedInstance((Object)stats)) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed(visibleCount) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changed(loading) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changed(colors) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty |= $composer.changed(collapsed) ? 131072 : 65536;
                    }
                    if (($changed & 0x180000) == 0) {
                        $dirty |= $composer.changedInstance(onBack) ? 0x100000 : 524288;
                    }
                    if ((n & 0x80) == 0) break block17;
                    n3 = $dirty;
                    n2 = 0xC00000;
                    break block18;
                }
                if (($changed & 0xC00000) != 0) break block19;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 0x800000 : 0x400000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            if ((n & 0x80) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-732190983, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.GenreHero (GenreHero.kt:70)");
            }
            long start2 = ((Color)colors.component1()).unbox-impl();
            long end = ((Color)colors.component2()).unbox-impl();
            State progress$delegate = AnimateAsStateKt.animateFloatAsState((float)(collapsed ? 0.0f : 1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"heroProgress", null, (Composer)$composer, (int)3072, (int)20);
            Object[] objectArray = new Color[2];
            Object[] objectArray2 = objectArray;
            objectArray[0] = Color.box-impl((long)start2);
            objectArray2[1] = Color.box-impl((long)end);
            Modifier modifier2 = BackgroundKt.background$default((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)DpKt.lerp-Md-fbLM((float)COMPACT_HEIGHT, (float)HERO_HEIGHT, (float)GenreHeroKt.GenreHero$lambda$0((State<Float>)progress$delegate))), (Brush)Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (long)0L, (long)0L, (int)0, (int)14, null), null, (float)0.0f, (int)6, null);
            Color[] colorArray = new Color[2];
            objectArray2 = colorArray;
            colorArray[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.22f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            objectArray2[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            long v1$iv$iv = Float.floatToRawIntBits(2200.0f);
            long v2$iv$iv = Float.floatToRawIntBits(60.0f);
            Modifier modifier3 = BackgroundKt.background$default((Modifier)modifier2, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)1100.0f, (int)0, (int)8, null), null, (float)0.0f, (int)6, null);
            Color[] colorArray2 = new Color[2];
            objectArray2 = colorArray2;
            colorArray2[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.45f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            objectArray2[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            v1$iv$iv = Float.floatToRawIntBits(0.0f);
            v2$iv$iv = Float.floatToRawIntBits(560.0f);
            BoxWithConstraintsKt.BoxWithConstraints((Modifier)BackgroundKt.background$default((Modifier)modifier3, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)900.0f, (int)0, (int)8, null), null, (float)0.0f, (int)6, null), null, (boolean)false, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1267204401, (boolean)true, (arg_0, arg_1, arg_2) -> GenreHeroKt.GenreHero$lambda$1(progress$delegate, stats, name, visibleCount, onBack, loading, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)3072, (int)6);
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> GenreHeroKt.GenreHero$lambda$2(string2, (GenreHeroStats)var1_1, (int)var2_2, (boolean)var3_3, colors, collapsed, onBack, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=322028055, startOffset=4810, endOffset=5536)
    private static final void CompactBar(String name, int visibleCount, int total, Function0<Unit> onBack, Modifier modifier, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(322028055);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)name) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(visibleCount) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(total) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changed((Object)modifier) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)322028055, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.CompactBar (GenreHero.kt:113)");
            }
            Modifier modifier2 = PaddingKt.padding-VpY3zN4$default((Modifier)modifier, (float)Dp.constructor-impl((float)36.0f), (float)0.0f, (int)2, null);
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)16.0f));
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
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            horizontal = ArrowBackKt.getArrowBack((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE);
            DesktopScreenControlsKt.ControlChip-RFMEUTM("G\u00e9neros", onBack, null, (ImageVector)horizontal, null, false, 0L, (Composer)$composer2, 6 | 0x70 & $dirty >> 6, 116);
            TextKt.Text-Nvy7gAk((String)name, null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)26), null, (FontWeight)FontWeight.Companion.getExtraBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)24576, (int)245674);
            TextKt.Text-Nvy7gAk((String)(visibleCount == total ? GenreTileKt.countLabel(total) : visibleCount + " de " + GenreTileKt.countLabel(total)), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.75f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)262122);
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> GenreHeroKt.CompactBar$lambda$1(string2, (int)var1_1, (int)var2_2, (Function0)var3_3, modifier, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-219280764, startOffset=5558, endOffset=5993)
    private static final void Watermark(String name, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(-219280764);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)name) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-219280764, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.Watermark (GenreHero.kt:130)");
            }
            String string2 = name.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toUpperCase(...)");
            String string3 = string2;
            TextStyle textStyle = new TextStyle(Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), TextUnitKt.getSp((int)150), FontWeight.Companion.getBlack(), null, null, null, null, 0L, null, null, null, 0L, null, null, (DrawStyle)new Stroke(3.0f, 0.0f, 0, 0, null, 30, null), 0, 0, 0L, null, null, null, 0, 0, null, 0xFFBFF8, null);
            int n = TextOverflow.Companion.getClip-gIe3tQ8();
            Modifier modifier = OffsetKt.offset-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)-12.0f), (float)Dp.constructor-impl((float)70.0f));
            TextKt.Text-Nvy7gAk((String)string3, (Modifier)modifier, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)n, (boolean)false, (int)1, (int)0, null, (TextStyle)textStyle, (Composer)$composer, (int)48, (int)28032, (int)102396);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            String string4;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> GenreHeroKt.Watermark$lambda$0(string4, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1098723407, startOffset=6015, endOffset=7649)
    private static final void HeroText(String name, GenreHeroStats stats, int visibleCount, boolean loading, Function0<Unit> onBack, Modifier modifier, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(1098723407);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)name) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)stats) : $composer.changedInstance((Object)stats)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(visibleCount) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(loading) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changed((Object)modifier) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Function2 function2;
            Function2 function22;
            Function2 value$iv;
            Object object;
            Composer $this$cache$iv;
            Object it$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1098723407, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.HeroText (GenreHero.kt:147)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                Animatable value$iv2 = AnimatableKt.Animatable$default((float)0.0f, (float)0.0f, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv;
            }
            it$iv = (Animatable)object;
            Animatable entrance = it$iv;
            Object object2 = Unit.INSTANCE;
            $this$cache$iv = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)entrance);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                it$iv = object2;
                object2 = it$iv;
                value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Animatable<Float, AnimationVector1D>)entrance, null){
                    private int label;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $entrance;
                    {
                        void var2_2;
                        void var1_1;
                        this.$entrance = var1_1;
                        super(2, (Continuation)var2_2);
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
                                if (Animatable.animateTo$default(this.$entrance, (Object)Boxing.boxFloat((float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)450, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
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
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function22 = value$iv;
            } else {
                function22 = value$iv;
            }
            value$iv = function22;
            EffectsKt.LaunchedEffect((Object)object2, (Function2)value$iv, (Composer)$composer, (int)6);
            Object object3 = PaddingKt.padding-qDBjuR0$default((Modifier)modifier, (float)Dp.constructor-impl((float)36.0f), (float)0.0f, (float)Dp.constructor-impl((float)24.0f), (float)0.0f, (int)10, null);
            $this$cache$iv = $composer;
            invalid$iv = $composer.changedInstance((Object)entrance);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                it$iv = object3;
                object3 = it$iv;
                value$iv = arg_0 -> GenreHeroKt.HeroText$lambda$2$0(entrance, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function2 = value$iv;
            } else {
                function2 = value$iv;
            }
            value$iv = (Function1)function2;
            value$iv = GraphicsLayerModifierKt.graphicsLayer((Modifier)object3, (Function1)value$iv);
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            verticalArrangement$iv = measurePolicy$iv;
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
            ImageVector imageVector = ArrowBackKt.getArrowBack((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE);
            DesktopScreenControlsKt.ControlChip-RFMEUTM("G\u00e9neros", onBack, null, imageVector, null, false, 0L, (Composer)$composer2, 6 | 0x70 & $dirty >> 9, 116);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)22.0f)), (Composer)$composer2, (int)6);
            TextKt.Text-Nvy7gAk((String)"G\u00c9NERO", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)TextUnitKt.getSp((int)3), null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x6186186, (int)0, (int)261802);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer2, (int)6);
            long v1$iv$iv = Float.floatToRawIntBits(0.0f);
            long v2$iv$iv = Float.floatToRawIntBits(4.0f);
            TextKt.Text-Nvy7gAk((String)name, null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)54), null, (FontWeight)FontWeight.Companion.getBlack(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, (TextStyle)new TextStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, new Shadow(Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.45f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 16.0f, null), null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFDFFF, null), (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)0xC06000, (int)114602);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)10.0f)), (Composer)$composer2, (int)6);
            TextKt.Text-Nvy7gAk((String)(loading ? "Cargando\u2026" : (visibleCount == stats.getTotal() ? GenreTileKt.countLabel(stats.getTotal()) : visibleCount + " de " + GenreTileKt.countLabel(stats.getTotal()))), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)15), null, (FontWeight)FontWeight.Companion.getMedium(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262058);
            if (!loading) {
                $composer2.startReplaceGroup(-253604308);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)14.0f)), (Composer)$composer2, (int)6);
                GenreHeroKt.StatRow(stats, (Composer)$composer2, GenreHeroStats.$stable | 0xE & $dirty >> 3);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-253526467);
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> GenreHeroKt.HeroText$lambda$4(string2, (GenreHeroStats)var1_1, (int)var2_2, (boolean)var3_3, onBack, modifier, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-189343693, startOffset=7671, endOffset=8087)
    private static final void StatRow(GenreHeroStats stats, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(-189343693);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)stats) : $composer.changedInstance((Object)stats)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-189343693, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.StatRow (GenreHero.kt:189)");
            }
            Object object = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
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
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            object = stats.getAverageRating();
            if (object == null) {
                $composer2.startReplaceGroup(1029650816);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1029650817);
                double d = ((Number)object).doubleValue();
                GenreHeroKt.StatPill(String.valueOf(d), "valoraci\u00f3n", true, (Composer)$composer2, 432, 0);
                $composer2.endReplaceGroup();
            }
            if (stats.getAiring() > 0) {
                $composer2.startReplaceGroup(-1490803528);
                GenreHeroKt.StatPill(String.valueOf(stats.getAiring()), "en emisi\u00f3n", false, (Composer)$composer2, 48, 4);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1029770291);
                $composer2.endReplaceGroup();
            }
            if (stats.getMovies() > 0) {
                $composer2.startReplaceGroup(-1490801186);
                GenreHeroKt.StatPill(String.valueOf(stats.getMovies()), stats.getMovies() == 1 ? "pel\u00edcula" : "pel\u00edculas", false, (Composer)$composer2, 0, 4);
                $composer2.endReplaceGroup();
            } else {
                void var3_4;
                $composer2.startReplaceGroup(1029879411);
                var3_4.endReplaceGroup();
            }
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
            GenreHeroStats genreHeroStats;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> GenreHeroKt.StatRow$lambda$1(genreHeroStats, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-188098628, startOffset=8109, endOffset=8882)
    private static final void StatPill(String value, String label, boolean star, Composer $composer, int $changed, int n) {
        void var3_3;
        int $dirty;
        block19: {
            int n2;
            int n3;
            block18: {
                block17: {
                    $composer = $composer.startRestartGroup(-188098628);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)value) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed((Object)label) ? 32 : 16;
                    }
                    if ((n & 4) == 0) break block17;
                    n3 = $dirty;
                    n2 = 384;
                    break block18;
                }
                if (($changed & 0x180) != 0) break block19;
                n3 = $dirty;
                n2 = $composer.changed(star) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if ((n & 4) != 0) {
                star = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-188098628, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.StatPill (GenreHero.kt:198)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.28f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (float)Dp.constructor-impl((float)14.0f), (float)Dp.constructor-impl((float)7.0f));
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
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
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            if (star) {
                $composer2.startReplaceGroup(-1454548484);
                horizontal = StarKt.getStar((Icons.Rounded)Icons.Rounded.INSTANCE);
                long l = ColorKt.Color((long)4294951175L);
                Modifier modifier2 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)15.0f));
                IconKt.Icon-ww6aTOc((ImageVector)horizontal, null, (Modifier)modifier2, (long)l, (Composer)$composer2, (int)3504, (int)0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1454442774);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk((String)value, null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)14), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)0, (int)262058);
            TextKt.Text-Nvy7gAk((String)label, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x6180 | 0xE & $dirty >> 3), (int)0, (int)262122);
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> GenreHeroKt.StatPill$lambda$1(string2, (String)var1_1, (boolean)var2_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1946341366, startOffset=8904, endOffset=10564)
    private static final void PosterFan(List<String> posters, Modifier modifier, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block33: {
            int n2;
            int n3;
            block32: {
                block31: {
                    $composer = $composer.startRestartGroup(1946341366);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed(posters) : $composer.changedInstance(posters)) ? 4 : 2;
                    }
                    if ((n & 2) == 0) break block31;
                    n3 = $dirty;
                    n2 = 48;
                    break block32;
                }
                if (($changed & 0x30) != 0) break block33;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 32 : 16;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            float arg0$iv;
            List list;
            List value$iv22;
            void $this$cache$iv;
            void this_$iv;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1946341366, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.PosterFan (GenreHero.kt:215)");
            }
            CompositionLocal compositionLocal = (CompositionLocal)LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
            Object object = $composer;
            object = object.consume((CompositionLocal)this_$iv);
            PlatformContext context = (PlatformContext)object;
            int count = posters.size();
            Composer composer = $composer;
            int invalid$iv = $composer.changed(count);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv != 0 || it$iv2 == Composer.Companion.getEmpty()) {
                List list2;
                invalid$iv = count;
                if (invalid$iv <= 1) {
                    list2 = CollectionsKt.listOf((Object)Float.valueOf(0.0f));
                } else if (invalid$iv >= POSTER_ROTATIONS.size()) {
                    list2 = CollectionsKt.take((Iterable)POSTER_ROTATIONS, (int)invalid$iv);
                } else {
                    float it$iv2 = (((Number)CollectionsKt.last(POSTER_ROTATIONS)).floatValue() - ((Number)CollectionsKt.first(POSTER_ROTATIONS)).floatValue()) / (float)(invalid$iv - 1);
                    ArrayList<Float> arrayList = new ArrayList<Float>(invalid$iv);
                    for (int i = 0; i < invalid$iv; ++i) {
                        int n4 = i;
                        ArrayList<Float> arrayList2 = arrayList;
                        arrayList2.add(Float.valueOf(((Number)CollectionsKt.first(POSTER_ROTATIONS)).floatValue() + it$iv2 * (float)n4));
                    }
                    list2 = arrayList;
                }
                value$iv22 = list2;
                $this$cache$iv.updateRememberedValue((Object)value$iv22);
                list = value$iv22;
            } else {
                list = value$iv22;
            }
            List rotations = value$iv22 = (List)list;
            float value$iv22 = POSTER_STEP;
            int other$iv = count - 1;
            arg0$iv = Dp.constructor-impl((float)(arg0$iv * (float)other$iv + 0.0f));
            float other$iv2 = POSTER_WIDTH;
            arg0$iv = Dp.constructor-impl((float)(arg0$iv + other$iv2 + 0.0f));
            other$iv2 = Dp.constructor-impl((float)24.0f);
            float f = Dp.constructor-impl((float)(arg0$iv + other$iv2 + 0.0f));
            arg0$iv = POSTER_HEIGHT;
            other$iv2 = Dp.constructor-impl((float)40.0f);
            Modifier arg0$iv2 = SizeKt.size-VpY3zN4((Modifier)modifier, (float)f, (float)Dp.constructor-impl((float)(arg0$iv + other$iv2 + 0.0f)));
            Alignment other$iv3 = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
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
            BoxScope $this$PosterFan_u24lambda_u241 = (BoxScope)BoxScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(-155531089);
            Iterable $this$forEachIndexed$iv = posters;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                Object object2;
                void $this$cache$iv2;
                void arg0$iv3;
                Object object3;
                ImageRequest value$iv;
                void $this$cache$iv3;
                Object object4;
                Animatable animatable;
                Object object5;
                void $this$cache$iv4;
                void path;
                int n5;
                if ((n5 = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (String)item$iv;
                int index = n5;
                ImageRequest imageRequest = $composer2;
                boolean invalid$iv2 = $composer2.changed((Object)path);
                Object it$iv3 = $this$cache$iv4.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                    Animatable value$iv3 = AnimatableKt.Animatable$default((float)0.0f, (float)0.0f, (int)2, null);
                    $this$cache$iv4.updateRememberedValue((Object)value$iv3);
                    object5 = value$iv3;
                } else {
                    object5 = it$iv3;
                }
                Animatable entrance = animatable = (Animatable)object5;
                void v6 = path;
                $this$cache$iv4 = $composer2;
                invalid$iv = $composer2.changed(index) | $composer2.changedInstance((Object)entrance);
                it$iv3 = $this$cache$iv4.rememberedValue();
                if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                    v6 = invalid$iv = v6;
                    Function2 value$iv4 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(index, (Animatable<Float, AnimationVector1D>)entrance, null){
                        private int label;
                        private /* synthetic */ int $index;
                        private /* synthetic */ Animatable<Float, AnimationVector1D> $entrance;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$index = var1_1;
                            this.$entrance = var2_2;
                            super(2, (Continuation)var3_3);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object $result) {
                            var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    this.label = 1;
                                    if (DelayKt.delay((long)(90L * (long)this.$index), (Continuation)((Continuation)this)) == var2_2) {
                                        return var2_2;
                                    }
                                    ** GOTO lbl11
                                }
                                case 1: {
                                    ResultKt.throwOnFailure((Object)$result);
lbl11:
                                    // 2 sources

                                    this.label = 2;
                                    if (Animatable.animateTo$default(this.$entrance, (Object)Boxing.boxFloat((float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)520, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), null, null, (Continuation)((Continuation)this), (int)12, null) == var2_2) {
                                        return var2_2;
                                    }
                                    ** GOTO lbl17
                                }
                                case 2: {
                                    ResultKt.throwOnFailure((Object)var1_1);
lbl17:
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
                    $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                    object4 = value$iv4;
                } else {
                    object4 = it$iv3;
                }
                animatable = (Function2)object4;
                EffectsKt.LaunchedEffect((Object)v6, (Function2)animatable, (Composer)$composer2, (int)0);
                void value$iv4 = $composer2;
                boolean invalid$iv222 = $composer2.changed((Object)path);
                Object it$iv4 = $this$cache$iv3.rememberedValue();
                if (invalid$iv222 || it$iv4 == Composer.Companion.getEmpty()) {
                    value$iv = ImageRequests_nonAndroidKt.crossfade((ImageRequest.Builder)new ImageRequest.Builder(context).data((Object)("https://image.tmdb.org/t/p/w342" + (String)path)), (int)250).build();
                    $this$cache$iv3.updateRememberedValue((Object)value$iv);
                    object3 = value$iv;
                } else {
                    object3 = it$iv4;
                }
                ImageRequest request2 = imageRequest = (ImageRequest)object3;
                imageRequest = ContentScale.Companion.getCrop();
                float invalid$iv222 = POSTER_STEP;
                int other$iv42 = index;
                Object object6 = SizeKt.size-VpY3zN4((Modifier)OffsetKt.offset-VpY3zN4$default((Modifier)$this$PosterFan_u24lambda_u241.align((Modifier)Modifier.Companion, Alignment.Companion.getCenterStart()), (float)Dp.constructor-impl((float)(arg0$iv3 * (float)other$iv42 + 0.0f)), (float)0.0f, (int)2, null), (float)POSTER_WIDTH, (float)POSTER_HEIGHT);
                void other$iv42 = $composer2;
                boolean invalid$iv3 = $composer2.changedInstance((Object)entrance) | $composer2.changedInstance((Object)rotations) | $composer2.changed(index);
                Object it$iv5 = $this$cache$iv2.rememberedValue();
                if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                    it$iv5 = object6;
                    object6 = it$iv5;
                    value$iv = arg_0 -> GenreHeroKt.PosterFan$lambda$1$0$3$0(entrance, rotations, index, arg_0);
                    $this$cache$iv2.updateRememberedValue((Object)value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv5;
                }
                Function1 function1 = (Function1)object2;
                Modifier modifier2 = BorderKt.border-xT4_qwU((Modifier)ClipKt.clip((Modifier)ShadowKt.shadow-s4CzXII$default((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)object6, (Function1)function1), (float)Dp.constructor-impl((float)18.0f), (Shape)((Shape)PosterShape), (boolean)false, (long)Color.Companion.getBlack-0d7_KjU(), (long)Color.Companion.getBlack-0d7_KjU(), (int)4, null), (Shape)((Shape)PosterShape)), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.18f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)PosterShape));
                SingletonAsyncImageKt.AsyncImage-10Xjiaw((Object)request2, null, (Modifier)modifier2, null, null, null, (ContentScale)imageRequest, (float)0.0f, null, (int)0, (boolean)false, (Composer)$composer2, (int)1572912, (int)0, (int)1976);
            }
            $composer2.endReplaceGroup();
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
            List<String> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> GenreHeroKt.PosterFan$lambda$2(list, (Modifier)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static List<Float> rotationsFor(int count) {
        if (count <= 1) {
            return CollectionsKt.listOf((Object)Float.valueOf(0.0f));
        }
        if (count >= POSTER_ROTATIONS.size()) {
            return CollectionsKt.take((Iterable)POSTER_ROTATIONS, (int)count);
        }
        float step = (((Number)CollectionsKt.last(POSTER_ROTATIONS)).floatValue() - ((Number)CollectionsKt.first(POSTER_ROTATIONS)).floatValue()) / (float)(count - 1);
        ArrayList<Float> arrayList = new ArrayList<Float>(count);
        for (int i = 0; i < count; ++i) {
            void it;
            int n = i;
            ArrayList<Float> arrayList2 = arrayList;
            arrayList2.add(Float.valueOf(((Number)CollectionsKt.first(POSTER_ROTATIONS)).floatValue() + step * (float)it));
        }
        return arrayList;
    }

    private static final float GenreHero$lambda$0(State<Float> $progress$delegate) {
        State<Float> state2 = $progress$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenreHero$lambda$1$0$0(State $progress$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        var1_1.setAlpha(GenreHeroKt.GenreHero$lambda$0((State<Float>)state2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenreHero$lambda$1$2$0(State $progress$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        var1_1.setAlpha(GenreHeroKt.GenreHero$lambda$0((State<Float>)state2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenreHero$lambda$1$4$0(State $progress$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        var1_1.setAlpha(1.0f - GenreHeroKt.GenreHero$lambda$0((State<Float>)state2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1267204401, startOffset=3681, endOffset=4786)
    private static final Unit GenreHero$lambda$1(State $progress$delegate, GenreHeroStats $stats, String $name, int $visibleCount, Function0 $onBack, boolean $loading, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$BoxWithConstraints, (String)"$this$BoxWithConstraints");
        int $dirty2 = $changed2;
        if (($changed2 & 6) == 0) {
            $dirty2 |= $composer.changed((Object)$this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x13) != 18, $dirty2 & 1)) {
            Composer $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Function1 function1;
            Function1 value$iv;
            Alignment $this$cache$iv;
            Pair[] $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void modifier$iv;
            Object object;
            Alignment $this$cache$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1267204401, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.GenreHero.<anonymous> (GenreHero.kt:85)");
            }
            Object object2 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Composer $dirty2 = $composer;
            boolean invalid$iv = $composer.changed((Object)$progress$delegate);
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                it$iv = object2;
                object2 = it$iv;
                Function1 value$iv2 = arg_0 -> GenreHeroKt.GenreHero$lambda$1$0$0($progress$delegate, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv;
            }
            Function1 $changed2 = (Function1)object;
            $changed2 = GraphicsLayerModifierKt.graphicsLayer((Modifier)object2, (Function1)$changed2);
            Composer $composer$iv = $composer;
            $this$cache$iv2 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv2, (boolean)false);
            void value$iv2 = modifier$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            GenreHeroKt.Watermark($name, (Composer)$composer3, 0);
            $composer$iv$iv$iv.endNode();
            Pair[] pairArray = new Pair[2];
            $composer3 = pairArray;
            pairArray[0] = TuplesKt.to((Object)Float.valueOf(0.55f), (Object)Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU()));
            $composer3[1] = TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Color.box-impl((long)PageColor));
            BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (Pair[])$composer3, (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (Composer)$composer, (int)6);
            boolean showPosters = Dp.compareTo-0680j_4((float)$this$BoxWithConstraints.getMaxWidth-D9Ej5fM(), (float)POSTERS_MIN_WIDTH) > 0 && !((Collection)$stats.getPosters()).isEmpty();
            Modifier modifier = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            $this$Layout_u24lambda_u240$iv$iv = $composer;
            boolean invalid$iv2 = $composer.changed((Object)$progress$delegate);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                modifier = invalid$iv2 = modifier;
                value$iv = arg_0 -> GenreHeroKt.GenreHero$lambda$1$2$0($progress$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function1 = value$iv;
            } else {
                function1 = value$iv;
            }
            value$iv = function1;
            value$iv = GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier, (Function1)value$iv);
            $composer$iv = $composer;
            $this$cache$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv, (boolean)false);
            $composer$iv$iv = measurePolicy$iv2;
            Composer $composer$iv$iv2 = $composer$iv;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            $composer$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            BoxScope $this$GenreHero_u24lambda_u241_u243 = (BoxScope)BoxScopeInstance.INSTANCE;
            GenreHeroKt.HeroText($name, $stats, $visibleCount, $loading, (Function0<Unit>)$onBack, $this$GenreHero_u24lambda_u241_u243.align((Modifier)Modifier.Companion, Alignment.Companion.getCenterStart()), $composer2, GenreHeroStats.$stable << 3);
            if (showPosters) {
                $composer2.startReplaceGroup(1604767864);
                GenreHeroKt.PosterFan($stats.getPosters(), PaddingKt.padding-qDBjuR0$default((Modifier)$this$GenreHero_u24lambda_u241_u243.align((Modifier)Modifier.Companion, Alignment.Companion.getCenterEnd()), (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)72.0f), (float)0.0f, (int)11, null), $composer2, 0, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1604887989);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            if (GenreHeroKt.GenreHero$lambda$0((State<Float>)$progress$delegate) < 0.98f) {
                Function1 function12;
                Function1 function13;
                void var1_1;
                void var3_5;
                void var2_3;
                $composer.startReplaceGroup(1477024520);
                void v5 = var2_3;
                void v6 = var3_5;
                int n = var1_1.getTotal();
                Function0 function02 = $onBack;
                Modifier modifier2 = $this$BoxWithConstraints.align((Modifier)Modifier.Companion, Alignment.Companion.getCenterStart());
                $composer2 = $composer;
                invalid$iv = $composer.changed((Object)$progress$delegate);
                it$iv2 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    State state2;
                    Modifier modifier3 = modifier2;
                    Function0 function03 = function02;
                    int n2 = n;
                    void var1_2 = v6;
                    void var11_28 = v5;
                    state2 = arg_0 -> GenreHeroKt.GenreHero$lambda$1$4$0(state2, arg_0);
                    v5 = var11_28;
                    v6 = var1_2;
                    n = n2;
                    function02 = function03;
                    modifier2 = modifier3;
                    value$iv = state2;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function13 = value$iv;
                } else {
                    function13 = function12;
                }
                function12 = function13;
                GenreHeroKt.CompactBar((String)v5, (int)v6, n, (Function0<Unit>)function02, GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier2, (Function1)function12), $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1477311859);
                $composer.endReplaceGroup();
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
    private static final Unit GenreHero$lambda$2(String $name, GenreHeroStats $stats, int $visibleCount, boolean $loading, Pair $colors, boolean $collapsed, Function0 $onBack, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        GenreHeroKt.GenreHero($name, (GenreHeroStats)var1_1, (int)var2_2, (boolean)var3_3, (Pair<Color, Color>)$colors, $collapsed, (Function0<Unit>)$onBack, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CompactBar$lambda$1(String $name, int $visibleCount, int $total, Function0 $onBack, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        GenreHeroKt.CompactBar($name, (int)var1_1, (int)var2_2, (Function0<Unit>)var3_3, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit Watermark$lambda$0(String $name, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        GenreHeroKt.Watermark($name, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroText$lambda$2$0(Animatable $entrance, GraphicsLayerScope $this$graphicsLayer) {
        Animatable animatable;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number)$entrance.getValue()).floatValue());
        var1_1.setTranslationX((1.0f - ((Number)animatable.getValue()).floatValue()) * -32.0f);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroText$lambda$4(String $name, GenreHeroStats $stats, int $visibleCount, boolean $loading, Function0 $onBack, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        GenreHeroKt.HeroText($name, (GenreHeroStats)var1_1, (int)var2_2, (boolean)var3_3, (Function0<Unit>)$onBack, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit StatRow$lambda$1(GenreHeroStats $stats, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        GenreHeroKt.StatRow($stats, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit StatPill$lambda$1(String $value, String $label, boolean $star, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        GenreHeroKt.StatPill($value, (String)var1_1, (boolean)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PosterFan$lambda$1$0$3$0(Animatable $entrance, List $rotations, int $index, GraphicsLayerScope $this$graphicsLayer) {
        void var2_2;
        void var1_1;
        void var3_3;
        Animatable animatable;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number)$entrance.getValue()).floatValue());
        $this$graphicsLayer.setTranslationY((1.0f - ((Number)animatable.getValue()).floatValue()) * 36.0f);
        var3_3.setRotationZ(((Number)var1_1.get((int)var2_2)).floatValue());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PosterFan$lambda$2(List $posters, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        GenreHeroKt.PosterFan($posters, (Modifier)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    static {
        Object[] objectArray = new Float[5];
        Object[] objectArray2 = objectArray;
        objectArray[0] = Float.valueOf(-11.0f);
        objectArray2[1] = Float.valueOf(-5.0f);
        objectArray2[2] = Float.valueOf(0.0f);
        objectArray2[3] = Float.valueOf(5.0f);
        objectArray2[4] = Float.valueOf(11.0f);
        POSTER_ROTATIONS = CollectionsKt.listOf((Object[])objectArray2);
        HERO_HEIGHT = Dp.constructor-impl((float)280.0f);
        COMPACT_HEIGHT = Dp.constructor-impl((float)76.0f);
        POSTERS_MIN_WIDTH = Dp.constructor-impl((float)980.0f);
        POSTER_WIDTH = Dp.constructor-impl((float)132.0f);
        POSTER_HEIGHT = Dp.constructor-impl((float)198.0f);
        POSTER_STEP = Dp.constructor-impl((float)74.0f);
    }
}

