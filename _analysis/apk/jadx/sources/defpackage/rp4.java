package defpackage;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rp4 implements fx4 {
    public final fx4 D;
    public Uri E;

    public rp4(fx4 fx4Var) {
        this.D = fx4Var;
    }

    @Override // defpackage.pq2
    public final Uri E() {
        Uri uri = this.E;
        return uri == null ? this.D.E() : uri;
    }

    @Override // defpackage.fx4, defpackage.pq2
    public final Map c() {
        Map mapC = this.D.c();
        mapC.getClass();
        return mapC;
    }

    @Override // defpackage.pq2
    public final void close() {
        this.E = null;
        this.D.close();
    }

    @Override // defpackage.pq2
    public final long h(tq2 tq2Var) {
        tq2Var.getClass();
        this.E = tq2Var.a;
        return this.D.h(tq2Var);
    }

    @Override // defpackage.pq2
    public final void i(dva dvaVar) {
        dvaVar.getClass();
        this.D.i(dvaVar);
    }

    @Override // defpackage.lq2
    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        return this.D.read(bArr, i, i2);
    }
}
