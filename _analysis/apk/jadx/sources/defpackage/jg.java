package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jg {
    public final long a;
    public final qna b;
    public final int c;
    public final pr6 d;
    public final long e;
    public final qna f;
    public final int g;
    public final pr6 h;
    public final long i;
    public final long j;

    public jg(long j, qna qnaVar, int i, pr6 pr6Var, long j2, qna qnaVar2, int i2, pr6 pr6Var2, long j3, long j4) {
        this.a = j;
        this.b = qnaVar;
        this.c = i;
        this.d = pr6Var;
        this.e = j2;
        this.f = qnaVar2;
        this.g = i2;
        this.h = pr6Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jg.class != obj.getClass()) {
            return false;
        }
        jg jgVar = (jg) obj;
        return this.a == jgVar.a && this.c == jgVar.c && this.e == jgVar.e && this.g == jgVar.g && this.i == jgVar.i && this.j == jgVar.j && this.b.equals(jgVar.b) && Objects.equals(this.d, jgVar.d) && Objects.equals(this.f, jgVar.f) && Objects.equals(this.h, jgVar.h);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
    }
}
