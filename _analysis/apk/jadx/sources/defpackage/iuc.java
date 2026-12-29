package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class iuc extends vzc {
    private static final iuc zzg;
    private int zzb;
    private int zzd = 0;
    private Object zze;
    private long zzf;

    static {
        iuc iucVar = new iuc();
        zzg = iucVar;
        vzc.f(iuc.class, iucVar);
    }

    @Override // defpackage.vzc
    public final Object h(int i, vzc vzcVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new j2c(zzg, "\u0001\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001စ\u0000\u0002:\u0000\u00035\u0000\u00048\u0000", new Object[]{"zze", "zzd", "zzb", "zzf"});
        }
        if (i2 == 3) {
            return new iuc();
        }
        if (i2 == 4) {
            return new h3c(zzg);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
