/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.geometry.Size
 *  androidx.compose.ui.graphics.ColorFilter
 *  androidx.compose.ui.graphics.ImageBitmap
 *  androidx.compose.ui.graphics.drawscope.DrawContext
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.graphics.drawscope.DrawTransform
 *  androidx.compose.ui.graphics.painter.Painter
 *  androidx.compose.ui.unit.IntOffset
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.splash;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nH\u0014J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\f\u0010\u0014\u001a\u00020\u0015*\u00020\u0016H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\u00020\u000eX\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000f\u0010\u0010\u00ca\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/splash/SplashLayerPainter;", "Landroidx/compose/ui/graphics/painter/Painter;", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "offset", "Landroidx/compose/ui/unit/IntOffset;", "<init>", "(Landroidx/compose/ui/graphics/ImageBitmap;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "alpha", "", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "intrinsicSize", "Landroidx/compose/ui/geometry/Size;", "getIntrinsicSize-NH-jbRc", "()J", "applyAlpha", "", "applyColorFilter", "onDraw", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nSplashLayerPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplashLayerPainter.kt\ncom/darkdeveloper/kawaiianimes/ui/splash/SplashLayerPainter\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,76:1\n33#2:77\n53#3,3:78\n60#3:82\n70#3:85\n53#3,3:98\n57#4:81\n61#4:84\n23#5:83\n23#5:86\n179#6:87\n260#6,9:88\n270#6,4:101\n30#7:97\n*S KotlinDebug\n*F\n+ 1 SplashLayerPainter.kt\ncom/darkdeveloper/kawaiianimes/ui/splash/SplashLayerPainter\n*L\n43#1:77\n43#1:78,3\n57#1:82\n58#1:85\n63#1:98,3\n57#1:81\n58#1:84\n57#1:83\n58#1:86\n56#1:87\n56#1:88,9\n56#1:101,4\n63#1:97\n*E\n"})
public final class SplashLayerPainter
extends Painter {
    private final ImageBitmap image;
    private final long offset;
    private float alpha;
    private ColorFilter colorFilter;
    private final long intrinsicSize;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private SplashLayerPainter(ImageBitmap image, long offset) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)image, (String)"image");
        this.image = var1_1;
        this.offset = var2_2;
        this.alpha = 1.0f;
        long v1$iv$iv = Float.floatToRawIntBits(880.0f);
        long v2$iv$iv = Float.floatToRawIntBits(1300.0f);
        this.intrinsicSize = Size.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
    }

    public final long getIntrinsicSize-NH-jbRc() {
        return this.intrinsicSize;
    }

    /*
     * WARNING - void declaration
     */
    protected final boolean applyAlpha(float alpha) {
        void var1_1;
        this.alpha = var1_1;
        return true;
    }

    /*
     * WARNING - void declaration
     */
    protected final boolean applyColorFilter(ColorFilter colorFilter) {
        void var1_1;
        this.colorFilter = var1_1;
        return true;
    }

    /*
     * WARNING - void declaration
     */
    protected final void onDraw(DrawScope $this$onDraw2) {
        DrawTransform $this$scale_u2dFgt4K4Q$iv2;
        long l;
        long l2;
        Intrinsics.checkNotNullParameter((Object)$this$onDraw2, (String)"<this>");
        DrawScope drawScope = $this$onDraw2;
        long l3 = l2 = $this$onDraw2.getSize-NH-jbRc();
        int n = (int)(l2 >> 32);
        float f = Float.intBitsToFloat(n) / 880.0f;
        long l4 = l = $this$onDraw2.getSize-NH-jbRc();
        int $this$onDraw2 = (int)l;
        float f2 = Float.intBitsToFloat($this$onDraw2) / 1300.0f;
        long pivot$iv = Offset.Companion.getZero-F1C5BW0();
        void $this$withTransform$iv$iv = $this$scale_u2dFgt4K4Q$iv2;
        DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            void var2_5;
            void scaleY$iv;
            void scaleX$iv;
            $this$scale_u2dFgt4K4Q$iv2 = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
            $this$scale_u2dFgt4K4Q$iv2.scale-0AR0LA0((float)scaleX$iv, (float)scaleY$iv, pivot$iv);
            $this$scale_u2dFgt4K4Q$iv2 = $this$withTransform$iv$iv;
            float $this$scale_u2dFgt4K4Q$iv2 = IntOffset.getX-impl((long)this.offset);
            float y$iv = IntOffset.getY-impl((long)this.offset);
            long v1$iv$iv = Float.floatToRawIntBits((float)var2_5);
            long v2$iv$iv = Float.floatToRawIntBits(f);
            DrawScope.drawImage-gbVJVH8$default((DrawScope)$this$scale_u2dFgt4K4Q$iv2, (ImageBitmap)this.image, (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)this.alpha, null, (ColorFilter)this.colorFilter, (int)0, (int)40, null);
        }
        catch (Throwable throwable) {
            void var1_3;
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            var1_3.setSize-uvyYCjk(previousSize$iv$iv);
            throw throwable;
        }
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
        $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ SplashLayerPainter(ImageBitmap image, long offset, byte by) {
        this((ImageBitmap)var1_1, (long)var2_2);
        void var2_2;
        void var1_1;
    }
}

