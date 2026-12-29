/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.IntProgression
 *  kotlin.ranges.IntRange
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0002J\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0018"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/TsPatRecovery;", "", "<init>", "()V", "PACKET_SIZE", "", "PROBE_SIZE", "unsigned", "value", "", "section", "Lkotlin/ranges/IntRange;", "bytes", "", "packet", "count", "crc", "range", "leadingPat", "hasInvalidLeadingPat", "", "findRepair", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/TsPatRecovery$Repair;", "Repair", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nTsPatRecovery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TsPatRecovery.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/TsPatRecovery\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
public final class TsPatRecovery {
    private static TsPatRecovery INSTANCE = new TsPatRecovery();
    private static int PACKET_SIZE = 188;
    private static int PROBE_SIZE = 940;
    @JvmField
    private static int $stable;

    private TsPatRecovery() {
    }

    private static int unsigned(byte value) {
        return value & 0xFF;
    }

    /*
     * WARNING - void declaration
     */
    private final IntRange section(byte[] bytes, int packet, int count) {
        void var1_2;
        void var3_4;
        void var2_3;
        int n;
        byte by;
        if (packet + 188 > count || ((by = bytes[packet]) & 0xFF) != 71) {
            return null;
        }
        by = bytes[packet + 1];
        if ((by & 0xFF & 0xC0) != 64) {
            return null;
        }
        by = bytes[packet + 3];
        count = (by & 0xFF) >> 4 & 3;
        switch (count) {
            case 1: {
                n = packet + 4;
                break;
            }
            case 3: {
                by = bytes[packet + 4];
                n = packet + 5 + (by & 0xFF);
                break;
            }
            default: {
                return null;
            }
        }
        int payload = n;
        if (n >= packet + 188) {
            return null;
        }
        by = bytes[payload];
        int start2 = payload + 1 + (by & 0xFF);
        if (start2 + 3 > packet + 188) {
            return null;
        }
        by = bytes[start2 + 1];
        int length = 3 + ((by & 0xFF & 0xF) << 8) + ((by = bytes[start2 + 2]) & 0xFF);
        if (length < 12 || start2 + length > var2_3 + 188) {
            return null;
        }
        void v1 = var3_4;
        return RangesKt.until((int)v1, (int)(v1 + var1_2));
    }

    /*
     * WARNING - void declaration
     */
    private final int crc(byte[] bytes, IntRange range) {
        void var3_4;
        void var2_2;
        int n;
        int value = -1;
        int i = range.getFirst();
        if (i <= (n = var2_2.getLast())) {
            while (true) {
                int n2 = value;
                value = bytes[i];
                value = n2 ^ (value & 0xFF) << 24;
                for (int j = 0; j < 8; ++j) {
                    value = value << 1 ^ (value < 0 ? 79764919 : 0);
                }
                if (i == n) break;
                ++i;
            }
        }
        return (int)var3_4;
    }

