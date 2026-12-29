package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Member;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class sp8 extends up8 {
    public final Field M;

    public sp8(Field field) {
        super((byte) 19);
        this.M = field;
    }

    @Override // defpackage.up8
    public final Member f0() {
        return this.M;
    }
}
