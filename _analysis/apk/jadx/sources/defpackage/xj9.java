package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xj9 extends is2 {
    public static LinkedHashSet K(Set set, Object obj) {
        set.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(ql6.p0(set.size()));
        boolean z = false;
        for (Object obj2 : set) {
            boolean z2 = true;
            if (!z && vc5.c(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public static Set L(Set set, Iterable iterable) {
        set.getClass();
        iterable.getClass();
        Collection<?> collectionA1 = iterable instanceof Collection ? (Collection) iterable : e02.a1(iterable);
        if (collectionA1.isEmpty()) {
            return e02.f1(set);
        }
        if (!(collectionA1 instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionA1);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!((Set) collectionA1).contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    public static Set M(Object... objArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(ql6.p0(objArr.length));
        oj0.z0(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static LinkedHashSet N(Set set, Iterable iterable) {
        int size;
        set.getClass();
        iterable.getClass();
        Integer numValueOf = iterable instanceof Collection ? Integer.valueOf(((Collection) iterable).size()) : null;
        if (numValueOf != null) {
            size = set.size() + numValueOf.intValue();
        } else {
            size = set.size() << 1;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(ql6.p0(size));
        linkedHashSet.addAll(set);
        j02.e0(linkedHashSet, iterable);
        return linkedHashSet;
    }

    public static LinkedHashSet O(Set set, Object obj) {
        set.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(ql6.p0(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }
}
