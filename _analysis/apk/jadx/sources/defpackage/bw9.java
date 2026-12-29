package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class bw9 {
    public static sp7 a(Object obj) {
        return new sp7(obj, zf7.I);
    }

    public static final <T> x0a rememberUpdatedState(T t, ae2 ae2Var, int i) {
        yf4 yf4Var = (yf4) ae2Var;
        Object objX = yf4Var.X();
        if (objX == yd2.a) {
            objX = a(t);
            yf4Var.w0(objX);
        }
        h37 h37Var = (h37) objX;
        h37Var.setValue(t);
        return h37Var;
    }
}
