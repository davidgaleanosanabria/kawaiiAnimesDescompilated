package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class uxa {
    public final int a;
    public final byte b;
    public final byte c;
    public final int d;
    public final int e;

    public uxa(int i, byte b, byte b2, int i2, int i3) {
        this.a = i;
        this.b = b;
        this.c = b2;
        this.d = i2;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uxa)) {
            return false;
        }
        uxa uxaVar = (uxa) obj;
        return this.a == uxaVar.a && this.b == uxaVar.b && this.c == uxaVar.c && this.d == uxaVar.d && this.e == uxaVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + rz1.d(this.d, (Byte.hashCode(this.c) + ((Byte.hashCode(this.b) + (Integer.hashCode(this.a) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = dl4.s("Repair(offset=", this.a, ", first=", this.b, ", second=");
        rz1.y(sbS, this.c, ", program=", this.d, ", pmtPid=");
        return rz1.l(sbS, this.e, ")");
    }
}
