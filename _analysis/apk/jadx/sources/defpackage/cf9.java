package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cf9 extends df9 {
    public static ye9 M(Iterator it) {
        it.getClass();
        return N(new rj0(it, (byte) 4));
    }

    public static ye9 N(ye9 ye9Var) {
        return ye9Var instanceof wg2 ? ye9Var : new wg2(ye9Var);
    }

    public static int O(ye9 ye9Var) {
        Iterator it = ye9Var.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                vec.U();
                throw null;
            }
        }
        return i;
    }

    public static ye9 P(ye9 ye9Var, int i) {
        if (i < 0) {
            nb9.g(dl4.h(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return ye9Var;
        }
        return ye9Var instanceof ki3 ? ((ki3) ye9Var).b(i) : new ji3(ye9Var, i);
    }

    public static n14 Q(ye9 ye9Var, vd4 vd4Var) {
        ye9Var.getClass();
        vd4Var.getClass();
        return new n14(ye9Var, true, vd4Var);
    }

    public static Object R(ye9 ye9Var) {
        Iterator it = ye9Var.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static final a44 S(ye9 ye9Var, vd4 vd4Var) {
        if (!(ye9Var instanceof qva)) {
            return new a44(ye9Var, new m59((byte) 26), vd4Var);
        }
        qva qvaVar = (qva) ye9Var;
        return new a44(qvaVar.a, qvaVar.b, vd4Var);
    }

    public static ye9 T(sd4 sd4Var) {
        return N(new e93(sd4Var, new fc0(sd4Var, (byte) 15)));
    }

    public static ye9 U(Object obj, vd4 vd4Var) {
        vd4Var.getClass();
        return obj == null ? qm3.a : new e93(new wa9(obj, (byte) 1), vd4Var);
    }

    public static String V(ye9 ye9Var, String str) {
        ye9Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : ye9Var) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) str);
            }
            od7.c(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static Object W(ye9 ye9Var) {
        Iterator it = ye9Var.iterator();
        if (!it.hasNext()) {
            nb9.i("Sequence is empty.");
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static ye9 X(Object... objArr) {
        return oj0.P(objArr);
    }

    public static ye9 Y(ye9 ye9Var, int i) {
        if (i < 0) {
            nb9.g(dl4.h(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return qm3.a;
        }
        return ye9Var instanceof ki3 ? ((ki3) ye9Var).a(i) : new dda(ye9Var, i);
    }

    public static List Z(ye9 ye9Var) {
        ye9Var.getClass();
        Iterator it = ye9Var.iterator();
        if (!it.hasNext()) {
            return im3.D;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return vec.G(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static Set a0(ye9 ye9Var) {
        Iterator it = ye9Var.iterator();
        if (!it.hasNext()) {
            return rm3.D;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return is2.C(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }
}