    /*
     * WARNING - void declaration
     */
    private final IntRange leadingPat(byte[] bytes, int count) {
        void var2_3;
        void var1_1;
        byte by;
        if (count < 188 || ((by = bytes[1]) & 0xFF & 0x1F) != 0 || bytes[2] != 0) {
            return null;
        }
        IntRange intRange = this.section(bytes, 0, count);
        if (intRange == null) {
            return null;
        }
        IntRange range = intRange;
        if (intRange.getFirst() != 5 || CollectionsKt.count((Iterable)((Iterable)range)) != 16 || bytes[range.getFirst()] != 0) {
            return null;
        }
        by = bytes[range.getFirst() + 1];
        if ((by & 0xFF & 0xF0) != 176 || ((by = var1_1[range.getFirst() + 5]) & 0xFF & 1) != 1) {
            return null;
        }
        return var2_3;
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean hasInvalidLeadingPat(byte[] bytes, int count) {
        void var2_3;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)bytes, (String)"bytes");
        IntRange intRange = this.leadingPat(bytes, count);
        if (intRange == null) return false;
        IntRange it = intRange;
        if (INSTANCE.crc((byte[])var1_1, (IntRange)var2_3) == 0) return false;
        return true;
    }

    private Repair findRepair(byte[] bytes, int count) {
        Intrinsics.checkNotNullParameter((Object)bytes, (String)"bytes");
        IntRange intRange = this.leadingPat(bytes, count);
        if (intRange == null) {
            return null;
        }
        IntRange pat = intRange;
        if (this.crc(bytes, pat) == 0) {
            return null;
        }
        byte by = bytes[pat.getFirst() + 8];
        int program = (by & 0xFF) << 8 | (by = bytes[pat.getFirst() + 9]) & 0xFF;
        if (program == 0) {
            return null;
        }
        List candidates = new ArrayList();
        IntProgression intProgression = RangesKt.step((IntProgression)((IntProgression)RangesKt.until((int)188, (int)Math.min(count, 940))), (int)188);
        int packet = intProgression.getFirst();
        int n = intProgression.getLast();
        int n2 = intProgression.getStep();
        if (n2 > 0 && packet <= n || n2 < 0 && n <= packet) {
            while (true) {
                IntRange pmt2;
                if (this.section(bytes, packet, count) != null && ((by = bytes[pmt2.getFirst()]) & 0xFF) == 2 && this.crc(bytes, pmt2) == 0) {
                    by = bytes[pmt2.getFirst() + 3];
                    int pmt2 = (by & 0xFF) << 8 | (by = bytes[pmt2.getFirst() + 4]) & 0xFF;
                    if (pmt2 == program) {
                        by = bytes[packet + 1];
                        int pid = (by & 0xFF & 0x1F) << 8 | (by = bytes[packet + 2]) & 0xFF;
                        boolean bl = 16 <= pid ? pid < 8191 : false;
                        if (bl) {
                            int offset = pat.getFirst() + 10;
                            by = bytes[offset];
                            byte first = (byte)(by & 0xFF & 0xE0 | pid >> 8);
                            byte second = (byte)pid;
                            byte[] byArray = Arrays.copyOf(bytes, bytes.length);
                            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"copyOf(...)");
                            byte[] candidate2 = byArray;
                            byArray[offset] = first;
                            candidate2[offset + 1] = second;
                            if (this.crc(candidate2, pat) == 0) {
                                ((Collection)candidates).add(new Repair(offset, first, second, program, pid));
                            }
                        }
                    }
                }
                if (packet == n) break;
                packet += n2;
            }
        }
        return (Repair)CollectionsKt.singleOrNull((List)CollectionsKt.distinct((Iterable)candidates));
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f\u00ca\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/TsPatRecovery$Repair;", "", "offset", "", "first", "", "second", "program", "pmtPid", "<init>", "(IBBII)V", "getOffset", "()I", "getFirst", "()B", "getSecond", "getProgram", "getPmtPid", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Repair {
        private final int offset;
        private final byte first;
        private final byte second;
        private final int program;
        private final int pmtPid;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Repair(int offset, byte first, byte second, int program, int pmtPid) {
            void var3_3;
            void var2_2;
            void var1_1;
            this.offset = var1_1;
            this.first = var2_2;
            this.second = var3_3;
            this.program = program;
            this.pmtPid = pmtPid;
        }

        private int getOffset() {
            return this.offset;
        }

        private byte getFirst() {
            return this.first;
        }

        private byte getSecond() {
            return this.second;
        }

        private int getProgram() {
            return this.program;
        }

        private int getPmtPid() {
            return this.pmtPid;
        }

        private int component1() {
            return this.offset;
        }

        private byte component2() {
            return this.first;
        }

        private byte component3() {
            return this.second;
        }

        private int component4() {
            return this.program;
        }

        private int component5() {
            return this.pmtPid;
        }

        /*
         * WARNING - void declaration
         */
        private static Repair copy(int offset, byte first, byte second, int program, int pmtPid) {
            void var3_3;
            void var2_2;
            void var1_1;
            int n;
            return new Repair(n, (byte)var1_1, (byte)var2_2, (int)var3_3, pmtPid);
        }

        private static /* synthetic */ Repair copy$default$3883a445(Repair repair, int n, byte by, byte by2, int n2, int n3, int n4) {
            if ((n4 & 1) != 0) {
                n = repair.offset;
            }
            if ((n4 & 2) != 0) {
                by = repair.first;
            }
            if ((n4 & 4) != 0) {
                by2 = repair.second;
            }
            if ((n4 & 8) != 0) {
                n2 = repair.program;
            }
            if ((n4 & 0x10) != 0) {
                n3 = repair.pmtPid;
            }
            int n5 = n;
            byte by3 = by;
            byte by4 = by2;
            int n6 = n2;
            n2 = n3;
            by2 = (byte)n6;
            by = by4;
            n = by3;
            int n7 = n5;
            return new Repair(n7, (byte)n, by, by2, n2);
        }

        public final String toString() {
            return "Repair(offset=" + this.offset + ", first=" + this.first + ", second=" + this.second + ", program=" + this.program + ", pmtPid=" + this.pmtPid + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.offset);
            n = n * 31 + Byte.hashCode(this.first);
            n = n * 31 + Byte.hashCode(this.second);
            n = n * 31 + Integer.hashCode(this.program);
            n = n * 31 + Integer.hashCode(this.pmtPid);
            return n;
        }

        public final boolean equals(Object other) {
            Repair repair;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Repair)) {
                return false;
            }
            repair = repair;
            if (this.offset != repair.offset) {
                return false;
            }
            if (this.first != repair.first) {
                return false;
            }
            if (this.second != repair.second) {
                return false;
            }
            if (this.program != repair.program) {
                return false;
            }
            return this.pmtPid == repair.pmtPid;
        }
    }
}

