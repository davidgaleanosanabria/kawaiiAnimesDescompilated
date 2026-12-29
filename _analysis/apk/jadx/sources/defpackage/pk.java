package defpackage;

import android.content.Context;
import com.unity3d.coherence.c;
import com.unity3d.coherence.e;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class pk {
    public final ph0 a;
    public final yab b;
    public final qe9 c;
    public final AtomicBoolean d;
    public final Object e;
    public e f;

    public pk(ph0 ph0Var, yab yabVar, qe9 qe9Var) {
        ph0Var.getClass();
        yabVar.getClass();
        qe9Var.getClass();
        this.a = ph0Var;
        this.b = yabVar;
        this.c = qe9Var;
        this.d = new AtomicBoolean(false);
        this.e = new Object();
    }

    public final byte[] a(int i) {
        try {
            b();
            e32 e32Var = new e32(i);
            long jA = vx6.a();
            c cVar = c.d;
            if (cVar == null) {
                throw new IllegalStateException("CoherenceLibrary not initialized — call CoherenceLibrary.init(CoherenceInitConfig) first");
            }
            byte[] bArrA = cVar.a.a(e32Var);
            if (bArrA != null) {
                jy0.s(this.c, "native_coherence_get_common_attributes_time", Double.valueOf(ri3.i(jna.c(jA))), null, null, null, null, null, 252);
            }
            return bArrA;
        } catch (Throwable unused) {
            yab yabVar = this.b;
            yabVar.getClass();
            yabVar.a(6);
            return null;
        }
    }

    public final void b() {
        if (this.d.get()) {
            return;
        }
        synchronized (this) {
            if (this.d.get()) {
                return;
            }
            this.a.getClass();
            Context context = by1.b;
            if (context == null) {
                eq2.e(this.b, "AndroidCoherenceLibraryManager: ApplicationContext not initialized");
                return;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            long jA = vx6.a();
            if (c.d == null) {
                synchronized (c.class) {
                    try {
                        if (c.d == null) {
                            c.d = new c(context);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.d.set(true);
            jy0.s(this.c, "native_coherence_init_time", Double.valueOf(ri3.i(jna.c(jA))), null, null, null, null, null, 252);
        }
    }
}
