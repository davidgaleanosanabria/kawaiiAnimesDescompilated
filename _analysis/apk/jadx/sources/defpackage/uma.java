package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class uma implements ji1 {
    public static final uma a = new uma();

    @Override // defpackage.ji1
    public final List a() {
        return im3.D;
    }

    @Override // defpackage.ji1
    public final Member b() {
        return null;
    }

    @Override // defpackage.ji1
    public final boolean c() {
        return false;
    }

    @Override // defpackage.ji1
    public final Object call(Object[] objArr) {
        objArr.getClass();
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }

    @Override // defpackage.ji1
    public final Type getReturnType() {
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }
}
