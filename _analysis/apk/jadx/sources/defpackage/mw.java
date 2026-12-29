package defpackage;

import android.graphics.PathMeasure;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mw {
    public final PathMeasure a;

    public mw(PathMeasure pathMeasure) {
        this.a = pathMeasure;
    }

    public final void a(float f, float f2, kw kwVar) {
        if (kwVar == null) {
            rj6.u("Unable to obtain android.graphics.Path");
        } else {
            this.a.getSegment(f, f2, kwVar.a, true);
        }
    }
}
