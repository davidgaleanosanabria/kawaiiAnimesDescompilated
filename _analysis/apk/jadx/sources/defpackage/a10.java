package defpackage;

import android.os.DeadObjectException;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class a10 implements ix9 {
    public final View a;

    public a10(View view) {
        this.a = view;
    }

    @Override // defpackage.ix9
    public final void a() {
        try {
            this.a.playSoundEffect(0);
        } catch (DeadObjectException unused) {
        }
    }
}
