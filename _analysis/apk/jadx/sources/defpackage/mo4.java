package defpackage;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mo4 implements ox3, px3, qi7 {
    public final /* synthetic */ byte D;
    public long E;
    public final Object F;

    public /* synthetic */ mo4(rjc rjcVar, long j) {
        this.D = (byte) 6;
        this.F = rjcVar;
        c6c.i("health_monitor");
        c6c.f(j > 0);
        this.E = j;
    }

    @Override // defpackage.ox3
    public final boolean C(int i, boolean z) {
        return ((ox3) this.F).C(i, true);
    }

    @Override // defpackage.ox3
    public final void G(byte[] bArr, int i, int i2) {
        ((ox3) this.F).G(bArr, i, i2);
    }

    public final go4 a() {
        eo4 eo4Var = new eo4((byte) 0);
        while (true) {
            String strM = ((km8) this.F).m(this.E);
            this.E -= (long) strM.length();
            if (strM.length() == 0) {
                return npc.j(eo4Var);
            }
            int iQ0 = r5a.Q0(strM, s1.COLON, 1, 4);
            if (iQ0 != -1) {
                npc.i(eo4Var, strM.substring(0, iQ0), strM.substring(iQ0 + 1));
            } else if (strM.charAt(0) == ':') {
                npc.i(eo4Var, "", strM.substring(1));
            } else {
                npc.i(eo4Var, "", strM);
            }
        }
    }

    public final void b() {
        rjc rjcVar = (rjc) this.F;
        rjcVar.U0();
        ((pkc) rjcVar.D).N.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = rjcVar.k1().edit();
        editorEdit.remove("health_monitor:count");
        editorEdit.remove("health_monitor:value");
        editorEdit.putLong("health_monitor:start", jCurrentTimeMillis);
        editorEdit.apply();
    }

    @Override // defpackage.ox3
    public final boolean e(byte[] bArr, int i, int i2, boolean z) {
        return ((ox3) this.F).e(bArr, 0, i2, z);
    }

    @Override // defpackage.ox3
    public final long getLength() {
        return ((ox3) this.F).getLength() - this.E;
    }

    @Override // defpackage.ox3
    public final long getPosition() {
        return ((ox3) this.F).getPosition() - this.E;
    }

    @Override // defpackage.ox3
    public final boolean j(int i, boolean z) {
        return ((ox3) this.F).j(i, true);
    }

    @Override // defpackage.ox3
    public final boolean k(byte[] bArr, int i, int i2, boolean z) {
        return ((ox3) this.F).k(bArr, i, i2, z);
    }

    @Override // defpackage.ox3
    public final long l() {
        return ((ox3) this.F).l() - this.E;
    }

    @Override // defpackage.px3
    public final void m() {
        ((px3) this.F).m();
    }

    @Override // defpackage.px3
    public final wta n(int i, int i2) {
        return ((px3) this.F).n(i, i2);
    }

    @Override // defpackage.ox3
    public final void p(int i) {
        ((ox3) this.F).p(i);
    }

    @Override // defpackage.lq2
    public final int read(byte[] bArr, int i, int i2) {
        return ((ox3) this.F).read(bArr, i, i2);
    }

    @Override // defpackage.ox3
    public final void readFully(byte[] bArr, int i, int i2) {
        ((ox3) this.F).readFully(bArr, i, i2);
    }

    @Override // defpackage.qi7
    public final void s(Exception exc) {
        byte b = this.D;
        Object obj = this.F;
        switch (b) {
            case 4:
                int i = exc instanceof ib0 ? ((ib0) exc).D.D : 13;
                long j = this.E;
                Iterator it = ((ct8) ((pq7) obj).G).c.d.iterator();
                while (it.hasNext()) {
                    ((cbc) it.next()).d(j, i, null);
                }
                break;
            default:
                ((AtomicLong) ((b68) obj).F).set(this.E);
                break;
        }
    }

    @Override // defpackage.ox3
    public final int u(int i) {
        return ((ox3) this.F).u(i);
    }

    @Override // defpackage.ox3
    public final int v(byte[] bArr, int i, int i2) {
        return ((ox3) this.F).v(bArr, i, i2);
    }

    @Override // defpackage.px3
    public final void w(ta9 ta9Var) {
        ((px3) this.F).w(new o0a(this, ta9Var, ta9Var));
    }

    @Override // defpackage.ox3
    public final void x() {
        ((ox3) this.F).x();
    }

    @Override // defpackage.ox3
    public final void y(int i) {
        ((ox3) this.F).y(i);
    }

    public /* synthetic */ mo4(Object obj, long j, byte b) {
        this.D = b;
        this.F = obj;
        this.E = j;
    }

    public /* synthetic */ mo4(long j, Object obj, byte b) {
        this.D = b;
        this.E = j;
        this.F = obj;
    }

    public mo4(km8 km8Var) {
        this.D = (byte) 0;
        this.F = km8Var;
        this.E = 262144L;
    }

    public mo4(ox3 ox3Var, long j) {
        this.D = (byte) 2;
        this.F = ox3Var;
        i6c.p(ox3Var.getPosition() >= j);
        this.E = j;
    }
}
