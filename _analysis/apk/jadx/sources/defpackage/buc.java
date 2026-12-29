package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class buc extends vzc {
    private static final buc zzf;
    private int zzb;
    private String zzd = "";
    private long zze;

    static {
        buc bucVar = new buc();
        zzf = bucVar;
        vzc.f(buc.class, bucVar);
    }

    @Override // defpackage.vzc
    public final Object h(int i, vzc vzcVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new j2c(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new buc();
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
