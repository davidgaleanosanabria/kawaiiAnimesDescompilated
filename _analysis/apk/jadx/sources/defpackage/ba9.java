package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ba9 {
    public final List a;
    public final List b;
    public final List c;
    public final i14 d;
    public final boolean e;

    public ba9(List list, List list2, List list3, i14 i14Var, boolean z) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = i14Var;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ba9)) {
            return false;
        }
        ba9 ba9Var = (ba9) obj;
        return vc5.c(this.a, ba9Var.a) && vc5.c(this.b, ba9Var.b) && vc5.c(this.c, ba9Var.c) && this.d.equals(ba9Var.d) && this.e == ba9Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + ll7.g(this.c, ll7.g(this.b, this.a.hashCode() * 31, 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchUiState(results=");
        sb.append(this.a);
        sb.append(", popular=");
        sb.append(this.b);
        sb.append(", searchHistory=");
        sb.append(this.c);
        sb.append(", activeFilters=");
        sb.append(this.d);
        sb.append(", loading=");
        return ll7.p(")", sb, this.e);
    }
}
