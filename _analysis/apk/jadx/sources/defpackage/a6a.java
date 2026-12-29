package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class a6a extends fq1 {
    public int D;
    public final /* synthetic */ CharSequence E;

    public a6a(CharSequence charSequence) {
        this.E = charSequence;
    }

    @Override // defpackage.fq1
    public final char a() {
        int i = this.D;
        this.D = i + 1;
        return this.E.charAt(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.D < this.E.length();
    }
}
