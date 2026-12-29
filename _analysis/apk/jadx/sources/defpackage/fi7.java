package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fi7 extends z77 {
    public final qx0 h;
    public boolean i;

    public fi7(qx0 qx0Var, gi7 gi7Var) {
        super(gi7Var, qx0Var.b, 0);
        this.h = qx0Var;
        this.i = true;
    }

    @Override // defpackage.z77
    public final void c() {
        qx0 qx0Var = this.h;
        switch (qx0Var.d) {
            case 0:
                ((y4) qx0Var.e).i();
                return;
            case 1:
                ic4 ic4Var = (ic4) qx0Var.e;
                if (ic4.l(3)) {
                    Objects.toString(ic4Var);
                }
                if (ic4.l(3)) {
                    Objects.toString((ey0) ic4Var.g);
                }
                ey0 ey0Var = (ey0) ic4Var.g;
                if (ey0Var != null) {
                    ey0Var.d = false;
                    ArrayList arrayList = ey0Var.a;
                    int size = arrayList.size() - 1;
                    while (size >= 0) {
                        kc4 kc4Var = (kc4) arrayList.get(size);
                        if (kc4Var.c) {
                            if (kc4Var.a == 8) {
                                kc4Var.c = false;
                                arrayList.remove(size - 1);
                                size--;
                            } else {
                                kc4Var.b.getClass();
                                kc4Var.a = 2;
                                kc4Var.c = false;
                                for (int i = size - 1; i >= 0; i--) {
                                    kc4 kc4Var2 = (kc4) arrayList.get(i);
                                    if (kc4Var2.c) {
                                        kc4Var2.b.getClass();
                                        arrayList.remove(i);
                                        size--;
                                    }
                                }
                            }
                        }
                        size--;
                    }
                    ey0 ey0Var2 = (ey0) ic4Var.g;
                    j0 j0Var = new j0((Object) ic4Var, (byte) 25);
                    ArrayList arrayList2 = ey0Var2.b;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        ey0Var2.b = arrayList2;
                    }
                    arrayList2.add(j0Var);
                    ((ey0) ic4Var.g).a(false);
                    ic4Var.k();
                    throw null;
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.z77
    public final void d() {
        qx0 qx0Var = this.h;
        switch (qx0Var.d) {
            case 0:
                ((y4) qx0Var.e).j();
                return;
            case 1:
                ic4 ic4Var = (ic4) qx0Var.e;
                if (ic4.l(3)) {
                    Objects.toString(ic4Var);
                }
                ic4Var.k();
                throw null;
            default:
                ((vd4) qx0Var.e).invoke(qx0Var);
                return;
        }
    }

    @Override // defpackage.z77
    public final void e(w77 w77Var) {
        kx0 kx0Var = new kx0(w77Var);
        qx0 qx0Var = this.h;
        switch (qx0Var.d) {
            case 0:
                ((y4) qx0Var.e).k(kx0Var);
                return;
            case 1:
                ic4 ic4Var = (ic4) qx0Var.e;
                if (ic4.l(2)) {
                    Objects.toString(ic4Var);
                }
                if (((ey0) ic4Var.g) != null) {
                    ArrayList arrayList = new ArrayList(Collections.singletonList((ey0) ic4Var.g));
                    HashSet<kx2> hashSet = new HashSet();
                    Iterator it = ((ey0) arrayList.get(0)).a.iterator();
                    while (it.hasNext()) {
                        f63 f63Var = ((kc4) it.next()).b;
                    }
                    for (kx2 kx2Var : hashSet) {
                        kx2Var.getClass();
                        ic4.l(2);
                        ArrayList arrayList2 = kx2Var.c;
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            ((ey9) it2.next()).getClass();
                            j02.e0(arrayList3, null);
                        }
                        List listA1 = e02.a1(e02.f1(arrayList3));
                        int size = listA1.size();
                        for (int i = 0; i < size; i++) {
                            ((dy9) listA1.get(i)).a(kx0Var, kx2Var.a);
                        }
                    }
                    Iterator it3 = ((ArrayList) ic4Var.e).iterator();
                    if (it3.hasNext()) {
                        throw dl4.f(it3);
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.z77
    public final void f(w77 w77Var) {
        w77Var.getClass();
        qx0 qx0Var = this.h;
        new kx0(w77Var);
        switch (qx0Var.d) {
            case 0:
                ((y4) qx0Var.e).l();
                return;
            case 1:
                ic4 ic4Var = (ic4) qx0Var.e;
                if (ic4.l(3)) {
                    Objects.toString(ic4Var);
                }
                HashSet<kx2> hashSet = new HashSet();
                bi2 bi2Var = (bi2) ic4Var.f;
                bi2Var.getClass();
                ArrayList arrayList = new ArrayList();
                for (jc4 jc4Var : bi2Var.b.values()) {
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    ((jc4) it.next()).getClass();
                    throw null;
                }
                for (kx2 kx2Var : hashSet) {
                    kx2Var.getClass();
                    ic4.l(2);
                    boolean zIsAttachedToWindow = kx2Var.a.isAttachedToWindow();
                    synchronized (kx2Var.b) {
                        Iterator it2 = kx2Var.b.iterator();
                        while (it2.hasNext()) {
                            ((ey9) it2.next()).getClass();
                        }
                        kx2Var.a(kx2Var.b);
                        ArrayList<ey9> arrayList2 = new ArrayList(kx2Var.c);
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            ((ey9) it3.next()).getClass();
                        }
                        for (ey9 ey9Var : arrayList2) {
                            if (ic4.l(2)) {
                                if (!zIsAttachedToWindow) {
                                    Objects.toString(kx2Var.a);
                                }
                                Objects.toString(ey9Var);
                            }
                            ey9Var.a(kx2Var.a);
                        }
                        ArrayList<ey9> arrayList3 = new ArrayList(kx2Var.b);
                        Iterator it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            ((ey9) it4.next()).getClass();
                        }
                        for (ey9 ey9Var2 : arrayList3) {
                            if (ic4.l(2)) {
                                if (!zIsAttachedToWindow) {
                                    Objects.toString(kx2Var.a);
                                }
                                Objects.toString(ey9Var2);
                            }
                            ey9Var2.a(kx2Var.a);
                        }
                    }
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            default:
                return;
        }
    }

    public final void j(boolean z) {
        this.i = z;
        i(z && this.h.b);
    }
}
