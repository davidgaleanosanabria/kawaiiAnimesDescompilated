package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class iwc extends vzc {
    private static final iwc zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        iwc iwcVar = new iwc();
        zzg = iwcVar;
        vzc.f(iwc.class, iwcVar);
    }

    @Override // defpackage.vzc
    public final Object h(int i, vzc vzcVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new j2c(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new iwc();
        }
        if (i2 == 4) {
            return new gvc(zzg);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
