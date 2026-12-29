package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class cn3 implements dn3 {
    public final pg2 a;
    public String b;
    public byte c;

    public cn3() {
        pg2 pg2Var = pg2.b;
        pg2Var.getClass();
        this.a = pg2Var;
        this.b = "0.0.0.0";
        this.c = (byte) 80;
    }

    @Override // defpackage.dn3
    public final int a() {
        return this.c;
    }

    @Override // defpackage.dn3
    public final String c() {
        return this.b;
    }

    @Override // defpackage.dn3
    public final pg2 getType() {
        return this.a;
    }

    public final String toString() {
        return this.a.a + ' ' + this.b + s1.COLON + ((int) this.c);
    }
}
