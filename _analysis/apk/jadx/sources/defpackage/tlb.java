package defpackage;

import android.hardware.display.DisplayManager;
import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tlb implements DisplayManager.DisplayListener {
    public final Choreographer D;
    public final DisplayManager E;
    public volatile long F = -9223372036854775807L;
    public volatile long G = -9223372036854775807L;

    public tlb(Choreographer choreographer, DisplayManager displayManager) {
        this.D = choreographer;
        this.E = displayManager;
    }

    public abstract void a();

    public abstract void b();

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
