package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fx8 {
    public final String a;
    public final int b;
    public String c;
    public final String d;

    public fx8(int i, String str, String str2) {
        this.a = str;
        this.b = i;
        this.c = null;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fx8)) {
            return false;
        }
        fx8 fx8Var = (fx8) obj;
        return this.b == fx8Var.b && Objects.equals(this.a, fx8Var.a) && Objects.equals(this.c, fx8Var.c) && Objects.equals(this.d, fx8Var.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), this.c, this.d);
    }

    public fx8(int i, String str, String str2, String str3) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
    }
}
