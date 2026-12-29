package defpackage;

import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uk9 extends j81 {
    public vu7 a;
    public long b = 9205357640488583168L;

    @Override // defpackage.j81
    public final void a(float f, long j, cw cwVar) {
        vu7 vu7Var = this.a;
        if (vu7Var == null || !jr9.b(this.b, j)) {
            if (jr9.d(j)) {
                this.a = null;
                this.b = 9205357640488583168L;
                vu7Var = null;
            } else {
                vu7Var = this.a;
                if (vu7Var == null) {
                    vu7Var = new vu7((byte) 8, false);
                    this.a = vu7Var;
                }
                vu7Var.E = b(j);
                this.a = vu7Var;
                this.b = j;
            }
        }
        if (!f9b.a(cwVar.a(), -72057594037927936L)) {
            cwVar.f(-72057594037927936L);
        }
        if (!vc5.c(cwVar.c, vu7Var != null ? (Shader) vu7Var.E : null)) {
            cwVar.j(vu7Var != null ? (Shader) vu7Var.E : null);
        }
        if (cwVar.a.getAlpha() / 255.0f == f) {
            return;
        }
        cwVar.d(f);
    }

    public abstract Shader b(long j);
}
