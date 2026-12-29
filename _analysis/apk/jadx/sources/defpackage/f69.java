package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class f69 {
    public final List a;
    public final ArrayList b;
    public final b69 c;
    public final ArrayList d;

    public f69(List list, ArrayList arrayList, b69 b69Var, ArrayList arrayList2) {
        this.a = list;
        this.b = arrayList;
        this.c = b69Var;
        this.d = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f69.class != obj.getClass()) {
            return false;
        }
        f69 f69Var = (f69) obj;
        return vc5.c(this.a, f69Var.a) && this.b.equals(f69Var.b) && vc5.c(this.c, f69Var.c) && this.d.equals(f69Var.d);
    }

    public final int hashCode() {
        return (this.d.hashCode() * 31) + (this.c.hashCode() * 31) + (this.b.hashCode() * 31) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SceneState(entries=" + this.a + ", overlayScenes=" + this.b + ", currentScene=" + this.c + ", previousScenes=" + this.d + ")";
    }
}
