package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ko4 {
    public ArrayList a;

    public final int a(int i) {
        return ((int[]) this.a.get(i / 768))[i % 768];
    }

    public final rj0 b() {
        return new rj0(new jo4(this, null), (byte) 3);
    }

    public final void c(int i, int i2) {
        ((int[]) this.a.get(i / 768))[i % 768] = i2;
    }
}
