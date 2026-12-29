package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vt8 implements Comparable {
    public long E = -9223372036854775807L;
    public final ArrayList D = new ArrayList();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.E, ((vt8) obj).E);
    }
}
