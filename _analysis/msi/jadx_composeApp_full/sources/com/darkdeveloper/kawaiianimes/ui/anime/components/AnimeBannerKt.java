package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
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
import coil3.PlatformContext;
import coil3.compose.LocalPlatformContext_nonAndroidKt;
import coil3.compose.SingletonAsyncImageKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequestsKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.utils.AnimeFunctionsKt;
import com.darkdeveloper.kawaiianimes.utils.GenreUtilsKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AnimeBanner.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/components/AnimeBannerKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001as\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012¢\u0006\u0002\u0010\u000e¨\u0006\u0013"}, d2 = {"AnimeBanner", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "languages", "", "", "onBack", "Lkotlin/Function0;", "onPlayClick", "onGenreClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nAnimeBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeBanner.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/AnimeBannerKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,255:1\n70#2:256\n67#2,9:257\n77#2:419\n81#3,6:266\n88#3,6:281\n81#3,6:302\n88#3,6:317\n81#3,6:336\n88#3,6:351\n96#3:360\n81#3,6:384\n88#3,6:399\n96#3:410\n96#3:414\n96#3:418\n402#4,9:272\n411#4:287\n402#4,9:308\n411#4:323\n402#4,9:342\n411#4,3:357\n402#4,9:390\n411#4:405\n412#4,2:408\n412#4,2:412\n412#4,2:416\n75#5:288\n1#6:289\n142#7:290\n142#7:291\n142#7:324\n142#7:362\n142#7:363\n142#7:364\n142#7:371\n142#7:372\n142#7:433\n87#8:292\n84#8,9:293\n94#8:415\n99#9:325\n95#9,10:326\n106#9:361\n99#9:373\n95#9,10:374\n106#9:411\n1047#10,6:365\n2199#11,2:406\n169#12,13:420\n*S KotlinDebug\n*F\n+ 1 AnimeBanner.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/AnimeBannerKt\n*L\n78#1:256\n78#1:257,9\n78#1:419\n78#1:266,6\n78#1:281,6\n158#1:302,6\n158#1:317,6\n164#1:336,6\n164#1:351,6\n164#1:360\n222#1:384,6\n222#1:399,6\n222#1:410\n158#1:414\n78#1:418\n78#1:272,9\n78#1:287\n158#1:308,9\n158#1:323\n164#1:342,9\n164#1:357,3\n222#1:390,9\n222#1:405\n222#1:408,2\n158#1:412,2\n78#1:416,2\n85#1:288\n116#1:290\n161#1:291\n166#1:324\n192#1:362\n197#1:363\n198#1:364\n221#1:371\n223#1:372\n246#1:433\n158#1:292\n158#1:293,9\n158#1:415\n164#1:325\n164#1:326,10\n164#1:361\n222#1:373\n222#1:374,10\n222#1:411\n199#1:365,6\n231#1:406,2\n200#1:420,13\n*E\n"})
public final class AnimeBannerKt {
    /* JADX WARN: Code duplicated, block: B:100:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:103:0x066f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0676  */
    /* JADX WARN: Code duplicated, block: B:107:0x067e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0691  */
    /* JADX WARN: Code duplicated, block: B:111:0x0776  */
    /* JADX WARN: Code duplicated, block: B:112:0x077a  */
    /* JADX WARN: Code duplicated, block: B:114:0x077e  */
    /* JADX WARN: Code duplicated, block: B:116:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:120:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:124:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:125:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:128:0x080c  */
    /* JADX WARN: Code duplicated, block: B:131:0x081c  */
    /* JADX WARN: Code duplicated, block: B:134:0x086b  */
    /* JADX WARN: Code duplicated, block: B:137:0x0887  */
    /* JADX WARN: Code duplicated, block: B:138:0x088b  */
    /* JADX WARN: Code duplicated, block: B:140:0x088f  */
    /* JADX WARN: Code duplicated, block: B:142:0x091e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0932  */
    /* JADX WARN: Code duplicated, block: B:146:0x093e  */
    /* JADX WARN: Code duplicated, block: B:150:0x09f0  */
    /* JADX WARN: Code duplicated, block: B:152:0x0a20  */
    /* JADX WARN: Code duplicated, block: B:155:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0a47  */
    /* JADX WARN: Code duplicated, block: B:162:0x0a4c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0a51  */
    /* JADX WARN: Code duplicated, block: B:164:0x0a56  */
    /* JADX WARN: Code duplicated, block: B:167:0x0aae  */
    /* JADX WARN: Code duplicated, block: B:171:0x0ad5  */
    /* JADX WARN: Code duplicated, block: B:174:0x0ae7  */
    /* JADX WARN: Code duplicated, block: B:177:0x0aff A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:183:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0108  */
    /* JADX WARN: Code duplicated, block: B:49:0x010f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0117  */
    /* JADX WARN: Code duplicated, block: B:53:0x0125  */
    /* JADX WARN: Code duplicated, block: B:54:0x012a  */
    /* JADX WARN: Code duplicated, block: B:58:0x013b  */
    /* JADX WARN: Code duplicated, block: B:59:0x013f  */
    /* JADX WARN: Code duplicated, block: B:62:0x014c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0154  */
    /* JADX WARN: Code duplicated, block: B:67:0x015f  */
    /* JADX WARN: Code duplicated, block: B:70:0x016d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0215  */
    /* JADX WARN: Code duplicated, block: B:76:0x0229  */
    /* JADX WARN: Code duplicated, block: B:77:0x0235  */
    /* JADX WARN: Code duplicated, block: B:80:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:83:0x02d4 A[PHI: r0
  0x02d4: PHI (r0v85 coil3.request.ImageRequest$Builder) = (r0v84 coil3.request.ImageRequest$Builder), (r0v330 coil3.request.ImageRequest$Builder) binds: [B:79:0x02be, B:81:0x02d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:86:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:89:0x049e  */
    /* JADX WARN: Code duplicated, block: B:92:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:93:0x04be  */
    /* JADX WARN: Code duplicated, block: B:96:0x0591  */
    /* JADX WARN: Code duplicated, block: B:99:0x05a5  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1223313456, startOffset = 2633, endOffset = 10447)
    @Composable
    private static void AnimeBanner(Anime anime, List<String> list, Function0<Unit> function0, Function0<Unit> function1, Function1<? super String, Unit> function2, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long genreTextSize;
        long idiomasLabelSize;
        Function0 factory$iv$iv$iv;
        ImageRequest.Builder builder;
        String it;
        String it2;
        String str;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        String aired;
        String strTake;
        String year;
        boolean z2;
        boolean z3;
        Function0 factory$iv$iv$iv4;
        String lang;
        Modifier modifier2;
        LazyListState lazyListState;
        PaddingValues paddingValues;
        boolean z4;
        Arrangement.Horizontal horizontal;
        Alignment.Vertical vertical;
        FlingBehavior flingBehavior;
        boolean z5;
        OverscrollEffect overscrollEffect;
        LazyLayoutCacheWindow lazyLayoutCacheWindow;
        boolean z6;
        boolean z7;
        boolean invalid$iv;
        Object obj;
        Intrinsics.checkNotNullParameter(anime, "anime");
        Intrinsics.checkNotNullParameter(list, "languages");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onPlayClick");
        Composer $composer2 = $composer.startRestartGroup(-1223313456);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(anime) : $composer2.changedInstance(anime) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changedInstance(function2) ? 16384 : 8192;
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(modifier)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 16) != 0) {
                        function2 = null;
                    }
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1223313456, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBanner (AnimeBanner.kt:69)");
                    }
                    float bannerHeight = Dimens.INSTANCE.m1845bannerHeightchRvn1I($composer2, 6);
                    long titleSize = Dimens.INSTANCE.m1861cardTitleSize5XXgJZs($composer2, 6);
                    long typeSize = Dimens.INSTANCE.m1855sectionTitleSize5XXgJZs($composer2, 6);
                    genreTextSize = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs($composer2, 6);
                    idiomasLabelSize = Dimens.INSTANCE.m1860overviewTextSize5XXgJZs($composer2, 6);
                    Modifier modifier$iv = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), bannerHeight);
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
                    BoxScope $this$AnimeBanner_u24lambda_u240 = BoxScopeInstance.INSTANCE;
                    CompositionLocal this_$iv = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                    PlatformContext context = (PlatformContext) $composer2.consume(this_$iv);
                    builder = new ImageRequest.Builder(context);
                    it = anime.getBanner();
                    if (it != null) {
                        builder = builder;
                        str = "https://image.tmdb.org/t/p/w780" + it;
                        if (str == null) {
                            it2 = anime.getPoster();
                            if (it2 != null) {
                                builder = builder;
                                str = "https://image.tmdb.org/t/p/w780" + it2;
                            } else {
                                str = null;
                            }
                        }
                    } else {
                        it2 = anime.getPoster();
                        if (it2 != null) {
                            builder = builder;
                            str = "https://image.tmdb.org/t/p/w780" + it2;
                        } else {
                            str = null;
                        }
                    }
                    SingletonAsyncImageKt.AsyncImage-10Xjiaw(ImageRequestsKt.crossfade(builder.data(str), false).build(), anime.getName(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, 1573248, 0, 1976);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.Companion.getBlack-0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), ColorKt.Color(1426063360), (Shape) null, 2, (Object) null), $composer2, 6);
                    Modifier modifierAlign = $this$AnimeBanner_u24lambda_u240.align(PaddingKt.padding-3ABfNKs(WindowInsetsPadding_skikoKt.statusBarsPadding(Modifier.Companion), Dp.constructor-impl(8.0f)), Alignment.Companion.getTopStart());
                    ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt = ComposableSingletons$AnimeBannerKt.INSTANCE;
                    IconButtonKt.IconButton(function0, modifierAlign, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$AnimeBannerKt.f2lambda$1475402636, $composer2, 1572864 | (14 & ($dirty >> 6)), 60);
                    Modifier modifierAlign2 = $this$AnimeBanner_u24lambda_u240.align(Modifier.Companion, Alignment.Companion.getCenter());
                    Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
                    long j = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.62f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    long j2 = Color.Companion.getWhite-0d7_KjU();
                    ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt2 = ComposableSingletons$AnimeBannerKt.INSTANCE;
                    SurfaceKt.Surface-o_FOJdg(function1, modifierAlign2, false, shapeRoundedCornerShape, j, j2, 0.0f, 0.0f, (BorderStroke) null, (MutableInteractionSource) null, ComposableSingletons$AnimeBannerKt.lambda$2003153249, $composer2, 221184 | (14 & ($dirty >> 9)), 6, 964);
                    Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4($this$AnimeBanner_u24lambda_u240.align(Modifier.Companion, Alignment.Companion.getBottomStart()), Dimens.INSTANCE.m1851contentPaddingchRvn1I($composer2, 6), Dp.constructor-impl(12.0f));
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
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Modifier modifier$iv3 = Modifier.Companion;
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
                    TextKt.Text-Nvy7gAk(AnimeFunctionsKt.getTypeAnime(anime.getType()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineMedium(), 0L, typeSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 0, 131066);
                    aired = anime.getAired();
                    if (aired != null) {
                        strTake = StringsKt.take(aired, 4);
                    } else {
                        strTake = null;
                    }
                    year = strTake;
                    if (strTake == null) {
                        $composer2.startReplaceGroup(2032410251);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(2032410252);
                        TextKt.Text-Nvy7gAk(year, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), $composer2, 384, 0, 131066);
                        Unit unit = Unit.INSTANCE;
                        $composer2.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    $composer2.endNode();
                    TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleLarge(), 0L, titleSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 384, 28032, 102394);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer2, 6);
                    if (anime.getGenres().isEmpty()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        $composer2.startReplaceGroup(-1833188483);
                        Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                        modifier2 = PaddingKt.padding-qDBjuR0$default(FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null), 0.0f, Dp.constructor-impl(10.0f), 0.0f, 0.0f, 13, (Object) null);
                        lazyListState = null;
                        paddingValues = null;
                        z4 = false;
                        horizontal = horizontal2;
                        vertical = null;
                        flingBehavior = null;
                        z5 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(anime))) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        boolean zChanged = z6 | $composer2.changed(genreTextSize);
                        if (($dirty & 57344) == 16384) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        invalid$iv = zChanged | z7;
                        Object it$iv = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Function1<? super String, Unit> function3 = function2;
                            Object value$iv = (v3) -> {
                                return AnimeBanner$lambda$0$2$1$0(r0, r1, r2, v3);
                            };
                            modifier2 = modifier2;
                            lazyListState = null;
                            paddingValues = null;
                            z4 = false;
                            horizontal = horizontal;
                            vertical = null;
                            flingBehavior = null;
                            z5 = false;
                            overscrollEffect = null;
                            lazyLayoutCacheWindow = null;
                            $composer2.updateRememberedValue(value$iv);
                            obj = value$iv;
                        } else {
                            obj = it$iv;
                        }
                        LazyDslKt.LazyRow(modifier2, lazyListState, paddingValues, z4, horizontal, vertical, flingBehavior, z5, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 24582, 0, 1006);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1831951242);
                        $composer2.endReplaceGroup();
                    }
                    if (list.isEmpty()) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        $composer2.startReplaceGroup(-1830488042);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1831782509);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer2, 6);
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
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
                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk("Idiomas:", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, idiomasLabelSize, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 390, 0, 262122);
                        $composer2.startReplaceGroup(-1531433913);
                        for (String str2 : list) {
                            lang = str2;
                            switch (str2.hashCode()) {
                                case 48:
                                    if (!str2.equals("0")) {
                                        lang = "Subtitulado";
                                    }
                                    break;
                                case 49:
                                    if (!str2.equals("1")) {
                                        lang = "Latino";
                                    }
                                    break;
                                case 50:
                                    if (!str2.equals("2")) {
                                        lang = "Castellano";
                                    }
                                    break;
                                default:
                                    break;
                            }
                            String langName = lang;
                            SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape(15), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1850235095, true, (v2, v3) -> {
                                return AnimeBanner$lambda$0$2$2$0$0(r9, r10, v2, v3);
                            }, $composer2, 54), $composer2, User32.WS_CAPTION, 121);
                        }
                        $composer2.endReplaceGroup();
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function1<? super String, Unit> function4 = function2;
                    Modifier modifier3 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return AnimeBanner$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i4 = $dirty;
            i5 = 196608;
            $dirty = i4 | i5;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    function2 = null;
                }
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1223313456, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBanner (AnimeBanner.kt:69)");
                }
                float bannerHeight2 = Dimens.INSTANCE.m1845bannerHeightchRvn1I($composer2, 6);
                long titleSize2 = Dimens.INSTANCE.m1861cardTitleSize5XXgJZs($composer2, 6);
                long typeSize2 = Dimens.INSTANCE.m1855sectionTitleSize5XXgJZs($composer2, 6);
                genreTextSize = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs($composer2, 6);
                idiomasLabelSize = Dimens.INSTANCE.m1860overviewTextSize5XXgJZs($composer2, 6);
                Modifier modifier$iv5 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), bannerHeight2);
                MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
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
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$AnimeBanner_u24lambda_u241 = BoxScopeInstance.INSTANCE;
                CompositionLocal this_$iv2 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                PlatformContext context2 = (PlatformContext) $composer2.consume(this_$iv2);
                builder = new ImageRequest.Builder(context2);
                it = anime.getBanner();
                if (it != null) {
                    builder = builder;
                    str = "https://image.tmdb.org/t/p/w780" + it;
                    if (str == null) {
                        it2 = anime.getPoster();
                        if (it2 != null) {
                            builder = builder;
                            str = "https://image.tmdb.org/t/p/w780" + it2;
                        } else {
                            str = null;
                        }
                    }
                } else {
                    it2 = anime.getPoster();
                    if (it2 != null) {
                        builder = builder;
                        str = "https://image.tmdb.org/t/p/w780" + it2;
                    } else {
                        str = null;
                    }
                }
                SingletonAsyncImageKt.AsyncImage-10Xjiaw(ImageRequestsKt.crossfade(builder.data(str), false).build(), anime.getName(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, 1573248, 0, 1976);
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.Companion.getBlack-0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), ColorKt.Color(1426063360), (Shape) null, 2, (Object) null), $composer2, 6);
                Modifier modifierAlign3 = $this$AnimeBanner_u24lambda_u241.align(PaddingKt.padding-3ABfNKs(WindowInsetsPadding_skikoKt.statusBarsPadding(Modifier.Companion), Dp.constructor-impl(8.0f)), Alignment.Companion.getTopStart());
                ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt3 = ComposableSingletons$AnimeBannerKt.INSTANCE;
                IconButtonKt.IconButton(function0, modifierAlign3, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$AnimeBannerKt.f2lambda$1475402636, $composer2, 1572864 | (14 & ($dirty >> 6)), 60);
                Modifier modifierAlign4 = $this$AnimeBanner_u24lambda_u241.align(Modifier.Companion, Alignment.Companion.getCenter());
                Shape shapeRoundedCornerShape2 = RoundedCornerShapeKt.RoundedCornerShape(50);
                long j3 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.62f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                long j4 = Color.Companion.getWhite-0d7_KjU();
                ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt4 = ComposableSingletons$AnimeBannerKt.INSTANCE;
                SurfaceKt.Surface-o_FOJdg(function1, modifierAlign4, false, shapeRoundedCornerShape2, j3, j4, 0.0f, 0.0f, (BorderStroke) null, (MutableInteractionSource) null, ComposableSingletons$AnimeBannerKt.lambda$2003153249, $composer2, 221184 | (14 & ($dirty >> 9)), 6, 964);
                Modifier modifier$iv6 = PaddingKt.padding-VpY3zN4($this$AnimeBanner_u24lambda_u241.align(Modifier.Companion, Alignment.Companion.getBottomStart()), Dimens.INSTANCE.m1851contentPaddingchRvn1I($composer2, 6), Dp.constructor-impl(12.0f));
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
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
                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Modifier modifier$iv7 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 54);
                int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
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
                Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(AnimeFunctionsKt.getTypeAnime(anime.getType()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineMedium(), 0L, typeSize2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 0, 131066);
                aired = anime.getAired();
                if (aired != null) {
                    strTake = StringsKt.take(aired, 4);
                } else {
                    strTake = null;
                }
                year = strTake;
                if (strTake == null) {
                    $composer2.startReplaceGroup(2032410251);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2032410252);
                    TextKt.Text-Nvy7gAk(year, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), $composer2, 384, 0, 131066);
                    Unit unit3 = Unit.INSTANCE;
                    $composer2.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                }
                $composer2.endNode();
                TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleLarge(), 0L, titleSize2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 384, 28032, 102394);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer2, 6);
                if (anime.getGenres().isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $composer2.startReplaceGroup(-1833188483);
                    Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                    modifier2 = PaddingKt.padding-qDBjuR0$default(FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null), 0.0f, Dp.constructor-impl(10.0f), 0.0f, 0.0f, 13, (Object) null);
                    lazyListState = null;
                    paddingValues = null;
                    z4 = false;
                    horizontal = horizontal3;
                    vertical = null;
                    flingBehavior = null;
                    z5 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    if (($dirty & 14) != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    boolean zChanged2 = z6 | $composer2.changed(genreTextSize);
                    if (($dirty & 57344) == 16384) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    invalid$iv = zChanged2 | z7;
                    Object it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Function1<? super String, Unit> function5 = function2;
                        Object value$iv2 = (v3) -> {
                            return AnimeBanner$lambda$0$2$1$0(r0, r1, r2, v3);
                        };
                        modifier2 = modifier2;
                        lazyListState = null;
                        paddingValues = null;
                        z4 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z5 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer2.updateRememberedValue(value$iv2);
                        obj = value$iv2;
                    } else {
                        Function1<? super String, Unit> function6 = function2;
                        Object value$iv3 = (v3) -> {
                            return AnimeBanner$lambda$0$2$1$0(r0, r1, r2, v3);
                        };
                        modifier2 = modifier2;
                        lazyListState = null;
                        paddingValues = null;
                        z4 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z5 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer2.updateRememberedValue(value$iv3);
                        obj = value$iv3;
                    }
                    LazyDslKt.LazyRow(modifier2, lazyListState, paddingValues, z4, horizontal, vertical, flingBehavior, z5, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 24582, 0, 1006);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1831951242);
                    $composer2.endReplaceGroup();
                }
                if (list.isEmpty()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    $composer2.startReplaceGroup(-1830488042);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1831782509);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer2, 6);
                    Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                    Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv8 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 54);
                    int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope4 = RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Idiomas:", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, idiomasLabelSize, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 390, 0, 262122);
                    $composer2.startReplaceGroup(-1531433913);
                    while (r0.hasNext()) {
                        lang = str2;
                        switch (str2.hashCode()) {
                            case 48:
                                if (!str2.equals("0")) {
                                    lang = "Subtitulado";
                                }
                                break;
                            case 49:
                                if (!str2.equals("1")) {
                                    lang = "Latino";
                                }
                                break;
                            case 50:
                                if (!str2.equals("2")) {
                                    lang = "Castellano";
                                }
                                break;
                            default:
                                break;
                        }
                        String langName2 = lang;
                        SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape(15), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1850235095, true, (v2, v3) -> {
                            return AnimeBanner$lambda$0$2$2$0$0(r9, r10, v2, v3);
                        }, $composer2, 54), $composer2, User32.WS_CAPTION, 121);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function1<? super String, Unit> function7 = function2;
                Modifier modifier4 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return AnimeBanner$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i4 = $dirty;
                if ($composer2.changed(modifier)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    function2 = null;
                }
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1223313456, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBanner (AnimeBanner.kt:69)");
                }
                float bannerHeight3 = Dimens.INSTANCE.m1845bannerHeightchRvn1I($composer2, 6);
                long titleSize3 = Dimens.INSTANCE.m1861cardTitleSize5XXgJZs($composer2, 6);
                long typeSize3 = Dimens.INSTANCE.m1855sectionTitleSize5XXgJZs($composer2, 6);
                genreTextSize = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs($composer2, 6);
                idiomasLabelSize = Dimens.INSTANCE.m1860overviewTextSize5XXgJZs($composer2, 6);
                Modifier modifier$iv9 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), bannerHeight3);
                MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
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
                Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$AnimeBanner_u24lambda_u242 = BoxScopeInstance.INSTANCE;
                CompositionLocal this_$iv3 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                PlatformContext context3 = (PlatformContext) $composer2.consume(this_$iv3);
                builder = new ImageRequest.Builder(context3);
                it = anime.getBanner();
                if (it != null) {
                    builder = builder;
                    str = "https://image.tmdb.org/t/p/w780" + it;
                    if (str == null) {
                        it2 = anime.getPoster();
                        if (it2 != null) {
                            builder = builder;
                            str = "https://image.tmdb.org/t/p/w780" + it2;
                        } else {
                            str = null;
                        }
                    }
                } else {
                    it2 = anime.getPoster();
                    if (it2 != null) {
                        builder = builder;
                        str = "https://image.tmdb.org/t/p/w780" + it2;
                    } else {
                        str = null;
                    }
                }
                SingletonAsyncImageKt.AsyncImage-10Xjiaw(ImageRequestsKt.crossfade(builder.data(str), false).build(), anime.getName(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, 1573248, 0, 1976);
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.Companion.getBlack-0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), ColorKt.Color(1426063360), (Shape) null, 2, (Object) null), $composer2, 6);
                Modifier modifierAlign5 = $this$AnimeBanner_u24lambda_u242.align(PaddingKt.padding-3ABfNKs(WindowInsetsPadding_skikoKt.statusBarsPadding(Modifier.Companion), Dp.constructor-impl(8.0f)), Alignment.Companion.getTopStart());
                ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt5 = ComposableSingletons$AnimeBannerKt.INSTANCE;
                IconButtonKt.IconButton(function0, modifierAlign5, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$AnimeBannerKt.f2lambda$1475402636, $composer2, 1572864 | (14 & ($dirty >> 6)), 60);
                Modifier modifierAlign6 = $this$AnimeBanner_u24lambda_u242.align(Modifier.Companion, Alignment.Companion.getCenter());
                Shape shapeRoundedCornerShape3 = RoundedCornerShapeKt.RoundedCornerShape(50);
                long j5 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.62f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                long j6 = Color.Companion.getWhite-0d7_KjU();
                ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt6 = ComposableSingletons$AnimeBannerKt.INSTANCE;
                SurfaceKt.Surface-o_FOJdg(function1, modifierAlign6, false, shapeRoundedCornerShape3, j5, j6, 0.0f, 0.0f, (BorderStroke) null, (MutableInteractionSource) null, ComposableSingletons$AnimeBannerKt.lambda$2003153249, $composer2, 221184 | (14 & ($dirty >> 9)), 6, 964);
                Modifier modifier$iv10 = PaddingKt.padding-VpY3zN4($this$AnimeBanner_u24lambda_u242.align(Modifier.Companion, Alignment.Companion.getBottomStart()), Dimens.INSTANCE.m1851contentPaddingchRvn1I($composer2, 6), Dp.constructor-impl(12.0f));
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 0);
                int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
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
                Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Modifier modifier$iv11 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer2, 54);
                int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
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
                Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope5 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(AnimeFunctionsKt.getTypeAnime(anime.getType()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineMedium(), 0L, typeSize3, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 0, 131066);
                aired = anime.getAired();
                if (aired != null) {
                    strTake = StringsKt.take(aired, 4);
                } else {
                    strTake = null;
                }
                year = strTake;
                if (strTake == null) {
                    $composer2.startReplaceGroup(2032410251);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2032410252);
                    TextKt.Text-Nvy7gAk(year, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), $composer2, 384, 0, 131066);
                    Unit unit5 = Unit.INSTANCE;
                    $composer2.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                }
                $composer2.endNode();
                TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleLarge(), 0L, titleSize3, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 384, 28032, 102394);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer2, 6);
                if (anime.getGenres().isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $composer2.startReplaceGroup(-1833188483);
                    Arrangement.Horizontal horizontal4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                    modifier2 = PaddingKt.padding-qDBjuR0$default(FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null), 0.0f, Dp.constructor-impl(10.0f), 0.0f, 0.0f, 13, (Object) null);
                    lazyListState = null;
                    paddingValues = null;
                    z4 = false;
                    horizontal = horizontal4;
                    vertical = null;
                    flingBehavior = null;
                    z5 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    if (($dirty & 14) != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    boolean zChanged3 = z6 | $composer2.changed(genreTextSize);
                    if (($dirty & 57344) == 16384) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    invalid$iv = zChanged3 | z7;
                    Object it$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Function1<? super String, Unit> function8 = function2;
                        Object value$iv4 = (v3) -> {
                            return AnimeBanner$lambda$0$2$1$0(r0, r1, r2, v3);
                        };
                        modifier2 = modifier2;
                        lazyListState = null;
                        paddingValues = null;
                        z4 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z5 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer2.updateRememberedValue(value$iv4);
                        obj = value$iv4;
                    } else {
                        Function1<? super String, Unit> function9 = function2;
                        Object value$iv5 = (v3) -> {
                            return AnimeBanner$lambda$0$2$1$0(r0, r1, r2, v3);
                        };
                        modifier2 = modifier2;
                        lazyListState = null;
                        paddingValues = null;
                        z4 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z5 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer2.updateRememberedValue(value$iv5);
                        obj = value$iv5;
                    }
                    LazyDslKt.LazyRow(modifier2, lazyListState, paddingValues, z4, horizontal, vertical, flingBehavior, z5, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 24582, 0, 1006);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1831951242);
                    $composer2.endReplaceGroup();
                }
                if (list.isEmpty()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    $composer2.startReplaceGroup(-1830488042);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1831782509);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer2, 6);
                    Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                    Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv12 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer2, 54);
                    int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope6 = RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Idiomas:", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, idiomasLabelSize, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 390, 0, 262122);
                    $composer2.startReplaceGroup(-1531433913);
                    while (r0.hasNext()) {
                        lang = str2;
                        switch (str2.hashCode()) {
                            case 48:
                                if (!str2.equals("0")) {
                                    lang = "Subtitulado";
                                }
                                break;
                            case 49:
                                if (!str2.equals("1")) {
                                    lang = "Latino";
                                }
                                break;
                            case 50:
                                if (!str2.equals("2")) {
                                    lang = "Castellano";
                                }
                                break;
                            default:
                                break;
                        }
                        String langName3 = lang;
                        SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape(15), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1850235095, true, (v2, v3) -> {
                            return AnimeBanner$lambda$0$2$2$0$0(r9, r10, v2, v3);
                        }, $composer2, 54), $composer2, User32.WS_CAPTION, 121);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function1<? super String, Unit> function10 = function2;
                Modifier modifier5 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return AnimeBanner$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i4 = $dirty;
        i5 = 196608;
        $dirty = i4 | i5;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 16) != 0) {
                function2 = null;
            }
            if ((i & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1223313456, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBanner (AnimeBanner.kt:69)");
            }
            float bannerHeight4 = Dimens.INSTANCE.m1845bannerHeightchRvn1I($composer2, 6);
            long titleSize4 = Dimens.INSTANCE.m1861cardTitleSize5XXgJZs($composer2, 6);
            long typeSize4 = Dimens.INSTANCE.m1855sectionTitleSize5XXgJZs($composer2, 6);
            genreTextSize = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs($composer2, 6);
            idiomasLabelSize = Dimens.INSTANCE.m1860overviewTextSize5XXgJZs($composer2, 6);
            Modifier modifier$iv13 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), bannerHeight4);
            MeasurePolicy measurePolicy$iv13 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer2, modifier$iv13);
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
            Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, Integer.valueOf(compositeKeyHash$iv$iv13), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv13, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
            BoxScope $this$AnimeBanner_u24lambda_u243 = BoxScopeInstance.INSTANCE;
            CompositionLocal this_$iv4 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
            PlatformContext context4 = (PlatformContext) $composer2.consume(this_$iv4);
            builder = new ImageRequest.Builder(context4);
            it = anime.getBanner();
            if (it != null) {
                builder = builder;
                str = "https://image.tmdb.org/t/p/w780" + it;
                if (str == null) {
                    it2 = anime.getPoster();
                    if (it2 != null) {
                        builder = builder;
                        str = "https://image.tmdb.org/t/p/w780" + it2;
                    } else {
                        str = null;
                    }
                }
            } else {
                it2 = anime.getPoster();
                if (it2 != null) {
                    builder = builder;
                    str = "https://image.tmdb.org/t/p/w780" + it2;
                } else {
                    str = null;
                }
            }
            SingletonAsyncImageKt.AsyncImage-10Xjiaw(ImageRequestsKt.crossfade(builder.data(str), false).build(), anime.getName(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, 1573248, 0, 1976);
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.Companion.getBlack-0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), ColorKt.Color(1426063360), (Shape) null, 2, (Object) null), $composer2, 6);
            Modifier modifierAlign7 = $this$AnimeBanner_u24lambda_u243.align(PaddingKt.padding-3ABfNKs(WindowInsetsPadding_skikoKt.statusBarsPadding(Modifier.Companion), Dp.constructor-impl(8.0f)), Alignment.Companion.getTopStart());
            ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt7 = ComposableSingletons$AnimeBannerKt.INSTANCE;
            IconButtonKt.IconButton(function0, modifierAlign7, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$AnimeBannerKt.f2lambda$1475402636, $composer2, 1572864 | (14 & ($dirty >> 6)), 60);
            Modifier modifierAlign8 = $this$AnimeBanner_u24lambda_u243.align(Modifier.Companion, Alignment.Companion.getCenter());
            Shape shapeRoundedCornerShape4 = RoundedCornerShapeKt.RoundedCornerShape(50);
            long j7 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.62f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            long j8 = Color.Companion.getWhite-0d7_KjU();
            ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt8 = ComposableSingletons$AnimeBannerKt.INSTANCE;
            SurfaceKt.Surface-o_FOJdg(function1, modifierAlign8, false, shapeRoundedCornerShape4, j7, j8, 0.0f, 0.0f, (BorderStroke) null, (MutableInteractionSource) null, ComposableSingletons$AnimeBannerKt.lambda$2003153249, $composer2, 221184 | (14 & ($dirty >> 9)), 6, 964);
            Modifier modifier$iv14 = PaddingKt.padding-VpY3zN4($this$AnimeBanner_u24lambda_u243.align(Modifier.Companion, Alignment.Companion.getBottomStart()), Dimens.INSTANCE.m1851contentPaddingchRvn1I($composer2, 6), Dp.constructor-impl(12.0f));
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv14 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 0);
            int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv14);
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
            Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, Integer.valueOf(compositeKeyHash$iv$iv14), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv14, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Modifier modifier$iv15 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer2, 54);
            int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv15);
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
            Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, Integer.valueOf(compositeKeyHash$iv$iv15), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv15, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope7 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(AnimeFunctionsKt.getTypeAnime(anime.getType()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineMedium(), 0L, typeSize4, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 0, 131066);
            aired = anime.getAired();
            if (aired != null) {
                strTake = StringsKt.take(aired, 4);
            } else {
                strTake = null;
            }
            year = strTake;
            if (strTake == null) {
                $composer2.startReplaceGroup(2032410251);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2032410252);
                TextKt.Text-Nvy7gAk(year, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), $composer2, 384, 0, 131066);
                Unit unit7 = Unit.INSTANCE;
                $composer2.endReplaceGroup();
                Unit unit8 = Unit.INSTANCE;
            }
            $composer2.endNode();
            TextKt.Text-Nvy7gAk(anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleLarge(), 0L, titleSize4, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 384, 28032, 102394);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer2, 6);
            if (anime.getGenres().isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                $composer2.startReplaceGroup(-1833188483);
                Arrangement.Horizontal horizontal5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                modifier2 = PaddingKt.padding-qDBjuR0$default(FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null), 0.0f, Dp.constructor-impl(10.0f), 0.0f, 0.0f, 13, (Object) null);
                lazyListState = null;
                paddingValues = null;
                z4 = false;
                horizontal = horizontal5;
                vertical = null;
                flingBehavior = null;
                z5 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                if (($dirty & 14) != 4) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                boolean zChanged4 = z6 | $composer2.changed(genreTextSize);
                if (($dirty & 57344) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                invalid$iv = zChanged4 | z7;
                Object it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Function1<? super String, Unit> function11 = function2;
                    Object value$iv6 = (v3) -> {
                        return AnimeBanner$lambda$0$2$1$0(r0, r1, r2, v3);
                    };
                    modifier2 = modifier2;
                    lazyListState = null;
                    paddingValues = null;
                    z4 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z5 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv6);
                    obj = value$iv6;
                } else {
                    Function1<? super String, Unit> function12 = function2;
                    Object value$iv7 = (v3) -> {
                        return AnimeBanner$lambda$0$2$1$0(r0, r1, r2, v3);
                    };
                    modifier2 = modifier2;
                    lazyListState = null;
                    paddingValues = null;
                    z4 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z5 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv7);
                    obj = value$iv7;
                }
                LazyDslKt.LazyRow(modifier2, lazyListState, paddingValues, z4, horizontal, vertical, flingBehavior, z5, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 24582, 0, 1006);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1831951242);
                $composer2.endReplaceGroup();
            }
            if (list.isEmpty()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                $composer2.startReplaceGroup(-1830488042);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1831782509);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer2, 6);
                Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv16 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer2, 54);
                int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer2, modifier$iv16);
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
                Composer $this$Layout_u24lambda_u240$iv$iv16 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, Integer.valueOf(compositeKeyHash$iv$iv16), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv16, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope8 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Idiomas:", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, idiomasLabelSize, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 390, 0, 262122);
                $composer2.startReplaceGroup(-1531433913);
                while (r0.hasNext()) {
                    lang = str2;
                    switch (str2.hashCode()) {
                        case 48:
                            if (!str2.equals("0")) {
                                lang = "Subtitulado";
                            }
                            break;
                        case 49:
                            if (!str2.equals("1")) {
                                lang = "Latino";
                            }
                            break;
                        case 50:
                            if (!str2.equals("2")) {
                                lang = "Castellano";
                            }
                            break;
                        default:
                            break;
                    }
                    String langName4 = lang;
                    SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape(15), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1850235095, true, (v2, v3) -> {
                        return AnimeBanner$lambda$0$2$2$0$0(r9, r10, v2, v3);
                    }, $composer2, 54), $composer2, User32.WS_CAPTION, 121);
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function1<? super String, Unit> function13 = function2;
            Modifier modifier6 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return AnimeBanner$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Unit AnimeBanner$lambda$0$2$1$0(Anime $anime, final long $genreTextSize, final Function1 $onGenreClick, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final List<String> genres = $anime.getGenres();
        final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBannerKt$AnimeBanner$lambda$0$2$1$0$$inlined$items$default$1
            private static Void invoke$177114cc() {
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return null;
            }
        };
        $this$LazyRow.items(genres.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBannerKt$AnimeBanner$lambda$0$2$1$0$$inlined$items$default$3
            private Object invoke(int index) {
                return contentType$iv.invoke(genres.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return contentType$iv.invoke(genres.get(((Number) p1).intValue()));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBannerKt$AnimeBanner$lambda$0$2$1$0$$inlined$items$default$4
            @FunctionKeyMeta(key = 802480018, startOffset = 8961, endOffset = 8999)
            @Composable
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object obj;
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
                String genre = (String) genres.get(it);
                $composer.startReplaceGroup(-926691831);
                String strGenreDisplayName = GenreUtilsKt.genreDisplayName(genre);
                TextStyle textStyle = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelSmall(), 0L, $genreTextSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null);
                long j = Color.Companion.getWhite-0d7_KjU();
                Modifier modifier = Modifier.Companion;
                boolean z = $onGenreClick != null;
                String str = null;
                Role role = null;
                MutableInteractionSource mutableInteractionSource = null;
                boolean invalid$iv = $composer.changed($onGenreClick) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(genre)) || ($changed2 & 48) == 32);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (Function0) new AnimeBannerKt$AnimeBanner$1$3$2$1$1$1$1($onGenreClick, genre);
                    modifier = modifier;
                    z = z;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                TextKt.Text-Nvy7gAk(strGenreDisplayName, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(ClickableKt.clickable-oSLSa3U$default(modifier, z, str, role, mutableInteractionSource, (Function0) obj, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(15)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurface-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(8.0f), Dp.constructor-impl(4.0f)), j, (TextAutoSize) null, $genreTextSize, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, textStyle, $composer, 384, 0, 131048);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                Object obj;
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
                    Object obj2 = genres.get(iIntValue);
                    int i2 = 14 & i;
                    String str = (String) obj2;
                    composer.startReplaceGroup(-926691831);
                    String strGenreDisplayName = GenreUtilsKt.genreDisplayName(str);
                    TextStyle textStyle = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), 0L, $genreTextSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null);
                    long j = Color.Companion.getWhite-0d7_KjU();
                    Modifier modifier = Modifier.Companion;
                    boolean z = $onGenreClick != null;
                    String str2 = null;
                    Role role = null;
                    MutableInteractionSource mutableInteractionSource = null;
                    boolean zChanged = composer.changed($onGenreClick) | ((((i2 & 112) ^ 48) > 32 && composer.changed(str)) || (i2 & 48) == 32);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        AnimeBannerKt$AnimeBanner$1$3$2$1$1$1$1 animeBannerKt$AnimeBanner$1$3$2$1$1$1$1 = new AnimeBannerKt$AnimeBanner$1$3$2$1$1$1$1($onGenreClick, str);
                        modifier = modifier;
                        z = z;
                        str2 = null;
                        role = null;
                        mutableInteractionSource = null;
                        composer.updateRememberedValue(animeBannerKt$AnimeBanner$1$3$2$1$1$1$1);
                        obj = animeBannerKt$AnimeBanner$1$3$2$1$1$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    TextKt.Text-Nvy7gAk(strGenreDisplayName, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(ClickableKt.clickable-oSLSa3U$default(modifier, z, str2, role, mutableInteractionSource, (Function0) obj, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(15)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurface-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(8.0f), Dp.constructor-impl(4.0f)), j, (TextAutoSize) null, $genreTextSize, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, textStyle, composer, 384, 0, 131048);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1850235095, startOffset = 10027, endOffset = 10375)
    @Composable
    private static final Unit AnimeBanner$lambda$0$2$2$0$0(String $langName, long $genreTextSize, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1850235095, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBanner.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AnimeBanner.kt:241)");
            }
            TextKt.Text-Nvy7gAk($langName, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(8.0f), Dp.constructor-impl(3.0f)), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, $genreTextSize, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 432, 0, 262120);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:103:0x0690  */
    /* JADX WARN: Code duplicated, block: B:104:0x0697  */
    /* JADX WARN: Code duplicated, block: B:107:0x069f  */
    /* JADX WARN: Code duplicated, block: B:108:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:111:0x0797  */
    /* JADX WARN: Code duplicated, block: B:112:0x079b  */
    /* JADX WARN: Code duplicated, block: B:114:0x079f  */
    /* JADX WARN: Code duplicated, block: B:116:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:120:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:124:0x0817  */
    /* JADX WARN: Code duplicated, block: B:125:0x081b  */
    /* JADX WARN: Code duplicated, block: B:128:0x082d  */
    /* JADX WARN: Code duplicated, block: B:131:0x083d  */
    /* JADX WARN: Code duplicated, block: B:134:0x088c  */
    /* JADX WARN: Code duplicated, block: B:137:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:138:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:140:0x08b0  */
    /* JADX WARN: Code duplicated, block: B:142:0x093f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0953  */
    /* JADX WARN: Code duplicated, block: B:146:0x095f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0a11  */
    /* JADX WARN: Code duplicated, block: B:152:0x0a40  */
    /* JADX WARN: Code duplicated, block: B:155:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0a5a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0a67  */
    /* JADX WARN: Code duplicated, block: B:162:0x0a6c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0a71  */
    /* JADX WARN: Code duplicated, block: B:164:0x0a76  */
    /* JADX WARN: Code duplicated, block: B:167:0x0ace  */
    /* JADX WARN: Code duplicated, block: B:171:0x0af5  */
    /* JADX WARN: Code duplicated, block: B:174:0x0b07  */
    /* JADX WARN: Code duplicated, block: B:183:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0129  */
    /* JADX WARN: Code duplicated, block: B:49:0x0130  */
    /* JADX WARN: Code duplicated, block: B:51:0x0138  */
    /* JADX WARN: Code duplicated, block: B:53:0x0146  */
    /* JADX WARN: Code duplicated, block: B:54:0x014b  */
    /* JADX WARN: Code duplicated, block: B:58:0x015c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0160  */
    /* JADX WARN: Code duplicated, block: B:62:0x016d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0175  */
    /* JADX WARN: Code duplicated, block: B:67:0x0180  */
    /* JADX WARN: Code duplicated, block: B:70:0x018e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0236  */
    /* JADX WARN: Code duplicated, block: B:76:0x024a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0256  */
    /* JADX WARN: Code duplicated, block: B:80:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:83:0x02f5 A[PHI: r0
  0x02f5: PHI (r0v86 coil3.request.ImageRequest$Builder) = (r0v85 coil3.request.ImageRequest$Builder), (r0v331 coil3.request.ImageRequest$Builder) binds: [B:79:0x02df, B:81:0x02f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:86:0x030e  */
    /* JADX WARN: Code duplicated, block: B:89:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:92:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:93:0x04df  */
    /* JADX WARN: Code duplicated, block: B:96:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:99:0x05c6  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final Unit AnimeBanner$lambda$1(Anime $anime, List $languages, Function0 $onBack, Function0 $onPlayClick, Function1 $onGenreClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long jM1859subtitleTextSize5XXgJZs;
        long jM1860overviewTextSize5XXgJZs;
        Function0 constructor;
        ImageRequest.Builder builder;
        String banner;
        String poster;
        String str;
        Function0 constructor2;
        Function0 constructor3;
        String aired;
        String strTake;
        String str2;
        boolean z2;
        boolean z3;
        Function0 constructor4;
        Iterator it;
        String str3;
        String str4;
        Modifier modifier;
        LazyListState lazyListState;
        PaddingValues paddingValues;
        boolean z4;
        Arrangement.Horizontal horizontal;
        Alignment.Vertical vertical;
        FlingBehavior flingBehavior;
        boolean z5;
        OverscrollEffect overscrollEffect;
        LazyLayoutCacheWindow lazyLayoutCacheWindow;
        boolean z6;
        boolean z7;
        boolean z8;
        Object obj;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Modifier modifier2 = $modifier;
        Function1 function1 = $onGenreClick;
        Intrinsics.checkNotNullParameter($anime, "anime");
        Intrinsics.checkNotNullParameter($languages, "languages");
        Intrinsics.checkNotNullParameter($onBack, "onBack");
        Intrinsics.checkNotNullParameter($onPlayClick, "onPlayClick");
        Composer composerStartRestartGroup = $composer.startRestartGroup(-1223313456);
        int i5 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i5 |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($anime) : composerStartRestartGroup.changedInstance($anime) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i5 |= (iUpdateChangedFlags & 64) == 0 ? composerStartRestartGroup.changed($languages) : composerStartRestartGroup.changedInstance($languages) ? 32 : 16;
        }
        if ((iUpdateChangedFlags & 384) == 0) {
            i5 |= composerStartRestartGroup.changedInstance($onBack) ? 256 : 128;
        }
        if ((iUpdateChangedFlags & 3072) == 0) {
            i5 |= composerStartRestartGroup.changedInstance($onPlayClick) ? 2048 : 1024;
        }
        if (($$default & 16) == 0) {
            if ((iUpdateChangedFlags & 24576) == 0) {
                i = i5;
                i2 = composerStartRestartGroup.changedInstance(function1) ? 16384 : 8192;
            }
            if (($$default & 32) != 0) {
                if ((iUpdateChangedFlags & 196608) == 0) {
                    i3 = i5;
                    if (composerStartRestartGroup.changed(modifier2)) {
                        i4 = 131072;
                    } else {
                        i4 = 65536;
                    }
                }
                if ((i5 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                    if (($$default & 16) != 0) {
                        function1 = null;
                    }
                    if (($$default & 32) != 0) {
                        modifier2 = (Modifier) Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1223313456, i5, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBanner (AnimeBanner.kt:69)");
                    }
                    float fM1845bannerHeightchRvn1I = Dimens.INSTANCE.m1845bannerHeightchRvn1I(composerStartRestartGroup, 6);
                    long jM1861cardTitleSize5XXgJZs = Dimens.INSTANCE.m1861cardTitleSize5XXgJZs(composerStartRestartGroup, 6);
                    long jM1855sectionTitleSize5XXgJZs = Dimens.INSTANCE.m1855sectionTitleSize5XXgJZs(composerStartRestartGroup, 6);
                    jM1859subtitleTextSize5XXgJZs = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs(composerStartRestartGroup, 6);
                    jM1860overviewTextSize5XXgJZs = Dimens.INSTANCE.m1860overviewTextSize5XXgJZs(composerStartRestartGroup, 6);
                    Modifier modifier3 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, (Object) null), fM1845bannerHeightchRvn1I);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
                    builder = new ImageRequest.Builder((PlatformContext) composerStartRestartGroup.consume(LocalPlatformContext_nonAndroidKt.getLocalPlatformContext()));
                    banner = $anime.getBanner();
                    if (banner != null) {
                        builder = builder;
                        str = "https://image.tmdb.org/t/p/w780" + banner;
                        if (str == null) {
                            poster = $anime.getPoster();
                            if (poster != null) {
                                builder = builder;
                                str = "https://image.tmdb.org/t/p/w780" + poster;
                            } else {
                                str = null;
                            }
                        }
                    } else {
                        poster = $anime.getPoster();
                        if (poster != null) {
                            builder = builder;
                            str = "https://image.tmdb.org/t/p/w780" + poster;
                        } else {
                            str = null;
                        }
                    }
                    SingletonAsyncImageKt.AsyncImage-10Xjiaw(ImageRequestsKt.crossfade(builder.data(str), false).build(), $anime.getName(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, composerStartRestartGroup, 1573248, 0, 1976);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.Companion.getBlack-0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), ColorKt.Color(1426063360), (Shape) null, 2, (Object) null), composerStartRestartGroup, 6);
                    Modifier modifierAlign = boxScope.align(PaddingKt.padding-3ABfNKs(WindowInsetsPadding_skikoKt.statusBarsPadding(Modifier.Companion), Dp.constructor-impl(8.0f)), Alignment.Companion.getTopStart());
                    ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt = ComposableSingletons$AnimeBannerKt.INSTANCE;
                    IconButtonKt.IconButton($onBack, modifierAlign, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$AnimeBannerKt.f2lambda$1475402636, composerStartRestartGroup, 1572864 | (14 & (i5 >> 6)), 60);
                    Modifier modifierAlign2 = boxScope.align(Modifier.Companion, Alignment.Companion.getCenter());
                    Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
                    long j = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.62f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    long j2 = Color.Companion.getWhite-0d7_KjU();
                    ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt2 = ComposableSingletons$AnimeBannerKt.INSTANCE;
                    SurfaceKt.Surface-o_FOJdg($onPlayClick, modifierAlign2, false, shapeRoundedCornerShape, j, j2, 0.0f, 0.0f, (BorderStroke) null, (MutableInteractionSource) null, ComposableSingletons$AnimeBannerKt.lambda$2003153249, composerStartRestartGroup, 221184 | (14 & (i5 >> 9)), 6, 964);
                    Modifier modifier4 = PaddingKt.padding-VpY3zN4(boxScope.align(Modifier.Companion, Alignment.Companion.getBottomStart()), Dimens.INSTANCE.m1851contentPaddingchRvn1I(composerStartRestartGroup, 6), Dp.constructor-impl(12.0f));
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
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
                    Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Modifier modifier5 = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal2, centerVertically, composerStartRestartGroup, 54);
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier5);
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
                    TextKt.Text-Nvy7gAk(AnimeFunctionsKt.getTypeAnime($anime.getType()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getHeadlineMedium(), 0L, jM1855sectionTitleSize5XXgJZs, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), composerStartRestartGroup, 0, 0, 131066);
                    aired = $anime.getAired();
                    if (aired != null) {
                        strTake = StringsKt.take(aired, 4);
                    } else {
                        strTake = null;
                    }
                    str2 = strTake;
                    if (strTake == null) {
                        composerStartRestartGroup.startReplaceGroup(2032410251);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(2032410252);
                        TextKt.Text-Nvy7gAk(str2, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleSmall(), composerStartRestartGroup, 384, 0, 131066);
                        Unit unit = Unit.INSTANCE;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endNode();
                    TextKt.Text-Nvy7gAk($anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleLarge(), 0L, jM1861cardTitleSize5XXgJZs, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), composerStartRestartGroup, 384, 28032, 102394);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composerStartRestartGroup, 6);
                    if ($anime.getGenres().isEmpty()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        composerStartRestartGroup.startReplaceGroup(-1833188483);
                        Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                        modifier = PaddingKt.padding-qDBjuR0$default(FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null), 0.0f, Dp.constructor-impl(10.0f), 0.0f, 0.0f, 13, (Object) null);
                        lazyListState = null;
                        paddingValues = null;
                        z4 = false;
                        horizontal = horizontal3;
                        vertical = null;
                        flingBehavior = null;
                        z5 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        if ((i5 & 14) != 4 || ((i5 & 8) != 0 && composerStartRestartGroup.changedInstance($anime))) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        boolean zChanged = z6 | composerStartRestartGroup.changed(jM1859subtitleTextSize5XXgJZs);
                        if ((i5 & 57344) == 16384) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = zChanged | z7;
                        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z8 || objRememberedValue == Composer.Companion.getEmpty()) {
                            Function1 function2 = function1;
                            Function1 function3 = (v3) -> {
                                return AnimeBanner$lambda$0$2$1$0(r0, r1, r2, v3);
                            };
                            modifier = modifier;
                            lazyListState = null;
                            paddingValues = null;
                            z4 = false;
                            horizontal = horizontal;
                            vertical = null;
                            flingBehavior = null;
                            z5 = false;
                            overscrollEffect = null;
                            lazyLayoutCacheWindow = null;
                            composerStartRestartGroup.updateRememberedValue(function3);
                            obj = function3;
                        } else {
                            obj = objRememberedValue;
                        }
                        LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z4, horizontal, vertical, flingBehavior, z5, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, composerStartRestartGroup, 24582, 0, 1006);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1831951242);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if ($languages.isEmpty()) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        composerStartRestartGroup.startReplaceGroup(-1831782509);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composerStartRestartGroup, 6);
                        Arrangement.Horizontal horizontal4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                        Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
                        Modifier modifier6 = Modifier.Companion;
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontal4, centerVertically2, composerStartRestartGroup, 54);
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier6);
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
                        Updater.set-impl(composer4, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer4, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl(composer4, Integer.valueOf(iHashCode4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl(composer4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl(composer4, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk("Idiomas:", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, jM1860overviewTextSize5XXgJZs, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 390, 0, 262122);
                        composerStartRestartGroup.startReplaceGroup(-1531433913);
                        it = $languages.iterator();
                        while (it.hasNext()) {
                            str3 = (String) it.next();
                            str4 = str3;
                            switch (str3.hashCode()) {
                                case 48:
                                    if (!str3.equals("0")) {
                                        str4 = "Subtitulado";
                                    }
                                    break;
                                case 49:
                                    if (!str3.equals("1")) {
                                        str4 = "Latino";
                                    }
                                    break;
                                case 50:
                                    if (!str3.equals("2")) {
                                        str4 = "Castellano";
                                    }
                                    break;
                                default:
                                    break;
                            }
                            String str5 = str4;
                            SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape(15), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1850235095, true, (v2, v3) -> {
                                return AnimeBanner$lambda$0$2$2$0$0(r9, r10, v2, v3);
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, User32.WS_CAPTION, 121);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1830488042);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function1 function4 = function1;
                    Modifier modifier7 = modifier2;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return AnimeBanner$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
                return Unit.INSTANCE;
            }
            i3 = i5;
            i4 = 196608;
            i5 = i3 | i4;
            if ((i5 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                if (($$default & 16) != 0) {
                    function1 = null;
                }
                if (($$default & 32) != 0) {
                    modifier2 = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1223313456, i5, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBanner (AnimeBanner.kt:69)");
                }
                float fM1845bannerHeightchRvn1I2 = Dimens.INSTANCE.m1845bannerHeightchRvn1I(composerStartRestartGroup, 6);
                long jM1861cardTitleSize5XXgJZs2 = Dimens.INSTANCE.m1861cardTitleSize5XXgJZs(composerStartRestartGroup, 6);
                long jM1855sectionTitleSize5XXgJZs2 = Dimens.INSTANCE.m1855sectionTitleSize5XXgJZs(composerStartRestartGroup, 6);
                jM1859subtitleTextSize5XXgJZs = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs(composerStartRestartGroup, 6);
                jM1860overviewTextSize5XXgJZs = Dimens.INSTANCE.m1860overviewTextSize5XXgJZs(composerStartRestartGroup, 6);
                Modifier modifier8 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, (Object) null), fM1845bannerHeightchRvn1I2);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier8);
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
                Composer composer5 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer5, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer5, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer5, Integer.valueOf(iHashCode5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer5, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                builder = new ImageRequest.Builder((PlatformContext) composerStartRestartGroup.consume(LocalPlatformContext_nonAndroidKt.getLocalPlatformContext()));
                banner = $anime.getBanner();
                if (banner != null) {
                    builder = builder;
                    str = "https://image.tmdb.org/t/p/w780" + banner;
                    if (str == null) {
                        poster = $anime.getPoster();
                        if (poster != null) {
                            builder = builder;
                            str = "https://image.tmdb.org/t/p/w780" + poster;
                        } else {
                            str = null;
                        }
                    }
                } else {
                    poster = $anime.getPoster();
                    if (poster != null) {
                        builder = builder;
                        str = "https://image.tmdb.org/t/p/w780" + poster;
                    } else {
                        str = null;
                    }
                }
                SingletonAsyncImageKt.AsyncImage-10Xjiaw(ImageRequestsKt.crossfade(builder.data(str), false).build(), $anime.getName(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, composerStartRestartGroup, 1573248, 0, 1976);
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.Companion.getBlack-0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), ColorKt.Color(1426063360), (Shape) null, 2, (Object) null), composerStartRestartGroup, 6);
                Modifier modifierAlign3 = boxScope2.align(PaddingKt.padding-3ABfNKs(WindowInsetsPadding_skikoKt.statusBarsPadding(Modifier.Companion), Dp.constructor-impl(8.0f)), Alignment.Companion.getTopStart());
                ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt3 = ComposableSingletons$AnimeBannerKt.INSTANCE;
                IconButtonKt.IconButton($onBack, modifierAlign3, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$AnimeBannerKt.f2lambda$1475402636, composerStartRestartGroup, 1572864 | (14 & (i5 >> 6)), 60);
                Modifier modifierAlign4 = boxScope2.align(Modifier.Companion, Alignment.Companion.getCenter());
                Shape shapeRoundedCornerShape2 = RoundedCornerShapeKt.RoundedCornerShape(50);
                long j3 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.62f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                long j4 = Color.Companion.getWhite-0d7_KjU();
                ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt4 = ComposableSingletons$AnimeBannerKt.INSTANCE;
                SurfaceKt.Surface-o_FOJdg($onPlayClick, modifierAlign4, false, shapeRoundedCornerShape2, j3, j4, 0.0f, 0.0f, (BorderStroke) null, (MutableInteractionSource) null, ComposableSingletons$AnimeBannerKt.lambda$2003153249, composerStartRestartGroup, 221184 | (14 & (i5 >> 9)), 6, 964);
                Modifier modifier9 = PaddingKt.padding-VpY3zN4(boxScope2.align(Modifier.Companion, Alignment.Companion.getBottomStart()), Dimens.INSTANCE.m1851contentPaddingchRvn1I(composerStartRestartGroup, 6), Dp.constructor-impl(12.0f));
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier9);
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
                Composer composer6 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer6, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer6, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer6, Integer.valueOf(iHashCode6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer6, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontal5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Modifier modifier10 = Modifier.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontal5, centerVertically3, composerStartRestartGroup, 54);
                int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier10);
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
                Composer composer7 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer7, measurePolicyRowMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer7, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer7, Integer.valueOf(iHashCode7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer7, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(AnimeFunctionsKt.getTypeAnime($anime.getType()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getHeadlineMedium(), 0L, jM1855sectionTitleSize5XXgJZs2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), composerStartRestartGroup, 0, 0, 131066);
                aired = $anime.getAired();
                if (aired != null) {
                    strTake = StringsKt.take(aired, 4);
                } else {
                    strTake = null;
                }
                str2 = strTake;
                if (strTake == null) {
                    composerStartRestartGroup.startReplaceGroup(2032410251);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(2032410252);
                    TextKt.Text-Nvy7gAk(str2, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleSmall(), composerStartRestartGroup, 384, 0, 131066);
                    Unit unit3 = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endNode();
                TextKt.Text-Nvy7gAk($anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleLarge(), 0L, jM1861cardTitleSize5XXgJZs2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), composerStartRestartGroup, 384, 28032, 102394);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composerStartRestartGroup, 6);
                if ($anime.getGenres().isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    composerStartRestartGroup.startReplaceGroup(-1833188483);
                    Arrangement.Horizontal horizontal6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                    modifier = PaddingKt.padding-qDBjuR0$default(FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null), 0.0f, Dp.constructor-impl(10.0f), 0.0f, 0.0f, 13, (Object) null);
                    lazyListState = null;
                    paddingValues = null;
                    z4 = false;
                    horizontal = horizontal6;
                    vertical = null;
                    flingBehavior = null;
                    z5 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    if ((i5 & 14) != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    boolean zChanged2 = z6 | composerStartRestartGroup.changed(jM1859subtitleTextSize5XXgJZs);
                    if ((i5 & 57344) == 16384) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = zChanged2 | z7;
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (z8) {
                        Function1 function5 = function1;
                        Function1 function6 = (v3) -> {
                            return AnimeBanner$lambda$0$2$1$0(r0, r1, r2, v3);
                        };
                        modifier = modifier;
                        lazyListState = null;
                        paddingValues = null;
                        z4 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z5 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        composerStartRestartGroup.updateRememberedValue(function6);
                        obj = function6;
                    } else {
                        Function1 function7 = function1;
                        Function1 function8 = (v3) -> {
                            return AnimeBanner$lambda$0$2$1$0(r0, r1, r2, v3);
                        };
                        modifier = modifier;
                        lazyListState = null;
                        paddingValues = null;
                        z4 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z5 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        composerStartRestartGroup.updateRememberedValue(function8);
                        obj = function8;
                    }
                    LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z4, horizontal, vertical, flingBehavior, z5, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, composerStartRestartGroup, 24582, 0, 1006);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1831951242);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if ($languages.isEmpty()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    composerStartRestartGroup.startReplaceGroup(-1831782509);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composerStartRestartGroup, 6);
                    Arrangement.Horizontal horizontal7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                    Alignment.Vertical centerVertically4 = Alignment.Companion.getCenterVertically();
                    Modifier modifier11 = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontal7, centerVertically4, composerStartRestartGroup, 54);
                    int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier11);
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
                    Composer composer8 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer8, measurePolicyRowMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer8, currentCompositionLocalMap8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer8, Integer.valueOf(iHashCode8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer8, modifierMaterializeModifier8, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope4 = RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Idiomas:", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, jM1860overviewTextSize5XXgJZs, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 390, 0, 262122);
                    composerStartRestartGroup.startReplaceGroup(-1531433913);
                    it = $languages.iterator();
                    while (it.hasNext()) {
                        str3 = (String) it.next();
                        str4 = str3;
                        switch (str3.hashCode()) {
                            case 48:
                                if (!str3.equals("0")) {
                                    str4 = "Subtitulado";
                                }
                                break;
                            case 49:
                                if (!str3.equals("1")) {
                                    str4 = "Latino";
                                }
                                break;
                            case 50:
                                if (!str3.equals("2")) {
                                    str4 = "Castellano";
                                }
                                break;
                            default:
                                break;
                        }
                        String str6 = str4;
                        SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape(15), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1850235095, true, (v2, v3) -> {
                            return AnimeBanner$lambda$0$2$2$0$0(r9, r10, v2, v3);
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, User32.WS_CAPTION, 121);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1830488042);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function1 function9 = function1;
                Modifier modifier12 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return AnimeBanner$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
            return Unit.INSTANCE;
        }
        i = i5;
        i2 = 24576;
        i5 = i | i2;
        if (($$default & 32) != 0) {
            if ((iUpdateChangedFlags & 196608) == 0) {
                i3 = i5;
                if (composerStartRestartGroup.changed(modifier2)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
            }
            if ((i5 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                if (($$default & 16) != 0) {
                    function1 = null;
                }
                if (($$default & 32) != 0) {
                    modifier2 = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1223313456, i5, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBanner (AnimeBanner.kt:69)");
                }
                float fM1845bannerHeightchRvn1I3 = Dimens.INSTANCE.m1845bannerHeightchRvn1I(composerStartRestartGroup, 6);
                long jM1861cardTitleSize5XXgJZs3 = Dimens.INSTANCE.m1861cardTitleSize5XXgJZs(composerStartRestartGroup, 6);
                long jM1855sectionTitleSize5XXgJZs3 = Dimens.INSTANCE.m1855sectionTitleSize5XXgJZs(composerStartRestartGroup, 6);
                jM1859subtitleTextSize5XXgJZs = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs(composerStartRestartGroup, 6);
                jM1860overviewTextSize5XXgJZs = Dimens.INSTANCE.m1860overviewTextSize5XXgJZs(composerStartRestartGroup, 6);
                Modifier modifier13 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, (Object) null), fM1845bannerHeightchRvn1I3);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier13);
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
                Composer composer9 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer9, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer9, currentCompositionLocalMap9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer9, Integer.valueOf(iHashCode9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer9, modifierMaterializeModifier9, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                builder = new ImageRequest.Builder((PlatformContext) composerStartRestartGroup.consume(LocalPlatformContext_nonAndroidKt.getLocalPlatformContext()));
                banner = $anime.getBanner();
                if (banner != null) {
                    builder = builder;
                    str = "https://image.tmdb.org/t/p/w780" + banner;
                    if (str == null) {
                        poster = $anime.getPoster();
                        if (poster != null) {
                            builder = builder;
                            str = "https://image.tmdb.org/t/p/w780" + poster;
                        } else {
                            str = null;
                        }
                    }
                } else {
                    poster = $anime.getPoster();
                    if (poster != null) {
                        builder = builder;
                        str = "https://image.tmdb.org/t/p/w780" + poster;
                    } else {
                        str = null;
                    }
                }
                SingletonAsyncImageKt.AsyncImage-10Xjiaw(ImageRequestsKt.crossfade(builder.data(str), false).build(), $anime.getName(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, composerStartRestartGroup, 1573248, 0, 1976);
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.Companion.getBlack-0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), ColorKt.Color(1426063360), (Shape) null, 2, (Object) null), composerStartRestartGroup, 6);
                Modifier modifierAlign5 = boxScope3.align(PaddingKt.padding-3ABfNKs(WindowInsetsPadding_skikoKt.statusBarsPadding(Modifier.Companion), Dp.constructor-impl(8.0f)), Alignment.Companion.getTopStart());
                ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt5 = ComposableSingletons$AnimeBannerKt.INSTANCE;
                IconButtonKt.IconButton($onBack, modifierAlign5, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$AnimeBannerKt.f2lambda$1475402636, composerStartRestartGroup, 1572864 | (14 & (i5 >> 6)), 60);
                Modifier modifierAlign6 = boxScope3.align(Modifier.Companion, Alignment.Companion.getCenter());
                Shape shapeRoundedCornerShape3 = RoundedCornerShapeKt.RoundedCornerShape(50);
                long j5 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.62f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                long j6 = Color.Companion.getWhite-0d7_KjU();
                ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt6 = ComposableSingletons$AnimeBannerKt.INSTANCE;
                SurfaceKt.Surface-o_FOJdg($onPlayClick, modifierAlign6, false, shapeRoundedCornerShape3, j5, j6, 0.0f, 0.0f, (BorderStroke) null, (MutableInteractionSource) null, ComposableSingletons$AnimeBannerKt.lambda$2003153249, composerStartRestartGroup, 221184 | (14 & (i5 >> 9)), 6, 964);
                Modifier modifier14 = PaddingKt.padding-VpY3zN4(boxScope3.align(Modifier.Companion, Alignment.Companion.getBottomStart()), Dimens.INSTANCE.m1851contentPaddingchRvn1I(composerStartRestartGroup, 6), Dp.constructor-impl(12.0f));
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier14);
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
                Composer composer10 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer10, currentCompositionLocalMap10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer10, Integer.valueOf(iHashCode10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer10, modifierMaterializeModifier10, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical centerVertically5 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontal8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Modifier modifier15 = Modifier.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontal8, centerVertically5, composerStartRestartGroup, 54);
                int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier15);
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
                Composer composer11 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer11, measurePolicyRowMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer11, currentCompositionLocalMap11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer11, Integer.valueOf(iHashCode11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer11, modifierMaterializeModifier11, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope5 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(AnimeFunctionsKt.getTypeAnime($anime.getType()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getHeadlineMedium(), 0L, jM1855sectionTitleSize5XXgJZs3, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), composerStartRestartGroup, 0, 0, 131066);
                aired = $anime.getAired();
                if (aired != null) {
                    strTake = StringsKt.take(aired, 4);
                } else {
                    strTake = null;
                }
                str2 = strTake;
                if (strTake == null) {
                    composerStartRestartGroup.startReplaceGroup(2032410251);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(2032410252);
                    TextKt.Text-Nvy7gAk(str2, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleSmall(), composerStartRestartGroup, 384, 0, 131066);
                    Unit unit5 = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endNode();
                TextKt.Text-Nvy7gAk($anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleLarge(), 0L, jM1861cardTitleSize5XXgJZs3, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), composerStartRestartGroup, 384, 28032, 102394);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composerStartRestartGroup, 6);
                if ($anime.getGenres().isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    composerStartRestartGroup.startReplaceGroup(-1833188483);
                    Arrangement.Horizontal horizontal9 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                    modifier = PaddingKt.padding-qDBjuR0$default(FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null), 0.0f, Dp.constructor-impl(10.0f), 0.0f, 0.0f, 13, (Object) null);
                    lazyListState = null;
                    paddingValues = null;
                    z4 = false;
                    horizontal = horizontal9;
                    vertical = null;
                    flingBehavior = null;
                    z5 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    if ((i5 & 14) != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    boolean zChanged3 = z6 | composerStartRestartGroup.changed(jM1859subtitleTextSize5XXgJZs);
                    if ((i5 & 57344) == 16384) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = zChanged3 | z7;
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (z8) {
                        Function1 function10 = function1;
                        Function1 function11 = (v3) -> {
                            return AnimeBanner$lambda$0$2$1$0(r0, r1, r2, v3);
                        };
                        modifier = modifier;
                        lazyListState = null;
                        paddingValues = null;
                        z4 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z5 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        composerStartRestartGroup.updateRememberedValue(function11);
                        obj = function11;
                    } else {
                        Function1 function12 = function1;
                        Function1 function13 = (v3) -> {
                            return AnimeBanner$lambda$0$2$1$0(r0, r1, r2, v3);
                        };
                        modifier = modifier;
                        lazyListState = null;
                        paddingValues = null;
                        z4 = false;
                        horizontal = horizontal;
                        vertical = null;
                        flingBehavior = null;
                        z5 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        composerStartRestartGroup.updateRememberedValue(function13);
                        obj = function13;
                    }
                    LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z4, horizontal, vertical, flingBehavior, z5, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, composerStartRestartGroup, 24582, 0, 1006);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1831951242);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if ($languages.isEmpty()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    composerStartRestartGroup.startReplaceGroup(-1831782509);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composerStartRestartGroup, 6);
                    Arrangement.Horizontal horizontal10 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                    Alignment.Vertical centerVertically6 = Alignment.Companion.getCenterVertically();
                    Modifier modifier16 = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontal10, centerVertically6, composerStartRestartGroup, 54);
                    int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier16);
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
                    Composer composer12 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer12, measurePolicyRowMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer12, currentCompositionLocalMap12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer12, Integer.valueOf(iHashCode12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer12, modifierMaterializeModifier12, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope6 = RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Idiomas:", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, jM1860overviewTextSize5XXgJZs, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 390, 0, 262122);
                    composerStartRestartGroup.startReplaceGroup(-1531433913);
                    it = $languages.iterator();
                    while (it.hasNext()) {
                        str3 = (String) it.next();
                        str4 = str3;
                        switch (str3.hashCode()) {
                            case 48:
                                if (!str3.equals("0")) {
                                    str4 = "Subtitulado";
                                }
                                break;
                            case 49:
                                if (!str3.equals("1")) {
                                    str4 = "Latino";
                                }
                                break;
                            case 50:
                                if (!str3.equals("2")) {
                                    str4 = "Castellano";
                                }
                                break;
                            default:
                                break;
                        }
                        String str7 = str4;
                        SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape(15), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1850235095, true, (v2, v3) -> {
                            return AnimeBanner$lambda$0$2$2$0$0(r9, r10, v2, v3);
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, User32.WS_CAPTION, 121);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1830488042);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function1 function14 = function1;
                Modifier modifier17 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return AnimeBanner$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
            return Unit.INSTANCE;
        }
        i3 = i5;
        i4 = 196608;
        i5 = i3 | i4;
        if ((i5 & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
            if (($$default & 16) != 0) {
                function1 = null;
            }
            if (($$default & 32) != 0) {
                modifier2 = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1223313456, i5, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBanner (AnimeBanner.kt:69)");
            }
            float fM1845bannerHeightchRvn1I4 = Dimens.INSTANCE.m1845bannerHeightchRvn1I(composerStartRestartGroup, 6);
            long jM1861cardTitleSize5XXgJZs4 = Dimens.INSTANCE.m1861cardTitleSize5XXgJZs(composerStartRestartGroup, 6);
            long jM1855sectionTitleSize5XXgJZs4 = Dimens.INSTANCE.m1855sectionTitleSize5XXgJZs(composerStartRestartGroup, 6);
            jM1859subtitleTextSize5XXgJZs = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs(composerStartRestartGroup, 6);
            jM1860overviewTextSize5XXgJZs = Dimens.INSTANCE.m1860overviewTextSize5XXgJZs(composerStartRestartGroup, 6);
            Modifier modifier18 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, (Object) null), fM1845bannerHeightchRvn1I4);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier18);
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
            Composer composer13 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer13, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer13, currentCompositionLocalMap13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer13, Integer.valueOf(iHashCode13), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer13, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer13, modifierMaterializeModifier13, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            builder = new ImageRequest.Builder((PlatformContext) composerStartRestartGroup.consume(LocalPlatformContext_nonAndroidKt.getLocalPlatformContext()));
            banner = $anime.getBanner();
            if (banner != null) {
                builder = builder;
                str = "https://image.tmdb.org/t/p/w780" + banner;
                if (str == null) {
                    poster = $anime.getPoster();
                    if (poster != null) {
                        builder = builder;
                        str = "https://image.tmdb.org/t/p/w780" + poster;
                    } else {
                        str = null;
                    }
                }
            } else {
                poster = $anime.getPoster();
                if (poster != null) {
                    builder = builder;
                    str = "https://image.tmdb.org/t/p/w780" + poster;
                } else {
                    str = null;
                }
            }
            SingletonAsyncImageKt.AsyncImage-10Xjiaw(ImageRequestsKt.crossfade(builder.data(str), false).build(), $anime.getName(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, composerStartRestartGroup, 1573248, 0, 1976);
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.Companion.getBlack-0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), ColorKt.Color(1426063360), (Shape) null, 2, (Object) null), composerStartRestartGroup, 6);
            Modifier modifierAlign7 = boxScope4.align(PaddingKt.padding-3ABfNKs(WindowInsetsPadding_skikoKt.statusBarsPadding(Modifier.Companion), Dp.constructor-impl(8.0f)), Alignment.Companion.getTopStart());
            ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt7 = ComposableSingletons$AnimeBannerKt.INSTANCE;
            IconButtonKt.IconButton($onBack, modifierAlign7, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$AnimeBannerKt.f2lambda$1475402636, composerStartRestartGroup, 1572864 | (14 & (i5 >> 6)), 60);
            Modifier modifierAlign8 = boxScope4.align(Modifier.Companion, Alignment.Companion.getCenter());
            Shape shapeRoundedCornerShape4 = RoundedCornerShapeKt.RoundedCornerShape(50);
            long j7 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.62f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            long j8 = Color.Companion.getWhite-0d7_KjU();
            ComposableSingletons$AnimeBannerKt composableSingletons$AnimeBannerKt8 = ComposableSingletons$AnimeBannerKt.INSTANCE;
            SurfaceKt.Surface-o_FOJdg($onPlayClick, modifierAlign8, false, shapeRoundedCornerShape4, j7, j8, 0.0f, 0.0f, (BorderStroke) null, (MutableInteractionSource) null, ComposableSingletons$AnimeBannerKt.lambda$2003153249, composerStartRestartGroup, 221184 | (14 & (i5 >> 9)), 6, 964);
            Modifier modifier19 = PaddingKt.padding-VpY3zN4(boxScope4.align(Modifier.Companion, Alignment.Companion.getBottomStart()), Dimens.INSTANCE.m1851contentPaddingchRvn1I(composerStartRestartGroup, 6), Dp.constructor-impl(12.0f));
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier19);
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
            Composer composer14 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer14, measurePolicyColumnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer14, currentCompositionLocalMap14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer14, Integer.valueOf(iHashCode14), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer14, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer14, modifierMaterializeModifier14, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical centerVertically7 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal11 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Modifier modifier110 = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(horizontal11, centerVertically7, composerStartRestartGroup, 54);
            int iHashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier110);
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
            Composer composer15 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer15, measurePolicyRowMeasurePolicy7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer15, currentCompositionLocalMap15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer15, Integer.valueOf(iHashCode15), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer15, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer15, modifierMaterializeModifier15, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope7 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(AnimeFunctionsKt.getTypeAnime($anime.getType()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getHeadlineMedium(), 0L, jM1855sectionTitleSize5XXgJZs4, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), composerStartRestartGroup, 0, 0, 131066);
            aired = $anime.getAired();
            if (aired != null) {
                strTake = StringsKt.take(aired, 4);
            } else {
                strTake = null;
            }
            str2 = strTake;
            if (strTake == null) {
                composerStartRestartGroup.startReplaceGroup(2032410251);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(2032410252);
                TextKt.Text-Nvy7gAk(str2, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleSmall(), composerStartRestartGroup, 384, 0, 131066);
                Unit unit7 = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit8 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endNode();
            TextKt.Text-Nvy7gAk($anime.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleLarge(), 0L, jM1861cardTitleSize5XXgJZs4, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), composerStartRestartGroup, 384, 28032, 102394);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composerStartRestartGroup, 6);
            if ($anime.getGenres().isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                composerStartRestartGroup.startReplaceGroup(-1833188483);
                Arrangement.Horizontal horizontal12 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                modifier = PaddingKt.padding-qDBjuR0$default(FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null), 0.0f, Dp.constructor-impl(10.0f), 0.0f, 0.0f, 13, (Object) null);
                lazyListState = null;
                paddingValues = null;
                z4 = false;
                horizontal = horizontal12;
                vertical = null;
                flingBehavior = null;
                z5 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                if ((i5 & 14) != 4) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                boolean zChanged4 = z6 | composerStartRestartGroup.changed(jM1859subtitleTextSize5XXgJZs);
                if ((i5 & 57344) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zChanged4 | z7;
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (z8) {
                    Function1 function15 = function1;
                    Function1 function16 = (v3) -> {
                        return AnimeBanner$lambda$0$2$1$0(r0, r1, r2, v3);
                    };
                    modifier = modifier;
                    lazyListState = null;
                    paddingValues = null;
                    z4 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z5 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    composerStartRestartGroup.updateRememberedValue(function16);
                    obj = function16;
                } else {
                    Function1 function17 = function1;
                    Function1 function18 = (v3) -> {
                        return AnimeBanner$lambda$0$2$1$0(r0, r1, r2, v3);
                    };
                    modifier = modifier;
                    lazyListState = null;
                    paddingValues = null;
                    z4 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z5 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    composerStartRestartGroup.updateRememberedValue(function18);
                    obj = function18;
                }
                LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z4, horizontal, vertical, flingBehavior, z5, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, composerStartRestartGroup, 24582, 0, 1006);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1831951242);
                composerStartRestartGroup.endReplaceGroup();
            }
            if ($languages.isEmpty()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                composerStartRestartGroup.startReplaceGroup(-1831782509);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composerStartRestartGroup, 6);
                Arrangement.Horizontal horizontal13 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                Alignment.Vertical centerVertically8 = Alignment.Companion.getCenterVertically();
                Modifier modifier111 = Modifier.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(horizontal13, centerVertically8, composerStartRestartGroup, 54);
                int iHashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier111);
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
                Composer composer16 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer16, measurePolicyRowMeasurePolicy8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer16, currentCompositionLocalMap16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer16, Integer.valueOf(iHashCode16), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer16, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer16, modifierMaterializeModifier16, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope8 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Idiomas:", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, jM1860overviewTextSize5XXgJZs, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 390, 0, 262122);
                composerStartRestartGroup.startReplaceGroup(-1531433913);
                it = $languages.iterator();
                while (it.hasNext()) {
                    str3 = (String) it.next();
                    str4 = str3;
                    switch (str3.hashCode()) {
                        case 48:
                            if (!str3.equals("0")) {
                                str4 = "Subtitulado";
                            }
                            break;
                        case 49:
                            if (!str3.equals("1")) {
                                str4 = "Latino";
                            }
                            break;
                        case 50:
                            if (!str3.equals("2")) {
                                str4 = "Castellano";
                            }
                            break;
                        default:
                            break;
                    }
                    String str8 = str4;
                    SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape(15), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1850235095, true, (v2, v3) -> {
                        return AnimeBanner$lambda$0$2$2$0$0(r9, r10, v2, v3);
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, User32.WS_CAPTION, 121);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1830488042);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function1 function19 = function1;
            Modifier modifier112 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return AnimeBanner$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
        return Unit.INSTANCE;
    }
}
