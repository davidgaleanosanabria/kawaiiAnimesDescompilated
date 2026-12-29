package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kxc extends vzc {
    private static final kxc zze;
    private int zzb;
    private boolean zzd;

    static {
        kxc kxcVar = new kxc();
        zze = kxcVar;
        vzc.f(kxc.class, kxcVar);
    }

    @Override // defpackage.vzc
    public final Object h(int i, vzc vzcVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new j2c(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new kxc();
        }
        if (i2 == 4) {
            return new exc(zze);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }
}
