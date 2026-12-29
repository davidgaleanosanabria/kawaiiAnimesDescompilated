package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class je6 {
    public final ke6 a;

    static {
        new LocaleList(new Locale[0]);
    }

    public je6(ke6 ke6Var) {
        this.a = ke6Var;
    }

    public static je6 a(LocaleList localeList) {
        return new je6(new ke6(localeList));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof je6) {
            return this.a.equals(((je6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.a.toString();
    }
}
