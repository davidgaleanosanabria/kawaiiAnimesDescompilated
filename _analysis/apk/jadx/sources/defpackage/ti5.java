package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ti5 {
    public static final Void jsonTooNested(int i) {
        throw ih5.decodingExceptionOf("Json input is too nested and may be impossible to parse without stack overflow.", "Current nesting limit is " + i + ". To adjust it, use 'maxNestingDepth' in 'Json {}' builder.");
    }
}
