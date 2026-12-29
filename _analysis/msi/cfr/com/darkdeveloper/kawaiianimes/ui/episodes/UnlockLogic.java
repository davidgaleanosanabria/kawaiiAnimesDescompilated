/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.episodes.UnlockAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b\u00ca\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0010"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/episodes/UnlockLogic;", "", "<init>", "()V", "actions", "", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/UnlockAction;", "points", "", "step", "index", "delta", "size", "remaining", "pointsLabel", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class UnlockLogic {
    public static final UnlockLogic INSTANCE = new UnlockLogic();
    @JvmField
    private static int $stable;

    private UnlockLogic() {
    }

    public static List<UnlockAction> actions(int points) {
        if (points > 0) {
            UnlockAction[] unlockActionArray = new UnlockAction[3];
            UnlockAction[] unlockActionArray2 = unlockActionArray;
            unlockActionArray[0] = UnlockAction.SpendPoint;
            unlockActionArray2[1] = UnlockAction.OpenPoints;
            unlockActionArray2[2] = UnlockAction.Dismiss;
            return CollectionsKt.listOf((Object[])unlockActionArray2);
        }
        UnlockAction[] unlockActionArray = new UnlockAction[2];
        UnlockAction[] unlockActionArray3 = unlockActionArray;
        unlockActionArray[0] = UnlockAction.OpenPoints;
        unlockActionArray3[1] = UnlockAction.Dismiss;
        return CollectionsKt.listOf((Object[])unlockActionArray3);
    }

    /*
     * WARNING - void declaration
     */
    public static int step(int index, int delta, int size) {
        void var2_2;
        void var1_1;
        return RangesKt.coerceIn((int)(index + var1_1), (int)0, (int)RangesKt.coerceAtLeast((int)(var2_2 - true), (int)0));
    }

    public static int remaining(int points) {
        return RangesKt.coerceAtLeast((int)(points - 1), (int)0);
    }

    public static String pointsLabel(int points) {
        int n;
        if (points == 1) {
            return "1 Kawaii Point";
        }
        return n + " Kawaii Points";
    }
}

