package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public enum wu6 implements mh8 {
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN_OS(0),
    ANDROID(1),
    /* JADX INFO: Fake field, exist only in values array */
    IOS(2),
    /* JADX INFO: Fake field, exist only in values array */
    WEB(3);

    public final byte D;

    /* JADX WARN: Multi-variable type inference failed */
    wu6(int i) {
        this.D = i;
    }

    @Override // defpackage.mh8
    public final int a() {
        return this.D;
    }
}
