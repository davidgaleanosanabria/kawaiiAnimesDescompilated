package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class o16 {
    public final /* synthetic */ r16 a;

    public o16(r16 r16Var) {
        this.a = r16Var;
    }

    public final ArrayList a(int i, c10 c10Var) {
        ArrayList arrayList;
        b46 b46VarA;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = c10Var == null ? null : new ArrayList();
        r16 r16Var = this.a;
        iv9 iv9VarB = ql6.B();
        vd4 vd4VarE = iv9VarB != null ? iv9VarB.e() : null;
        iv9 iv9VarN0 = ql6.n0(iv9VarB);
        try {
            boolean z = r16Var.b;
            sp7 sp7Var = r16Var.e;
            a16 a16Var = z ? r16Var.c : (a16) sp7Var.getValue();
            if (a16Var != null) {
                wo8 wo8Var = new wo8();
                wo8Var.D = 1;
                List list = (List) a16Var.k.invoke(Integer.valueOf(i));
                int size = list.size();
                int i2 = 0;
                while (i2 < size) {
                    no7 no7Var = (no7) list.get(i2);
                    iv9 iv9VarB2 = ql6.B();
                    vd4 vd4VarE2 = iv9VarB2 != null ? iv9VarB2.e() : null;
                    iv9 iv9VarN1 = ql6.n0(iv9VarB2);
                    try {
                        ArrayList arrayList4 = arrayList3;
                        c46 c46Var = ((a16) sp7Var.getValue()).n;
                        ql6.y0(iv9VarB2, iv9VarN1, vd4VarE2);
                        if (c46Var == null) {
                            c46Var = r16Var.o;
                        }
                        c46 c46Var2 = c46Var;
                        if (c46Var2 != null) {
                            int iIntValue = ((Number) no7Var.D).intValue();
                            long j = ((xg2) no7Var.E).a;
                            i95 i95Var = r16.x;
                            a7 a7Var = new a7(arrayList4, wo8Var, list, c10Var, i, a16Var);
                            arrayList = arrayList4;
                            b46VarA = c46Var2.a(iIntValue, j, false, a7Var);
                        } else {
                            arrayList = arrayList4;
                            b46VarA = null;
                        }
                        if (b46VarA != null) {
                            arrayList2.add(b46VarA);
                        }
                        i2++;
                        arrayList3 = arrayList;
                        a16Var = a16Var;
                        wo8Var = wo8Var;
                        list = list;
                    } catch (Throwable th) {
                        ql6.y0(iv9VarB2, iv9VarN1, vd4VarE2);
                        throw th;
                    }
                }
            }
            ql6.y0(iv9VarB, iv9VarN0, vd4VarE);
            return arrayList2;
        } catch (Throwable th2) {
            ql6.y0(iv9VarB, iv9VarN0, vd4VarE);
            throw th2;
        }
    }
}
