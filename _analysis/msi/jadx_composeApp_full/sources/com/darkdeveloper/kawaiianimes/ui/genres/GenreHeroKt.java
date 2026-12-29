package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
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
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.TextUnitKt;
import coil3.PlatformContext;
import coil3.compose.LocalPlatformContext_nonAndroidKt;
import coil3.compose.SingletonAsyncImageKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_nonAndroidKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenControlsKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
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

/* JADX INFO: compiled from: GenreHero.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenreHeroKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000h\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\u001as\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0001b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d¢\u0006\u0002\u0010\u0019\u001aM\u0010\u001e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d¢\u0006\u0002\u0010 \u001a'\u0010!\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d¢\u0006\u0002\u0010\"\u001aU\u0010#\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d¢\u0006\u0002\u0010$\u001a'\u0010%\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d¢\u0006\u0002\u0010&\u001a9\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u0011H\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d¢\u0006\u0002\u0010+\u001a7\u0010,\u001a\u00020\t2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d¢\u0006\u0002\u0010.\u001a\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u00100\u001a\u00020\u000fH\u0000\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0004\n\u0002\u00103\"\u0010\u00104\u001a\u000202X\u0082\u0004¢\u0006\u0004\n\u0002\u00103\"\u000e\u00105\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u00106\u001a\u000202X\u0082\u0004¢\u0006\u0004\n\u0002\u00103\"\u0010\u00107\u001a\u000202X\u0082\u0004¢\u0006\u0004\n\u0002\u00103\"\u0010\u00108\u001a\u000202X\u0082\u0004¢\u0006\u0004\n\u0002\u00103\"\u0010\u00109\u001a\u000202X\u0082\u0004¢\u0006\u0004\n\u0002\u00103\"\u000e\u0010:\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010;\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010<\u001a\u00020=X\u0082T¢\u0006\u0002\n\u0000¨\u0006>²\u0006\n\u0010?\u001a\u00020\u0007X\u008a\u0084\u0002"}, d2 = {"PageColor", "Landroidx/compose/ui/graphics/Color;", "J", "PosterShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "POSTER_ROTATIONS", "", "", "GenreHero", "", "name", "", "stats", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats;", "visibleCount", "", "loading", "", "colors", "Lkotlin/Pair;", "collapsed", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats;IZLkotlin/Pair;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "CompactBar", "total", "(Ljava/lang/String;IILkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "Watermark", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "HeroText", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats;IZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "StatRow", "(Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats;Landroidx/compose/runtime/Composer;I)V", "StatPill", "value", "label", "star", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "PosterFan", "posters", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "rotationsFor", "count", "HERO_HEIGHT", "Landroidx/compose/ui/unit/Dp;", "F", "COMPACT_HEIGHT", "COMPACT_SHOW_BELOW", "POSTERS_MIN_WIDTH", "POSTER_WIDTH", "POSTER_HEIGHT", "POSTER_STEP", "TEXT_IN_MS", "POSTER_IN_MS", "POSTER_STAGGER_MS", "", "KawaiiAnimesKMP:composeApp", "progress"})
@SourceDebugExtension({"SMAP\nGenreHero.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenreHero.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 12 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 13 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 14 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 15 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,270:1\n30#2:271\n30#2:275\n30#2:367\n53#3,3:272\n53#3,3:276\n53#3,3:368\n142#4:279\n142#4:280\n142#4:313\n142#4:326\n142#4:365\n142#4:366\n142#4:371\n142#4:372\n142#4:377\n142#4:416\n142#4:417\n142#4:418\n142#4:447\n142#4:461\n142#4:520\n142#4:521\n142#4:608\n142#4:619\n142#4:620\n142#4:621\n142#4:622\n142#4:623\n142#4:624\n142#4:625\n99#5,6:281\n106#5:312\n99#5:378\n95#5,10:379\n106#5:415\n99#5,6:419\n106#5:451\n81#6,6:287\n88#6,6:302\n96#6:311\n81#6,6:343\n88#6,6:358\n96#6:375\n81#6,6:389\n88#6,6:404\n96#6:414\n81#6,6:425\n88#6,6:440\n96#6:450\n81#6,6:471\n88#6,6:486\n96#6:525\n81#6,6:544\n88#6,6:559\n96#6:568\n81#6,6:586\n88#6,6:601\n96#6:611\n402#7,9:293\n411#7,3:308\n402#7,9:349\n411#7:364\n412#7,2:373\n402#7,9:395\n411#7:410\n412#7,2:412\n402#7,9:431\n411#7:446\n412#7,2:448\n402#7,9:477\n411#7:492\n412#7,2:523\n402#7,9:550\n411#7,3:565\n402#7,9:592\n411#7:607\n412#7,2:609\n1047#8,6:314\n1047#8,6:320\n1047#8,6:327\n1047#8,6:453\n1047#8,6:495\n1047#8,6:501\n1047#8,6:507\n1047#8,6:514\n1047#8,6:528\n1047#8,6:570\n1047#8,6:613\n87#9:333\n84#9,9:334\n94#9:376\n1#10:411\n75#11:452\n85#12:459\n61#12:460\n85#12:513\n70#13:462\n68#13,8:463\n77#13:526\n70#13:534\n67#13,9:535\n77#13:569\n70#13:576\n67#13,9:577\n77#13:612\n2208#14,2:493\n2210#14:522\n85#15:527\n*S KotlinDebug\n*F\n+ 1 GenreHero.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroKt\n*L\n83#1:271\n84#1:275\n169#1:367\n83#1:272,3\n84#1:276,3\n169#1:368,3\n116#1:279\n117#1:280\n143#1:313\n153#1:326\n160#1:365\n162#1:366\n171#1:371\n183#1:372\n191#1:377\n204#1:416\n205#1:417\n206#1:418\n209#1:447\n220#1:461\n243#1:520\n245#1:521\n98#1:608\n58#1:619\n260#1:620\n261#1:621\n263#1:622\n264#1:623\n265#1:624\n266#1:625\n115#1:281,6\n115#1:312\n191#1:378\n191#1:379,10\n191#1:415\n200#1:419,6\n200#1:451\n115#1:287,6\n115#1:302,6\n115#1:311\n151#1:343,6\n151#1:358,6\n151#1:375\n191#1:389,6\n191#1:404,6\n191#1:414\n200#1:425,6\n200#1:440,6\n200#1:450\n220#1:471,6\n220#1:486,6\n220#1:525\n86#1:544,6\n86#1:559,6\n86#1:568\n95#1:586,6\n95#1:601,6\n95#1:611\n115#1:293,9\n115#1:308,3\n151#1:349,9\n151#1:364\n151#1:373,2\n191#1:395,9\n191#1:410\n191#1:412,2\n200#1:431,9\n200#1:446\n200#1:448,2\n220#1:477,9\n220#1:492\n220#1:523,2\n86#1:550,9\n86#1:565,3\n95#1:592,9\n95#1:607\n95#1:609,2\n149#1:314,6\n150#1:320,6\n154#1:327,6\n219#1:453,6\n222#1:495,6\n223#1:501,6\n227#1:507,6\n238#1:514,6\n86#1:528,6\n95#1:570,6\n107#1:613,6\n151#1:333\n151#1:334,9\n151#1:376\n217#1:452\n220#1:459\n220#1:460\n236#1:513\n220#1:462\n220#1:463,8\n220#1:526\n86#1:534\n86#1:535,9\n86#1:569\n95#1:576\n95#1:577,9\n95#1:612\n221#1:493,2\n221#1:522\n73#1:527\n*E\n"})
public final class GenreHeroKt {
    private static final float COMPACT_SHOW_BELOW = 0.98f;
    private static final int TEXT_IN_MS = 450;
    private static final int POSTER_IN_MS = 520;
    private static final long POSTER_STAGGER_MS = 90;
    private static final long PageColor = ColorKt.Color(4278782220L);
    private static final RoundedCornerShape PosterShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14.0f));
    private static final List<Float> POSTER_ROTATIONS = CollectionsKt.listOf(new Float[]{Float.valueOf(-11.0f), Float.valueOf(-5.0f), Float.valueOf(0.0f), Float.valueOf(5.0f), Float.valueOf(11.0f)});
    private static final float HERO_HEIGHT = Dp.constructor-impl(280.0f);
    private static final float COMPACT_HEIGHT = Dp.constructor-impl(76.0f);
    private static final float POSTERS_MIN_WIDTH = Dp.constructor-impl(980.0f);
    private static final float POSTER_WIDTH = Dp.constructor-impl(132.0f);
    private static final float POSTER_HEIGHT = Dp.constructor-impl(198.0f);
    private static final float POSTER_STEP = Dp.constructor-impl(74.0f);

    private static final Unit GenreHero$lambda$2(String $name, GenreHeroStats $stats, int $visibleCount, boolean $loading, Pair $colors, boolean $collapsed, Function0 $onBack, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        GenreHero($name, $stats, $visibleCount, $loading, $colors, $collapsed, $onBack, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit CompactBar$lambda$1(String $name, int $visibleCount, int $total, Function0 $onBack, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        CompactBar($name, $visibleCount, $total, $onBack, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit Watermark$lambda$0(String $name, int $$changed, Composer $composer, int $force) {
        Watermark($name, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit HeroText$lambda$4(String $name, GenreHeroStats $stats, int $visibleCount, boolean $loading, Function0 $onBack, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        HeroText($name, $stats, $visibleCount, $loading, $onBack, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit StatRow$lambda$1(GenreHeroStats $stats, int $$changed, Composer $composer, int $force) {
        StatRow($stats, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit StatPill$lambda$1(String $value, String $label, boolean $star, int $$changed, int $$default, Composer $composer, int $force) {
        StatPill($value, $label, $star, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit PosterFan$lambda$2(List $posters, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        PosterFan($posters, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x015b  */
    /* JADX WARN: Code duplicated, block: B:67:0x015f  */
    /* JADX WARN: Code duplicated, block: B:70:0x016c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0175  */
    /* JADX WARN: Code duplicated, block: B:75:0x0183  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:83:0x030b  */
    /* JADX WARN: Code duplicated, block: B:86:0x031d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0339 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -732190983, startOffset = 2694, endOffset = 4788)
    @Composable
    public static final void GenreHero(String name, GenreHeroStats stats, int visibleCount, boolean loading, Pair<Color, Color> pair, boolean collapsed, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float f;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(stats, "stats");
        Intrinsics.checkNotNullParameter(pair, "colors");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-732190983);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(name) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(stats) : $composer2.changedInstance(stats) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(visibleCount) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(loading) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(pair) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(collapsed) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 1048576 : 524288;
        }
        if ((i & 128) == 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 8388608 : 4194304;
            }
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 128) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-732190983, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenreHero (GenreHero.kt:70)");
                }
                long start = ((Color) pair.component1()).unbox-impl();
                long end = ((Color) pair.component2()).unbox-impl();
                if (collapsed) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                State progress$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(220, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "heroProgress", (Function1) null, $composer2, 3072, 20);
                Modifier modifierBackground$default = BackgroundKt.background$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), DpKt.lerp-Md-fbLM(COMPACT_HEIGHT, HERO_HEIGHT, GenreHero$lambda$0(progress$delegate))), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(start), Color.box-impl(end)}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                Brush.Companion companion = Brush.Companion;
                List listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
                long v1$iv$iv = Float.floatToRawIntBits(2200.0f);
                long v2$iv$iv = Float.floatToRawIntBits(60.0f);
                Modifier modifierBackground$default2 = BackgroundKt.background$default(modifierBackground$default, Brush.Companion.radialGradient-P_Vx-Ks$default(companion, listListOf, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 1100.0f, 0, 8, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                Brush.Companion companion2 = Brush.Companion;
                List listListOf2 = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
                long v1$iv$iv2 = Float.floatToRawIntBits(0.0f);
                long v2$iv$iv2 = Float.floatToRawIntBits(560.0f);
                BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background$default(modifierBackground$default2, Brush.Companion.radialGradient-P_Vx-Ks$default(companion2, listListOf2, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 900.0f, 0, 8, (Object) null), (Shape) null, 0.0f, 6, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1267204401, true, (v6, v7, v8) -> {
                    return GenreHero$lambda$1(r5, r6, r7, r8, r9, r10, v6, v7, v8);
                }, $composer2, 54), $composer2, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return GenreHero$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i2 = $dirty;
        i3 = User32.WS_CAPTION;
        $dirty = i2 | i3;
        if (($dirty & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 128) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-732190983, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenreHero (GenreHero.kt:70)");
            }
            long start2 = ((Color) pair.component1()).unbox-impl();
            long end2 = ((Color) pair.component2()).unbox-impl();
            if (collapsed) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            State progress$delegate2 = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(220, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "heroProgress", (Function1) null, $composer2, 3072, 20);
            Modifier modifierBackground$default3 = BackgroundKt.background$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), DpKt.lerp-Md-fbLM(COMPACT_HEIGHT, HERO_HEIGHT, GenreHero$lambda$0(progress$delegate2))), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(start2), Color.box-impl(end2)}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
            Brush.Companion companion3 = Brush.Companion;
            List listListOf3 = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
            long v1$iv$iv3 = Float.floatToRawIntBits(2200.0f);
            long v2$iv$iv3 = Float.floatToRawIntBits(60.0f);
            Modifier modifierBackground$default4 = BackgroundKt.background$default(modifierBackground$default3, Brush.Companion.radialGradient-P_Vx-Ks$default(companion3, listListOf3, Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), 1100.0f, 0, 8, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
            Brush.Companion companion4 = Brush.Companion;
            List listListOf4 = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
            long v1$iv$iv4 = Float.floatToRawIntBits(0.0f);
            long v2$iv$iv4 = Float.floatToRawIntBits(560.0f);
            BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background$default(modifierBackground$default4, Brush.Companion.radialGradient-P_Vx-Ks$default(companion4, listListOf4, Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L)), 900.0f, 0, 8, (Object) null), (Shape) null, 0.0f, 6, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1267204401, true, (v6, v7, v8) -> {
                return GenreHero$lambda$1(r5, r6, r7, r8, r9, r10, v6, v7, v8);
            }, $composer2, 54), $composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return GenreHero$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }

    private static final float GenreHero$lambda$0(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit GenreHero$lambda$1$0$0(State $progress$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(GenreHero$lambda$0($progress$delegate));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x020f  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1267204401, startOffset = 3681, endOffset = 4786)
    @Composable
    private static final Unit GenreHero$lambda$1(State $progress$delegate, GenreHeroStats $stats, String $name, int $visibleCount, Function0 $onBack, boolean $loading, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        Object obj;
        boolean z;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1267204401, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.GenreHero.<anonymous> (GenreHero.kt:85)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            boolean invalid$iv = $composer.changed($progress$delegate);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v1) -> {
                    return GenreHero$lambda$1$0$0(r0, v1);
                };
                modifierFillMaxSize$default = modifierFillMaxSize$default;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv = GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxSize$default, (Function1) obj);
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            Watermark($name, $composer, 0);
            $composer.endNode();
            BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.55f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(PageColor))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer, 6);
            if (Dp.compareTo-0680j_4($this$BoxWithConstraints.getMaxWidth-D9Ej5fM(), POSTERS_MIN_WIDTH) <= 0) {
                z = false;
            } else {
                if (!$stats.getPosters().isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
            }
            boolean showPosters = z;
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            boolean invalid$iv2 = $composer.changed($progress$delegate);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v1) -> {
                    return GenreHero$lambda$1$2$0(r0, v1);
                };
                modifierFillMaxSize$default2 = modifierFillMaxSize$default2;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifier$iv2 = GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxSize$default2, (Function1) obj2);
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            BoxScope $this$GenreHero_u24lambda_u241_u243 = BoxScopeInstance.INSTANCE;
            HeroText($name, $stats, $visibleCount, $loading, $onBack, $this$GenreHero_u24lambda_u241_u243.align(Modifier.Companion, Alignment.Companion.getCenterStart()), $composer, GenreHeroStats.$stable << 3);
            if (!showPosters) {
                $composer.startReplaceGroup(1604887989);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1604767864);
                PosterFan($stats.getPosters(), PaddingKt.padding-qDBjuR0$default($this$GenreHero_u24lambda_u241_u243.align(Modifier.Companion, Alignment.Companion.getCenterEnd()), 0.0f, 0.0f, Dp.constructor-impl(72.0f), 0.0f, 11, (Object) null), $composer, 0, 0);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (GenreHero$lambda$0($progress$delegate) < COMPACT_SHOW_BELOW) {
                $composer.startReplaceGroup(1477024520);
                String str = $name;
                int i = $visibleCount;
                int total = $stats.getTotal();
                Function0 function0 = $onBack;
                Modifier modifierAlign = $this$BoxWithConstraints.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                boolean invalid$iv3 = $composer.changed($progress$delegate);
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = (v1) -> {
                        return GenreHero$lambda$1$4$0(r0, v1);
                    };
                    str = str;
                    i = i;
                    total = total;
                    function0 = function0;
                    modifierAlign = modifierAlign;
                    $composer.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                CompactBar(str, i, total, function0, GraphicsLayerModifierKt.graphicsLayer(modifierAlign, (Function1) obj3), $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1477311859);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit GenreHero$lambda$1$2$0(State $progress$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(GenreHero$lambda$0($progress$delegate));
        return Unit.INSTANCE;
    }

    private static final Unit GenreHero$lambda$1$4$0(State $progress$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(1.0f - GenreHero$lambda$0($progress$delegate));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 322028055, startOffset = 4810, endOffset = 5536)
    @Composable
    private static final void CompactBar(String name, int visibleCount, int total, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(322028055);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(name) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(visibleCount) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(total) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(modifier) ? 16384 : 8192;
        }
        if (!$composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(322028055, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.CompactBar (GenreHero.kt:113)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(modifier, Dp.constructor-impl(36.0f), 0.0f, 2, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(16.0f));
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
            DesktopScreenControlsKt.m968ControlChipRFMEUTM("Géneros", function0, null, ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), null, false, 0L, $composer2, 6 | (112 & ($dirty >> 6)), 116);
            TextKt.Text-Nvy7gAk(name, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(26), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 24576, 245674);
            TextKt.Text-Nvy7gAk(visibleCount == total ? GenreTileKt.countLabel(total) : visibleCount + " de " + GenreTileKt.countLabel(total), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return CompactBar$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -219280764, startOffset = 5558, endOffset = 5993)
    @Composable
    private static final void Watermark(String name, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-219280764);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(name) ? 4 : 2;
        }
        if ($composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-219280764, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.Watermark (GenreHero.kt:130)");
            }
            String upperCase = name.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            TextKt.Text-Nvy7gAk(upperCase, OffsetKt.offset-VpY3zN4(Modifier.Companion, Dp.constructor-impl(-12.0f), Dp.constructor-impl(70.0f)), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getClip-gIe3tQ8(), false, 1, 0, (Function1) null, new TextStyle(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), TextUnitKt.getSp(150), FontWeight.Companion.getBlack(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, new Stroke(3.0f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16760824, (DefaultConstructorMarker) null), $composer2, 48, 28032, 102396);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return Watermark$lambda$0(r1, r2, v2, v3);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1098723407, startOffset = 6015, endOffset = 7649)
    @Composable
    private static final void HeroText(String name, GenreHeroStats stats, int visibleCount, boolean loading, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        String strCountLabel;
        Composer $composer2 = $composer.startRestartGroup(1098723407);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(name) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(stats) : $composer2.changedInstance(stats) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(visibleCount) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(loading) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(modifier) ? 131072 : 65536;
        }
        if (!$composer2.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1098723407, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.HeroText (GenreHero.kt:147)");
            }
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Animatable entrance = (Animatable) obj;
            Object it$iv2 = Unit.INSTANCE;
            boolean invalid$iv = $composer2.changedInstance(entrance);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new GenreHeroKt$HeroText$1$1(entrance, null);
                it$iv2 = it$iv2;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv3;
            }
            EffectsKt.LaunchedEffect(it$iv2, (Function2) obj2, $composer2, 6);
            Modifier modifier2 = PaddingKt.padding-qDBjuR0$default(modifier, Dp.constructor-impl(36.0f), 0.0f, Dp.constructor-impl(24.0f), 0.0f, 10, (Object) null);
            boolean invalid$iv2 = $composer2.changedInstance(entrance);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (v1) -> {
                    return HeroText$lambda$2$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv4;
            }
            Modifier modifier$iv = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj3);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            DesktopScreenControlsKt.m968ControlChipRFMEUTM("Géneros", function0, null, ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), null, false, 0L, $composer2, 6 | (112 & ($dirty >> 9)), 116);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk("GÉNERO", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(3), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261126, 0, 261802);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
            long j = Color.Companion.getWhite-0d7_KjU();
            long sp = TextUnitKt.getSp(54);
            FontWeight black = FontWeight.Companion.getBlack();
            long j2 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            long v1$iv$iv = Float.floatToRawIntBits(0.0f);
            long v2$iv$iv = Float.floatToRawIntBits(4.0f);
            TextKt.Text-Nvy7gAk(name, (Modifier) null, j, (TextAutoSize) null, sp, (FontStyle) null, black, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, new Shadow(j2, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 16.0f, (DefaultConstructorMarker) null), (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (DefaultConstructorMarker) null), $composer2, 1597824 | (14 & $dirty), 12607488, 114602);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10.0f)), $composer2, 6);
            if (loading) {
                strCountLabel = "Cargando…";
            } else {
                strCountLabel = visibleCount == stats.getTotal() ? GenreTileKt.countLabel(stats.getTotal()) : visibleCount + " de " + GenreTileKt.countLabel(stats.getTotal());
            }
            TextKt.Text-Nvy7gAk(strCountLabel, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
            if (loading) {
                $composer2.startReplaceGroup(-253526467);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-253604308);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), $composer2, 6);
                StatRow(stats, $composer2, GenreHeroStats.$stable | (14 & ($dirty >> 3)));
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return HeroText$lambda$4(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final Unit HeroText$lambda$2$0(Animatable $entrance, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number) $entrance.getValue()).floatValue());
        $this$graphicsLayer.setTranslationX((1.0f - ((Number) $entrance.getValue()).floatValue()) * (-32.0f));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -189343693, startOffset = 7671, endOffset = 8087)
    @Composable
    private static final void StatRow(GenreHeroStats stats, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-189343693);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(stats) : $composer2.changedInstance(stats) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-189343693, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.StatRow (GenreHero.kt:189)");
            }
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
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
            Double averageRating = stats.getAverageRating();
            if (averageRating == null) {
                $composer2.startReplaceGroup(1029650816);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1029650817);
                StatPill(String.valueOf(averageRating.doubleValue()), "valoración", true, $composer2, 432, 0);
                $composer2.endReplaceGroup();
            }
            if (stats.getAiring() > 0) {
                $composer2.startReplaceGroup(-1490803528);
                StatPill(String.valueOf(stats.getAiring()), "en emisión", false, $composer2, 48, 4);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1029770291);
                $composer2.endReplaceGroup();
            }
            if (stats.getMovies() > 0) {
                $composer2.startReplaceGroup(-1490801186);
                StatPill(String.valueOf(stats.getMovies()), stats.getMovies() == 1 ? "película" : "películas", false, $composer2, 0, 4);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1029879411);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return StatRow$lambda$1(r1, r2, v2, v3);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x0088  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:40:0x016d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0181  */
    /* JADX WARN: Code duplicated, block: B:44:0x018d  */
    /* JADX WARN: Code duplicated, block: B:47:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:48:0x0232  */
    /* JADX WARN: Code duplicated, block: B:52:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:55:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:58:0x02de A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -188098628, startOffset = 8109, endOffset = 8882)
    @Composable
    private static final void StatPill(String value, String label, boolean star, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-188098628);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(value) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(star) ? 256 : 128;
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
                    star = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-188098628, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.StatPill (GenreHero.kt:198)");
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.28f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.constructor-impl(14.0f), Dp.constructor-impl(7.0f));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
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
                if (star) {
                    $composer2.startReplaceGroup(-1454548484);
                    IconKt.Icon-ww6aTOc(StarKt.getStar(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), ColorKt.Color(4294951175L), $composer2, 3504, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1454442774);
                    $composer2.endReplaceGroup();
                }
                TextKt.Text-Nvy7gAk(value, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 0, 262058);
                TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 3)), 0, 262122);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z2 = star;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return StatPill$lambda$1(r1, r2, r3, r4, r5, v5, v6);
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
                star = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-188098628, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.StatPill (GenreHero.kt:198)");
            }
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.28f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.constructor-impl(14.0f), Dp.constructor-impl(7.0f));
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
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
            if (star) {
                $composer2.startReplaceGroup(-1454548484);
                IconKt.Icon-ww6aTOc(StarKt.getStar(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), ColorKt.Color(4294951175L), $composer2, 3504, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1454442774);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(value, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 0, 262058);
            TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 3)), 0, 262122);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z3 = star;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return StatPill$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:33:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:43:0x0106  */
    /* JADX WARN: Code duplicated, block: B:44:0x0114  */
    /* JADX WARN: Code duplicated, block: B:47:0x014a A[LOOP:1: B:45:0x0143->B:47:0x014a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0241  */
    /* JADX WARN: Code duplicated, block: B:56:0x0255  */
    /* JADX WARN: Code duplicated, block: B:57:0x0261  */
    /* JADX WARN: Code duplicated, block: B:61:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:63:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:68:0x032f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0384  */
    /* JADX WARN: Code duplicated, block: B:80:0x03de  */
    /* JADX WARN: Code duplicated, block: B:86:0x048e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0532  */
    /* JADX WARN: Code duplicated, block: B:95:0x0542  */
    /* JADX WARN: Code duplicated, block: B:98:0x0553 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1946341366, startOffset = 8904, endOffset = 10564)
    @Composable
    private static final void PosterFan(List<String> list, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        PlatformContext context;
        int count;
        boolean invalid$iv;
        float fFloatValue;
        ArrayList arrayList;
        int i4;
        ArrayList arrayListTake;
        Object obj;
        List rotations;
        Function0 factory$iv$iv$iv;
        BoxScope $this$PosterFan_u24lambda_u241;
        int index$iv;
        int index;
        String path;
        boolean invalid$iv2;
        Object obj2;
        Animatable entrance;
        String str;
        boolean invalid$iv3;
        Object obj3;
        boolean invalid$iv4;
        Object obj4;
        Modifier modifier2;
        boolean invalid$iv5;
        Object obj5;
        Composer $composer2 = $composer.startRestartGroup(1946341366);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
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
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1946341366, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.PosterFan (GenreHero.kt:215)");
                }
                CompositionLocal this_$iv = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                context = (PlatformContext) $composer2.consume(this_$iv);
                count = list.size();
                invalid$iv = $composer2.changed(count);
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    if (count <= 1) {
                        arrayListTake = CollectionsKt.listOf(Float.valueOf(0.0f));
                    } else if (count >= POSTER_ROTATIONS.size()) {
                        arrayListTake = CollectionsKt.take(POSTER_ROTATIONS, count);
                    } else {
                        fFloatValue = (((Number) CollectionsKt.last(POSTER_ROTATIONS)).floatValue() - ((Number) CollectionsKt.first(POSTER_ROTATIONS)).floatValue()) / (count - 1);
                        arrayList = new ArrayList(count);
                        for (i4 = 0; i4 < count; i4++) {
                            arrayList.add(Float.valueOf(((Number) CollectionsKt.first(POSTER_ROTATIONS)).floatValue() + (fFloatValue * i4)));
                        }
                        arrayListTake = arrayList;
                    }
                    Object it$iv2 = arrayListTake;
                    $composer2.updateRememberedValue(it$iv2);
                    obj = it$iv2;
                } else {
                    obj = it$iv;
                }
                rotations = (List) obj;
                float arg0$iv = POSTER_STEP;
                int other$iv = count - 1;
                float arg0$iv2 = Dp.constructor-impl((arg0$iv * other$iv) + 0.0f);
                float other$iv2 = POSTER_WIDTH;
                float arg0$iv3 = Dp.constructor-impl(arg0$iv2 + other$iv2 + 0.0f);
                float other$iv3 = Dp.constructor-impl(24.0f);
                float f = Dp.constructor-impl(arg0$iv3 + other$iv3 + 0.0f);
                float arg0$iv4 = POSTER_HEIGHT;
                float other$iv4 = Dp.constructor-impl(40.0f);
                Modifier modifier$iv = SizeKt.size-VpY3zN4(modifier, f, Dp.constructor-impl(arg0$iv4 + other$iv4 + 0.0f));
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                $this$PosterFan_u24lambda_u241 = BoxScopeInstance.INSTANCE;
                $composer2.startReplaceGroup(-155531089);
                List<String> $this$forEachIndexed$iv = list;
                index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    index = index$iv;
                    index$iv++;
                    if (index < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    path = (String) item$iv;
                    invalid$iv2 = $composer2.changed(path);
                    Object it$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv);
                        obj2 = value$iv;
                    } else {
                        obj2 = it$iv3;
                    }
                    entrance = (Animatable) obj2;
                    str = path;
                    invalid$iv3 = $composer2.changed(index) | $composer2.changedInstance(entrance);
                    Object it$iv4 = $composer2.rememberedValue();
                    if (!invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = (Function2) new GenreHeroKt$PosterFan$1$1$1$1(index, entrance, null);
                        str = str;
                        $composer2.updateRememberedValue(value$iv2);
                        obj3 = value$iv2;
                    } else {
                        obj3 = it$iv4;
                    }
                    EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 0);
                    invalid$iv4 = $composer2.changed(path);
                    Object it$iv5 = $composer2.rememberedValue();
                    if (!invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = ImageRequests_nonAndroidKt.crossfade(new ImageRequest.Builder(context).data("https://image.tmdb.org/t/p/w342" + path), 250).build();
                        $composer2.updateRememberedValue(value$iv3);
                        obj4 = value$iv3;
                    } else {
                        obj4 = it$iv5;
                    }
                    ImageRequest request = (ImageRequest) obj4;
                    ContentScale crop = ContentScale.Companion.getCrop();
                    Modifier modifierAlign = $this$PosterFan_u24lambda_u241.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                    float arg0$iv5 = POSTER_STEP;
                    modifier2 = SizeKt.size-VpY3zN4(OffsetKt.offset-VpY3zN4$default(modifierAlign, Dp.constructor-impl((arg0$iv5 * index) + 0.0f), 0.0f, 2, (Object) null), POSTER_WIDTH, POSTER_HEIGHT);
                    invalid$iv5 = $composer2.changedInstance(entrance) | $composer2.changedInstance(rotations) | $composer2.changed(index);
                    Object it$iv6 = $composer2.rememberedValue();
                    if (!invalid$iv5 || it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv4 = (v3) -> {
                            return PosterFan$lambda$1$0$3$0(r0, r1, r2, v3);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv4);
                        obj5 = value$iv4;
                    } else {
                        obj5 = it$iv6;
                    }
                    SingletonAsyncImageKt.AsyncImage-10Xjiaw(request, (String) null, BorderKt.border-xT4_qwU(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj5), Dp.constructor-impl(18.0f), PosterShape, false, Color.Companion.getBlack-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 4, (Object) null), PosterShape), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null), PosterShape), (Function1) null, (Function1) null, (Alignment) null, crop, 0.0f, (ColorFilter) null, 0, false, $composer2, 1572912, 0, 1976);
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return PosterFan$lambda$2(r1, r2, r3, r4, v4, v5);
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
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1946341366, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.genres.PosterFan (GenreHero.kt:215)");
            }
            CompositionLocal this_$iv2 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
            context = (PlatformContext) $composer2.consume(this_$iv2);
            count = list.size();
            invalid$iv = $composer2.changed(count);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv) {
                if (count <= 1) {
                    arrayListTake = CollectionsKt.listOf(Float.valueOf(0.0f));
                } else if (count >= POSTER_ROTATIONS.size()) {
                    arrayListTake = CollectionsKt.take(POSTER_ROTATIONS, count);
                } else {
                    fFloatValue = (((Number) CollectionsKt.last(POSTER_ROTATIONS)).floatValue() - ((Number) CollectionsKt.first(POSTER_ROTATIONS)).floatValue()) / (count - 1);
                    arrayList = new ArrayList(count);
                    while (i4 < count) {
                        arrayList.add(Float.valueOf(((Number) CollectionsKt.first(POSTER_ROTATIONS)).floatValue() + (fFloatValue * i4)));
                    }
                    arrayListTake = arrayList;
                }
                Object it$iv8 = arrayListTake;
                $composer2.updateRememberedValue(it$iv8);
                obj = it$iv8;
            } else {
                if (count <= 1) {
                    arrayListTake = CollectionsKt.listOf(Float.valueOf(0.0f));
                } else if (count >= POSTER_ROTATIONS.size()) {
                    arrayListTake = CollectionsKt.take(POSTER_ROTATIONS, count);
                } else {
                    fFloatValue = (((Number) CollectionsKt.last(POSTER_ROTATIONS)).floatValue() - ((Number) CollectionsKt.first(POSTER_ROTATIONS)).floatValue()) / (count - 1);
                    arrayList = new ArrayList(count);
                    while (i4 < count) {
                        arrayList.add(Float.valueOf(((Number) CollectionsKt.first(POSTER_ROTATIONS)).floatValue() + (fFloatValue * i4)));
                    }
                    arrayListTake = arrayList;
                }
                Object it$iv9 = arrayListTake;
                $composer2.updateRememberedValue(it$iv9);
                obj = it$iv9;
            }
            rotations = (List) obj;
            float arg0$iv6 = POSTER_STEP;
            int other$iv5 = count - 1;
            float arg0$iv7 = Dp.constructor-impl((arg0$iv6 * other$iv5) + 0.0f);
            float other$iv6 = POSTER_WIDTH;
            float arg0$iv8 = Dp.constructor-impl(arg0$iv7 + other$iv6 + 0.0f);
            float other$iv7 = Dp.constructor-impl(24.0f);
            float f2 = Dp.constructor-impl(arg0$iv8 + other$iv7 + 0.0f);
            float arg0$iv9 = POSTER_HEIGHT;
            float other$iv8 = Dp.constructor-impl(40.0f);
            Modifier modifier$iv2 = SizeKt.size-VpY3zN4(modifier, f2, Dp.constructor-impl(arg0$iv9 + other$iv8 + 0.0f));
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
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
            $this$PosterFan_u24lambda_u241 = BoxScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(-155531089);
            List<String> $this$forEachIndexed$iv2 = list;
            index$iv = 0;
            while (r0.hasNext()) {
                index = index$iv;
                index$iv++;
                if (index < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                path = (String) item$iv;
                invalid$iv2 = $composer2.changed(path);
                Object it$iv10 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv5 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv5);
                    obj2 = value$iv5;
                } else {
                    Object value$iv6 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv6);
                    obj2 = value$iv6;
                }
                entrance = (Animatable) obj2;
                str = path;
                invalid$iv3 = $composer2.changed(index) | $composer2.changedInstance(entrance);
                Object it$iv11 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv7 = (Function2) new GenreHeroKt$PosterFan$1$1$1$1(index, entrance, null);
                    str = str;
                    $composer2.updateRememberedValue(value$iv7);
                    obj3 = value$iv7;
                } else {
                    Object value$iv8 = (Function2) new GenreHeroKt$PosterFan$1$1$1$1(index, entrance, null);
                    str = str;
                    $composer2.updateRememberedValue(value$iv8);
                    obj3 = value$iv8;
                }
                EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 0);
                invalid$iv4 = $composer2.changed(path);
                Object it$iv12 = $composer2.rememberedValue();
                if (invalid$iv4) {
                    Object value$iv9 = ImageRequests_nonAndroidKt.crossfade(new ImageRequest.Builder(context).data("https://image.tmdb.org/t/p/w342" + path), 250).build();
                    $composer2.updateRememberedValue(value$iv9);
                    obj4 = value$iv9;
                } else {
                    Object value$iv10 = ImageRequests_nonAndroidKt.crossfade(new ImageRequest.Builder(context).data("https://image.tmdb.org/t/p/w342" + path), 250).build();
                    $composer2.updateRememberedValue(value$iv10);
                    obj4 = value$iv10;
                }
                ImageRequest request2 = (ImageRequest) obj4;
                ContentScale crop2 = ContentScale.Companion.getCrop();
                Modifier modifierAlign2 = $this$PosterFan_u24lambda_u241.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                float arg0$iv10 = POSTER_STEP;
                modifier2 = SizeKt.size-VpY3zN4(OffsetKt.offset-VpY3zN4$default(modifierAlign2, Dp.constructor-impl((arg0$iv10 * index) + 0.0f), 0.0f, 2, (Object) null), POSTER_WIDTH, POSTER_HEIGHT);
                invalid$iv5 = $composer2.changedInstance(entrance) | $composer2.changedInstance(rotations) | $composer2.changed(index);
                Object it$iv13 = $composer2.rememberedValue();
                if (invalid$iv5) {
                    Object value$iv11 = (v3) -> {
                        return PosterFan$lambda$1$0$3$0(r0, r1, r2, v3);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv11);
                    obj5 = value$iv11;
                } else {
                    Object value$iv12 = (v3) -> {
                        return PosterFan$lambda$1$0$3$0(r0, r1, r2, v3);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv12);
                    obj5 = value$iv12;
                }
                SingletonAsyncImageKt.AsyncImage-10Xjiaw(request2, (String) null, BorderKt.border-xT4_qwU(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj5), Dp.constructor-impl(18.0f), PosterShape, false, Color.Companion.getBlack-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 4, (Object) null), PosterShape), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null), PosterShape), (Function1) null, (Function1) null, (Alignment) null, crop2, 0.0f, (ColorFilter) null, 0, false, $composer2, 1572912, 0, 1976);
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier4 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return PosterFan$lambda$2(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final Unit PosterFan$lambda$1$0$3$0(Animatable $entrance, List $rotations, int $index, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number) $entrance.getValue()).floatValue());
        $this$graphicsLayer.setTranslationY((1.0f - ((Number) $entrance.getValue()).floatValue()) * 36.0f);
        $this$graphicsLayer.setRotationZ(((Number) $rotations.get($index)).floatValue());
        return Unit.INSTANCE;
    }

    private static List<Float> rotationsFor(int count) {
        if (count <= 1) {
            return CollectionsKt.listOf(Float.valueOf(0.0f));
        }
        if (count >= POSTER_ROTATIONS.size()) {
            return CollectionsKt.take(POSTER_ROTATIONS, count);
        }
        float step = (((Number) CollectionsKt.last(POSTER_ROTATIONS)).floatValue() - ((Number) CollectionsKt.first(POSTER_ROTATIONS)).floatValue()) / (count - 1);
        ArrayList arrayList = new ArrayList(count);
        for (int i = 0; i < count; i++) {
            int it = i;
            arrayList.add(Float.valueOf(((Number) CollectionsKt.first(POSTER_ROTATIONS)).floatValue() + (step * it)));
        }
        return arrayList;
    }
}
