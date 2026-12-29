package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import defpackage.c6c;
import defpackage.lnc;
import defpackage.m01;
import defpackage.rj6;
import defpackage.vw8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BasePendingResult<R extends vw8> {
    public static final /* synthetic */ int k = 0;
    public lnc e;
    public vw8 g;
    public volatile boolean h;
    public boolean i;
    public boolean j;
    public final Object a = new Object();
    public final CountDownLatch c = new CountDownLatch(1);
    public final ArrayList d = new ArrayList();
    public final AtomicReference f = new AtomicReference();
    public final m01 b = new m01(Looper.getMainLooper(), (byte) 1);

    public BasePendingResult() {
        new WeakReference(null);
    }

    public final void a() {
        synchronized (this.a) {
            if (this.i || this.h) {
                return;
            }
            this.i = true;
            h(b(Status.J));
        }
    }

    public abstract vw8 b(Status status);

    public final void c(Status status) {
        synchronized (this.a) {
            if (!d()) {
                e(b(status));
                this.j = true;
            }
        }
    }

    public final boolean d() {
        return this.c.getCount() == 0;
    }

    public final void e(vw8 vw8Var) {
        synchronized (this.a) {
            if (this.j || this.i) {
                return;
            }
            d();
            c6c.n("Results have already been set", !d());
            c6c.n("Result has already been consumed", !this.h);
            h(vw8Var);
        }
    }

    public final void f(lnc lncVar) {
        boolean z;
        synchronized (this.a) {
            c6c.n("Result has already been consumed.", !this.h);
            synchronized (this.a) {
                try {
                    z = this.i;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                return;
            }
            if (d()) {
                m01 m01Var = this.b;
                m01Var.sendMessage(m01Var.obtainMessage(1, new Pair(lncVar, g())));
            } else {
                this.e = lncVar;
            }
        }
    }

    public final vw8 g() {
        vw8 vw8Var;
        synchronized (this.a) {
            c6c.n("Result has already been consumed.", !this.h);
            c6c.n("Result is not ready.", d());
            vw8Var = this.g;
            this.g = null;
            this.e = null;
            this.h = true;
        }
        if (this.f.getAndSet(null) == null) {
            c6c.l(vw8Var);
            return vw8Var;
        }
        rj6.h();
        return null;
    }

    public final void h(vw8 vw8Var) {
        this.g = vw8Var;
        vw8Var.getClass();
        this.c.countDown();
        if (this.i) {
            this.e = null;
        } else {
            lnc lncVar = this.e;
            if (lncVar != null) {
                m01 m01Var = this.b;
                m01Var.removeMessages(2);
                m01Var.sendMessage(m01Var.obtainMessage(1, new Pair(lncVar, g())));
            }
        }
        ArrayList arrayList = this.d;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            rj6.h();
        }
    }
}
