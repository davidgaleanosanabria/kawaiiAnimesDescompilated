package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class i04 implements uy1 {
    public final File a;
    public final zf9 b;
    public final AtomicBoolean c;

    public i04(File file, zf9 zf9Var) {
        zf9Var.getClass();
        this.a = file;
        this.b = zf9Var;
        this.c = new AtomicBoolean(false);
    }

    @Override // defpackage.uy1
    public final void close() {
        this.c.set(true);
    }
}
