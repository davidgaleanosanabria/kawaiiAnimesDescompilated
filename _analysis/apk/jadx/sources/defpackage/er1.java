package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class er1 implements vd4 {
    public final /* synthetic */ byte D = 0;
    public final /* synthetic */ char[] E;

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        boolean z = false;
        char[] cArr = this.E;
        char cCharValue = ((Character) obj).charValue();
        switch (b) {
            case 0:
                int length = cArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                    } else if (cCharValue != cArr[i]) {
                        i++;
                    }
                }
                if (i < 0) {
                    z = true;
                }
                break;
            default:
                for (char c : cArr) {
                    if (cCharValue == c) {
                    }
                    break;
                }
                z = true;
                break;
        }
        return Boolean.valueOf(z);
    }
}
