package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rk6 {
    public static final pk6 a;
    public static final pk6 b;

    static {
        pk6 pk6Var = null;
        try {
            pk6Var = (pk6) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = pk6Var;
        b = new pk6();
    }
}
