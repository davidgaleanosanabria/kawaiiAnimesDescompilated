package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class aq7 extends Exception {
    public final String D;

    public aq7(String str) {
        super(str);
        this.D = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.D;
    }
}
