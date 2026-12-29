package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: UnlockLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/UnlockLogic.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\bÊ\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/episodes/UnlockLogic;", "", "<init>", "()V", "actions", "", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/UnlockAction;", "points", "", "step", "index", "delta", "size", "remaining", "pointsLabel", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class UnlockLogic {
    public static final UnlockLogic INSTANCE = new UnlockLogic();

    @JvmField
    private static int $stable;

    private UnlockLogic() {
    }

    public static List<UnlockAction> actions(int points) {
        return points > 0 ? CollectionsKt.listOf(new UnlockAction[]{UnlockAction.SpendPoint, UnlockAction.OpenPoints, UnlockAction.Dismiss}) : CollectionsKt.listOf(new UnlockAction[]{UnlockAction.OpenPoints, UnlockAction.Dismiss});
    }

    public static int step(int index, int delta, int size) {
        return RangesKt.coerceIn(index + delta, 0, RangesKt.coerceAtLeast(size - 1, 0));
    }

    public static int remaining(int points) {
        return RangesKt.coerceAtLeast(points - 1, 0);
    }

    public static String pointsLabel(int points) {
        return points == 1 ? "1 Kawaii Point" : points + " Kawaii Points";
    }
}
