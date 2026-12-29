package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class c42 {
    public final hz a;

    public c42(hz hzVar) {
        hzVar.getClass();
        this.a = hzVar;
    }

    public final String a(String str) {
        str.getClass();
        this.a.getClass();
        String string = Uri.parse(str).buildUpon().clearQuery().build().toString();
        string.getClass();
        String strQ1 = r5a.q1(string, '/', string);
        if (!r5a.H0(strQ1, '.')) {
            return null;
        }
        String strQ2 = r5a.q1(strQ1, '.', strQ1);
        if (strQ2.length() != 0) {
            return strQ2;
        }
        return null;
    }
}
