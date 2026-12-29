package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public enum ng8 implements kb5 {
    /* JADX INFO: Fake field, exist only in values array */
    UNSPECIFIED(0),
    /* JADX INFO: Fake field, exist only in values array */
    MUST_USE(1),
    /* JADX INFO: Fake field, exist only in values array */
    EXPLICITLY_IGNORABLE(2);

    public final byte D;

    /* JADX WARN: Multi-variable type inference failed */
    ng8(int i) {
        this.D = i;
    }

    @Override // defpackage.kb5
    public final int a() {
        return this.D;
    }
}
