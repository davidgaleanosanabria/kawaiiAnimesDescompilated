package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class i14 {
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final List e;
    public final List f;

    public i14(String str, String str2, Integer num, String str3, List list, List list2) {
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
        this.e = list;
        this.f = list2;
    }

    public static i14 a(i14 i14Var, String str, String str2, Integer num, String str3, List list, ArrayList arrayList, int i) {
        if ((i & 1) != 0) {
            str = i14Var.a;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            str2 = i14Var.b;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            num = i14Var.c;
        }
        Integer num2 = num;
        if ((i & 8) != 0) {
            str3 = i14Var.d;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            list = i14Var.e;
        }
        List list2 = list;
        List list3 = arrayList;
        if ((i & 32) != 0) {
            list3 = i14Var.f;
        }
        List list4 = list3;
        i14Var.getClass();
        str4.getClass();
        list2.getClass();
        list4.getClass();
        return new i14(str4, str5, num2, str6, list2, list4);
    }

    public final boolean b() {
        return (this.b == null && this.c == null && this.d == null && this.e.isEmpty() && this.f.isEmpty()) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i14)) {
            return false;
        }
        i14 i14Var = (i14) obj;
        return vc5.c(this.a, i14Var.a) && vc5.c(this.b, i14Var.b) && vc5.c(this.c, i14Var.c) && vc5.c(this.d, i14Var.d) && vc5.c(this.e, i14Var.e) && vc5.c(this.f, i14Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.d;
        return this.f.hashCode() + ll7.g(this.e, (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = rz1.s("FilterOptions(query=", this.a, ", type=", this.b, ", status=");
        sbS.append(this.c);
        sbS.append(", year=");
        sbS.append(this.d);
        sbS.append(", genres=");
        sbS.append(this.e);
        sbS.append(", languages=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ i14() {
        im3 im3Var = im3.D;
        this("", null, null, null, im3Var, im3Var);
    }
}
