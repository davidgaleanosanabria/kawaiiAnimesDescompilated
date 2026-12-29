package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class h0c {
    public final qy3[] a;
    public final boolean b;
    public final char c;
    public final /* synthetic */ sda d;

    /* JADX WARN: Multi-variable type inference failed */
    public h0c(sda sdaVar, qy3[] qy3VarArr, boolean z, int i) {
        this.d = sdaVar;
        this.a = qy3VarArr;
        boolean z2 = false;
        if (qy3VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static sda a() {
        sda sdaVar = new sda();
        sdaVar.b = false;
        sdaVar.c = false;
        sdaVar.e = (char) 0;
        return sdaVar;
    }
}
