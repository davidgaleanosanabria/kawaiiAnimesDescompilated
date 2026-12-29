package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qk4 {
    public final Context a;
    public final String b;
    public final sm0 c;
    public final tk6 d;
    public final oa0 e;
    public final tb0 f;
    public final Looper g;
    public final int h;
    public final fwc i;
    public final tk4 j;

    public qk4(Context context, tk6 tk6Var, oa0 oa0Var, pk4 pk4Var) {
        c6c.m(context, "Null context is not permitted.");
        c6c.m(tk6Var, "Api must not be null.");
        c6c.m(pk4Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        c6c.m(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        String strC = (i < 30 || i < 30) ? null : k5.c(context);
        this.b = strC;
        this.c = i >= 31 ? new sm0(context.getAttributionSource()) : null;
        this.d = tk6Var;
        this.e = oa0Var;
        this.g = pk4Var.b;
        this.f = new tb0(tk6Var, oa0Var, strC);
        tk4 tk4VarE = tk4.e(applicationContext);
        this.j = tk4VarE;
        this.h = tk4VarE.M.getAndIncrement();
        this.i = pk4Var.a;
        kr8 kr8Var = tk4VarE.T;
        kr8Var.sendMessage(kr8Var.obtainMessage(7, this));
    }

    public final jr6 a() {
        jr6 jr6Var = new jr6((byte) 10, false);
        Set set = Collections.EMPTY_SET;
        mj0 mj0Var = (mj0) jr6Var.E;
        if (mj0Var == null) {
            mj0Var = new mj0(0);
            jr6Var.E = mj0Var;
        }
        mj0Var.addAll(set);
        Context context = this.a;
        jr6Var.G = context.getClass().getName();
        jr6Var.F = context.getPackageName();
        return jr6Var;
    }

    public final qxc b(i95 i95Var) {
        c6c.m((pb6) ((f0c) i95Var.E).a.b, "Listener has already been released.");
        aca acaVar = (aca) i95Var.F;
        c6c.m((pb6) acaVar.E, "Listener has already been released.");
        f0c f0cVar = (f0c) i95Var.E;
        tk4 tk4Var = this.j;
        tk4Var.getClass();
        tda tdaVar = new tda();
        tk4Var.b(tdaVar, f0cVar.d, this);
        d0c d0cVar = new d0c(new k0c(new e0c(f0cVar, acaVar), tdaVar), tk4Var.N.get(), this);
        kr8 kr8Var = tk4Var.T;
        kr8Var.sendMessage(kr8Var.obtainMessage(8, d0cVar));
        return tdaVar.a;
    }

    public final cl4 c(Object obj, String str) {
        Looper looper = this.g;
        c6c.m(obj, "Listener must not be null");
        c6c.m(looper, "Looper must not be null");
        cl4 cl4Var = new cl4();
        cl4Var.a = new tt3(looper);
        c6c.m(obj, "Listener must not be null");
        c6c.i(str);
        cl4Var.b = new pb6(obj, str);
        return cl4Var;
    }

    public final qxc d(int i, h0c h0cVar) {
        tda tdaVar = new tda();
        tk4 tk4Var = this.j;
        tk4Var.getClass();
        tk4Var.b(tdaVar, h0cVar.c, this);
        d0c d0cVar = new d0c(new m0c(i, h0cVar, tdaVar, this.i), tk4Var.N.get(), this);
        kr8 kr8Var = tk4Var.T;
        kr8Var.sendMessage(kr8Var.obtainMessage(4, d0cVar));
        return tdaVar.a;
    }
}
