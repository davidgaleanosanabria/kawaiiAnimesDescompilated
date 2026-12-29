package com.darkdeveloper.kawaiianimes.ui.components;

import coil3.request.ImageRequest;
import coil3.size.Size;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ImagePlaceholder.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/ImagePlaceholder_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0000¨\u0006\n"}, d2 = {"defaultAnimeImageSize", "", "isVertical", "", "platformSizedAnimeImageRequest", "Lcoil3/request/ImageRequest$Builder;", "builder", "hasExplicitImageSize", "density", "", "KawaiiAnimesKMP:composeApp"})
public final class ImagePlaceholder_desktopKt {
    public static final String defaultAnimeImageSize(boolean isVertical) {
        return isVertical ? "https://image.tmdb.org/t/p/w342" : "https://image.tmdb.org/t/p/w300";
    }

    public static final ImageRequest.Builder platformSizedAnimeImageRequest(ImageRequest.Builder builder, boolean isVertical, boolean hasExplicitImageSize, float density) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (hasExplicitImageSize) {
            return builder.size(Size.ORIGINAL);
        }
        float widthDp = isVertical ? 190.0f : 300.0f;
        float aspectRatio = isVertical ? 0.66f : 1.6f;
        int widthPx = RangesKt.coerceAtLeast(MathKt.roundToInt(widthDp * density), 1);
        int heightPx = RangesKt.coerceAtLeast(MathKt.roundToInt(widthPx / aspectRatio), 1);
        return builder.size(widthPx, heightPx);
    }
}
