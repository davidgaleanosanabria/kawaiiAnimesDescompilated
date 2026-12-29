package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c36 implements kn5 {
    public final yz5 D;

    public c36(sd4 sd4Var) {
        this.D = hib.D(e66.E, sd4Var);
    }

    public final kn5 c() {
        return (kn5) this.D.getValue();
    }

    @Override // defpackage.nl5
    public final Object call(Object... objArr) {
        objArr.getClass();
        return c().call(Arrays.copyOf(objArr, objArr.length));
    }

    @Override // defpackage.nl5
    public final Object callBy(Map map) {
        map.getClass();
        return c().callBy(map);
    }

    public final boolean equals(Object obj) {
        return vc5.c(c(), obj);
    }

    @Override // defpackage.ml5
    public final List getAnnotations() {
        return c().getAnnotations();
    }

    @Override // defpackage.nl5
    public final String getName() {
        return c().getName();
    }

    @Override // defpackage.nl5
    public final List getParameters() {
        return c().getParameters();
    }

    @Override // defpackage.nl5
    public final ln5 getReturnType() {
        return c().getReturnType();
    }

    @Override // defpackage.nl5
    public final List getTypeParameters() {
        return c().getTypeParameters();
    }

    @Override // defpackage.nl5
    public final wn5 getVisibility() {
        return c().getVisibility();
    }

    public final int hashCode() {
        return c().hashCode();
    }

    @Override // defpackage.nl5
    public final boolean isAbstract() {
        return c().isAbstract();
    }

    @Override // defpackage.kn5
    public final boolean isConst() {
        return c().isConst();
    }

    @Override // defpackage.nl5
    public final boolean isFinal() {
        return c().isFinal();
    }

    @Override // defpackage.kn5
    public final boolean isLateinit() {
        return c().isLateinit();
    }

    @Override // defpackage.nl5
    public final boolean isOpen() {
        return c().isOpen();
    }

    @Override // defpackage.nl5
    public final boolean isSuspend() {
        return c().isSuspend();
    }

    public final String toString() {
        return c().toString();
    }
}
