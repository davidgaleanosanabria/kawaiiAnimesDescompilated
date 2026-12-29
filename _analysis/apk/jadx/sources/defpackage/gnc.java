package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gnc extends f6c {
    private static final gnc zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        gnc gncVar = new gnc();
        zzg = gncVar;
        f6c.o(gnc.class, gncVar);
    }

    public static enc u() {
        return (enc) zzg.j();
    }

    public static gnc v() {
        return zzg;
    }

    public final /* synthetic */ void A(int i) {
        this.zzf = i - 1;
        this.zzb |= 4;
    }

    @Override // defpackage.f6c
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new h7c(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", c5c.o, "zze", c5c.m, "zzf", c5c.n});
        }
        if (i2 == 3) {
            return new gnc();
        }
        if (i2 == 4) {
            return new enc(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return f6c.m(gnc.class);
    }

    public final int t() {
        int iB = oib.b(this.zze);
        if (iB == 0) {
            return 1;
        }
        return iB;
    }

    public final void w(int i) {
        this.zze = oib.c(i);
        this.zzb |= 2;
    }

    public final int x() {
        int i;
        int i2 = this.zzd;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                if (i2 != 2) {
                    i = 4;
                    if (i2 != 3) {
                        i = i2 != 4 ? 0 : 5;
                    }
                } else {
                    i = 3;
                }
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0017 A[PHI: r2
  0x0017: PHI (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:7:0x0009, B:11:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    public final int y() {
        int i;
        int i2 = this.zzf;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    i = 4;
                    if (i2 != 3) {
                        i3 = 5;
                        if (i2 != 4) {
                            i = i2 != 5 ? 0 : 6;
                        } else {
                            i = i3;
                        }
                    }
                } else {
                    i = i3;
                }
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    public final /* synthetic */ void z(int i) {
        this.zzd = i - 1;
        this.zzb |= 1;
    }
}
