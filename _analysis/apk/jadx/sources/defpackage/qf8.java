package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public enum qf8 implements kb5 {
    CONCLUSION_CONDITION(0),
    RETURNS_CONDITION(1),
    HOLDSIN_CONDITION(2);

    public final byte D;

    /* JADX WARN: Multi-variable type inference failed */
    qf8(int i) {
        this.D = i;
    }

    @Override // defpackage.kb5
    public final int a() {
        return this.D;
    }
}
