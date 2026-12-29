package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class tw1 {
    public static final tw1 b = new tw1(0);
    public static final tw1 c = new tw1(1);
    public static final tw1 d = new tw1(2);
    public final /* synthetic */ byte a;

    public /* synthetic */ tw1(byte b2) {
        this.a = b2;
    }

    public static String a(rw1 rw1Var) {
        String strN;
        p47 name = rw1Var.getName();
        name.getClass();
        String strL = fpc.L(name);
        if (!(rw1Var instanceof x6b)) {
            qs2 qs2VarH = rw1Var.h();
            qs2VarH.getClass();
            if (qs2VarH instanceof fx6) {
                strN = a((rw1) qs2VarH);
            } else if (qs2VarH instanceof vn7) {
                ec4 ec4Var = ((wn7) ((vn7) qs2VarH)).H.a;
                ec4Var.getClass();
                strN = fpc.N(ec4.f(ec4Var));
            } else {
                strN = null;
            }
            if (strN != null && !strN.equals("")) {
                return ll7.m(strN, '.', strL);
            }
        }
        return strL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [qs2, rw1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [qs2] */
    /* JADX WARN: Type inference failed for: r2v3, types: [qs2] */
    public final String b(rw1 rw1Var, b33 b33Var) {
        switch (this.a) {
            case 0:
                if (rw1Var instanceof x6b) {
                    p47 name = ((x6b) rw1Var).getName();
                    name.getClass();
                    return b33Var.N(name, false);
                }
                ec4 ec4VarF = i33.f(rw1Var);
                ec4VarF.getClass();
                return b33Var.n(fpc.N(ec4.f(ec4VarF)));
            case 1:
                if (rw1Var instanceof x6b) {
                    p47 name2 = ((x6b) rw1Var).getName();
                    name2.getClass();
                    return b33Var.N(name2, false);
                }
                ArrayList arrayList = new ArrayList();
                do {
                    arrayList.add(rw1Var.getName());
                    rw1Var = rw1Var.h();
                } while (rw1Var instanceof fx6);
                return fpc.N(new zx8(arrayList));
            default:
                return a(rw1Var);
        }
    }
}
