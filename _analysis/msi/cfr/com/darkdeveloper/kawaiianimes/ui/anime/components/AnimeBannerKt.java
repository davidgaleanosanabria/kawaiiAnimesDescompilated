/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.FocusableKt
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
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListScope
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.SurfaceKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.ContentScale
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  coil3.PlatformContext
 *  coil3.compose.LocalPlatformContext_nonAndroidKt
 *  coil3.compose.SingletonAsyncImageKt
 *  coil3.request.ImageRequest$Builder
 *  coil3.request.ImageRequestsKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.FocusableKt;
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
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import coil3.PlatformContext;
import coil3.compose.LocalPlatformContext_nonAndroidKt;
import coil3.compose.SingletonAsyncImageKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequestsKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBannerKt$AnimeBanner$lambda$0$2$1$0$;
import com.darkdeveloper.kawaiianimes.ui.anime.components.ComposableSingletons$AnimeBannerKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.utils.AnimeFunctionsKt;
import com.darkdeveloper.kawaiianimes.utils.GenreUtilsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001as\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u00a2\u0006\u0002\u0010\u000e\u00a8\u0006\u0013"}, d2={"AnimeBanner", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "languages", "", "", "onBack", "Lkotlin/Function0;", "onPlayClick", "onGenreClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nAnimeBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeBanner.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/AnimeBannerKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,255:1\n70#2:256\n67#2,9:257\n77#2:419\n81#3,6:266\n88#3,6:281\n81#3,6:302\n88#3,6:317\n81#3,6:336\n88#3,6:351\n96#3:360\n81#3,6:384\n88#3,6:399\n96#3:410\n96#3:414\n96#3:418\n402#4,9:272\n411#4:287\n402#4,9:308\n411#4:323\n402#4,9:342\n411#4,3:357\n402#4,9:390\n411#4:405\n412#4,2:408\n412#4,2:412\n412#4,2:416\n75#5:288\n1#6:289\n142#7:290\n142#7:291\n142#7:324\n142#7:362\n142#7:363\n142#7:364\n142#7:371\n142#7:372\n142#7:433\n87#8:292\n84#8,9:293\n94#8:415\n99#9:325\n95#9,10:326\n106#9:361\n99#9:373\n95#9,10:374\n106#9:411\n1047#10,6:365\n2199#11,2:406\n169#12,13:420\n*S KotlinDebug\n*F\n+ 1 AnimeBanner.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/AnimeBannerKt\n*L\n78#1:256\n78#1:257,9\n78#1:419\n78#1:266,6\n78#1:281,6\n158#1:302,6\n158#1:317,6\n164#1:336,6\n164#1:351,6\n164#1:360\n222#1:384,6\n222#1:399,6\n222#1:410\n158#1:414\n78#1:418\n78#1:272,9\n78#1:287\n158#1:308,9\n158#1:323\n164#1:342,9\n164#1:357,3\n222#1:390,9\n222#1:405\n222#1:408,2\n158#1:412,2\n78#1:416,2\n85#1:288\n116#1:290\n161#1:291\n166#1:324\n192#1:362\n197#1:363\n198#1:364\n221#1:371\n223#1:372\n246#1:433\n158#1:292\n158#1:293,9\n158#1:415\n164#1:325\n164#1:326,10\n164#1:361\n222#1:373\n222#1:374,10\n222#1:411\n199#1:365,6\n231#1:406,2\n200#1:420,13\n*E\n"})
public final class AnimeBannerKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1223313456, startOffset=2633, endOffset=10447)
    private static void AnimeBanner(Anime anime, List<String> languages, Function0<Unit> onBack, Function0<Unit> onPlayClick, Function1<? super String, Unit> onGenreClick, Modifier modifier, Composer $composer, int $changed, int n) {
        block67: {
            block61: {
                void $composer$iv$iv$iv;
                Composer $composer$iv$iv$iv2;
                block66: {
                    void $composer2;
                    block64: {
                        void $composer3;
                        void $composer$iv;
                        void measurePolicy$iv$iv;
                        void modifier$iv$iv;
                        void verticalAlignment$iv;
                        void horizontalArrangement$iv;
                        void $composer4;
                        Function0 $composer$iv2;
                        void measurePolicy$iv$iv2;
                        void modifier$iv$iv22;
                        void verticalAlignment$iv2;
                        void horizontalArrangement$iv2;
                        void measurePolicy$iv$iv3;
                        void modifier$iv$iv3;
                        void modifier$iv;
                        Modifier it;
                        Object object;
                        ImageRequest.Builder builder;
                        BoxScope $this$AnimeBanner_u24lambda_u240;
                        Composer $composer$iv3;
                        Composer $this$Layout_u24lambda_u240$iv$iv;
                        Object localMap$iv$iv;
                        Object measurePolicy$iv;
                        long idiomasLabelSize;
                        long genreTextSize;
                        long typeSize;
                        long titleSize22;
                        int $dirty;
                        block63: {
                            block62: {
                                Object this_$iv;
                                void measurePolicy$iv$iv4;
                                void modifier$iv$iv4;
                                block60: {
                                    int n2;
                                    int n3;
                                    block59: {
                                        block58: {
                                            block57: {
                                                int n4;
                                                int n5;
                                                block56: {
                                                    block55: {
                                                        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
                                                        Intrinsics.checkNotNullParameter(languages, (String)"languages");
                                                        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
                                                        Intrinsics.checkNotNullParameter(onPlayClick, (String)"onPlayClick");
                                                        $composer = $composer.startRestartGroup(-1223313456);
                                                        $dirty = $changed;
                                                        if (($changed & 6) == 0) {
                                                            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
                                                        }
                                                        if (($changed & 0x30) == 0) {
                                                            $dirty |= (($changed & 0x40) == 0 ? $composer.changed(languages) : $composer.changedInstance(languages)) ? 32 : 16;
                                                        }
                                                        if (($changed & 0x180) == 0) {
                                                            $dirty |= $composer.changedInstance(onBack) ? 256 : 128;
                                                        }
                                                        if (($changed & 0xC00) == 0) {
                                                            $dirty |= $composer.changedInstance(onPlayClick) ? 2048 : 1024;
                                                        }
                                                        if ((n & 0x10) == 0) break block55;
                                                        n5 = $dirty;
                                                        n4 = 24576;
                                                        break block56;
                                                    }
                                                    if (($changed & 0x6000) != 0) break block57;
                                                    n5 = $dirty;
                                                    n4 = $composer.changedInstance(onGenreClick) ? 16384 : 8192;
                                                }
                                                $dirty = n5 | n4;
                                            }
                                            if ((n & 0x20) == 0) break block58;
                                            n3 = $dirty;
                                            n2 = 196608;
                                            break block59;
                                        }
                                        if (($changed & 0x30000) != 0) break block60;
                                        n3 = $dirty;
                                        n2 = $composer.changed((Object)modifier) ? 131072 : 65536;
                                    }
                                    $dirty = n3 | n2;
                                }
                                if (!$composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) break block61;
                                if ((n & 0x10) != 0) {
                                    onGenreClick = null;
                                }
                                if ((n & 0x20) != 0) {
                                    modifier = (Modifier)Modifier.Companion;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart((int)-1223313456, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBanner (AnimeBanner.kt:69)");
                                }
                                float bannerHeight22 = Dimens.INSTANCE.bannerHeight-chRvn1I($composer, 6);
                                titleSize22 = Dimens.INSTANCE.cardTitleSize-5XXgJZs($composer, 6);
                                typeSize = Dimens.INSTANCE.sectionTitleSize-5XXgJZs($composer, 6);
                                genreTextSize = Dimens.INSTANCE.subtitleTextSize-5XXgJZs($composer, 6);
                                idiomasLabelSize = Dimens.INSTANCE.overviewTextSize-5XXgJZs($composer, 6);
                                Modifier bannerHeight22 = SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)bannerHeight22);
                                Composer $composer$iv4 = $composer;
                                Alignment alignment = Alignment.Companion.getTopStart();
                                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
                                Composer $composer$iv$iv = $composer$iv4;
                                int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                                localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv4);
                                Function0 function0 = ComposeUiNode.Companion.getConstructor();
                                $composer$iv$iv$iv2 = $composer$iv$iv;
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
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                                $composer$iv3 = $composer$iv$iv$iv2;
                                $this$AnimeBanner_u24lambda_u240 = (BoxScope)BoxScopeInstance.INSTANCE;
                                CompositionLocal compositeKeyHash$iv$iv22 = (CompositionLocal)LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                                localMap$iv$iv = $composer2;
                                this_$iv = localMap$iv$iv.consume((CompositionLocal)this_$iv);
                                Object context = (PlatformContext)this_$iv;
                                builder = new ImageRequest.Builder(context);
                                object = anime.getBanner();
                                if (object == null) break block62;
                                context = object;
                                localMap$iv$iv = builder;
                                String string2 = "https://image.tmdb.org/t/p/w780" + (String)it;
                                builder = localMap$iv$iv;
                                object = string2;
                                if (string2 != null) break block63;
                            }
                            Modifier modifier2 = anime.getPoster();
                            if (modifier2 != null) {
                                it = modifier2;
                                localMap$iv$iv = builder;
                                object = "https://image.tmdb.org/t/p/w780" + (String)it;
                                builder = localMap$iv$iv;
                            } else {
                                object = null;
                            }
                        }
                        it = ImageRequestsKt.crossfade((ImageRequest.Builder)builder.data(object), (boolean)false).build();
                        localMap$iv$iv = anime.getName();
                        $this$Layout_u24lambda_u240$iv$iv = ContentScale.Companion.getCrop();
                        Modifier modifier3 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                        SingletonAsyncImageKt.AsyncImage-10Xjiaw((Object)it, (String)localMap$iv$iv, (Modifier)modifier3, null, null, null, (ContentScale)$this$Layout_u24lambda_u240$iv$iv, (float)0.0f, null, (int)0, (boolean)false, (Composer)$composer2, (int)0x180180, (int)0, (int)1976);
                        Modifier modifier4 = new Color[2];
                        it = modifier4;
                        modifier4[0] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
                        it[1] = Color.box-impl((long)Color.Companion.getBlack-0d7_KjU());
                        BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])it), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (long)ColorKt.Color((int)0x55000000), null, (int)2, null), (Composer)$composer2, (int)6);
                        IconButtonKt.IconButton(onBack, (Modifier)$this$AnimeBanner_u24lambda_u240.align(PaddingKt.padding-3ABfNKs((Modifier)WindowInsetsPadding_skikoKt.statusBarsPadding((Modifier)((Modifier)Modifier.Companion)), (float)Dp.constructor-impl((float)8.0f)), Alignment.Companion.getTopStart()), (boolean)false, null, null, null, ComposableSingletons$AnimeBannerKt.INSTANCE.getLambda$-1475402636$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)(0x180000 | 0xE & $dirty >> 6), (int)60);
                        SurfaceKt.Surface-o_FOJdg(onPlayClick, (Modifier)$this$AnimeBanner_u24lambda_u240.align((Modifier)Modifier.Companion, Alignment.Companion.getCenter()), (boolean)false, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.62f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)Color.Companion.getWhite-0d7_KjU(), (float)0.0f, (float)0.0f, null, null, ComposableSingletons$AnimeBannerKt.INSTANCE.getLambda$2003153249$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)(0x36000 | 0xE & $dirty >> 9), (int)6, (int)964);
                        it = PaddingKt.padding-VpY3zN4((Modifier)$this$AnimeBanner_u24lambda_u240.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomStart()), (float)Dimens.INSTANCE.contentPadding-chRvn1I((Composer)$composer2, 6), (float)Dp.constructor-impl((float)12.0f));
                        Function0 $composer$iv5 = $composer2;
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv5, (int)0);
                        $this$AnimeBanner_u24lambda_u240 = modifier$iv;
                        void $composer$iv$iv = $composer$iv5;
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                        CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
                        $composer$iv5 = ComposeUiNode.Companion.getConstructor();
                        $composer$iv$iv$iv = $composer$iv$iv;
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
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                        $composer$iv3 = $composer$iv$iv$iv;
                        ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                        materialized$iv$iv = Alignment.Companion.getCenterVertically();
                        localMap$iv$iv2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                        $composer$iv5 = $composer2;
                        Modifier modifier$iv2 = (Modifier)Modifier.Companion;
                        MeasurePolicy measurePolicy = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv2, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv5, (int)54);
                        Function0 $composer$iv$iv2 = $composer$iv5;
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                        CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv22);
                        Function0 function0 = ComposeUiNode.Companion.getConstructor();
                        Function0 $composer$iv$iv$iv3 = $composer$iv$iv2;
                        if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv$iv$iv3.startReusableNode();
                        if ($composer$iv$iv$iv3.getInserting()) {
                            void factory$iv$iv$iv;
                            $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
                        } else {
                            $composer$iv$iv$iv3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                        Function0 function02 = $composer$iv2 = $composer$iv$iv$iv3;
                        RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk((String)AnimeFunctionsKt.getTypeAnime(anime.getType()), null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer4, 6).getError-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer4, 6).getHeadlineMedium(), (long)0L, (long)typeSize, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null), (Composer)$composer4, (int)0, (int)0, (int)131066);
                        String string3 = anime.getAired();
                        String string4 = string3 != null ? StringsKt.take((String)string3, (int)4) : null;
                        if (string4 == null) {
                            $composer4.startReplaceGroup(2032410251);
                            $composer4.endReplaceGroup();
                        } else {
                            $composer4.startReplaceGroup(2032410252);
                            String year = string4;
                            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer4, 6).getTitleSmall();
                            long l = Color.Companion.getWhite-0d7_KjU();
                            TextKt.Text-Nvy7gAk((String)year, null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer4, (int)384, (int)0, (int)131066);
                            $composer4.endReplaceGroup();
                        }
                        $composer$iv$iv$iv3.endNode();
                        measurePolicy$iv = anime.getName();
                        TextStyle textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleLarge(), (long)0L, (long)titleSize22, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
                        int modifier$iv$iv22 = TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8();
                        long l = Color.Companion.getWhite-0d7_KjU();
                        TextKt.Text-Nvy7gAk((String)measurePolicy$iv, null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)modifier$iv$iv22, (boolean)false, (int)1, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)384, (int)28032, (int)102394);
                        SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)6.0f)), (Composer)$composer2, (int)6);
                        if (!((Collection)anime.getGenres()).isEmpty()) {
                            Object object2;
                            void $this$cache$iv;
                            $composer2.startReplaceGroup(-1833188483);
                            measurePolicy$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
                            Modifier modifier5 = PaddingKt.padding-qDBjuR0$default((Modifier)FocusableKt.focusable$default((Modifier)((Modifier)Modifier.Companion), (boolean)false, null, (int)3, null), (float)0.0f, (float)Dp.constructor-impl((float)10.0f), (float)0.0f, (float)0.0f, (int)13, null);
                            Object v11 = null;
                            Object v12 = null;
                            boolean bl = false;
                            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)measurePolicy$iv;
                            Object v15 = null;
                            Object v16 = null;
                            boolean bl2 = false;
                            Object v18 = null;
                            Object v19 = null;
                            horizontalArrangement$iv2 = $composer2;
                            boolean invalid$iv = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)anime)) | $composer.changed(genreTextSize) | ($dirty & 0xE000) == 16384;
                            Object it$iv = $this$cache$iv.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Arrangement.Horizontal horizontal2 = horizontal;
                                Modifier modifier6 = modifier5;
                                Function1 function1 = arg_0 -> AnimeBannerKt.AnimeBanner$lambda$0$2$1$0(anime, genreTextSize, onGenreClick, arg_0);
                                modifier5 = modifier6;
                                v11 = null;
                                v12 = null;
                                bl = false;
                                horizontal = horizontal2;
                                v15 = null;
                                v16 = null;
                                bl2 = false;
                                v18 = null;
                                v19 = null;
                                Function1 value$iv = function1;
                                $this$cache$iv.updateRememberedValue((Object)value$iv);
                                object2 = value$iv;
                            } else {
                                object2 = it$iv;
                            }
                            Function1 value$iv = (Function1)object2;
                            LazyDslKt.LazyRow((Modifier)modifier5, v11, v12, (boolean)bl, (Arrangement.Horizontal)horizontal, v15, v16, (boolean)bl2, v18, v19, (Function1)value$iv, (Composer)$composer2, (int)24582, (int)0, (int)1006);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-1831951242);
                            $composer2.endReplaceGroup();
                        }
                        if (!(!((Collection)languages).isEmpty())) break block64;
                        $composer2.startReplaceGroup(-1831782509);
                        SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)6.0f)), (Composer)$composer2, (int)6);
                        Arrangement.Horizontal $this$dp$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
                        Alignment.Vertical value$iv = Alignment.Companion.getCenterVertically();
                        void $composer$iv6 = $composer2;
                        Modifier modifier$iv3 = (Modifier)Modifier.Companion;
                        MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv6, (int)54);
                        Modifier titleSize22 = modifier$iv3;
                        modifier$iv3 = measurePolicy$iv3;
                        void $composer$iv$iv3 = $composer$iv6;
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                        CompositionLocalMap localMap$iv$iv4 = $composer$iv$iv3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
                        localMap$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        void $composer$iv$iv$iv4 = $composer$iv$iv3;
                        if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv$iv$iv4.startReusableNode();
                        if ($composer$iv$iv$iv4.getInserting()) {
                            void factory$iv$iv$iv;
                            $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv);
                        } else {
                            $composer$iv$iv$iv4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
                        void var77_58 = $composer$iv = $composer$iv$iv$iv4;
                        RowScope cfr_ignored_2 = (RowScope)RowScopeInstance.INSTANCE;
                        long l2 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                        TextKt.Text-Nvy7gAk((String)"Idiomas:", null, (long)l2, null, (long)idiomasLabelSize, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)390, (int)0, (int)262122);
                        $composer3.startReplaceGroup(-1531433913);
                        Iterable $this$forEach$iv = languages;
                        for (Object element$iv : $this$forEach$iv) {
                            String lang;
                            String string5 = lang = (String)element$iv;
                            int n6 = -1;
                            switch (lang.hashCode()) {
                                case 48: {
                                    if (string5.equals("0")) {
                                        n6 = 1;
                                    }
                                    break;
                                }
                                case 49: {
                                    if (string5.equals("1")) {
                                        n6 = 2;
                                    }
                                    break;
                                }
                                case 50: {
                                    if (string5.equals("2")) {
                                        n6 = 3;
                                    }
                                    break;
                                }
                            }
                            String langName = switch (n6) {
                                case 1 -> "Subtitulado";
                                case 2 -> "Latino";
                                case 3 -> "Castellano";
                                default -> lang;
                            };
                            SurfaceKt.Surface-T9BRK9s(null, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)15)), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer3, 6).getError-0d7_KjU(), (long)0L, (float)0.0f, (float)0.0f, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1850235095, (boolean)true, (arg_0, arg_1) -> AnimeBannerKt.AnimeBanner$lambda$0$2$2$0$0(langName, genreTextSize, arg_0, arg_1), (Composer)$composer3, (int)54)), (Composer)$composer3, (int)0xC00000, (int)121);
                        }
                        $composer3.endReplaceGroup();
                        $composer$iv$iv$iv4.endNode();
                        $composer2.endReplaceGroup();
                        break block66;
                    }
                    $composer2.startReplaceGroup(-1830488042);
                    $composer2.endReplaceGroup();
                }
                $composer$iv$iv$iv.endNode();
                $composer$iv$iv$iv2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block67;
            }
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            Anime anime2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeBannerKt.AnimeBanner$lambda$1(anime2, (List)var1_1, (Function0)var2_2, (Function0)var3_3, onGenreClick, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeBanner$lambda$0$2$1$0(Anime $anime, long $genreTextSize, Function1 $onGenreClick, LazyListScope $this$LazyRow) {
        void var3_2;
        void var1_1;
        List<String> list;
        void $this$items_u24default$iv;
        Intrinsics.checkNotNullParameter((Object)$this$LazyRow, (String)"$this$LazyRow");
        List<String> items$iv = $anime.getGenres();
        Function1 contentType$iv = AnimeBanner$lambda$0$2$1$0$$inlined$items$default$1.INSTANCE;
        $this$items_u24default$iv.items(items$iv.size(), null, (Function1)new Function1<Integer, Object>(contentType$iv, (List)items$iv){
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
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)802480018, (boolean)true, (Object)new Function4<LazyItemScope, Integer, Composer, Integer, Unit>((List)list, (long)var1_1, (Function1)var3_2){
            private /* synthetic */ List $items;
            private /* synthetic */ long $genreTextSize$inlined;
            private /* synthetic */ Function1 $onGenreClick$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$genreTextSize$inlined = l;
                this.$onGenreClick$inlined = function1;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=802480018, startOffset=8961, endOffset=8999)
            private void invoke(LazyItemScope $this$items2, int it2, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                }
                if (($changed & 0x30) == 0) {
                    $dirty |= $composer.changed(it2) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var2_6;
                    Object object;
                    void $this$cache$iv;
                    void $changed2;
                    void $composer2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)802480018, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                    }
                    int $this$items2 = 0xE & $dirty;
                    Composer it2 = $composer;
                    String genre = (String)this.$items.get(it2);
                    $composer2.startReplaceGroup(-926691831);
                    String string2 = GenreUtilsKt.genreDisplayName(genre);
                    TextStyle textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getLabelSmall(), (long)0L, (long)this.$genreTextSize$inlined, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
                    long l = Color.Companion.getWhite-0d7_KjU();
                    Object object2 = (Modifier)Modifier.Companion;
                    boolean bl = this.$onGenreClick$inlined != null;
                    Object v2 = null;
                    Object v3 = null;
                    Object v4 = null;
                    void var6_13 = $composer2;
                    boolean invalid$iv = $composer2.changed((Object)this.$onGenreClick$inlined) | (($changed2 & 0x70 ^ 0x30) > 32 && $composer2.changed((Object)genre) || ($changed2 & 0x30) == 32);
                    Object it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        void var1_3;
                        invalid$iv = bl;
                        it$iv = object2;
                        var3_7 = (Function0)new Function0<Unit>((Function1<? super String, Unit>)this.$onGenreClick$inlined, (String)var3_7){
                            private /* synthetic */ Function1<String, Unit> $onGenreClick;
                            private /* synthetic */ String $genre;
                            {
                                void var2_2;
                                void var1_1;
                                this.$onGenreClick = var1_1;
                                this.$genre = var2_2;
                            }

                            private void invoke() {
                                Function1<String, Unit> function1 = this.$onGenreClick;
                                if (function1 != null) {
                                    function1.invoke((Object)this.$genre);
                                    return;
                                }
                            }
                        };
                        object2 = it$iv;
                        bl = invalid$iv;
                        v2 = null;
                        v3 = null;
                        v4 = null;
                        Function0 value$iv = var3_7;
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        object = var1_3;
                    } else {
                        object = it$iv;
                    }
                    Function0 function0 = (Function0)object;
                    function0 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)ClickableKt.clickable-oSLSa3U$default((Modifier)object2, (boolean)bl, v2, v3, v4, (Function0)function0, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)15))), (long)Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getSurface-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)8.0f), (float)Dp.constructor-impl((float)4.0f));
                    TextKt.Text-Nvy7gAk((String)string2, (Modifier)function0, (long)l, null, (long)this.$genreTextSize$inlined, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)384, (int)0, (int)131048);
                    var2_6.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        return;
                    }
                } else {
                    var3_7.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1850235095, startOffset=10027, endOffset=10375)
    private static final Unit AnimeBanner$lambda$0$2$2$0$0(String $langName, long $genreTextSize, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var1_1;
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1850235095, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBanner.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AnimeBanner.kt:241)");
            }
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f), (float)Dp.constructor-impl((float)3.0f));
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier, (long)l, null, (long)var1_1, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)432, (int)0, (int)262120);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var3_2;
            var3_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeBanner$lambda$1(Anime $anime, List $languages, Function0 $onBack, Function0 $onPlayClick, Function1 $onGenreClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        block67: {
            void var3_3;
            void var2_2;
            void var1_1;
            Anime anime;
            Function1 function1;
            Modifier modifier;
            Composer composer;
            int n;
            int n2;
            block66: {
                block60: {
                    Modifier modifier2;
                    Composer composer2;
                    block65: {
                        Modifier modifier3;
                        block63: {
                            Modifier modifier4;
                            Object object;
                            Object object2;
                            Modifier modifier5;
                            Object object3;
                            ImageRequest.Builder builder;
                            Function0 function0;
                            Object object4;
                            Alignment alignment;
                            Modifier modifier6;
                            long l;
                            long l2;
                            long l3;
                            long l4;
                            int n3;
                            block62: {
                                block61: {
                                    block59: {
                                        int n4;
                                        int n5;
                                        block58: {
                                            block57: {
                                                block56: {
                                                    int n6;
                                                    int n7;
                                                    block55: {
                                                        block54: {
                                                            n2 = $$default;
                                                            n = RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1));
                                                            composer = $composer;
                                                            modifier = $modifier;
                                                            function1 = $onGenreClick;
                                                            anime = $anime;
                                                            Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
                                                            Intrinsics.checkNotNullParameter((Object)var1_1, (String)"languages");
                                                            Intrinsics.checkNotNullParameter((Object)var2_2, (String)"onBack");
                                                            Intrinsics.checkNotNullParameter((Object)var3_3, (String)"onPlayClick");
                                                            composer = composer.startRestartGroup(-1223313456);
                                                            n3 = n;
                                                            if ((n & 6) == 0) {
                                                                n3 |= ((n & 8) == 0 ? composer.changed((Object)anime) : composer.changedInstance((Object)anime)) ? 4 : 2;
                                                            }
                                                            if ((n & 0x30) == 0) {
                                                                n3 |= ((n & 0x40) == 0 ? composer.changed((Object)var1_1) : composer.changedInstance((Object)var1_1)) ? 32 : 16;
                                                            }
                                                            if ((n & 0x180) == 0) {
                                                                n3 |= composer.changedInstance((Object)var2_2) ? 256 : 128;
                                                            }
                                                            if ((n & 0xC00) == 0) {
                                                                n3 |= composer.changedInstance((Object)var3_3) ? 2048 : 1024;
                                                            }
                                                            if ((n2 & 0x10) == 0) break block54;
                                                            n7 = n3;
                                                            n6 = 24576;
                                                            break block55;
                                                        }
                                                        if ((n & 0x6000) != 0) break block56;
                                                        n7 = n3;
                                                        n6 = composer.changedInstance((Object)function1) ? 16384 : 8192;
                                                    }
                                                    n3 = n7 | n6;
                                                }
                                                if ((n2 & 0x20) == 0) break block57;
                                                n5 = n3;
                                                n4 = 196608;
                                                break block58;
                                            }
                                            if ((n & 0x30000) != 0) break block59;
                                            n5 = n3;
                                            n4 = composer.changed((Object)modifier) ? 131072 : 65536;
                                        }
                                        n3 = n5 | n4;
                                    }
                                    if (!composer.shouldExecute((n3 & 0x12493) != 74898, n3 & 1)) break block60;
                                    if ((n2 & 0x10) != 0) {
                                        function1 = null;
                                    }
                                    if ((n2 & 0x20) != 0) {
                                        modifier = (Modifier)Modifier.Companion;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-1223313456, (int)n3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeBanner (AnimeBanner.kt:69)");
                                    }
                                    float f = Dimens.INSTANCE.bannerHeight-chRvn1I(composer, 6);
                                    l4 = Dimens.INSTANCE.cardTitleSize-5XXgJZs(composer, 6);
                                    l3 = Dimens.INSTANCE.sectionTitleSize-5XXgJZs(composer, 6);
                                    l2 = Dimens.INSTANCE.subtitleTextSize-5XXgJZs(composer, 6);
                                    l = Dimens.INSTANCE.overviewTextSize-5XXgJZs(composer, 6);
                                    modifier6 = SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)f);
                                    composer2 = composer;
                                    alignment = Alignment.Companion.getTopStart();
                                    alignment = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
                                    int n8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)composer2, (int)0));
                                    object4 = composer2.getCurrentCompositionLocalMap();
                                    modifier6 = ComposedModifierKt.materializeModifier((Composer)composer2, (Modifier)modifier6);
                                    function0 = ComposeUiNode.Companion.getConstructor();
                                    if (!(composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(function0);
                                    } else {
                                        composer2.useNode();
                                    }
                                    function0 = Updater.constructor-impl((Composer)composer2);
                                    Updater.set-impl((Composer)function0, (Object)alignment, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                                    Updater.set-impl((Composer)function0, (Object)object4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                    Updater.set-impl((Composer)function0, (Object)n8, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                                    Updater.reconcile-impl((Composer)function0, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                                    Updater.set-impl((Composer)function0, (Object)modifier6, (Function2)ComposeUiNode.Companion.getSetModifier());
                                    modifier6 = composer2;
                                    alignment = (BoxScope)BoxScopeInstance.INSTANCE;
                                    modifier2 = (CompositionLocal)LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                                    object4 = modifier6;
                                    modifier2 = object4.consume((CompositionLocal)modifier2);
                                    modifier2 = (PlatformContext)modifier2;
                                    builder = new ImageRequest.Builder((PlatformContext)modifier2);
                                    object3 = anime.getBanner();
                                    if (object3 == null) break block61;
                                    modifier2 = object3;
                                    object4 = builder;
                                    String string2 = "https://image.tmdb.org/t/p/w780" + (String)modifier2;
                                    builder = object4;
                                    object3 = string2;
                                    if (string2 != null) break block62;
                                }
                                String string3 = anime.getPoster();
                                if (string3 != null) {
                                    modifier2 = string3;
                                    object4 = builder;
                                    object3 = "https://image.tmdb.org/t/p/w780" + (String)modifier2;
                                    builder = object4;
                                } else {
                                    object3 = null;
                                }
                            }
                            modifier2 = ImageRequestsKt.crossfade((ImageRequest.Builder)builder.data(object3), (boolean)false).build();
                            object4 = anime.getName();
                            function0 = ContentScale.Companion.getCrop();
                            Modifier modifier7 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                            SingletonAsyncImageKt.AsyncImage-10Xjiaw((Object)modifier2, (String)object4, (Modifier)modifier7, null, null, null, (ContentScale)function0, (float)0.0f, null, (int)0, (boolean)false, (Composer)modifier6, (int)0x180180, (int)0, (int)1976);
                            Modifier modifier8 = new Color[2];
                            modifier2 = modifier8;
                            modifier8[0] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
                            modifier2[1] = Color.box-impl((long)Color.Companion.getBlack-0d7_KjU());
                            BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])modifier2), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (long)ColorKt.Color((int)0x55000000), null, (int)2, null), (Composer)modifier6, (int)6);
                            IconButtonKt.IconButton((Function0)var2_2, (Modifier)alignment.align(PaddingKt.padding-3ABfNKs((Modifier)WindowInsetsPadding_skikoKt.statusBarsPadding((Modifier)((Modifier)Modifier.Companion)), (float)Dp.constructor-impl((float)8.0f)), Alignment.Companion.getTopStart()), (boolean)false, null, null, null, ComposableSingletons$AnimeBannerKt.INSTANCE.getLambda$-1475402636$KawaiiAnimesKMP_composeApp(), (Composer)modifier6, (int)(0x180000 | 0xE & n3 >> 6), (int)60);
                            SurfaceKt.Surface-o_FOJdg((Function0)var3_3, (Modifier)alignment.align((Modifier)Modifier.Companion, Alignment.Companion.getCenter()), (boolean)false, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.62f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)Color.Companion.getWhite-0d7_KjU(), (float)0.0f, (float)0.0f, null, null, ComposableSingletons$AnimeBannerKt.INSTANCE.getLambda$2003153249$KawaiiAnimesKMP_composeApp(), (Composer)modifier6, (int)(0x36000 | 0xE & n3 >> 9), (int)6, (int)964);
                            modifier2 = PaddingKt.padding-VpY3zN4((Modifier)alignment.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomStart()), (float)Dimens.INSTANCE.contentPadding-chRvn1I((Composer)modifier6, 6), (float)Dp.constructor-impl((float)12.0f));
                            modifier7 = modifier6;
                            object4 = Arrangement.INSTANCE.getTop();
                            function0 = Alignment.Companion.getStart();
                            modifier6 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)object4, (Alignment.Horizontal)function0, (Composer)modifier7, (int)0);
                            alignment = modifier2;
                            modifier2 = modifier7;
                            int n9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)modifier2, (int)0));
                            function0 = modifier2.getCurrentCompositionLocalMap();
                            alignment = ComposedModifierKt.materializeModifier((Composer)modifier2, (Modifier)alignment);
                            modifier7 = ComposeUiNode.Companion.getConstructor();
                            if (!(modifier2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            modifier2.startReusableNode();
                            if (modifier2.getInserting()) {
                                modifier2.createNode((Function0)modifier7);
                            } else {
                                modifier2.useNode();
                            }
                            modifier7 = Updater.constructor-impl((Composer)modifier2);
                            Updater.set-impl((Composer)modifier7, (Object)modifier6, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl((Composer)modifier7, (Object)function0, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Updater.set-impl((Composer)modifier7, (Object)n9, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                            Updater.reconcile-impl((Composer)modifier7, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                            Updater.set-impl((Composer)modifier7, (Object)alignment, (Function2)ComposeUiNode.Companion.getSetModifier());
                            modifier3 = modifier6 = modifier2;
                            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                            Object object5 = Alignment.Companion.getCenterVertically();
                            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                            Alignment.Vertical vertical = object5;
                            Modifier modifier9 = modifier3;
                            Modifier modifier10 = (Modifier)Modifier.Companion;
                            MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal, (Alignment.Vertical)vertical, (Composer)modifier9, (int)54);
                            Modifier modifier11 = modifier10;
                            MeasurePolicy measurePolicy2 = measurePolicy;
                            Modifier modifier12 = modifier9;
                            int n10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)modifier12, (int)0));
                            CompositionLocalMap compositionLocalMap = modifier12.getCurrentCompositionLocalMap();
                            Modifier modifier13 = ComposedModifierKt.materializeModifier((Composer)modifier12, (Modifier)modifier11);
                            Function0 function02 = ComposeUiNode.Companion.getConstructor();
                            Modifier modifier14 = modifier12;
                            if (!(modifier14.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            modifier14.startReusableNode();
                            if (modifier14.getInserting()) {
                                modifier14.createNode(function02);
                            } else {
                                modifier14.useNode();
                            }
                            Composer composer3 = Updater.constructor-impl((Composer)modifier14);
                            Updater.set-impl((Composer)composer3, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl((Composer)composer3, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Updater.set-impl((Composer)composer3, (Object)n10, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                            Updater.reconcile-impl((Composer)composer3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                            Updater.set-impl((Composer)composer3, (Object)modifier13, (Function2)ComposeUiNode.Companion.getSetModifier());
                            Modifier modifier15 = modifier5 = modifier14;
                            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
                            TextKt.Text-Nvy7gAk((String)AnimeFunctionsKt.getTypeAnime(anime.getType()), null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)modifier15, 6).getError-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)modifier15, 6).getHeadlineMedium(), (long)0L, (long)l3, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null), (Composer)modifier15, (int)0, (int)0, (int)131066);
                            String string4 = anime.getAired();
                            Object object6 = string4 != null ? StringsKt.take((String)string4, (int)4) : null;
                            if (object6 == null) {
                                modifier15.startReplaceGroup(2032410251);
                                modifier15.endReplaceGroup();
                            } else {
                                modifier15.startReplaceGroup(2032410252);
                                String string5 = object6;
                                object2 = MaterialTheme.INSTANCE.getTypography((Composer)modifier15, 6).getTitleSmall();
                                long l5 = Color.Companion.getWhite-0d7_KjU();
                                TextKt.Text-Nvy7gAk((String)string5, null, (long)l5, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)object2, (Composer)modifier15, (int)384, (int)0, (int)131066);
                                modifier15.endReplaceGroup();
                            }
                            modifier14.endNode();
                            object5 = anime.getName();
                            TextStyle textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)modifier3, 6).getTitleLarge(), (long)0L, (long)l4, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
                            int n11 = TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8();
                            long l6 = Color.Companion.getWhite-0d7_KjU();
                            TextKt.Text-Nvy7gAk((String)object5, null, (long)l6, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)n11, (boolean)false, (int)1, (int)0, null, (TextStyle)textStyle, (Composer)modifier3, (int)384, (int)28032, (int)102394);
                            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)6.0f)), (Composer)modifier3, (int)6);
                            if (!((Collection)anime.getGenres()).isEmpty()) {
                                Object object7;
                                modifier3.startReplaceGroup(-1833188483);
                                object5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
                                Modifier modifier16 = PaddingKt.padding-qDBjuR0$default((Modifier)FocusableKt.focusable$default((Modifier)((Modifier)Modifier.Companion), (boolean)false, null, (int)3, null), (float)0.0f, (float)Dp.constructor-impl((float)10.0f), (float)0.0f, (float)0.0f, (int)13, null);
                                Object v11 = null;
                                Object v12 = null;
                                boolean bl = false;
                                Arrangement.Horizontal horizontal2 = (Arrangement.Horizontal)object5;
                                Object v15 = null;
                                Object v16 = null;
                                boolean bl2 = false;
                                Object v18 = null;
                                Object v19 = null;
                                horizontal = modifier3;
                                boolean bl3 = ((n3 & 0xE) == 4 || (n3 & 8) != 0 && composer.changedInstance((Object)anime)) | composer.changed(l2) | (n3 & 0xE000) == 16384;
                                object = horizontal.rememberedValue();
                                if (bl3 || object == Composer.Companion.getEmpty()) {
                                    Arrangement.Horizontal horizontal3 = horizontal2;
                                    Modifier modifier17 = modifier16;
                                    Function1 function12 = arg_0 -> AnimeBannerKt.AnimeBanner$lambda$0$2$1$0(anime, l2, function1, arg_0);
                                    modifier16 = modifier17;
                                    v11 = null;
                                    v12 = null;
                                    bl = false;
                                    horizontal2 = horizontal3;
                                    v15 = null;
                                    v16 = null;
                                    bl2 = false;
                                    v18 = null;
                                    v19 = null;
                                    modifier11 = function12;
                                    horizontal.updateRememberedValue((Object)modifier11);
                                    object7 = modifier11;
                                } else {
                                    object7 = object;
                                }
                                Function1 function13 = (Function1)object7;
                                LazyDslKt.LazyRow((Modifier)modifier16, v11, v12, (boolean)bl, (Arrangement.Horizontal)horizontal2, v15, v16, (boolean)bl2, v18, v19, (Function1)function13, (Composer)modifier3, (int)24582, (int)0, (int)1006);
                                modifier3.endReplaceGroup();
                            } else {
                                modifier3.startReplaceGroup(-1831951242);
                                modifier3.endReplaceGroup();
                            }
                            if (!(!((Collection)var1_1).isEmpty())) break block63;
                            modifier3.startReplaceGroup(-1831782509);
                            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)6.0f)), (Composer)modifier3, (int)6);
                            textStyle = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
                            Alignment.Vertical vertical2 = Alignment.Companion.getCenterVertically();
                            horizontal = modifier3;
                            object5 = (Modifier)Modifier.Companion;
                            object = RowKt.rowMeasurePolicy((Arrangement.Horizontal)textStyle, (Alignment.Vertical)vertical2, (Composer)horizontal, (int)54);
                            Object object8 = object5;
                            measurePolicy = object;
                            modifier11 = horizontal;
                            int n12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)modifier11, (int)0));
                            CompositionLocalMap compositionLocalMap2 = modifier11.getCurrentCompositionLocalMap();
                            Modifier modifier18 = ComposedModifierKt.materializeModifier((Composer)modifier11, (Modifier)object8);
                            compositionLocalMap = ComposeUiNode.Companion.getConstructor();
                            modifier13 = modifier11;
                            if (!(modifier13.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            modifier13.startReusableNode();
                            if (modifier13.getInserting()) {
                                modifier13.createNode((Function0)compositionLocalMap);
                            } else {
                                modifier13.useNode();
                            }
                            Composer composer4 = Updater.constructor-impl((Composer)modifier13);
                            Updater.set-impl((Composer)composer4, (Object)measurePolicy, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl((Composer)composer4, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Updater.set-impl((Composer)composer4, (Object)n12, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                            Updater.reconcile-impl((Composer)composer4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                            Updater.set-impl((Composer)composer4, (Object)modifier18, (Function2)ComposeUiNode.Companion.getSetModifier());
                            Modifier modifier19 = modifier4 = modifier13;
                            RowScope cfr_ignored_2 = (RowScope)RowScopeInstance.INSTANCE;
                            long l7 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                            TextKt.Text-Nvy7gAk((String)"Idiomas:", null, (long)l7, null, (long)l, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)modifier19, (int)390, (int)0, (int)262122);
                            modifier19.startReplaceGroup(-1531433913);
                            object6 = (Iterable)var1_1;
                            Iterator iterator = object6.iterator();
                            while (iterator.hasNext()) {
                                String string6;
                                object2 = iterator.next();
                                String string7 = string6 = (String)object2;
                                int n13 = -1;
                                switch (string6.hashCode()) {
                                    case 48: {
                                        if (string7.equals("0")) {
                                            n13 = 1;
                                        }
                                        break;
                                    }
                                    case 49: {
                                        if (string7.equals("1")) {
                                            n13 = 2;
                                        }
                                        break;
                                    }
                                    case 50: {
                                        if (string7.equals("2")) {
                                            n13 = 3;
                                        }
                                        break;
                                    }
                                }
                                String string8 = switch (n13) {
                                    case 1 -> "Subtitulado";
                                    case 2 -> "Latino";
                                    case 3 -> "Castellano";
                                    default -> string6;
                                };
                                SurfaceKt.Surface-T9BRK9s(null, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)15)), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)modifier19, 6).getError-0d7_KjU(), (long)0L, (float)0.0f, (float)0.0f, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1850235095, (boolean)true, (arg_0, arg_1) -> AnimeBannerKt.AnimeBanner$lambda$0$2$2$0$0(string8, l2, arg_0, arg_1), (Composer)modifier19, (int)54)), (Composer)modifier19, (int)0xC00000, (int)121);
                            }
                            modifier19.endReplaceGroup();
                            modifier13.endNode();
                            modifier3.endReplaceGroup();
                            break block65;
                        }
                        modifier3.startReplaceGroup(-1830488042);
                        modifier3.endReplaceGroup();
                    }
                    modifier2.endNode();
                    composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        // empty if block
                    }
                    break block66;
                }
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block67;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeBannerKt.AnimeBanner$lambda$1(anime, (List)var1_1, (Function0)var2_2, (Function0)var3_3, function1, modifier, n, n2, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }
}

