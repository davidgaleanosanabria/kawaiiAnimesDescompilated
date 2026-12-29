/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.ProvidableCompositionLocal
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.painter.ColorPainter
 *  androidx.compose.ui.graphics.painter.Painter
 *  androidx.compose.ui.layout.ContentScale
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.unit.Density
 *  coil3.PlatformContext
 *  coil3.compose.LocalPlatformContext_nonAndroidKt
 *  coil3.compose.SingletonAsyncImageKt
 *  coil3.request.ImageRequest
 *  coil3.request.ImageRequest$Builder
 *  coil3.request.ImageRequests_nonAndroidKt
 *  coil3.size.Size
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.math.MathKt
 *  kotlin.ranges.RangesKt
 *  org.jetbrains.compose.resources.DrawableResource
 *  org.jetbrains.compose.resources.ImageResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.ColorPainter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import coil3.PlatformContext;
import coil3.compose.LocalPlatformContext_nonAndroidKt;
import coil3.compose.SingletonAsyncImageKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_nonAndroidKt;
import coil3.size.Size;
import kawaiianimeskmp.composeapp.generated.resources.Drawable0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001aE\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0007b\u0002\b\u0011\u00a2\u0006\u0002\u0010\u0010\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"LocalNeutralImagePlaceholder", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalNeutralImagePlaceholder", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "NeutralLoadingPainter", "Landroidx/compose/ui/graphics/painter/ColorPainter;", "AnimeImage", "", "imageUrl", "", "contentDescription", "modifier", "Landroidx/compose/ui/Modifier;", "isVertical", "imageSize", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nImagePlaceholder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImagePlaceholder.kt\ncom/darkdeveloper/kawaiianimes/ui/components/ImagePlaceholderKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n75#2:72\n75#2:73\n75#2:74\n1#3:75\n*S KotlinDebug\n*F\n+ 1 ImagePlaceholder.kt\ncom/darkdeveloper/kawaiianimes/ui/components/ImagePlaceholderKt\n*L\n42#1:72\n43#1:73\n44#1:74\n*E\n"})
public final class ImagePlaceholderKt {
    private static final ProvidableCompositionLocal<Boolean> LocalNeutralImagePlaceholder = CompositionLocalKt.staticCompositionLocalOf(ImagePlaceholderKt::LocalNeutralImagePlaceholder$lambda$0);
    private static final ColorPainter NeutralLoadingPainter = new ColorPainter(ColorKt.Color((long)0xFF16161FL), null);

