package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ba3 {
    public final short a;
    public final int b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;

    public ba3(short s, int i, List list, List list2, List list3, List list4) {
        this.a = s;
        this.b = i;
        this.c = list;
        this.d = list2;
        this.e = list3;
        this.f = list4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ba3)) {
            return false;
        }
        ba3 ba3Var = (ba3) obj;
        return this.a == ba3Var.a && this.b == ba3Var.b && this.c.equals(ba3Var.c) && this.d.equals(ba3Var.d) && this.e.equals(ba3Var.e) && this.f.equals(ba3Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ll7.g(this.e, ll7.g(this.d, ll7.g(this.c, rz1.d(this.b, Short.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "DnsMessage(id=" + ((int) this.a) + ", flags=" + this.b + ", questions=" + this.c + ", answers=" + this.d + ", authorityRecords=" + this.e + ", additionalRecords=" + this.f + ')';
    }
}
