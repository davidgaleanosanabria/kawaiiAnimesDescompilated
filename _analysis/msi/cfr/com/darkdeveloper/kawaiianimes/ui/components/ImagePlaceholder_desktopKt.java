/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  coil3.request.ImageRequest$Builder
 *  coil3.size.Size
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.math.MathKt
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import coil3.request.ImageRequest;
import coil3.size.Size;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0000\u00a8\u0006\n"}, d2={"defaultAnimeImageSize", "", "isVertical", "", "platformSizedAnimeImageRequest", "Lcoil3/request/ImageRequest$Builder;", "builder", "hasExplicitImageSize", "density", "", "KawaiiAnimesKMP:composeApp"})
public final class ImagePlaceholder_desktopKt {
    public static final String defaultAnimeImageSize(boolean isVertical) {
        if (isVertical) {
            return "https://image.tmdb.org/t/p/w342";
        }
        return "https://image.tmdb.org/t/p/w300";
    }

    /*
     * WARNING - void declaration
     */
    public static final ImageRequest.Builder platformSizedAnimeImageRequest(ImageRequest.Builder builder, boolean isVertical, boolean hasExplicitImageSize, float density) {
        void var1_3;
        void var2_6;
        ImageRequest.Builder builder2;
        void var3_7;
        Intrinsics.checkNotNullParameter((Object)builder, (String)"builder");
        if (hasExplicitImageSize) {
            return builder.size(Size.ORIGINAL);
        }
        float widthDp = isVertical ? 190.0f : 300.0f;
        float aspectRatio = isVertical ? 0.66f : 1.6f;
        int widthPx = RangesKt.coerceAtLeast((int)MathKt.roundToInt((float)(widthDp * var3_7)), (int)1);
        int heightPx = RangesKt.coerceAtLeast((int)MathKt.roundToInt((float)((float)widthPx / aspectRatio)), (int)1);
        return builder2.size((int)var2_6, (int)var1_3);
    }
}

