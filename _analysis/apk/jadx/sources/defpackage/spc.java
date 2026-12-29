package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class spc {
    public static final Object i = new Object();
    public static final AtomicReference j = new AtomicReference();
    public static volatile spc k = null;
    public static final r8a l = rd8.r(aqc.D);
    public final pq7 a = new pq7((byte) 25);
    public final Context b;
    public final r8a c;
    public final r8a d;
    public final r8a e;
    public final pvc f;
    public final r8a g;
    public final ouc h;

    public spc(Context context, r8a r8aVar, r8a r8aVar2, qpc qpcVar, r8a r8aVar3, qpc qpcVar2) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        r8aVar.getClass();
        r8aVar2.getClass();
        qpcVar.getClass();
        r8aVar3.getClass();
        qpcVar2.getClass();
        r8a r8aVarR = rd8.r(r8aVar);
        r8a r8aVarR2 = rd8.r(r8aVar2);
        r8a r8aVarR3 = rd8.r(new vpc(qpcVar, (byte) 1));
        rd8.r(r8aVar3);
        r8a r8aVarR4 = rd8.r(qpcVar2);
        this.b = applicationContext;
        this.c = r8aVarR;
        this.d = r8aVarR2;
        this.e = r8aVarR3;
        this.f = new pvc(applicationContext, r8aVarR, r8aVarR2);
        this.g = r8aVarR4;
        this.h = new ouc(applicationContext, r8aVarR, r8aVarR3, r8aVarR2);
    }

    public static void b() {
        synchronized (z3c.e) {
        }
        if (j.get() == null && z3c.f == null) {
            z3c.f = new oh0((byte) 22);
        }
    }

    public final ey6 a() {
        return (ey6) this.c.get();
    }
}
