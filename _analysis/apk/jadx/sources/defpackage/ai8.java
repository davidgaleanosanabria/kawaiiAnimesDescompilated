package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ai8 implements mjb {
    public boolean a = false;
    public boolean b = false;
    public xy3 c;
    public final zh8 d;

    public ai8(zh8 zh8Var) {
        this.d = zh8Var;
    }

    @Override // defpackage.mjb
    public final mjb b(String str) throws IOException {
        if (this.a) {
            throw new wm3("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
        this.d.i(this.c, str, this.b);
        return this;
    }

    @Override // defpackage.mjb
    public final mjb c(boolean z) throws IOException {
        if (this.a) {
            throw new wm3("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
        this.d.c(this.c, z ? 1 : 0, this.b);
        return this;
    }
}
