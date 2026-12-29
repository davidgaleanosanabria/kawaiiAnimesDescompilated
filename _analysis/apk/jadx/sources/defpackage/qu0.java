package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qu0 extends wm2 {
    public final String a;
    public final String b;
    public final List c;
    public final wm2 d;
    public final int e;

    public qu0(String str, String str2, List list, wm2 wm2Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = wm2Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wm2) {
            qu0 qu0Var = (qu0) ((wm2) obj);
            if (this.a.equals(qu0Var.a)) {
                String str = qu0Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(qu0Var.c)) {
                        wm2 wm2Var = qu0Var.d;
                        wm2 wm2Var2 = this.d;
                        if (wm2Var2 != null ? wm2Var2.equals(wm2Var) : wm2Var == null) {
                            if (this.e == qu0Var.e) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        wm2 wm2Var = this.d;
        return ((iHashCode2 ^ (wm2Var != null ? wm2Var.hashCode() : 0)) * 1000003) ^ this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exception{type=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", frames=");
        sb.append(this.c);
        sb.append(", causedBy=");
        sb.append(this.d);
        sb.append(", overflowCount=");
        return rz1.l(sb, this.e, "}");
    }
}
