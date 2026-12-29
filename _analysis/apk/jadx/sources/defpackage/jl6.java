package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jl6 extends AbstractMap implements ConcurrentMap, Serializable {
    public static final /* synthetic */ int M = 0;
    public final transient int D;
    public final transient int E;
    public final transient yk6[] F;
    public final byte G = 4;
    public final fm5 H;
    public final transient xk6 I;
    public transient vk6 J;
    public transient u2 K;
    public transient vk6 L;

    public jl6(tk6 tk6Var, xk6 xk6Var) {
        fm5 fm5Var = (fm5) tk6Var.F;
        bl6 bl6Var = (al6) tk6Var.E;
        this.H = fm5Var == null ? (bl6Var == null ? bl6.D : bl6Var).a() : fm5Var;
        this.I = xk6Var;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        int i4 = 1;
        while (i4 < this.G) {
            i3++;
            i4 <<= 1;
        }
        this.E = 32 - i3;
        this.D = i4 - 1;
        this.F = new yk6[i4];
        int i5 = 16 / i4;
        while (i2 < (i4 * i5 < 16 ? i5 + 1 : i5)) {
            i2 <<= 1;
        }
        while (true) {
            yk6[] yk6VarArr = this.F;
            if (i >= yk6VarArr.length) {
                return;
            }
            yk6VarArr[i] = this.I.b(this, i2);
            i++;
        }
    }

    public final int a(Object obj) {
        int iJ = this.H.j(obj);
        int i = iJ + ((iJ << 15) ^ (-12931));
        int i2 = i ^ (i >>> 10);
        int i3 = i2 + (i2 << 3);
        int i4 = i3 ^ (i3 >>> 6);
        int i5 = (i4 << 2) + (i4 << 14) + i4;
        return i5 ^ (i5 >>> 16);
    }

    public final yk6 b(int i) {
        return this.F[(i >>> this.E) & this.D];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        for (yk6 yk6Var : this.F) {
            if (yk6Var.E != 0) {
                yk6Var.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray = yk6Var.H;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        atomicReferenceArray.set(i, null);
                    }
                    yk6Var.c();
                    yk6Var.I.set(0);
                    yk6Var.F++;
                    yk6Var.E = 0;
                    yk6Var.unlock();
                } catch (Throwable th) {
                    yk6Var.unlock();
                    throw th;
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        boolean z = false;
        if (obj == null) {
            return false;
        }
        int iA = a(obj);
        yk6 yk6VarB = b(iA);
        yk6VarB.getClass();
        try {
            if (yk6VarB.E != 0 && yk6VarB.b(iA, obj) != null) {
                z = true;
            }
            return z;
        } finally {
            yk6VarB.e();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        sk6 sk6Var;
        if (obj != null) {
            yk6[] yk6VarArr = this.F;
            long j = -1;
            int i = 0;
            while (i < 3) {
                long j2 = 0;
                for (yk6 yk6Var : yk6VarArr) {
                    int i2 = yk6Var.E;
                    AtomicReferenceArray atomicReferenceArray = yk6Var.H;
                    for (int i3 = 0; i3 < atomicReferenceArray.length(); i3++) {
                        for (wk6 wk6VarA = (wk6) atomicReferenceArray.get(i3); wk6VarA != null; wk6VarA = wk6VarA.a()) {
                            if (wk6VarA.getKey() == null) {
                                yk6Var.k();
                                sk6Var = null;
                            } else {
                                sk6Var = sk6.D;
                            }
                            if (sk6Var != null) {
                                this.I.getClass();
                                if (obj == sk6Var ? true : obj.equals(sk6Var)) {
                                    return true;
                                }
                            }
                        }
                    }
                    j2 += (long) yk6Var.F;
                }
                if (j2 == j) {
                    return false;
                }
                i++;
                j = j2;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        vk6 vk6Var = this.L;
        if (vk6Var != null) {
            return vk6Var;
        }
        vk6 vk6Var2 = new vk6(this, (byte) 0);
        this.L = vk6Var2;
        return vk6Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iA = a(obj);
        yk6 yk6VarB = b(iA);
        yk6VarB.getClass();
        try {
            if (yk6VarB.b(iA, obj) == null) {
                return null;
            }
            return sk6.D;
        } finally {
            yk6VarB.e();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        yk6[] yk6VarArr = this.F;
        long j = 0;
        for (int i = 0; i < yk6VarArr.length; i++) {
            if (yk6VarArr[i].E != 0) {
                return false;
            }
            j += (long) yk6VarArr[i].F;
        }
        if (j == 0) {
            return true;
        }
        for (int i2 = 0; i2 < yk6VarArr.length; i2++) {
            if (yk6VarArr[i2].E != 0) {
                return false;
            }
            j -= (long) yk6VarArr[i2].F;
        }
        return j == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        vk6 vk6Var = this.J;
        if (vk6Var != null) {
            return vk6Var;
        }
        vk6 vk6Var2 = new vk6(this, (byte) 1);
        this.J = vk6Var2;
        return vk6Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iA = a(obj);
        return b(iA).f(iA, obj, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object putIfAbsent(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iA = a(obj);
        return b(iA).f(iA, obj, obj2, true);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iA = a(obj);
        yk6 yk6VarB = b(iA);
        yk6VarB.lock();
        try {
            yk6VarB.h();
            AtomicReferenceArray atomicReferenceArray = yk6VarB.H;
            int length = (atomicReferenceArray.length() - 1) & iA;
            wk6 wk6Var = (wk6) atomicReferenceArray.get(length);
            for (wk6 wk6VarA = wk6Var; wk6VarA != null; wk6VarA = wk6VarA.a()) {
                Object key = wk6VarA.getKey();
                if (wk6VarA.b() == iA && key != null && yk6VarB.D.H.p(obj, key)) {
                    sk6 sk6Var = sk6.D;
                    yk6VarB.D.I.getClass();
                    if (!(obj2 == sk6Var ? true : obj2.equals(sk6Var))) {
                        break;
                    }
                    yk6VarB.F++;
                    wk6 wk6VarG = yk6VarB.g(wk6Var, wk6VarA);
                    int i = yk6VarB.E - 1;
                    atomicReferenceArray.set(length, wk6VarG);
                    yk6VarB.E = i;
                    return true;
                }
            }
            return false;
        } finally {
            yk6VarB.unlock();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj3.getClass();
        if (obj2 == null) {
            return false;
        }
        int iA = a(obj);
        yk6 yk6VarB = b(iA);
        yk6VarB.lock();
        try {
            yk6VarB.h();
            AtomicReferenceArray atomicReferenceArray = yk6VarB.H;
            for (wk6 wk6VarA = (wk6) atomicReferenceArray.get((atomicReferenceArray.length() - 1) & iA); wk6VarA != null; wk6VarA = wk6VarA.a()) {
                Object key = wk6VarA.getKey();
                if (wk6VarA.b() == iA && key != null && yk6VarB.D.H.p(obj, key)) {
                    sk6 sk6Var = sk6.D;
                    yk6VarB.D.I.getClass();
                    if (!(obj2 == sk6Var ? true : obj2.equals(sk6Var))) {
                        break;
                    }
                    yk6VarB.F++;
                    yk6VarB.j(wk6VarA, obj3);
                    return true;
                }
            }
            return false;
        } finally {
            yk6VarB.unlock();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long j = 0;
        for (yk6 yk6Var : this.F) {
            j += (long) yk6Var.E;
        }
        return g95.V(j);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        u2 u2Var = this.K;
        if (u2Var != null) {
            return u2Var;
        }
        u2 u2Var2 = new u2(this, (byte) 2);
        this.K = u2Var2;
        return u2Var2;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object replace(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iA = a(obj);
        yk6 yk6VarB = b(iA);
        yk6VarB.lock();
        try {
            yk6VarB.h();
            AtomicReferenceArray atomicReferenceArray = yk6VarB.H;
            for (wk6 wk6VarA = (wk6) atomicReferenceArray.get((atomicReferenceArray.length() - 1) & iA); wk6VarA != null; wk6VarA = wk6VarA.a()) {
                Object key = wk6VarA.getKey();
                if (wk6VarA.b() == iA && key != null && yk6VarB.D.H.p(obj, key)) {
                    sk6 sk6Var = sk6.D;
                    yk6VarB.F++;
                    yk6VarB.j(wk6VarA, obj2);
                    return sk6Var;
                }
            }
            return null;
        } finally {
            yk6VarB.unlock();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iA = a(obj);
        yk6 yk6VarB = b(iA);
        yk6VarB.lock();
        try {
            yk6VarB.h();
            AtomicReferenceArray atomicReferenceArray = yk6VarB.H;
            int length = (atomicReferenceArray.length() - 1) & iA;
            wk6 wk6Var = (wk6) atomicReferenceArray.get(length);
            for (wk6 wk6VarA = wk6Var; wk6VarA != null; wk6VarA = wk6VarA.a()) {
                Object key = wk6VarA.getKey();
                if (wk6VarA.b() == iA && key != null && yk6VarB.D.H.p(obj, key)) {
                    sk6 sk6Var = sk6.D;
                    yk6VarB.F++;
                    wk6 wk6VarG = yk6VarB.g(wk6Var, wk6VarA);
                    int i = yk6VarB.E - 1;
                    atomicReferenceArray.set(length, wk6VarG);
                    yk6VarB.E = i;
                    return sk6Var;
                }
            }
            return null;
        } finally {
            yk6VarB.unlock();
        }
    }
}
