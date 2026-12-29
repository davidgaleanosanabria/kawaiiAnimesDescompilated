package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zp7 {
    public final String a;
    public final String b;

    public zp7(fr1 fr1Var, String str) {
        int i;
        int iQ;
        int iE = fr1Var.E();
        if (fr1Var.M != null) {
            int iQ2 = fr1Var.q(iE);
            i = fr1Var.N;
            if (iQ2 != -1) {
                i = iQ2 + i + 1;
            }
        } else {
            i = 1;
        }
        int iE2 = fr1Var.E();
        if (fr1Var.M != null && (iQ = fr1Var.q(iE2)) != -1) {
            ArrayList arrayList = fr1Var.M;
            arrayList.getClass();
            Object obj = arrayList.get(iQ);
            obj.getClass();
            iE2 -= ((Number) obj).intValue();
        }
        this.a = i + ":" + (iE2 + 1);
        this.b = str;
    }

    public final String toString() {
        return dl4.o("<", this.a, ">: ", this.b);
    }
}
