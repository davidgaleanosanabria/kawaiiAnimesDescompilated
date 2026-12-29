package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x4c {
    public static final String[] a = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};
    public static final z4c b;

    static {
        z4c z4cVar;
        for (int i = 0; i < 2; i++) {
            z4cVar = null;
            try {
                z4cVar = (z4c) Class.forName(a[i]).asSubclass(z4c.class).getDeclaredConstructor(null).newInstance(null);
            } catch (Throwable unused) {
            }
            if (z4cVar != null) {
                b = z4cVar;
            }
        }
        z4cVar = new z4c();
        b = z4cVar;
    }
}
