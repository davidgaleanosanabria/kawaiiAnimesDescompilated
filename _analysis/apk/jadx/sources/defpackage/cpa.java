package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class cpa extends apa {
    public boolean k;

    public final String toString() {
        String str;
        String str2;
        if (this.k) {
            str = "<!";
            str2 = ">";
        } else {
            str = "<?";
            str2 = "?>";
        }
        rm0 rm0Var = this.g;
        if (rm0Var != null) {
            rm0Var.getClass();
            if (rm0Var.D > 0) {
                return str + w0() + " " + this.g + str2;
            }
        }
        return dl4.n(str, w0(), str2);
    }

    @Override // defpackage.apa
    /* JADX INFO: renamed from: u0 */
    public final /* bridge */ /* synthetic */ apa C() {
        C();
        return this;
    }

    @Override // defpackage.apa, defpackage.qz1
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public final void C() {
        super.C();
        this.k = true;
    }
}
