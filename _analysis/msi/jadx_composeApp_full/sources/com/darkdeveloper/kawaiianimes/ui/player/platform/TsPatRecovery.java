package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TsPatRecovery.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/TsPatRecovery.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0002J\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/TsPatRecovery;", "", "<init>", "()V", "PACKET_SIZE", "", "PROBE_SIZE", "unsigned", "value", "", "section", "Lkotlin/ranges/IntRange;", "bytes", "", "packet", "count", "crc", "range", "leadingPat", "hasInvalidLeadingPat", "", "findRepair", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/TsPatRecovery$Repair;", "Repair", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nTsPatRecovery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TsPatRecovery.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/TsPatRecovery\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
public final class TsPatRecovery {
    private static TsPatRecovery INSTANCE = new TsPatRecovery();
    private static int PACKET_SIZE = 188;
    private static int PROBE_SIZE = 940;

    @JvmField
    private static int $stable;

    private TsPatRecovery() {
    }

    /* JADX INFO: compiled from: TsPatRecovery.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/TsPatRecovery$Repair.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fÊ\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/TsPatRecovery$Repair;", "", "offset", "", "first", "", "second", "program", "pmtPid", "<init>", "(IBBII)V", "getOffset", "()I", "getFirst", "()B", "getSecond", "getProgram", "getPmtPid", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Repair {
        private final int offset;
        private final byte first;
        private final byte second;
        private final int program;
        private final int pmtPid;

        @JvmField
        private static int $stable;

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

        private static Repair copy(int offset, byte first, byte second, int program, int pmtPid) {
            return new Repair(offset, first, second, program, pmtPid);
        }

        public final String toString() {
            return "Repair(offset=" + this.offset + ", first=" + this.first + ", second=" + this.second + ", program=" + this.program + ", pmtPid=" + this.pmtPid + ")";
        }

        public final int hashCode() {
            return (((((((Integer.hashCode(this.offset) * 31) + Byte.hashCode(this.first)) * 31) + Byte.hashCode(this.second)) * 31) + Integer.hashCode(this.program)) * 31) + Integer.hashCode(this.pmtPid);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Repair)) {
                return false;
            }
            Repair repair = (Repair) other;
            return this.offset == repair.offset && this.first == repair.first && this.second == repair.second && this.program == repair.program && this.pmtPid == repair.pmtPid;
        }

        public Repair(int offset, byte first, byte second, int program, int pmtPid) {
            this.offset = offset;
            this.first = first;
            this.second = second;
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

        private static /* synthetic */ Repair copy$default$3883a445(Repair repair, int i, byte b, byte b2, int i2, int i3, int i4) {
            if ((i4 & 1) != 0) {
                i = repair.offset;
            }
            if ((i4 & 2) != 0) {
                b = repair.first;
            }
            if ((i4 & 4) != 0) {
                b2 = repair.second;
            }
            if ((i4 & 8) != 0) {
                i2 = repair.program;
            }
            if ((i4 & 16) != 0) {
                i3 = repair.pmtPid;
            }
            return new Repair(i, b, b2, i2, i3);
        }
    }

    private static int unsigned(byte value) {
        return value & 255;
    }

    private boolean hasInvalidLeadingPat(byte[] bytes, int count) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        IntRange it = leadingPat(bytes, count);
        return (it == null || INSTANCE.crc(bytes, it) == 0) ? false : true;
    }

    private final IntRange section(byte[] bytes, int packet, int count) {
        int i;
        int length;
        if (packet + 188 > count || (bytes[packet] & 255) != 71 || (bytes[packet + 1] & 255 & 192) != 64) {
            return null;
        }
        switch (((bytes[packet + 3] & 255) >> 4) & 3) {
            case 1:
                i = packet + 4;
                break;
            case 2:
            default:
                return null;
            case 3:
                i = packet + 5 + (bytes[packet + 4] & 255);
                break;
        }
        int payload = i;
        if (i >= packet + 188) {
            return null;
        }
        int start = payload + 1 + (bytes[payload] & 255);
        if (start + 3 <= packet + 188 && (length = 3 + (((bytes[start + 1] & 255) & 15) << 8) + (bytes[start + 2] & 255)) >= 12 && start + length <= packet + 188) {
            return RangesKt.until(start, start + length);
        }
        return null;
    }

    private final int crc(byte[] bytes, IntRange range) {
        int value = -1;
        int i = range.getFirst();
        int last = range.getLast();
        if (i <= last) {
            while (true) {
                value ^= (bytes[i] & 255) << 24;
                for (int i2 = 0; i2 < 8; i2++) {
                    value = (value << 1) ^ (value < 0 ? 79764919 : 0);
                }
                if (i == last) {
                    break;
                }
                i++;
            }
        }
        return value;
    }

    private final IntRange leadingPat(byte[] bytes, int count) {
        if (count < 188 || (bytes[1] & 255 & 31) != 0 || bytes[2] != 0) {
            return null;
        }
        Iterable iterableSection = section(bytes, 0, count);
        if (iterableSection != null && iterableSection.getFirst() == 5 && CollectionsKt.count(iterableSection) == 16 && bytes[iterableSection.getFirst()] == 0 && (bytes[iterableSection.getFirst() + 1] & 255 & 240) == 176 && (bytes[iterableSection.getFirst() + 5] & 255 & 1) == 1) {
            return iterableSection;
        }
        return null;
    }

    private Repair findRepair(byte[] bytes, int count) {
        int program;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        IntRange pat = leadingPat(bytes, count);
        if (pat == null || crc(bytes, pat) == 0 || (program = ((bytes[pat.getFirst() + 8] & 255) << 8) | (bytes[pat.getFirst() + 9] & 255)) == 0) {
            return null;
        }
        List candidates = new ArrayList();
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(188, Math.min(count, 940)), 188);
        int packet = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && packet <= last) || (step < 0 && last <= packet)) {
            while (true) {
                IntRange pmt = section(bytes, packet, count);
                if (pmt != null && (bytes[pmt.getFirst()] & 255) == 2 && crc(bytes, pmt) == 0 && (((bytes[pmt.getFirst() + 3] & 255) << 8) | (bytes[pmt.getFirst() + 4] & 255)) == program) {
                    int pid = (((bytes[packet + 1] & 255) & 31) << 8) | (bytes[packet + 2] & 255);
                    boolean z = 16 <= pid && pid < 8191;
                    if (z) {
                        int offset = pat.getFirst() + 10;
                        byte first = (byte) ((bytes[offset] & 255 & 224) | (pid >> 8));
                        byte second = (byte) pid;
                        byte[] candidate = Arrays.copyOf(bytes, bytes.length);
                        Intrinsics.checkNotNullExpressionValue(candidate, "copyOf(...)");
                        candidate[offset] = first;
                        candidate[offset + 1] = second;
                        if (crc(candidate, pat) == 0) {
                            candidates.add(new Repair(offset, first, second, program, pid));
                        }
                    }
                }
                if (packet == last) {
                    break;
                }
                packet += step;
            }
        }
        return (Repair) CollectionsKt.singleOrNull(CollectionsKt.distinct(candidates));
    }
}
