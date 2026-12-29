package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class co9 {
    public static final co9 a = new co9();

    public final long getContainerColor(ae2 ae2Var, int i) {
        return w02.getValue(36, ae2Var, 0);
    }

    public final long getContentColor(ae2 ae2Var, int i) {
        return w02.m443contentColorForek8zF_U(getContainerColor(ae2Var, i & 14), ae2Var, 0);
    }

    public final dtb getWindowInsets(ae2 ae2Var, int i) {
        return new q96(yba.getSystemBarsForVisualComponents(ctb.a, ae2Var, 6), 47);
    }
}
