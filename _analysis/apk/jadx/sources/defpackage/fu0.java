package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fu0 extends ln2 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final gu0 g;
    public final fv0 h;
    public final ev0 i;
    public final ju0 j;
    public final List k;
    public final int l;

    public fu0(String str, String str2, String str3, long j, Long l, boolean z, gu0 gu0Var, fv0 fv0Var, ev0 ev0Var, ju0 ju0Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = gu0Var;
        this.h = fv0Var;
        this.i = ev0Var;
        this.j = ju0Var;
        this.k = list;
        this.l = i;
    }

    public final eu0 a() {
        eu0 eu0Var = new eu0();
        eu0Var.a = this.a;
        eu0Var.b = this.b;
        eu0Var.c = this.c;
        eu0Var.d = this.d;
        eu0Var.e = this.e;
        eu0Var.f = this.f;
        eu0Var.g = this.g;
        eu0Var.h = this.h;
        eu0Var.i = this.i;
        eu0Var.j = this.j;
        eu0Var.k = this.k;
        eu0Var.l = this.l;
        eu0Var.m = (byte) 7;
        return eu0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ln2)) {
            return false;
        }
        fu0 fu0Var = (fu0) ((ln2) obj);
        if (!this.a.equals(fu0Var.a) || !this.b.equals(fu0Var.b)) {
            return false;
        }
        String str = fu0Var.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.d != fu0Var.d) {
            return false;
        }
        Long l = fu0Var.e;
        Long l2 = this.e;
        if (l2 == null) {
            if (l != null) {
                return false;
            }
        } else if (!l2.equals(l)) {
            return false;
        }
        if (this.f != fu0Var.f || !this.g.equals(fu0Var.g)) {
            return false;
        }
        fv0 fv0Var = fu0Var.h;
        fv0 fv0Var2 = this.h;
        if (fv0Var2 == null) {
            if (fv0Var != null) {
                return false;
            }
        } else if (!fv0Var2.equals(fv0Var)) {
            return false;
        }
        ev0 ev0Var = fu0Var.i;
        ev0 ev0Var2 = this.i;
        if (ev0Var2 == null) {
            if (ev0Var != null) {
                return false;
            }
        } else if (!ev0Var2.equals(ev0Var)) {
            return false;
        }
        ju0 ju0Var = fu0Var.j;
        ju0 ju0Var2 = this.j;
        if (ju0Var2 == null) {
            if (ju0Var != null) {
                return false;
            }
        } else if (!ju0Var2.equals(ju0Var)) {
            return false;
        }
        List list = fu0Var.k;
        List list2 = this.k;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        return this.l == fu0Var.l;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int iHashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        fv0 fv0Var = this.h;
        int iHashCode4 = (iHashCode3 ^ (fv0Var == null ? 0 : fv0Var.hashCode())) * 1000003;
        ev0 ev0Var = this.i;
        int iHashCode5 = (iHashCode4 ^ (ev0Var == null ? 0 : ev0Var.hashCode())) * 1000003;
        ju0 ju0Var = this.j;
        int iHashCode6 = (iHashCode5 ^ (ju0Var == null ? 0 : ju0Var.hashCode())) * 1000003;
        List list = this.k;
        return ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Session{generator=");
        sb.append(this.a);
        sb.append(", identifier=");
        sb.append(this.b);
        sb.append(", appQualitySessionId=");
        sb.append(this.c);
        sb.append(", startedAt=");
        sb.append(this.d);
        sb.append(", endedAt=");
        sb.append(this.e);
        sb.append(", crashed=");
        sb.append(this.f);
        sb.append(", app=");
        sb.append(this.g);
        sb.append(", user=");
        sb.append(this.h);
        sb.append(", os=");
        sb.append(this.i);
        sb.append(", device=");
        sb.append(this.j);
        sb.append(", events=");
        sb.append(this.k);
        sb.append(", generatorType=");
        return rz1.l(sb, this.l, "}");
    }
}
