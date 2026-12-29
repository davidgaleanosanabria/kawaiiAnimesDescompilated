package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uw3 {
    public static final sw3 a = new sw3();
    public static final sw3 b;

    static {
        sw3 sw3Var = null;
        try {
            sw3Var = (sw3) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = sw3Var;
    }
}
