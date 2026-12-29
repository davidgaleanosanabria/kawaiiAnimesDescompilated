package defpackage;

import android.database.Cursor;
import java.io.Closeable;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ku2 implements Closeable {
    public final /* synthetic */ byte D;
    public final Object E;

    public ku2() {
        this.D = (byte) 1;
        this.E = new Inflater(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        byte b = this.D;
        Object obj = this.E;
        switch (b) {
            case 0:
                ((Cursor) obj).close();
                break;
            default:
                ((Inflater) obj).end();
                break;
        }
    }

    public ku2(Cursor cursor) {
        this.D = (byte) 0;
        this.E = cursor;
    }
}
