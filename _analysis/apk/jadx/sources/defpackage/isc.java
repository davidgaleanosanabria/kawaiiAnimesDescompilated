package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Build;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class isc implements r8a {
    public final String D;
    public final cl4 E;
    public volatile int F = -1;
    public fj7 G;

    public isc(String str, cl4 cl4Var) {
        this.D = str;
        this.E = cl4Var;
    }

    public /* synthetic */ Object a() {
        return Double.valueOf(-3.0d);
    }

    public /* synthetic */ Object b(String str) {
        return Boolean.valueOf(Boolean.parseBoolean(str));
    }

    public /* synthetic */ Object c(Object obj) {
        return (Boolean) obj;
    }

    public abstract Object d();

    public abstract void e(Object obj);

    /* JADX WARN: Code duplicated, block: B:125:0x0199 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0139  */
    /* JADX WARN: Code duplicated, block: B:71:0x013c A[Catch: all -> 0x01c5, TryCatch #1 {all -> 0x01c5, blocks: (B:38:0x00b2, B:40:0x00b6, B:42:0x00c8, B:44:0x00d4, B:46:0x00e6, B:47:0x00f0, B:51:0x0106, B:52:0x0107, B:54:0x010b, B:61:0x012a, B:71:0x013c, B:72:0x0142, B:74:0x014a, B:76:0x0158, B:78:0x0166, B:80:0x016e, B:81:0x0187, B:83:0x0199, B:86:0x01a3, B:90:0x01ad, B:92:0x01b3, B:93:0x01b8, B:85:0x019e, B:63:0x012f, B:58:0x0120, B:55:0x0118, B:66:0x0136, B:95:0x01ba, B:48:0x00f1, B:50:0x00fd), top: B:118:0x00b2, inners: #0, #3, #6 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x014a A[Catch: all -> 0x01c5, TryCatch #1 {all -> 0x01c5, blocks: (B:38:0x00b2, B:40:0x00b6, B:42:0x00c8, B:44:0x00d4, B:46:0x00e6, B:47:0x00f0, B:51:0x0106, B:52:0x0107, B:54:0x010b, B:61:0x012a, B:71:0x013c, B:72:0x0142, B:74:0x014a, B:76:0x0158, B:78:0x0166, B:80:0x016e, B:81:0x0187, B:83:0x0199, B:86:0x01a3, B:90:0x01ad, B:92:0x01b3, B:93:0x01b8, B:85:0x019e, B:63:0x012f, B:58:0x0120, B:55:0x0118, B:66:0x0136, B:95:0x01ba, B:48:0x00f1, B:50:0x00fd), top: B:118:0x00b2, inners: #0, #3, #6 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ad A[Catch: all -> 0x01c5, TryCatch #1 {all -> 0x01c5, blocks: (B:38:0x00b2, B:40:0x00b6, B:42:0x00c8, B:44:0x00d4, B:46:0x00e6, B:47:0x00f0, B:51:0x0106, B:52:0x0107, B:54:0x010b, B:61:0x012a, B:71:0x013c, B:72:0x0142, B:74:0x014a, B:76:0x0158, B:78:0x0166, B:80:0x016e, B:81:0x0187, B:83:0x0199, B:86:0x01a3, B:90:0x01ad, B:92:0x01b3, B:93:0x01b8, B:85:0x019e, B:63:0x012f, B:58:0x0120, B:55:0x0118, B:66:0x0136, B:95:0x01ba, B:48:0x00f1, B:50:0x00fd), top: B:118:0x00b2, inners: #0, #3, #6 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01b3 A[Catch: all -> 0x01c5, TryCatch #1 {all -> 0x01c5, blocks: (B:38:0x00b2, B:40:0x00b6, B:42:0x00c8, B:44:0x00d4, B:46:0x00e6, B:47:0x00f0, B:51:0x0106, B:52:0x0107, B:54:0x010b, B:61:0x012a, B:71:0x013c, B:72:0x0142, B:74:0x014a, B:76:0x0158, B:78:0x0166, B:80:0x016e, B:81:0x0187, B:83:0x0199, B:86:0x01a3, B:90:0x01ad, B:92:0x01b3, B:93:0x01b8, B:85:0x019e, B:63:0x012f, B:58:0x0120, B:55:0x0118, B:66:0x0136, B:95:0x01ba, B:48:0x00f1, B:50:0x00fd), top: B:118:0x00b2, inners: #0, #3, #6 }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.r8a
    public final Object get() {
        otc otcVarB;
        Object objA;
        String str;
        Object obj;
        Uri uri;
        wp9 wp9Var;
        spc spcVar;
        Application application;
        if (z3c.g == null) {
            Object obj2 = spc.i;
            z3c.g = new oh0((byte) 22);
        }
        Context context = (Context) spc.j.get();
        Object objC = null;
        if (context == null) {
            synchronized (z3c.e) {
            }
            fi3.n("Must call PhenotypeContext.setContext() first");
            return null;
        }
        spc spcVar2 = spc.k;
        byte b = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (spcVar2 == null) {
            Context applicationContext = context.getApplicationContext();
            try {
                applicationContext.getClass();
                Context applicationContext2 = applicationContext.getApplicationContext();
                if (!(applicationContext2 instanceof Application)) {
                    Context baseContext = applicationContext2;
                    while (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        if (baseContext instanceof Application) {
                            application = (Application) baseContext;
                        }
                    }
                    throw new IllegalStateException("Could not find an Application in the given context: ".concat(String.valueOf(applicationContext2)));
                }
                application = (Application) applicationContext2;
                Class<?> cls = application.getClass();
                new StringBuilder(String.valueOf(cls).length() + 72);
                cls.toString();
                throw new IllegalStateException("Given application context does not implement GeneratedComponentManager: ".concat(String.valueOf(cls)));
            } catch (IllegalStateException unused) {
                synchronized (spc.i) {
                    if (spc.k != null) {
                        spcVar = spc.k;
                    } else {
                        spcVar = (spc) new upc(applicationContext, b).get();
                        spc.k = spcVar;
                        zab.D(Level.CONFIG, spcVar.a(), null, "Application doesn't implement PhenotypeApplication interface, falling back to globally set context. See go/phenotype-flag#process-stable-init for more info.", new Object[0]);
                    }
                    spcVar2 = spcVar;
                }
            }
        }
        int i = this.F;
        if (i == -1 || i < ((AtomicInteger) this.G.E).get()) {
            synchronized (this) {
                try {
                    int i2 = this.F;
                    if (i2 == -1) {
                        spc.b();
                        spcVar2.getClass();
                        otcVarB = this.E.b(spcVar2);
                        this.G = otcVarB.f;
                    } else {
                        otcVarB = null;
                    }
                    int i3 = ((AtomicInteger) this.G.E).get();
                    if (i2 < i3) {
                        spc.b();
                        spcVar2.getClass();
                        kl7 kl7VarS = npc.S(spcVar2.b);
                        if (kl7VarS.b()) {
                            mpc mpcVar = (mpc) kl7VarS.a();
                            Boolean bool = opc.a;
                            synchronized (opc.class) {
                                try {
                                    ij0 ij0Var = opc.b;
                                    uri = (Uri) ij0Var.get("com.google.android.gms.measurement");
                                    if (uri == null) {
                                        uri = Uri.parse("content://com.google.android.gms.phenotype/com.google.android.gms.measurement");
                                        ij0Var.put("com.google.android.gms.measurement", uri);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            String str2 = this.D;
                            if (uri != null) {
                                wp9Var = (wp9) mpcVar.a.get(uri.toString());
                            } else {
                                mpcVar.getClass();
                                wp9Var = null;
                            }
                            String str3 = wp9Var == null ? null : (String) wp9Var.get(str2);
                            if (str3 != null) {
                                try {
                                    objA = b(str3);
                                } catch (IOException | IllegalArgumentException unused2) {
                                    "Invalid Phenotype flag value for flag ".concat(this.D);
                                    objA = null;
                                }
                                if (otcVarB == null) {
                                    otcVarB = this.E.b(spcVar2);
                                }
                                str = otcVarB.c;
                                if (Build.VERSION.SDK_INT >= 26 && !spcVar2.b.getPackageName().equals("com.android.vending") && !spcVar2.b.getPackageName().equals("com.google.android.wearable.app.cn") && !str.startsWith("com.google.android.gms.measurement#")) {
                                    gb6 gb6VarB = spcVar2.a().b(new roc((byte) 10, (Object) spcVar2, (Object) str, (boolean) (objArr2 == true ? 1 : 0)));
                                    gb6VarB.addListener(new duc(gb6VarB, objArr == true ? 1 : 0), u63.D);
                                }
                                obj = ((yr8) otcVarB.a().G).get(this.D);
                                if (obj != null) {
                                    try {
                                        objC = c(obj);
                                    } catch (IOException | ClassCastException unused3) {
                                        "Invalid Phenotype flag value for flag ".concat(this.D);
                                    }
                                }
                                if (true != kl7VarS.b()) {
                                    objA = objC;
                                }
                                if (objA == null) {
                                    objA = a();
                                }
                                if (objA != null) {
                                    e(objA);
                                    this.F = i3;
                                }
                            } else {
                                objA = null;
                                if (otcVarB == null) {
                                    otcVarB = this.E.b(spcVar2);
                                }
                                str = otcVarB.c;
                                if (Build.VERSION.SDK_INT >= 26) {
                                    gb6 gb6VarB2 = spcVar2.a().b(new roc((byte) 10, (Object) spcVar2, (Object) str, (boolean) (objArr2 == true ? 1 : 0)));
                                    gb6VarB2.addListener(new duc(gb6VarB2, objArr == true ? 1 : 0), u63.D);
                                }
                                obj = ((yr8) otcVarB.a().G).get(this.D);
                                if (obj != null) {
                                    objC = c(obj);
                                }
                                if (true != kl7VarS.b()) {
                                    objA = objC;
                                }
                                if (objA == null) {
                                    objA = a();
                                }
                                if (objA != null) {
                                    e(objA);
                                    this.F = i3;
                                }
                            }
                        } else {
                            objA = null;
                            if (otcVarB == null) {
                                otcVarB = this.E.b(spcVar2);
                            }
                            str = otcVarB.c;
                            if (Build.VERSION.SDK_INT >= 26) {
                                gb6 gb6VarB3 = spcVar2.a().b(new roc((byte) 10, (Object) spcVar2, (Object) str, (boolean) (objArr2 == true ? 1 : 0)));
                                gb6VarB3.addListener(new duc(gb6VarB3, objArr == true ? 1 : 0), u63.D);
                            }
                            obj = ((yr8) otcVarB.a().G).get(this.D);
                            if (obj != null) {
                                objC = c(obj);
                            }
                            if (true != kl7VarS.b()) {
                                objA = objC;
                            }
                            if (objA == null) {
                                objA = a();
                            }
                            if (objA != null) {
                                e(objA);
                                this.F = i3;
                            }
                        }
                    } else {
                        objA = d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            objA = d();
        }
        objA.getClass();
        return objA;
    }
}
