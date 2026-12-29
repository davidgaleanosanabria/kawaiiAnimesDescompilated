package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class st3 {
    public final /* synthetic */ byte a;
    public final Object b;
    public boolean c;

    public st3() {
        this.a = (byte) 0;
        this.b = new Object();
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return this.c ? "FALL_THROUGH" : String.valueOf(this.b);
            default:
                return super.toString();
        }
    }

    public st3(Object obj, boolean z) {
        this.a = (byte) 1;
        this.b = obj;
        this.c = z;
    }
}
