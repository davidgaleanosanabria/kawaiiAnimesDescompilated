/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.compose.resources.DrawableResource
 *  org.jetbrains.compose.resources.ResourceItem
 */
package kawaiianimeskmp.composeapp.generated.resources;

import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ResourceItem;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000,\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u000eH\u0001b\u0002\b\u000f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"2\u0010\u0002\u001a\u00020\u0003*\u00020\u00048FX\u0087\u0084\u0002\u009a\u0002\u0010\b\t\u0012\f\b\n\u0012\b\b\u0003\u0010\u0097\u00a9\u00b6\u0092\u000b\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2={"MD", "", "premium_medallion", "Lorg/jetbrains/compose/resources/DrawableResource;", "Lkawaiianimeskmp/composeapp/generated/resources/Res$drawable;", "getPremium_medallion", "(Lkawaiianimeskmp/composeapp/generated/resources/Res$drawable;)Lorg/jetbrains/compose/resources/DrawableResource;", "premium_medallion$delegate", "Lkotlin/Lazy;", "Lorg/jetbrains/compose/resources/ResourceContentHash;", "hash", "_collectDesktopMainDrawable0Resources", "", "map", "", "Lorg/jetbrains/compose/resources/InternalResourceApi;", "KawaiiAnimesKMP:composeApp"})
public final class Drawable0_desktopMainKt {
    private static final Lazy premium_medallion$delegate = LazyKt.lazy(Drawable0_desktopMainKt::premium_medallion_delegate$lambda$0);

    public static final DrawableResource getPremium_medallion(Res.drawable $this$premium_medallion) {
        Intrinsics.checkNotNullParameter((Object)$this$premium_medallion, (String)"<this>");
        Res.drawable drawable2 = premium_medallion$delegate;
        return (DrawableResource)drawable2.getValue();
    }

    private static final DrawableResource premium_medallion_delegate$lambda$0() {
        return new DrawableResource("drawable:premium_medallion", SetsKt.setOf((Object)new ResourceItem(SetsKt.emptySet(), "composeResources/kawaiianimeskmp.composeapp.generated.resources/drawable/premium_medallion.webp", -1L, -1L)));
    }
}

