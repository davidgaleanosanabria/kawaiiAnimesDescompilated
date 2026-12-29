package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class h2a implements pq2 {
    public final pq2 D;
    public long E;
    public Uri F;
    public Map G;

    public h2a(pq2 pq2Var) {
        pq2Var.getClass();
        this.D = pq2Var;
        this.F = Uri.EMPTY;
        this.G = Collections.EMPTY_MAP;
    }

    @Override // defpackage.pq2
    public final Uri E() {
        return this.D.E();
    }

    @Override // defpackage.pq2
    public final Map c() {
        return this.D.c();
    }

    @Override // defpackage.pq2
    public final void close() {
        this.D.close();
    }

    @Override // defpackage.pq2
    public final long h(tq2 tq2Var) {
        pq2 pq2Var = this.D;
        this.F = tq2Var.a;
        this.G = Collections.EMPTY_MAP;
        try {
            return pq2Var.h(tq2Var);
        } finally {
            Uri uriE = pq2Var.E();
            if (uriE != null) {
                this.F = uriE;
            }
            this.G = pq2Var.c();
        }
    }

    @Override // defpackage.pq2
    public final void i(dva dvaVar) {
        dvaVar.getClass();
        this.D.i(dvaVar);
    }

    @Override // defpackage.lq2
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.D.read(bArr, i, i2);
        if (i3 != -1) {
            this.E += (long) i3;
        }
        return i3;
    }
}
