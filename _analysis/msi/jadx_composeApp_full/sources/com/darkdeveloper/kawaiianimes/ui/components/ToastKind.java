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

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v8 com.darkdeveloper.kawaiianimes.ui.components.ToastKind[], still in use, count: 1, list:
  (r0v8 com.darkdeveloper.kawaiianimes.ui.components.ToastKind[]) from 0x00e9: INVOKE (r0v8 com.darkdeveloper.kawaiianimes.ui.components.ToastKind[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: DesktopToastContent.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/ToastKind.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/components/ToastKind;", "", "color", "Landroidx/compose/ui/graphics/Color;", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "<init>", "(Ljava/lang/String;IJLandroidx/compose/ui/graphics/vector/ImageVector;)V", "getColor-0d7_KjU", "()J", "J", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "Favorite", "Watching", "Finished", "WatchLater", "Download", "Error", "Info", "KawaiiAnimesKMP:composeApp"})
public final class ToastKind {
    Favorite(ColorKt.Color(4293212469L), FavoriteKt.getFavorite(Icons.Rounded.INSTANCE)),
    Watching(ColorKt.Color(4283215696L), VisibilityKt.getVisibility(Icons.Rounded.INSTANCE)),
    Finished(ColorKt.Color(4294951175L), BookmarkKt.getBookmark(Icons.Rounded.INSTANCE)),
    WatchLater(ColorKt.Color(4278238420L), WatchLaterKt.getWatchLater(Icons.Rounded.INSTANCE)),
    Download(ColorKt.Color(4280923894L), DownloadKt.getDownload(Icons.Rounded.INSTANCE)),
    Error(ColorKt.Color(4294930499L), ErrorOutlineKt.getErrorOutline(Icons.Rounded.INSTANCE)),
    Info(ColorKt.Color(4286352639L), InfoKt.getInfo(Icons.Rounded.INSTANCE));

    private final long color;
    private final ImageVector icon;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new ToastKind[]{Favorite, Watching, Finished, WatchLater, Download, Error, Info});

    public static ToastKind[] values() {
        return (ToastKind[]) $VALUES.clone();
    }

    public static ToastKind valueOf(String value) {
        return (ToastKind) Enum.valueOf(ToastKind.class, value);
    }

    private static EnumEntries<ToastKind> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ToastKind[] $values() {
        return new ToastKind[]{Favorite, Watching, Finished, WatchLater, Download, Error, Info};
    }

    private ToastKind(long color, ImageVector icon) {
        super($enum$name, $enum$ordinal);
        this.color = color;
        this.icon = icon;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m992getColor0d7_KjU() {
        return this.color;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    static {
    }
}
