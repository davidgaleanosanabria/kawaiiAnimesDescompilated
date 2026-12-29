package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lb7 {
    public static final jb7 a;
    public static final jb7 b;

    static {
        jb7 jb7Var = null;
        try {
            jb7Var = (jb7) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = jb7Var;
        b = new jb7();
    }
}
