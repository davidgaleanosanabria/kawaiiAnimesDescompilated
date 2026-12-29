package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yj6 implements lx8 {
    public boolean E;
    public boolean F;
    public boolean D = true;
    public final z27 G = new z27();

    /* JADX WARN: Code duplicated, block: B:18:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0051 A[LOOP:0: B:5:0x000d->B:19:0x0051, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0054 A[EDGE_INSN: B:23:0x0054->B:20:0x0054 BREAK  A[LOOP:0: B:5:0x000d->B:19:0x0051], SYNTHETIC] */
    public final void a() {
        z27 z27Var = this.G;
        Object[] objArr = z27Var.c;
        long[] jArr = z27Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            if (obj instanceof o27) {
                                o27 o27Var = (o27) obj;
                                Object[] objArr2 = o27Var.a;
                                int i4 = o27Var.b;
                                for (int i5 = 0; i5 < i4; i5++) {
                                    Object obj2 = objArr2[i5];
                                }
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        z27Var.a();
    }

    @Override // defpackage.lx8
    public final void b() {
        if (this.E) {
            return;
        }
        if (!this.F) {
            x48.a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
        }
        if (!this.G.i()) {
            x48.a("Attempted to start retaining exited values with pending exited values");
        }
        this.F = false;
    }

    @Override // defpackage.lx8
    public final void d() {
        if (this.E) {
            return;
        }
        if (this.F) {
            x48.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
        }
        a();
        this.F = true;
    }
}
