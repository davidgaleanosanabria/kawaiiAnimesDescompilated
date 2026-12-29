package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g45 extends v35 implements List, RandomAccess {
    public static final a45 E = new a45(tr8.H, 0);

    public static tr8 A(Long l, Long l2, Long l3, Long l4, Long l5) {
        Object[] objArr = {l, l2, l3, l4, l5};
        y28.f(5, objArr);
        return s(5, objArr);
    }

    public static tr8 B(Object obj) {
        Object[] objArr = {obj};
        y28.f(1, objArr);
        return s(1, objArr);
    }

    public static tr8 C(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        y28.f(2, objArr);
        return s(2, objArr);
    }

    public static tr8 D(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Object... objArr) {
        i6c.n("the total number of elements must fit in an int", objArr.length <= 2147483635);
        int length = objArr.length + 12;
        Object[] objArr2 = new Object[length];
        objArr2[0] = str;
        objArr2[1] = str2;
        objArr2[2] = str3;
        objArr2[3] = str4;
        objArr2[4] = str5;
        objArr2[5] = str6;
        objArr2[6] = str7;
        objArr2[7] = str8;
        objArr2[8] = str9;
        objArr2[9] = str10;
        objArr2[10] = str11;
        objArr2[11] = str12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        y28.f(length, objArr2);
        return s(length, objArr2);
    }

    public static tr8 F(Comparator comparator, List list) {
        comparator.getClass();
        if (list == null) {
            Iterator it = list.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            list = arrayList;
        }
        Object[] array = list.toArray();
        y28.f(array.length, array);
        Arrays.sort(array, comparator);
        return s(array.length, array);
    }

    public static tr8 s(int i, Object[] objArr) {
        return i == 0 ? tr8.H : new tr8(i, objArr);
    }

    public static y35 u() {
        return new y35(4);
    }

    public static y35 w(int i) {
        z3c.h(i, "expectedSize");
        return new y35(i);
    }

    public static g45 x(Collection collection) {
        if (!(collection instanceof v35)) {
            Object[] array = collection.toArray();
            y28.f(array.length, array);
            return s(array.length, array);
        }
        g45 g45VarE = ((v35) collection).e();
        if (!g45VarE.n()) {
            return g45VarE;
        }
        Object[] array2 = g45VarE.toArray(v35.D);
        return s(array2.length, array2);
    }

    public static tr8 y(Object[] objArr) {
        if (objArr.length == 0) {
            return tr8.H;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        y28.f(objArr2.length, objArr2);
        return s(objArr2.length, objArr2);
    }

    public g45 E() {
        return size() <= 1 ? this : new b45(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public g45 subList(int i, int i2) {
        i6c.x(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? tr8.H : new c45(this, i, i3);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.v35, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (!it2.hasNext() || !s98.j(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i = 0; i < size; i++) {
                        if (s98.j(get(i), list.get(i))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.v35
    public int f(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.v35
    /* JADX INFO: renamed from: q */
    public final ecb iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final a45 listIterator(int i) {
        i6c.w(i, size());
        return isEmpty() ? E : new a45(this, i);
    }

    @Override // defpackage.v35
    public final g45 e() {
        return this;
    }
}
