package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ri2 {
    public static final ti2 a;

    static {
        im3 im3Var = im3.D;
        new ti2("multipart", "*", im3Var);
        new ti2("multipart", "mixed", im3Var);
        new ti2("multipart", "alternative", im3Var);
        new ti2("multipart", "related", im3Var);
        a = new ti2("multipart", "form-data", im3Var);
        new ti2("multipart", "signed", im3Var);
        new ti2("multipart", "encrypted", im3Var);
        new ti2("multipart", "byteranges", im3Var);
    }
}
