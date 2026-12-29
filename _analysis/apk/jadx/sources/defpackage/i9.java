package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class i9 {
    public static final i9 c = new i9(new g9[0]);
    public static final g9 d;
    public final int a;
    public final g9[] b;

    static {
        g9 g9Var = new g9(-1, new int[0], new ap6[0], new long[0], new String[0], new h9[0]);
        int[] iArr = g9Var.d;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = g9Var.e;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, -9223372036854775807L);
        ap6[] ap6VarArr = (ap6[]) Arrays.copyOf(g9Var.c, 0);
        String[] strArr = (String[]) Arrays.copyOf(g9Var.f, 0);
        h9[] h9VarArr = g9Var.g;
        d = new g9(0, iArrCopyOf, ap6VarArr, jArrCopyOf, strArr, (h9[]) Arrays.copyOf(h9VarArr, Math.max(0, h9VarArr.length)));
        String str = iib.a;
    }

    public i9(g9[] g9VarArr) {
        this.a = g9VarArr.length;
        this.b = g9VarArr;
    }

    public final g9 a(int i) {
        return i < 0 ? d : this.b[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i9.class != obj.getClass()) {
            return false;
        }
        i9 i9Var = (i9) obj;
        return this.a == i9Var.a && Arrays.equals(this.b, i9Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (((this.a * 29791) + 1) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[");
        int i = 0;
        while (true) {
            g9[] g9VarArr = this.b;
            if (i >= g9VarArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=0, contentResumeOffsetUs=0, ads=[");
            g9VarArr[i].getClass();
            g9VarArr[i].getClass();
            for (int i2 = 0; i2 < g9VarArr[i].d.length; i2++) {
                sb.append("ad(state=");
                int i3 = g9VarArr[i].d[i2];
                if (i3 == 0) {
                    sb.append('_');
                } else if (i3 == 1) {
                    sb.append('R');
                } else if (i3 == 2) {
                    sb.append('S');
                } else if (i3 == 3) {
                    sb.append('P');
                } else if (i3 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(g9VarArr[i].e[i2]);
                sb.append(')');
                if (i2 < g9VarArr[i].d.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < g9VarArr.length - 1) {
                sb.append(", ");
            }
            i++;
        }
    }
}
