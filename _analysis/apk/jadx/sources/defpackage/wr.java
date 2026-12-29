package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class wr {
    public final dj9 a;

    public wr(dj9 dj9Var) {
        dj9Var.getClass();
        this.a = dj9Var;
    }

    public final boolean a() {
        Map map;
        j65 j65Var = ((u00) this.a).y;
        return vc5.c((j65Var == null || (map = j65Var.d) == null) ? null : (String) map.get("enable_modules_init"), "true");
    }
}
