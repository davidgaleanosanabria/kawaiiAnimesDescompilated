package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ps7 extends qs7 implements if2 {
    public static final ps7 G = new ps7(exa.e, 0);

    @Override // defpackage.qs7, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof cf2) {
            return super.containsKey((cf2) obj);
        }
        return false;
    }

    @Override // defpackage.qs7, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof njb) {
            return super.containsValue((njb) obj);
        }
        return false;
    }

    @Override // defpackage.qs7
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final os7 b() {
        os7 os7Var = new os7(this);
        os7Var.J = this;
        return os7Var;
    }

    public final ps7 e(cf2 cf2Var, njb njbVar) {
        xyc xycVarU = this.D.u(cf2Var.hashCode(), 0, cf2Var, njbVar);
        return xycVarU == null ? this : new ps7((exa) xycVarU.E, this.E + (xycVarU.D ? 1 : 0));
    }

    @Override // defpackage.qs7, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof cf2) {
            return (njb) super.get((cf2) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof cf2) ? obj2 : (njb) super.getOrDefault((cf2) obj, (njb) obj2);
    }
}
