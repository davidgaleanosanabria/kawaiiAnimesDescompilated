package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class iy4 {
    public final String a;
    public final String b;
    public final su8 c;
    public final Object d;
    public final Map e;
    public final Map f;
    public final s41 g;
    public final String h;
    public final String i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final boolean n;
    public final uk7 o;
    public final int p;

    public iy4(String str, String str2, su8 su8Var, Object obj, Map map, String str3, int i, int i2, int i3, int i4, int i5, int i6) {
        str2 = (i6 & 2) != 0 ? "" : str2;
        su8Var = (i6 & 4) != 0 ? su8.E : su8Var;
        obj = (i6 & 8) != 0 ? null : obj;
        str3 = (i6 & 128) != 0 ? null : str3;
        i = (i6 & 1024) != 0 ? 30000 : i;
        i2 = (i6 & 2048) != 0 ? 30000 : i2;
        i3 = (i6 & 4096) != 0 ? 30000 : i3;
        i4 = (i6 & 8192) != 0 ? 30000 : i4;
        boolean z = (i6 & c91.BATCH_SIZE) == 0;
        i5 = (i6 & 131072) != 0 ? 0 : i5;
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = su8Var;
        this.d = obj;
        this.e = map;
        this.f = km3.D;
        this.g = s41.D;
        this.h = str3;
        this.i = "https";
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = i4;
        this.n = z;
        this.o = uk7.D;
        this.p = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iy4)) {
            return false;
        }
        iy4 iy4Var = (iy4) obj;
        return vc5.c(this.a, iy4Var.a) && this.b.equals(iy4Var.b) && this.c == iy4Var.c && vc5.c(this.d, iy4Var.d) && this.e.equals(iy4Var.e) && this.f.equals(iy4Var.f) && this.g == iy4Var.g && vc5.c(this.h, iy4Var.h) && this.i.equals(iy4Var.i) && this.j == iy4Var.j && this.k == iy4Var.k && this.l == iy4Var.l && this.m == iy4Var.m && this.n == iy4Var.n && this.o == iy4Var.o && this.p == iy4Var.p;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ll7.e(this.a.hashCode() * 31, 31, this.b)) * 31;
        Object obj = this.d;
        int iHashCode2 = (this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31)) * 31)) * 31)) * 31;
        String str = this.h;
        return Integer.hashCode(this.p) + ((this.o.hashCode() + rz1.e(rz1.d(this.m, rz1.d(this.l, rz1.d(this.k, rz1.d(this.j, ll7.e((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 961, this.i), 31), 31), 31), 31), 31, this.n)) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HttpRequest(baseURL=");
        sb.append(this.a);
        sb.append(", path=");
        sb.append(this.b);
        sb.append(", method=");
        sb.append(this.c);
        sb.append(", body=");
        sb.append(this.d);
        sb.append(", headers=");
        sb.append(this.e);
        sb.append(", parameters=");
        sb.append(this.f);
        sb.append(", bodyType=");
        sb.append(this.g);
        sb.append(", contentType=");
        sb.append(this.h);
        sb.append(", scheme=");
        sb.append(this.i);
        sb.append(", port=null, connectTimeout=");
        sb.append(this.j);
        sb.append(", readTimeout=");
        sb.append(this.k);
        sb.append(", writeTimeout=");
        sb.append(this.l);
        sb.append(", callTimeout=");
        sb.append(this.m);
        sb.append(", isProtobuf=");
        sb.append(this.n);
        sb.append(", operationType=");
        sb.append(this.o);
        sb.append(", downloadDestination=null, priority=");
        return dl4.q(sb, this.p, ')');
    }
}
