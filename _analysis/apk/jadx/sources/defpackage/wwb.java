package defpackage;

import androidx.work.Worker;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wwb implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ Worker E;

    public /* synthetic */ wwb(Worker worker, byte b) {
        this.D = b;
        this.E = worker;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        Worker worker = this.E;
        switch (b) {
            case 0:
                return worker.doWork();
            default:
                return worker.getForegroundInfo();
        }
    }
}
