package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wa {
    public final long a;
    public final byte b;
    public final byte c;
    public final wc0 d;
    public final boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public wa(long j, int i, int i2, wc0 wc0Var, boolean z) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = wc0Var;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wa) {
            wa waVar = (wa) obj;
            if (this.a == waVar.a && this.b == waVar.b && this.c == waVar.c && this.d == waVar.d && this.e == waVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + rz1.d(this.c, rz1.d(this.b, Long.hashCode(this.a) * 31, 31), 31)) * 31);
    }

    public final String toString() {
        String strD = pe3.d(this.a);
        StringBuilder sb = new StringBuilder("AdaptiveLayoutInfo(windowSize=");
        sb.append(strD);
        sb.append(", widthLevel=");
        sb.append((int) this.b);
        sb.append(", deviceLevel=");
        sb.append((int) this.c);
        sb.append(", formFactor=");
        sb.append(this.d);
        sb.append(", isTabletop=");
        return ll7.p(")", sb, this.e);
    }
}
