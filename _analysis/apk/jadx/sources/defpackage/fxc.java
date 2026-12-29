package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fxc extends vzc {
    private static final fxc zzh;
    private int zzb;
    private long zzd;
    private boolean zze;
    private long zzf;
    private boolean zzg;

    static {
        fxc fxcVar = new fxc();
        zzh = fxcVar;
        vzc.f(fxc.class, fxcVar);
    }

    @Override // defpackage.vzc
    public final Object h(int i, vzc vzcVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new j2c(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new fxc();
        }
        if (i2 == 4) {
            return new exc(zzh);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
