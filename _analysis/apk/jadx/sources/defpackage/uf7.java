package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public interface uf7 extends AutoCloseable {
    void O(Object obj);

    void a();

    @Override // java.lang.AutoCloseable
    default void close() {
        a();
    }

    Object o();
}
