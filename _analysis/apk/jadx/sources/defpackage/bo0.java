package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class bo0 extends Exception {
    public bo0(String str, yn0 yn0Var) {
        super(str + " " + yn0Var);
    }

    public bo0(yn0 yn0Var) {
        this("Unhandled input format:", yn0Var);
    }
}
