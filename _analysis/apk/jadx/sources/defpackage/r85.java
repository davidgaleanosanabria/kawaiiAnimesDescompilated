package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r85 extends yw6 implements vwa {
    public dtb R;
    public dtb S;

    public r85() {
        w24 w24Var = pub.a;
        this.R = w24Var;
        this.S = w24Var;
    }

    @Override // defpackage.yw6
    public void f1() {
        gyb.x(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new q85(this, (byte) 1));
        o1();
    }

    @Override // defpackage.yw6
    public void g1() {
        this.S = this.R;
        gyb.z(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new q85(this, (byte) 0));
    }

    @Override // defpackage.yw6
    public final void h1() {
        this.R = pub.a;
    }

    public abstract dtb n1(dtb dtbVar);

    public void o1() {
        if (this.Q) {
            this.S = n1(this.R);
            gyb.z(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new q85(this, (byte) 0));
        }
    }

    @Override // defpackage.vwa
    public final Object s() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }
}
