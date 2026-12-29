package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class qq8 {
    public ql5 b(Class cls) {
        return new iw1(cls);
    }

    public hm5 c(Class cls) {
        return new ao7(cls);
    }

    public ln5 d(ln5 ln5Var) {
        g7b g7bVar = (g7b) ln5Var;
        gm5 gm5VarU = ln5Var.u();
        List listT = ln5Var.t();
        g7bVar.getClass();
        return new g7b(gm5VarU, listT, g7bVar.F | 2);
    }

    public String j(re4 re4Var) {
        String string = re4Var.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String k(kb6 kb6Var) {
        return j(kb6Var);
    }

    public void l(nn5 nn5Var, List list) {
        a7b a7bVar = (a7b) nn5Var;
        a7bVar.getClass();
        list.getClass();
        if (a7bVar.H == null) {
            a7bVar.H = list;
        } else {
            rj6.o("Upper bounds of type parameter '", a7bVar, "' have already been initialized.");
        }
    }

    public ln5 m(gm5 gm5Var, List list, boolean z) {
        gm5Var.getClass();
        list.getClass();
        return new g7b(gm5Var, list, z ? 1 : 0);
    }

    public nn5 n(ql5 ql5Var) {
        return new a7b(ql5Var);
    }

    public lm5 a(cf4 cf4Var) {
        return cf4Var;
    }

    public tm5 e(zq zqVar) {
        return zqVar;
    }

    public vm5 f(v27 v27Var) {
        return v27Var;
    }

    public gn5 g(bl3 bl3Var) {
        return bl3Var;
    }

    public in5 h(se8 se8Var) {
        return se8Var;
    }

    public jn5 i(ue8 ue8Var) {
        return ue8Var;
    }
}
