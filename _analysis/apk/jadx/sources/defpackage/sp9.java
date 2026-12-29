package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class sp9 {
    public final String a;
    public final ArrayList b = new ArrayList();
    public no7 c = new no7("V", null);

    public sp9(ie5 ie5Var, String str, String str2) {
        this.a = str2;
    }

    public final void a(String str, qf5... qf5VarArr) {
        i6b i6bVar;
        str.getClass();
        if (qf5VarArr.length == 0) {
            i6bVar = null;
        } else {
            qj0 qj0Var = new qj0(new cb(qf5VarArr, (byte) 22), (byte) 1);
            int iP0 = ql6.p0(f02.a0(qj0Var, 10));
            if (iP0 < 16) {
                iP0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iP0);
            Iterator it = qj0Var.iterator();
            while (true) {
                ii3 ii3Var = (ii3) it;
                if (!ii3Var.E.hasNext()) {
                    break;
                }
                c55 c55Var = (c55) ii3Var.next();
                linkedHashMap.put(Integer.valueOf(c55Var.a), (qf5) c55Var.b);
            }
            i6bVar = new i6b(linkedHashMap);
        }
        this.b.add(new no7(str, i6bVar));
    }

    public final void b(kk5 kk5Var) {
        kk5Var.getClass();
        this.c = new no7(kk5Var.F, null);
    }

    public final void c(String str, qf5... qf5VarArr) {
        str.getClass();
        qj0 qj0Var = new qj0(new cb(qf5VarArr, (byte) 22), (byte) 1);
        int iP0 = ql6.p0(f02.a0(qj0Var, 10));
        if (iP0 < 16) {
            iP0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iP0);
        Iterator it = qj0Var.iterator();
        while (true) {
            ii3 ii3Var = (ii3) it;
            if (!ii3Var.E.hasNext()) {
                this.c = new no7(str, new i6b(linkedHashMap));
                return;
            } else {
                c55 c55Var = (c55) ii3Var.next();
                linkedHashMap.put(Integer.valueOf(c55Var.a), (qf5) c55Var.b);
            }
        }
    }
}
