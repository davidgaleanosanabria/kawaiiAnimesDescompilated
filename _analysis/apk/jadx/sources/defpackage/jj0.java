package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class jj0 extends q1 {
    public int F = -1;
    public final /* synthetic */ kj0 G;

    public jj0(kj0 kj0Var) {
        this.G = kj0Var;
    }

    @Override // defpackage.q1
    public final void a() {
        int i;
        Object[] objArr;
        do {
            i = this.F + 1;
            this.F = i;
            objArr = this.G.D;
            if (i >= objArr.length) {
                break;
            }
        } while (objArr[i] == null);
        if (i >= objArr.length) {
            this.D = (byte) 2;
            return;
        }
        Object obj = objArr[i];
        obj.getClass();
        this.E = obj;
        this.D = (byte) 1;
    }
}
