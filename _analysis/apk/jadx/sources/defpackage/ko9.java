package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ko9 {
    public final String a;
    public final Map b;

    public ko9(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ko9)) {
            return false;
        }
        ko9 ko9Var = (ko9) obj;
        return vc5.c(this.a, ko9Var.a) && vc5.c(this.b, ko9Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "ShowConfigurationInternal(customRewardString=" + this.a + ", extras=" + this.b + ')';
    }

    public /* synthetic */ ko9() {
        this(null, km3.D);
    }
}
