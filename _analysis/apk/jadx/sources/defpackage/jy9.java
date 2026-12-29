package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jy9 {
    public static final ArrayList a;
    public static final ArrayList b;
    public static final Map c;
    public static final LinkedHashMap d;
    public static final Set e;
    public static final Set f;
    public static final fy9 g;
    public static final Map h;
    public static final LinkedHashMap i;
    public static final HashSet j;
    public static final LinkedHashMap k;

    static {
        Set setI0 = oj0.I0(new String[]{"containsAll", "removeAll", "retainAll"});
        ArrayList arrayList = new ArrayList(f02.a0(setI0, 10));
        Iterator it = setI0.iterator();
        while (it.hasNext()) {
            arrayList.add(po2.L("java/util/Collection", (String) it.next(), "Ljava/util/Collection;", kk5.BOOLEAN.F));
        }
        a = arrayList;
        ArrayList arrayList2 = new ArrayList(f02.a0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((fy9) it2.next()).e);
        }
        b = arrayList2;
        ArrayList arrayList3 = a;
        ArrayList arrayList4 = new ArrayList(f02.a0(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((fy9) it3.next()).b.b());
        }
        kk5 kk5Var = kk5.BOOLEAN;
        String str = kk5Var.F;
        String str2 = kk5Var.F;
        fy9 fy9VarL = po2.L("java/util/Collection", "contains", "Ljava/lang/Object;", str);
        iy9 iy9Var = iy9.G;
        no7 no7Var = new no7(fy9VarL, iy9Var);
        no7 no7Var2 = new no7(po2.L("java/util/Collection", "remove", "Ljava/lang/Object;", str2), iy9Var);
        no7 no7Var3 = new no7(po2.L("java/util/Map", "containsKey", "Ljava/lang/Object;", str2), iy9Var);
        no7 no7Var4 = new no7(po2.L("java/util/Map", "containsValue", "Ljava/lang/Object;", str2), iy9Var);
        no7 no7Var5 = new no7(po2.L("java/util/Map", "remove", "Ljava/lang/Object;Ljava/lang/Object;", str2), iy9Var);
        no7 no7Var6 = new no7(po2.L("java/util/Map", "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), iy9.H);
        fy9 fy9VarL2 = po2.L("java/util/Map", "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        iy9 iy9Var2 = iy9.E;
        no7 no7Var7 = new no7(fy9VarL2, iy9Var2);
        no7 no7Var8 = new no7(po2.L("java/util/Map", "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), iy9Var2);
        kk5 kk5Var2 = kk5.INT;
        fy9 fy9VarL3 = po2.L("java/util/List", "indexOf", "Ljava/lang/Object;", kk5Var2.F);
        iy9 iy9Var3 = iy9.F;
        Map mapU0 = pl6.U0(no7Var, no7Var2, no7Var3, no7Var4, no7Var5, no7Var6, no7Var7, no7Var8, new no7(fy9VarL3, iy9Var3), new no7(po2.L("java/util/List", "lastIndexOf", "Ljava/lang/Object;", kk5Var2.F), iy9Var3));
        c = mapU0;
        LinkedHashMap linkedHashMap = new LinkedHashMap(ql6.p0(mapU0.size()));
        for (Map.Entry entry : mapU0.entrySet()) {
            linkedHashMap.put(((fy9) entry.getKey()).e, entry.getValue());
        }
        d = linkedHashMap;
        LinkedHashSet linkedHashSetN = xj9.N(c.keySet(), a);
        ArrayList arrayList5 = new ArrayList(f02.a0(linkedHashSetN, 10));
        Iterator it4 = linkedHashSetN.iterator();
        while (it4.hasNext()) {
            arrayList5.add(((fy9) it4.next()).b);
        }
        e = e02.f1(arrayList5);
        ArrayList arrayList6 = new ArrayList(f02.a0(linkedHashSetN, 10));
        Iterator it5 = linkedHashSetN.iterator();
        while (it5.hasNext()) {
            arrayList6.add(((fy9) it5.next()).e);
        }
        f = e02.f1(arrayList6);
        kk5 kk5Var3 = kk5.INT;
        String str3 = kk5Var3.F;
        String str4 = kk5Var3.F;
        fy9 fy9VarL4 = po2.L("java/util/List", "removeAt", str3, "Ljava/lang/Object;");
        g = fy9VarL4;
        Map mapU1 = pl6.U0(new no7(po2.L("java/lang/Number", "toByte", "", kk5.BYTE.F), p47.e("byteValue")), new no7(po2.L("java/lang/Number", "toShort", "", kk5.SHORT.F), p47.e("shortValue")), new no7(po2.L("java/lang/Number", "toInt", "", str4), p47.e("intValue")), new no7(po2.L("java/lang/Number", "toLong", "", kk5.LONG.F), p47.e("longValue")), new no7(po2.L("java/lang/Number", "toFloat", "", kk5.FLOAT.F), p47.e("floatValue")), new no7(po2.L("java/lang/Number", "toDouble", "", kk5.DOUBLE.F), p47.e("doubleValue")), new no7(fy9VarL4, p47.e("remove")), new no7(po2.L("java/lang/CharSequence", "get", str4, kk5.CHAR.F), p47.e("charAt")), new no7(po2.L("java/util/concurrent/atomic/AtomicInteger", "load", "", "I"), p47.e("get")), new no7(po2.L("java/util/concurrent/atomic/AtomicInteger", "store", "I", "V"), p47.e("set")), new no7(po2.L("java/util/concurrent/atomic/AtomicInteger", "exchange", "I", "I"), p47.e("getAndSet")), new no7(po2.L("java/util/concurrent/atomic/AtomicInteger", "fetchAndAdd", "I", "I"), p47.e("getAndAdd")), new no7(po2.L("java/util/concurrent/atomic/AtomicInteger", "addAndFetch", "I", "I"), p47.e("addAndGet")), new no7(po2.L("java/util/concurrent/atomic/AtomicLong", "load", "", "J"), p47.e("get")), new no7(po2.L("java/util/concurrent/atomic/AtomicLong", "store", "J", "V"), p47.e("set")), new no7(po2.L("java/util/concurrent/atomic/AtomicLong", "exchange", "J", "J"), p47.e("getAndSet")), new no7(po2.L("java/util/concurrent/atomic/AtomicLong", "fetchAndAdd", "J", "J"), p47.e("getAndAdd")), new no7(po2.L("java/util/concurrent/atomic/AtomicLong", "addAndFetch", "J", "J"), p47.e("addAndGet")), new no7(po2.L("java/util/concurrent/atomic/AtomicBoolean", "load", "", "Z"), p47.e("get")), new no7(po2.L("java/util/concurrent/atomic/AtomicBoolean", "store", "Z", "V"), p47.e("set")), new no7(po2.L("java/util/concurrent/atomic/AtomicBoolean", "exchange", "Z", "Z"), p47.e("getAndSet")), new no7(po2.L("java/util/concurrent/atomic/AtomicReference", "load", "", "Ljava/lang/Object;"), p47.e("get")), new no7(po2.L("java/util/concurrent/atomic/AtomicReference", "store", "Ljava/lang/Object;", "V"), p47.e("set")), new no7(po2.L("java/util/concurrent/atomic/AtomicReference", "exchange", "Ljava/lang/Object;", "Ljava/lang/Object;"), p47.e("getAndSet")), new no7(po2.L("java/util/concurrent/atomic/AtomicIntegerArray", "loadAt", "I", "I"), p47.e("get")), new no7(po2.L("java/util/concurrent/atomic/AtomicIntegerArray", "storeAt", "II", "V"), p47.e("set")), new no7(po2.L("java/util/concurrent/atomic/AtomicIntegerArray", "exchangeAt", "II", "I"), p47.e("getAndSet")), new no7(po2.L("java/util/concurrent/atomic/AtomicIntegerArray", "compareAndSetAt", "III", "Z"), p47.e("compareAndSet")), new no7(po2.L("java/util/concurrent/atomic/AtomicIntegerArray", "fetchAndAddAt", "II", "I"), p47.e("getAndAdd")), new no7(po2.L("java/util/concurrent/atomic/AtomicIntegerArray", "addAndFetchAt", "II", "I"), p47.e("addAndGet")), new no7(po2.L("java/util/concurrent/atomic/AtomicLongArray", "loadAt", "I", "J"), p47.e("get")), new no7(po2.L("java/util/concurrent/atomic/AtomicLongArray", "storeAt", "IJ", "V"), p47.e("set")), new no7(po2.L("java/util/concurrent/atomic/AtomicLongArray", "exchangeAt", "IJ", "J"), p47.e("getAndSet")), new no7(po2.L("java/util/concurrent/atomic/AtomicLongArray", "compareAndSetAt", "IJJ", "Z"), p47.e("compareAndSet")), new no7(po2.L("java/util/concurrent/atomic/AtomicLongArray", "fetchAndAddAt", "IJ", "J"), p47.e("getAndAdd")), new no7(po2.L("java/util/concurrent/atomic/AtomicLongArray", "addAndFetchAt", "IJ", "J"), p47.e("addAndGet")), new no7(po2.L("java/util/concurrent/atomic/AtomicReferenceArray", "loadAt", "I", "Ljava/lang/Object;"), p47.e("get")), new no7(po2.L("java/util/concurrent/atomic/AtomicReferenceArray", "storeAt", "ILjava/lang/Object;", "V"), p47.e("set")), new no7(po2.L("java/util/concurrent/atomic/AtomicReferenceArray", "exchangeAt", "ILjava/lang/Object;", "Ljava/lang/Object;"), p47.e("getAndSet")), new no7(po2.L("java/util/concurrent/atomic/AtomicReferenceArray", "compareAndSetAt", "ILjava/lang/Object;Ljava/lang/Object;", "Z"), p47.e("compareAndSet")));
        h = mapU1;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ql6.p0(mapU1.size()));
        for (Map.Entry entry2 : mapU1.entrySet()) {
            linkedHashMap2.put(((fy9) entry2.getKey()).e, entry2.getValue());
        }
        i = linkedHashMap2;
        Map map = h;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            fy9 fy9Var = (fy9) entry3.getKey();
            p47 p47Var = (p47) entry3.getValue();
            String str5 = fy9Var.a;
            String str6 = fy9Var.c;
            String str7 = fy9Var.d;
            p47Var.getClass();
            linkedHashSet.add(str5 + '.' + (p47Var + '(' + str6 + ')' + str7));
        }
        Set setKeySet = h.keySet();
        HashSet hashSet = new HashSet();
        Iterator it6 = setKeySet.iterator();
        while (it6.hasNext()) {
            hashSet.add(((fy9) it6.next()).b);
        }
        j = hashSet;
        Set<Map.Entry> setEntrySet = h.entrySet();
        ArrayList<no7> arrayList7 = new ArrayList(f02.a0(setEntrySet, 10));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList7.add(new no7(((fy9) entry4.getKey()).b, entry4.getValue()));
        }
        int iP0 = ql6.p0(f02.a0(arrayList7, 10));
        if (iP0 < 16) {
            iP0 = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iP0);
        for (no7 no7Var9 : arrayList7) {
            linkedHashMap3.put((p47) no7Var9.E, (p47) no7Var9.D);
        }
        k = linkedHashMap3;
    }
}
