/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.skia.Data
 *  org.jetbrains.skia.EncodedImageFormat
 *  org.jetbrains.skia.Image
 *  org.jetbrains.skia.Rect
 *  org.jetbrains.skia.Surface
 */
package com.darkdeveloper.kawaiianimes.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.skia.Data;
import org.jetbrains.skia.EncodedImageFormat;
import org.jetbrains.skia.Image;
import org.jetbrains.skia.Rect;
import org.jetbrains.skia.Surface;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b\u00ca\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/utils/ImageProcessor;", "", "<init>", "()V", "resizeAndCompress", "", "imageBytes", "maxSize", "", "quality", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ImageProcessor {
    public static final ImageProcessor INSTANCE = new ImageProcessor();

    private ImageProcessor() {
    }

    public static /* synthetic */ byte[] resizeAndCompress$default$e9c9bcb(ImageProcessor object, byte[] byArray, int n, int n2, int n3) {
        Image image;
        float f;
        n = 80;
        int n4 = 512;
        object = byArray;
        Intrinsics.checkNotNullParameter((Object)byArray, (String)"imageBytes");
        Image image2 = Image.Companion.makeFromEncoded((byte[])object);
        n3 = image2.getWidth();
        int n5 = image2.getHeight();
        float f2 = Math.min((float)n4 / (float)n3, Math.min((float)n4 / (float)n5, 1.0f));
        if (f < 1.0f) {
            n3 = (int)((float)n3 * f2);
            int n6 = (int)((float)n5 * f2);
            Surface surface = Surface.Companion.makeRasterN32Premul(n3, n6);
            surface.getCanvas().drawImageRect(image2, Rect.Companion.makeWH((float)n3, (float)n6), null);
            image = surface.makeImageSnapshot();
        } else {
            image = image2;
        }
        Image image3 = image;
        Data data = Image.encodeToData$default((Image)image, (EncodedImageFormat)EncodedImageFormat.JPEG, (int)n, (int)0, (int)4, null);
        if (data == null) {
            return object;
        }
        Data data2 = data;
        return data.getBytes();
    }
}

