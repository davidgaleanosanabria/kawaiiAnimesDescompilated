package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class x5b implements Iterable, mm5 {
    public static final ie5 E = new ie5((byte) 29);
    public static final x5b F = new x5b(im3.D);
    public final hj0 D;

    public x5b(List list) {
        this.D = am3.D;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            la0 la0Var = (la0) it.next();
            la0Var.getClass();
            String strD = pq8.a.b(la0.class).d();
            strD.getClass();
            int iN1 = E.n1(strD);
            int iE = this.D.e();
            if (iE != 0) {
                if (iE == 1) {
                    hj0 hj0Var = this.D;
                    try {
                        hj0Var.getClass();
                        dj7 dj7Var = (dj7) hj0Var;
                        int i = dj7Var.E;
                        if (i == iN1) {
                            this.D = new dj7(iN1, la0Var);
                        } else {
                            kj0 kj0Var = new kj0();
                            kj0Var.D = new Object[20];
                            kj0Var.E = 0;
                            kj0Var.f(i, dj7Var.D);
                            this.D = kj0Var;
                        }
                    } catch (ClassCastException e) {
                        l24.t(e(hj0Var, 1, "OneElementArrayMap"), e);
                        throw null;
                    }
                }
                this.D.f(iN1, la0Var);
            } else {
                hj0 hj0Var2 = this.D;
                if (!(hj0Var2 instanceof am3)) {
                    fi3.n(e(hj0Var2, 0, "EmptyArrayMap"));
                    throw null;
                }
                this.D = new dj7(iN1, la0Var);
            }
        }
    }

    public static String e(hj0 hj0Var, int i, String str) {
        StringBuilder sb = new StringBuilder("Race condition happened, the size of ArrayMap is " + i + " but it isn't an `" + str + '`');
        sb.append('\n');
        StringBuilder sb2 = new StringBuilder("Type: ");
        sb2.append(hj0Var.getClass());
        sb.append(sb2.toString());
        sb.append('\n');
        StringBuilder sb3 = new StringBuilder();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) E.E;
        sb3.append("[\n");
        ArrayList arrayList = new ArrayList(f02.a0(hj0Var, 10));
        int i2 = 0;
        for (Object obj : hj0Var) {
            int i3 = i2 + 1;
            Object obj2 = null;
            if (i2 < 0) {
                vec.V();
                throw null;
            }
            for (Object obj3 : concurrentHashMap.entrySet()) {
                if (((Number) ((Map.Entry) obj3).getValue()).intValue() == i2) {
                    obj2 = obj3;
                    break;
                }
            }
            sb3.append("  " + ((Map.Entry) obj2) + s1.BEGIN_LIST + i2 + "]: " + obj);
            sb3.append('\n');
            arrayList.add(sb3);
            i2 = i3;
        }
        sb3.append("]");
        sb3.append('\n');
        sb.append("Content: ".concat(sb3.toString()));
        sb.append('\n');
        return sb.toString();
    }

    public final boolean isEmpty() {
        return this.D.e() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.D.iterator();
    }
}
