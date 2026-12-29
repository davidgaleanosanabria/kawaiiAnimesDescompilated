package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class h75 implements yz5, Serializable {
    public final Object D;

    public h75(Object obj) {
        this.D = obj;
    }

    @Override // defpackage.yz5
    public final boolean a() {
        return true;
    }

    @Override // defpackage.yz5
    public final Object getValue() {
        return this.D;
    }

    public final String toString() {
        return String.valueOf(this.D);
    }
}
