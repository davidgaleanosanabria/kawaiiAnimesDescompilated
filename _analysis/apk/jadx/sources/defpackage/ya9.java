package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ya9 {
    public long a;
    public skb b;
    public boolean c;
    public float d;
    public final h60 e = new h60(0.0f);
    public h60 f;
    public long g;
    public long h;

    public final String toString() {
        long j = this.a;
        skb skbVar = this.b;
        boolean z = this.c;
        float f = this.d;
        h60 h60Var = this.f;
        long j2 = this.g;
        long j3 = this.h;
        StringBuilder sb = new StringBuilder("progress nanos: ");
        sb.append(j);
        sb.append(", animationSpec: ");
        sb.append(skbVar);
        sb.append(", isComplete: ");
        sb.append(z);
        sb.append(", value: ");
        sb.append(f);
        sb.append(", start: ");
        sb.append(this.e);
        sb.append(", initialVelocity: ");
        sb.append(h60Var);
        ll7.t(sb, ", durationNanos: ", j2, ", animationSpecDuration: ");
        sb.append(j3);
        return sb.toString();
    }
}
