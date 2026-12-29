package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nz6 {
    public final qta a;
    public final xta b;
    public final wta c;
    public final mxa d;
    public final boolean e;
    public final boolean f;
    public int g;
    public wb4 h;

    public nz6(qta qtaVar, xta xtaVar, wta wtaVar) {
        this.a = qtaVar;
        this.b = xtaVar;
        this.c = wtaVar;
        int i = qtaVar.b;
        wb4 wb4Var = qtaVar.g;
        this.e = i == 2;
        this.f = Objects.equals(wb4Var.p, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(wb4Var.p) ? new mxa() : null;
    }
}
