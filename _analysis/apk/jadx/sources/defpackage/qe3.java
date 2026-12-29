package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qe3 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qe3) && ke3.b(10.0f, 10.0f) && ke3.b(40.0f, 40.0f) && ke3.b(10.0f, 10.0f) && ke3.b(40.0f, 40.0f);
    }

    public final int hashCode() {
        return 905970895;
    }

    public final String toString() {
        String strC = ke3.c(10.0f);
        String strC2 = ke3.c(40.0f);
        return rz1.p(rz1.s("DpTouchBoundsExpansion(start=", strC, ", top=", strC2, ", end="), ke3.c(10.0f), ", bottom=", ke3.c(40.0f), ", isLayoutDirectionAware=true)");
    }
}
