package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tr6 implements eh2 {
    public final /* synthetic */ ci3 D;
    public final /* synthetic */ wc6 E;
    public final /* synthetic */ dp6 F;
    public final /* synthetic */ IOException G;
    public final /* synthetic */ boolean H;

    public /* synthetic */ tr6(ci3 ci3Var, wc6 wc6Var, dp6 dp6Var, IOException iOException, boolean z) {
        this.D = ci3Var;
        this.E = wc6Var;
        this.F = dp6Var;
        this.G = iOException;
        this.H = z;
    }

    @Override // defpackage.eh2
    public final void accept(Object obj) {
        vr6 vr6Var = (vr6) obj;
        ci3 ci3Var = this.D;
        vr6Var.o(ci3Var.a, ci3Var.b, this.E, this.F, this.G, this.H);
    }
}
