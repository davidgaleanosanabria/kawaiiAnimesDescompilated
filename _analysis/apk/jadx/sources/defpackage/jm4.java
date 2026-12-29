package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jm4 {
    public final wta a;
    public final boolean b;
    public final boolean c;
    public final nk3 f;
    public byte[] g;
    public int h;
    public int i;
    public long j;
    public long l;
    public long p;
    public long q;
    public boolean r;
    public boolean s;
    public final SparseArray d = new SparseArray();
    public final SparseArray e = new SparseArray();
    public im4 m = new im4();
    public im4 n = new im4();
    public boolean k = false;
    public boolean o = false;

    public jm4(wta wtaVar, boolean z, boolean z2) {
        this.a = wtaVar;
        this.b = z;
        this.c = z2;
        byte[] bArr = new byte[128];
        this.g = bArr;
        this.f = new nk3(bArr, 0, 0);
        im4 im4Var = this.n;
        im4Var.b = false;
        im4Var.a = false;
    }
}
