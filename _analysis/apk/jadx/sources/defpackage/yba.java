package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yba {
    public static final dtb getSystemBarsForVisualComponents(ctb ctbVar, ae2 ae2Var, int i) {
        int i2 = i & 14;
        return new lab(xub.getSystemBars(ctbVar, ae2Var, i2), xub.getDisplayCutout(ctbVar, ae2Var, i2));
    }
}
