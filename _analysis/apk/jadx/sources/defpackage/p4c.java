package defpackage;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class p4c extends AbstractMap {
    public static final jh4 I = new jh4(21);
    public final Object[] D;
    public final int[] E;
    public final o4c F;
    public Integer G;
    public String H;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractMap, p4c] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public p4c(p4c p4cVar, p4c p4cVar2) {
        Object obj;
        Object[] objArr;
        p4c abstractMap = new AbstractMap();
        abstractMap.F = new o4c(abstractMap, -1);
        abstractMap.G = null;
        abstractMap.H = null;
        int size = p4cVar2.size() + p4cVar.size();
        int i = p4cVar.E[p4cVar.size()] + p4cVar2.E[p4cVar2.size()];
        int i2 = size + 1;
        Object[] objArr2 = new Object[i];
        int[] iArr = new int[i2];
        int i3 = 0;
        iArr[0] = size;
        Map.Entry entryC = p4cVar.c(0);
        Map.Entry entryC2 = p4cVar2.c(0);
        int i4 = 0;
        int i5 = 0;
        int iA = size;
        int i6 = 0;
        while (true) {
            if (entryC == null && entryC2 == null) {
                break;
            }
            i6++;
            if (entryC != null) {
                if (entryC2 != null) {
                    int iCompareTo = ((String) entryC.getKey()).compareTo((String) entryC2.getKey());
                    if (iCompareTo == 0) {
                        int i7 = i4 + 1;
                        int i8 = i5 + 1;
                        objArr2[i6] = new AbstractMap.SimpleImmutableEntry((String) entryC.getKey(), new o4c(abstractMap, i6));
                        o4c o4cVar = (o4c) entryC.getValue();
                        o4c o4cVar2 = (o4c) entryC2.getValue();
                        int i9 = 0;
                        int i10 = 0;
                        abstractMap = abstractMap;
                        while (true) {
                            int iF = o4cVar.f();
                            p4c p4cVar3 = o4cVar.E;
                            if (i9 >= iF - o4cVar.e() && i10 >= o4cVar2.f() - o4cVar2.e()) {
                                break;
                            }
                            int iCompare = i9 == o4cVar.f() - o4cVar.e() ? 1 : i10 == o4cVar2.f() - o4cVar2.e() ? -1 : 0;
                            if (iCompare == 0) {
                                jh4 jh4Var = q4c.b;
                                iCompare = q4c.b.compare(p4cVar3.D[o4cVar.e() + i9], o4cVar2.E.D[o4cVar2.e() + i10]);
                            }
                            if (iCompare < 0) {
                                i9++;
                                obj = p4cVar3.D[o4cVar.e() + i9];
                            } else {
                                int i11 = i10 + 1;
                                Object obj2 = o4cVar2.E.D[o4cVar2.e() + i10];
                                if (iCompare == 0) {
                                    i10 = i11;
                                    obj = obj2;
                                    i9++;
                                } else {
                                    i10 = i11;
                                    obj = obj2;
                                    i9 = i9;
                                }
                            }
                            objArr2[iA] = obj;
                            abstractMap = this;
                            iA++;
                        }
                        iArr[i6] = iA;
                        entryC = p4cVar.c(i8);
                        entryC2 = p4cVar2.c(i7);
                        i5 = i8;
                        i4 = i7;
                        i3 = 0;
                    } else {
                        if (iCompareTo < 0) {
                        }
                        i3 = 0;
                        abstractMap = this;
                    }
                }
                i5++;
                iA = a(entryC, i6, iA, objArr2, iArr);
                entryC = p4cVar.c(i5);
                i3 = 0;
                abstractMap = this;
            }
            Map.Entry entry = entryC;
            i4++;
            int iA2 = a(entryC2, i6, iA, objArr2, iArr);
            entryC2 = p4cVar2.c(i4);
            iA = iA2;
            entryC = entry;
            i3 = 0;
            abstractMap = this;
        }
        int i12 = iArr[i3];
        int i13 = i12 - i6;
        if (i13 != 0) {
            for (int i14 = i3; i14 <= i6; i14++) {
                iArr[i14] = iArr[i14] - i13;
            }
            int i15 = iArr[i6];
            int i16 = i15 - i6;
            if (b(i, i15)) {
                objArr = new Object[i15];
                System.arraycopy(objArr2, i3, objArr, i3, i6);
            } else {
                objArr = objArr2;
            }
            System.arraycopy(objArr2, i12, objArr, i6, i16);
            objArr2 = objArr;
        }
        abstractMap.D = objArr2;
        int i17 = iArr[i3] + 1;
        abstractMap.E = b(i2, i17) ? Arrays.copyOf(iArr, i17) : iArr;
    }

    public static boolean b(int i, int i2) {
        return i > 16 && i * 9 > i2 * 10;
    }

    public final int a(Map.Entry entry, int i, int i2, Object[] objArr, int[] iArr) {
        o4c o4cVar = (o4c) entry.getValue();
        int iF = o4cVar.f() - o4cVar.e();
        System.arraycopy(o4cVar.E.D, o4cVar.e(), objArr, i2, iF);
        objArr[i] = new AbstractMap.SimpleImmutableEntry((String) entry.getKey(), new o4c(this, i));
        int i3 = i2 + iF;
        iArr[i + 1] = i3;
        return i3;
    }

    public final Map.Entry c(int i) {
        if (i < this.E[0]) {
            return (Map.Entry) this.D[i];
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.F;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Integer numValueOf = this.G;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(super.hashCode());
            this.G = numValueOf;
        }
        return numValueOf.intValue();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        String str = this.H;
        if (str != null) {
            return str;
        }
        String string = super.toString();
        this.H = string;
        return string;
    }

    public p4c() {
        List list = Collections.EMPTY_LIST;
        this.F = new o4c(this, -1);
        this.G = null;
        this.H = null;
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            int size = list.size();
            Object[] objArr = new Object[size];
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                int[] iArr = {0};
                this.D = b(size, 0) ? Arrays.copyOf(objArr, 0) : objArr;
                this.E = iArr;
                return;
            }
            throw dl4.f(it2);
        }
        throw dl4.f(it);
    }
}
