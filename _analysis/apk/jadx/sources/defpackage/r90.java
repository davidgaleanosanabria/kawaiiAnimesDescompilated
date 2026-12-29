package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public enum r90 {
    NO_ARGUMENTS(3),
    /* JADX INFO: Fake field, exist only in values array */
    UNLESS_EMPTY(2),
    /* JADX INFO: Fake field, exist only in values array */
    ALWAYS_PARENTHESIZED(true, true);

    public final boolean D;
    public final boolean E;

    /* synthetic */ r90(int i) {
        this((i & 1) == 0, false);
    }

    r90(boolean z, boolean z2) {
        this.D = z;
        this.E = z2;
    }
}
