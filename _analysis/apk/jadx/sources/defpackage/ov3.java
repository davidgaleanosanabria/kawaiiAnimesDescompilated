package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ov3 {
    public final tta a;
    public final int[] b;

    public ov3(tta ttaVar, int... iArr) {
        if (iArr.length == 0) {
            c6c.u("Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = ttaVar;
        this.b = iArr;
    }
}
