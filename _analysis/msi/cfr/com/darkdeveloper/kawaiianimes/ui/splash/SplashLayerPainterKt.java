/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.graphics.ImageBitmap
 *  androidx.compose.ui.graphics.painter.Painter
 *  androidx.compose.ui.unit.IntOffset
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.compose.resources.DrawableResource
 *  org.jetbrains.compose.resources.ImageResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.splash;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.IntOffset;
import com.darkdeveloper.kawaiianimes.ui.splash.SplashLayerPainter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000&\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a#\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0001b\u0002\b\u0013\u00a2\u0006\u0004\b\u0011\u0010\u0012\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u0016\u0010\u0003\u001a\u00020\u0004X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\"\u0016\u0010\b\u001a\u00020\u0004X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006\"\u0016\u0010\n\u001a\u00020\u0004X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006\u00a8\u0006\u0014"}, d2={"SPLASH_CANVAS_WIDTH", "", "SPLASH_CANVAS_HEIGHT", "SplashRobotOffset", "Landroidx/compose/ui/unit/IntOffset;", "getSplashRobotOffset", "()J", "J", "SplashTrailOffset", "getSplashTrailOffset", "SplashHologramOffset", "getSplashHologramOffset", "rememberSplashLayerPainter", "Landroidx/compose/ui/graphics/painter/Painter;", "resource", "Lorg/jetbrains/compose/resources/DrawableResource;", "offset", "rememberSplashLayerPainter-aW-9-wM", "(Lorg/jetbrains/compose/resources/DrawableResource;JLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/painter/Painter;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nSplashLayerPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplashLayerPainter.kt\ncom/darkdeveloper/kawaiianimes/ui/splash/SplashLayerPainterKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,76:1\n1047#2,6:77\n32#3:83\n32#3:85\n32#3:87\n80#4:84\n80#4:86\n80#4:88\n*S KotlinDebug\n*F\n+ 1 SplashLayerPainter.kt\ncom/darkdeveloper/kawaiianimes/ui/splash/SplashLayerPainterKt\n*L\n74#1:77,6\n21#1:83\n22#1:85\n23#1:87\n21#1:84\n22#1:86\n23#1:88\n*E\n"})
public final class SplashLayerPainterKt {
    private static float SPLASH_CANVAS_WIDTH = 880.0f;
    private static float SPLASH_CANVAS_HEIGHT = 1300.0f;
    private static final long SplashRobotOffset = IntOffset.constructor-impl((long)2765958939216L);
    private static final long SplashTrailOffset = IntOffset.constructor-impl((long)137438954378L);
    private static final long SplashHologramOffset = IntOffset.constructor-impl((long)2400886718799L);

    public static final long getSplashRobotOffset() {
        return SplashRobotOffset;
    }

    public static final long getSplashTrailOffset() {
        return SplashTrailOffset;
    }

    public static final long getSplashHologramOffset() {
        return SplashHologramOffset;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-491491493, startOffset=2671, endOffset=2874)
    public static final Painter rememberSplashLayerPainter-aW-9-wM(DrawableResource resource, long offset, Composer $composer, int $changed2) {
        Object object;
        Object object2;
        void var3_3;
        void $this$cache$iv;
        Intrinsics.checkNotNullParameter((Object)resource, (String)"resource");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-491491493, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.splash.rememberSplashLayerPainter (SplashLayerPainter.kt:71)");
        }
        Object image = ImageResourcesKt.imageResource((DrawableResource)resource, (Composer)$composer, (int)0);
        Composer $changed2 = $composer;
        boolean invalid$iv = $composer.changed(image) | $composer.changed(offset);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (var3_3 != false || it$iv == Composer.Companion.getEmpty()) {
            void var1_1;
            Object value$iv = new SplashLayerPainter((ImageBitmap)image, (long)var1_1, 0);
            $this$cache$iv.updateRememberedValue(value$iv);
            object = object2;
        } else {
            object = it$iv;
        }
        SplashLayerPainter splashLayerPainter = (SplashLayerPainter)((Object)object);
        object2 = splashLayerPainter;
        object2 = splashLayerPainter;
        return splashLayerPainter;
    }
}

