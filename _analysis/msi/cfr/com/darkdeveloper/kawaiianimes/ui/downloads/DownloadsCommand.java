/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCommand;", "", "<init>", "(Ljava/lang/String;I)V", "Up", "Down", "Left", "Right", "Activate", "Toggle", "Delete", "DeleteWatched", "DeleteAll", "PauseAll", "ResumeAll", "NextFilter", "PreviousFilter", "Back", "KawaiiAnimesKMP:composeApp"})
public final class DownloadsCommand
extends Enum<DownloadsCommand> {
    public static final /* enum */ DownloadsCommand Up = new DownloadsCommand();
    public static final /* enum */ DownloadsCommand Down = new DownloadsCommand();
    public static final /* enum */ DownloadsCommand Left = new DownloadsCommand();
    public static final /* enum */ DownloadsCommand Right = new DownloadsCommand();
    public static final /* enum */ DownloadsCommand Activate = new DownloadsCommand();
    public static final /* enum */ DownloadsCommand Toggle = new DownloadsCommand();
    public static final /* enum */ DownloadsCommand Delete = new DownloadsCommand();
    public static final /* enum */ DownloadsCommand DeleteWatched = new DownloadsCommand();
    public static final /* enum */ DownloadsCommand DeleteAll = new DownloadsCommand();
    public static final /* enum */ DownloadsCommand PauseAll = new DownloadsCommand();
    public static final /* enum */ DownloadsCommand ResumeAll = new DownloadsCommand();
    public static final /* enum */ DownloadsCommand NextFilter = new DownloadsCommand();
    public static final /* enum */ DownloadsCommand PreviousFilter = new DownloadsCommand();
    public static final /* enum */ DownloadsCommand Back = new DownloadsCommand();
    private static final /* synthetic */ DownloadsCommand[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private DownloadsCommand() {
        void var2_2;
        void var1_1;
    }

    public static DownloadsCommand[] values() {
        return (DownloadsCommand[])$VALUES.clone();
    }

    public static DownloadsCommand valueOf(String value) {
        String string2;
        return Enum.valueOf(DownloadsCommand.class, string2);
    }

    private static EnumEntries<DownloadsCommand> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ DownloadsCommand[] $values() {
        DownloadsCommand[] downloadsCommandArray = new DownloadsCommand[14];
        DownloadsCommand[] downloadsCommandArray2 = downloadsCommandArray;
        downloadsCommandArray[0] = Up;
        downloadsCommandArray2[1] = Down;
        downloadsCommandArray2[2] = Left;
        downloadsCommandArray2[3] = Right;
        downloadsCommandArray2[4] = Activate;
        downloadsCommandArray2[5] = Toggle;
        downloadsCommandArray2[6] = Delete;
        downloadsCommandArray2[7] = DeleteWatched;
        downloadsCommandArray2[8] = DeleteAll;
        downloadsCommandArray2[9] = PauseAll;
        downloadsCommandArray2[10] = ResumeAll;
        downloadsCommandArray2[11] = NextFilter;
        downloadsCommandArray2[12] = PreviousFilter;
        downloadsCommandArray2[13] = Back;
        return downloadsCommandArray2;
    }

    static {
        DownloadsCommand[] downloadsCommandArray = new DownloadsCommand[14];
        DownloadsCommand[] downloadsCommandArray2 = downloadsCommandArray;
        downloadsCommandArray[0] = Up;
        downloadsCommandArray2[1] = Down;
        downloadsCommandArray2[2] = Left;
        downloadsCommandArray2[3] = Right;
        downloadsCommandArray2[4] = Activate;
        downloadsCommandArray2[5] = Toggle;
        downloadsCommandArray2[6] = Delete;
        downloadsCommandArray2[7] = DeleteWatched;
        downloadsCommandArray2[8] = DeleteAll;
        downloadsCommandArray2[9] = PauseAll;
        downloadsCommandArray2[10] = ResumeAll;
        downloadsCommandArray2[11] = NextFilter;
        downloadsCommandArray2[12] = PreviousFilter;
        downloadsCommandArray2[13] = Back;
        $VALUES = downloadsCommandArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])downloadsCommandArray2);
    }
}

