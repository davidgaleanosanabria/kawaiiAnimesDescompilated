package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class z21 {
    public final wj8 a;
    public final ql5 b;
    public final f7b c;
    public final ge4 d;
    public final qr5 e;
    public final ArrayList f;
    public ii1 g;

    public z21(wj8 wj8Var, ql5 ql5Var, f7b f7bVar, ge4 ge4Var, qr5 qr5Var) {
        wj8Var.getClass();
        ql5Var.getClass();
        this.a = wj8Var;
        this.b = ql5Var;
        this.c = f7bVar;
        this.d = ge4Var;
        this.e = qr5Var;
        this.f = new ArrayList(im3.D);
        this.g = new ii1(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        obj.getClass();
        z21 z21Var = (z21) obj;
        return vc5.c(this.b, z21Var.b) && vc5.c(this.c, z21Var.c) && vc5.c(this.a, z21Var.a);
    }

    public final int hashCode() {
        f7b f7bVar = this.c;
        int iHashCode = f7bVar != null ? f7bVar.a.hashCode() : 0;
        return this.a.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append(s1.BEGIN_LIST);
        sb.append(this.e);
        sb.append(": '");
        sb.append(rl5.a(this.b));
        sb.append('\'');
        f7b f7bVar = this.c;
        if (f7bVar != null) {
            sb.append(",qualifier:");
            sb.append(f7bVar);
        }
        x4a x4aVar = kh9.I;
        wj8 wj8Var = this.a;
        if (!vc5.c(wj8Var, x4aVar)) {
            sb.append(",scope:");
            sb.append(wj8Var);
        }
        ArrayList arrayList = this.f;
        if (!arrayList.isEmpty()) {
            sb.append(",binds:");
            e02.y0(arrayList, sb, ",", null, null, new he0((byte) 23), 60);
        }
        sb.append(s1.END_LIST);
        return sb.toString();
    }
}
