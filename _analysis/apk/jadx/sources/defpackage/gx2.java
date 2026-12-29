package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gx2 implements p79 {
    public final /* synthetic */ hx2 a;

    public gx2(hx2 hx2Var) {
        this.a = hx2Var;
    }

    @Override // defpackage.p79
    public final float a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        hx2 hx2Var = this.a;
        float fFloatValue = ((Number) hx2Var.a.invoke(Float.valueOf(f))).floatValue();
        hx2Var.e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
        hx2Var.f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
