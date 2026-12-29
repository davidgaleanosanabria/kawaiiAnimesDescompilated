package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tq2 {
    public final Uri a;
    public final long b;
    public final byte c;
    public final byte[] d;
    public final Map e;
    public final long f;
    public final long g;
    public final String h;
    public final byte i;

    static {
        bp6.a("media3.datasource");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tq2(Uri uri, long j, int i, byte[] bArr, Map map, long j2, long j3, String str, int i2) {
        i6c.p(j + j2 >= 0);
        i6c.p(j2 >= 0);
        i6c.p(j3 > 0 || j3 == -1);
        uri.getClass();
        this.a = uri;
        this.b = j;
        this.c = i;
        this.d = (bArr == null || bArr.length == 0) ? null : bArr;
        this.e = Collections.unmodifiableMap(new HashMap(map));
        this.f = j2;
        this.g = j3;
        this.h = str;
        this.i = i2;
    }

    public static String b(int i) {
        if (i == 1) {
            return "GET";
        }
        if (i == 2) {
            return "POST";
        }
        if (i == 3) {
            return "HEAD";
        }
        nb9.p();
        return null;
    }

    public final sq2 a() {
        sq2 sq2Var = new sq2();
        sq2Var.a = this.a;
        sq2Var.b = this.b;
        sq2Var.c = this.c;
        sq2Var.d = this.d;
        sq2Var.e = this.e;
        sq2Var.f = this.f;
        sq2Var.g = this.g;
        sq2Var.h = this.h;
        sq2Var.i = this.i;
        return sq2Var;
    }

    public final tq2 c(long j, long j2) {
        if (j == 0 && this.g == j2) {
            return this;
        }
        return new tq2(this.a, this.b, this.c, this.d, this.e, this.f + j, j2, this.h, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataSpec[");
        sb.append(b(this.c));
        sb.append(" ");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.f);
        sb.append(", ");
        sb.append(this.g);
        sb.append(", ");
        sb.append(this.h);
        sb.append(", ");
        return rz1.l(sb, this.i, "]");
    }
}
