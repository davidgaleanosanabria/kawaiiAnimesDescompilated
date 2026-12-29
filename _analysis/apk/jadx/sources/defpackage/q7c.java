package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q7c implements oac, g9c {
    public final String D;
    public final HashMap E = new HashMap();

    public q7c(String str) {
        this.D = str;
    }

    public abstract oac a(rh0 rh0Var, List list);

    @Override // defpackage.oac
    public final Iterator e() {
        return new l8c(this.E.keySet().iterator());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q7c)) {
            return false;
        }
        q7c q7cVar = (q7c) obj;
        String str = this.D;
        if (str != null) {
            return str.equals(q7cVar.D);
        }
        return false;
    }

    @Override // defpackage.oac
    public final Boolean f() {
        return Boolean.TRUE;
    }

    @Override // defpackage.oac
    public final String h() {
        return this.D;
    }

    public final int hashCode() {
        String str = this.D;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // defpackage.g9c
    public final void j(String str, oac oacVar) {
        HashMap map = this.E;
        if (oacVar == null) {
            map.remove(str);
        } else {
            map.put(str, oacVar);
        }
    }

    @Override // defpackage.g9c
    public final oac l(String str) {
        HashMap map = this.E;
        return map.containsKey(str) ? (oac) map.get(str) : oac.u;
    }

    @Override // defpackage.oac
    public final oac n(String str, rh0 rh0Var, ArrayList arrayList) {
        return "toString".equals(str) ? new zac(this.D) : g9c.s(this, new zac(str), rh0Var, arrayList);
    }

    @Override // defpackage.oac
    public final Double q() {
        return Double.valueOf(Double.NaN);
    }

    @Override // defpackage.g9c
    public final boolean u(String str) {
        return this.E.containsKey(str);
    }

    @Override // defpackage.oac
    public oac w() {
        return this;
    }
}
