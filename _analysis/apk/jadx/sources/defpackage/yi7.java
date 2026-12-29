package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yi7 extends yw6 implements nn6 {
    public vd4 R;
    public long S;

    @Override // defpackage.nn6
    public final void a(long j) {
        if (ma5.b(this.S, j)) {
            return;
        }
        this.R.invoke(new ma5(j));
        this.S = j;
    }

    @Override // defpackage.yw6
    public final boolean c1() {
        return true;
    }
}
