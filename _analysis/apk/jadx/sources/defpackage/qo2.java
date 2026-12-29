package defpackage;

import org.chromium.net.CronetProvider;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class qo2 {
    public CronetProvider a;
    public lo2 b;

    public final boolean equals(Object obj) {
        return (obj instanceof qo2) && this.a.equals(((qo2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
