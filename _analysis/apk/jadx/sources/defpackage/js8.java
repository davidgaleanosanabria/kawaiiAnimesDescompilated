package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class js8 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ q67[] E;

    public /* synthetic */ js8(q67[] q67VarArr, byte b) {
        this.D = b;
        this.E = q67VarArr;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        q67[] q67VarArr = this.E;
        switch (b) {
            case 0:
                break;
        }
        return new b67((q67[]) Arrays.copyOf(q67VarArr, q67VarArr.length));
    }
}
