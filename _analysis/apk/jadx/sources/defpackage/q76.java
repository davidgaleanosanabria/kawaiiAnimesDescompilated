package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public enum q76 {
    OBJ(s1.BEGIN_OBJ, s1.END_OBJ),
    LIST(s1.BEGIN_LIST, s1.END_LIST),
    MAP(s1.BEGIN_OBJ, s1.END_OBJ),
    POLY_OBJ(s1.BEGIN_LIST, s1.END_LIST);

    private static final /* synthetic */ uo3 $ENTRIES = g95.t(values());
    public final char begin;
    public final char end;

    q76(char c, char c2) {
        this.begin = c;
        this.end = c2;
    }

    public static uo3 getEntries() {
        return $ENTRIES;
    }
}
