package defpackage;

import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.utils.CancelWorkRunnable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pj1 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ WorkManagerImpl E;

    public /* synthetic */ pj1(WorkManagerImpl workManagerImpl, byte b) {
        this.D = b;
        this.E = workManagerImpl;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        WorkManagerImpl workManagerImpl = this.E;
        switch (b) {
            case 0:
                return CancelWorkRunnable.forAll$lambda$0(workManagerImpl);
            default:
                return workManagerImpl.lambda$rescheduleEligibleWork$0();
        }
    }
}
