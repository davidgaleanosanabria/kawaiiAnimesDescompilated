package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public enum gt3 implements jf7 {
    /* JADX INFO: Fake field, exist only in values array */
    EVENT_TYPE_UNKNOWN(0),
    SESSION_START(1);

    public final boolean D;

    /* JADX WARN: Multi-variable type inference failed */
    gt3(int i) {
        this.D = i;
    }

    @Override // defpackage.jf7
    public final int a() {
        return this.D ? 1 : 0;
    }
}
