package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public enum eu8 {
    E("ignore"),
    F("warn"),
    G("strict");

    public final String D;

    eu8(String str) {
        this.D = str;
    }

    public final boolean a() {
        return this == F;
    }
}
