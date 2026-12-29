package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public enum yk5 implements kb5 {
    NONE(0),
    INTERNAL_TO_CLASS_ID(1),
    DESC_TO_CLASS_ID(2);

    public final byte D;

    /* JADX WARN: Multi-variable type inference failed */
    yk5(int i) {
        this.D = i;
    }

    @Override // defpackage.kb5
    public final int a() {
        return this.D;
    }
}
