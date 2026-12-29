package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface e extends Closeable, w83 {
    zf5 M();

    @Override // defpackage.w83
    default void a() {
        try {
            close();
        } catch (Throwable unused) {
        }
    }
}
