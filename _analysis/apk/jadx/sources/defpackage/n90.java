package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class n90 implements CharSequence {
    public final List D;
    public final String E;
    public final ArrayList F;
    public final ArrayList G;

    static {
        i95 i95Var = o59.a;
    }

    public n90(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.D = list;
        this.E = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i = 0; i < size; i++) {
                m90 m90Var = (m90) list.get(i);
                Object obj = m90Var.a;
                if (obj instanceof tx9) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(m90Var);
                } else if (obj instanceof uo7) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(m90Var);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.F = arrayList;
        this.G = arrayList2;
        List listR0 = arrayList2 != null ? e02.R0(arrayList2, new ul2((byte) 11)) : null;
        if (listR0 == null || listR0.isEmpty()) {
            return;
        }
        int i2 = ((m90) e02.s0(listR0)).c;
        w17 w17Var = w95.a;
        w17 w17Var2 = new w17(1);
        w17Var2.a(i2);
        int size2 = listR0.size();
        for (int i3 = 1; i3 < size2; i3++) {
            m90 m90Var2 = (m90) listR0.get(i3);
            while (w17Var2.b != 0) {
                int iD = w17Var2.d();
                if (m90Var2.b < iD) {
                    int i4 = m90Var2.c;
                    if (i4 <= iD) {
                        break;
                    }
                    n75.a("Paragraph overlap not allowed, end " + i4 + " should be less than or equal to " + iD);
                    break;
                }
                w17Var2.e(w17Var2.b - 1);
            }
            w17Var2.a(m90Var2.c);
        }
    }

    public final List a(int i) {
        List list = this.D;
        if (list == null) {
            return im3.D;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            m90 m90Var = (m90) obj;
            if ((m90Var.a instanceof ha6) && o90.b(0, i, m90Var.b, m90Var.c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final n90 b(vd4 vd4Var) {
        l90 l90Var = new l90(this);
        ArrayList arrayList = l90Var.E;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            m90 m90Var = (m90) vd4Var.invoke(((k90) arrayList.get(i)).a(Integer.MIN_VALUE));
            arrayList.set(i, new k90(m90Var.a, m90Var.b, m90Var.c, m90Var.d));
        }
        return l90Var.b();
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final n90 subSequence(int i, int i2) {
        if (!(i <= i2)) {
            n75.a("start (" + i + ") should be less or equal to end (" + i2 + ")");
        }
        String str = this.E;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i, i2);
        n90 n90Var = o90.a;
        if (i > i2) {
            n75.a("start (" + i + ") should be less than or equal to end (" + i2 + ")");
        }
        List list = this.D;
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                m90 m90Var = (m90) list.get(i3);
                int i4 = m90Var.b;
                int i5 = m90Var.c;
                if (o90.b(i, i2, i4, i5)) {
                    arrayList2.add(new m90(m90Var.a, Math.max(i, m90Var.b) - i, Math.min(i2, i5) - i, m90Var.d));
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        return new n90(arrayList, strSubstring);
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.E.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n90)) {
            return false;
        }
        n90 n90Var = (n90) obj;
        return vc5.c(this.E, n90Var.E) && vc5.c(this.D, n90Var.D);
    }

    public final int hashCode() {
        int iHashCode = this.E.hashCode() * 31;
        List list = this.D;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.E.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.E;
    }

    public /* synthetic */ n90(String str) {
        this(str, im3.D);
    }

    public n90(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
