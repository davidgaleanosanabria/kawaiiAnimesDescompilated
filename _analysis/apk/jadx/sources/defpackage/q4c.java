package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class q4c {
    public static final jh4 b = new jh4(20);
    public static final q4c c;
    public final p4c a;

    static {
        List list = Collections.EMPTY_LIST;
        c = new q4c(new p4c());
    }

    public q4c(p4c p4cVar) {
        this.a = p4cVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof q4c) && ((q4c) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return ~this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
