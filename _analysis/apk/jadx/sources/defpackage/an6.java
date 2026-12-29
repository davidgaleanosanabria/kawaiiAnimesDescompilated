package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class an6 {
    public final dj9 a;
    public final yab b;
    public final fd0 c;
    public final ym6 d;
    public final xm6 e;
    public Object f;
    public boolean g;

    public an6(dj9 dj9Var, yab yabVar, fd0 fd0Var, ym6 ym6Var, xm6 xm6Var) {
        dj9Var.getClass();
        yabVar.getClass();
        fd0Var.getClass();
        ym6Var.getClass();
        xm6Var.getClass();
        this.a = dj9Var;
        this.b = yabVar;
        this.c = fd0Var;
        this.d = ym6Var;
        this.e = xm6Var;
    }

    public final void a() {
        synchronized (this) {
            if (this.g) {
                Object obj = this.f;
                if (obj != null) {
                    try {
                        fd0 fd0Var = this.c;
                        fd0Var.getClass();
                        fd0Var.f.getClass();
                        Context context = by1.b;
                        Object objB = context == null ? null : fd0Var.b("getInstance", null, context);
                        if (objB != null) {
                            fd0Var.c("unsubscribe", objB, obj, "max_revenue_events");
                        }
                        this.b.a(2);
                    } catch (Exception unused) {
                        yab yabVar = this.b;
                        yabVar.getClass();
                        yabVar.a(2);
                    }
                    this.f = null;
                }
                this.g = false;
            }
        }
    }
}
