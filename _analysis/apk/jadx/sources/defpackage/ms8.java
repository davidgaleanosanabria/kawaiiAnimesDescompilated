package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ms8 {
    public static final <T extends i87> l87 rememberNavigationEventState(T t, List<? extends T> list, List<? extends T> list2, ae2 ae2Var, int i, int i2) {
        l87 l87Var;
        int i3 = i2 & 2;
        im3 im3Var = im3.D;
        if (i3 != 0) {
            list = im3Var;
        }
        if ((i2 & 4) != 0) {
            list2 = im3Var;
        }
        yf4 yf4Var = (yf4) ae2Var;
        Object objX = yf4Var.X();
        u89 u89Var = yd2.a;
        if (objX == u89Var) {
            objX = new l87(t, list, list2);
            yf4Var.w0(objX);
        }
        l87 l87Var2 = (l87) objX;
        boolean zJ = ((((i & 14) ^ 6) > 4 && yf4Var.j(t)) || (i & 6) == 4) | yf4Var.j(list) | yf4Var.j(list2);
        Object objX2 = yf4Var.X();
        if (zJ || objX2 == u89Var) {
            List<? extends T> list3 = list;
            l87Var = l87Var2;
            n8 n8Var = new n8((Object) l87Var, (Object) t, (Object) list3, (Object) list2, (byte) 13);
            yf4Var.w0(n8Var);
            objX2 = n8Var;
        } else {
            l87Var = l87Var2;
        }
        pk3.SideEffect((sd4) objX2, yf4Var, 0);
        return l87Var;
    }
}
