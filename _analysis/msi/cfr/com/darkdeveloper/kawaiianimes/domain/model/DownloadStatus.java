/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r\u00a8\u0006\u000f"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "PENDING", "DOWNLOADING", "PAUSED", "COMPLETED", "FAILED", "QUEUED", "Companion", "KawaiiAnimesKMP:composeApp"})
public final class DownloadStatus
extends Enum<DownloadStatus> {
    public static final Companion Companion;
    private final int value;
    public static final /* enum */ DownloadStatus PENDING;
    public static final /* enum */ DownloadStatus DOWNLOADING;
    public static final /* enum */ DownloadStatus PAUSED;
    public static final /* enum */ DownloadStatus COMPLETED;
    public static final /* enum */ DownloadStatus FAILED;
    public static final /* enum */ DownloadStatus QUEUED;
    private static final /* synthetic */ DownloadStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private DownloadStatus(int value) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.value = var3_3;
    }

    public final int getValue() {
        return this.value;
    }

    public static DownloadStatus[] values() {
        return (DownloadStatus[])$VALUES.clone();
    }

    public static DownloadStatus valueOf(String value) {
        String string2;
        return Enum.valueOf(DownloadStatus.class, string2);
    }

    public static EnumEntries<DownloadStatus> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ DownloadStatus[] $values() {
        DownloadStatus[] downloadStatusArray = new DownloadStatus[6];
        DownloadStatus[] downloadStatusArray2 = downloadStatusArray;
        downloadStatusArray[0] = PENDING;
        downloadStatusArray2[1] = DOWNLOADING;
        downloadStatusArray2[2] = PAUSED;
        downloadStatusArray2[3] = COMPLETED;
        downloadStatusArray2[4] = FAILED;
        downloadStatusArray2[5] = QUEUED;
        return downloadStatusArray2;
    }

    static {
        PENDING = new DownloadStatus(0);
        DOWNLOADING = new DownloadStatus(1);
        PAUSED = new DownloadStatus(2);
        COMPLETED = new DownloadStatus(3);
        FAILED = new DownloadStatus(4);
        QUEUED = new DownloadStatus(5);
        DownloadStatus[] downloadStatusArray = new DownloadStatus[6];
        DownloadStatus[] downloadStatusArray2 = downloadStatusArray;
        downloadStatusArray[0] = PENDING;
        downloadStatusArray2[1] = DOWNLOADING;
        downloadStatusArray2[2] = PAUSED;
        downloadStatusArray2[3] = COMPLETED;
        downloadStatusArray2[4] = FAILED;
        downloadStatusArray2[5] = QUEUED;
        $VALUES = downloadStatusArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])downloadStatusArray2);
        Companion = new Companion(0);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus$Companion;", "", "<init>", "()V", "fromValue", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "value", "", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nDownloadedEpisode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadedEpisode.kt\ncom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        public static DownloadStatus fromValue(int value) {
            DownloadStatus downloadStatus;
            Object v0;
            block2: {
                Object object = (Iterable)DownloadStatus.getEntries();
                object = object.iterator();
                while (object.hasNext()) {
                    Object e = object.next();
                    DownloadStatus downloadStatus2 = (DownloadStatus)((Object)e);
                    if (!(downloadStatus2.getValue() == value)) continue;
                    v0 = e;
                    break block2;
                }
                v0 = null;
            }
            if ((downloadStatus = (DownloadStatus)v0) == null) {
                downloadStatus = PENDING;
            }
            return downloadStatus;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

