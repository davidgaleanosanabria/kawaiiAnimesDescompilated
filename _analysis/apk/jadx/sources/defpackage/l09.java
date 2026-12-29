package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class l09 extends mh0 {
    public final l09 S;
    public final sm2 T;
    public final ArrayList U;
    public mh0 V;
    public final ArrayList W;

    public l09(l09 l09Var, sm2 sm2Var, boolean z, rh0 rh0Var) {
        super(z, rh0Var);
        this.S = l09Var;
        this.T = sm2Var;
        this.U = new ArrayList();
        this.W = new ArrayList();
    }

    @Override // defpackage.st7
    public final void a() {
        u();
    }

    public final l09 r(sm2 sm2Var) {
        Object next;
        ArrayList arrayList = this.U;
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((l09) next).T.equals(sm2Var));
        l09 l09Var = (l09) next;
        if (l09Var != null) {
            return l09Var;
        }
        l09 l09Var2 = new l09(this, sm2Var, this.I, this.J);
        arrayList.add(l09Var2);
        return l09Var2;
    }

    public final void s(ge4 ge4Var) {
        ge4Var.getClass();
        this.W.add(ge4Var);
        this.V = null;
    }

    public final String toString() {
        l09 l09Var = this.S;
        String string = l09Var != null ? l09Var.toString() : null;
        sm2 sm2Var = this.T;
        if (string == null) {
            if (sm2Var instanceof jua) {
                return "/";
            }
            return "/" + sm2Var;
        }
        if (sm2Var instanceof jua) {
            return r5a.L0(string, '/') ? string : string.concat("/");
        }
        if (r5a.L0(string, '/')) {
            return string + sm2Var;
        }
        return string + '/' + sm2Var;
    }

    public final void u() {
        this.V = null;
        Iterator it = this.U.iterator();
        while (it.hasNext()) {
            ((l09) it.next()).u();
        }
    }
}
