package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class e32 implements sj3 {
    public int D;

    public e32(e32 e32Var) {
        this.D = e32Var.D;
    }

    public final Object a(kn5 kn5Var, Object obj) {
        kn5Var.getClass();
        return ((x5b) obj).D.get(this.D);
    }

    @Override // defpackage.sj3
    public final int b(Context context, String str, boolean z) {
        return 0;
    }

    @Override // defpackage.sj3
    public final int c(Context context, String str) {
        return this.D;
    }

    public final boolean d(int i) {
        return (this.D & i) == i;
    }

    public final boolean e() {
        return !(!d(32) || d(64) || d(128)) || d(64);
    }

    public final boolean f() {
        return e() || d(128);
    }

    public e32() {
        this.D = 0;
    }

    public /* synthetic */ e32(int i) {
        this.D = i;
    }
}
