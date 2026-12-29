package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kyc implements gb6 {
    public static final Object G = new Object();
    public static final l56 H = new l56((byte) 3);
    public static final boolean I;
    public static final z3c J;
    public volatile Object D;
    public volatile fyc E;
    public volatile jyc F;

    static {
        boolean z;
        z3c hycVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        I = z;
        String property = System.getProperty("java.runtime.name", "");
        if (property == null || property.contains("Android")) {
            try {
                hycVar = new iyc();
            } catch (Error | Exception unused2) {
                hycVar = new hyc();
            }
        } else {
            hycVar = new hyc();
        }
        J = hycVar;
    }

    public final void a(jyc jycVar) {
        jycVar.a = null;
        while (true) {
            jyc jycVar2 = this.F;
            if (jycVar2 != jyc.c) {
                jyc jycVar3 = null;
                while (jycVar2 != null) {
                    jyc jycVar4 = jycVar2.b;
                    if (jycVar2.a != null) {
                        jycVar3 = jycVar2;
                    } else if (jycVar3 != null) {
                        jycVar3.b = jycVar4;
                        if (jycVar3.a == null) {
                        }
                    } else if (J.W(this, jycVar2, jycVar4)) {
                    }
                    jycVar2 = jycVar4;
                }
                return;
            }
            return;
        }
    }
}
