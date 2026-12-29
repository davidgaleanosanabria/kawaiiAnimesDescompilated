package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dw9 implements Parcelable, o1a, List, RandomAccess, om5 {
    public static final Parcelable.Creator<dw9> CREATOR = new cw9();
    public e1a D;

    public dw9(z2 z2Var) {
        iv9 iv9VarH = nv9.h();
        e1a e1aVar = new e1a(iv9VarH.g(), z2Var);
        if (!(iv9VarH instanceof gk4)) {
            e1aVar.b = new e1a(1L, z2Var);
        }
        this.D = e1aVar;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        z2 z2Var;
        iv9 iv9VarH;
        boolean zG;
        do {
            synchronized (i6c.b) {
                e1a e1aVar = this.D;
                e1aVar.getClass();
                e1a e1aVar2 = (e1a) nv9.g(e1aVar, this);
                i = e1aVar2.d;
                z2Var = e1aVar2.c;
            }
            z2Var.getClass();
            z2 z2VarH = z2Var.h(obj);
            if (z2VarH.equals(z2Var)) {
                return false;
            }
            e1a e1aVar3 = this.D;
            e1aVar3.getClass();
            synchronized (nv9.d) {
                iv9VarH = nv9.h();
                zG = i6c.g((e1a) nv9.w(e1aVar3, this, iv9VarH), i, z2VarH, true);
            }
            nv9.l(iv9VarH, this);
        } while (!zG);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        z2 z2Var;
        iv9 iv9VarH;
        boolean zG;
        do {
            synchronized (i6c.b) {
                e1a e1aVar = this.D;
                e1aVar.getClass();
                e1a e1aVar2 = (e1a) nv9.g(e1aVar, this);
                i = e1aVar2.d;
                z2Var = e1aVar2.c;
            }
            z2Var.getClass();
            z2 z2VarJ = z2Var.j(collection);
            if (vc5.c(z2VarJ, z2Var)) {
                return false;
            }
            e1a e1aVar3 = this.D;
            e1aVar3.getClass();
            synchronized (nv9.d) {
                iv9VarH = nv9.h();
                zG = i6c.g((e1a) nv9.w(e1aVar3, this, iv9VarH), i, z2VarJ, true);
            }
            nv9.l(iv9VarH, this);
        } while (!zG);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        iv9 iv9VarH;
        e1a e1aVar = this.D;
        e1aVar.getClass();
        synchronized (nv9.d) {
            iv9VarH = nv9.h();
            e1a e1aVar2 = (e1a) nv9.w(e1aVar, this, iv9VarH);
            synchronized (i6c.b) {
                e1aVar2.c = pt9.E;
                e1aVar2.d++;
                e1aVar2.e++;
            }
        }
        nv9.l(iv9VarH, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return i6c.G(this).c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return i6c.G(this).c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.o1a
    public final q1a e() {
        return this.D;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return i6c.G(this).c.get(i);
    }

    @Override // defpackage.o1a
    public final void h(q1a q1aVar) {
        q1aVar.b = this.D;
        this.D = (e1a) q1aVar;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return i6c.G(this).c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return i6c.G(this).c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return i6c.G(this).c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new d1a(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        z2 z2Var;
        iv9 iv9VarH;
        boolean zG;
        do {
            synchronized (i6c.b) {
                e1a e1aVar = this.D;
                e1aVar.getClass();
                e1a e1aVar2 = (e1a) nv9.g(e1aVar, this);
                i = e1aVar2.d;
                z2Var = e1aVar2.c;
            }
            z2Var.getClass();
            int iIndexOf = z2Var.indexOf(obj);
            z2 z2VarQ = iIndexOf != -1 ? z2Var.q(iIndexOf) : z2Var;
            if (z2VarQ.equals(z2Var)) {
                return false;
            }
            e1a e1aVar3 = this.D;
            e1aVar3.getClass();
            synchronized (nv9.d) {
                iv9VarH = nv9.h();
                zG = i6c.g((e1a) nv9.w(e1aVar3, this, iv9VarH), i, z2VarQ, true);
            }
            nv9.l(iv9VarH, this);
        } while (!zG);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        z2 z2Var;
        iv9 iv9VarH;
        boolean zG;
        do {
            synchronized (i6c.b) {
                e1a e1aVar = this.D;
                e1aVar.getClass();
                e1a e1aVar2 = (e1a) nv9.g(e1aVar, this);
                i = e1aVar2.d;
                z2Var = e1aVar2.c;
            }
            z2Var.getClass();
            z2 z2VarN = z2Var.n(new y2(collection, (byte) 0));
            if (vc5.c(z2VarN, z2Var)) {
                return false;
            }
            e1a e1aVar3 = this.D;
            e1aVar3.getClass();
            synchronized (nv9.d) {
                iv9VarH = nv9.h();
                zG = i6c.g((e1a) nv9.w(e1aVar3, this, iv9VarH), i, z2VarN, true);
            }
            nv9.l(iv9VarH, this);
        } while (!zG);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return i6c.N(this, new y2(collection, (byte) 2));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        z2 z2Var;
        iv9 iv9VarH;
        boolean zG;
        Object obj2 = get(i);
        do {
            synchronized (i6c.b) {
                e1a e1aVar = this.D;
                e1aVar.getClass();
                e1a e1aVar2 = (e1a) nv9.g(e1aVar, this);
                i2 = e1aVar2.d;
                z2Var = e1aVar2.c;
            }
            z2Var.getClass();
            z2 z2VarS = z2Var.s(i, obj);
            if (z2VarS.equals(z2Var)) {
                break;
            }
            e1a e1aVar3 = this.D;
            e1aVar3.getClass();
            synchronized (nv9.d) {
                iv9VarH = nv9.h();
                zG = i6c.g((e1a) nv9.w(e1aVar3, this, iv9VarH), i2, z2VarS, false);
            }
            nv9.l(iv9VarH, this);
        } while (!zG);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return i6c.G(this).c.e();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            w48.a("fromIndex or toIndex are out of bounds");
        }
        return new x6a(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return y28.H(this);
    }

    public final String toString() {
        e1a e1aVar = this.D;
        e1aVar.getClass();
        return "SnapshotStateList(value=" + ((e1a) nv9.g(e1aVar, this)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        z2 z2Var = i6c.G(this).c;
        int iE = z2Var.e();
        parcel.writeInt(iE);
        for (int i2 = 0; i2 < iE; i2++) {
            parcel.writeValue(z2Var.get(i2));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return y28.I(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new d1a(this, i);
    }

    public dw9() {
        this(pt9.E);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        z2 z2Var;
        iv9 iv9VarH;
        boolean zG;
        do {
            synchronized (i6c.b) {
                e1a e1aVar = this.D;
                e1aVar.getClass();
                e1a e1aVar2 = (e1a) nv9.g(e1aVar, this);
                i2 = e1aVar2.d;
                z2Var = e1aVar2.c;
            }
            z2Var.getClass();
            z2 z2VarF = z2Var.f(i, obj);
            if (z2VarF.equals(z2Var)) {
                return;
            }
            e1a e1aVar3 = this.D;
            e1aVar3.getClass();
            synchronized (nv9.d) {
                iv9VarH = nv9.h();
                zG = i6c.g((e1a) nv9.w(e1aVar3, this, iv9VarH), i2, z2VarF, true);
            }
            nv9.l(iv9VarH, this);
        } while (!zG);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return i6c.N(this, new ag(i, (Object) collection, (byte) 10));
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        z2 z2Var;
        iv9 iv9VarH;
        boolean zG;
        Object obj = get(i);
        do {
            synchronized (i6c.b) {
                e1a e1aVar = this.D;
                e1aVar.getClass();
                e1a e1aVar2 = (e1a) nv9.g(e1aVar, this);
                i2 = e1aVar2.d;
                z2Var = e1aVar2.c;
            }
            z2Var.getClass();
            z2 z2VarQ = z2Var.q(i);
            if (z2VarQ.equals(z2Var)) {
                break;
            }
            e1a e1aVar3 = this.D;
            e1aVar3.getClass();
            synchronized (nv9.d) {
                iv9VarH = nv9.h();
                zG = i6c.g((e1a) nv9.w(e1aVar3, this, iv9VarH), i2, z2VarQ, true);
            }
            nv9.l(iv9VarH, this);
        } while (!zG);
        return obj;
    }
}
