package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pnb {
    public final fnb a;
    public final Object b;
    public final Bundle c;
    public final yn2 d;
    public final bnb e;
    public final rba f;

    public pnb(jnb jnbVar, Object obj, Bundle bundle, yn2 yn2Var, bnb bnbVar) {
        bundle.getClass();
        yn2Var.getClass();
        bnbVar.getClass();
        this.a = jnbVar != null ? jnbVar.d() : null;
        this.b = obj;
        this.c = bundle;
        this.d = yn2Var;
        this.e = bnbVar;
        this.f = new rba(new wa9(this, (byte) 25));
    }

    public final onb a() {
        return (onb) this.f.getValue();
    }
}
