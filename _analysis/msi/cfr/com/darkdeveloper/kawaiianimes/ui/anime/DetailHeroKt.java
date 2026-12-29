/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.TooltipArea_desktopKt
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
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$AutoMirrored$Rounded
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.automirrored.rounded.ArrowBackKt
 *  androidx.compose.material.icons.rounded.BookmarkKt
 *  androidx.compose.material.icons.rounded.FavoriteKt
 *  androidx.compose.material.icons.rounded.PlayArrowKt
 *  androidx.compose.material.icons.rounded.StarKt
 *  androidx.compose.material.icons.rounded.VisibilityKt
 *  androidx.compose.material.icons.rounded.WatchLaterKt
 *  androidx.compose.material3.ButtonColors
 *  androidx.compose.material3.ButtonDefaults
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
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
 *  androidx.compose.ui.graphics.vector.ImageVector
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
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.math.MathKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.TooltipArea_desktopKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.ArrowBackKt;
import androidx.compose.material.icons.rounded.BookmarkKt;
import androidx.compose.material.icons.rounded.FavoriteKt;
import androidx.compose.material.icons.rounded.PlayArrowKt;
import androidx.compose.material.icons.rounded.StarKt;
import androidx.compose.material.icons.rounded.VisibilityKt;
import androidx.compose.material.icons.rounded.WatchLaterKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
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
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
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
import com.darkdeveloper.kawaiianimes.ui.anime.ComposableSingletons$DetailHeroKt;
import com.darkdeveloper.kawaiianimes.utils.AnimeFunctionsKt;
import com.darkdeveloper.kawaiianimes.utils.GenreUtilsKt;
import java.lang.invoke.LambdaMetafactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u009d\u0001\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00072\u0013\b\u0002\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\u000f0\u0015\u00a2\u0006\u0002\b\u001d2\u0013\b\u0002\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\u000f0\u0015\u00a2\u0006\u0002\b\u001dH\u0001b\u0002\b\u001db\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u00a2\u0006\u0002\u0010\u001f\u001a'\u0010#\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003b\u0002\b\u001db\f\b%\u0012\b\b&\u0012\u0004\b\b('\u00a2\u0006\u0002\u0010$\u001a'\u0010(\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003b\u0002\b\u001db\f\b%\u0012\b\b&\u0012\u0004\b\b('\u00a2\u0006\u0002\u0010$\u001a?\u0010)\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\u0006\u0010*\u001a\u00020+2\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0003b\u0002\b\u001db\f\b%\u0012\b\b&\u0012\u0004\b\b('\u00a2\u0006\u0002\u0010,\u001a'\u0010-\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003b\u0002\b\u001db\f\b%\u0012\b\b&\u0012\u0004\b\b('\u00a2\u0006\u0002\u0010$\u001a;\u0010.\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u0018H\u0003b\u0002\b\u001db\f\b%\u0012\b\b&\u0012\u0004\b\b('\u00a2\u0006\u0002\u0010/\u001a\u0081\u0001\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020+2\u0006\u00102\u001a\u00020+2\u0006\u00103\u001a\u00020+2\u0006\u00104\u001a\u00020+2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u0007H\u0001b\u0002\b\u001db\f\b%\u0012\b\b&\u0012\u0004\b\b('\u00a2\u0006\u0002\u00109\u001aW\u0010:\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020+2\u0006\u0010?\u001a\u00020@2\u0006\u0010*\u001a\u00020+2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015H\u0003b\u0002\b\u001db\f\b%\u0012\b\b&\u0012\u0004\b\b('\u00a2\u0006\u0004\bB\u0010C\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0005\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0007X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0007X\u0080T\u00a2\u0006\u0002\n\u0000\"\u0010\u0010\u000b\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\f\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\r\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0005\u00a8\u0006D\u00b2\u0006\n\u0010E\u001a\u00020@X\u008a\u0084\u0002"}, d2={"TitleShadow", "Landroidx/compose/ui/graphics/Shadow;", "TextShade", "HeroHeight", "Landroidx/compose/ui/unit/Dp;", "F", "NO_FOCUS", "", "CONTROL_BACK", "CONTROL_PLAY", "CONTROL_FIRST_ACTION", "PosterWidth", "DetailsWidth", "PosterHeight", "DetailHero", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "playLabel", "", "onBack", "Lkotlin/Function0;", "onPlay", "onGenreClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "focusedControl", "details", "Landroidx/compose/runtime/Composable;", "actions", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]", "HeroBackdrop", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "HeroPoster", "BackButton", "focused", "", "(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "HeroMeta", "HeroGenres", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "HeroListActions", "isFavorite", "isWatching", "isView", "isWatchLater", "onToggleFavorite", "onToggleWatching", "onToggleView", "onToggleWatchLater", "(ZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/Composer;II)V", "HeroActionButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "active", "activeColor", "Landroidx/compose/ui/graphics/Color;", "onClick", "HeroActionButton-uDo3WH8", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZJZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "container"})
@SourceDebugExtension(value={"SMAP\nDetailHero.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailHero.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/DetailHeroKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 12 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 14 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 15 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,365:1\n70#2:366\n67#2,9:367\n70#2:516\n67#2,9:517\n77#2:551\n77#2:559\n70#2:567\n67#2,9:568\n77#2:602\n70#2:613\n67#2,9:614\n77#2:648\n70#2:842\n68#2,8:843\n77#2:877\n81#3,6:376\n88#3,6:391\n81#3,6:407\n88#3,6:422\n81#3,6:438\n88#3,6:453\n81#3,6:477\n88#3,6:492\n96#3:510\n96#3:514\n81#3,6:526\n88#3,6:541\n96#3:550\n96#3:554\n96#3:558\n81#3,6:577\n88#3,6:592\n96#3:601\n81#3,6:623\n88#3,6:638\n96#3:647\n81#3,6:664\n88#3,6:679\n96#3:689\n81#3,6:705\n88#3,6:720\n96#3:730\n81#3,6:744\n88#3,6:759\n96#3:783\n81#3,6:797\n88#3,6:812\n96#3:821\n81#3,6:851\n88#3,6:866\n96#3:876\n402#4,9:382\n411#4:397\n402#4,9:413\n411#4:428\n402#4,9:444\n411#4:459\n402#4,9:483\n411#4:498\n412#4,2:508\n412#4,2:512\n402#4,9:532\n411#4,3:547\n412#4,2:552\n412#4,2:556\n402#4,9:583\n411#4,3:598\n402#4,9:629\n411#4,3:644\n402#4,9:670\n411#4:685\n412#4,2:687\n402#4,9:711\n411#4:726\n412#4,2:728\n402#4,9:750\n411#4:765\n412#4,2:781\n402#4,9:803\n411#4,3:818\n402#4,9:857\n411#4:872\n412#4,2:874\n142#5:398\n142#5:399\n142#5:400\n142#5:461\n142#5:462\n142#5:463\n142#5:464\n142#5:465\n142#5:499\n142#5:506\n142#5:507\n142#5:610\n142#5:611\n142#5:612\n142#5:649\n142#5:656\n142#5:657\n142#5:686\n142#5:693\n142#5:727\n142#5:732\n142#5:785\n142#5:824\n142#5:825\n142#5:826\n142#5:827\n142#5:828\n142#5:835\n142#5:873\n142#5:886\n142#5:887\n142#5:888\n142#5:889\n99#6,6:401\n99#6:466\n95#6,10:467\n106#6:511\n106#6:555\n99#6,6:658\n106#6:690\n99#6:694\n95#6,10:695\n106#6:731\n99#6:733\n95#6,10:734\n106#6:784\n99#6:786\n95#6,10:787\n106#6:822\n87#7:429\n85#7,8:430\n94#7:515\n1#8:460\n1047#9,6:500\n1047#9,6:561\n1047#9,6:604\n1047#9,6:650\n1047#9,6:768\n1047#9,6:774\n1047#9,6:829\n1047#9,6:836\n75#10:560\n75#10:603\n1092#11,2:691\n2208#12,2:766\n2210#12:780\n85#13:823\n30#14:878\n30#14:882\n53#15,3:879\n53#15,3:883\n*S KotlinDebug\n*F\n+ 1 DetailHero.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/DetailHeroKt\n*L\n92#1:366\n92#1:367,9\n179#1:516\n179#1:517,9\n179#1:551\n92#1:559\n195#1:567\n195#1:568,9\n195#1:602\n220#1:613\n220#1:614,9\n220#1:648\n347#1:842\n347#1:843,8\n347#1:877\n92#1:376,6\n92#1:391,6\n121#1:407,6\n121#1:422,6\n130#1:438,6\n130#1:453,6\n158#1:477,6\n158#1:492,6\n158#1:510\n130#1:514\n179#1:526,6\n179#1:541,6\n179#1:550\n121#1:554\n92#1:558\n195#1:577,6\n195#1:592,6\n195#1:601\n220#1:623,6\n220#1:638,6\n220#1:647\n239#1:664,6\n239#1:679,6\n239#1:689\n259#1:705,6\n259#1:720,6\n259#1:730\n281#1:744,6\n281#1:759,6\n281#1:783\n310#1:797,6\n310#1:812,6\n310#1:821\n347#1:851,6\n347#1:866,6\n347#1:876\n92#1:382,9\n92#1:397\n121#1:413,9\n121#1:428\n130#1:444,9\n130#1:459\n158#1:483,9\n158#1:498\n158#1:508,2\n130#1:512,2\n179#1:532,9\n179#1:547,3\n121#1:552,2\n92#1:556,2\n195#1:583,9\n195#1:598,3\n220#1:629,9\n220#1:644,3\n239#1:670,9\n239#1:685\n239#1:687,2\n259#1:711,9\n259#1:726\n259#1:728,2\n281#1:750,9\n281#1:765\n281#1:781,2\n310#1:803,9\n310#1:818,3\n347#1:857,9\n347#1:872\n347#1:874,2\n119#1:398\n125#1:399\n126#1:400\n144#1:461\n153#1:462\n155#1:463\n157#1:464\n158#1:465\n161#1:499\n168#1:506\n170#1:507\n219#1:610\n223#1:611\n226#1:612\n243#1:649\n245#1:656\n247#1:657\n249#1:686\n259#1:693\n261#1:727\n281#1:732\n310#1:785\n172#1:824\n173#1:825\n340#1:826\n342#1:827\n349#1:828\n357#1:835\n361#1:873\n70#1:886\n75#1:887\n76#1:888\n77#1:889\n121#1:401,6\n158#1:466\n158#1:467,10\n158#1:511\n121#1:555\n239#1:658,6\n239#1:690\n259#1:694\n259#1:695,10\n259#1:731\n281#1:733\n281#1:734,10\n281#1:784\n310#1:786\n310#1:787,10\n310#1:822\n130#1:429\n130#1:430,8\n130#1:515\n163#1:500,6\n188#1:561,6\n212#1:604,6\n244#1:650,6\n289#1:768,6\n291#1:774,6\n350#1:829,6\n358#1:836,6\n187#1:560\n211#1:603\n256#1:691,2\n282#1:766,2\n282#1:780\n328#1:823\n68#1:878\n69#1:882\n68#1:879,3\n69#1:883,3\n*E\n"})
public final class DetailHeroKt {
    private static final Shadow TitleShadow;
    private static final Shadow TextShade;
    private static final float HeroHeight;
    private static int NO_FOCUS = -1;
    private static int CONTROL_BACK = 0;
    private static int CONTROL_PLAY = 1;
    private static int CONTROL_FIRST_ACTION = 2;
    private static final float PosterWidth;
    private static final float DetailsWidth;
    private static final float PosterHeight;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=1732162130, startOffset=3630, endOffset=7994)
    public static final void DetailHero(Anime anime, String playLabel, Function0<Unit> onBack, Function0<Unit> onPlay, Function1<? super String, Unit> onGenreClick, Modifier modifier, int focusedControl, Function2<? super Composer, ? super Integer, Unit> details, Function2<? super Composer, ? super Integer, Unit> actions2, Composer $composer, int $changed, int n) {
        int $dirty;
        block64: {
            int n2;
            int n3;
            block63: {
                block62: {
                    block61: {
                        int n4;
                        int n5;
                        block60: {
                            block59: {
                                block58: {
                                    int n6;
                                    int n7;
                                    block57: {
                                        block56: {
                                            block55: {
                                                int n8;
                                                int n9;
                                                block54: {
                                                    block53: {
                                                        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
                                                        Intrinsics.checkNotNullParameter((Object)playLabel, (String)"playLabel");
                                                        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
                                                        Intrinsics.checkNotNullParameter(onPlay, (String)"onPlay");
                                                        Intrinsics.checkNotNullParameter(onGenreClick, (String)"onGenreClick");
                                                        $composer = $composer.startRestartGroup(1732162130);
                                                        $dirty = $changed;
                                                        if (($changed & 6) == 0) {
                                                            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
                                                        }
                                                        if (($changed & 0x30) == 0) {
                                                            $dirty |= $composer.changed((Object)playLabel) ? 32 : 16;
                                                        }
                                                        if (($changed & 0x180) == 0) {
                                                            $dirty |= $composer.changedInstance(onBack) ? 256 : 128;
                                                        }
                                                        if (($changed & 0xC00) == 0) {
                                                            $dirty |= $composer.changedInstance(onPlay) ? 2048 : 1024;
                                                        }
                                                        if (($changed & 0x6000) == 0) {
                                                            $dirty |= $composer.changedInstance(onGenreClick) ? 16384 : 8192;
                                                        }
                                                        if ((n & 0x20) == 0) break block53;
                                                        n9 = $dirty;
                                                        n8 = 196608;
                                                        break block54;
                                                    }
                                                    if (($changed & 0x30000) != 0) break block55;
                                                    n9 = $dirty;
                                                    n8 = $composer.changed((Object)modifier) ? 131072 : 65536;
                                                }
                                                $dirty = n9 | n8;
                                            }
                                            if ((n & 0x40) == 0) break block56;
                                            n7 = $dirty;
                                            n6 = 0x180000;
                                            break block57;
                                        }
                                        if (($changed & 0x180000) != 0) break block58;
                                        n7 = $dirty;
                                        n6 = $composer.changed(focusedControl) ? 0x100000 : 524288;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x80) == 0) break block59;
                                n5 = $dirty;
                                n4 = 0xC00000;
                                break block60;
                            }
                            if (($changed & 0xC00000) != 0) break block61;
                            n5 = $dirty;
                            n4 = $composer.changedInstance(details) ? 0x800000 : 0x400000;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x100) == 0) break block62;
                    n3 = $dirty;
                    n2 = 0x6000000;
                    break block63;
                }
                if (($changed & 0x6000000) != 0) break block64;
                n3 = $dirty;
                n2 = $composer.changedInstance(actions2) ? 0x4000000 : 0x2000000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2492493) != 0x2492492, $dirty & 1)) {
            Modifier modifier2;
            Object object;
            void $this$cache$iv;
            void $composer2;
            void $composer$iv;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object object2;
            Modifier $composer3;
            void factory$iv$iv$iv;
            void verticalArrangement$iv;
            void $composer4;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void modifier$iv;
            void verticalAlignment$iv2;
            void horizontalArrangement$iv2;
            void $composer5;
            void measurePolicy$iv$iv3;
            void modifier$iv$iv3;
            if ((n & 0x20) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 0x40) != 0) {
                focusedControl = -1;
            }
            if ((n & 0x80) != 0) {
                details = ComposableSingletons$DetailHeroKt.INSTANCE.getLambda$-1048793764$KawaiiAnimesKMP_composeApp();
            }
            if ((n & 0x100) != 0) {
                actions2 = ComposableSingletons$DetailHeroKt.INSTANCE.getLambda$-472970559$KawaiiAnimesKMP_composeApp();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1732162130, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
            }
            long pageColor22 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getBackground-0d7_KjU();
            Modifier modifier3 = SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)HeroHeight);
            Composer $composer$iv2 = $composer;
            Alignment alignment = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv2;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            BoxScope $this$DetailHero_u24lambda_u240 = (BoxScope)BoxScopeInstance.INSTANCE;
            DetailHeroKt.HeroBackdrop(anime, (Composer)$composer5, Anime.$stable | 0xE & $dirty);
            Modifier modifier4 = new Pair[3];
            Modifier compositeKeyHash$iv$iv22 = modifier4;
            modifier4[0] = TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.94f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            compositeKeyHash$iv$iv22[1] = TuplesKt.to((Object)Float.valueOf(0.55f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            compositeKeyHash$iv$iv22[2] = TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.horizontalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (Pair[])compositeKeyHash$iv$iv22, (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (Composer)$composer5, (int)6);
            Pair[] pairArray = new Pair[4];
            compositeKeyHash$iv$iv22 = pairArray;
            pairArray[0] = TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.45f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            compositeKeyHash$iv$iv22[1] = TuplesKt.to((Object)Float.valueOf(0.28f), (Object)Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU()));
            compositeKeyHash$iv$iv22[2] = TuplesKt.to((Object)Float.valueOf(0.62f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)pageColor22, (float)0.35f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            compositeKeyHash$iv$iv22[3] = TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Color.box-impl((long)pageColor22));
            BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (Pair[])compositeKeyHash$iv$iv22, (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (Composer)$composer5, (int)0);
            DetailHeroKt.BackButton(onBack, focusedControl == 0, PaddingKt.padding-3ABfNKs((Modifier)$this$DetailHero_u24lambda_u240.align((Modifier)Modifier.Companion, Alignment.Companion.getTopStart()), (float)Dp.constructor-impl((float)24.0f)), (Composer)$composer5, 0xE & $dirty >> 6, 0);
            compositeKeyHash$iv$iv22 = PaddingKt.padding-qDBjuR0$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)$this$DetailHero_u24lambda_u240.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomStart()), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)48.0f), (float)0.0f, (float)Dp.constructor-impl((float)48.0f), (float)Dp.constructor-impl((float)36.0f), (int)2, null);
            Arrangement.Horizontal pageColor22 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)36.0f));
            Alignment.Vertical vertical = Alignment.Companion.getBottom();
            $composer$iv3 = $composer5;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv2, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv3, (int)54);
            verticalAlignment$iv2 = modifier$iv;
            Composer $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            localMap$iv$iv = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv3;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv3);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv4 = $composer$iv$iv$iv2;
            RowScope $this$DetailHero_u24lambda_u240_u240 = (RowScope)RowScopeInstance.INSTANCE;
            DetailHeroKt.HeroPoster(anime, (Composer)$composer4, Anime.$stable | 0xE & $dirty);
            $this$DetailHero_u24lambda_u240_u240 = RowScope.weight$default((RowScope)$this$DetailHero_u24lambda_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            Arrangement.Vertical compositeKeyHash$iv$iv32 = Arrangement.INSTANCE.getBottom();
            void $composer$iv5 = $composer4;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv5, (int)6);
            void $composer$iv$iv3 = $composer$iv5;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv22, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv6 = $composer$iv$iv$iv3;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            String string2 = anime.getName();
            Object object3 = MaterialTheme.INSTANCE.getTypography((Composer)$composer3, 6).getDisplaySmall();
            long l = TextUnitKt.getSp((int)40);
            long l2 = TextUnitKt.getSp((int)46);
            FontWeight fontWeight = FontWeight.Companion.getExtraBold();
            Shadow shadow = TitleShadow;
            TextStyle textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)object3, (long)0L, (long)l, (FontWeight)fontWeight, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)shadow, null, (int)0, (int)0, (long)l2, null, null, null, (int)0, (int)0, null, (int)0xFDDFF9, null);
            long l3 = Color.Companion.getWhite-0d7_KjU();
            int n10 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-Nvy7gAk((String)string2, null, (long)l3, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)n10, (boolean)false, (int)2, (int)0, null, (TextStyle)textStyle, (Composer)$composer3, (int)384, (int)24960, (int)110586);
            String string3 = anime.getNameAlternative();
            if (string3 != null) {
                object3 = string3;
                String it = string3;
                object2 = !StringsKt.isBlank((CharSequence)string3) && !Intrinsics.areEqual((Object)it, (Object)anime.getName()) ? object3 : null;
            } else {
                object2 = string2 = null;
            }
            if (object2 == null) {
                $composer3.startReplaceGroup(2069916941);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(2069916942);
                String alt = string2;
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer3, (int)6);
                TextStyle textStyle2 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer3, 6).getBodyMedium(), (long)0L, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)TextShade, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFDFFF, null);
                long l4 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                int n11 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
                TextKt.Text-Nvy7gAk((String)alt, null, (long)l4, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)n11, (boolean)false, (int)1, (int)0, null, (TextStyle)textStyle2, (Composer)$composer3, (int)384, (int)24960, (int)110586);
                $composer3.endReplaceGroup();
            }
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)14.0f)), (Composer)$composer3, (int)6);
            DetailHeroKt.HeroMeta(anime, (Composer)$composer3, Anime.$stable | 0xE & $dirty);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer3, (int)6);
            DetailHeroKt.HeroGenres(anime, onGenreClick, (Composer)$composer3, Anime.$stable | 0xE & $dirty | 0x70 & $dirty >> 9);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f)), (Composer)$composer3, (int)6);
            Arrangement.Horizontal $this$dp$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            Alignment.Vertical $i$f$getDp = Alignment.Companion.getCenterVertically();
            void $composer$iv7 = $composer3;
            Modifier modifier$iv2 = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv7, (int)54);
            fontWeight = modifier$iv2;
            shadow = measurePolicy$iv3;
            void $composer$iv$iv4 = $composer$iv7;
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
            CompositionLocalMap localMap$iv$iv4 = $composer$iv$iv4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv4 = $composer$iv$iv4;
            if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv4.startReusableNode();
            if ($composer$iv$iv$iv4.getInserting()) {
                void factory$iv$iv$iv4;
                $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv4);
            } else {
                $composer$iv$iv$iv4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var88_49 = $composer$iv = $composer$iv$iv$iv4;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f));
            Modifier modifier5 = (Modifier)Modifier.Companion;
            PaddingValues paddingValues = $composer2;
            boolean invalid$iv = ($dirty & 0x380000) == 0x100000;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Modifier modifier6;
                modifier5 = modifier6 = modifier5;
                Function1 value$iv = arg_0 -> DetailHeroKt.DetailHero$lambda$0$0$0$2$0$0(focusedControl, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function1 function1 = (Function1)object;
            Modifier modifier7 = GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier5, (Function1)function1);
            if (focusedControl == 1) {
                $composer2.startReplaceGroup(1054684152);
                function1 = BorderKt.border-xT4_qwU((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)3.0f), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getPrimary-0d7_KjU(), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f))));
                $composer2.endReplaceGroup();
                modifier2 = function1;
            } else {
                $composer2.startReplaceGroup(1054686646);
                $composer2.endReplaceGroup();
                modifier2 = (Modifier)Modifier.Companion;
            }
            Modifier modifier8 = modifier7.then(modifier2);
            function1 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, (Composer)$composer2, 24630, 12);
            paddingValues = PaddingKt.PaddingValues-YgX7TsA((float)Dp.constructor-impl((float)28.0f), (float)Dp.constructor-impl((float)14.0f));
            ButtonKt.Button(onPlay, (Modifier)modifier8, (boolean)false, (Shape)((Shape)roundedCornerShape), (ButtonColors)function1, null, null, (PaddingValues)paddingValues, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)2111253918, (boolean)true, (arg_0, arg_1, arg_2) -> DetailHeroKt.DetailHero$lambda$0$0$0$2$1(playLabel, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0x30C00000 | 0xE & $dirty >> 9), (int)356);
            actions2.invoke((Object)$composer2, (Object)(0xE & $dirty >> 24));
            $composer$iv$iv$iv4.endNode();
            $composer$iv$iv$iv3.endNode();
            $composer3 = SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)DetailsWidth);
            $composer$iv5 = $composer4;
            Alignment measurePolicy$iv$iv22 = Alignment.Companion.getTopStart();
            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)measurePolicy$iv$iv22, (boolean)false);
            $composer$iv$iv3 = $composer$iv5;
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv2);
            $this$Layout_u24lambda_u240$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv22, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv6 = $composer$iv$iv$iv3;
            BoxScope cfr_ignored_2 = (BoxScope)BoxScopeInstance.INSTANCE;
            details.invoke((Object)$composer3, (Object)(0xE & $dirty >> 21));
            $composer$iv$iv$iv3.endNode();
            $composer$iv$iv$iv2.endNode();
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
            Anime anime2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DetailHeroKt.DetailHero$lambda$1(anime2, (String)var1_1, (Function0)var2_2, (Function0)var3_3, onGenreClick, modifier, focusedControl, details, actions2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1100789227, startOffset=8016, endOffset=8705)
    private static final void HeroBackdrop(Anime anime, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(-1100789227);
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
                ComposerKt.traceEventStart((int)-1100789227, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.HeroBackdrop (DetailHero.kt:184)");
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
            ContentScale contentScale = ContentScale.Companion.getCrop();
            Modifier modifier2 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            SingletonAsyncImageKt.AsyncImage-10Xjiaw((Object)request2, null, (Modifier)modifier2, null, null, null, (ContentScale)contentScale, (float)0.0f, null, (int)0, (boolean)false, (Composer)var3_4, (int)1573296, (int)0, (int)1976);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DetailHeroKt.HeroBackdrop$lambda$2(anime2, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1390546868, startOffset=8727, endOffset=9528)
    private static final void HeroPoster(Anime anime, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(-1390546868);
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty2 & 3) != 2, $dirty2 & 1)) {
            void $composer2;
            void var3_4;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            ImageRequest it2;
            Object object;
            ImageRequest.Builder builder;
            Alignment $this$cache$iv;
            void this_$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1390546868, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.HeroPoster (DetailHero.kt:209)");
            }
            CompositionLocal $dirty2 = (CompositionLocal)LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
            Object object2 = $composer;
            object2 = object2.consume((CompositionLocal)this_$iv);
            PlatformContext context = (PlatformContext)object2;
            object2 = anime.getPoster();
            Composer composer = $composer;
            boolean invalid$iv2 = $composer.changed(object2);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                String string2;
                ImageRequest.Builder builder2 = new ImageRequest.Builder(context);
                String string3 = anime.getPoster();
                if (string3 != null) {
                    void it2;
                    String invalid$iv2 = string3;
                    builder = builder2;
                    string2 = "https://image.tmdb.org/t/p/w342" + (String)it2;
                    builder2 = builder;
                } else {
                    string2 = null;
                }
                ImageRequest value$iv = ImageRequests_nonAndroidKt.crossfade((ImageRequest.Builder)builder2.data(string2).size(Size.ORIGINAL), (int)300).build();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            ImageRequest request2 = it2 = (ImageRequest)object;
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)14.0f));
            shape = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)ShadowKt.shadow-s4CzXII$default((Modifier)SizeKt.size-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)PosterWidth, (float)PosterHeight), (float)Dp.constructor-impl((float)24.0f), (Shape)((Shape)shape), (boolean)false, (long)0L, (long)0L, (int)28, null), (Shape)((Shape)shape)), (long)ColorKt.Color((long)4279900708L), null, (int)2, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.14f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)shape));
            Composer $composer$iv = $composer;
            $this$cache$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv, (boolean)false);
            builder = measurePolicy$iv;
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
            String string4 = anime.getName();
            builder = ContentScale.Companion.getCrop();
            Modifier modifier = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            SingletonAsyncImageKt.AsyncImage-10Xjiaw((Object)var3_4, (String)string4, (Modifier)modifier, null, null, null, (ContentScale)builder, (float)0.0f, null, (int)0, (boolean)false, (Composer)$composer2, (int)0x180180, (int)0, (int)1976);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DetailHeroKt.HeroPoster$lambda$2(anime2, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=509585915, startOffset=9550, endOffset=10435)
    private static final void BackButton(Function0<Unit> onBack, boolean focused, Modifier modifier, Composer $composer, int $changed, int n) {
        void var3_3;
        int $dirty;
        block19: {
            int n2;
            int n3;
            block18: {
                block17: {
                    $composer = $composer.startRestartGroup(509585915);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changedInstance(onBack) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(focused) ? 32 : 16;
                    }
                    if ((n & 4) == 0) break block17;
                    n3 = $dirty;
                    n2 = 384;
                    break block18;
                }
                if (($changed & 0x180) != 0) break block19;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object object;
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)509585915, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.BackButton (DetailHero.kt:237)");
            }
            Modifier modifier2 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)modifier, (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)(focused ? 0.8f : 0.5f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)(focused ? Dp.constructor-impl((float)3.0f) : Dp.constructor-impl((float)0.0f)), (long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape()));
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                modifier2 = $dirty = modifier2;
                MutableInteractionSource value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            it$iv = (MutableInteractionSource)object;
            Modifier value$iv = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)modifier2, (MutableInteractionSource)it$iv, null, (boolean)false, null, null, onBack, (int)28, null), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)10.0f));
            it$iv = Alignment.Companion.getCenterVertically();
            $this$cache$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            $this$cache$iv = (Arrangement.Horizontal)$this$cache$iv;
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
            ImageVector imageVector = ArrowBackKt.getArrowBack((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE);
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier3 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)"Volver", (Modifier)modifier3, (long)l, (Composer)$composer2, (int)3504, (int)0);
            TextKt.Text-Nvy7gAk((String)"Volver", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)14), null, (FontWeight)FontWeight.Companion.getMedium(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262058);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DetailHeroKt.BackButton$lambda$2(function0, (boolean)var1_1, (Modifier)var2_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1314329860, startOffset=10457, endOffset=11473)
    private static final void HeroMeta(Anime anime, Composer $composer, int $changed) {
        block16: {
            block13: {
                block15: {
                    block14: {
                        block12: {
                            $composer = $composer.startRestartGroup(1314329860);
                            $dirty = $changed;
                            if (($changed & 6) == 0) {
                                $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) != false ? 4 : 2;
                            }
                            if (!$composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) break block13;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart((int)1314329860, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.HeroMeta (DetailHero.kt:254)");
                            }
                            if ((v0 = anime.getAired()) == null || (v0 = StringsKt.take((String)v0, (int)4)) == null) break block14;
                            $dirty = v0;
                            text = v0;
                            if (v0.length() != 4) ** GOTO lbl-1000
                            $this$all$iv = text;
                            for (text = 0; text < $this$all$iv.length(); ++text) {
                                v1 = $this$all$iv.charAt(text);
                                var5_9 = v1;
                                var5_9 = v1;
                                if (Character.isDigit(v1)) continue;
                                v2 = false;
                                break block12;
                            }
                            v2 = true;
                        }
                        if (v2) {
                            v3 = true;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v3 = false;
                        }
                        v4 = v3 ? $dirty : null;
                        break block15;
                    }
                    v4 = null;
                }
                year = v4;
                v5 = new String[3];
                text = v5;
                v5[0] = year;
                text[1] = AnimeFunctionsKt.getTypeAnime(anime.getType());
                text[2] = AnimeFunctionsKt.getStatusAnime(anime.getStatus());
                details = CollectionsKt.joinToString$default((Iterable)CollectionsKt.listOfNotNull((Object[])text), (CharSequence)"   \u00b7   ", null, null, (int)0, null, null, (int)62, null);
                text = Alignment.Companion.getCenterVertically();
                var5_10 /* !! */  = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
                $this$all$iv = text;
                $composer$iv = $composer;
                modifier$iv = (Modifier)Modifier.Companion;
                measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
                $composer$iv$iv = $composer$iv;
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                var9_15 = ComposeUiNode.Companion.getConstructor();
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
                (RowScope)RowScopeInstance.INSTANCE;
                if (anime.getVoteAverage() > 0.0) {
                    $composer.startReplaceGroup(120678081);
                    var5_10 /* !! */  = StarKt.getStar((Icons.Rounded)Icons.Rounded.INSTANCE);
                    var27_16 = ColorKt.Color((long)4294951175L);
                    var7_13 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
                    IconKt.Icon-ww6aTOc((ImageVector)var5_10 /* !! */ , null, (Modifier)var7_13, (long)var27_16, (Composer)$composer, (int)3504, (int)0);
                    var5_10 /* !! */  = String.valueOf((double)MathKt.roundToInt((double)(anime.getVoteAverage() * 10.0)) / 10.0);
                    var8_14 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer, 6).getTitleSmall(), (long)0L, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)DetailHeroKt.TextShade, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFDFFF, null);
                    var32_17 = Color.Companion.getWhite-0d7_KjU();
                    var7_13 = FontWeight.Companion.getBold();
                    TextKt.Text-Nvy7gAk((String)var5_10 /* !! */ , null, (long)var32_17, null, (long)0L, null, (FontWeight)var7_13, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)var8_14, (Composer)$composer, (int)0x180180, (int)0, (int)131002);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(121078818);
                    $composer.endReplaceGroup();
                }
                var5_10 /* !! */  = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer, 6).getTitleSmall(), (long)0L, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)DetailHeroKt.TextShade, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFDFFF, null);
                var27_16 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.82f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                TextKt.Text-Nvy7gAk((String)var3_4, null, (long)var27_16, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)var5_10 /* !! */ , (Composer)$composer, (int)384, (int)0, (int)131066);
                $composer$iv$iv$iv.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block16;
            }
            $composer.skipToGroupEnd();
        }
        v6 = var1_1.endRestartGroup();
        if (v6 != null) {
            v6.updateScope((Function2)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, HeroMeta$lambda$2(com.darkdeveloper.kawaiianimes.domain.model.Anime int androidx.compose.runtime.Composer int ), (Landroidx/compose/runtime/Composer;Ljava/lang/Integer;)Lkotlin/Unit;)((Anime)var0, (int)var2_2));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1505802140, startOffset=11495, endOffset=12315)
    private static final void HeroGenres(Anime anime, Function1<? super String, Unit> onGenreClick, Composer $composer, int $changed) {
        void var2_2;
        $composer = $composer.startRestartGroup(1505802140);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onGenreClick) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            List genres;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1505802140, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.HeroGenres (DetailHero.kt:277)");
            }
            if ((genres = CollectionsKt.take((Iterable)anime.getGenres(), (int)5)).isEmpty()) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> DetailHeroKt.HeroGenres$lambda$0(anime, onGenreClick, $changed, arg_0, arg_1));
                    return;
                }
                return;
            }
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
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
            $composer2.startReplaceGroup(-1083779584);
            Iterable $this$forEachIndexed$iv = genres;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                Object object;
                Object object2;
                Function0 genre;
                int n;
                if ((n = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (String)item$iv;
                if (n > 0) {
                    $composer2.startReplaceGroup(622544099);
                    TextKt.Text-Nvy7gAk((String)"\u00b7", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.4f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)390, (int)0, (int)262138);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2119044976);
                    $composer2.endReplaceGroup();
                }
                String string2 = GenreUtilsKt.genreDisplayName((String)genre);
                function0 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getBodyMedium(), (long)0L, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)TextShade, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFDFFF, null);
                long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.78f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                Modifier modifier = (Modifier)Modifier.Companion;
                MutableInteractionSource $this$cache$iv = $composer2;
                Object it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Modifier modifier2;
                    modifier = modifier2 = modifier;
                    MutableInteractionSource value$iv = InteractionSourceKt.MutableInteractionSource();
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv;
                }
                Object object3 = $this$cache$iv = (MutableInteractionSource)object2;
                Object v4 = null;
                boolean bl = false;
                Object v6 = null;
                Object v7 = null;
                $this$cache$iv = $composer2;
                boolean invalid$iv = ($dirty & 0x70) == 32 | $composer.changed((Object)genre);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    it$iv = object3;
                    Modifier modifier3 = modifier;
                    genre = () -> DetailHeroKt.HeroGenres$lambda$1$0$1$0(onGenreClick, (String)genre);
                    modifier = modifier3;
                    object3 = it$iv;
                    v4 = null;
                    bl = false;
                    v6 = null;
                    v7 = null;
                    Function0 value$iv = genre;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                Function0 function02 = (Function0)object;
                Modifier modifier4 = ClickableKt.clickable-O2vRcR0$default((Modifier)modifier, (MutableInteractionSource)object3, v4, (boolean)bl, v6, v7, (Function0)function02, (int)28, null);
                TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier4, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)function0, (Composer)$composer2, (int)384, (int)0, (int)131064);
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
            Anime anime2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DetailHeroKt.HeroGenres$lambda$2(anime2, (Function1)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=361727177, startOffset=12379, endOffset=13404)
    public static final void HeroListActions(boolean isFavorite2, boolean isWatching2, boolean isView2, boolean isWatchLater2, Function0<Unit> onToggleFavorite, Function0<Unit> onToggleWatching, Function0<Unit> onToggleView, Function0<Unit> onToggleWatchLater, int focusedControl, Composer $composer, int $changed, int n) {
        int $dirty;
        block23: {
            int n2;
            int n3;
            block22: {
                block21: {
                    Intrinsics.checkNotNullParameter(onToggleFavorite, (String)"onToggleFavorite");
                    Intrinsics.checkNotNullParameter(onToggleWatching, (String)"onToggleWatching");
                    Intrinsics.checkNotNullParameter(onToggleView, (String)"onToggleView");
                    Intrinsics.checkNotNullParameter(onToggleWatchLater, (String)"onToggleWatchLater");
                    $composer = $composer.startRestartGroup(361727177);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed(isFavorite2) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(isWatching2) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed(isView2) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changed(isWatchLater2) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changedInstance(onToggleFavorite) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty |= $composer.changedInstance(onToggleWatching) ? 131072 : 65536;
                    }
                    if (($changed & 0x180000) == 0) {
                        $dirty |= $composer.changedInstance(onToggleView) ? 0x100000 : 524288;
                    }
                    if (($changed & 0xC00000) == 0) {
                        $dirty |= $composer.changedInstance(onToggleWatchLater) ? 0x800000 : 0x400000;
                    }
                    if ((n & 0x100) == 0) break block21;
                    n3 = $dirty;
                    n2 = 0x6000000;
                    break block22;
                }
                if (($changed & 0x6000000) != 0) break block23;
                n3 = $dirty;
                n2 = $composer.changed(focusedControl) ? 0x4000000 : 0x2000000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2492493) != 0x2492492, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if ((n & 0x100) != 0) {
                focusedControl = -1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)361727177, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.HeroListActions (DetailHero.kt:308)");
            }
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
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
            DetailHeroKt.HeroActionButton-uDo3WH8(FavoriteKt.getFavorite((Icons.Rounded)Icons.Rounded.INSTANCE), "Favorito", isFavorite2, ColorKt.Color((long)4293212469L), focusedControl == 2, onToggleFavorite, (Composer)$composer2, 0xC30 | 0x380 & $dirty << 6 | 0x70000 & $dirty << 3);
            DetailHeroKt.HeroActionButton-uDo3WH8(VisibilityKt.getVisibility((Icons.Rounded)Icons.Rounded.INSTANCE), "Viendo", isWatching2, ColorKt.Color((long)4283215696L), focusedControl == 3, onToggleWatching, (Composer)$composer2, 0xC30 | 0x380 & $dirty << 3 | 0x70000 & $dirty);
            DetailHeroKt.HeroActionButton-uDo3WH8(BookmarkKt.getBookmark((Icons.Rounded)Icons.Rounded.INSTANCE), "Terminado", isView2, ColorKt.Color((long)4294951175L), focusedControl == 4, onToggleView, (Composer)$composer2, 0xC30 | 0x380 & $dirty | 0x70000 & $dirty >> 3);
            DetailHeroKt.HeroActionButton-uDo3WH8(WatchLaterKt.getWatchLater((Icons.Rounded)Icons.Rounded.INSTANCE), "Ver despu\u00e9s", isWatchLater2, ColorKt.Color((long)4278238420L), focusedControl == 5, onToggleWatchLater, (Composer)$composer2, 0xC30 | 0x380 & $dirty >> 3 | 0x70000 & $dirty >> 6);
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DetailHeroKt.HeroListActions$lambda$1(bl, (boolean)var1_1, (boolean)var2_2, (boolean)var3_3, onToggleFavorite, onToggleWatching, onToggleView, onToggleWatchLater, focusedControl, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=860948221, startOffset=13467, endOffset=15041)
    private static final void HeroActionButton-uDo3WH8(ImageVector icon, String label, boolean active, long activeColor, boolean focused, Function0<Unit> onClick, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(860948221);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)icon) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)label) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(active) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(activeColor) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changed(focused) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)860948221, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.HeroActionButton (DetailHero.kt:326)");
            }
            State container$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(active ? activeColor : Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, null, (int)6, null)), (String)"heroActionContainer", null, (Composer)$composer, (int)432, (int)8);
            TooltipArea_desktopKt.TooltipArea((Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-112820862, (boolean)true, (arg_0, arg_1) -> DetailHeroKt.HeroActionButton_uDo3WH8$lambda$1(label, arg_0, arg_1), (Composer)$composer, (int)54)), null, (int)350, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-208311298, (boolean)true, (arg_0, arg_1) -> DetailHeroKt.HeroActionButton_uDo3WH8$lambda$2(focused, active, onClick, container$delegate, icon, label, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)24966, (int)10);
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
            ImageVector imageVector;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DetailHeroKt.HeroActionButton_uDo3WH8$lambda$3(imageVector, (String)var1_1, (boolean)var2_2, (long)var3_3, focused, onClick, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final long HeroActionButton_uDo3WH8$lambda$0(State<Color> $container$delegate) {
        State<Color> state2 = $container$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DetailHero$lambda$0$0$0$2$0$0(int $focusedControl, GraphicsLayerScope $this$graphicsLayer) {
        void var0_1;
        void var1_2;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        float scale = $focusedControl == 1 ? 1.06f : 1.0f;
        $this$graphicsLayer.setScaleX(scale);
        var1_2.setScaleY((float)var0_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=2111253918, startOffset=7585, endOffset=7847)
    private static final Unit DetailHero$lambda$0$0$0$2$1(String $playLabel, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)2111253918, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.DetailHero.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DetailHero.kt:171)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)PlayArrowKt.getPlayArrow((Icons.Rounded)Icons.Rounded.INSTANCE), null, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f)), (long)0L, (Composer)$composer, (int)432, (int)8);
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer, (int)6);
            FontWeight fontWeight = FontWeight.Companion.getBold();
            long l = TextUnitKt.getSp((int)16);
            TextKt.Text-Nvy7gAk((String)string2, null, (long)0L, null, (long)l, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)1597440, (int)0, (int)262062);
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
    private static final Unit DetailHero$lambda$1(Anime $anime, String $playLabel, Function0 $onBack, Function0 $onPlay, Function1 $onGenreClick, Modifier $modifier, int $focusedControl, Function2 $details, Function2 $actions, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DetailHeroKt.DetailHero($anime, (String)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, (Function1<? super String, Unit>)$onGenreClick, $modifier, $focusedControl, (Function2<? super Composer, ? super Integer, Unit>)$details, (Function2<? super Composer, ? super Integer, Unit>)$actions, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroBackdrop$lambda$2(Anime $anime, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        DetailHeroKt.HeroBackdrop($anime, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroPoster$lambda$2(Anime $anime, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        DetailHeroKt.HeroPoster($anime, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit BackButton$lambda$2(Function0 $onBack, boolean $focused, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DetailHeroKt.BackButton((Function0<Unit>)$onBack, (boolean)var1_1, (Modifier)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroMeta$lambda$2(Anime $anime, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        DetailHeroKt.HeroMeta($anime, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroGenres$lambda$0(Anime $anime, Function1 $onGenreClick, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        DetailHeroKt.HeroGenres($anime, (Function1<? super String, Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroGenres$lambda$1$0$1$0(Function1 $onGenreClick, String $genre) {
        void var1_1;
        $onGenreClick.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroGenres$lambda$2(Anime $anime, Function1 $onGenreClick, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        DetailHeroKt.HeroGenres($anime, (Function1<? super String, Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroListActions$lambda$1(boolean $isFavorite, boolean $isWatching, boolean $isView, boolean $isWatchLater, Function0 $onToggleFavorite, Function0 $onToggleWatching, Function0 $onToggleView, Function0 $onToggleWatchLater, int $focusedControl, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DetailHeroKt.HeroListActions($isFavorite, (boolean)var1_1, (boolean)var2_2, (boolean)var3_3, (Function0<Unit>)$onToggleFavorite, (Function0<Unit>)$onToggleWatching, (Function0<Unit>)$onToggleView, (Function0<Unit>)$onToggleWatchLater, $focusedControl, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-112820862, startOffset=13868, endOffset=14218)
    private static final Unit HeroActionButton_uDo3WH8$lambda$1(String $label, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-112820862, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.HeroActionButton.<anonymous> (DetailHero.kt:334)");
            }
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)12);
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)6.0f)))), (long)ColorKt.Color((long)3859812376L), null, (int)2, null), (float)Dp.constructor-impl((float)10.0f), (float)Dp.constructor-impl((float)6.0f));
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier, (long)l, null, (long)l2, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)24960, (int)0, (int)262120);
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
    private static final Unit HeroActionButton_uDo3WH8$lambda$2$0$0(boolean $focused, GraphicsLayerScope $this$graphicsLayer) {
        void var0_1;
        void var1_2;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        float scale = $focused ? 1.14f : 1.0f;
        $this$graphicsLayer.setScaleX(scale);
        var1_2.setScaleY((float)var0_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-208311298, startOffset=14253, endOffset=15039)
    private static final Unit HeroActionButton_uDo3WH8$lambda$2(boolean $focused, boolean $active, Function0 $onClick, State $container$delegate, ImageVector $icon, String $label, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var0_1;
            void var1_4;
            void var2_6;
            void var3_8;
            void measurePolicy$iv$iv;
            Function0 modifier$iv$iv;
            void contentAlignment$iv;
            Object object;
            Object object2;
            Composer $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-208311298, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.HeroActionButton.<anonymous> (DetailHero.kt:346)");
            }
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)48.0f));
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed($focused);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                modifier = invalid$iv = modifier;
                Function1 value$iv = arg_0 -> DetailHeroKt.HeroActionButton_uDo3WH8$lambda$2$0$0($focused, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            Function1 value$iv = (Function1)object2;
            State state2 = $container$delegate;
            $container$delegate = state2;
            $container$delegate = state2;
            Modifier modifier2 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier, (Function1)value$iv), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)((Color)state2.getValue()).unbox-impl(), null, (int)2, null), (float)($focused ? Dp.constructor-impl((float)3.0f) : Dp.constructor-impl((float)1.0f)), (long)($focused ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)($active ? 0.0f : 0.22f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape()));
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = modifier2;
                modifier2 = value$iv;
                MutableInteractionSource value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv;
            }
            value$iv = (MutableInteractionSource)object;
            value$iv = ClickableKt.clickable-O2vRcR0$default((Modifier)modifier2, (MutableInteractionSource)value$iv, null, (boolean)false, null, null, (Function0)$onClick, (int)28, null);
            $this$cache$iv = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            modifier$iv$iv = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)var3_8, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)((int)var2_6), (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier3 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)22.0f));
            IconKt.Icon-ww6aTOc((ImageVector)$icon, (String)$label, (Modifier)modifier3, (long)l, (Composer)var1_4, (int)3456, (int)0);
            var0_1.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var6_11;
            var6_11.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroActionButton_uDo3WH8$lambda$3(ImageVector $icon, String $label, boolean $active, long $activeColor, boolean $focused, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DetailHeroKt.HeroActionButton-uDo3WH8($icon, (String)var1_1, (boolean)var2_2, (long)var3_3, $focused, (Function0<Unit>)$onClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void var2_1;
        void var0;
        long v1$iv$iv = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv = Float.floatToRawIntBits(4.0f);
        TitleShadow = new Shadow(Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.92f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 26.0f, null);
        v1$iv$iv = Float.floatToRawIntBits(0.0f);
        v2$iv$iv = Float.floatToRawIntBits(2.0f);
        TextShade = new Shadow(Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), Offset.constructor-impl((long)(var0 << 32 | var2_1 & 0xFFFFFFFFL)), 14.0f, null);
        HeroHeight = Dp.constructor-impl((float)460.0f);
        PosterWidth = Dp.constructor-impl((float)190.0f);
        DetailsWidth = Dp.constructor-impl((float)290.0f);
        PosterHeight = Dp.constructor-impl((float)285.0f);
    }
}

