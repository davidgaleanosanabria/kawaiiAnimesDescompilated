package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tfa {
    public static final tfa b = new tfa(0);
    public static final tfa c = new tfa(1);
    public static final tfa d = new tfa(2);
    public final int a;

    public tfa(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tfa) {
            return this.a == ((tfa) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        int i = this.a;
        if (i == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i & 2) != 0) {
            arrayList.add("LineThrough");
        }
        return arrayList.size() == 1 ? ll7.l(arrayList.get(0), "TextDecoration.") : dl4.n("TextDecoration[", eb6.a(arrayList, ", ", null, 62), "]");
    }
}
