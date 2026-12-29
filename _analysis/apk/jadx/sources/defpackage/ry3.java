package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ry3 {
    public final List a;

    public ry3(List list) {
        list.getClass();
        this.a = list;
    }

    public ry3 a(b38 b38Var) {
        na6 na6VarN = vec.n();
        List list = this.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            na6VarN.add(((cp2) list.get(i)).e(b38Var));
        }
        na6 na6VarG = vec.g(na6VarN);
        na6VarG.getClass();
        return new py3(na6VarG);
    }
}
