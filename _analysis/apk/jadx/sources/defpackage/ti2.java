package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ti2 extends y4 {
    public static final ti2 f = new ti2("*", "*", im3.D);
    public final String d;
    public final String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti2(String str, String str2, List list) {
        super(str + '/' + str2, list);
        str.getClass();
        str2.getClass();
        list.getClass();
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ti2)) {
            return false;
        }
        ti2 ti2Var = (ti2) obj;
        return y5a.v0(this.d, ti2Var.d, true) && y5a.v0(this.e, ti2Var.e, true) && vc5.c((List) this.c, (List) ti2Var.c);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.d.toLowerCase(locale);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.e.toLowerCase(locale);
        lowerCase2.getClass();
        int iHashCode2 = lowerCase2.hashCode();
        return (((List) this.c).hashCode() * 31) + iHashCode2 + (iHashCode * 31) + iHashCode;
    }

    public final boolean o(ti2 ti2Var) {
        boolean zV0;
        ti2Var.getClass();
        String str = ti2Var.e;
        String str2 = ti2Var.d;
        if (!vc5.c(str2, "*") && !y5a.v0(str2, this.d, true)) {
            return false;
        }
        if (!vc5.c(str, "*") && !y5a.v0(str, this.e, true)) {
            return false;
        }
        for (co4 co4Var : (List) ti2Var.c) {
            String str3 = co4Var.a;
            String str4 = co4Var.b;
            if (!vc5.c(str3, "*")) {
                String strM = m(str3);
                zV0 = vc5.c(str4, "*") ? strM != null : y5a.v0(strM, str4, true);
            } else if (!vc5.c(str4, "*")) {
                List list = (List) this.c;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (y5a.v0(((co4) it.next()).b, str4, true)) {
                            }
                        }
                    }
                }
            }
            if (!zV0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (defpackage.y5a.v0(r1.b, r7, true) != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ti2 p(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.c
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            if (r1 == 0) goto L4c
            r2 = 1
            if (r1 == r2) goto L34
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L4c
            java.util.Iterator r1 = r0.iterator()
        L17:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L4c
            java.lang.Object r3 = r1.next()
            co4 r3 = (defpackage.co4) r3
            java.lang.String r4 = r3.a
            boolean r4 = defpackage.y5a.v0(r4, r6, r2)
            if (r4 == 0) goto L17
            java.lang.String r3 = r3.b
            boolean r3 = defpackage.y5a.v0(r3, r7, r2)
            if (r3 == 0) goto L17
            goto L4b
        L34:
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            co4 r1 = (defpackage.co4) r1
            java.lang.String r3 = r1.a
            boolean r3 = defpackage.y5a.v0(r3, r6, r2)
            if (r3 == 0) goto L4c
            java.lang.String r1 = r1.b
            boolean r1 = defpackage.y5a.v0(r1, r7, r2)
            if (r1 == 0) goto L4c
        L4b:
            return r5
        L4c:
            ti2 r1 = new ti2
            java.lang.Object r2 = r5.b
            java.lang.String r2 = (java.lang.String) r2
            co4 r3 = new co4
            r3.<init>(r6, r7)
            java.util.ArrayList r6 = defpackage.e02.I0(r0, r3)
            java.lang.String r7 = r5.d
            java.lang.String r5 = r5.e
            r1.<init>(r7, r5, r2, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti2.p(java.lang.String, java.lang.String):ti2");
    }

    public ti2(String str, String str2, String str3, ArrayList arrayList) {
        super(str3, arrayList);
        this.d = str;
        this.e = str2;
    }
}
