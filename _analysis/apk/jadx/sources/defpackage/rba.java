package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class rba implements yz5, Serializable {
    public sd4 D;
    public volatile Object E;
    public final Object F;

    public rba(sd4 sd4Var) {
        sd4Var.getClass();
        this.D = sd4Var;
        this.E = heb.H;
        this.F = this;
    }

    @Override // defpackage.yz5
    public final boolean a() {
        return this.E != heb.H;
    }

    @Override // defpackage.yz5
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.E;
        heb hebVar = heb.H;
        if (obj != hebVar) {
            return obj;
        }
        synchronized (this.F) {
            objInvoke = this.E;
            if (objInvoke == hebVar) {
                sd4 sd4Var = this.D;
                sd4Var.getClass();
                objInvoke = sd4Var.invoke();
                this.E = objInvoke;
                this.D = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
