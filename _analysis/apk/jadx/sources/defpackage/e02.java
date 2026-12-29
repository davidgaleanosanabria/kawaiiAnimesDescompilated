package defpackage;

import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e02 extends j02 {
    public static Object A0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return B0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            nb9.i("Collection is empty.");
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object B0(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.get(list.size() - 1);
        }
        nb9.i("List is empty.");
        return null;
    }

    public static Object C0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Comparable D0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static ArrayList E0(Iterable iterable, Object obj) {
        iterable.getClass();
        ArrayList arrayList = new ArrayList(f02.a0(iterable, 10));
        boolean z = false;
        for (Object obj2 : iterable) {
            boolean z2 = true;
            if (!z && vc5.c(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static ArrayList F0(Iterable iterable, Iterable iterable2) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return H0((Collection) iterable, iterable2);
        }
        ArrayList arrayList = new ArrayList();
        j02.e0(arrayList, iterable);
        j02.e0(arrayList, iterable2);
        return arrayList;
    }

    public static ArrayList G0(Iterable iterable, Object obj) {
        if (iterable instanceof Collection) {
            return I0((Collection) iterable, obj);
        }
        ArrayList arrayList = new ArrayList();
        j02.e0(arrayList, iterable);
        arrayList.add(obj);
        return arrayList;
    }

    public static ArrayList H0(Collection collection, Iterable iterable) {
        collection.getClass();
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            j02.e0(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static ArrayList I0(Collection collection, Object obj) {
        collection.getClass();
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static final int J0(int i, List list) {
        if (i >= 0 && i <= list.size() - 1) {
            return (list.size() - 1) - i;
        }
        StringBuilder sbR = dl4.r(i, "Element index ", " must be in range [");
        sbR.append(new ha5(0, list.size() - 1, 1));
        sbR.append("].");
        throw new IndexOutOfBoundsException(sbR.toString());
    }

    public static final int K0(int i, List list) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        StringBuilder sbR = dl4.r(i, "Position index ", " must be in range [");
        sbR.append(new ha5(0, list.size(), 1));
        sbR.append("].");
        throw new IndexOutOfBoundsException(sbR.toString());
    }

    public static List L0(List list) {
        list.getClass();
        if (list.size() <= 1) {
            return a1(list);
        }
        List listD1 = d1(list);
        Collections.reverse(listD1);
        return listD1;
    }

    public static Object M0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return N0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            nb9.i("Collection is empty.");
            return null;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        fi3.j("Collection has more than one element.");
        return null;
    }

    public static Object N0(List list) {
        list.getClass();
        int size = list.size();
        if (size == 0) {
            nb9.i("List is empty.");
            return null;
        }
        if (size == 1) {
            return list.get(0);
        }
        fi3.j("List has more than one element.");
        return null;
    }

    public static Object O0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return list.get(0);
            }
            return null;
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static Object P0(List list) {
        list.getClass();
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static List Q0(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List listD1 = d1(iterable);
            i02.b0(listD1);
            return listD1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return a1(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        comparableArr.getClass();
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return oj0.O(array);
    }

    public static List R0(Iterable iterable, Comparator comparator) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List listD1 = d1(iterable);
            i02.c0(comparator, listD1);
            return listD1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return a1(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        array.getClass();
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        return listAsList;
    }

    public static List S0(Iterable iterable, int i) {
        iterable.getClass();
        if (i < 0) {
            nb9.g(dl4.h(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return im3.D;
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return a1(iterable);
            }
            if (i == 1) {
                return vec.G(r0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return vec.M(arrayList);
    }

    public static List T0(int i, List list) {
        list.getClass();
        if (i < 0) {
            nb9.g(dl4.h(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return im3.D;
        }
        int size = list.size();
        if (i >= size) {
            return a1(list);
        }
        if (i == 1) {
            return vec.G(B0(list));
        }
        ArrayList arrayList = new ArrayList(i);
        if (list instanceof RandomAccess) {
            for (int i2 = size - i; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static boolean[] U0(List list) {
        boolean[] zArr = new boolean[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            zArr[i] = ((Boolean) it.next()).booleanValue();
            i++;
        }
        return zArr;
    }

    public static byte[] V0(List list) {
        byte[] bArr = new byte[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            bArr[i] = ((Number) it.next()).byteValue();
            i++;
        }
        return bArr;
    }

    public static final void W0(Iterable iterable, AbstractCollection abstractCollection) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static float[] X0(List list) {
        list.getClass();
        float[] fArr = new float[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            fArr[i] = ((Number) it.next()).floatValue();
            i++;
        }
        return fArr;
    }

    public static HashSet Y0(ArrayList arrayList) {
        HashSet hashSet = new HashSet(ql6.p0(f02.a0(arrayList, 12)));
        W0(arrayList, hashSet);
        return hashSet;
    }

    public static int[] Z0(List list) {
        list.getClass();
        int[] iArr = new int[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Number) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    public static List a1(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return vec.M(d1(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return im3.D;
        }
        if (size != 1) {
            return new ArrayList(collection);
        }
        return vec.G(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static long[] b1(List list) {
        long[] jArr = new long[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = ((Number) it.next()).longValue();
            i++;
        }
        return jArr;
    }

    public static ArrayList c1(Collection collection) {
        collection.getClass();
        return new ArrayList(collection);
    }

    public static final List d1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new ArrayList((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        W0(iterable, arrayList);
        return arrayList;
    }

    public static Set e1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        W0(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Set f1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return is2.C(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(ql6.p0(collection.size()));
                W0(iterable, linkedHashSet);
                return linkedHashSet;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            W0(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet2 : is2.C(linkedHashSet2.iterator().next());
            }
        }
        return rm3.D;
    }

    public static qj0 g1(Iterable iterable) {
        iterable.getClass();
        return new qj0(new fe1(iterable, (byte) 6), (byte) 1);
    }

    public static ArrayList h1(Iterable iterable, Iterable iterable2) {
        iterable.getClass();
        iterable2.getClass();
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(f02.a0(iterable, 10), f02.a0(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new no7(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static rj0 i0(Iterable iterable) {
        iterable.getClass();
        return new rj0(iterable, (byte) 1);
    }

    public static double j0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        double dIntValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dIntValue += (double) ((Number) it.next()).intValue();
            i++;
            if (i < 0) {
                vec.U();
                throw null;
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dIntValue / ((double) i);
    }

    public static ArrayList k0(List list) {
        s98.g(500, 500);
        if (!(list instanceof RandomAccess)) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            it.getClass();
            Iterator itV = !it.hasNext() ? hm3.D : m61.v(new ht9(500, 500, it, null));
            while (itV.hasNext()) {
                arrayList.add((List) itV.next());
            }
            return arrayList;
        }
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / 500) + (size % 500 == 0 ? 0 : 1));
        for (int i = 0; i >= 0 && i < size; i += 500) {
            int i2 = size - i;
            if (500 <= i2) {
                i2 = 500;
            }
            ArrayList arrayList3 = new ArrayList(i2);
            for (int i3 = 0; i3 < i2; i3++) {
                arrayList3.add(list.get(i3 + i));
            }
            arrayList2.add(arrayList3);
        }
        return arrayList2;
    }

    public static boolean l0(Iterable iterable, Object obj) {
        int iIndexOf;
        iterable.getClass();
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (iterable instanceof List) {
            iIndexOf = ((List) iterable).indexOf(obj);
        } else {
            int i = 0;
            for (Object obj2 : iterable) {
                if (i < 0) {
                    vec.V();
                    throw null;
                }
                if (vc5.c(obj, obj2)) {
                    iIndexOf = i;
                } else {
                    i++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    public static List m0(Iterable iterable) {
        iterable.getClass();
        return a1(e1(iterable));
    }

    public static List n0(Iterable iterable, int i) {
        ArrayList arrayList;
        iterable.getClass();
        if (i < 0) {
            nb9.g(dl4.h(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return a1(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i;
            if (size <= 0) {
                return im3.D;
            }
            if (size == 1) {
                return vec.G(A0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i < size2) {
                        arrayList.add(list.get(i));
                        i++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i2 = 0;
        for (Object obj : iterable) {
            if (i2 >= i) {
                arrayList.add(obj);
            } else {
                i2++;
            }
        }
        return vec.M(arrayList);
    }

    public static List o0(int i, List list) {
        list.getClass();
        if (i < 0) {
            nb9.g(dl4.h(i, "Requested element count ", " is less than zero."));
            return null;
        }
        int size = list.size() - i;
        if (size < 0) {
            size = 0;
        }
        return S0(list, size);
    }

    public static Object p0(int i, Collection collection) {
        boolean z = collection instanceof List;
        if (z) {
            return ((List) collection).get(i);
        }
        pr0 pr0Var = new pr0(i, (byte) 3);
        if (z) {
            List list = (List) collection;
            if (i >= 0 && i < list.size()) {
                return list.get(i);
            }
            pr0Var.invoke(Integer.valueOf(i));
            throw null;
        }
        if (i < 0) {
            pr0Var.invoke(Integer.valueOf(i));
            throw null;
        }
        int i2 = 0;
        for (Object obj : collection) {
            int i3 = i2 + 1;
            if (i == i2) {
                return obj;
            }
            i2 = i3;
        }
        pr0Var.invoke(Integer.valueOf(i));
        throw null;
    }

    public static ArrayList q0(Iterable iterable) {
        iterable.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object r0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return s0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        nb9.i("Collection is empty.");
        return null;
    }

    public static Object s0(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.get(0);
        }
        nb9.i("List is empty.");
        return null;
    }

    public static Object t0(Iterable iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object u0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object v0(int i, List list) {
        list.getClass();
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    public static LinkedHashSet w0(Iterable iterable, Iterable iterable2) {
        iterable.getClass();
        iterable2.getClass();
        Collection collectionA1 = iterable2 instanceof Collection ? (Collection) iterable2 : a1(iterable2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : iterable) {
            if (collectionA1.contains(obj)) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }

    public static final void x0(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, vd4 vd4Var) throws IOException {
        iterable.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        appendable.append(charSequence2);
        int i = 0;
        for (Object obj : iterable) {
            i++;
            if (i > 1) {
                appendable.append(charSequence);
            }
            od7.c(appendable, obj, vd4Var);
        }
        appendable.append(charSequence3);
    }

    public static /* synthetic */ void y0(Iterable iterable, Appendable appendable, String str, String str2, String str3, vd4 vd4Var, int i) throws IOException {
        if ((i & 2) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 4) != 0 ? "" : str2;
        String str6 = (i & 8) != 0 ? "" : str3;
        if ((i & 64) != 0) {
            vd4Var = null;
        }
        x0(iterable, appendable, str4, str5, str6, "...", vd4Var);
    }

    public static String z0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, String str, vd4 vd4Var, int i) {
        if ((i & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence3 = charSequence;
        CharSequence charSequence4 = (i & 2) != 0 ? "" : charSequence2;
        String str2 = (i & 4) != 0 ? "" : str;
        if ((i & 32) != 0) {
            vd4Var = null;
        }
        iterable.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        StringBuilder sb = new StringBuilder();
        x0(iterable, sb, charSequence3, charSequence4, str2, "...", vd4Var);
        return sb.toString();
    }
}
