package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pq8 {
    public static final qq8 a;

    static {
        qq8 qq8Var = null;
        try {
            qq8Var = (qq8) rq8.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (qq8Var == null) {
            qq8Var = new qq8();
        }
        a = qq8Var;
    }

    public static ql5 a(Class cls) {
        return a.b(cls);
    }

    public static ln5 b(rn5 rn5Var, rn5 rn5Var2) {
        qq8 qq8Var = a;
        return qq8Var.m(qq8Var.b(Map.class), Arrays.asList(rn5Var, rn5Var2), false);
    }

    public static ln5 c(Class cls) {
        qq8 qq8Var = a;
        return qq8Var.m(qq8Var.b(cls), Collections.EMPTY_LIST, false);
    }

    public static ln5 d(Class cls, rn5 rn5Var) {
        qq8 qq8Var = a;
        return qq8Var.m(qq8Var.b(cls), Collections.singletonList(rn5Var), false);
    }

    public static ln5 e(Class cls, rn5... rn5VarArr) {
        qq8 qq8Var = a;
        return qq8Var.m(qq8Var.b(cls), oj0.F0(rn5VarArr), false);
    }
}
