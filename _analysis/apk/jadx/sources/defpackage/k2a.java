package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class k2a {
    public final String a;
    public final String b;
    public final l2a c;

    public k2a(String str, String str2, l2a l2aVar) {
        this.a = str;
        this.b = str2;
        this.c = l2aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k2a)) {
            return false;
        }
        k2a k2aVar = (k2a) obj;
        return this.a.equals(k2aVar.a) && this.b.equals(k2aVar.b) && this.c.equals(k2aVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
