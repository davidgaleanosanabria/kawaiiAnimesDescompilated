package defpackage;

import android.util.SparseBooleanArray;
import java.io.IOException;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class xyc implements ci1, lk8 {
    public static final xyc F = new xyc(null, true, null);
    public boolean D;
    public Object E;

    public xyc() {
        this.E = new SparseBooleanArray();
    }

    public static xyc d(String str) {
        return new xyc(str, false, null);
    }

    public static xyc e(String str, Exception exc) {
        return new xyc(str, false, exc);
    }

    @Override // defpackage.ci1
    public final void N0(om8 om8Var, IOException iOException) {
        ((rj1) this.E).resumeWith(new tw8(iOException));
    }

    public final void a(int i) {
        i6c.z(!this.D);
        ((SparseBooleanArray) this.E).append(i, true);
    }

    public final n34 b() {
        i6c.z(!this.D);
        this.D = true;
        return new n34((SparseBooleanArray) this.E);
    }

    @Override // defpackage.ci1
    public final void d0(om8 om8Var, cw8 cw8Var) {
        Long lF0;
        rj1 rj1Var = (rj1) this.E;
        int i = cw8Var.G;
        gw8 gw8Var = cw8Var.J;
        if (gw8Var == null) {
            rj1Var.resumeWith(new tw8(new vab("Empty response", Integer.valueOf(i), null, null, null, "refactored-okhttp", 58)));
            return;
        }
        if (!cw8Var.S) {
            gw8Var.close();
            rj1Var.resumeWith(new tw8(new vab(dl4.g(i, "Network request failed with code "), Integer.valueOf(i), null, null, null, "refactored-okhttp", 58)));
            return;
        }
        try {
            Object objW = this.D ? gw8Var.S().W() : gw8Var.b();
            int i2 = cw8Var.G;
            TreeMap treeMapF = cw8Var.I.f();
            String str = ((uz4) cw8Var.D.E).h;
            String str2 = cw8Var.E.D;
            String strB = cw8.b(cw8Var, "Content-Length");
            rj1Var.resumeWith(new ty4(objW, i2, treeMapF, str, str2, "refactored-okhttp", (strB == null || (lF0 = y5a.F0(strB)) == null) ? -1L : lF0.longValue()));
        } catch (Exception e) {
            gw8Var.close();
            rj1Var.resumeWith(new tw8(e));
        }
    }

    @Override // defpackage.lk8
    public final void p(kk8 kk8Var, int i) {
        StringBuilder sb = (StringBuilder) this.E;
        if (this.D) {
            this.D = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public xyc(String str, boolean z, Exception exc) {
        this.D = z;
        this.E = exc;
    }

    public /* synthetic */ xyc(Object obj, boolean z) {
        this.E = obj;
        this.D = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xyc(exa exaVar, int i) {
        this.E = exaVar;
        this.D = i;
    }

    public void c() {
    }
}
