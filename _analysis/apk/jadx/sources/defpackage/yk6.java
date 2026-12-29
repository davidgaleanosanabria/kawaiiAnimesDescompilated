package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yk6 extends ReentrantLock {
    public final jl6 D;
    public volatile int E;
    public int F;
    public int G;
    public volatile AtomicReferenceArray H;
    public final AtomicInteger I = new AtomicInteger();

    public yk6(jl6 jl6Var, int i) {
        this.D = jl6Var;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(i);
        this.G = (atomicReferenceArray.length() * 3) / 4;
        this.H = atomicReferenceArray;
    }

    public final void a() {
        AtomicReferenceArray atomicReferenceArray = this.H;
        int length = atomicReferenceArray.length();
        if (length >= 1073741824) {
            return;
        }
        int i = this.E;
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(length << 1);
        this.G = (atomicReferenceArray2.length() * 3) / 4;
        int length2 = atomicReferenceArray2.length() - 1;
        for (int i2 = 0; i2 < length; i2++) {
            wk6 wk6VarA = (wk6) atomicReferenceArray.get(i2);
            if (wk6VarA != null) {
                wk6 wk6VarA2 = wk6VarA.a();
                int iB = wk6VarA.b() & length2;
                if (wk6VarA2 == null) {
                    atomicReferenceArray2.set(iB, wk6VarA);
                } else {
                    wk6 wk6Var = wk6VarA;
                    while (wk6VarA2 != null) {
                        int iB2 = wk6VarA2.b() & length2;
                        if (iB2 != iB) {
                            wk6Var = wk6VarA2;
                            iB = iB2;
                        }
                        wk6VarA2 = wk6VarA2.a();
                    }
                    atomicReferenceArray2.set(iB, wk6Var);
                    while (wk6VarA != wk6Var) {
                        int iB3 = wk6VarA.b() & length2;
                        wk6 wk6VarG = this.D.I.g(i(), wk6VarA, (wk6) atomicReferenceArray2.get(iB3));
                        if (wk6VarG != null) {
                            atomicReferenceArray2.set(iB3, wk6VarG);
                        } else {
                            i--;
                        }
                        wk6VarA = wk6VarA.a();
                    }
                }
            }
        }
        this.H = atomicReferenceArray2;
        this.E = i;
    }

    public final wk6 b(int i, Object obj) {
        if (this.E == 0) {
            return null;
        }
        AtomicReferenceArray atomicReferenceArray = this.H;
        for (wk6 wk6VarA = (wk6) atomicReferenceArray.get((atomicReferenceArray.length() - 1) & i); wk6VarA != null; wk6VarA = wk6VarA.a()) {
            if (wk6VarA.b() == i) {
                Object key = wk6VarA.getKey();
                if (key == null) {
                    k();
                } else if (this.D.H.p(obj, key)) {
                    return wk6VarA;
                }
            }
        }
        return null;
    }

    public final void e() {
        if ((this.I.incrementAndGet() & 63) == 0) {
            h();
        }
    }

    public final Object f(int i, Object obj, Object obj2, boolean z) {
        lock();
        try {
            h();
            int i2 = this.E + 1;
            if (i2 > this.G) {
                a();
                i2 = this.E + 1;
            }
            AtomicReferenceArray atomicReferenceArray = this.H;
            int length = (atomicReferenceArray.length() - 1) & i;
            wk6 wk6Var = (wk6) atomicReferenceArray.get(length);
            for (wk6 wk6VarA = wk6Var; wk6VarA != null; wk6VarA = wk6VarA.a()) {
                Object key = wk6VarA.getKey();
                if (wk6VarA.b() == i && key != null && this.D.H.p(obj, key)) {
                    sk6 sk6Var = sk6.D;
                    if (!z) {
                        this.F++;
                        j(wk6VarA, obj2);
                    }
                    return sk6Var;
                }
            }
            this.F++;
            wk6 wk6VarI = this.D.I.i(i(), obj, i, wk6Var);
            j(wk6VarI, obj2);
            atomicReferenceArray.set(length, wk6VarI);
            this.E = i2;
            return null;
        } finally {
            unlock();
        }
    }

    public final wk6 g(wk6 wk6Var, wk6 wk6Var2) {
        int i = this.E;
        wk6 wk6VarA = wk6Var2.a();
        while (wk6Var != wk6Var2) {
            wk6 wk6VarG = this.D.I.g(i(), wk6Var, wk6VarA);
            if (wk6VarG != null) {
                wk6VarA = wk6VarG;
            } else {
                i--;
            }
            wk6Var = wk6Var.a();
        }
        this.E = i;
        return wk6VarA;
    }

    public final void h() {
        if (tryLock()) {
            try {
                d();
                this.I.set(0);
            } finally {
                unlock();
            }
        }
    }

    public final void j(wk6 wk6Var, Object obj) {
        this.D.I.h(i(), wk6Var, obj);
    }

    public final void k() {
        if (tryLock()) {
            try {
                d();
            } finally {
                unlock();
            }
        }
    }

    public void c() {
    }

    public void d() {
    }

    public yk6 i() {
        return this;
    }
}
