package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class on0 {
    public boolean a;
    public boolean b;
    public boolean c;

    public /* synthetic */ on0(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public final pn0 a() {
        if (this.a || !(this.b || this.c)) {
            return new pn0(this);
        }
        fi3.n("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }
}
