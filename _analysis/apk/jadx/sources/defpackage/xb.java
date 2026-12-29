package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class xb {
    public static xb c;
    public volatile String a;
    public volatile boolean b;

    public static synchronized xb a() {
        xb xbVar;
        xbVar = c;
        if (xbVar == null) {
            xbVar = new xb();
            xbVar.a = null;
            xbVar.b = false;
            c = xbVar;
        }
        return xbVar;
    }
}
