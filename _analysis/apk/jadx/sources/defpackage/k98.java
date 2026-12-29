package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class k98 extends ez9 {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public k98(byte b, long j, long j2) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = j;
                this.c = j2;
                break;
            default:
                this.b = j2;
                this.c = j;
                break;
        }
    }

    public static long d(long j, yp7 yp7Var) {
        long jZ = yp7Var.z();
        if ((128 & jZ) != 0) {
            return ((((jZ & 1) << 32) | yp7Var.B()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.ez9
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return dl4.j(this.c, " }", sb);
            case 1:
                StringBuilder sb2 = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
                sb2.append(this.b);
                sb2.append(", programSplicePlaybackPositionUs= ");
                return dl4.j(this.c, " }", sb2);
            default:
                StringBuilder sb3 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb3.append(this.b);
                sb3.append(", playbackPositionUs= ");
                return dl4.j(this.c, " }", sb3);
        }
    }

    public k98(long j, long j2, List list) {
        this.a = (byte) 1;
        this.b = j;
        this.c = j2;
        Collections.unmodifiableList(list);
    }
}
