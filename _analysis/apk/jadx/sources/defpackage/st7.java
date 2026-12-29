package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class st7 {
    public final ArrayList E;
    public int F;
    public boolean G;
    public yt7 H;
    public final tf2 D = s98.a(true);
    private volatile /* synthetic */ Object interceptors$delegate = null;

    public st7(yt7... yt7VarArr) {
        this.E = vec.L(Arrays.copyOf(yt7VarArr, yt7VarArr.length));
    }

    public final Object c(Object obj, Object obj2, mj2 mj2Var) {
        xk2 context = mj2Var.getContext();
        List listQ = q();
        boolean zH = h();
        obj2.getClass();
        context.getClass();
        return ((wt7.a || zH) ? new hs2(obj, listQ, obj2, context) : new gaa(obj2, obj, listQ)).a(mj2Var, obj2);
    }

    public final boolean e(st7 st7Var) {
        ArrayList arrayList = this.E;
        if (st7Var.E.isEmpty()) {
            return true;
        }
        int i = 0;
        if (!arrayList.isEmpty()) {
            return false;
        }
        ArrayList arrayList2 = st7Var.E;
        int size = arrayList2.size() - 1;
        if (size >= 0) {
            while (true) {
                Object obj = arrayList2.get(i);
                if (obj instanceof yt7) {
                    arrayList.add(obj);
                } else if (obj instanceof gt7) {
                    gt7 gt7Var = (gt7) obj;
                    yt7 yt7Var = gt7Var.a;
                    vc5 vc5Var = gt7Var.b;
                    gt7Var.d = true;
                    arrayList.add(new gt7(yt7Var, vc5Var, gt7Var.c));
                }
                if (i == size) {
                    break;
                }
                i++;
            }
        }
        this.F += st7Var.F;
        this.interceptors$delegate = st7Var.q();
        this.G = true;
        this.H = null;
        return true;
    }

    public final gt7 f(yt7 yt7Var) {
        ArrayList arrayList = this.E;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == yt7Var) {
                gt7 gt7Var = new gt7(yt7Var, bu7.m);
                arrayList.set(i, gt7Var);
                return gt7Var;
            }
            if (obj instanceof gt7) {
                gt7 gt7Var2 = (gt7) obj;
                if (gt7Var2.a == yt7Var) {
                    return gt7Var2;
                }
            }
        }
        return null;
    }

    public final int g(yt7 yt7Var) {
        ArrayList arrayList = this.E;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == yt7Var || ((obj instanceof gt7) && ((gt7) obj).a == yt7Var)) {
                return i;
            }
        }
        return -1;
    }

    public abstract boolean h();

    public final boolean j(yt7 yt7Var) {
        ArrayList arrayList = this.E;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == yt7Var) {
                return true;
            }
            if ((obj instanceof gt7) && ((gt7) obj).a == yt7Var) {
                return true;
            }
        }
        return false;
    }

    public final void m(yt7 yt7Var, yt7 yt7Var2) throws u0 {
        vc5 vc5Var;
        yt7 yt7Var3;
        yt7Var.getClass();
        yt7Var2.getClass();
        if (j(yt7Var2)) {
            return;
        }
        int iG = g(yt7Var);
        if (iG == -1) {
            throw new u0("Phase " + yt7Var + " was not registered for this pipeline", (byte) 1);
        }
        int i = iG + 1;
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (i <= size) {
            while (true) {
                Object obj = arrayList.get(i);
                gt7 gt7Var = obj instanceof gt7 ? (gt7) obj : null;
                if (gt7Var != null && (vc5Var = gt7Var.b) != null) {
                    zt7 zt7Var = vc5Var instanceof zt7 ? (zt7) vc5Var : null;
                    if (zt7Var != null && (yt7Var3 = zt7Var.m) != null && yt7Var3 == yt7Var) {
                        iG = i;
                    }
                    if (i == size) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    break;
                }
            }
        }
        arrayList.add(iG + 1, new gt7(yt7Var2, new zt7(yt7Var)));
    }

    public final void n(yt7 yt7Var, yt7 yt7Var2) throws u0 {
        yt7Var.getClass();
        yt7Var2.getClass();
        if (j(yt7Var2)) {
            return;
        }
        int iG = g(yt7Var);
        if (iG != -1) {
            this.E.add(iG, new gt7(yt7Var2, new au7(yt7Var)));
        } else {
            throw new u0("Phase " + yt7Var + " was not registered for this pipeline", (byte) 1);
        }
    }

    public final void o(yt7 yt7Var, ie4 ie4Var) {
        yt7Var.getClass();
        gt7 gt7VarF = f(yt7Var);
        if (gt7VarF == null) {
            throw new u0("Phase " + yt7Var + " was not registered for this pipeline", (byte) 1);
        }
        List list = (List) this.interceptors$delegate;
        if (!this.E.isEmpty() && list != null && !this.G && t6b.y(list)) {
            if (vc5.c(this.H, yt7Var)) {
                list.add(ie4Var);
            } else if (yt7Var == e02.B0(this.E) || g(yt7Var) == this.E.size() - 1) {
                gt7 gt7VarF2 = f(yt7Var);
                gt7VarF2.getClass();
                if (gt7VarF2.d) {
                    gt7VarF2.c = e02.c1(gt7VarF2.c);
                    gt7VarF2.d = false;
                }
                gt7VarF2.c.add(ie4Var);
                list.add(ie4Var);
            }
            this.F++;
            return;
        }
        if (gt7VarF.d) {
            gt7VarF.c = e02.c1(gt7VarF.c);
            gt7VarF.d = false;
        }
        gt7VarF.c.add(ie4Var);
        this.F++;
        this.interceptors$delegate = null;
        this.G = false;
        this.H = null;
        a();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0077  */
    /* JADX WARN: Code duplicated, block: B:68:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x001e A[SYNTHETIC] */
    public final void p(st7 st7Var) throws u0 {
        Object obj;
        st7Var.getClass();
        if (e(st7Var)) {
            return;
        }
        st7Var.getClass();
        ArrayList arrayList = new ArrayList(st7Var.E);
        while (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                yt7 yt7Var = next instanceof yt7 ? (yt7) next : null;
                if (yt7Var == null) {
                    next.getClass();
                    yt7Var = ((gt7) next).a;
                }
                if (j(yt7Var)) {
                    it.remove();
                } else {
                    if (next == yt7Var) {
                        obj = bu7.m;
                    } else {
                        next.getClass();
                        obj = ((gt7) next).b;
                    }
                    if (obj instanceof bu7) {
                        yt7Var.getClass();
                        if (!j(yt7Var)) {
                            this.E.add(yt7Var);
                        }
                    } else if (obj instanceof au7) {
                        yt7 yt7Var2 = ((au7) obj).m;
                        if (j(yt7Var2)) {
                            n(yt7Var2, yt7Var);
                        } else if (obj instanceof zt7) {
                            m(((zt7) obj).m, yt7Var);
                        }
                    } else if (obj instanceof zt7) {
                        m(((zt7) obj).m, yt7Var);
                    }
                    it.remove();
                }
            }
        }
        if (this.F == 0) {
            this.interceptors$delegate = st7Var.q();
            this.G = true;
            this.H = null;
        } else {
            this.interceptors$delegate = null;
            this.G = false;
            this.H = null;
        }
        for (Object obj2 : st7Var.E) {
            yt7 yt7Var3 = obj2 instanceof yt7 ? (yt7) obj2 : null;
            if (yt7Var3 == null) {
                obj2.getClass();
                yt7Var3 = ((gt7) obj2).a;
            }
            if (obj2 instanceof gt7) {
                gt7 gt7Var = (gt7) obj2;
                if (!gt7Var.c.isEmpty()) {
                    gt7 gt7VarF = f(yt7Var3);
                    gt7VarF.getClass();
                    if (!gt7Var.c.isEmpty()) {
                        if (gt7VarF.c.isEmpty()) {
                            gt7Var.d = true;
                            gt7VarF.c = gt7Var.c;
                            gt7VarF.d = true;
                        } else {
                            if (gt7VarF.d) {
                                gt7VarF.c = e02.c1(gt7VarF.c);
                                gt7VarF.d = false;
                            }
                            gt7Var.a(gt7VarF.c);
                        }
                    }
                    this.F = gt7Var.c.size() + this.F;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a A[LOOP:1: B:25:0x0057->B:32:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x006d A[EDGE_INSN: B:38:0x006d->B:33:0x006d BREAK  A[LOOP:1: B:25:0x0057->B:32:0x006a], SYNTHETIC] */
    public final List q() {
        ArrayList arrayList;
        int size;
        int i;
        Object obj;
        gt7 gt7Var;
        int size2;
        if (((List) this.interceptors$delegate) == null) {
            int i2 = this.F;
            if (i2 == 0) {
                this.interceptors$delegate = im3.D;
                this.G = false;
                this.H = null;
            } else {
                ArrayList arrayList2 = this.E;
                if (i2 != 1 || (size2 = arrayList2.size() - 1) < 0) {
                    arrayList = new ArrayList();
                    size = arrayList2.size() - 1;
                    if (size >= 0) {
                        i = 0;
                        while (true) {
                            obj = arrayList2.get(i);
                            if (obj instanceof gt7) {
                                gt7Var = (gt7) obj;
                            } else {
                                gt7Var = null;
                            }
                            if (gt7Var != null) {
                                gt7Var.a(arrayList);
                            }
                            if (i != size) {
                                break;
                            }
                            i++;
                        }
                    }
                    this.interceptors$delegate = arrayList;
                    this.G = false;
                    this.H = null;
                } else {
                    int i3 = 0;
                    while (true) {
                        Object obj2 = arrayList2.get(i3);
                        gt7 gt7Var2 = obj2 instanceof gt7 ? (gt7) obj2 : null;
                        if (gt7Var2 != null && !gt7Var2.c.isEmpty()) {
                            List list = gt7Var2.c;
                            gt7Var2.d = true;
                            this.interceptors$delegate = list;
                            this.G = false;
                            this.H = gt7Var2.a;
                        } else {
                            if (i3 == size2) {
                                break;
                            }
                            i3++;
                        }
                    }
                    arrayList = new ArrayList();
                    size = arrayList2.size() - 1;
                    if (size >= 0) {
                        i = 0;
                        while (true) {
                            obj = arrayList2.get(i);
                            if (obj instanceof gt7) {
                                gt7Var = (gt7) obj;
                            } else {
                                gt7Var = null;
                            }
                            if (gt7Var != null) {
                                gt7Var.a(arrayList);
                            }
                            if (i != size) {
                                break;
                                break;
                            }
                            i++;
                        }
                    }
                    this.interceptors$delegate = arrayList;
                    this.G = false;
                    this.H = null;
                }
            }
        }
        this.G = true;
        List list2 = (List) this.interceptors$delegate;
        list2.getClass();
        return list2;
    }

    public void a() {
    }
}
