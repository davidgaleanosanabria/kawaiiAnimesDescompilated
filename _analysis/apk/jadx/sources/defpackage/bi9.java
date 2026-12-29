package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@of9
public final class bi9 {
    public static final ai9 Companion = new ai9();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ bi9(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            qh8.L(zh9.a.getDescriptor(), i, 15);
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bi9)) {
            return false;
        }
        bi9 bi9Var = (bi9) obj;
        return vc5.c(this.a, bi9Var.a) && vc5.c(this.b, bi9Var.b) && this.c == bi9Var.c && this.d == bi9Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + rz1.d(this.c, ll7.e(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public bi9(int i, String str, String str2, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
