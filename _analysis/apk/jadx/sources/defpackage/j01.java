package defpackage;

import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.a;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j01 {
    public static final qy3[] z = new qy3[0];
    public yb b;
    public final Context c;
    public final Looper d;
    public final jvc e;
    public final a f;
    public final ybc g;
    public q3c j;
    public i01 k;
    public IInterface l;
    public rfc n;
    public final g01 p;
    public final h01 q;
    public final short r;
    public final String s;
    public volatile String t;
    public volatile sm0 u;
    public volatile String a = null;
    public final Object h = new Object();
    public final Object i = new Object();
    public final ArrayList m = new ArrayList();
    public byte o = 1;
    public bg2 v = null;
    public volatile klc w = null;
    public final AtomicInteger x = new AtomicInteger(0);
    public volatile int y = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public j01(Context context, Looper looper, jvc jvcVar, a aVar, int i, g01 g01Var, h01 h01Var, String str) {
        c6c.m(context, "Context must not be null");
        this.c = context;
        c6c.m(looper, "Looper must not be null");
        this.d = looper;
        c6c.m(jvcVar, "Supervisor must not be null");
        this.e = jvcVar;
        c6c.m(aVar, "API availability must not be null");
        this.f = aVar;
        this.g = new ybc(this, looper);
        this.r = i;
        this.p = g01Var;
        this.q = h01Var;
        this.s = str;
    }

    public final void a() {
        int iB = this.f.b(this.c, j());
        if (iB == 0) {
            this.k = new cdc(this);
            y(2, null, -1);
            return;
        }
        y(1, null, -1);
        this.k = new cdc(this);
        int i = this.x.get();
        ybc ybcVar = this.g;
        ybcVar.sendMessage(ybcVar.obtainMessage(3, i, iB, null));
    }

    public IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof j0c ? (j0c) iInterfaceQueryLocalInterface : new j0c(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 0);
    }

    public void c() {
        ybc ybcVar = this.g;
        if (ybcVar != null) {
            ybcVar.removeCallbacksAndMessages(null);
        }
        this.x.incrementAndGet();
        ArrayList arrayList = this.m;
        synchronized (arrayList) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                e1c e1cVar = (e1c) arrayList.get(i);
                synchronized (e1cVar) {
                    try {
                        e1cVar.a = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            arrayList.clear();
        }
        synchronized (this.i) {
            this.j = null;
        }
        y(1, null, -1);
    }

    public final void d(String str) {
        this.a = str;
        c();
    }

    public Account e() {
        return null;
    }

    public qy3[] f() {
        return z;
    }

    public Executor g() {
        return null;
    }

    public Bundle h() {
        return null;
    }

    public Bundle i() {
        return new Bundle();
    }

    public int j() {
        return 12451000;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(zz4 zz4Var, Set set) {
        AttributionSource attributionSource;
        Bundle bundleI = i();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.u == null || (attributionSource = this.u.a) == null || attributionSource.getAttributionTag() == null) ? this.t : attributionSource.getAttributionTag();
        String str = attributionTag;
        short s = this.r;
        int i = a.a;
        Scope[] scopeArr = oj4.R;
        Bundle bundle = new Bundle();
        qy3[] qy3VarArr = oj4.S;
        oj4 oj4Var = new oj4(6, s, i, null, null, scopeArr, bundle, null, qy3VarArr, qy3VarArr, true, 0, false, str);
        oj4Var.G = this.c.getPackageName();
        oj4Var.J = bundleI;
        if (set != null) {
            oj4Var.I = (Scope[]) set.toArray(new Scope[0]);
        }
        if (u()) {
            Account accountE = e();
            if (accountE == null) {
                accountE = new Account("<<default account>>", "com.google");
            }
            oj4Var.K = accountE;
            if (zz4Var != 0) {
                oj4Var.H = ((fzb) zz4Var).c;
            }
        }
        oj4Var.L = z;
        oj4Var.M = f();
        if (v()) {
            oj4Var.P = true;
        }
        try {
            try {
                synchronized (this.i) {
                    q3c q3cVar = this.j;
                    if (q3cVar != null) {
                        q3cVar.a(new uec(this, this.x.get()), oj4Var);
                    }
                }
            } catch (RemoteException | RuntimeException unused) {
                t(8, null, null, this.x.get());
            }
        } catch (DeadObjectException unused2) {
            int i2 = this.x.get();
            ybc ybcVar = this.g;
            ybcVar.sendMessage(ybcVar.obtainMessage(6, i2, 3));
        } catch (SecurityException e) {
            throw e;
        }
    }

    public Set l() {
        return Collections.EMPTY_SET;
    }

    public final IInterface m() {
        IInterface iInterface;
        synchronized (this.h) {
            if (this.o == 5) {
                throw new DeadObjectException();
            }
            if (!q()) {
                throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
            }
            iInterface = this.l;
            c6c.m(iInterface, "Client is connected but service is null");
        }
        return iInterface;
    }

    public String n() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    public String o() {
        return "com.google.android.gms.signin.service.START";
    }

    public boolean p() {
        return j() >= 211700000;
    }

    public final boolean q() {
        boolean z2;
        synchronized (this.h) {
            z2 = this.o == 4;
        }
        return z2;
    }

    public final boolean r() {
        boolean z2;
        synchronized (this.h) {
            byte b = this.o;
            z2 = true;
            if (b != 2 && b != 3) {
                z2 = false;
            }
        }
        return z2;
    }

    public void s(bg2 bg2Var) {
        int i = bg2Var.E;
        System.currentTimeMillis();
    }

    public void t(int i, IBinder iBinder, Bundle bundle, int i2) {
        bgc bgcVar = new bgc(this, i, iBinder, bundle, i2);
        ybc ybcVar = this.g;
        ybcVar.sendMessage(ybcVar.obtainMessage(1, i2, -1, bgcVar));
    }

    public boolean u() {
        return false;
    }

    public boolean v() {
        return this instanceof moc;
    }

    public final String w() {
        String str = this.s;
        return str == null ? this.c.getClass().getName() : str;
    }

    public final /* synthetic */ boolean x(int i, int i2, IInterface iInterface, int i3) {
        synchronized (this.h) {
            if (this.o != i) {
                return false;
            }
            return y(i2, iInterface, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean y(int i, IInterface iInterface, int i2) {
        yb ybVar;
        c6c.f((i == 4) == (iInterface != null));
        synchronized (this.h) {
            if (i2 != -1) {
                if (i2 != this.x.get()) {
                    return false;
                }
            }
            byte b = i;
            if (i == 2) {
                this.y = -1;
                b = 2;
            }
            this.o = b;
            this.l = iInterface;
            Bundle bundle = null;
            if (b == 1) {
                rfc rfcVar = this.n;
                if (rfcVar != null) {
                    jvc jvcVar = this.e;
                    String str = this.b.b;
                    c6c.l(str);
                    this.b.getClass();
                    w();
                    jvcVar.d(new gqc(str, this.b.c), rfcVar);
                    this.n = null;
                }
            } else if (b == 2 || b == 3) {
                rfc rfcVar2 = this.n;
                if (rfcVar2 != null && (ybVar = this.b) != null) {
                    new StringBuilder(String.valueOf(ybVar.b).length() + 92);
                    jvc jvcVar2 = this.e;
                    String str2 = this.b.b;
                    c6c.l(str2);
                    this.b.getClass();
                    w();
                    boolean z2 = this.b.c;
                    jvcVar2.getClass();
                    jvcVar2.d(new gqc(str2, z2), rfcVar2);
                    this.x.incrementAndGet();
                }
                rfc rfcVar3 = new rfc(this, this.x.get(), this.o == 3);
                this.n = rfcVar3;
                String strO = o();
                boolean zP = p();
                this.b = new yb((byte) 1, strO, zP);
                if (zP && j() < 17895000) {
                    throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.b.b)));
                }
                jvc jvcVar3 = this.e;
                String str3 = this.b.b;
                c6c.l(str3);
                this.b.getClass();
                bg2 bg2VarC = jvcVar3.c(new gqc(str3, this.b.c), rfcVar3, w(), g());
                if (!(bg2VarC.E == 0)) {
                    new StringBuilder(String.valueOf(this.b.b).length() + 56);
                    int i3 = bg2VarC.E;
                    if (i3 == -1) {
                        i3 = 16;
                    }
                    if (bg2VarC.f() != null) {
                        bundle = new Bundle();
                        bundle.putParcelable("pendingIntent", bg2VarC.f());
                    }
                    int i4 = this.x.get();
                    chc chcVar = new chc(this, i3, bundle, i4);
                    ybc ybcVar = this.g;
                    ybcVar.sendMessage(ybcVar.obtainMessage(7, i4, -1, chcVar));
                }
            } else if (b == 4) {
                c6c.l(iInterface);
                System.currentTimeMillis();
            }
            return true;
        }
    }
}
