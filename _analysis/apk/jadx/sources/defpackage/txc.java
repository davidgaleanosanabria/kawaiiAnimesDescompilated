package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class txc extends vzc {
    private static final txc zzf;
    private int zzb;
    private long zzd;
    private boolean zze;

    static {
        txc txcVar = new txc();
        zzf = txcVar;
        vzc.f(txc.class, txcVar);
    }

    @Override // defpackage.vzc
    public final Object h(int i, vzc vzcVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new j2c(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဇ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new txc();
        }
        if (i2 == 4) {
            return new exc(zzf);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
