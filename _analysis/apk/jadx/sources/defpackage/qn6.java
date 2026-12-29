package defpackage;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qn6 implements pq2 {
    public static final qn6 E = new qn6(0);
    public static final qn6 F = new qn6(1);
    public final /* synthetic */ byte D;

    public /* synthetic */ qn6(byte b) {
        this.D = b;
    }

    @Override // defpackage.pq2
    public final Uri E() {
        byte b = this.D;
        return null;
    }

    @Override // defpackage.pq2
    public final void close() {
        byte b = this.D;
    }

    @Override // defpackage.pq2
    public final long h(tq2 tq2Var) throws IOException {
        switch (this.D) {
            case 0:
                tq2Var.getClass();
                throw new IOException("Not in the local cache");
            default:
                throw new IOException("PlaceholderDataSource cannot be opened");
        }
    }

    @Override // defpackage.pq2
    public final void i(dva dvaVar) {
        switch (this.D) {
            case 0:
                dvaVar.getClass();
                break;
        }
    }

    @Override // defpackage.lq2
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        switch (this.D) {
            case 0:
                bArr.getClass();
                throw new IOException("Not in the local cache");
            default:
                throw new UnsupportedOperationException();
        }
    }

    private final void b() {
    }

    private final void d() {
    }

    private final void a(dva dvaVar) {
    }
}
