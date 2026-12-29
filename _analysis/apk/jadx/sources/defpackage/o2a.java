package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class o2a {
    public final mk4 a;
    public final c39 b = new c39(this, 5);
    public final eca c = new eca(new Handler(iib.w(), null));
    public Uri d;
    public lz8 e;
    public ci3 f;
    public m2a g;
    public eca h;
    public yx1 i;
    public boolean j;

    public o2a(mk4 mk4Var) {
        this.a = mk4Var;
    }

    public static wc6 a(iq7 iq7Var, long j, long j2) {
        vc6 vc6Var = new vc6(iq7Var.a, iq7Var.b, j);
        h2a h2aVar = iq7Var.d;
        vc6Var.f = h2aVar.F;
        vc6Var.g = h2aVar.G;
        vc6Var.c = j2;
        vc6Var.d = h2aVar.E;
        return new wc6(vc6Var);
    }

    public final void b() {
        i6c.z(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder builderBuildUpon = uri.buildUpon();
        lz8 lz8Var = this.e;
        lz8Var.getClass();
        lp4 lp4Var = (lp4) lz8Var.E;
        i6c.z(lp4Var.k);
        String str = lp4Var.l;
        String strValueOf = String.valueOf(lp4Var.c.g());
        z3c.g("_HLS_pathway", str);
        z3c.g("_HLS_throughput", strValueOf);
        for (Map.Entry entry : new TreeMap(yr8.c(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", strValueOf}, null)).entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri uriBuild = builderBuildUpon.build();
        uriBuild.getClass();
        iq7 iq7Var = new iq7(this.a.z(), new tq2(uriBuild, 0L, 1, null, map, 0L, -1L, null, 0), 8, new sj9((byte) 16));
        yx1 yx1Var = this.i;
        yx1Var.getClass();
        yx1Var.J(iq7Var, this.b, 0);
    }
}
