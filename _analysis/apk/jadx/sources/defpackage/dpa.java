package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class dpa {
    public final int a;
    public final int b;
    public final int c;

    public dpa(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public static dpa a(dpa dpaVar, int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = dpaVar.a;
        }
        if ((i4 & 2) != 0) {
            i2 = dpaVar.b;
        }
        if ((i4 & 4) != 0) {
            i3 = dpaVar.c;
        }
        return new dpa(i, i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dpa)) {
            return false;
        }
        dpa dpaVar = (dpa) obj;
        return this.a == dpaVar.a && this.b == dpaVar.b && this.c == dpaVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + rz1.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TokenCounters(seq=");
        sb.append(this.a);
        sb.append(", wins=");
        sb.append(this.b);
        sb.append(", starts=");
        return dl4.q(sb, this.c, ')');
    }
}
