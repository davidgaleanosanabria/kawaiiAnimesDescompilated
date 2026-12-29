package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jwc extends vzc {
    private static final jwc zzf;
    private int zzb;
    private int zzd;
    private String zze = "";

    static {
        jwc jwcVar = new jwc();
        zzf = jwcVar;
        vzc.f(jwc.class, jwcVar);
    }

    @Override // defpackage.vzc
    public final Object h(int i, vzc vzcVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new j2c(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new jwc();
        }
        if (i2 == 4) {
            return new gvc(zzf);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
