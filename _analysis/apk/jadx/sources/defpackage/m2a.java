package defpackage;

import android.net.Uri;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class m2a {
    public final int a;
    public final long b;
    public final Uri c;
    public final g45 d;
    public final g45 e;

    public m2a(int i, long j, Uri uri, tr8 tr8Var, tr8 tr8Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = g45.x(tr8Var);
        this.e = g45.x(tr8Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m2a)) {
            return false;
        }
        m2a m2aVar = (m2a) obj;
        return this.a == m2aVar.a && this.b == m2aVar.b && Objects.equals(this.c, m2aVar.c) && Objects.equals(this.d, m2aVar.d) && Objects.equals(this.e, m2aVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
