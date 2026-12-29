package defpackage;

import java.lang.reflect.Type;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class xp8 extends zp8 {
    public final Class D;

    public xp8(Class cls) {
        this.D = cls;
    }

    @Override // defpackage.zp8
    public final Type b() {
        return this.D;
    }

    @Override // defpackage.le5
    public final Collection getAnnotations() {
        return im3.D;
    }
}
