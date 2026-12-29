package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public interface yf6 {
    boolean a();

    boolean b();

    void c(String str, Throwable th);

    boolean d();

    boolean e();

    void f(String str);

    boolean g();

    String getName();

    void h(String str, Throwable th);

    void i(String str, Throwable th);

    void j(String str);

    void k(Exception exc);

    void l(String str);

    void m(String str);

    default boolean n(int i) {
        char c;
        String str;
        if (i == 1) {
            c = '(';
        } else if (i == 2) {
            c = 30;
        } else if (i == 3) {
            c = 20;
        } else if (i == 4) {
            c = '\n';
        } else {
            if (i != 5) {
                throw null;
            }
            c = 0;
        }
        if (c == 0) {
            return g();
        }
        if (c == '\n') {
            return b();
        }
        if (c == 20) {
            return e();
        }
        if (c == 30) {
            return a();
        }
        if (c == '(') {
            return d();
        }
        if (i == 1) {
            str = "ERROR";
        } else if (i == 2) {
            str = "WARN";
        } else if (i == 3) {
            str = "INFO";
        } else if (i != 4) {
            str = i != 5 ? s1.NULL : "TRACE";
        } else {
            str = "DEBUG";
        }
        l24.s("Level [", str, "] not recognized.");
        return false;
    }

    void o(Object obj, String str);
}
