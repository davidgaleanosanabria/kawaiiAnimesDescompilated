package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface z17 extends h37, x0a {
    @Override // defpackage.x0a
    default Object getValue() {
        return Integer.valueOf(((pp7) this).g());
    }

    @Override // defpackage.h37
    default void setValue(Object obj) {
        ((pp7) this).i(((Number) obj).intValue());
    }
}
