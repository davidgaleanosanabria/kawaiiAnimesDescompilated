package defpackage;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class fm6 {
    public final Matcher a;
    public final CharSequence b;
    public final em6 c;
    public dm6 d;

    public fm6(Matcher matcher, CharSequence charSequence) {
        charSequence.getClass();
        this.a = matcher;
        this.b = charSequence;
        this.c = new em6(this, (byte) 0);
    }

    public final List a() {
        dm6 dm6Var = this.d;
        if (dm6Var == null) {
            dm6Var = new dm6(this);
            this.d = dm6Var;
        }
        dm6Var.getClass();
        return dm6Var;
    }

    public final ha5 b() {
        Matcher matcher = this.a;
        return uc5.X(matcher.start(), matcher.end());
    }

    public final fm6 c() {
        Matcher matcher = this.a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        return vec.w(matcher2, iEnd, charSequence);
    }
}
