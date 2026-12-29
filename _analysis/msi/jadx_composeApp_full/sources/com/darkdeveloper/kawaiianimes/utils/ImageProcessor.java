package com.darkdeveloper.kawaiianimes.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.skia.Data;
import org.jetbrains.skia.EncodedImageFormat;
import org.jetbrains.skia.Image;
import org.jetbrains.skia.Paint;
import org.jetbrains.skia.Rect;
import org.jetbrains.skia.Surface;

/* JADX INFO: compiled from: ImageProcessor.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/utils/ImageProcessor.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bÊ\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\n"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/utils/ImageProcessor;", "", "<init>", "()V", "resizeAndCompress", "", "imageBytes", "maxSize", "", "quality", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class ImageProcessor {
    public static final ImageProcessor INSTANCE = new ImageProcessor();

    private ImageProcessor() {
    }

    public static /* synthetic */ byte[] resizeAndCompress$default$e9c9bcb(ImageProcessor imageProcessor, byte[] bArr, int i, int i2, int i3) {
        Image imageMakeImageSnapshot;
        Intrinsics.checkNotNullParameter(bArr, "imageBytes");
        Image imageMakeFromEncoded = Image.Companion.makeFromEncoded(bArr);
        int width = imageMakeFromEncoded.getWidth();
        int height = imageMakeFromEncoded.getHeight();
        float fMin = Math.min(512 / width, Math.min(512 / height, 1.0f));
        if (fMin < 1.0f) {
            int i4 = (int) (width * fMin);
            int i5 = (int) (height * fMin);
            Surface surfaceMakeRasterN32Premul = Surface.Companion.makeRasterN32Premul(i4, i5);
            surfaceMakeRasterN32Premul.getCanvas().drawImageRect(imageMakeFromEncoded, Rect.Companion.makeWH(i4, i5), (Paint) null);
            imageMakeImageSnapshot = surfaceMakeRasterN32Premul.makeImageSnapshot();
        } else {
            imageMakeImageSnapshot = imageMakeFromEncoded;
        }
        Data dataEncodeToData$default = Image.encodeToData$default(imageMakeImageSnapshot, EncodedImageFormat.JPEG, 80, 0, 4, (Object) null);
        return dataEncodeToData$default == null ? bArr : dataEncodeToData$default.getBytes();
    }
}
