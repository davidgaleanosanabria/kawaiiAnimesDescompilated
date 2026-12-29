/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.compose.resources.DrawableResource
 */
package com.darkdeveloper.kawaiianimes.ui.branding;

import kawaiianimeskmp.composeapp.generated.resources.Drawable0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.compose.resources.DrawableResource;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u00a8\u0006\r"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;", "", "standard", "Lorg/jetbrains/compose/resources/DrawableResource;", "christmas", "<init>", "(Ljava/lang/String;ILorg/jetbrains/compose/resources/DrawableResource;Lorg/jetbrains/compose/resources/DrawableResource;)V", "getStandard$KawaiiAnimesKMP_composeApp", "()Lorg/jetbrains/compose/resources/DrawableResource;", "getChristmas$KawaiiAnimesKMP_composeApp", "Search", "EmptyBox", "Error", "KawaiiAnimesKMP:composeApp"})
public final class StateMascotPose
extends Enum<StateMascotPose> {
    private final DrawableResource standard;
    private final DrawableResource christmas;
    public static final /* enum */ StateMascotPose Search = new StateMascotPose(Drawable0_commonMainKt.getState_mascot_search(Res.drawable.INSTANCE), Drawable0_commonMainKt.getChristmas_empty_search(Res.drawable.INSTANCE));
    public static final /* enum */ StateMascotPose EmptyBox = new StateMascotPose(Drawable0_commonMainKt.getState_mascot_empty_box(Res.drawable.INSTANCE), Drawable0_commonMainKt.getChristmas_empty_box(Res.drawable.INSTANCE));
    public static final /* enum */ StateMascotPose Error = new StateMascotPose(Drawable0_commonMainKt.getState_mascot_error(Res.drawable.INSTANCE), Drawable0_commonMainKt.getChristmas_error_lights(Res.drawable.INSTANCE));
    private static final /* synthetic */ StateMascotPose[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private StateMascotPose(DrawableResource standard, DrawableResource christmas) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.standard = var3_3;
        this.christmas = christmas;
    }

    public final DrawableResource getStandard$KawaiiAnimesKMP_composeApp() {
        return this.standard;
    }

    public final DrawableResource getChristmas$KawaiiAnimesKMP_composeApp() {
        return this.christmas;
    }

    public static StateMascotPose[] values() {
        return (StateMascotPose[])$VALUES.clone();
    }

    public static StateMascotPose valueOf(String value) {
        String string2;
        return Enum.valueOf(StateMascotPose.class, string2);
    }

    private static EnumEntries<StateMascotPose> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ StateMascotPose[] $values() {
        StateMascotPose[] stateMascotPoseArray = new StateMascotPose[3];
        StateMascotPose[] stateMascotPoseArray2 = stateMascotPoseArray;
        stateMascotPoseArray[0] = Search;
        stateMascotPoseArray2[1] = EmptyBox;
        stateMascotPoseArray2[2] = Error;
        return stateMascotPoseArray2;
    }

    static {
        StateMascotPose[] stateMascotPoseArray = new StateMascotPose[3];
        StateMascotPose[] stateMascotPoseArray2 = stateMascotPoseArray;
        stateMascotPoseArray[0] = Search;
        stateMascotPoseArray2[1] = EmptyBox;
        stateMascotPoseArray2[2] = Error;
        $VALUES = stateMascotPoseArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])stateMascotPoseArray2);
    }
}

