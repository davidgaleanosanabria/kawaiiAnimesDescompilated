package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vw3 {
    public static final tw3 a = new tw3();
    public static final tw3 b;

    static {
        tw3 tw3Var = null;
        try {
            tw3Var = (tw3) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = tw3Var;
    }
}
