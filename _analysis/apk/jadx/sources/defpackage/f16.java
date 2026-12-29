package defpackage;

import androidx.work.impl.Scheduler;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class f16 {
    public final /* synthetic */ byte a;
    public final pp7 b;
    public final pp7 c;
    public boolean d;
    public Object e;
    public final w36 f;

    public f16(int i, int i2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new pp7(i);
                this.c = new pp7(i2);
                this.f = new w36(i, 30, 100);
                break;
            default:
                this.b = new pp7(i);
                this.c = new pp7(i2);
                this.f = new w36(i, 90, Scheduler.MAX_GREEDY_SCHEDULER_LIMIT);
                break;
        }
    }

    public final void a(int i, int i2) {
        byte b = this.a;
        pp7 pp7Var = this.c;
        w36 w36Var = this.f;
        pp7 pp7Var2 = this.b;
        switch (b) {
            case 0:
                if (i < 0.0f) {
                    p75.a("Index should be non-negative");
                }
                pp7Var2.i(i);
                w36Var.b(i);
                pp7Var.i(i2);
                break;
            default:
                if (i < 0.0f) {
                    p75.a("Index should be non-negative (" + i + ")");
                }
                pp7Var2.i(i);
                w36Var.b(i);
                pp7Var.i(i2);
                break;
        }
    }
}
