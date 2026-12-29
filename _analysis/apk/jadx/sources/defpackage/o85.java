package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class o85 extends y4 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o85(byte[] bArr, byte b) {
        super(bArr);
        this.d = b;
    }

    @Override // defpackage.y4
    public final n85 h(int i, byte[] bArr) {
        switch (this.d) {
            case 0:
                return new m85(bArr, i, (byte) 0);
            default:
                return new m85(bArr, i, (byte) 1);
        }
    }
}
