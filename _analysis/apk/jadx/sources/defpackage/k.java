package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k implements ei0 {
    public final /* synthetic */ byte D;
    public final Object E;
    public Object F;
    public final Object G;

    public k(Class cls, mc[] mcVarArr) {
        this.D = (byte) 1;
        this.E = cls;
        HashMap map = new HashMap();
        for (mc mcVar : mcVarArr) {
            boolean zContainsKey = map.containsKey(mcVar.a);
            Class cls2 = mcVar.a;
            if (zContainsKey) {
                fi3.j(dl4.l(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                throw null;
            }
            map.put(cls2, mcVar);
        }
        if (mcVarArr.length > 0) {
            this.G = mcVarArr[0].a;
        } else {
            this.G = Void.class;
        }
        this.F = Collections.unmodifiableMap(map);
    }

    @Override // defpackage.ei0
    public final Object C() {
        return this.F;
    }

    public final void a() {
        ((ArrayList) this.G).clear();
        this.F = this.E;
        g();
    }

    public abstract dc4 b();

    public int c() {
        return 1;
    }

    public abstract String d();

    public abstract y5c e();

    public abstract cq5 f();

    public void g() {
        ((hz5) this.E).T();
    }

    public abstract q2 h(ud1 ud1Var);

    public abstract void i(q2 q2Var);

    @Override // defpackage.ei0
    public final void k(Object obj) {
        ((ArrayList) this.G).add(this.F);
        this.F = obj;
    }

    public final String toString() {
        switch (this.D) {
            case 2:
                return getClass().getSimpleName() + ": " + b();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.ei0
    public final void v() {
        this.F = m61.A((ArrayList) this.G);
    }

    public k(q47 q47Var, hx6 hx6Var, mx9 mx9Var) {
        this.D = (byte) 2;
        this.E = q47Var;
        this.F = hx6Var;
        this.G = mx9Var;
    }

    public k(Object obj) {
        this.D = (byte) 0;
        this.E = obj;
        this.G = new ArrayList();
        this.F = obj;
    }
}
