package defpackage;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericDeclaration;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zh1 implements nl5, Serializable, ru5 {
    public static final Object NO_RECEIVER = yh1.D;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient nl5 reflected;
    private final String signature;

    public zh1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // defpackage.nl5
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // defpackage.nl5
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public nl5 compute() {
        nl5 nl5Var = this.reflected;
        if (nl5Var != null) {
            return nl5Var;
        }
        nl5 nl5VarComputeReflected = computeReflected();
        this.reflected = nl5VarComputeReflected;
        return nl5VarComputeReflected;
    }

    public abstract nl5 computeReflected();

    @Override // defpackage.ru5
    public GenericDeclaration findJavaDeclaration() {
        return rk3.p(getOwner(), getSignature());
    }

    @Override // defpackage.ml5
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // defpackage.nl5
    public String getName() {
        return this.name;
    }

    public hm5 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? pq8.a.c(cls) : pq8.a.b(cls);
    }

    @Override // defpackage.nl5
    public List<hq8> getParameters() {
        return getReflected().getParameters();
    }

    public abstract nl5 getReflected();

    @Override // defpackage.nl5
    public ln5 getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // defpackage.nl5
    public List<nn5> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // defpackage.nl5
    public wn5 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // defpackage.nl5
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // defpackage.nl5
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // defpackage.nl5
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // defpackage.nl5
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
