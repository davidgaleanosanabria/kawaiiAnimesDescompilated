package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChristmasProfilePalette.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ChristmasProfilePalette.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016Ê\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ChristmasProfilePalette;", "", "<init>", "()V", "card", "Landroidx/compose/ui/graphics/Color;", "getCard-0d7_KjU", "()J", "J", "outline", "getOutline-0d7_KjU", "action", "getAction-0d7_KjU", "text", "getText-0d7_KjU", "muted", "getMuted-0d7_KjU", "gold", "getGold-0d7_KjU", "border", "Landroidx/compose/foundation/BorderStroke;", "getBorder", "()Landroidx/compose/foundation/BorderStroke;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nChristmasProfilePalette.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChristmasProfilePalette.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ChristmasProfilePalette\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,22:1\n142#2:23\n*S KotlinDebug\n*F\n+ 1 ChristmasProfilePalette.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ChristmasProfilePalette\n*L\n16#1:23\n*E\n"})
public final class ChristmasProfilePalette {
    public static final ChristmasProfilePalette INSTANCE = new ChristmasProfilePalette();
    private static final long card = ColorKt.Color(4279379005L);
    private static final long outline = ColorKt.Color(4280959588L);
    private static final long action = ColorKt.Color(4279973464L);
    private static final long text = ColorKt.Color(4294178559L);
    private static final long muted = ColorKt.Color(4290168283L);
    private static final long gold = ColorKt.Color(4294957194L);
    private static final BorderStroke border = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), outline);

    @JvmField
    private static int $stable;

    private ChristmasProfilePalette() {
    }

    /* JADX INFO: renamed from: getCard-0d7_KjU, reason: not valid java name */
    public static long m1598getCard0d7_KjU() {
        return card;
    }

    /* JADX INFO: renamed from: getOutline-0d7_KjU, reason: not valid java name */
    public static long m1599getOutline0d7_KjU() {
        return outline;
    }

    /* JADX INFO: renamed from: getAction-0d7_KjU, reason: not valid java name */
    public static long m1600getAction0d7_KjU() {
        return action;
    }

    /* JADX INFO: renamed from: getText-0d7_KjU, reason: not valid java name */
    public static long m1601getText0d7_KjU() {
        return text;
    }

    /* JADX INFO: renamed from: getMuted-0d7_KjU, reason: not valid java name */
    public static long m1602getMuted0d7_KjU() {
        return muted;
    }

    /* JADX INFO: renamed from: getGold-0d7_KjU, reason: not valid java name */
    public static long m1603getGold0d7_KjU() {
        return gold;
    }

    public static BorderStroke getBorder() {
        return border;
    }
}
