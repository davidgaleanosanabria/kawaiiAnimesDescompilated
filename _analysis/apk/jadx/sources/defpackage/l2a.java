package defpackage;

import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class l2a {
    public final String a;
    public final yr8 b;
    public final yr8 c;
    public final yr8 d;

    public l2a(String str, HashMap map, HashMap map2, HashMap map3) {
        this.a = str;
        this.b = yr8.b(map);
        this.c = yr8.b(map2);
        this.d = yr8.b(map3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2a)) {
            return false;
        }
        l2a l2aVar = (l2a) obj;
        return Objects.equals(this.a, l2aVar.a) && this.b.equals(l2aVar.b) && this.c.equals(l2aVar.c) && this.d.equals(l2aVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
