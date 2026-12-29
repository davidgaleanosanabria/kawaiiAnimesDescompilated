/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.BookmarkKt
 *  androidx.compose.material.icons.rounded.DownloadKt
 *  androidx.compose.material.icons.rounded.ErrorOutlineKt
 *  androidx.compose.material.icons.rounded.FavoriteKt
 *  androidx.compose.material.icons.rounded.InfoKt
 *  androidx.compose.material.icons.rounded.VisibilityKt
 *  androidx.compose.material.icons.rounded.WatchLaterKt
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.BookmarkKt;
import androidx.compose.material.icons.rounded.DownloadKt;
import androidx.compose.material.icons.rounded.ErrorOutlineKt;
import androidx.compose.material.icons.rounded.FavoriteKt;
import androidx.compose.material.icons.rounded.InfoKt;
import androidx.compose.material.icons.rounded.VisibilityKt;
import androidx.compose.material.icons.rounded.WatchLaterKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/components/ToastKind;", "", "color", "Landroidx/compose/ui/graphics/Color;", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "<init>", "(Ljava/lang/String;IJLandroidx/compose/ui/graphics/vector/ImageVector;)V", "getColor-0d7_KjU", "()J", "J", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "Favorite", "Watching", "Finished", "WatchLater", "Download", "Error", "Info", "KawaiiAnimesKMP:composeApp"})
public final class ToastKind
extends Enum<ToastKind> {
    private final long color;
    private final ImageVector icon;
    public static final /* enum */ ToastKind Favorite = new ToastKind(ColorKt.Color((long)4293212469L), FavoriteKt.getFavorite((Icons.Rounded)Icons.Rounded.INSTANCE));
    public static final /* enum */ ToastKind Watching = new ToastKind(ColorKt.Color((long)4283215696L), VisibilityKt.getVisibility((Icons.Rounded)Icons.Rounded.INSTANCE));
    public static final /* enum */ ToastKind Finished = new ToastKind(ColorKt.Color((long)4294951175L), BookmarkKt.getBookmark((Icons.Rounded)Icons.Rounded.INSTANCE));
    public static final /* enum */ ToastKind WatchLater = new ToastKind(ColorKt.Color((long)4278238420L), WatchLaterKt.getWatchLater((Icons.Rounded)Icons.Rounded.INSTANCE));
    public static final /* enum */ ToastKind Download = new ToastKind(ColorKt.Color((long)4280923894L), DownloadKt.getDownload((Icons.Rounded)Icons.Rounded.INSTANCE));
    public static final /* enum */ ToastKind Error = new ToastKind(ColorKt.Color((long)4294930499L), ErrorOutlineKt.getErrorOutline((Icons.Rounded)Icons.Rounded.INSTANCE));
    public static final /* enum */ ToastKind Info = new ToastKind(ColorKt.Color((long)4286352639L), InfoKt.getInfo((Icons.Rounded)Icons.Rounded.INSTANCE));
    private static final /* synthetic */ ToastKind[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private ToastKind(long color, ImageVector icon) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.color = var3_3;
        this.icon = icon;
    }

    public final long getColor-0d7_KjU() {
        return this.color;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public static ToastKind[] values() {
        return (ToastKind[])$VALUES.clone();
    }

    public static ToastKind valueOf(String value) {
        String string2;
        return Enum.valueOf(ToastKind.class, string2);
    }

    private static EnumEntries<ToastKind> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ToastKind[] $values() {
        ToastKind[] toastKindArray = new ToastKind[7];
        ToastKind[] toastKindArray2 = toastKindArray;
        toastKindArray[0] = Favorite;
        toastKindArray2[1] = Watching;
        toastKindArray2[2] = Finished;
        toastKindArray2[3] = WatchLater;
        toastKindArray2[4] = Download;
        toastKindArray2[5] = Error;
        toastKindArray2[6] = Info;
        return toastKindArray2;
    }

    static {
        ToastKind[] toastKindArray = new ToastKind[7];
        ToastKind[] toastKindArray2 = toastKindArray;
        toastKindArray[0] = Favorite;
        toastKindArray2[1] = Watching;
        toastKindArray2[2] = Finished;
        toastKindArray2[3] = WatchLater;
        toastKindArray2[4] = Download;
        toastKindArray2[5] = Error;
        toastKindArray2[6] = Info;
        $VALUES = toastKindArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])toastKindArray2);
    }
}

