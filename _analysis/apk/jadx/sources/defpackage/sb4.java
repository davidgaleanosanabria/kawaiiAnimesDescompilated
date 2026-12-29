package defpackage;

import android.util.Base64;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sb4 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ byte[] E;

    public /* synthetic */ sb4(Object obj) {
        this.D = (byte) 0;
        this.E = (byte[]) obj;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        byte[] bArr = this.E;
        switch (b) {
            case 0:
                int length = bArr.length;
                n81 n81Var = new n81();
                n81Var.write(bArr, 0, length);
                return n81Var;
            case 1:
                n81 n81Var2 = new n81();
                n81Var2.write(bArr, 0, bArr.length);
                return n81Var2;
            case 2:
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                strEncodeToString.getClass();
                return new zh7(strEncodeToString, (byte) 1);
            case 3:
                String strEncodeToString2 = Base64.encodeToString(bArr, 2);
                strEncodeToString2.getClass();
                return new zh7(strEncodeToString2, (byte) 5);
            default:
                String strEncodeToString3 = Base64.encodeToString(bArr, 2);
                strEncodeToString3.getClass();
                return new zh7(strEncodeToString3, (byte) 6);
        }
    }

    public /* synthetic */ sb4(byte[] bArr, byte b) {
        this.D = b;
        this.E = bArr;
    }
}
