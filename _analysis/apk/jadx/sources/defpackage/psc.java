package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class psc extends vzc {
    private static final psc zzf;
    private int zzb;
    private String zzd = "";
    private long zze;

    static {
        psc pscVar = new psc();
        zzf = pscVar;
        vzc.f(psc.class, pscVar);
    }

    @Override // defpackage.vzc
    public final Object h(int i, vzc vzcVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new j2c(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new psc();
        }
        if (i2 == 4) {
            return new h3c(zzf);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
