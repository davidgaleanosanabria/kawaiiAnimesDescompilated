package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class b73 extends j7b {
    public final j7b b;
    public final j7b c;

    public b73(j7b j7bVar, j7b j7bVar2) {
        this.b = j7bVar;
        this.c = j7bVar2;
    }

    @Override // defpackage.j7b
    public final boolean a() {
        return this.b.a() || this.c.a();
    }

    @Override // defpackage.j7b
    public final boolean b() {
        return this.b.b() || this.c.b();
    }

    @Override // defpackage.j7b
    public final ia0 c(ia0 ia0Var) {
        ia0Var.getClass();
        return this.c.c(this.b.c(ia0Var));
    }

    @Override // defpackage.j7b
    public final e7b d(bw5 bw5Var) {
        e7b e7bVarD = this.b.d(bw5Var);
        return e7bVarD == null ? this.c.d(bw5Var) : e7bVarD;
    }

    @Override // defpackage.j7b
    public final bw5 f(bw5 bw5Var, vjb vjbVar) {
        bw5Var.getClass();
        vjbVar.getClass();
        return this.c.f(this.b.f(bw5Var, vjbVar), vjbVar);
    }
}