    private static ProvidableCompositionLocal<Boolean> getLocalNeutralImagePlaceholder() {
        return LocalNeutralImagePlaceholder;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-700396517, startOffset=1182, endOffset=2302)
    public static final void AnimeImage(String imageUrl, String contentDescription, Modifier modifier, boolean isVertical, String imageSize, Composer $composer, int $changed, int n) {
        int $dirty;
        block37: {
            int n2;
            int n3;
            block36: {
                block35: {
                    block34: {
                        int n4;
                        int n5;
                        block33: {
                            block32: {
                                block31: {
                                    int n6;
                                    int n7;
                                    block30: {
                                        block29: {
                                            $composer = $composer.startRestartGroup(-700396517);
                                            $dirty = $changed;
                                            if (($changed & 6) == 0) {
                                                $dirty |= $composer.changed((Object)imageUrl) ? 4 : 2;
                                            }
                                            if (($changed & 0x30) == 0) {
                                                $dirty |= $composer.changed((Object)contentDescription) ? 32 : 16;
                                            }
                                            if ((n & 4) == 0) break block29;
                                            n7 = $dirty;
                                            n6 = 384;
                                            break block30;
                                        }
                                        if (($changed & 0x180) != 0) break block31;
                                        n7 = $dirty;
                                        n6 = $composer.changed((Object)modifier) ? 256 : 128;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 8) == 0) break block32;
                                n5 = $dirty;
                                n4 = 3072;
                                break block33;
                            }
                            if (($changed & 0xC00) != 0) break block34;
                            n5 = $dirty;
                            n4 = $composer.changed(isVertical) ? 2048 : 1024;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x10) == 0) break block35;
                    n3 = $dirty;
                    n2 = 24576;
                    break block36;
                }
                if (($changed & 0x6000) != 0) break block37;
                n3 = $dirty;
                n2 = $composer.changed((Object)imageSize) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            ImageRequest.Builder builder;
            String string2;
            ImageRequest.Builder this_$iv22;
            Object this_$iv;
            Object this_$iv3;
            Painter painter;
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 8) != 0) {
                isVertical = true;
            }
            if ((n & 0x10) != 0) {
                imageSize = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-700396517, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.AnimeImage (ImagePlaceholder.kt:35)");
            }
            if (isVertical) {
                $composer.startReplaceGroup(-561301720);
                var10_9 = ImageResourcesKt.painterResource((DrawableResource)Drawable0_commonMainKt.getNo_image_vertical(Res.drawable.INSTANCE), (Composer)$composer, (int)0);
                $composer.endReplaceGroup();
                painter = var10_9;
            } else {
                $composer.startReplaceGroup(-561233210);
                var10_9 = ImageResourcesKt.painterResource((DrawableResource)Drawable0_commonMainKt.getNo_image_horizontal(Res.drawable.INSTANCE), (Composer)$composer, (int)0);
                $composer.endReplaceGroup();
                painter = var10_9;
            }
            Painter placeholder = painter;
            CompositionLocal compositionLocal = (CompositionLocal)LocalNeutralImagePlaceholder;
            Composer composer = $composer;
            this_$iv3 = composer.consume((CompositionLocal)this_$iv3);
            Painter loadingPlaceholder = (Boolean)this_$iv3 != false ? (Painter)NeutralLoadingPainter : placeholder;
            composer = (CompositionLocal)LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
            Composer composer2 = $composer;
            this_$iv3 = composer2.consume((CompositionLocal)this_$iv);
            Object context = (PlatformContext)this_$iv3;
            composer2 = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
            this_$iv = $composer;
            this_$iv = this_$iv.consume((CompositionLocal)this_$iv22);
            float density = ((Density)this_$iv).getDensity();
            ImageRequest.Builder builder2 = new ImageRequest.Builder(context);
            String string3 = imageUrl;
            if (string3 != null) {
                void it;
                context = string3;
                this_$iv22 = builder2;
                String string4 = imageSize;
                if (string4 == null) {
                    boolean bl = isVertical;
                    string4 = bl ? "https://image.tmdb.org/t/p/w342" : "https://image.tmdb.org/t/p/w300";
                }
                string2 = string4 + (String)it;
                builder2 = this_$iv22;
            } else {
                string2 = null;
            }
            float this_$iv22 = density;
            int n8 = imageSize != null ? 1 : 0;
            boolean bl = isVertical;
            ImageRequest.Builder builder3 = builder2.data(string2);
            Intrinsics.checkNotNullParameter((Object)builder3, (String)"builder");
            if (n8 != 0) {
                builder = builder3.size(Size.ORIGINAL);
            } else {
                float f = bl ? 190.0f : 300.0f;
                float f2 = bl ? 0.66f : 1.6f;
                n8 = RangesKt.coerceAtLeast((int)MathKt.roundToInt((float)(f * this_$iv22)), (int)1);
                int n9 = RangesKt.coerceAtLeast((int)MathKt.roundToInt((float)((float)n8 / f2)), (int)1);
                builder = builder3.size(n8, n9);
            }
            ImageRequest request2 = ImageRequests_nonAndroidKt.crossfade((ImageRequest.Builder)builder, (int)300).build();
            ContentScale contentScale = ContentScale.Companion.getCrop();
            SingletonAsyncImageKt.AsyncImage-x1rPTaM((Object)request2, (String)contentDescription, (Modifier)modifier, (Painter)loadingPlaceholder, (Painter)placeholder, null, null, null, null, null, (ContentScale)contentScale, (float)0.0f, null, (int)0, (boolean)false, (Composer)$composer, (int)(0x70 & $dirty | 0x380 & $dirty | Painter.$stable << 9 | Painter.$stable << 12), (int)6, (int)31712);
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
            String string5;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ImagePlaceholderKt.AnimeImage$lambda$1(string5, (String)var1_1, (Modifier)var2_2, (boolean)var3_3, imageSize, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final boolean LocalNeutralImagePlaceholder$lambda$0() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeImage$lambda$1(String $imageUrl, String $contentDescription, Modifier $modifier, boolean $isVertical, String $imageSize, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ImagePlaceholderKt.AnimeImage($imageUrl, (String)var1_1, (Modifier)var2_2, (boolean)var3_3, $imageSize, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

