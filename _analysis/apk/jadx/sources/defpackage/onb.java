package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class onb extends ymb {
    public final z27 b;

    public onb() {
        long[] jArr = x59.a;
        this.b = new z27();
    }

    @Override // defpackage.ymb
    public final void d() {
        z27 z27Var;
        z27 z27Var2 = this.b;
        if (z27Var2.i()) {
            z27Var = x59.b;
            z27Var.getClass();
        } else {
            z27 z27Var3 = new z27(z27Var2.e);
            z27Var3.j(z27Var2);
            z27Var = z27Var3;
        }
        Object[] objArr = z27Var.c;
        long[] jArr = z27Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        nnb nnbVar = (nnb) objArr[(i << 3) + i3];
                        nnbVar.d = true;
                        if (nnbVar.c <= 0) {
                            e(nnbVar.a);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void e(Object obj) {
        nnb nnbVar = (nnb) this.b.k(obj);
        if (nnbVar != null) {
            nnbVar.b.G();
        }
    }
}
