package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class om3 implements cp7 {
    public static final om3 c = new om3();

    @Override // defpackage.l5a
    public final Set e() {
        return rm3.D;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof cp7) && ((cp7) obj).isEmpty();
    }

    @Override // defpackage.l5a
    public final boolean g() {
        return true;
    }

    @Override // defpackage.l5a
    public final List h(String str) {
        str.getClass();
        return null;
    }

    @Override // defpackage.l5a
    public final boolean isEmpty() {
        return true;
    }

    @Override // defpackage.l5a
    public final Set names() {
        return rm3.D;
    }

    public final String toString() {
        return "Parameters " + rm3.D;
    }
}
