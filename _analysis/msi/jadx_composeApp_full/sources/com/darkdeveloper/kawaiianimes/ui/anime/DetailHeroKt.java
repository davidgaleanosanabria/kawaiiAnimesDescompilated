package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.TooltipArea_desktopKt;
import androidx.compose.foundation.TooltipPlacement;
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
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.ArrowBackKt;
import androidx.compose.material.icons.rounded.BookmarkKt;
import androidx.compose.material.icons.rounded.FavoriteKt;
import androidx.compose.material.icons.rounded.PlayArrowKt;
import androidx.compose.material.icons.rounded.StarKt;
import androidx.compose.material.icons.rounded.VisibilityKt;
import androidx.compose.material.icons.rounded.WatchLaterKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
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
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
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
import com.darkdeveloper.kawaiianimes.utils.AnimeFunctionsKt;
import com.darkdeveloper.kawaiianimes.utils.GenreUtilsKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DetailHero.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/DetailHeroKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u009d\u0001\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00072\u0013\b\u0002\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\u000f0\u0015¢\u0006\u0002\b\u001d2\u0013\b\u0002\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\u000f0\u0015¢\u0006\u0002\b\u001dH\u0001b\u0002\b\u001db\f\b \u0012\b\b!\u0012\u0004\b\b(\"¢\u0006\u0002\u0010\u001f\u001a'\u0010#\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003b\u0002\b\u001db\f\b%\u0012\b\b&\u0012\u0004\b\b('¢\u0006\u0002\u0010$\u001a'\u0010(\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003b\u0002\b\u001db\f\b%\u0012\b\b&\u0012\u0004\b\b('¢\u0006\u0002\u0010$\u001a?\u0010)\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\u0006\u0010*\u001a\u00020+2\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0003b\u0002\b\u001db\f\b%\u0012\b\b&\u0012\u0004\b\b('¢\u0006\u0002\u0010,\u001a'\u0010-\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003b\u0002\b\u001db\f\b%\u0012\b\b&\u0012\u0004\b\b('¢\u0006\u0002\u0010$\u001a;\u0010.\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u0018H\u0003b\u0002\b\u001db\f\b%\u0012\b\b&\u0012\u0004\b\b('¢\u0006\u0002\u0010/\u001a\u0081\u0001\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020+2\u0006\u00102\u001a\u00020+2\u0006\u00103\u001a\u00020+2\u0006\u00104\u001a\u00020+2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u0007H\u0001b\u0002\b\u001db\f\b%\u0012\b\b&\u0012\u0004\b\b('¢\u0006\u0002\u00109\u001aW\u0010:\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020+2\u0006\u0010?\u001a\u00020@2\u0006\u0010*\u001a\u00020+2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015H\u0003b\u0002\b\u001db\f\b%\u0012\b\b&\u0012\u0004\b\b('¢\u0006\u0004\bB\u0010C\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u0010\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\r\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005¨\u0006D²\u0006\n\u0010E\u001a\u00020@X\u008a\u0084\u0002"}, d2 = {"TitleShadow", "Landroidx/compose/ui/graphics/Shadow;", "TextShade", "HeroHeight", "Landroidx/compose/ui/unit/Dp;", "F", "NO_FOCUS", "", "CONTROL_BACK", "CONTROL_PLAY", "CONTROL_FIRST_ACTION", "PosterWidth", "DetailsWidth", "PosterHeight", "DetailHero", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "playLabel", "", "onBack", "Lkotlin/Function0;", "onPlay", "onGenreClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "focusedControl", "details", "Landroidx/compose/runtime/Composable;", "actions", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]", "HeroBackdrop", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "HeroPoster", "BackButton", "focused", "", "(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "HeroMeta", "HeroGenres", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "HeroListActions", "isFavorite", "isWatching", "isView", "isWatchLater", "onToggleFavorite", "onToggleWatching", "onToggleView", "onToggleWatchLater", "(ZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/Composer;II)V", "HeroActionButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "active", "activeColor", "Landroidx/compose/ui/graphics/Color;", "onClick", "HeroActionButton-uDo3WH8", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZJZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "container"})
@SourceDebugExtension({"SMAP\nDetailHero.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailHero.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/DetailHeroKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 12 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 14 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 15 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,365:1\n70#2:366\n67#2,9:367\n70#2:516\n67#2,9:517\n77#2:551\n77#2:559\n70#2:567\n67#2,9:568\n77#2:602\n70#2:613\n67#2,9:614\n77#2:648\n70#2:842\n68#2,8:843\n77#2:877\n81#3,6:376\n88#3,6:391\n81#3,6:407\n88#3,6:422\n81#3,6:438\n88#3,6:453\n81#3,6:477\n88#3,6:492\n96#3:510\n96#3:514\n81#3,6:526\n88#3,6:541\n96#3:550\n96#3:554\n96#3:558\n81#3,6:577\n88#3,6:592\n96#3:601\n81#3,6:623\n88#3,6:638\n96#3:647\n81#3,6:664\n88#3,6:679\n96#3:689\n81#3,6:705\n88#3,6:720\n96#3:730\n81#3,6:744\n88#3,6:759\n96#3:783\n81#3,6:797\n88#3,6:812\n96#3:821\n81#3,6:851\n88#3,6:866\n96#3:876\n402#4,9:382\n411#4:397\n402#4,9:413\n411#4:428\n402#4,9:444\n411#4:459\n402#4,9:483\n411#4:498\n412#4,2:508\n412#4,2:512\n402#4,9:532\n411#4,3:547\n412#4,2:552\n412#4,2:556\n402#4,9:583\n411#4,3:598\n402#4,9:629\n411#4,3:644\n402#4,9:670\n411#4:685\n412#4,2:687\n402#4,9:711\n411#4:726\n412#4,2:728\n402#4,9:750\n411#4:765\n412#4,2:781\n402#4,9:803\n411#4,3:818\n402#4,9:857\n411#4:872\n412#4,2:874\n142#5:398\n142#5:399\n142#5:400\n142#5:461\n142#5:462\n142#5:463\n142#5:464\n142#5:465\n142#5:499\n142#5:506\n142#5:507\n142#5:610\n142#5:611\n142#5:612\n142#5:649\n142#5:656\n142#5:657\n142#5:686\n142#5:693\n142#5:727\n142#5:732\n142#5:785\n142#5:824\n142#5:825\n142#5:826\n142#5:827\n142#5:828\n142#5:835\n142#5:873\n142#5:886\n142#5:887\n142#5:888\n142#5:889\n99#6,6:401\n99#6:466\n95#6,10:467\n106#6:511\n106#6:555\n99#6,6:658\n106#6:690\n99#6:694\n95#6,10:695\n106#6:731\n99#6:733\n95#6,10:734\n106#6:784\n99#6:786\n95#6,10:787\n106#6:822\n87#7:429\n85#7,8:430\n94#7:515\n1#8:460\n1047#9,6:500\n1047#9,6:561\n1047#9,6:604\n1047#9,6:650\n1047#9,6:768\n1047#9,6:774\n1047#9,6:829\n1047#9,6:836\n75#10:560\n75#10:603\n1092#11,2:691\n2208#12,2:766\n2210#12:780\n85#13:823\n30#14:878\n30#14:882\n53#15,3:879\n53#15,3:883\n*S KotlinDebug\n*F\n+ 1 DetailHero.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/DetailHeroKt\n*L\n92#1:366\n92#1:367,9\n179#1:516\n179#1:517,9\n179#1:551\n92#1:559\n195#1:567\n195#1:568,9\n195#1:602\n220#1:613\n220#1:614,9\n220#1:648\n347#1:842\n347#1:843,8\n347#1:877\n92#1:376,6\n92#1:391,6\n121#1:407,6\n121#1:422,6\n130#1:438,6\n130#1:453,6\n158#1:477,6\n158#1:492,6\n158#1:510\n130#1:514\n179#1:526,6\n179#1:541,6\n179#1:550\n121#1:554\n92#1:558\n195#1:577,6\n195#1:592,6\n195#1:601\n220#1:623,6\n220#1:638,6\n220#1:647\n239#1:664,6\n239#1:679,6\n239#1:689\n259#1:705,6\n259#1:720,6\n259#1:730\n281#1:744,6\n281#1:759,6\n281#1:783\n310#1:797,6\n310#1:812,6\n310#1:821\n347#1:851,6\n347#1:866,6\n347#1:876\n92#1:382,9\n92#1:397\n121#1:413,9\n121#1:428\n130#1:444,9\n130#1:459\n158#1:483,9\n158#1:498\n158#1:508,2\n130#1:512,2\n179#1:532,9\n179#1:547,3\n121#1:552,2\n92#1:556,2\n195#1:583,9\n195#1:598,3\n220#1:629,9\n220#1:644,3\n239#1:670,9\n239#1:685\n239#1:687,2\n259#1:711,9\n259#1:726\n259#1:728,2\n281#1:750,9\n281#1:765\n281#1:781,2\n310#1:803,9\n310#1:818,3\n347#1:857,9\n347#1:872\n347#1:874,2\n119#1:398\n125#1:399\n126#1:400\n144#1:461\n153#1:462\n155#1:463\n157#1:464\n158#1:465\n161#1:499\n168#1:506\n170#1:507\n219#1:610\n223#1:611\n226#1:612\n243#1:649\n245#1:656\n247#1:657\n249#1:686\n259#1:693\n261#1:727\n281#1:732\n310#1:785\n172#1:824\n173#1:825\n340#1:826\n342#1:827\n349#1:828\n357#1:835\n361#1:873\n70#1:886\n75#1:887\n76#1:888\n77#1:889\n121#1:401,6\n158#1:466\n158#1:467,10\n158#1:511\n121#1:555\n239#1:658,6\n239#1:690\n259#1:694\n259#1:695,10\n259#1:731\n281#1:733\n281#1:734,10\n281#1:784\n310#1:786\n310#1:787,10\n310#1:822\n130#1:429\n130#1:430,8\n130#1:515\n163#1:500,6\n188#1:561,6\n212#1:604,6\n244#1:650,6\n289#1:768,6\n291#1:774,6\n350#1:829,6\n358#1:836,6\n187#1:560\n211#1:603\n256#1:691,2\n282#1:766,2\n282#1:780\n328#1:823\n68#1:878\n69#1:882\n68#1:879,3\n69#1:883,3\n*E\n"})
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

    private static final Unit DetailHero$lambda$1(Anime $anime, String $playLabel, Function0 $onBack, Function0 $onPlay, Function1 $onGenreClick, Modifier $modifier, int $focusedControl, Function2 $details, Function2 $actions, int $$changed, int $$default, Composer $composer, int $force) {
        DetailHero($anime, $playLabel, $onBack, $onPlay, $onGenreClick, $modifier, $focusedControl, $details, $actions, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit HeroBackdrop$lambda$2(Anime $anime, int $$changed, Composer $composer, int $force) {
        HeroBackdrop($anime, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit HeroPoster$lambda$2(Anime $anime, int $$changed, Composer $composer, int $force) {
        HeroPoster($anime, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit BackButton$lambda$2(Function0 $onBack, boolean $focused, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        BackButton($onBack, $focused, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit HeroMeta$lambda$2(Anime $anime, int $$changed, Composer $composer, int $force) {
        HeroMeta($anime, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit HeroGenres$lambda$0(Anime $anime, Function1 $onGenreClick, int $$changed, Composer $composer, int $force) {
        HeroGenres($anime, $onGenreClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit HeroGenres$lambda$2(Anime $anime, Function1 $onGenreClick, int $$changed, Composer $composer, int $force) {
        HeroGenres($anime, $onGenreClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit HeroListActions$lambda$1(boolean $isFavorite, boolean $isWatching, boolean $isView, boolean $isWatchLater, Function0 $onToggleFavorite, Function0 $onToggleWatching, Function0 $onToggleView, Function0 $onToggleWatchLater, int $focusedControl, int $$changed, int $$default, Composer $composer, int $force) {
        HeroListActions($isFavorite, $isWatching, $isView, $isWatchLater, $onToggleFavorite, $onToggleWatching, $onToggleView, $onToggleWatchLater, $focusedControl, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit HeroActionButton_uDo3WH8$lambda$3(ImageVector $icon, String $label, boolean $active, long $activeColor, boolean $focused, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        m765HeroActionButtonuDo3WH8($icon, $label, $active, $activeColor, $focused, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    static {
        long j = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.92f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
        long v1$iv$iv = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv = Float.floatToRawIntBits(4.0f);
        TitleShadow = new Shadow(j, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 26.0f, (DefaultConstructorMarker) null);
        long j2 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
        long v1$iv$iv2 = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv2 = Float.floatToRawIntBits(2.0f);
        TextShade = new Shadow(j2, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 14.0f, (DefaultConstructorMarker) null);
        HeroHeight = Dp.constructor-impl(460.0f);
        PosterWidth = Dp.constructor-impl(190.0f);
        DetailsWidth = Dp.constructor-impl(290.0f);
        PosterHeight = Dp.constructor-impl(285.0f);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0204  */
    /* JADX WARN: Code duplicated, block: B:103:0x0280  */
    /* JADX WARN: Code duplicated, block: B:106:0x0294  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:110:0x042d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0431  */
    /* JADX WARN: Code duplicated, block: B:114:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:117:0x0508  */
    /* JADX WARN: Code duplicated, block: B:118:0x0514  */
    /* JADX WARN: Code duplicated, block: B:121:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:124:0x0608  */
    /* JADX WARN: Code duplicated, block: B:125:0x0614  */
    /* JADX WARN: Code duplicated, block: B:128:0x0703  */
    /* JADX WARN: Code duplicated, block: B:130:0x0712  */
    /* JADX WARN: Code duplicated, block: B:131:0x0716  */
    /* JADX WARN: Code duplicated, block: B:133:0x071a  */
    /* JADX WARN: Code duplicated, block: B:136:0x072a  */
    /* JADX WARN: Code duplicated, block: B:138:0x072e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0733  */
    /* JADX WARN: Code duplicated, block: B:140:0x0737  */
    /* JADX WARN: Code duplicated, block: B:143:0x073f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0752  */
    /* JADX WARN: Code duplicated, block: B:147:0x08c9  */
    /* JADX WARN: Code duplicated, block: B:150:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:151:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:154:0x0965  */
    /* JADX WARN: Code duplicated, block: B:155:0x0969  */
    /* JADX WARN: Code duplicated, block: B:158:0x097a  */
    /* JADX WARN: Code duplicated, block: B:160:0x0985  */
    /* JADX WARN: Code duplicated, block: B:164:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:165:0x09ef  */
    /* JADX WARN: Code duplicated, block: B:168:0x0af2  */
    /* JADX WARN: Code duplicated, block: B:171:0x0b06  */
    /* JADX WARN: Code duplicated, block: B:172:0x0b12  */
    /* JADX WARN: Code duplicated, block: B:176:0x0ba3  */
    /* JADX WARN: Code duplicated, block: B:179:0x0bb5  */
    /* JADX WARN: Code duplicated, block: B:182:0x0bd3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x011b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0122  */
    /* JADX WARN: Code duplicated, block: B:55:0x012a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0138  */
    /* JADX WARN: Code duplicated, block: B:58:0x013d  */
    /* JADX WARN: Code duplicated, block: B:62:0x014b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0152  */
    /* JADX WARN: Code duplicated, block: B:65:0x015a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0168  */
    /* JADX WARN: Code duplicated, block: B:68:0x016d  */
    /* JADX WARN: Code duplicated, block: B:72:0x017b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0182  */
    /* JADX WARN: Code duplicated, block: B:75:0x018a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0198  */
    /* JADX WARN: Code duplicated, block: B:78:0x019d  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f5  */
    @FunctionKeyMeta(key = 1732162130, startOffset = 3630, endOffset = 7994)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    public static final void DetailHero(Anime anime, String playLabel, Function0<Unit> function0, Function0<Unit> function1, Function1<? super String, Unit> function2, Modifier modifier, int focusedControl, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        boolean z2;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        String it;
        String str;
        String alt;
        Function0 factory$iv$iv$iv4;
        Modifier modifier2;
        boolean z3;
        boolean invalid$iv;
        Object obj;
        Modifier modifier3;
        Function0 factory$iv$iv$iv5;
        boolean z4;
        boolean z5;
        Intrinsics.checkNotNullParameter(anime, "anime");
        Intrinsics.checkNotNullParameter(playLabel, "playLabel");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onPlay");
        Intrinsics.checkNotNullParameter(function2, "onGenreClick");
        Composer $composer2 = $composer.startRestartGroup(1732162130);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(anime) : $composer2.changedInstance(anime) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(playLabel) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ((i & 32) == 0) {
            if (($changed & 196608) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 131072 : 65536;
            }
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(focusedControl)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i6 = $dirty;
                        if ($composer2.changedInstance(function3)) {
                            i7 = 8388608;
                        } else {
                            i7 = 4194304;
                        }
                    }
                    if ((i & 256) != 0) {
                        if (($changed & 100663296) == 0) {
                            i8 = $dirty;
                            if ($composer2.changedInstance(function4)) {
                                i9 = 67108864;
                            } else {
                                i9 = 33554432;
                            }
                        }
                        if (($dirty & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 32) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 64) != 0) {
                                focusedControl = -1;
                            }
                            if ((i & 128) != 0) {
                                ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt = ComposableSingletons$DetailHeroKt.INSTANCE;
                                function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
                            }
                            if ((i & 256) != 0) {
                                ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt2 = ComposableSingletons$DetailHeroKt.INSTANCE;
                                function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
                            }
                            long pageColor = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
                            Modifier modifier$iv = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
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
                            BoxScope $this$DetailHero_u24lambda_u240 = BoxScopeInstance.INSTANCE;
                            HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
                            BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                            BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                            if (focusedControl == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u240.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
                            Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u240.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
                            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getBottom();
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
                            RowScope $this$DetailHero_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
                            HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
                            Modifier modifier$iv3 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getBottom();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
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
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
                            it = anime.getNameAlternative();
                            if (it != null) {
                                if (StringsKt.isBlank(it)) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                                if (z4 || Intrinsics.areEqual(it, anime.getName())) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                                if (z5) {
                                    str = it;
                                } else {
                                    str = null;
                                }
                            } else {
                                str = null;
                            }
                            alt = str;
                            if (str == null) {
                                $composer2.startReplaceGroup(2069916941);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(2069916942);
                                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                                TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                                Unit unit = Unit.INSTANCE;
                                $composer2.endReplaceGroup();
                                Unit unit2 = Unit.INSTANCE;
                            }
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                            HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                            HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                            Modifier modifier$iv4 = Modifier.Companion;
                            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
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
                            RowScope rowScope = RowScopeInstance.INSTANCE;
                            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                            modifier2 = Modifier.Companion;
                            if (($dirty & 3670016) == 1048576) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            invalid$iv = z3;
                            Object it$iv = $composer2.rememberedValue();
                            if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                int i10 = focusedControl;
                                Object value$iv = (v1) -> {
                                    return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                                };
                                modifier2 = modifier2;
                                $composer2.updateRememberedValue(value$iv);
                                obj = value$iv;
                            } else {
                                obj = it$iv;
                            }
                            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
                            if (focusedControl == 1) {
                                $composer2.startReplaceGroup(1054684152);
                                Modifier modifier4 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                                $composer2.endReplaceGroup();
                                modifier3 = modifier4;
                            } else {
                                $composer2.startReplaceGroup(1054686646);
                                $composer2.endReplaceGroup();
                                modifier3 = Modifier.Companion;
                            }
                            ButtonKt.Button(function1, modifierGraphicsLayer.then(modifier3), false, shape, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                                return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
                            }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
                            function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
                            $composer2.endNode();
                            $composer2.endNode();
                            Modifier modifier$iv5 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
                            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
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
                            BoxScope boxScope = BoxScopeInstance.INSTANCE;
                            function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
                            $composer2.endNode();
                            $composer2.endNode();
                            $composer2.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier5 = modifier;
                            int i11 = focusedControl;
                            Function2<? super Composer, ? super Integer, Unit> function5 = function3;
                            Function2<? super Composer, ? super Integer, Unit> function6 = function4;
                            scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                                return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                            });
                        }
                    }
                    i8 = $dirty;
                    i9 = 100663296;
                    $dirty = i8 | i9;
                    if (($dirty & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            focusedControl = -1;
                        }
                        if ((i & 128) != 0) {
                            ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt3 = ComposableSingletons$DetailHeroKt.INSTANCE;
                            function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
                        }
                        if ((i & 256) != 0) {
                            ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt4 = ComposableSingletons$DetailHeroKt.INSTANCE;
                            function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
                        }
                        long pageColor2 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
                        Modifier modifier$iv6 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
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
                        BoxScope $this$DetailHero_u24lambda_u241 = BoxScopeInstance.INSTANCE;
                        HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
                        BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                        BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor2))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                        if (focusedControl == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u241.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
                        Modifier modifier$iv7 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u241.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
                        Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getBottom();
                        MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 54);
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
                        RowScope $this$DetailHero_u24lambda_u240_u241 = RowScopeInstance.INSTANCE;
                        HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
                        Modifier modifier$iv8 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u241, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getBottom();
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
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
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
                        it = anime.getNameAlternative();
                        if (it != null) {
                            if (StringsKt.isBlank(it)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                str = it;
                            } else {
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                        alt = str;
                        if (str == null) {
                            $composer2.startReplaceGroup(2069916941);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(2069916942);
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                            TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                            Unit unit3 = Unit.INSTANCE;
                            $composer2.endReplaceGroup();
                            Unit unit4 = Unit.INSTANCE;
                        }
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                        HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                        HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                        Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                        Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                        Modifier modifier$iv9 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 54);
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
                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                        Shape shape2 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                        modifier2 = Modifier.Companion;
                        if (($dirty & 3670016) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv = z3;
                        Object it$iv2 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            int i12 = focusedControl;
                            Object value$iv2 = (v1) -> {
                                return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv2);
                            obj = value$iv2;
                        } else {
                            int i13 = focusedControl;
                            Object value$iv3 = (v1) -> {
                                return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv3);
                            obj = value$iv3;
                        }
                        Modifier modifierGraphicsLayer2 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
                        if (focusedControl == 1) {
                            $composer2.startReplaceGroup(1054684152);
                            Modifier modifier6 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                            $composer2.endReplaceGroup();
                            modifier3 = modifier6;
                        } else {
                            $composer2.startReplaceGroup(1054686646);
                            $composer2.endReplaceGroup();
                            modifier3 = Modifier.Companion;
                        }
                        ButtonKt.Button(function1, modifierGraphicsLayer2.then(modifier3), false, shape2, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                            return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
                        }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
                        function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
                        $composer2.endNode();
                        $composer2.endNode();
                        Modifier modifier$iv10 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
                        MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
                        factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv5);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                        function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
                        $composer2.endNode();
                        $composer2.endNode();
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier7 = modifier;
                        int i14 = focusedControl;
                        Function2<? super Composer, ? super Integer, Unit> function7 = function3;
                        Function2<? super Composer, ? super Integer, Unit> function8 = function4;
                        scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                            return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                        });
                    }
                }
                i6 = $dirty;
                i7 = User32.WS_CAPTION;
                $dirty = i6 | i7;
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i8 = $dirty;
                        if ($composer2.changedInstance(function4)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                    }
                    if (($dirty & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            focusedControl = -1;
                        }
                        if ((i & 128) != 0) {
                            ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt5 = ComposableSingletons$DetailHeroKt.INSTANCE;
                            function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
                        }
                        if ((i & 256) != 0) {
                            ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt6 = ComposableSingletons$DetailHeroKt.INSTANCE;
                            function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
                        }
                        long pageColor3 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
                        Modifier modifier$iv11 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
                        MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                        BoxScope $this$DetailHero_u24lambda_u242 = BoxScopeInstance.INSTANCE;
                        HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
                        BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                        BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor3, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor3))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                        if (focusedControl == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u242.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
                        Modifier modifier$iv12 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u242.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
                        Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getBottom();
                        MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer2, 54);
                        int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                        RowScope $this$DetailHero_u24lambda_u240_u242 = RowScopeInstance.INSTANCE;
                        HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
                        Modifier modifier$iv13 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u242, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getBottom();
                        Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 6);
                        int compositeKeyHash$iv$iv13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer2, modifier$iv13);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, Integer.valueOf(compositeKeyHash$iv$iv13), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv13, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                        ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
                        it = anime.getNameAlternative();
                        if (it != null) {
                            if (StringsKt.isBlank(it)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                str = it;
                            } else {
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                        alt = str;
                        if (str == null) {
                            $composer2.startReplaceGroup(2069916941);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(2069916942);
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                            TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                            Unit unit5 = Unit.INSTANCE;
                            $composer2.endReplaceGroup();
                            Unit unit6 = Unit.INSTANCE;
                        }
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                        HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                        HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                        Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                        Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
                        Modifier modifier$iv14 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer2, 54);
                        int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv14);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, Integer.valueOf(compositeKeyHash$iv$iv14), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv14, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope3 = RowScopeInstance.INSTANCE;
                        Shape shape3 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                        modifier2 = Modifier.Companion;
                        if (($dirty & 3670016) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv = z3;
                        Object it$iv3 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            int i15 = focusedControl;
                            Object value$iv4 = (v1) -> {
                                return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv4);
                            obj = value$iv4;
                        } else {
                            int i16 = focusedControl;
                            Object value$iv5 = (v1) -> {
                                return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv5);
                            obj = value$iv5;
                        }
                        Modifier modifierGraphicsLayer3 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
                        if (focusedControl == 1) {
                            $composer2.startReplaceGroup(1054684152);
                            Modifier modifier8 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                            $composer2.endReplaceGroup();
                            modifier3 = modifier8;
                        } else {
                            $composer2.startReplaceGroup(1054686646);
                            $composer2.endReplaceGroup();
                            modifier3 = Modifier.Companion;
                        }
                        ButtonKt.Button(function1, modifierGraphicsLayer3.then(modifier3), false, shape3, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                            return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
                        }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
                        function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
                        $composer2.endNode();
                        $composer2.endNode();
                        Modifier modifier$iv15 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
                        MeasurePolicy measurePolicy$iv15 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv15);
                        factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv5);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, Integer.valueOf(compositeKeyHash$iv$iv15), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv15, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                        function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
                        $composer2.endNode();
                        $composer2.endNode();
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier9 = modifier;
                        int i17 = focusedControl;
                        Function2<? super Composer, ? super Integer, Unit> function9 = function3;
                        Function2<? super Composer, ? super Integer, Unit> function10 = function4;
                        scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                            return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 100663296;
                $dirty = i8 | i9;
                if (($dirty & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        focusedControl = -1;
                    }
                    if ((i & 128) != 0) {
                        ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt7 = ComposableSingletons$DetailHeroKt.INSTANCE;
                        function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
                    }
                    if ((i & 256) != 0) {
                        ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt8 = ComposableSingletons$DetailHeroKt.INSTANCE;
                        function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
                    }
                    long pageColor4 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
                    Modifier modifier$iv16 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
                    MeasurePolicy measurePolicy$iv16 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer2, modifier$iv16);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv16 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, Integer.valueOf(compositeKeyHash$iv$iv16), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv16, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                    BoxScope $this$DetailHero_u24lambda_u243 = BoxScopeInstance.INSTANCE;
                    HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor4, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor4))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                    if (focusedControl == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u243.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
                    Modifier modifier$iv17 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u243.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
                    Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getBottom();
                    MeasurePolicy measurePolicy$iv17 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer2, 54);
                    int compositeKeyHash$iv$iv17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv17 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer2, modifier$iv17);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv17 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, measurePolicy$iv17, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, localMap$iv$iv17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, Integer.valueOf(compositeKeyHash$iv$iv17), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv17, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$DetailHero_u24lambda_u240_u243 = RowScopeInstance.INSTANCE;
                    HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
                    Modifier modifier$iv18 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u243, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getBottom();
                    Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv18 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 6);
                    int compositeKeyHash$iv$iv18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv18 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer2, modifier$iv18);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv18 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, measurePolicy$iv18, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, localMap$iv$iv18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, Integer.valueOf(compositeKeyHash$iv$iv18), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv18, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
                    it = anime.getNameAlternative();
                    if (it != null) {
                        if (StringsKt.isBlank(it)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            str = it;
                        } else {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                    alt = str;
                    if (str == null) {
                        $composer2.startReplaceGroup(2069916941);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(2069916942);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                        TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                        Unit unit7 = Unit.INSTANCE;
                        $composer2.endReplaceGroup();
                        Unit unit8 = Unit.INSTANCE;
                    }
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                    HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                    HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                    Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv19 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv19 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer2, 54);
                    int compositeKeyHash$iv$iv19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv19 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer2, modifier$iv19);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv19 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, measurePolicy$iv19, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, localMap$iv$iv19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, Integer.valueOf(compositeKeyHash$iv$iv19), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv19, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, materialized$iv$iv19, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope4 = RowScopeInstance.INSTANCE;
                    Shape shape4 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                    modifier2 = Modifier.Companion;
                    if (($dirty & 3670016) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z3;
                    Object it$iv4 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        int i18 = focusedControl;
                        Object value$iv6 = (v1) -> {
                            return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv6);
                        obj = value$iv6;
                    } else {
                        int i19 = focusedControl;
                        Object value$iv7 = (v1) -> {
                            return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv7);
                        obj = value$iv7;
                    }
                    Modifier modifierGraphicsLayer4 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
                    if (focusedControl == 1) {
                        $composer2.startReplaceGroup(1054684152);
                        Modifier modifier10 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                        $composer2.endReplaceGroup();
                        modifier3 = modifier10;
                    } else {
                        $composer2.startReplaceGroup(1054686646);
                        $composer2.endReplaceGroup();
                        modifier3 = Modifier.Companion;
                    }
                    ButtonKt.Button(function1, modifierGraphicsLayer4.then(modifier3), false, shape4, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                        return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
                    }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
                    function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
                    $composer2.endNode();
                    $composer2.endNode();
                    Modifier modifier$iv110 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
                    MeasurePolicy measurePolicy$iv110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv110 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv110);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv5);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv110 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, measurePolicy$iv110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, localMap$iv$iv110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, Integer.valueOf(compositeKeyHash$iv$iv110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, materialized$iv$iv110, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                    function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
                    $composer2.endNode();
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier11 = modifier;
                    int i110 = focusedControl;
                    Function2<? super Composer, ? super Integer, Unit> function11 = function3;
                    Function2<? super Composer, ? super Integer, Unit> function12 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                }
            }
            i4 = $dirty;
            i5 = 1572864;
            $dirty = i4 | i5;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                }
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i8 = $dirty;
                        if ($composer2.changedInstance(function4)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                    }
                    if (($dirty & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            focusedControl = -1;
                        }
                        if ((i & 128) != 0) {
                            ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt9 = ComposableSingletons$DetailHeroKt.INSTANCE;
                            function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
                        }
                        if ((i & 256) != 0) {
                            ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt10 = ComposableSingletons$DetailHeroKt.INSTANCE;
                            function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
                        }
                        long pageColor5 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
                        Modifier modifier$iv111 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
                        MeasurePolicy measurePolicy$iv111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv111 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv111 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, measurePolicy$iv111, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, localMap$iv$iv111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, Integer.valueOf(compositeKeyHash$iv$iv111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
                        BoxScope $this$DetailHero_u24lambda_u244 = BoxScopeInstance.INSTANCE;
                        HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
                        BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                        BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor5, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor5))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                        if (focusedControl == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u244.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
                        Modifier modifier$iv112 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u244.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
                        Alignment.Vertical verticalAlignment$iv9 = Alignment.Companion.getBottom();
                        MeasurePolicy measurePolicy$iv112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, verticalAlignment$iv9, $composer2, 54);
                        int compositeKeyHash$iv$iv112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv112 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv112);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv112 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, measurePolicy$iv112, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, localMap$iv$iv112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, Integer.valueOf(compositeKeyHash$iv$iv112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, materialized$iv$iv112, ComposeUiNode.Companion.getSetModifier());
                        RowScope $this$DetailHero_u24lambda_u240_u244 = RowScopeInstance.INSTANCE;
                        HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
                        Modifier modifier$iv113 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u244, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getBottom();
                        Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, 6);
                        int compositeKeyHash$iv$iv113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv113 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv113);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv113 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, measurePolicy$iv113, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, localMap$iv$iv113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, Integer.valueOf(compositeKeyHash$iv$iv113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, materialized$iv$iv113, ComposeUiNode.Companion.getSetModifier());
                        ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
                        it = anime.getNameAlternative();
                        if (it != null) {
                            if (StringsKt.isBlank(it)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                str = it;
                            } else {
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                        alt = str;
                        if (str == null) {
                            $composer2.startReplaceGroup(2069916941);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(2069916942);
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                            TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                            Unit unit9 = Unit.INSTANCE;
                            $composer2.endReplaceGroup();
                            Unit unit10 = Unit.INSTANCE;
                        }
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                        HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                        HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                        Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                        Alignment.Vertical verticalAlignment$iv10 = Alignment.Companion.getCenterVertically();
                        Modifier modifier$iv114 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, verticalAlignment$iv10, $composer2, 54);
                        int compositeKeyHash$iv$iv114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv114 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv114);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv114 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, measurePolicy$iv114, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, localMap$iv$iv114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, Integer.valueOf(compositeKeyHash$iv$iv114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, materialized$iv$iv114, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope5 = RowScopeInstance.INSTANCE;
                        Shape shape5 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                        modifier2 = Modifier.Companion;
                        if (($dirty & 3670016) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv = z3;
                        Object it$iv5 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            int i111 = focusedControl;
                            Object value$iv8 = (v1) -> {
                                return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv8);
                            obj = value$iv8;
                        } else {
                            int i112 = focusedControl;
                            Object value$iv9 = (v1) -> {
                                return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv9);
                            obj = value$iv9;
                        }
                        Modifier modifierGraphicsLayer5 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
                        if (focusedControl == 1) {
                            $composer2.startReplaceGroup(1054684152);
                            Modifier modifier12 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                            $composer2.endReplaceGroup();
                            modifier3 = modifier12;
                        } else {
                            $composer2.startReplaceGroup(1054686646);
                            $composer2.endReplaceGroup();
                            modifier3 = Modifier.Companion;
                        }
                        ButtonKt.Button(function1, modifierGraphicsLayer5.then(modifier3), false, shape5, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                            return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
                        }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
                        function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
                        $composer2.endNode();
                        $composer2.endNode();
                        Modifier modifier$iv115 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
                        MeasurePolicy measurePolicy$iv115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv115 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv115);
                        factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv5);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv115 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, measurePolicy$iv115, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, localMap$iv$iv115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, Integer.valueOf(compositeKeyHash$iv$iv115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                        function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
                        $composer2.endNode();
                        $composer2.endNode();
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier13 = modifier;
                        int i113 = focusedControl;
                        Function2<? super Composer, ? super Integer, Unit> function13 = function3;
                        Function2<? super Composer, ? super Integer, Unit> function14 = function4;
                        scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                            return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 100663296;
                $dirty = i8 | i9;
                if (($dirty & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        focusedControl = -1;
                    }
                    if ((i & 128) != 0) {
                        ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt11 = ComposableSingletons$DetailHeroKt.INSTANCE;
                        function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
                    }
                    if ((i & 256) != 0) {
                        ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt12 = ComposableSingletons$DetailHeroKt.INSTANCE;
                        function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
                    }
                    long pageColor6 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
                    Modifier modifier$iv116 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
                    MeasurePolicy measurePolicy$iv116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv116 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv116);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv116 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, measurePolicy$iv116, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, localMap$iv$iv116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, Integer.valueOf(compositeKeyHash$iv$iv116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, materialized$iv$iv116, ComposeUiNode.Companion.getSetModifier());
                    BoxScope $this$DetailHero_u24lambda_u245 = BoxScopeInstance.INSTANCE;
                    HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor6, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor6))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                    if (focusedControl == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u245.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
                    Modifier modifier$iv117 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u245.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv11 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
                    Alignment.Vertical verticalAlignment$iv11 = Alignment.Companion.getBottom();
                    MeasurePolicy measurePolicy$iv117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11, verticalAlignment$iv11, $composer2, 54);
                    int compositeKeyHash$iv$iv117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv117 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv117);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv117 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, measurePolicy$iv117, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, localMap$iv$iv117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, Integer.valueOf(compositeKeyHash$iv$iv117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, materialized$iv$iv117, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$DetailHero_u24lambda_u240_u245 = RowScopeInstance.INSTANCE;
                    HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
                    Modifier modifier$iv118 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u245, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getBottom();
                    Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer2, 6);
                    int compositeKeyHash$iv$iv118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv118 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv118);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv118 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, measurePolicy$iv118, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, localMap$iv$iv118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, Integer.valueOf(compositeKeyHash$iv$iv118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, materialized$iv$iv118, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
                    it = anime.getNameAlternative();
                    if (it != null) {
                        if (StringsKt.isBlank(it)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            str = it;
                        } else {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                    alt = str;
                    if (str == null) {
                        $composer2.startReplaceGroup(2069916941);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(2069916942);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                        TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                        Unit unit11 = Unit.INSTANCE;
                        $composer2.endReplaceGroup();
                        Unit unit12 = Unit.INSTANCE;
                    }
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                    HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                    HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                    Arrangement.Horizontal horizontalArrangement$iv12 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    Alignment.Vertical verticalAlignment$iv12 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv119 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv119 = RowKt.rowMeasurePolicy(horizontalArrangement$iv12, verticalAlignment$iv12, $composer2, 54);
                    int compositeKeyHash$iv$iv119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv119 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv119);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv119 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, measurePolicy$iv119, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, localMap$iv$iv119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, Integer.valueOf(compositeKeyHash$iv$iv119), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, materialized$iv$iv119, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope6 = RowScopeInstance.INSTANCE;
                    Shape shape6 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                    modifier2 = Modifier.Companion;
                    if (($dirty & 3670016) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z3;
                    Object it$iv6 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        int i114 = focusedControl;
                        Object value$iv10 = (v1) -> {
                            return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv10);
                        obj = value$iv10;
                    } else {
                        int i115 = focusedControl;
                        Object value$iv11 = (v1) -> {
                            return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv11);
                        obj = value$iv11;
                    }
                    Modifier modifierGraphicsLayer6 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
                    if (focusedControl == 1) {
                        $composer2.startReplaceGroup(1054684152);
                        Modifier modifier14 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                        $composer2.endReplaceGroup();
                        modifier3 = modifier14;
                    } else {
                        $composer2.startReplaceGroup(1054686646);
                        $composer2.endReplaceGroup();
                        modifier3 = Modifier.Companion;
                    }
                    ButtonKt.Button(function1, modifierGraphicsLayer6.then(modifier3), false, shape6, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                        return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
                    }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
                    function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
                    $composer2.endNode();
                    $composer2.endNode();
                    Modifier modifier$iv1110 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
                    MeasurePolicy measurePolicy$iv1110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv1110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1110 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1110);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv5);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv1110 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, measurePolicy$iv1110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, localMap$iv$iv1110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, Integer.valueOf(compositeKeyHash$iv$iv1110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, materialized$iv$iv1110, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                    function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
                    $composer2.endNode();
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier15 = modifier;
                    int i116 = focusedControl;
                    Function2<? super Composer, ? super Integer, Unit> function15 = function3;
                    Function2<? super Composer, ? super Integer, Unit> function16 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                }
            }
            i6 = $dirty;
            i7 = User32.WS_CAPTION;
            $dirty = i6 | i7;
            if ((i & 256) != 0) {
                if (($changed & 100663296) == 0) {
                    i8 = $dirty;
                    if ($composer2.changedInstance(function4)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                }
                if (($dirty & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        focusedControl = -1;
                    }
                    if ((i & 128) != 0) {
                        ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt13 = ComposableSingletons$DetailHeroKt.INSTANCE;
                        function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
                    }
                    if ((i & 256) != 0) {
                        ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt14 = ComposableSingletons$DetailHeroKt.INSTANCE;
                        function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
                    }
                    long pageColor7 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
                    Modifier modifier$iv1111 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
                    MeasurePolicy measurePolicy$iv1111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv1111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1111 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv1111 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, measurePolicy$iv1111, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, localMap$iv$iv1111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, Integer.valueOf(compositeKeyHash$iv$iv1111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, materialized$iv$iv1111, ComposeUiNode.Companion.getSetModifier());
                    BoxScope $this$DetailHero_u24lambda_u246 = BoxScopeInstance.INSTANCE;
                    HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor7, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor7))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                    if (focusedControl == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u246.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
                    Modifier modifier$iv1112 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u246.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv13 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
                    Alignment.Vertical verticalAlignment$iv13 = Alignment.Companion.getBottom();
                    MeasurePolicy measurePolicy$iv1112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv13, verticalAlignment$iv13, $composer2, 54);
                    int compositeKeyHash$iv$iv1112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1112 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1112);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv1112 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, measurePolicy$iv1112, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, localMap$iv$iv1112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, Integer.valueOf(compositeKeyHash$iv$iv1112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, materialized$iv$iv1112, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$DetailHero_u24lambda_u240_u246 = RowScopeInstance.INSTANCE;
                    HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
                    Modifier modifier$iv1113 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u246, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getBottom();
                    Alignment.Horizontal horizontalAlignment$iv7 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv1113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer2, 6);
                    int compositeKeyHash$iv$iv1113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1113 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1113);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv1113 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1113, measurePolicy$iv1113, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1113, localMap$iv$iv1113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1113, Integer.valueOf(compositeKeyHash$iv$iv1113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1113, materialized$iv$iv1113, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
                    it = anime.getNameAlternative();
                    if (it != null) {
                        if (StringsKt.isBlank(it)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            str = it;
                        } else {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                    alt = str;
                    if (str == null) {
                        $composer2.startReplaceGroup(2069916941);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(2069916942);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                        TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                        Unit unit13 = Unit.INSTANCE;
                        $composer2.endReplaceGroup();
                        Unit unit14 = Unit.INSTANCE;
                    }
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                    HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                    HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                    Arrangement.Horizontal horizontalArrangement$iv14 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    Alignment.Vertical verticalAlignment$iv14 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv1114 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv1114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv14, verticalAlignment$iv14, $composer2, 54);
                    int compositeKeyHash$iv$iv1114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1114 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1114);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv1114 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1114, measurePolicy$iv1114, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1114, localMap$iv$iv1114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1114, Integer.valueOf(compositeKeyHash$iv$iv1114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1114, materialized$iv$iv1114, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope7 = RowScopeInstance.INSTANCE;
                    Shape shape7 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                    modifier2 = Modifier.Companion;
                    if (($dirty & 3670016) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z3;
                    Object it$iv7 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        int i117 = focusedControl;
                        Object value$iv12 = (v1) -> {
                            return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv12);
                        obj = value$iv12;
                    } else {
                        int i118 = focusedControl;
                        Object value$iv13 = (v1) -> {
                            return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv13);
                        obj = value$iv13;
                    }
                    Modifier modifierGraphicsLayer7 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
                    if (focusedControl == 1) {
                        $composer2.startReplaceGroup(1054684152);
                        Modifier modifier16 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                        $composer2.endReplaceGroup();
                        modifier3 = modifier16;
                    } else {
                        $composer2.startReplaceGroup(1054686646);
                        $composer2.endReplaceGroup();
                        modifier3 = Modifier.Companion;
                    }
                    ButtonKt.Button(function1, modifierGraphicsLayer7.then(modifier3), false, shape7, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                        return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
                    }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
                    function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
                    $composer2.endNode();
                    $composer2.endNode();
                    Modifier modifier$iv1115 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
                    MeasurePolicy measurePolicy$iv1115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv1115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1115 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1115);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv5);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv1115 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1115, measurePolicy$iv1115, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1115, localMap$iv$iv1115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1115, Integer.valueOf(compositeKeyHash$iv$iv1115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1115, materialized$iv$iv1115, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
                    function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
                    $composer2.endNode();
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier17 = modifier;
                    int i119 = focusedControl;
                    Function2<? super Composer, ? super Integer, Unit> function17 = function3;
                    Function2<? super Composer, ? super Integer, Unit> function18 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                }
            }
            i8 = $dirty;
            i9 = 100663296;
            $dirty = i8 | i9;
            if (($dirty & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    focusedControl = -1;
                }
                if ((i & 128) != 0) {
                    ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt15 = ComposableSingletons$DetailHeroKt.INSTANCE;
                    function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
                }
                if ((i & 256) != 0) {
                    ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt16 = ComposableSingletons$DetailHeroKt.INSTANCE;
                    function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
                }
                long pageColor8 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
                Modifier modifier$iv1116 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
                MeasurePolicy measurePolicy$iv1116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv1116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1116 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1116);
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
                Composer $this$Layout_u24lambda_u240$iv$iv1116 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1116, measurePolicy$iv1116, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1116, localMap$iv$iv1116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1116, Integer.valueOf(compositeKeyHash$iv$iv1116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1116, materialized$iv$iv1116, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$DetailHero_u24lambda_u247 = BoxScopeInstance.INSTANCE;
                HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
                BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor8, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor8))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                if (focusedControl == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u247.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
                Modifier modifier$iv1117 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u247.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv15 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
                Alignment.Vertical verticalAlignment$iv15 = Alignment.Companion.getBottom();
                MeasurePolicy measurePolicy$iv1117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv15, verticalAlignment$iv15, $composer2, 54);
                int compositeKeyHash$iv$iv1117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1117 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1117);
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
                Composer $this$Layout_u24lambda_u240$iv$iv1117 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1117, measurePolicy$iv1117, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1117, localMap$iv$iv1117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1117, Integer.valueOf(compositeKeyHash$iv$iv1117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1117, materialized$iv$iv1117, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$DetailHero_u24lambda_u240_u247 = RowScopeInstance.INSTANCE;
                HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
                Modifier modifier$iv1118 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u247, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getBottom();
                Alignment.Horizontal horizontalAlignment$iv8 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv1118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer2, 6);
                int compositeKeyHash$iv$iv1118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1118 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1118);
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
                Composer $this$Layout_u24lambda_u240$iv$iv1118 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1118, measurePolicy$iv1118, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1118, localMap$iv$iv1118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1118, Integer.valueOf(compositeKeyHash$iv$iv1118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1118, materialized$iv$iv1118, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
                it = anime.getNameAlternative();
                if (it != null) {
                    if (StringsKt.isBlank(it)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        str = it;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                alt = str;
                if (str == null) {
                    $composer2.startReplaceGroup(2069916941);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2069916942);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                    Unit unit15 = Unit.INSTANCE;
                    $composer2.endReplaceGroup();
                    Unit unit16 = Unit.INSTANCE;
                }
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                Arrangement.Horizontal horizontalArrangement$iv16 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                Alignment.Vertical verticalAlignment$iv16 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv1119 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv1119 = RowKt.rowMeasurePolicy(horizontalArrangement$iv16, verticalAlignment$iv16, $composer2, 54);
                int compositeKeyHash$iv$iv1119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1119 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1119);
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
                Composer $this$Layout_u24lambda_u240$iv$iv1119 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1119, measurePolicy$iv1119, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1119, localMap$iv$iv1119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1119, Integer.valueOf(compositeKeyHash$iv$iv1119), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1119, materialized$iv$iv1119, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope8 = RowScopeInstance.INSTANCE;
                Shape shape8 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                modifier2 = Modifier.Companion;
                if (($dirty & 3670016) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z3;
                Object it$iv8 = $composer2.rememberedValue();
                if (invalid$iv) {
                    int i1110 = focusedControl;
                    Object value$iv14 = (v1) -> {
                        return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv14);
                    obj = value$iv14;
                } else {
                    int i1111 = focusedControl;
                    Object value$iv15 = (v1) -> {
                        return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv15);
                    obj = value$iv15;
                }
                Modifier modifierGraphicsLayer8 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
                if (focusedControl == 1) {
                    $composer2.startReplaceGroup(1054684152);
                    Modifier modifier18 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                    $composer2.endReplaceGroup();
                    modifier3 = modifier18;
                } else {
                    $composer2.startReplaceGroup(1054686646);
                    $composer2.endReplaceGroup();
                    modifier3 = Modifier.Companion;
                }
                ButtonKt.Button(function1, modifierGraphicsLayer8.then(modifier3), false, shape8, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                    return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
                }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
                function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
                $composer2.endNode();
                $composer2.endNode();
                Modifier modifier$iv11110 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
                MeasurePolicy measurePolicy$iv11110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv11110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11110 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11110);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv5);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv11110 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11110, measurePolicy$iv11110, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11110, localMap$iv$iv11110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11110, Integer.valueOf(compositeKeyHash$iv$iv11110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11110, materialized$iv$iv11110, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
                function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
                $composer2.endNode();
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier19 = modifier;
                int i1112 = focusedControl;
                Function2<? super Composer, ? super Integer, Unit> function19 = function3;
                Function2<? super Composer, ? super Integer, Unit> function110 = function4;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
        }
        i2 = $dirty;
        i3 = 196608;
        $dirty = i2 | i3;
        if ((i & 64) != 0) {
            if (($changed & 1572864) == 0) {
                i4 = $dirty;
                if ($composer2.changed(focusedControl)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
            }
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                }
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i8 = $dirty;
                        if ($composer2.changedInstance(function4)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                    }
                    if (($dirty & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            focusedControl = -1;
                        }
                        if ((i & 128) != 0) {
                            ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt17 = ComposableSingletons$DetailHeroKt.INSTANCE;
                            function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
                        }
                        if ((i & 256) != 0) {
                            ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt18 = ComposableSingletons$DetailHeroKt.INSTANCE;
                            function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
                        }
                        long pageColor9 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
                        Modifier modifier$iv11111 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
                        MeasurePolicy measurePolicy$iv11111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv11111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv11111 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11111);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv11111 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111, measurePolicy$iv11111, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111, localMap$iv$iv11111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111, Integer.valueOf(compositeKeyHash$iv$iv11111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111, materialized$iv$iv11111, ComposeUiNode.Companion.getSetModifier());
                        BoxScope $this$DetailHero_u24lambda_u248 = BoxScopeInstance.INSTANCE;
                        HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
                        BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                        BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor9, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor9))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                        if (focusedControl == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u248.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
                        Modifier modifier$iv11112 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u248.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv17 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
                        Alignment.Vertical verticalAlignment$iv17 = Alignment.Companion.getBottom();
                        MeasurePolicy measurePolicy$iv11112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv17, verticalAlignment$iv17, $composer2, 54);
                        int compositeKeyHash$iv$iv11112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv11112 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11112);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv11112 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11112, measurePolicy$iv11112, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11112, localMap$iv$iv11112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11112, Integer.valueOf(compositeKeyHash$iv$iv11112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11112, materialized$iv$iv11112, ComposeUiNode.Companion.getSetModifier());
                        RowScope $this$DetailHero_u24lambda_u240_u248 = RowScopeInstance.INSTANCE;
                        HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
                        Modifier modifier$iv11113 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u248, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.getBottom();
                        Alignment.Horizontal horizontalAlignment$iv9 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv11113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv9, $composer2, 6);
                        int compositeKeyHash$iv$iv11113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv11113 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11113);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv11113 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11113, measurePolicy$iv11113, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11113, localMap$iv$iv11113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11113, Integer.valueOf(compositeKeyHash$iv$iv11113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11113, materialized$iv$iv11113, ComposeUiNode.Companion.getSetModifier());
                        ColumnScope columnScope9 = ColumnScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
                        it = anime.getNameAlternative();
                        if (it != null) {
                            if (StringsKt.isBlank(it)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                str = it;
                            } else {
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                        alt = str;
                        if (str == null) {
                            $composer2.startReplaceGroup(2069916941);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(2069916942);
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                            TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                            Unit unit17 = Unit.INSTANCE;
                            $composer2.endReplaceGroup();
                            Unit unit18 = Unit.INSTANCE;
                        }
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                        HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                        HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                        Arrangement.Horizontal horizontalArrangement$iv18 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                        Alignment.Vertical verticalAlignment$iv18 = Alignment.Companion.getCenterVertically();
                        Modifier modifier$iv11114 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv11114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv18, verticalAlignment$iv18, $composer2, 54);
                        int compositeKeyHash$iv$iv11114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv11114 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11114);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv11114 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11114, measurePolicy$iv11114, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11114, localMap$iv$iv11114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11114, Integer.valueOf(compositeKeyHash$iv$iv11114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11114, materialized$iv$iv11114, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope9 = RowScopeInstance.INSTANCE;
                        Shape shape9 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                        modifier2 = Modifier.Companion;
                        if (($dirty & 3670016) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv = z3;
                        Object it$iv9 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            int i1113 = focusedControl;
                            Object value$iv16 = (v1) -> {
                                return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv16);
                            obj = value$iv16;
                        } else {
                            int i1114 = focusedControl;
                            Object value$iv17 = (v1) -> {
                                return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv17);
                            obj = value$iv17;
                        }
                        Modifier modifierGraphicsLayer9 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
                        if (focusedControl == 1) {
                            $composer2.startReplaceGroup(1054684152);
                            Modifier modifier110 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                            $composer2.endReplaceGroup();
                            modifier3 = modifier110;
                        } else {
                            $composer2.startReplaceGroup(1054686646);
                            $composer2.endReplaceGroup();
                            modifier3 = Modifier.Companion;
                        }
                        ButtonKt.Button(function1, modifierGraphicsLayer9.then(modifier3), false, shape9, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                            return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
                        }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
                        function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
                        $composer2.endNode();
                        $composer2.endNode();
                        Modifier modifier$iv11115 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
                        MeasurePolicy measurePolicy$iv11115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv11115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv11115 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11115);
                        factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv5);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv11115 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11115, measurePolicy$iv11115, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11115, localMap$iv$iv11115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11115, Integer.valueOf(compositeKeyHash$iv$iv11115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11115, materialized$iv$iv11115, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope9 = BoxScopeInstance.INSTANCE;
                        function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
                        $composer2.endNode();
                        $composer2.endNode();
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier111 = modifier;
                        int i1115 = focusedControl;
                        Function2<? super Composer, ? super Integer, Unit> function111 = function3;
                        Function2<? super Composer, ? super Integer, Unit> function112 = function4;
                        scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                            return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 100663296;
                $dirty = i8 | i9;
                if (($dirty & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        focusedControl = -1;
                    }
                    if ((i & 128) != 0) {
                        ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt19 = ComposableSingletons$DetailHeroKt.INSTANCE;
                        function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
                    }
                    if ((i & 256) != 0) {
                        ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt110 = ComposableSingletons$DetailHeroKt.INSTANCE;
                        function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
                    }
                    long pageColor10 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
                    Modifier modifier$iv11116 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
                    MeasurePolicy measurePolicy$iv11116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv11116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11116 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11116);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv11116 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11116, measurePolicy$iv11116, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11116, localMap$iv$iv11116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11116, Integer.valueOf(compositeKeyHash$iv$iv11116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11116, materialized$iv$iv11116, ComposeUiNode.Companion.getSetModifier());
                    BoxScope $this$DetailHero_u24lambda_u249 = BoxScopeInstance.INSTANCE;
                    HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor10, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor10))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                    if (focusedControl == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u249.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
                    Modifier modifier$iv11117 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u249.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv19 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
                    Alignment.Vertical verticalAlignment$iv19 = Alignment.Companion.getBottom();
                    MeasurePolicy measurePolicy$iv11117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv19, verticalAlignment$iv19, $composer2, 54);
                    int compositeKeyHash$iv$iv11117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11117 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11117);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv11117 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11117, measurePolicy$iv11117, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11117, localMap$iv$iv11117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11117, Integer.valueOf(compositeKeyHash$iv$iv11117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11117, materialized$iv$iv11117, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$DetailHero_u24lambda_u240_u249 = RowScopeInstance.INSTANCE;
                    HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
                    Modifier modifier$iv11118 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u249, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv10 = Arrangement.INSTANCE.getBottom();
                    Alignment.Horizontal horizontalAlignment$iv10 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv11118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv10, horizontalAlignment$iv10, $composer2, 6);
                    int compositeKeyHash$iv$iv11118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11118 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11118);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv11118 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11118, measurePolicy$iv11118, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11118, localMap$iv$iv11118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11118, Integer.valueOf(compositeKeyHash$iv$iv11118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11118, materialized$iv$iv11118, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope10 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
                    it = anime.getNameAlternative();
                    if (it != null) {
                        if (StringsKt.isBlank(it)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            str = it;
                        } else {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                    alt = str;
                    if (str == null) {
                        $composer2.startReplaceGroup(2069916941);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(2069916942);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                        TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                        Unit unit19 = Unit.INSTANCE;
                        $composer2.endReplaceGroup();
                        Unit unit110 = Unit.INSTANCE;
                    }
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                    HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                    HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                    Arrangement.Horizontal horizontalArrangement$iv110 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    Alignment.Vertical verticalAlignment$iv110 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv11119 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv11119 = RowKt.rowMeasurePolicy(horizontalArrangement$iv110, verticalAlignment$iv110, $composer2, 54);
                    int compositeKeyHash$iv$iv11119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11119 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11119);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv11119 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11119, measurePolicy$iv11119, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11119, localMap$iv$iv11119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11119, Integer.valueOf(compositeKeyHash$iv$iv11119), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11119, materialized$iv$iv11119, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope10 = RowScopeInstance.INSTANCE;
                    Shape shape10 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                    modifier2 = Modifier.Companion;
                    if (($dirty & 3670016) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z3;
                    Object it$iv10 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        int i1116 = focusedControl;
                        Object value$iv18 = (v1) -> {
                            return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv18);
                        obj = value$iv18;
                    } else {
                        int i1117 = focusedControl;
                        Object value$iv19 = (v1) -> {
                            return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv19);
                        obj = value$iv19;
                    }
                    Modifier modifierGraphicsLayer10 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
                    if (focusedControl == 1) {
                        $composer2.startReplaceGroup(1054684152);
                        Modifier modifier112 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                        $composer2.endReplaceGroup();
                        modifier3 = modifier112;
                    } else {
                        $composer2.startReplaceGroup(1054686646);
                        $composer2.endReplaceGroup();
                        modifier3 = Modifier.Companion;
                    }
                    ButtonKt.Button(function1, modifierGraphicsLayer10.then(modifier3), false, shape10, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                        return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
                    }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
                    function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
                    $composer2.endNode();
                    $composer2.endNode();
                    Modifier modifier$iv111110 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
                    MeasurePolicy measurePolicy$iv111110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv111110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv111110 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111110);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv5);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv111110 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111110, measurePolicy$iv111110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111110, localMap$iv$iv111110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111110, Integer.valueOf(compositeKeyHash$iv$iv111110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111110, materialized$iv$iv111110, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope10 = BoxScopeInstance.INSTANCE;
                    function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
                    $composer2.endNode();
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier113 = modifier;
                    int i1118 = focusedControl;
                    Function2<? super Composer, ? super Integer, Unit> function113 = function3;
                    Function2<? super Composer, ? super Integer, Unit> function114 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                }
            }
            i6 = $dirty;
            i7 = User32.WS_CAPTION;
            $dirty = i6 | i7;
            if ((i & 256) != 0) {
                if (($changed & 100663296) == 0) {
                    i8 = $dirty;
                    if ($composer2.changedInstance(function4)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                }
                if (($dirty & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        focusedControl = -1;
                    }
                    if ((i & 128) != 0) {
                        ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt111 = ComposableSingletons$DetailHeroKt.INSTANCE;
                        function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
                    }
                    if ((i & 256) != 0) {
                        ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt112 = ComposableSingletons$DetailHeroKt.INSTANCE;
                        function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
                    }
                    long pageColor11 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
                    Modifier modifier$iv111111 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
                    MeasurePolicy measurePolicy$iv111111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv111111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv111111 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111111);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv111111 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111, measurePolicy$iv111111, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111, localMap$iv$iv111111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111, Integer.valueOf(compositeKeyHash$iv$iv111111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111, materialized$iv$iv111111, ComposeUiNode.Companion.getSetModifier());
                    BoxScope $this$DetailHero_u24lambda_u2410 = BoxScopeInstance.INSTANCE;
                    HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor11, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor11))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                    if (focusedControl == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u2410.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
                    Modifier modifier$iv111112 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u2410.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv111 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
                    Alignment.Vertical verticalAlignment$iv111 = Alignment.Companion.getBottom();
                    MeasurePolicy measurePolicy$iv111112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv111, verticalAlignment$iv111, $composer2, 54);
                    int compositeKeyHash$iv$iv111112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv111112 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111112);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv111112 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111112, measurePolicy$iv111112, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111112, localMap$iv$iv111112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111112, Integer.valueOf(compositeKeyHash$iv$iv111112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111112, materialized$iv$iv111112, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$DetailHero_u24lambda_u240_u2410 = RowScopeInstance.INSTANCE;
                    HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
                    Modifier modifier$iv111113 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u2410, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv11 = Arrangement.INSTANCE.getBottom();
                    Alignment.Horizontal horizontalAlignment$iv11 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv111113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11, horizontalAlignment$iv11, $composer2, 6);
                    int compositeKeyHash$iv$iv111113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv111113 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111113);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv111113 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111113, measurePolicy$iv111113, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111113, localMap$iv$iv111113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111113, Integer.valueOf(compositeKeyHash$iv$iv111113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111113, materialized$iv$iv111113, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope11 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
                    it = anime.getNameAlternative();
                    if (it != null) {
                        if (StringsKt.isBlank(it)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            str = it;
                        } else {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                    alt = str;
                    if (str == null) {
                        $composer2.startReplaceGroup(2069916941);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(2069916942);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                        TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                        Unit unit111 = Unit.INSTANCE;
                        $composer2.endReplaceGroup();
                        Unit unit112 = Unit.INSTANCE;
                    }
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                    HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                    HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                    Arrangement.Horizontal horizontalArrangement$iv112 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    Alignment.Vertical verticalAlignment$iv112 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv111114 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv111114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv112, verticalAlignment$iv112, $composer2, 54);
                    int compositeKeyHash$iv$iv111114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv111114 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111114);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv111114 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111114, measurePolicy$iv111114, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111114, localMap$iv$iv111114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111114, Integer.valueOf(compositeKeyHash$iv$iv111114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111114, materialized$iv$iv111114, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope11 = RowScopeInstance.INSTANCE;
                    Shape shape11 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                    modifier2 = Modifier.Companion;
                    if (($dirty & 3670016) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z3;
                    Object it$iv11 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        int i1119 = focusedControl;
                        Object value$iv110 = (v1) -> {
                            return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv110);
                        obj = value$iv110;
                    } else {
                        int i11110 = focusedControl;
                        Object value$iv111 = (v1) -> {
                            return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv111);
                        obj = value$iv111;
                    }
                    Modifier modifierGraphicsLayer11 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
                    if (focusedControl == 1) {
                        $composer2.startReplaceGroup(1054684152);
                        Modifier modifier114 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                        $composer2.endReplaceGroup();
                        modifier3 = modifier114;
                    } else {
                        $composer2.startReplaceGroup(1054686646);
                        $composer2.endReplaceGroup();
                        modifier3 = Modifier.Companion;
                    }
                    ButtonKt.Button(function1, modifierGraphicsLayer11.then(modifier3), false, shape11, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                        return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
                    }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
                    function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
                    $composer2.endNode();
                    $composer2.endNode();
                    Modifier modifier$iv111115 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
                    MeasurePolicy measurePolicy$iv111115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv111115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv111115 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111115);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv5);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv111115 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111115, measurePolicy$iv111115, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111115, localMap$iv$iv111115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111115, Integer.valueOf(compositeKeyHash$iv$iv111115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111115, materialized$iv$iv111115, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope11 = BoxScopeInstance.INSTANCE;
                    function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
                    $composer2.endNode();
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier115 = modifier;
                    int i11111 = focusedControl;
                    Function2<? super Composer, ? super Integer, Unit> function115 = function3;
                    Function2<? super Composer, ? super Integer, Unit> function116 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                }
            }
            i8 = $dirty;
            i9 = 100663296;
            $dirty = i8 | i9;
            if (($dirty & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    focusedControl = -1;
                }
                if ((i & 128) != 0) {
                    ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt113 = ComposableSingletons$DetailHeroKt.INSTANCE;
                    function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
                }
                if ((i & 256) != 0) {
                    ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt114 = ComposableSingletons$DetailHeroKt.INSTANCE;
                    function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
                }
                long pageColor12 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
                Modifier modifier$iv111116 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
                MeasurePolicy measurePolicy$iv111116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv111116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111116 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111116);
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
                Composer $this$Layout_u24lambda_u240$iv$iv111116 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111116, measurePolicy$iv111116, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111116, localMap$iv$iv111116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111116, Integer.valueOf(compositeKeyHash$iv$iv111116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111116, materialized$iv$iv111116, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$DetailHero_u24lambda_u2411 = BoxScopeInstance.INSTANCE;
                HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
                BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor12, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor12))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                if (focusedControl == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u2411.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
                Modifier modifier$iv111117 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u2411.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv113 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
                Alignment.Vertical verticalAlignment$iv113 = Alignment.Companion.getBottom();
                MeasurePolicy measurePolicy$iv111117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv113, verticalAlignment$iv113, $composer2, 54);
                int compositeKeyHash$iv$iv111117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111117 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111117);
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
                Composer $this$Layout_u24lambda_u240$iv$iv111117 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111117, measurePolicy$iv111117, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111117, localMap$iv$iv111117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111117, Integer.valueOf(compositeKeyHash$iv$iv111117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111117, materialized$iv$iv111117, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$DetailHero_u24lambda_u240_u2411 = RowScopeInstance.INSTANCE;
                HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
                Modifier modifier$iv111118 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u2411, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv12 = Arrangement.INSTANCE.getBottom();
                Alignment.Horizontal horizontalAlignment$iv12 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv111118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv12, horizontalAlignment$iv12, $composer2, 6);
                int compositeKeyHash$iv$iv111118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111118 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111118);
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
                Composer $this$Layout_u24lambda_u240$iv$iv111118 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111118, measurePolicy$iv111118, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111118, localMap$iv$iv111118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111118, Integer.valueOf(compositeKeyHash$iv$iv111118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111118, materialized$iv$iv111118, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope12 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
                it = anime.getNameAlternative();
                if (it != null) {
                    if (StringsKt.isBlank(it)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        str = it;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                alt = str;
                if (str == null) {
                    $composer2.startReplaceGroup(2069916941);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2069916942);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                    Unit unit113 = Unit.INSTANCE;
                    $composer2.endReplaceGroup();
                    Unit unit114 = Unit.INSTANCE;
                }
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                Arrangement.Horizontal horizontalArrangement$iv114 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                Alignment.Vertical verticalAlignment$iv114 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv111119 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv111119 = RowKt.rowMeasurePolicy(horizontalArrangement$iv114, verticalAlignment$iv114, $composer2, 54);
                int compositeKeyHash$iv$iv111119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111119 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111119);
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
                Composer $this$Layout_u24lambda_u240$iv$iv111119 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111119, measurePolicy$iv111119, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111119, localMap$iv$iv111119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111119, Integer.valueOf(compositeKeyHash$iv$iv111119), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111119, materialized$iv$iv111119, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope12 = RowScopeInstance.INSTANCE;
                Shape shape12 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                modifier2 = Modifier.Companion;
                if (($dirty & 3670016) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z3;
                Object it$iv12 = $composer2.rememberedValue();
                if (invalid$iv) {
                    int i11112 = focusedControl;
                    Object value$iv112 = (v1) -> {
                        return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv112);
                    obj = value$iv112;
                } else {
                    int i11113 = focusedControl;
                    Object value$iv113 = (v1) -> {
                        return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv113);
                    obj = value$iv113;
                }
                Modifier modifierGraphicsLayer12 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
                if (focusedControl == 1) {
                    $composer2.startReplaceGroup(1054684152);
                    Modifier modifier116 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                    $composer2.endReplaceGroup();
                    modifier3 = modifier116;
                } else {
                    $composer2.startReplaceGroup(1054686646);
                    $composer2.endReplaceGroup();
                    modifier3 = Modifier.Companion;
                }
                ButtonKt.Button(function1, modifierGraphicsLayer12.then(modifier3), false, shape12, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                    return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
                }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
                function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
                $composer2.endNode();
                $composer2.endNode();
                Modifier modifier$iv1111110 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
                MeasurePolicy measurePolicy$iv1111110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv1111110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1111110 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111110);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv5);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv1111110 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111110, measurePolicy$iv1111110, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111110, localMap$iv$iv1111110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111110, Integer.valueOf(compositeKeyHash$iv$iv1111110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111110, materialized$iv$iv1111110, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope12 = BoxScopeInstance.INSTANCE;
                function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
                $composer2.endNode();
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier117 = modifier;
                int i11114 = focusedControl;
                Function2<? super Composer, ? super Integer, Unit> function117 = function3;
                Function2<? super Composer, ? super Integer, Unit> function118 = function4;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
        }
        i4 = $dirty;
        i5 = 1572864;
        $dirty = i4 | i5;
        if ((i & 128) != 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i6 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
            }
            if ((i & 256) != 0) {
                if (($changed & 100663296) == 0) {
                    i8 = $dirty;
                    if ($composer2.changedInstance(function4)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                }
                if (($dirty & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        focusedControl = -1;
                    }
                    if ((i & 128) != 0) {
                        ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt115 = ComposableSingletons$DetailHeroKt.INSTANCE;
                        function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
                    }
                    if ((i & 256) != 0) {
                        ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt116 = ComposableSingletons$DetailHeroKt.INSTANCE;
                        function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
                    }
                    long pageColor13 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
                    Modifier modifier$iv1111111 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
                    MeasurePolicy measurePolicy$iv1111111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv1111111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1111111 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111111);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv1111111 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111111, measurePolicy$iv1111111, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111111, localMap$iv$iv1111111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111111, Integer.valueOf(compositeKeyHash$iv$iv1111111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111111, materialized$iv$iv1111111, ComposeUiNode.Companion.getSetModifier());
                    BoxScope $this$DetailHero_u24lambda_u2412 = BoxScopeInstance.INSTANCE;
                    HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor13, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor13))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                    if (focusedControl == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u2412.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
                    Modifier modifier$iv1111112 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u2412.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv115 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
                    Alignment.Vertical verticalAlignment$iv115 = Alignment.Companion.getBottom();
                    MeasurePolicy measurePolicy$iv1111112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv115, verticalAlignment$iv115, $composer2, 54);
                    int compositeKeyHash$iv$iv1111112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1111112 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111112);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv1111112 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111112, measurePolicy$iv1111112, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111112, localMap$iv$iv1111112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111112, Integer.valueOf(compositeKeyHash$iv$iv1111112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111112, materialized$iv$iv1111112, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$DetailHero_u24lambda_u240_u2412 = RowScopeInstance.INSTANCE;
                    HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
                    Modifier modifier$iv1111113 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u2412, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv13 = Arrangement.INSTANCE.getBottom();
                    Alignment.Horizontal horizontalAlignment$iv13 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv1111113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv13, horizontalAlignment$iv13, $composer2, 6);
                    int compositeKeyHash$iv$iv1111113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1111113 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111113);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv1111113 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111113, measurePolicy$iv1111113, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111113, localMap$iv$iv1111113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111113, Integer.valueOf(compositeKeyHash$iv$iv1111113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111113, materialized$iv$iv1111113, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope13 = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
                    it = anime.getNameAlternative();
                    if (it != null) {
                        if (StringsKt.isBlank(it)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            str = it;
                        } else {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                    alt = str;
                    if (str == null) {
                        $composer2.startReplaceGroup(2069916941);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(2069916942);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                        TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                        Unit unit115 = Unit.INSTANCE;
                        $composer2.endReplaceGroup();
                        Unit unit116 = Unit.INSTANCE;
                    }
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                    HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                    HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                    Arrangement.Horizontal horizontalArrangement$iv116 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                    Alignment.Vertical verticalAlignment$iv116 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv1111114 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv1111114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv116, verticalAlignment$iv116, $composer2, 54);
                    int compositeKeyHash$iv$iv1111114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1111114 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111114);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv1111114 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111114, measurePolicy$iv1111114, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111114, localMap$iv$iv1111114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111114, Integer.valueOf(compositeKeyHash$iv$iv1111114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111114, materialized$iv$iv1111114, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope13 = RowScopeInstance.INSTANCE;
                    Shape shape13 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                    modifier2 = Modifier.Companion;
                    if (($dirty & 3670016) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z3;
                    Object it$iv13 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        int i11115 = focusedControl;
                        Object value$iv114 = (v1) -> {
                            return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv114);
                        obj = value$iv114;
                    } else {
                        int i11116 = focusedControl;
                        Object value$iv115 = (v1) -> {
                            return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv115);
                        obj = value$iv115;
                    }
                    Modifier modifierGraphicsLayer13 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
                    if (focusedControl == 1) {
                        $composer2.startReplaceGroup(1054684152);
                        Modifier modifier118 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                        $composer2.endReplaceGroup();
                        modifier3 = modifier118;
                    } else {
                        $composer2.startReplaceGroup(1054686646);
                        $composer2.endReplaceGroup();
                        modifier3 = Modifier.Companion;
                    }
                    ButtonKt.Button(function1, modifierGraphicsLayer13.then(modifier3), false, shape13, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                        return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
                    }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
                    function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
                    $composer2.endNode();
                    $composer2.endNode();
                    Modifier modifier$iv1111115 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
                    MeasurePolicy measurePolicy$iv1111115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv1111115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1111115 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111115);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv5);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv1111115 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111115, measurePolicy$iv1111115, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111115, localMap$iv$iv1111115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111115, Integer.valueOf(compositeKeyHash$iv$iv1111115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111115, materialized$iv$iv1111115, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope13 = BoxScopeInstance.INSTANCE;
                    function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
                    $composer2.endNode();
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier119 = modifier;
                    int i11117 = focusedControl;
                    Function2<? super Composer, ? super Integer, Unit> function119 = function3;
                    Function2<? super Composer, ? super Integer, Unit> function1110 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                }
            }
            i8 = $dirty;
            i9 = 100663296;
            $dirty = i8 | i9;
            if (($dirty & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    focusedControl = -1;
                }
                if ((i & 128) != 0) {
                    ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt117 = ComposableSingletons$DetailHeroKt.INSTANCE;
                    function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
                }
                if ((i & 256) != 0) {
                    ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt118 = ComposableSingletons$DetailHeroKt.INSTANCE;
                    function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
                }
                long pageColor14 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
                Modifier modifier$iv1111116 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
                MeasurePolicy measurePolicy$iv1111116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv1111116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1111116 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111116);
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
                Composer $this$Layout_u24lambda_u240$iv$iv1111116 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111116, measurePolicy$iv1111116, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111116, localMap$iv$iv1111116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111116, Integer.valueOf(compositeKeyHash$iv$iv1111116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111116, materialized$iv$iv1111116, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$DetailHero_u24lambda_u2413 = BoxScopeInstance.INSTANCE;
                HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
                BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor14, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor14))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                if (focusedControl == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u2413.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
                Modifier modifier$iv1111117 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u2413.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv117 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
                Alignment.Vertical verticalAlignment$iv117 = Alignment.Companion.getBottom();
                MeasurePolicy measurePolicy$iv1111117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv117, verticalAlignment$iv117, $composer2, 54);
                int compositeKeyHash$iv$iv1111117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1111117 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111117);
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
                Composer $this$Layout_u24lambda_u240$iv$iv1111117 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111117, measurePolicy$iv1111117, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111117, localMap$iv$iv1111117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111117, Integer.valueOf(compositeKeyHash$iv$iv1111117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111117, materialized$iv$iv1111117, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$DetailHero_u24lambda_u240_u2413 = RowScopeInstance.INSTANCE;
                HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
                Modifier modifier$iv1111118 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u2413, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv14 = Arrangement.INSTANCE.getBottom();
                Alignment.Horizontal horizontalAlignment$iv14 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv1111118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv14, horizontalAlignment$iv14, $composer2, 6);
                int compositeKeyHash$iv$iv1111118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1111118 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111118);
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
                Composer $this$Layout_u24lambda_u240$iv$iv1111118 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111118, measurePolicy$iv1111118, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111118, localMap$iv$iv1111118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111118, Integer.valueOf(compositeKeyHash$iv$iv1111118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111118, materialized$iv$iv1111118, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope14 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
                it = anime.getNameAlternative();
                if (it != null) {
                    if (StringsKt.isBlank(it)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        str = it;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                alt = str;
                if (str == null) {
                    $composer2.startReplaceGroup(2069916941);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2069916942);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                    Unit unit117 = Unit.INSTANCE;
                    $composer2.endReplaceGroup();
                    Unit unit118 = Unit.INSTANCE;
                }
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                Arrangement.Horizontal horizontalArrangement$iv118 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                Alignment.Vertical verticalAlignment$iv118 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv1111119 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv1111119 = RowKt.rowMeasurePolicy(horizontalArrangement$iv118, verticalAlignment$iv118, $composer2, 54);
                int compositeKeyHash$iv$iv1111119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1111119 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111119);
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
                Composer $this$Layout_u24lambda_u240$iv$iv1111119 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111119, measurePolicy$iv1111119, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111119, localMap$iv$iv1111119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111119, Integer.valueOf(compositeKeyHash$iv$iv1111119), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111119, materialized$iv$iv1111119, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope14 = RowScopeInstance.INSTANCE;
                Shape shape14 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                modifier2 = Modifier.Companion;
                if (($dirty & 3670016) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z3;
                Object it$iv14 = $composer2.rememberedValue();
                if (invalid$iv) {
                    int i11118 = focusedControl;
                    Object value$iv116 = (v1) -> {
                        return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv116);
                    obj = value$iv116;
                } else {
                    int i11119 = focusedControl;
                    Object value$iv117 = (v1) -> {
                        return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv117);
                    obj = value$iv117;
                }
                Modifier modifierGraphicsLayer14 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
                if (focusedControl == 1) {
                    $composer2.startReplaceGroup(1054684152);
                    Modifier modifier1110 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                    $composer2.endReplaceGroup();
                    modifier3 = modifier1110;
                } else {
                    $composer2.startReplaceGroup(1054686646);
                    $composer2.endReplaceGroup();
                    modifier3 = Modifier.Companion;
                }
                ButtonKt.Button(function1, modifierGraphicsLayer14.then(modifier3), false, shape14, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                    return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
                }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
                function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
                $composer2.endNode();
                $composer2.endNode();
                Modifier modifier$iv11111110 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
                MeasurePolicy measurePolicy$iv11111110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv11111110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11111110 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11111110);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv5);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv11111110 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111110, measurePolicy$iv11111110, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111110, localMap$iv$iv11111110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111110, Integer.valueOf(compositeKeyHash$iv$iv11111110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11111110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111110, materialized$iv$iv11111110, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope14 = BoxScopeInstance.INSTANCE;
                function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
                $composer2.endNode();
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier1111 = modifier;
                int i111110 = focusedControl;
                Function2<? super Composer, ? super Integer, Unit> function1111 = function3;
                Function2<? super Composer, ? super Integer, Unit> function1112 = function4;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
        }
        i6 = $dirty;
        i7 = User32.WS_CAPTION;
        $dirty = i6 | i7;
        if ((i & 256) != 0) {
            if (($changed & 100663296) == 0) {
                i8 = $dirty;
                if ($composer2.changedInstance(function4)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
            }
            if (($dirty & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    focusedControl = -1;
                }
                if ((i & 128) != 0) {
                    ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt119 = ComposableSingletons$DetailHeroKt.INSTANCE;
                    function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
                }
                if ((i & 256) != 0) {
                    ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt1110 = ComposableSingletons$DetailHeroKt.INSTANCE;
                    function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
                }
                long pageColor15 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
                Modifier modifier$iv11111111 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
                MeasurePolicy measurePolicy$iv11111111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv11111111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11111111 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11111111);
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
                Composer $this$Layout_u24lambda_u240$iv$iv11111111 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111111, measurePolicy$iv11111111, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111111, localMap$iv$iv11111111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111111, Integer.valueOf(compositeKeyHash$iv$iv11111111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11111111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111111, materialized$iv$iv11111111, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$DetailHero_u24lambda_u2414 = BoxScopeInstance.INSTANCE;
                HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
                BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
                BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor15, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor15))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                if (focusedControl == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u2414.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
                Modifier modifier$iv11111112 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u2414.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv119 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
                Alignment.Vertical verticalAlignment$iv119 = Alignment.Companion.getBottom();
                MeasurePolicy measurePolicy$iv11111112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv119, verticalAlignment$iv119, $composer2, 54);
                int compositeKeyHash$iv$iv11111112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11111112 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11111112);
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
                Composer $this$Layout_u24lambda_u240$iv$iv11111112 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111112, measurePolicy$iv11111112, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111112, localMap$iv$iv11111112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111112, Integer.valueOf(compositeKeyHash$iv$iv11111112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11111112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111112, materialized$iv$iv11111112, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$DetailHero_u24lambda_u240_u2414 = RowScopeInstance.INSTANCE;
                HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
                Modifier modifier$iv11111113 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u2414, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv15 = Arrangement.INSTANCE.getBottom();
                Alignment.Horizontal horizontalAlignment$iv15 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv11111113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv15, horizontalAlignment$iv15, $composer2, 6);
                int compositeKeyHash$iv$iv11111113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11111113 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11111113);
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
                Composer $this$Layout_u24lambda_u240$iv$iv11111113 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111113, measurePolicy$iv11111113, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111113, localMap$iv$iv11111113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111113, Integer.valueOf(compositeKeyHash$iv$iv11111113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11111113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111113, materialized$iv$iv11111113, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope15 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
                it = anime.getNameAlternative();
                if (it != null) {
                    if (StringsKt.isBlank(it)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        str = it;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                alt = str;
                if (str == null) {
                    $composer2.startReplaceGroup(2069916941);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2069916942);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                    Unit unit119 = Unit.INSTANCE;
                    $composer2.endReplaceGroup();
                    Unit unit1110 = Unit.INSTANCE;
                }
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
                Arrangement.Horizontal horizontalArrangement$iv1110 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                Alignment.Vertical verticalAlignment$iv1110 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv11111114 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv11111114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1110, verticalAlignment$iv1110, $composer2, 54);
                int compositeKeyHash$iv$iv11111114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11111114 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11111114);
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
                Composer $this$Layout_u24lambda_u240$iv$iv11111114 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111114, measurePolicy$iv11111114, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111114, localMap$iv$iv11111114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111114, Integer.valueOf(compositeKeyHash$iv$iv11111114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11111114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111114, materialized$iv$iv11111114, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope15 = RowScopeInstance.INSTANCE;
                Shape shape15 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                modifier2 = Modifier.Companion;
                if (($dirty & 3670016) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z3;
                Object it$iv15 = $composer2.rememberedValue();
                if (invalid$iv) {
                    int i111111 = focusedControl;
                    Object value$iv118 = (v1) -> {
                        return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv118);
                    obj = value$iv118;
                } else {
                    int i111112 = focusedControl;
                    Object value$iv119 = (v1) -> {
                        return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv119);
                    obj = value$iv119;
                }
                Modifier modifierGraphicsLayer15 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
                if (focusedControl == 1) {
                    $composer2.startReplaceGroup(1054684152);
                    Modifier modifier1112 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                    $composer2.endReplaceGroup();
                    modifier3 = modifier1112;
                } else {
                    $composer2.startReplaceGroup(1054686646);
                    $composer2.endReplaceGroup();
                    modifier3 = Modifier.Companion;
                }
                ButtonKt.Button(function1, modifierGraphicsLayer15.then(modifier3), false, shape15, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                    return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
                }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
                function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
                $composer2.endNode();
                $composer2.endNode();
                Modifier modifier$iv11111115 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
                MeasurePolicy measurePolicy$iv11111115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv11111115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11111115 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11111115);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv5);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv11111115 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111115, measurePolicy$iv11111115, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111115, localMap$iv$iv11111115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111115, Integer.valueOf(compositeKeyHash$iv$iv11111115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11111115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111115, materialized$iv$iv11111115, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope15 = BoxScopeInstance.INSTANCE;
                function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
                $composer2.endNode();
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier1113 = modifier;
                int i111113 = focusedControl;
                Function2<? super Composer, ? super Integer, Unit> function1113 = function3;
                Function2<? super Composer, ? super Integer, Unit> function1114 = function4;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
        }
        i8 = $dirty;
        i9 = 100663296;
        $dirty = i8 | i9;
        if (($dirty & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 64) != 0) {
                focusedControl = -1;
            }
            if ((i & 128) != 0) {
                ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt1111 = ComposableSingletons$DetailHeroKt.INSTANCE;
                function3 = ComposableSingletons$DetailHeroKt.f0lambda$1048793764;
            }
            if ((i & 256) != 0) {
                ComposableSingletons$DetailHeroKt composableSingletons$DetailHeroKt1112 = ComposableSingletons$DetailHeroKt.INSTANCE;
                function4 = ComposableSingletons$DetailHeroKt.f1lambda$472970559;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1732162130, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero (DetailHero.kt:89)");
            }
            long pageColor16 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
            Modifier modifier$iv11111116 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), HeroHeight);
            MeasurePolicy measurePolicy$iv11111116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv11111116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv11111116 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11111116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11111116);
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
            Composer $this$Layout_u24lambda_u240$iv$iv11111116 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111116, measurePolicy$iv11111116, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111116, localMap$iv$iv11111116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111116, Integer.valueOf(compositeKeyHash$iv$iv11111116), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11111116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111116, materialized$iv$iv11111116, ComposeUiNode.Companion.getSetModifier());
            BoxScope $this$DetailHero_u24lambda_u2415 = BoxScopeInstance.INSTANCE;
            HeroBackdrop(anime, $composer2, Anime.$stable | (14 & $dirty));
            BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
            BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.62f), Color.box-impl(Color.copy-wmQWz5c$default(pageColor16, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(pageColor16))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
            if (focusedControl == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            BackButton(function0, z2, PaddingKt.padding-3ABfNKs($this$DetailHero_u24lambda_u2415.align(Modifier.Companion, Alignment.Companion.getTopStart()), Dp.constructor-impl(24.0f)), $composer2, 14 & ($dirty >> 6), 0);
            Modifier modifier$iv11111117 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default($this$DetailHero_u24lambda_u2415.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, Dp.constructor-impl(48.0f), Dp.constructor-impl(36.0f), 2, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv1111 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(36.0f));
            Alignment.Vertical verticalAlignment$iv1111 = Alignment.Companion.getBottom();
            MeasurePolicy measurePolicy$iv11111117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1111, verticalAlignment$iv1111, $composer2, 54);
            int compositeKeyHash$iv$iv11111117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv11111117 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11111117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11111117);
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
            Composer $this$Layout_u24lambda_u240$iv$iv11111117 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111117, measurePolicy$iv11111117, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111117, localMap$iv$iv11111117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111117, Integer.valueOf(compositeKeyHash$iv$iv11111117), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11111117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111117, materialized$iv$iv11111117, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$DetailHero_u24lambda_u240_u2415 = RowScopeInstance.INSTANCE;
            HeroPoster(anime, $composer2, Anime.$stable | (14 & $dirty));
            Modifier modifier$iv11111118 = RowScope.weight$default($this$DetailHero_u24lambda_u240_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv16 = Arrangement.INSTANCE.getBottom();
            Alignment.Horizontal horizontalAlignment$iv16 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv11111118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv16, horizontalAlignment$iv16, $composer2, 6);
            int compositeKeyHash$iv$iv11111118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv11111118 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11111118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11111118);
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
            Composer $this$Layout_u24lambda_u240$iv$iv11111118 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111118, measurePolicy$iv11111118, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111118, localMap$iv$iv11111118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111118, Integer.valueOf(compositeKeyHash$iv$iv11111118), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11111118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111118, materialized$iv$iv11111118, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope16 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(40), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(46), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 384, 24960, 110586);
            it = anime.getNameAlternative();
            if (it != null) {
                if (StringsKt.isBlank(it)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (z5) {
                    str = it;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            alt = str;
            if (str == null) {
                $composer2.startReplaceGroup(2069916941);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2069916942);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(alt, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 24960, 110586);
                Unit unit1111 = Unit.INSTANCE;
                $composer2.endReplaceGroup();
                Unit unit1112 = Unit.INSTANCE;
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
            HeroMeta(anime, $composer2, Anime.$stable | (14 & $dirty));
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            HeroGenres(anime, function2, $composer2, Anime.$stable | (14 & $dirty) | (112 & ($dirty >> 9)));
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
            Arrangement.Horizontal horizontalArrangement$iv1112 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            Alignment.Vertical verticalAlignment$iv1112 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv11111119 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv11111119 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1112, verticalAlignment$iv1112, $composer2, 54);
            int compositeKeyHash$iv$iv11111119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv11111119 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11111119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11111119);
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
            Composer $this$Layout_u24lambda_u240$iv$iv11111119 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111119, measurePolicy$iv11111119, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111119, localMap$iv$iv11111119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111119, Integer.valueOf(compositeKeyHash$iv$iv11111119), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11111119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111119, materialized$iv$iv11111119, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope16 = RowScopeInstance.INSTANCE;
            Shape shape16 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
            modifier2 = Modifier.Companion;
            if (($dirty & 3670016) == 1048576) {
                z3 = true;
            } else {
                z3 = false;
            }
            invalid$iv = z3;
            Object it$iv16 = $composer2.rememberedValue();
            if (invalid$iv) {
                int i111114 = focusedControl;
                Object value$iv1110 = (v1) -> {
                    return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv1110);
                obj = value$iv1110;
            } else {
                int i111115 = focusedControl;
                Object value$iv1111 = (v1) -> {
                    return DetailHero$lambda$0$0$0$2$0$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv1111);
                obj = value$iv1111;
            }
            Modifier modifierGraphicsLayer16 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj);
            if (focusedControl == 1) {
                $composer2.startReplaceGroup(1054684152);
                Modifier modifier1114 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(3.0f), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                $composer2.endReplaceGroup();
                modifier3 = modifier1114;
            } else {
                $composer2.startReplaceGroup(1054686646);
                $composer2.endReplaceGroup();
                modifier3 = Modifier.Companion;
            }
            ButtonKt.Button(function1, modifierGraphicsLayer16.then(modifier3), false, shape16, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24630, 12), (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(28.0f), Dp.constructor-impl(14.0f)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2111253918, true, (v1, v2, v3) -> {
                return DetailHero$lambda$0$0$0$2$1(r11, v1, v2, v3);
            }, $composer2, 54), $composer2, 817889280 | (14 & ($dirty >> 9)), 356);
            function4.invoke($composer2, Integer.valueOf(14 & ($dirty >> 24)));
            $composer2.endNode();
            $composer2.endNode();
            Modifier modifier$iv111111110 = SizeKt.width-3ABfNKs(Modifier.Companion, DetailsWidth);
            MeasurePolicy measurePolicy$iv111111110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv111111110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv111111110 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv111111110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111111110);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv5);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv111111110 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111110, measurePolicy$iv111111110, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111110, localMap$iv$iv111111110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111110, Integer.valueOf(compositeKeyHash$iv$iv111111110), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111111110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111110, materialized$iv$iv111111110, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope16 = BoxScopeInstance.INSTANCE;
            function3.invoke($composer2, Integer.valueOf(14 & ($dirty >> 21)));
            $composer2.endNode();
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier1115 = modifier;
            int i111116 = focusedControl;
            Function2<? super Composer, ? super Integer, Unit> function1115 = function3;
            Function2<? super Composer, ? super Integer, Unit> function1116 = function4;
            scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                return DetailHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
            });
        }
    }

    private static final Unit DetailHero$lambda$0$0$0$2$0$0(int $focusedControl, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        float scale = $focusedControl == 1 ? 1.06f : 1.0f;
        $this$graphicsLayer.setScaleX(scale);
        $this$graphicsLayer.setScaleY(scale);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2111253918, startOffset = 7585, endOffset = 7847)
    @Composable
    private static final Unit DetailHero$lambda$0$0$0$2$1(String $playLabel, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2111253918, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailHero.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DetailHero.kt:171)");
            }
            IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk($playLabel, (Modifier) null, 0L, (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597440, 0, 262062);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1100789227, startOffset = 8016, endOffset = 8705)
    @Composable
    private static final void HeroBackdrop(Anime anime, Composer $composer, int $changed) {
        String str;
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-1100789227);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(anime) : $composer2.changedInstance(anime) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1100789227, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.HeroBackdrop (DetailHero.kt:184)");
            }
            String banner = anime.getBanner();
            if (banner == null) {
                banner = anime.getPoster();
            }
            String path = banner;
            CompositionLocal this_$iv = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
            PlatformContext context = (PlatformContext) $composer2.consume(this_$iv);
            boolean invalid$iv = $composer2.changed(path);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                ImageRequest.Builder builder = new ImageRequest.Builder(context);
                if (path != null) {
                    builder = builder;
                    str = "https://image.tmdb.org/t/p/w780" + path;
                } else {
                    str = null;
                }
                Object value$iv = ImageRequests_nonAndroidKt.crossfade(builder.data(str).size(Size.ORIGINAL), 350).build();
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ImageRequest request = (ImageRequest) obj;
            Modifier modifier$iv = BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279505948L)), Color.box-impl(ColorKt.Color(4278913808L))}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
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
            SingletonAsyncImageKt.AsyncImage-10Xjiaw(request, (String) null, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, 1573296, 0, 1976);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return HeroBackdrop$lambda$2(r1, r2, v2, v3);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1390546868, startOffset = 8727, endOffset = 9528)
    @Composable
    private static final void HeroPoster(Anime anime, Composer $composer, int $changed) {
        String str;
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-1390546868);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(anime) : $composer2.changedInstance(anime) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1390546868, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.HeroPoster (DetailHero.kt:209)");
            }
            CompositionLocal this_$iv = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
            PlatformContext context = (PlatformContext) $composer2.consume(this_$iv);
            boolean invalid$iv = $composer2.changed(anime.getPoster());
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                ImageRequest.Builder builder = new ImageRequest.Builder(context);
                String it = anime.getPoster();
                if (it != null) {
                    builder = builder;
                    str = "https://image.tmdb.org/t/p/w342" + it;
                } else {
                    str = null;
                }
                Object value$iv = ImageRequests_nonAndroidKt.crossfade(builder.data(str).size(Size.ORIGINAL), 300).build();
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ImageRequest request = (ImageRequest) obj;
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14.0f));
            Modifier modifier$iv = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.size-VpY3zN4(Modifier.Companion, PosterWidth, PosterHeight), Dp.constructor-impl(24.0f), shape, false, 0L, 0L, 28, (Object) null), shape), ColorKt.Color(4279900708L), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shape);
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
            SingletonAsyncImageKt.AsyncImage-10Xjiaw(request, anime.getName(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, 1573248, 0, 1976);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return HeroPoster$lambda$2(r1, r2, v2, v3);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x0088  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:52:0x011e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0136  */
    /* JADX WARN: Code duplicated, block: B:56:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:59:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:64:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:70:0x02d9 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 509585915, startOffset = 9550, endOffset = 10435)
    @Composable
    private static final void BackButton(Function0<Unit> function0, boolean focused, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float f;
        float f2;
        long j;
        Modifier modifier2;
        Object it$iv;
        Object obj;
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(509585915);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focused) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(509585915, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.BackButton (DetailHero.kt:237)");
                }
                Modifier modifierClip = ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape());
                long j2 = Color.Companion.getBlack-0d7_KjU();
                if (focused) {
                    f = 0.8f;
                } else {
                    f = 0.5f;
                }
                Modifier modifier3 = BackgroundKt.background-bw27NRU$default(modifierClip, Color.copy-wmQWz5c$default(j2, f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                if (focused) {
                    f2 = Dp.constructor-impl(3.0f);
                } else {
                    f2 = Dp.constructor-impl(0.0f);
                }
                if (focused) {
                    j = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j = Color.Companion.getTransparent-0d7_KjU();
                }
                modifier2 = BorderKt.border-xT4_qwU(modifier3, f2, j, RoundedCornerShapeKt.getCircleShape());
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(10.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Volver", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
                TextKt.Text-Nvy7gAk("Volver", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return BackButton$lambda$2(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(509585915, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.BackButton (DetailHero.kt:237)");
            }
            Modifier modifierClip2 = ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape());
            long j3 = Color.Companion.getBlack-0d7_KjU();
            if (focused) {
                f = 0.8f;
            } else {
                f = 0.5f;
            }
            Modifier modifier5 = BackgroundKt.background-bw27NRU$default(modifierClip2, Color.copy-wmQWz5c$default(j3, f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            if (focused) {
                f2 = Dp.constructor-impl(3.0f);
            } else {
                f2 = Dp.constructor-impl(0.0f);
            }
            if (focused) {
                j = Color.Companion.getWhite-0d7_KjU();
            } else {
                j = Color.Companion.getTransparent-0d7_KjU();
            }
            modifier2 = BorderKt.border-xT4_qwU(modifier5, f2, j, RoundedCornerShapeKt.getCircleShape());
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv2);
                obj = value$iv2;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(10.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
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
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Volver", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
            TextKt.Text-Nvy7gAk("Volver", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier6 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return BackButton$lambda$2(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1314329860, startOffset = 10457, endOffset = 11473)
    @Composable
    private static final void HeroMeta(Anime anime, Composer $composer, int $changed) {
        String str;
        boolean z;
        boolean z2;
        Composer $composer2 = $composer.startRestartGroup(1314329860);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(anime) : $composer2.changedInstance(anime) ? 4 : 2;
        }
        if ($composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1314329860, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.HeroMeta (DetailHero.kt:254)");
            }
            String aired = anime.getAired();
            if (aired != null) {
                String text = StringsKt.take(aired, 4);
                if (text != null) {
                    if (text.length() == 4) {
                        String $this$all$iv = text;
                        int i = 0;
                        while (true) {
                            if (i >= $this$all$iv.length()) {
                                z2 = true;
                                break;
                            } else {
                                if (!Character.isDigit($this$all$iv.charAt(i))) {
                                    z2 = false;
                                    break;
                                }
                                i++;
                            }
                        }
                        if (z2) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    str = z ? text : null;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            String year = str;
            String details = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{year, AnimeFunctionsKt.getTypeAnime(anime.getType()), AnimeFunctionsKt.getStatusAnime(anime.getStatus())}), "   ·   ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Modifier modifier$iv = Modifier.Companion;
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
            if (anime.getVoteAverage() > 0.0d) {
                $composer2.startReplaceGroup(120678081);
                IconKt.Icon-ww6aTOc(StarKt.getStar(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), ColorKt.Color(4294951175L), $composer2, 3504, 0);
                TextKt.Text-Nvy7gAk(String.valueOf(((double) MathKt.roundToInt(anime.getVoteAverage() * 10.0d)) / 10.0d), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 1573248, 0, 131002);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(121078818);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(details, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.82f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 0, 131066);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return HeroMeta$lambda$2(r1, r2, v2, v3);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1505802140, startOffset = 11495, endOffset = 12315)
    @Composable
    private static final void HeroGenres(Anime anime, Function1<? super String, Unit> function1, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Composer $composer2 = $composer.startRestartGroup(1505802140);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(anime) : $composer2.changedInstance(anime) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1505802140, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.HeroGenres (DetailHero.kt:277)");
            }
            List genres = CollectionsKt.take(anime.getGenres(), 5);
            if (genres.isEmpty()) {
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                        return HeroGenres$lambda$0(r1, r2, r3, v3, v4);
                    });
                    return;
                }
                return;
            }
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv = Modifier.Companion;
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
            $composer2.startReplaceGroup(-1083779584);
            List $this$forEachIndexed$iv = genres;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int i = index$iv;
                index$iv++;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String genre = (String) item$iv;
                if (i > 0) {
                    $composer2.startReplaceGroup(622544099);
                    TextKt.Text-Nvy7gAk("·", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 390, 0, 262138);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2119044976);
                    $composer2.endReplaceGroup();
                }
                String strGenreDisplayName = GenreUtilsKt.genreDisplayName(genre);
                TextStyle textStyle = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null);
                long j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.78f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                Modifier modifier = Modifier.Companion;
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    modifier = modifier;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj;
                Indication indication = null;
                boolean z = false;
                String str = null;
                Role role = null;
                boolean invalid$iv = (($dirty & 112) == 32) | $composer2.changed(genre);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Modifier modifier2 = modifier;
                    Object value$iv2 = () -> {
                        return HeroGenres$lambda$1$0$1$0(r0, r1);
                    };
                    modifier = modifier2;
                    mutableInteractionSource = mutableInteractionSource;
                    indication = null;
                    z = false;
                    str = null;
                    role = null;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                TextKt.Text-Nvy7gAk(strGenreDisplayName, ClickableKt.clickable-O2vRcR0$default(modifier, mutableInteractionSource, indication, z, str, role, (Function0) obj2, 28, (Object) null), j, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, textStyle, $composer2, 384, 0, 131064);
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope((v3, v4) -> {
                return HeroGenres$lambda$2(r1, r2, r3, v3, v4);
            });
        }
    }

    private static final Unit HeroGenres$lambda$1$0$1$0(Function1 $onGenreClick, String $genre) {
        $onGenreClick.invoke($genre);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0337  */
    /* JADX WARN: Code duplicated, block: B:102:0x033b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0368  */
    /* JADX WARN: Code duplicated, block: B:109:0x037a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0398 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /* JADX WARN: Code duplicated, block: B:71:0x016e  */
    /* JADX WARN: Code duplicated, block: B:74:0x017b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0184  */
    /* JADX WARN: Code duplicated, block: B:79:0x018d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0208  */
    /* JADX WARN: Code duplicated, block: B:85:0x021c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0228  */
    /* JADX WARN: Code duplicated, block: B:89:0x029b  */
    /* JADX WARN: Code duplicated, block: B:90:0x029f  */
    /* JADX WARN: Code duplicated, block: B:93:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:94:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:97:0x0304  */
    /* JADX WARN: Code duplicated, block: B:98:0x0308  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 361727177, startOffset = 12379, endOffset = 13404)
    @Composable
    public static final void HeroListActions(boolean isFavorite, boolean isWatching, boolean isView, boolean isWatchLater, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, int focusedControl, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Intrinsics.checkNotNullParameter(function0, "onToggleFavorite");
        Intrinsics.checkNotNullParameter(function1, "onToggleWatching");
        Intrinsics.checkNotNullParameter(function2, "onToggleView");
        Intrinsics.checkNotNullParameter(function3, "onToggleWatchLater");
        Composer $composer2 = $composer.startRestartGroup(361727177);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(isFavorite) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isWatching) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(isView) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(isWatchLater) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 8388608 : 4194304;
        }
        if ((i & 256) == 0) {
            if (($changed & 100663296) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(focusedControl) ? 67108864 : 33554432;
            }
            if (($dirty & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 256) != 0) {
                    focusedControl = -1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(361727177, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.HeroListActions (DetailHero.kt:308)");
                }
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv = Modifier.Companion;
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ImageVector favorite = FavoriteKt.getFavorite(Icons.Rounded.INSTANCE);
                long jColor = ColorKt.Color(4293212469L);
                if (focusedControl == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                m765HeroActionButtonuDo3WH8(favorite, "Favorito", isFavorite, jColor, z2, function0, $composer2, 3120 | (896 & ($dirty << 6)) | (458752 & ($dirty << 3)));
                ImageVector visibility = VisibilityKt.getVisibility(Icons.Rounded.INSTANCE);
                long jColor2 = ColorKt.Color(4283215696L);
                if (focusedControl == 3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                m765HeroActionButtonuDo3WH8(visibility, "Viendo", isWatching, jColor2, z3, function1, $composer2, 3120 | (896 & ($dirty << 3)) | (458752 & $dirty));
                ImageVector bookmark = BookmarkKt.getBookmark(Icons.Rounded.INSTANCE);
                long jColor3 = ColorKt.Color(4294951175L);
                if (focusedControl == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                m765HeroActionButtonuDo3WH8(bookmark, "Terminado", isView, jColor3, z4, function2, $composer2, 3120 | (896 & $dirty) | (458752 & ($dirty >> 3)));
                ImageVector watchLater = WatchLaterKt.getWatchLater(Icons.Rounded.INSTANCE);
                long jColor4 = ColorKt.Color(4278238420L);
                if (focusedControl == 5) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                m765HeroActionButtonuDo3WH8(watchLater, "Ver después", isWatchLater, jColor4, z5, function3, $composer2, 3120 | (896 & ($dirty >> 3)) | (458752 & ($dirty >> 6)));
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                int i4 = focusedControl;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return HeroListActions$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
        }
        i2 = $dirty;
        i3 = 100663296;
        $dirty = i2 | i3;
        if (($dirty & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 256) != 0) {
                focusedControl = -1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(361727177, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.HeroListActions (DetailHero.kt:308)");
            }
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv2 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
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
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ImageVector favorite2 = FavoriteKt.getFavorite(Icons.Rounded.INSTANCE);
            long jColor5 = ColorKt.Color(4293212469L);
            if (focusedControl == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            m765HeroActionButtonuDo3WH8(favorite2, "Favorito", isFavorite, jColor5, z2, function0, $composer2, 3120 | (896 & ($dirty << 6)) | (458752 & ($dirty << 3)));
            ImageVector visibility2 = VisibilityKt.getVisibility(Icons.Rounded.INSTANCE);
            long jColor6 = ColorKt.Color(4283215696L);
            if (focusedControl == 3) {
                z3 = true;
            } else {
                z3 = false;
            }
            m765HeroActionButtonuDo3WH8(visibility2, "Viendo", isWatching, jColor6, z3, function1, $composer2, 3120 | (896 & ($dirty << 3)) | (458752 & $dirty));
            ImageVector bookmark2 = BookmarkKt.getBookmark(Icons.Rounded.INSTANCE);
            long jColor7 = ColorKt.Color(4294951175L);
            if (focusedControl == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            m765HeroActionButtonuDo3WH8(bookmark2, "Terminado", isView, jColor7, z4, function2, $composer2, 3120 | (896 & $dirty) | (458752 & ($dirty >> 3)));
            ImageVector watchLater2 = WatchLaterKt.getWatchLater(Icons.Rounded.INSTANCE);
            long jColor8 = ColorKt.Color(4278238420L);
            if (focusedControl == 5) {
                z5 = true;
            } else {
                z5 = false;
            }
            m765HeroActionButtonuDo3WH8(watchLater2, "Ver después", isWatchLater, jColor8, z5, function3, $composer2, 3120 | (896 & ($dirty >> 3)) | (458752 & ($dirty >> 6)));
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            int i5 = focusedControl;
            scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                return HeroListActions$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 860948221, startOffset = 13467, endOffset = 15041)
    @Composable
    /* JADX INFO: renamed from: HeroActionButton-uDo3WH8, reason: not valid java name */
    private static final void m765HeroActionButtonuDo3WH8(ImageVector icon, String label, boolean active, long activeColor, boolean focused, Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(860948221);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(active) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(activeColor) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(focused) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        if (!$composer2.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(860948221, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.HeroActionButton (DetailHero.kt:326)");
            }
            State container$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(active ? activeColor : Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), AnimationSpecKt.tween$default(220, 0, (Easing) null, 6, (Object) null), "heroActionContainer", (Function1) null, $composer2, 432, 8);
            TooltipArea_desktopKt.TooltipArea(ComposableLambdaKt.rememberComposableLambda(-112820862, true, (v1, v2) -> {
                return HeroActionButton_uDo3WH8$lambda$1(r2, v1, v2);
            }, $composer2, 54), (Modifier) null, 350, (TooltipPlacement) null, ComposableLambdaKt.rememberComposableLambda(-208311298, true, (v6, v7) -> {
                return HeroActionButton_uDo3WH8$lambda$2(r6, r7, r8, r9, r10, r11, v6, v7);
            }, $composer2, 54), $composer2, 24966, 10);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return HeroActionButton_uDo3WH8$lambda$3(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -112820862, startOffset = 13868, endOffset = 14218)
    @Composable
    private static final Unit HeroActionButton_uDo3WH8$lambda$1(String $label, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-112820862, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.HeroActionButton.<anonymous> (DetailHero.kt:334)");
            }
            TextKt.Text-Nvy7gAk($label, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6.0f))), ColorKt.Color(3859812376L), (Shape) null, 2, (Object) null), Dp.constructor-impl(10.0f), Dp.constructor-impl(6.0f)), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 262120);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit HeroActionButton_uDo3WH8$lambda$2$0$0(boolean $focused, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        float scale = $focused ? 1.14f : 1.0f;
        $this$graphicsLayer.setScaleX(scale);
        $this$graphicsLayer.setScaleY(scale);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -208311298, startOffset = 14253, endOffset = 15039)
    @Composable
    private static final Unit HeroActionButton_uDo3WH8$lambda$2(boolean $focused, boolean $active, Function0 $onClick, State $container$delegate, ImageVector $icon, String $label, Composer $composer, int $changed) {
        Object obj;
        long j;
        Object obj2;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-208311298, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.HeroActionButton.<anonymous> (DetailHero.kt:346)");
            }
            Modifier modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f));
            boolean invalid$iv = $composer.changed($focused);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v1) -> {
                    return HeroActionButton_uDo3WH8$lambda$2$0$0(r0, v1);
                };
                modifier = modifier;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), RoundedCornerShapeKt.getCircleShape()), ((Color) $container$delegate.getValue()).unbox-impl(), (Shape) null, 2, (Object) null);
            float f = $focused ? Dp.constructor-impl(3.0f) : Dp.constructor-impl(1.0f);
            if ($focused) {
                j = Color.Companion.getWhite-0d7_KjU();
            } else {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), $active ? 0.0f : 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            Modifier modifier3 = BorderKt.border-xT4_qwU(modifier2, f, j, RoundedCornerShapeKt.getCircleShape());
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                modifier3 = modifier3;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifier$iv = ClickableKt.clickable-O2vRcR0$default(modifier3, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, $onClick, 28, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc($icon, $label, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f)), Color.Companion.getWhite-0d7_KjU(), $composer, 3456, 0);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
