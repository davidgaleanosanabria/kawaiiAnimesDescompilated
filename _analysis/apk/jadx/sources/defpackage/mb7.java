package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mb7 {
    public static final kb7 a;
    public static final kb7 b;

    static {
        kb7 kb7Var = null;
        try {
            kb7Var = (kb7) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = kb7Var;
        b = new kb7();
    }
}
