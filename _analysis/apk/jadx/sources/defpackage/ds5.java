package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ds5 extends ls5 {
    public abstract Object a();

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append('(');
        if (this instanceof gs5) {
            string = "\"" + ((Object) ((gs5) this).a) + s1.STRING;
        } else {
            string = a().toString();
        }
        return hb6.l(sb, string, ')');
    }
}
