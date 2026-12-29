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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.compose.resources.ImageResourcesKt;

/* JADX INFO: compiled from: ImagePlaceholder.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/ImagePlaceholderKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001aE\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0007b\u0002\b\u0011¢\u0006\u0002\u0010\u0010\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"LocalNeutralImagePlaceholder", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalNeutralImagePlaceholder", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "NeutralLoadingPainter", "Landroidx/compose/ui/graphics/painter/ColorPainter;", "AnimeImage", "", "imageUrl", "", "contentDescription", "modifier", "Landroidx/compose/ui/Modifier;", "isVertical", "imageSize", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nImagePlaceholder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImagePlaceholder.kt\ncom/darkdeveloper/kawaiianimes/ui/components/ImagePlaceholderKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n75#2:72\n75#2:73\n75#2:74\n1#3:75\n*S KotlinDebug\n*F\n+ 1 ImagePlaceholder.kt\ncom/darkdeveloper/kawaiianimes/ui/components/ImagePlaceholderKt\n*L\n42#1:72\n43#1:73\n44#1:74\n*E\n"})
public final class ImagePlaceholderKt {
    private static final ProvidableCompositionLocal<Boolean> LocalNeutralImagePlaceholder = CompositionLocalKt.staticCompositionLocalOf(ImagePlaceholderKt::LocalNeutralImagePlaceholder$lambda$0);
    private static final ColorPainter NeutralLoadingPainter = new ColorPainter(ColorKt.Color(4279637535L), (DefaultConstructorMarker) null);

    private static final Unit AnimeImage$lambda$1(String $imageUrl, String $contentDescription, Modifier $modifier, boolean $isVertical, String $imageSize, int $$changed, int $$default, Composer $composer, int $force) {
        AnimeImage($imageUrl, $contentDescription, $modifier, $isVertical, $imageSize, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static ProvidableCompositionLocal<Boolean> getLocalNeutralImagePlaceholder() {
        return LocalNeutralImagePlaceholder;
    }

    private static final boolean LocalNeutralImagePlaceholder$lambda$0() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02de  */
    /* JADX WARN: Code duplicated, block: B:104:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:107:0x0306 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00be  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00db  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:52:0x0100  */
    /* JADX WARN: Code duplicated, block: B:54:0x0107  */
    /* JADX WARN: Code duplicated, block: B:57:0x0116  */
    /* JADX WARN: Code duplicated, block: B:60:0x0120  */
    /* JADX WARN: Code duplicated, block: B:63:0x0129  */
    /* JADX WARN: Code duplicated, block: B:66:0x0137  */
    /* JADX WARN: Code duplicated, block: B:67:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x019c  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:78:0x0206  */
    /* JADX WARN: Code duplicated, block: B:79:0x020b  */
    /* JADX WARN: Code duplicated, block: B:81:0x021a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0225  */
    /* JADX WARN: Code duplicated, block: B:85:0x0229  */
    /* JADX WARN: Code duplicated, block: B:88:0x023f  */
    /* JADX WARN: Code duplicated, block: B:89:0x024a  */
    /* JADX WARN: Code duplicated, block: B:91:0x024f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0254  */
    /* JADX WARN: Code duplicated, block: B:95:0x025d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0262  */
    @FunctionKeyMeta(key = -700396517, startOffset = 1182, endOffset = 2302)
    @Composable
    public static final void AnimeImage(String imageUrl, String contentDescription, Modifier modifier, boolean isVertical, String imageSize, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Painter painter;
        Painter placeholder;
        CompositionLocal this_$iv;
        Painter painter2;
        float density;
        ImageRequest.Builder builder;
        String str;
        ImageRequest.Builder builderData;
        boolean z2;
        boolean z3;
        boolean z4;
        float f;
        float f2;
        ImageRequest.Builder size;
        String str2;
        Composer $composer2 = $composer.startRestartGroup(-700396517);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(imageUrl) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(contentDescription) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(isVertical)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                }
                if ((i & 16) != 0) {
                    if (($changed & 24576) == 0) {
                        i6 = $dirty;
                        if ($composer2.changed(imageSize)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                    }
                    if (($dirty & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            isVertical = true;
                        }
                        if ((i & 16) != 0) {
                            imageSize = null;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-700396517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeImage (ImagePlaceholder.kt:35)");
                        }
                        if (isVertical) {
                            $composer2.startReplaceGroup(-561301720);
                            Painter painterPainterResource = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_vertical(Res.drawable.INSTANCE), $composer2, 0);
                            $composer2.endReplaceGroup();
                            painter = painterPainterResource;
                        } else {
                            $composer2.startReplaceGroup(-561233210);
                            Painter painterPainterResource2 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_horizontal(Res.drawable.INSTANCE), $composer2, 0);
                            $composer2.endReplaceGroup();
                            painter = painterPainterResource2;
                        }
                        placeholder = painter;
                        this_$iv = LocalNeutralImagePlaceholder;
                        if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                            painter2 = (Painter) NeutralLoadingPainter;
                        } else {
                            painter2 = placeholder;
                        }
                        Painter loadingPlaceholder = painter2;
                        CompositionLocal this_$iv2 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                        PlatformContext context = (PlatformContext) $composer2.consume(this_$iv2);
                        CompositionLocal this_$iv3 = CompositionLocalsKt.getLocalDensity();
                        density = ((Density) $composer2.consume(this_$iv3)).getDensity();
                        builder = new ImageRequest.Builder(context);
                        if (imageUrl != null) {
                            str2 = imageSize;
                            if (str2 == null) {
                                if (isVertical) {
                                    str2 = "https://image.tmdb.org/t/p/w342";
                                } else {
                                    str2 = "https://image.tmdb.org/t/p/w300";
                                }
                            }
                            String str3 = str2 + imageUrl;
                            builder = builder;
                            str = str3;
                        } else {
                            str = null;
                        }
                        builderData = builder.data(str);
                        z2 = isVertical;
                        if (imageSize != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3;
                        Intrinsics.checkNotNullParameter(builderData, "builder");
                        if (z4) {
                            size = builderData.size(Size.ORIGINAL);
                        } else {
                            if (z2) {
                                f = 190.0f;
                            } else {
                                f = 300.0f;
                            }
                            float f3 = f;
                            if (z2) {
                                f2 = 0.66f;
                            } else {
                                f2 = 1.6f;
                            }
                            float f4 = f2;
                            int iCoerceAtLeast = RangesKt.coerceAtLeast(MathKt.roundToInt(f3 * density), 1);
                            size = builderData.size(iCoerceAtLeast, RangesKt.coerceAtLeast(MathKt.roundToInt(iCoerceAtLeast / f4), 1));
                        }
                        ImageRequest request = ImageRequests_nonAndroidKt.crossfade(size, 300).build();
                        SingletonAsyncImageKt.AsyncImage-x1rPTaM(request, contentDescription, modifier, loadingPlaceholder, placeholder, (Painter) null, (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, (112 & $dirty) | (896 & $dirty) | (Painter.$stable << 9) | (Painter.$stable << 12), 6, 31712);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier2 = modifier;
                        boolean z5 = isVertical;
                        String str4 = imageSize;
                        scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                            return AnimeImage$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 24576;
                $dirty = i6 | i7;
                if (($dirty & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        isVertical = true;
                    }
                    if ((i & 16) != 0) {
                        imageSize = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-700396517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeImage (ImagePlaceholder.kt:35)");
                    }
                    if (isVertical) {
                        $composer2.startReplaceGroup(-561301720);
                        Painter painterPainterResource3 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_vertical(Res.drawable.INSTANCE), $composer2, 0);
                        $composer2.endReplaceGroup();
                        painter = painterPainterResource3;
                    } else {
                        $composer2.startReplaceGroup(-561233210);
                        Painter painterPainterResource4 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_horizontal(Res.drawable.INSTANCE), $composer2, 0);
                        $composer2.endReplaceGroup();
                        painter = painterPainterResource4;
                    }
                    placeholder = painter;
                    this_$iv = LocalNeutralImagePlaceholder;
                    if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                        painter2 = (Painter) NeutralLoadingPainter;
                    } else {
                        painter2 = placeholder;
                    }
                    Painter loadingPlaceholder2 = painter2;
                    CompositionLocal this_$iv4 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                    PlatformContext context2 = (PlatformContext) $composer2.consume(this_$iv4);
                    CompositionLocal this_$iv5 = CompositionLocalsKt.getLocalDensity();
                    density = ((Density) $composer2.consume(this_$iv5)).getDensity();
                    builder = new ImageRequest.Builder(context2);
                    if (imageUrl != null) {
                        str2 = imageSize;
                        if (str2 == null) {
                            if (isVertical) {
                                str2 = "https://image.tmdb.org/t/p/w342";
                            } else {
                                str2 = "https://image.tmdb.org/t/p/w300";
                            }
                        }
                        String str5 = str2 + imageUrl;
                        builder = builder;
                        str = str5;
                    } else {
                        str = null;
                    }
                    builderData = builder.data(str);
                    z2 = isVertical;
                    if (imageSize != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3;
                    Intrinsics.checkNotNullParameter(builderData, "builder");
                    if (z4) {
                        size = builderData.size(Size.ORIGINAL);
                    } else {
                        if (z2) {
                            f = 190.0f;
                        } else {
                            f = 300.0f;
                        }
                        float f5 = f;
                        if (z2) {
                            f2 = 0.66f;
                        } else {
                            f2 = 1.6f;
                        }
                        float f6 = f2;
                        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(MathKt.roundToInt(f5 * density), 1);
                        size = builderData.size(iCoerceAtLeast2, RangesKt.coerceAtLeast(MathKt.roundToInt(iCoerceAtLeast2 / f6), 1));
                    }
                    ImageRequest request2 = ImageRequests_nonAndroidKt.crossfade(size, 300).build();
                    SingletonAsyncImageKt.AsyncImage-x1rPTaM(request2, contentDescription, modifier, loadingPlaceholder2, placeholder, (Painter) null, (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, (112 & $dirty) | (896 & $dirty) | (Painter.$stable << 9) | (Painter.$stable << 12), 6, 31712);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier3 = modifier;
                    boolean z6 = isVertical;
                    String str6 = imageSize;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return AnimeImage$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i4 = $dirty;
            i5 = 3072;
            $dirty = i4 | i5;
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(imageSize)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                }
                if (($dirty & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        isVertical = true;
                    }
                    if ((i & 16) != 0) {
                        imageSize = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-700396517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeImage (ImagePlaceholder.kt:35)");
                    }
                    if (isVertical) {
                        $composer2.startReplaceGroup(-561301720);
                        Painter painterPainterResource5 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_vertical(Res.drawable.INSTANCE), $composer2, 0);
                        $composer2.endReplaceGroup();
                        painter = painterPainterResource5;
                    } else {
                        $composer2.startReplaceGroup(-561233210);
                        Painter painterPainterResource6 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_horizontal(Res.drawable.INSTANCE), $composer2, 0);
                        $composer2.endReplaceGroup();
                        painter = painterPainterResource6;
                    }
                    placeholder = painter;
                    this_$iv = LocalNeutralImagePlaceholder;
                    if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                        painter2 = (Painter) NeutralLoadingPainter;
                    } else {
                        painter2 = placeholder;
                    }
                    Painter loadingPlaceholder3 = painter2;
                    CompositionLocal this_$iv6 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                    PlatformContext context3 = (PlatformContext) $composer2.consume(this_$iv6);
                    CompositionLocal this_$iv7 = CompositionLocalsKt.getLocalDensity();
                    density = ((Density) $composer2.consume(this_$iv7)).getDensity();
                    builder = new ImageRequest.Builder(context3);
                    if (imageUrl != null) {
                        str2 = imageSize;
                        if (str2 == null) {
                            if (isVertical) {
                                str2 = "https://image.tmdb.org/t/p/w342";
                            } else {
                                str2 = "https://image.tmdb.org/t/p/w300";
                            }
                        }
                        String str7 = str2 + imageUrl;
                        builder = builder;
                        str = str7;
                    } else {
                        str = null;
                    }
                    builderData = builder.data(str);
                    z2 = isVertical;
                    if (imageSize != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3;
                    Intrinsics.checkNotNullParameter(builderData, "builder");
                    if (z4) {
                        size = builderData.size(Size.ORIGINAL);
                    } else {
                        if (z2) {
                            f = 190.0f;
                        } else {
                            f = 300.0f;
                        }
                        float f7 = f;
                        if (z2) {
                            f2 = 0.66f;
                        } else {
                            f2 = 1.6f;
                        }
                        float f8 = f2;
                        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(MathKt.roundToInt(f7 * density), 1);
                        size = builderData.size(iCoerceAtLeast3, RangesKt.coerceAtLeast(MathKt.roundToInt(iCoerceAtLeast3 / f8), 1));
                    }
                    ImageRequest request3 = ImageRequests_nonAndroidKt.crossfade(size, 300).build();
                    SingletonAsyncImageKt.AsyncImage-x1rPTaM(request3, contentDescription, modifier, loadingPlaceholder3, placeholder, (Painter) null, (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, (112 & $dirty) | (896 & $dirty) | (Painter.$stable << 9) | (Painter.$stable << 12), 6, 31712);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier4 = modifier;
                    boolean z7 = isVertical;
                    String str8 = imageSize;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return AnimeImage$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i6 = $dirty;
            i7 = 24576;
            $dirty = i6 | i7;
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    isVertical = true;
                }
                if ((i & 16) != 0) {
                    imageSize = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-700396517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeImage (ImagePlaceholder.kt:35)");
                }
                if (isVertical) {
                    $composer2.startReplaceGroup(-561301720);
                    Painter painterPainterResource7 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_vertical(Res.drawable.INSTANCE), $composer2, 0);
                    $composer2.endReplaceGroup();
                    painter = painterPainterResource7;
                } else {
                    $composer2.startReplaceGroup(-561233210);
                    Painter painterPainterResource8 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_horizontal(Res.drawable.INSTANCE), $composer2, 0);
                    $composer2.endReplaceGroup();
                    painter = painterPainterResource8;
                }
                placeholder = painter;
                this_$iv = LocalNeutralImagePlaceholder;
                if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                    painter2 = (Painter) NeutralLoadingPainter;
                } else {
                    painter2 = placeholder;
                }
                Painter loadingPlaceholder4 = painter2;
                CompositionLocal this_$iv8 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                PlatformContext context4 = (PlatformContext) $composer2.consume(this_$iv8);
                CompositionLocal this_$iv9 = CompositionLocalsKt.getLocalDensity();
                density = ((Density) $composer2.consume(this_$iv9)).getDensity();
                builder = new ImageRequest.Builder(context4);
                if (imageUrl != null) {
                    str2 = imageSize;
                    if (str2 == null) {
                        if (isVertical) {
                            str2 = "https://image.tmdb.org/t/p/w342";
                        } else {
                            str2 = "https://image.tmdb.org/t/p/w300";
                        }
                    }
                    String str9 = str2 + imageUrl;
                    builder = builder;
                    str = str9;
                } else {
                    str = null;
                }
                builderData = builder.data(str);
                z2 = isVertical;
                if (imageSize != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3;
                Intrinsics.checkNotNullParameter(builderData, "builder");
                if (z4) {
                    size = builderData.size(Size.ORIGINAL);
                } else {
                    if (z2) {
                        f = 190.0f;
                    } else {
                        f = 300.0f;
                    }
                    float f9 = f;
                    if (z2) {
                        f2 = 0.66f;
                    } else {
                        f2 = 1.6f;
                    }
                    float f10 = f2;
                    int iCoerceAtLeast4 = RangesKt.coerceAtLeast(MathKt.roundToInt(f9 * density), 1);
                    size = builderData.size(iCoerceAtLeast4, RangesKt.coerceAtLeast(MathKt.roundToInt(iCoerceAtLeast4 / f10), 1));
                }
                ImageRequest request4 = ImageRequests_nonAndroidKt.crossfade(size, 300).build();
                SingletonAsyncImageKt.AsyncImage-x1rPTaM(request4, contentDescription, modifier, loadingPlaceholder4, placeholder, (Painter) null, (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, (112 & $dirty) | (896 & $dirty) | (Painter.$stable << 9) | (Painter.$stable << 12), 6, 31712);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier5 = modifier;
                boolean z8 = isVertical;
                String str10 = imageSize;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return AnimeImage$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if ((i & 8) != 0) {
            if (($changed & 3072) == 0) {
                i4 = $dirty;
                if ($composer2.changed(isVertical)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(imageSize)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                }
                if (($dirty & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        isVertical = true;
                    }
                    if ((i & 16) != 0) {
                        imageSize = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-700396517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeImage (ImagePlaceholder.kt:35)");
                    }
                    if (isVertical) {
                        $composer2.startReplaceGroup(-561301720);
                        Painter painterPainterResource9 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_vertical(Res.drawable.INSTANCE), $composer2, 0);
                        $composer2.endReplaceGroup();
                        painter = painterPainterResource9;
                    } else {
                        $composer2.startReplaceGroup(-561233210);
                        Painter painterPainterResource10 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_horizontal(Res.drawable.INSTANCE), $composer2, 0);
                        $composer2.endReplaceGroup();
                        painter = painterPainterResource10;
                    }
                    placeholder = painter;
                    this_$iv = LocalNeutralImagePlaceholder;
                    if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                        painter2 = (Painter) NeutralLoadingPainter;
                    } else {
                        painter2 = placeholder;
                    }
                    Painter loadingPlaceholder5 = painter2;
                    CompositionLocal this_$iv10 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                    PlatformContext context5 = (PlatformContext) $composer2.consume(this_$iv10);
                    CompositionLocal this_$iv11 = CompositionLocalsKt.getLocalDensity();
                    density = ((Density) $composer2.consume(this_$iv11)).getDensity();
                    builder = new ImageRequest.Builder(context5);
                    if (imageUrl != null) {
                        str2 = imageSize;
                        if (str2 == null) {
                            if (isVertical) {
                                str2 = "https://image.tmdb.org/t/p/w342";
                            } else {
                                str2 = "https://image.tmdb.org/t/p/w300";
                            }
                        }
                        String str11 = str2 + imageUrl;
                        builder = builder;
                        str = str11;
                    } else {
                        str = null;
                    }
                    builderData = builder.data(str);
                    z2 = isVertical;
                    if (imageSize != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3;
                    Intrinsics.checkNotNullParameter(builderData, "builder");
                    if (z4) {
                        size = builderData.size(Size.ORIGINAL);
                    } else {
                        if (z2) {
                            f = 190.0f;
                        } else {
                            f = 300.0f;
                        }
                        float f11 = f;
                        if (z2) {
                            f2 = 0.66f;
                        } else {
                            f2 = 1.6f;
                        }
                        float f12 = f2;
                        int iCoerceAtLeast5 = RangesKt.coerceAtLeast(MathKt.roundToInt(f11 * density), 1);
                        size = builderData.size(iCoerceAtLeast5, RangesKt.coerceAtLeast(MathKt.roundToInt(iCoerceAtLeast5 / f12), 1));
                    }
                    ImageRequest request5 = ImageRequests_nonAndroidKt.crossfade(size, 300).build();
                    SingletonAsyncImageKt.AsyncImage-x1rPTaM(request5, contentDescription, modifier, loadingPlaceholder5, placeholder, (Painter) null, (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, (112 & $dirty) | (896 & $dirty) | (Painter.$stable << 9) | (Painter.$stable << 12), 6, 31712);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier6 = modifier;
                    boolean z9 = isVertical;
                    String str12 = imageSize;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return AnimeImage$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i6 = $dirty;
            i7 = 24576;
            $dirty = i6 | i7;
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    isVertical = true;
                }
                if ((i & 16) != 0) {
                    imageSize = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-700396517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeImage (ImagePlaceholder.kt:35)");
                }
                if (isVertical) {
                    $composer2.startReplaceGroup(-561301720);
                    Painter painterPainterResource11 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_vertical(Res.drawable.INSTANCE), $composer2, 0);
                    $composer2.endReplaceGroup();
                    painter = painterPainterResource11;
                } else {
                    $composer2.startReplaceGroup(-561233210);
                    Painter painterPainterResource12 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_horizontal(Res.drawable.INSTANCE), $composer2, 0);
                    $composer2.endReplaceGroup();
                    painter = painterPainterResource12;
                }
                placeholder = painter;
                this_$iv = LocalNeutralImagePlaceholder;
                if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                    painter2 = (Painter) NeutralLoadingPainter;
                } else {
                    painter2 = placeholder;
                }
                Painter loadingPlaceholder6 = painter2;
                CompositionLocal this_$iv12 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                PlatformContext context6 = (PlatformContext) $composer2.consume(this_$iv12);
                CompositionLocal this_$iv13 = CompositionLocalsKt.getLocalDensity();
                density = ((Density) $composer2.consume(this_$iv13)).getDensity();
                builder = new ImageRequest.Builder(context6);
                if (imageUrl != null) {
                    str2 = imageSize;
                    if (str2 == null) {
                        if (isVertical) {
                            str2 = "https://image.tmdb.org/t/p/w342";
                        } else {
                            str2 = "https://image.tmdb.org/t/p/w300";
                        }
                    }
                    String str13 = str2 + imageUrl;
                    builder = builder;
                    str = str13;
                } else {
                    str = null;
                }
                builderData = builder.data(str);
                z2 = isVertical;
                if (imageSize != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3;
                Intrinsics.checkNotNullParameter(builderData, "builder");
                if (z4) {
                    size = builderData.size(Size.ORIGINAL);
                } else {
                    if (z2) {
                        f = 190.0f;
                    } else {
                        f = 300.0f;
                    }
                    float f13 = f;
                    if (z2) {
                        f2 = 0.66f;
                    } else {
                        f2 = 1.6f;
                    }
                    float f14 = f2;
                    int iCoerceAtLeast6 = RangesKt.coerceAtLeast(MathKt.roundToInt(f13 * density), 1);
                    size = builderData.size(iCoerceAtLeast6, RangesKt.coerceAtLeast(MathKt.roundToInt(iCoerceAtLeast6 / f14), 1));
                }
                ImageRequest request6 = ImageRequests_nonAndroidKt.crossfade(size, 300).build();
                SingletonAsyncImageKt.AsyncImage-x1rPTaM(request6, contentDescription, modifier, loadingPlaceholder6, placeholder, (Painter) null, (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, (112 & $dirty) | (896 & $dirty) | (Painter.$stable << 9) | (Painter.$stable << 12), 6, 31712);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier7 = modifier;
                boolean z10 = isVertical;
                String str14 = imageSize;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return AnimeImage$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i4 = $dirty;
        i5 = 3072;
        $dirty = i4 | i5;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i6 = $dirty;
                if ($composer2.changed(imageSize)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    isVertical = true;
                }
                if ((i & 16) != 0) {
                    imageSize = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-700396517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeImage (ImagePlaceholder.kt:35)");
                }
                if (isVertical) {
                    $composer2.startReplaceGroup(-561301720);
                    Painter painterPainterResource13 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_vertical(Res.drawable.INSTANCE), $composer2, 0);
                    $composer2.endReplaceGroup();
                    painter = painterPainterResource13;
                } else {
                    $composer2.startReplaceGroup(-561233210);
                    Painter painterPainterResource14 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_horizontal(Res.drawable.INSTANCE), $composer2, 0);
                    $composer2.endReplaceGroup();
                    painter = painterPainterResource14;
                }
                placeholder = painter;
                this_$iv = LocalNeutralImagePlaceholder;
                if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                    painter2 = (Painter) NeutralLoadingPainter;
                } else {
                    painter2 = placeholder;
                }
                Painter loadingPlaceholder7 = painter2;
                CompositionLocal this_$iv14 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                PlatformContext context7 = (PlatformContext) $composer2.consume(this_$iv14);
                CompositionLocal this_$iv15 = CompositionLocalsKt.getLocalDensity();
                density = ((Density) $composer2.consume(this_$iv15)).getDensity();
                builder = new ImageRequest.Builder(context7);
                if (imageUrl != null) {
                    str2 = imageSize;
                    if (str2 == null) {
                        if (isVertical) {
                            str2 = "https://image.tmdb.org/t/p/w342";
                        } else {
                            str2 = "https://image.tmdb.org/t/p/w300";
                        }
                    }
                    String str15 = str2 + imageUrl;
                    builder = builder;
                    str = str15;
                } else {
                    str = null;
                }
                builderData = builder.data(str);
                z2 = isVertical;
                if (imageSize != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3;
                Intrinsics.checkNotNullParameter(builderData, "builder");
                if (z4) {
                    size = builderData.size(Size.ORIGINAL);
                } else {
                    if (z2) {
                        f = 190.0f;
                    } else {
                        f = 300.0f;
                    }
                    float f15 = f;
                    if (z2) {
                        f2 = 0.66f;
                    } else {
                        f2 = 1.6f;
                    }
                    float f16 = f2;
                    int iCoerceAtLeast7 = RangesKt.coerceAtLeast(MathKt.roundToInt(f15 * density), 1);
                    size = builderData.size(iCoerceAtLeast7, RangesKt.coerceAtLeast(MathKt.roundToInt(iCoerceAtLeast7 / f16), 1));
                }
                ImageRequest request7 = ImageRequests_nonAndroidKt.crossfade(size, 300).build();
                SingletonAsyncImageKt.AsyncImage-x1rPTaM(request7, contentDescription, modifier, loadingPlaceholder7, placeholder, (Painter) null, (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, (112 & $dirty) | (896 & $dirty) | (Painter.$stable << 9) | (Painter.$stable << 12), 6, 31712);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier8 = modifier;
                boolean z11 = isVertical;
                String str16 = imageSize;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return AnimeImage$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i6 = $dirty;
        i7 = 24576;
        $dirty = i6 | i7;
        if (($dirty & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 8) != 0) {
                isVertical = true;
            }
            if ((i & 16) != 0) {
                imageSize = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-700396517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeImage (ImagePlaceholder.kt:35)");
            }
            if (isVertical) {
                $composer2.startReplaceGroup(-561301720);
                Painter painterPainterResource15 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_vertical(Res.drawable.INSTANCE), $composer2, 0);
                $composer2.endReplaceGroup();
                painter = painterPainterResource15;
            } else {
                $composer2.startReplaceGroup(-561233210);
                Painter painterPainterResource16 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getNo_image_horizontal(Res.drawable.INSTANCE), $composer2, 0);
                $composer2.endReplaceGroup();
                painter = painterPainterResource16;
            }
            placeholder = painter;
            this_$iv = LocalNeutralImagePlaceholder;
            if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                painter2 = (Painter) NeutralLoadingPainter;
            } else {
                painter2 = placeholder;
            }
            Painter loadingPlaceholder8 = painter2;
            CompositionLocal this_$iv16 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
            PlatformContext context8 = (PlatformContext) $composer2.consume(this_$iv16);
            CompositionLocal this_$iv17 = CompositionLocalsKt.getLocalDensity();
            density = ((Density) $composer2.consume(this_$iv17)).getDensity();
            builder = new ImageRequest.Builder(context8);
            if (imageUrl != null) {
                str2 = imageSize;
                if (str2 == null) {
                    if (isVertical) {
                        str2 = "https://image.tmdb.org/t/p/w342";
                    } else {
                        str2 = "https://image.tmdb.org/t/p/w300";
                    }
                }
                String str17 = str2 + imageUrl;
                builder = builder;
                str = str17;
            } else {
                str = null;
            }
            builderData = builder.data(str);
            z2 = isVertical;
            if (imageSize != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3;
            Intrinsics.checkNotNullParameter(builderData, "builder");
            if (z4) {
                size = builderData.size(Size.ORIGINAL);
            } else {
                if (z2) {
                    f = 190.0f;
                } else {
                    f = 300.0f;
                }
                float f17 = f;
                if (z2) {
                    f2 = 0.66f;
                } else {
                    f2 = 1.6f;
                }
                float f18 = f2;
                int iCoerceAtLeast8 = RangesKt.coerceAtLeast(MathKt.roundToInt(f17 * density), 1);
                size = builderData.size(iCoerceAtLeast8, RangesKt.coerceAtLeast(MathKt.roundToInt(iCoerceAtLeast8 / f18), 1));
            }
            ImageRequest request8 = ImageRequests_nonAndroidKt.crossfade(size, 300).build();
            SingletonAsyncImageKt.AsyncImage-x1rPTaM(request8, contentDescription, modifier, loadingPlaceholder8, placeholder, (Painter) null, (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, (112 & $dirty) | (896 & $dirty) | (Painter.$stable << 9) | (Painter.$stable << 12), 6, 31712);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier9 = modifier;
            boolean z12 = isVertical;
            String str18 = imageSize;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return AnimeImage$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }
}
