package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qk6 {
    public static final ok6 a;
    public static final ok6 b;

    static {
        ok6 ok6Var = null;
        try {
            ok6Var = (ok6) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ok6Var;
        b = new ok6();
    }
}
