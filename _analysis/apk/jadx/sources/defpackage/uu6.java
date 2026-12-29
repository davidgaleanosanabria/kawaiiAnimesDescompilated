package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public enum uu6 implements mh8 {
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    /* JADX INFO: Fake field, exist only in values array */
    MESSAGE_OPEN(2);

    public final byte D;

    /* JADX WARN: Multi-variable type inference failed */
    uu6(int i) {
        this.D = i;
    }

    @Override // defpackage.mh8
    public final int a() {
        return this.D;
    }
}
