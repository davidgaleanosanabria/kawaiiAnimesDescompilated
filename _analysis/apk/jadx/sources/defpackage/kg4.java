package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kg4 implements Cloneable {
    public final vg4 D;
    public vg4 E;

    public kg4(vg4 vg4Var) {
        this.D = vg4Var;
        if (vg4Var.m()) {
            fi3.j("Default instance must be immutable.");
            throw null;
        }
        this.E = vg4Var.q();
    }

    public static void a(Iterable iterable, List list) {
        Charset charset = tb5.a;
        iterable.getClass();
        if (iterable instanceof a66) {
            List listB = ((a66) iterable).b();
            a66 a66Var = (a66) list;
            int size = list.size();
            for (Object obj : listB) {
                if (obj == null) {
                    String str = "Element at index " + (a66Var.size() - size) + " is null.";
                    for (int size2 = a66Var.size() - 1; size2 >= size; size2--) {
                        a66Var.remove(size2);
                    }
                    l24.r(str);
                    return;
                }
                if (obj instanceof qd1) {
                    a66Var.o((qd1) obj);
                } else {
                    a66Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof q88) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size3 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                for (int size4 = list.size() - 1; size4 >= size3; size4--) {
                    list.remove(size4);
                }
                l24.r(str2);
                return;
            }
            list.add(obj2);
        }
    }

    public static void e(Object obj, Object obj2) {
        uh8 uh8Var = uh8.c;
        uh8Var.getClass();
        uh8Var.a(obj.getClass()).a(obj, obj2);
    }

    public final vg4 b() {
        vg4 vg4VarC = c();
        vg4VarC.getClass();
        if (vg4.l(vg4VarC, true)) {
            return vg4VarC;
        }
        throw new jab();
    }

    public final vg4 c() {
        boolean zM = this.E.m();
        vg4 vg4Var = this.E;
        if (!zM) {
            return vg4Var;
        }
        vg4Var.n();
        return this.E;
    }

    public final Object clone() {
        kg4 kg4Var = (kg4) this.D.i(5);
        kg4Var.E = c();
        return kg4Var;
    }

    public final void d() {
        if (this.E.m()) {
            return;
        }
        vg4 vg4VarQ = this.D.q();
        e(vg4VarQ, this.E);
        this.E = vg4VarQ;
    }
}
