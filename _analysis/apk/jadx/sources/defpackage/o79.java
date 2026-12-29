package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class o79 implements sn7 {
    public final int D;
    public final ArrayList E;
    public Float F = null;
    public Float G = null;
    public e79 H = null;
    public e79 I = null;

    public o79(int i, ArrayList arrayList) {
        this.D = i;
        this.E = arrayList;
    }

    @Override // defpackage.sn7
    public final boolean y() {
        return this.E.contains(this);
    }
}
