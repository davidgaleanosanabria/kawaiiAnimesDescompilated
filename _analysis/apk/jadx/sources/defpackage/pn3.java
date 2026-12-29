package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pn3 {
    public static final String a;

    static {
        String property = System.getProperty("os.name", "");
        property.getClass();
        String lowerCase = property.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        a = lowerCase;
    }
}
