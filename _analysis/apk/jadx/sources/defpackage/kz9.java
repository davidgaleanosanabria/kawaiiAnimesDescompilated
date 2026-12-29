package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kz9 implements r14 {
    public final float a;
    public final float b;
    public final Object c;

    public kz9(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }

    @Override // defpackage.f60
    public final pkb a(q5b q5bVar) {
        Object obj = this.c;
        return new p69(this.a, this.b, obj == null ? null : (l60) ((r5b) q5bVar).a.invoke(obj));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kz9) {
            kz9 kz9Var = (kz9) obj;
            if (kz9Var.a == this.a && kz9Var.b == this.b && vc5.c(kz9Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.c;
        return Float.hashCode(this.b) + rz1.c(this.a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ kz9(Object obj) {
        this(1.0f, 1500.0f, obj);
    }
}
