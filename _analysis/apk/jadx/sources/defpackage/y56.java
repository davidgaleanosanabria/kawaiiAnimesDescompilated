package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class y56 extends c3 implements z56, RandomAccess {
    public final ArrayList E;

    static {
        new y56(10).D = false;
    }

    public y56(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        e();
        this.E.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.c3, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        e();
        if (collection instanceof z56) {
            collection = ((z56) collection).b();
        }
        boolean zAddAll = this.E.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.z56
    public final List b() {
        return Collections.unmodifiableList(this.E);
    }

    @Override // defpackage.z56
    public final z56 c() {
        return this.D ? new jcb(this) : this;
    }

    @Override // defpackage.c3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        e();
        this.E.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.pb5
    public final pb5 d(int i) {
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            nb9.e();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new y56(arrayList2);
    }

    @Override // defpackage.z56
    public final Object g(int i) {
        return this.E.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        String str;
        ArrayList arrayList = this.E;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof ud1)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, sb5.a);
            if (aib.a.v(bArr, 0, bArr.length)) {
                arrayList.set(i, str2);
            }
            return str2;
        }
        ud1 ud1Var = (ud1) obj;
        Charset charset = sb5.a;
        if (ud1Var.size() == 0) {
            str = "";
        } else {
            md1 md1Var = (md1) ud1Var;
            str = new String(md1Var.G, md1Var.n(), md1Var.size(), charset);
        }
        md1 md1Var2 = (md1) ud1Var;
        int iN = md1Var2.n();
        if (aib.a.v(md1Var2.G, iN, md1Var2.size() + iN)) {
            arrayList.set(i, str);
        }
        return str;
    }

    @Override // defpackage.z56
    public final void p(ud1 ud1Var) {
        e();
        this.E.add(ud1Var);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.c3, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        e();
        Object objRemove = this.E.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof ud1)) {
            return new String((byte[]) objRemove, sb5.a);
        }
        ud1 ud1Var = (ud1) objRemove;
        Charset charset = sb5.a;
        if (ud1Var.size() == 0) {
            return "";
        }
        md1 md1Var = (md1) ud1Var;
        return new String(md1Var.G, md1Var.n(), md1Var.size(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        e();
        Object obj2 = this.E.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof ud1)) {
            return new String((byte[]) obj2, sb5.a);
        }
        ud1 ud1Var = (ud1) obj2;
        Charset charset = sb5.a;
        if (ud1Var.size() == 0) {
            return "";
        }
        md1 md1Var = (md1) ud1Var;
        return new String(md1Var.G, md1Var.n(), md1Var.size(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.E.size();
    }

    public y56(ArrayList arrayList) {
        this.E = arrayList;
    }

    @Override // defpackage.c3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.E.size(), collection);
    }
}
