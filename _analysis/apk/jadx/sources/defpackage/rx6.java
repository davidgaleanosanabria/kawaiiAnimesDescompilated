package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rx6 {
    public static final rx6 b = new rx6(Collections.unmodifiableMap(new HashMap()));
    public final Map a;

    public rx6(Map map) {
        this.a = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rx6) {
            return this.a.equals(((rx6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
