package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ica {
    public static final boolean a;
    public static final boolean b;
    public static final boolean c;

    static {
        Object tw8Var;
        Object tw8Var2;
        Object tw8Var3;
        try {
            tw8Var = System.getProperty("kotlin.reflect.jvm.useK1Implementation");
        } catch (Throwable th) {
            tw8Var = new tw8(th);
        }
        if (tw8Var instanceof tw8) {
            tw8Var = null;
        }
        String str = (String) tw8Var;
        boolean z = false;
        a = str != null && Boolean.parseBoolean(str);
        try {
            tw8Var2 = System.getProperty("kotlin.reflect.jvm.newFakeOverridesImplementation");
        } catch (Throwable th2) {
            tw8Var2 = new tw8(th2);
        }
        if (tw8Var2 instanceof tw8) {
            tw8Var2 = null;
        }
        String str2 = (String) tw8Var2;
        b = str2 != null && Boolean.parseBoolean(str2);
        try {
            tw8Var3 = System.getProperty("kotlin.reflect.jvm.loadMetadataDirectly");
        } catch (Throwable th3) {
            tw8Var3 = new tw8(th3);
        }
        String str3 = (String) (tw8Var3 instanceof tw8 ? null : tw8Var3);
        if (str3 != null && Boolean.parseBoolean(str3)) {
            z = true;
        }
        c = z;
    }
}
