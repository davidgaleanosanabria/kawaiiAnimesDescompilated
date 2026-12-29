package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class w56 extends d3 implements a66, RandomAccess {
    public final List E;

    static {
        new w56();
    }

    public w56() {
        super(false);
        this.E = Collections.EMPTY_LIST;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        e();
        this.E.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.d3, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        e();
        if (collection instanceof a66) {
            collection = ((a66) collection).b();
        }
        boolean zAddAll = this.E.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.a66
    public final List b() {
        return Collections.unmodifiableList(this.E);
    }

    @Override // defpackage.a66
    public final a66 c() {
        return this.D ? new hcb(this) : this;
    }

    @Override // defpackage.d3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        e();
        this.E.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.qb5
    public final qb5 d(int i) {
        List list = this.E;
        if (i < list.size()) {
            nb9.e();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new w56(arrayList);
    }

    @Override // defpackage.a66
    public final Object g(int i) {
        return this.E.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        List list = this.E;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof qd1)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, tb5.a);
            if (bib.a.j(bArr, 0, bArr.length)) {
                list.set(i, str);
            }
            return str;
        }
        qd1 qd1Var = (qd1) obj;
        String strQ = qd1Var.q(tb5.a);
        nd1 nd1Var = (nd1) qd1Var;
        int iS = nd1Var.s();
        if (bib.a.j(nd1Var.G, iS, nd1Var.size() + iS)) {
            list.set(i, strQ);
        }
        return strQ;
    }

    @Override // defpackage.a66
    public final void o(qd1 qd1Var) {
        e();
        this.E.add(qd1Var);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.d3, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        e();
        Object objRemove = this.E.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        return objRemove instanceof qd1 ? ((qd1) objRemove).q(tb5.a) : new String((byte[]) objRemove, tb5.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        e();
        Object obj2 = this.E.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return obj2 instanceof qd1 ? ((qd1) obj2).q(tb5.a) : new String((byte[]) obj2, tb5.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.E.size();
    }

    public w56(ArrayList arrayList) {
        super(true);
        this.E = arrayList;
    }

    public w56(int i) {
        this(new ArrayList(i));
    }

    @Override // defpackage.d3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.E.size(), collection);
    }
}
