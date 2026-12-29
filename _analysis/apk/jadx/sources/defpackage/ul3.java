package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ul3 {
    public final mv6 b;
    public long d;
    public b8b e;
    public int f;
    public int g;
    public byte a = 1;
    public int c = -1;

    public ul3(mv6 mv6Var) {
        this.b = mv6Var;
    }

    public final boolean a() {
        return ((this.d >>> 16) & 65535) != 0;
    }

    public final void b() {
        this.a = (byte) 1;
        this.c = -1;
        this.d = 0L;
        this.g = 0;
    }

    public final boolean c() {
        if (a()) {
            return ((this.d >>> 48) & 1) != 0 || this.f == 65039;
        }
        return false;
    }
}
