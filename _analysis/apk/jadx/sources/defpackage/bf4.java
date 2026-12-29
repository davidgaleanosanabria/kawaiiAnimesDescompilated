package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class bf4 {
    public final /* synthetic */ byte a = 1;
    public final String b;
    public final ArrayList c;

    public bf4(String str) {
        str.getClass();
        this.b = str;
        this.c = new ArrayList(0);
        gv6.a.getClass();
        Iterator it = fv6.a().iterator();
        while (it.hasNext()) {
            ((gv6) it.next()).getClass();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return this.b;
            default:
                return super.toString();
        }
    }

    public bf4(ArrayList arrayList, String str) {
        this.c = arrayList;
        this.b = str;
    }
}
