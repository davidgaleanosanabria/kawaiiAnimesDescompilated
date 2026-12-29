package defpackage;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ip4 extends q01 {
    public int h;

    @Override // defpackage.qv3
    public final void b(long j, long j2, long j3, List list, rn6[] rn6VarArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, jElapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, jElapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            nb9.p();
        }
    }

    @Override // defpackage.qv3
    public final int d() {
        return this.h;
    }

    @Override // defpackage.qv3
    public final int o() {
        return 0;
    }

    @Override // defpackage.qv3
    public final Object r() {
        return null;
    }
}
