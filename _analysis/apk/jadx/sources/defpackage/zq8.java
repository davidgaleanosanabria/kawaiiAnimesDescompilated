package defpackage;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zq8 implements Serializable {
    public final Pattern D;

    public zq8(String str, int i) {
        Pattern patternCompile = Pattern.compile(str, sbc.r(2));
        patternCompile.getClass();
        this.D = patternCompile;
    }

    public static fm6 b(zq8 zq8Var, CharSequence charSequence) {
        zq8Var.getClass();
        charSequence.getClass();
        Matcher matcher = zq8Var.D.matcher(charSequence);
        matcher.getClass();
        return vec.w(matcher, 0, charSequence);
    }

    public final boolean a(String str) {
        str.getClass();
        return this.D.matcher(str).find();
    }

    public final String c() {
        String strPattern = this.D.pattern();
        strPattern.getClass();
        return strPattern;
    }

    public final fm6 d(int i, String str) {
        Matcher matcherRegion = this.D.matcher(str).useAnchoringBounds(false).useTransparentBounds(true).region(i, str.length());
        if (matcherRegion.lookingAt()) {
            return new fm6(matcherRegion, str);
        }
        return null;
    }

    public final fm6 e(CharSequence charSequence) {
        charSequence.getClass();
        Matcher matcher = this.D.matcher(charSequence);
        matcher.getClass();
        if (matcher.matches()) {
            return new fm6(matcher, charSequence);
        }
        return null;
    }

    public final boolean f(CharSequence charSequence) {
        charSequence.getClass();
        return this.D.matcher(charSequence).matches();
    }

    public final String g(CharSequence charSequence, vd4 vd4Var) {
        charSequence.getClass();
        Matcher matcher = this.D.matcher(charSequence);
        matcher.getClass();
        int i = 0;
        fm6 fm6VarW = vec.w(matcher, 0, charSequence);
        if (fm6VarW == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, i, fm6VarW.b().D);
            sb.append((CharSequence) vd4Var.invoke(fm6VarW));
            i = fm6VarW.b().E + 1;
            fm6VarW = fm6VarW.c();
            if (i < length) {
            }
            return sb.toString();
        } while (fm6VarW != null);
        sb.append(charSequence, i, length);
        return sb.toString();
    }

    public final String h(CharSequence charSequence, String str) {
        charSequence.getClass();
        String strReplaceAll = this.D.matcher(charSequence).replaceAll(str);
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    public final String toString() {
        String string = this.D.toString();
        string.getClass();
        return string;
    }

    public zq8(String str) {
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this.D = patternCompile;
    }
}
