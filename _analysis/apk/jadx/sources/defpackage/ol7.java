package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ol7 {
    public final Context a;
    public final ir9 b;
    public final v59 c;
    public final s48 d;
    public final q04 e;
    public final eg1 f;
    public final eg1 g;
    public final eg1 h;
    public final sx3 i;

    public ol7(Context context, ir9 ir9Var, v59 v59Var, s48 s48Var, q04 q04Var, eg1 eg1Var, eg1 eg1Var2, eg1 eg1Var3, sx3 sx3Var) {
        this.a = context;
        this.b = ir9Var;
        this.c = v59Var;
        this.d = s48Var;
        this.e = q04Var;
        this.f = eg1Var;
        this.g = eg1Var2;
        this.h = eg1Var3;
        this.i = sx3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ol7)) {
            return false;
        }
        ol7 ol7Var = (ol7) obj;
        return vc5.c(this.a, ol7Var.a) && vc5.c(this.b, ol7Var.b) && this.c == ol7Var.c && this.d == ol7Var.d && vc5.c(this.e, ol7Var.e) && this.f == ol7Var.f && this.g == ol7Var.g && this.h == ol7Var.h && this.i.equals(ol7Var.i);
    }

    public final int hashCode() {
        return this.i.a.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 961)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Options(context=" + this.a + ", size=" + this.b + ", scale=" + this.c + ", precision=" + this.d + ", diskCacheKey=null, fileSystem=" + this.e + ", memoryCachePolicy=" + this.f + ", diskCachePolicy=" + this.g + ", networkCachePolicy=" + this.h + ", extras=" + this.i + ")";
    }
}
