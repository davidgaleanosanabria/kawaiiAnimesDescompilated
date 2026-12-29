package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dk0 extends xz0 {
    public final AssetManager H;
    public Uri I;
    public InputStream J;
    public long K;
    public boolean L;

    public dk0(Context context) {
        super(false);
        this.H = context.getAssets();
    }

    @Override // defpackage.pq2
    public final Uri E() {
        return this.I;
    }

    @Override // defpackage.pq2
    public final void close() {
        this.I = null;
        try {
            try {
                InputStream inputStream = this.J;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.J = null;
                if (this.L) {
                    this.L = false;
                    b();
                }
            } catch (IOException e) {
                throw new ck0(e, 2000);
            }
        } catch (Throwable th) {
            this.J = null;
            if (this.L) {
                this.L = false;
                b();
            }
            throw th;
        }
    }

    @Override // defpackage.pq2
    public final long h(tq2 tq2Var) throws ck0 {
        try {
            Uri uri = tq2Var.a;
            long j = tq2Var.f;
            this.I = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            d(tq2Var);
            InputStream inputStreamOpen = this.H.open(path, 1);
            this.J = inputStreamOpen;
            if (inputStreamOpen.skip(j) < j) {
                throw new ck0(null, 2008);
            }
            long j2 = tq2Var.g;
            if (j2 != -1) {
                this.K = j2;
            } else {
                long jAvailable = this.J.available();
                this.K = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.K = -1L;
                }
            }
            this.L = true;
            f(tq2Var);
            return this.K;
        } catch (ck0 e) {
            throw e;
        } catch (IOException e2) {
            throw new ck0(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // defpackage.lq2
    public final int read(byte[] bArr, int i, int i2) throws ck0 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.K;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new ck0(e, 2000);
                }
            }
            InputStream inputStream = this.J;
            String str = iib.a;
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 != -1) {
                long j2 = this.K;
                if (j2 != -1) {
                    this.K = j2 - ((long) i3);
                }
                a(i3);
                return i3;
            }
        }
        return -1;
    }
}
