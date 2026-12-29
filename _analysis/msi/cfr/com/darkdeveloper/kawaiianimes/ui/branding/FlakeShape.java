/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.branding;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/branding/FlakeShape;", "", "<init>", "(Ljava/lang/String;I)V", "Grain", "SingleBranch", "DoubleBranch", "KawaiiAnimesKMP:composeApp"})
final class FlakeShape
extends Enum<FlakeShape> {
    public static final /* enum */ FlakeShape Grain = new FlakeShape();
    public static final /* enum */ FlakeShape SingleBranch = new FlakeShape();
    public static final /* enum */ FlakeShape DoubleBranch = new FlakeShape();
    private static final /* synthetic */ FlakeShape[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private FlakeShape() {
        void var2_2;
        void var1_1;
    }

    public static FlakeShape[] values() {
        return (FlakeShape[])$VALUES.clone();
    }

    public static FlakeShape valueOf(String value) {
        String string2;
        return Enum.valueOf(FlakeShape.class, string2);
    }

    private static EnumEntries<FlakeShape> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ FlakeShape[] $values() {
        FlakeShape[] flakeShapeArray = new FlakeShape[3];
        FlakeShape[] flakeShapeArray2 = flakeShapeArray;
        flakeShapeArray[0] = Grain;
        flakeShapeArray2[1] = SingleBranch;
        flakeShapeArray2[2] = DoubleBranch;
        return flakeShapeArray2;
    }

    static {
        FlakeShape[] flakeShapeArray = new FlakeShape[3];
        FlakeShape[] flakeShapeArray2 = flakeShapeArray;
        flakeShapeArray[0] = Grain;
        flakeShapeArray2[1] = SingleBranch;
        flakeShapeArray2[2] = DoubleBranch;
        $VALUES = flakeShapeArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])flakeShapeArray2);
    }
}

