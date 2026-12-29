package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class d82 {
    public final List a;
    public final List b;
    public final List c;
    public List d;
    public List e;
    public final rba f;
    public final rba g;

    public d82(List list, List list2, List list3, List list4, List list5) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
        final byte b = 0;
        this.f = new rba(new sd4(this) { // from class: b82
            public final /* synthetic */ d82 E;

            {
                this.E = this;
            }

            @Override // defpackage.sd4
            public final Object invoke() {
                byte b2 = b;
                im3 im3Var = im3.D;
                int i = 0;
                d82 d82Var = this.E;
                switch (b2) {
                    case 0:
                        List list6 = d82Var.d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i < size) {
                            j02.e0(arrayList, (List) ((sd4) list6.get(i)).invoke());
                            i++;
                        }
                        d82Var.d = im3Var;
                        return arrayList;
                    default:
                        List list7 = d82Var.e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i < size2) {
                            j02.e0(arrayList2, (List) ((sd4) list7.get(i)).invoke());
                            i++;
                        }
                        d82Var.e = im3Var;
                        return arrayList2;
                }
            }
        });
        final byte b2 = 1;
        this.g = new rba(new sd4(this) { // from class: b82
            public final /* synthetic */ d82 E;

            {
                this.E = this;
            }

            @Override // defpackage.sd4
            public final Object invoke() {
                byte b3 = b2;
                im3 im3Var = im3.D;
                int i = 0;
                d82 d82Var = this.E;
                switch (b3) {
                    case 0:
                        List list6 = d82Var.d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i < size) {
                            j02.e0(arrayList, (List) ((sd4) list6.get(i)).invoke());
                            i++;
                        }
                        d82Var.d = im3Var;
                        return arrayList;
                    default:
                        List list7 = d82Var.e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i < size2) {
                            j02.e0(arrayList2, (List) ((sd4) list7.get(i)).invoke());
                            i++;
                        }
                        d82Var.e = im3Var;
                        return arrayList2;
                }
            }
        });
    }
}
