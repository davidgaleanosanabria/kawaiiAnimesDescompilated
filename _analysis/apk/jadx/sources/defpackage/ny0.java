package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ny0 {
    public int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ny0() {
        this.b = new ft4[32];
        this.c = new float[32];
        this.d = new byte[32];
        a37 a37Var = z59.a;
        this.e = new a37();
        this.f = new a37();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        if (r10 >= r3.E) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(long r10, defpackage.yp7 r12) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.d
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0
            java.lang.Object r1 = r9.e
            java.util.PriorityQueue r1 = (java.util.PriorityQueue) r1
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r2 == 0) goto L9e
            int r3 = r9.a
            if (r3 == 0) goto L9e
            r4 = -1
            if (r3 == r4) goto L2e
            int r3 = r1.size()
            int r5 = r9.a
            if (r3 < r5) goto L2e
            java.lang.Object r3 = r1.peek()
            vt8 r3 = (defpackage.vt8) r3
            java.lang.String r5 = defpackage.iib.a
            long r5 = r3.E
            int r3 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r3 < 0) goto L9e
        L2e:
            java.lang.Object r3 = r9.c
            java.util.ArrayDeque r3 = (java.util.ArrayDeque) r3
            boolean r5 = r3.isEmpty()
            if (r5 == 0) goto L3e
            yp7 r3 = new yp7
            r3.<init>()
            goto L44
        L3e:
            java.lang.Object r3 = r3.pop()
            yp7 r3 = (defpackage.yp7) r3
        L44:
            int r5 = r12.a()
            r3.J(r5)
            byte[] r5 = r12.a
            int r12 = r12.b
            byte[] r6 = r3.a
            int r7 = r3.a()
            r8 = 0
            java.lang.System.arraycopy(r5, r12, r6, r8, r7)
            java.lang.Object r12 = r9.f
            vt8 r12 = (defpackage.vt8) r12
            if (r12 == 0) goto L6b
            long r5 = r12.E
            int r5 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r5 != 0) goto L6b
            java.util.ArrayList r9 = r12.D
            r9.add(r3)
            return
        L6b:
            boolean r12 = r0.isEmpty()
            if (r12 == 0) goto L77
            vt8 r12 = new vt8
            r12.<init>()
            goto L7d
        L77:
            java.lang.Object r12 = r0.pop()
            vt8 r12 = (defpackage.vt8) r12
        L7d:
            java.util.ArrayList r0 = r12.D
            if (r2 == 0) goto L82
            r8 = 1
        L82:
            defpackage.i6c.p(r8)
            boolean r2 = r0.isEmpty()
            defpackage.i6c.z(r2)
            r12.E = r10
            r0.add(r3)
            r1.add(r12)
            r9.f = r12
            int r10 = r9.a
            if (r10 == r4) goto L9d
            r9.b(r10)
        L9d:
            return
        L9e:
            java.lang.Object r9 = r9.b
            wt8 r9 = (defpackage.wt8) r9
            r9.j(r10, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny0.a(long, yp7):void");
    }

    public final void b(int i) {
        ArrayList arrayList;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        while (priorityQueue.size() > i) {
            vt8 vt8Var = (vt8) priorityQueue.poll();
            String str = iib.a;
            int i2 = 0;
            while (true) {
                arrayList = vt8Var.D;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((wt8) this.b).j(vt8Var.E, (yp7) arrayList.get(i2));
                ((ArrayDeque) this.c).push((yp7) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            vt8 vt8Var2 = (vt8) this.f;
            if (vt8Var2 != null && vt8Var2.E == vt8Var.E) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(vt8Var);
        }
    }

    public final void c(Runnable runnable) {
        eca ecaVar = (eca) this.b;
        if (ecaVar.a.getLooper().getThread().isAlive()) {
            ecaVar.d(runnable);
        }
    }

    public final void d(int i) {
        i6c.z(i >= 0);
        this.a = i;
        b(i);
    }

    public final void e(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (obj2.equals(obj)) {
            return;
        }
        ev3 ev3Var = ((uu3) this.d).D;
        ((Integer) obj2).getClass();
        final int iIntValue = ((Integer) obj).intValue();
        ev3Var.L();
        eca ecaVar = ev3Var.l.J;
        ecaVar.getClass();
        dca dcaVarC = eca.c();
        dcaVarC.a = ecaVar.a.obtainMessage(40, iIntValue, 0);
        dcaVarC.b();
        ev3Var.m.f(21, new qb6() { // from class: ru3
            @Override // defpackage.qb6
            public final void invoke(Object obj3) {
                ((ay7) obj3).c(iIntValue);
            }
        });
    }

    public ny0(wt8 wt8Var) {
        this.b = wt8Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }
}
