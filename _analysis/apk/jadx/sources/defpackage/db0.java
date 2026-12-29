package defpackage;

import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class db0 implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ IntConsumer E;
    public final /* synthetic */ int F;

    public /* synthetic */ db0(IntConsumer intConsumer, int i, byte b) {
        this.D = b;
        this.E = intConsumer;
        this.F = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        int i = this.F;
        IntConsumer intConsumer = this.E;
        switch (b) {
            case 0:
                intConsumer.accept(i);
                break;
            default:
                intConsumer.accept(i);
                break;
        }
    }
}
