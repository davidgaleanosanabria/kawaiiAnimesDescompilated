package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ju8 extends ku8 {
    public final /* synthetic */ is6 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ byte[] d;

    public ju8(int i, is6 is6Var, byte[] bArr) {
        this.b = is6Var;
        this.c = i;
        this.d = bArr;
    }

    @Override // defpackage.ku8
    public final long a() {
        return this.c;
    }

    @Override // defpackage.ku8
    public final is6 b() {
        return this.b;
    }

    @Override // defpackage.ku8
    public final void e(jm8 jm8Var) {
        jm8Var.B(this.c, this.d);
    }
}
