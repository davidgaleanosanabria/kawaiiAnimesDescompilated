package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class xda {
    public final yda a;
    public final String b;
    public boolean c;
    public qda d;
    public final ArrayList e = new ArrayList();
    public boolean f;

    public xda(yda ydaVar, String str) {
        this.a = ydaVar;
        this.b = str;
    }

    public static void c(xda xdaVar, String str, long j, sd4 sd4Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        boolean z = (i & 4) != 0;
        xdaVar.getClass();
        str.getClass();
        sd4Var.getClass();
        xdaVar.d(new qm8(str, z, sd4Var), j);
    }

    public final void a() {
        yda ydaVar = this.a;
        TimeZone timeZone = myb.a;
        synchronized (ydaVar) {
            if (b()) {
                this.a.c(this);
            }
        }
    }

    public final boolean b() {
        qda qdaVar = this.d;
        if (qdaVar != null && qdaVar.b) {
            this.f = true;
        }
        ArrayList arrayList = this.e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((qda) arrayList.get(size)).b) {
                Logger logger = this.a.b;
                qda qdaVar2 = (qda) arrayList.get(size);
                if (logger.isLoggable(Level.FINE)) {
                    m8b.w(logger, qdaVar2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void d(qda qdaVar, long j) {
        qdaVar.getClass();
        synchronized (this.a) {
            if (this.c) {
                boolean z = qdaVar.b;
                Logger logger = this.a.b;
                if (!z) {
                    if (logger.isLoggable(Level.FINE)) {
                        m8b.w(logger, qdaVar, this, "schedule failed (queue is shutdown)");
                    }
                    throw new RejectedExecutionException();
                }
                if (logger.isLoggable(Level.FINE)) {
                    m8b.w(logger, qdaVar, this, "schedule canceled (queue is shutdown)");
                }
            } else if (e(qdaVar, j, false)) {
                this.a.c(this);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073 A[LOOP:0: B:23:0x0060->B:27:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX WARN: Code duplicated, block: B:33:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0077 A[EDGE_INSN: B:39:0x0077->B:29:0x0077 BREAK  A[LOOP:0: B:23:0x0060->B:27:0x0073], SYNTHETIC] */
    public final boolean e(qda qdaVar, long j, boolean z) {
        Iterator it;
        int size;
        long j2;
        String strConcat;
        Logger logger = this.a.b;
        qdaVar.getClass();
        xda xdaVar = qdaVar.c;
        if (xdaVar != this) {
            if (xdaVar != null) {
                fi3.n("task is in multiple queues");
                return false;
            }
            qdaVar.c = this;
        }
        long jNanoTime = System.nanoTime();
        long j3 = jNanoTime + j;
        ArrayList arrayList = this.e;
        int iIndexOf = arrayList.indexOf(qdaVar);
        if (iIndexOf == -1) {
            qdaVar.d = j3;
            if (logger.isLoggable(Level.FINE)) {
                j2 = j3 - jNanoTime;
                if (z) {
                    strConcat = "run again after ".concat(m8b.j(j2));
                } else {
                    strConcat = "scheduled after ".concat(m8b.j(j2));
                }
                m8b.w(logger, qdaVar, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((qda) it.next()).d - jNanoTime <= j) {
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, qdaVar);
            if (size == 0) {
                return true;
            }
        } else if (qdaVar.d > j3) {
            arrayList.remove(iIndexOf);
            qdaVar.d = j3;
            if (logger.isLoggable(Level.FINE)) {
                j2 = j3 - jNanoTime;
                if (z) {
                    strConcat = "run again after ".concat(m8b.j(j2));
                } else {
                    strConcat = "scheduled after ".concat(m8b.j(j2));
                }
                m8b.w(logger, qdaVar, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((qda) it.next()).d - jNanoTime <= j) {
                    break;
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, qdaVar);
            if (size == 0) {
                return true;
            }
        } else if (logger.isLoggable(Level.FINE)) {
            m8b.w(logger, qdaVar, this, "already scheduled");
            return false;
        }
        return false;
    }

    public final void f() {
        yda ydaVar = this.a;
        TimeZone timeZone = myb.a;
        synchronized (ydaVar) {
            this.c = true;
            if (b()) {
                this.a.c(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
