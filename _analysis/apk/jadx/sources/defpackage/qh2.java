package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qh2 extends xz0 {
    public final ContentResolver H;
    public Uri I;
    public AssetFileDescriptor J;
    public FileInputStream K;
    public long L;
    public boolean M;

    public qh2(Context context) {
        super(false);
        this.H = context.getContentResolver();
    }

    @Override // defpackage.pq2
    public final Uri E() {
        return this.I;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x003d */
    /* JADX WARN: Bottom block not found for handler: all -> 0x005a */
    @Override // defpackage.pq2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            r5 = this;
            r0 = 0
            r5.I = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.K     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L3d
            if (r3 == 0) goto Ld
            r3.close()     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L3d
        Ld:
            r5.K = r0
            android.content.res.AssetFileDescriptor r3 = r5.J     // Catch: java.io.IOException -> L22 java.lang.Throwable -> L29
            if (r3 == 0) goto L16
            r3.close()     // Catch: java.io.IOException -> L22 java.lang.Throwable -> L29
        L16:
            r5.J = r0
            boolean r0 = r5.M
            if (r0 == 0) goto L21
            r5.M = r2
            r5.b()
        L21:
            return
        L22:
            r3 = move-exception
            ph2 r4 = new ph2     // Catch: java.lang.Throwable -> L29
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L29
            throw r4     // Catch: java.lang.Throwable -> L29
        L29:
            r1 = move-exception
            r5.J = r0
            boolean r0 = r5.M
            if (r0 == 0) goto L35
            r5.M = r2
            r5.b()
        L35:
            throw r1
        L36:
            r3 = move-exception
            ph2 r4 = new ph2     // Catch: java.lang.Throwable -> L3d
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L3d
            throw r4     // Catch: java.lang.Throwable -> L3d
        L3d:
            r3 = move-exception
            r5.K = r0
            android.content.res.AssetFileDescriptor r4 = r5.J     // Catch: java.io.IOException -> L53 java.lang.Throwable -> L5a
            if (r4 == 0) goto L47
            r4.close()     // Catch: java.io.IOException -> L53 java.lang.Throwable -> L5a
        L47:
            r5.J = r0
            boolean r0 = r5.M
            if (r0 == 0) goto L52
            r5.M = r2
            r5.b()
        L52:
            throw r3
        L53:
            r3 = move-exception
            ph2 r4 = new ph2     // Catch: java.lang.Throwable -> L5a
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L5a
            throw r4     // Catch: java.lang.Throwable -> L5a
        L5a:
            r1 = move-exception
            r5.J = r0
            boolean r0 = r5.M
            if (r0 == 0) goto L66
            r5.M = r2
            r5.b()
        L66:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh2.close():void");
    }

    @Override // defpackage.pq2
    public final long h(tq2 tq2Var) throws ph2 {
        int i;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        long jPosition;
        try {
            try {
                Uri uri = tq2Var.a;
                long j = tq2Var.g;
                long j2 = tq2Var.f;
                Uri uriNormalizeScheme = uri.normalizeScheme();
                this.I = uriNormalizeScheme;
                d(tq2Var);
                boolean zEquals = Objects.equals(uriNormalizeScheme.getScheme(), "content");
                ContentResolver contentResolver = this.H;
                if (zEquals) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
                } else {
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriNormalizeScheme, "r");
                }
                this.J = assetFileDescriptorOpenAssetFileDescriptor;
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    i = 2000;
                    try {
                        throw new ph2(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
                    } catch (IOException e) {
                        e = e;
                        throw new ph2(e, e instanceof FileNotFoundException ? 2005 : i);
                    }
                }
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                this.K = fileInputStream;
                if (length != -1 && j2 > length) {
                    throw new ph2(null, 2008);
                }
                long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j2) - startOffset;
                if (jSkip != j2) {
                    throw new ph2(null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.L = -1L;
                        jPosition = -1;
                    } else {
                        jPosition = size - channel.position();
                        this.L = jPosition;
                        if (jPosition < 0) {
                            throw new ph2(null, 2008);
                        }
                    }
                } else {
                    jPosition = length - jSkip;
                    this.L = jPosition;
                    if (jPosition < 0) {
                        throw new ph2(null, 2008);
                    }
                }
                if (j != -1) {
                    this.L = jPosition == -1 ? j : Math.min(jPosition, j);
                }
                this.M = true;
                f(tq2Var);
                return j != -1 ? j : this.L;
            } catch (IOException e2) {
                e = e2;
                i = 2000;
            }
        } catch (ph2 e3) {
            throw e3;
        }
    }

    @Override // defpackage.lq2
    public final int read(byte[] bArr, int i, int i2) throws ph2 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.L;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new ph2(e, 2000);
                }
            }
            FileInputStream fileInputStream = this.K;
            String str = iib.a;
            int i3 = fileInputStream.read(bArr, i, i2);
            if (i3 != -1) {
                long j2 = this.L;
                if (j2 != -1) {
                    this.L = j2 - ((long) i3);
                }
                a(i3);
                return i3;
            }
        }
        return -1;
    }
}
