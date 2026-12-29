package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class oi1 extends pi1 {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oi1(Field field, boolean z, byte b) {
        super(field, z);
        this.e = b;
    }

    @Override // defpackage.yi1
    public final void d(Object[] objArr) {
        switch (this.e) {
            case 1:
                objArr.getClass();
                super.d(objArr);
                e(oj0.j0(objArr));
                break;
            default:
                super.d(objArr);
                break;
        }
    }
}
