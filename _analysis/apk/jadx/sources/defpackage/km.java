package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class km {
    public final t43 a;
    public final ji5 b;
    public final dj9 c;

    public km(t43 t43Var, ji5 ji5Var, dj9 dj9Var) {
        t43Var.getClass();
        ji5Var.getClass();
        dj9Var.getClass();
        this.a = t43Var;
        this.b = ji5Var;
        this.c = dj9Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static y43 a(String str, boolean z) {
        x43 x43VarY = y43.y();
        x43VarY.getClass();
        int iHashCode = str.hashCode();
        z43 z43Var = z43.DEVELOPER_CONSENT_TYPE_CUSTOM;
        z43 z43Var2 = z43.DEVELOPER_CONSENT_TYPE_NON_BEHAVIORAL;
        switch (iHashCode) {
            case -1998919769:
                if (!str.equals("user.nonbehavioral")) {
                    z43Var2 = z43Var;
                }
                break;
            case -1078801183:
                z43Var2 = !str.equals("pipl.consent") ? z43Var : z43.DEVELOPER_CONSENT_TYPE_PIPL_CONSENT;
                break;
            case -5454905:
                if (!str.equals("user.nonBehavioral")) {
                    z43Var2 = z43Var;
                }
                break;
            case 194451659:
                z43Var2 = !str.equals("gdpr.consent") ? z43Var : z43.DEVELOPER_CONSENT_TYPE_GDPR_CONSENT;
                break;
            case 519433140:
                z43Var2 = !str.equals("privacy.consent") ? z43Var : z43.DEVELOPER_CONSENT_TYPE_PRIVACY_CONSENT;
                break;
            case 2033752033:
                z43Var2 = !str.equals("privacy.useroveragelimit") ? z43Var : z43.DEVELOPER_CONSENT_TYPE_USER_OVER_AGE_LIMIT;
                break;
            default:
                z43Var2 = z43Var;
                break;
        }
        x43VarY.d();
        ((y43) x43VarY.E).A(z43Var2);
        if (((y43) x43VarY.E).x() == z43Var) {
            x43VarY.d();
            ((y43) x43VarY.E).z(str);
        }
        w43 w43VarB = b(Boolean.valueOf(z));
        x43VarY.d();
        ((y43) x43VarY.E).B(w43VarB);
        return (y43) x43VarY.b();
    }

    public static w43 b(Boolean bool) {
        if (vc5.c(bool, Boolean.TRUE)) {
            return w43.DEVELOPER_CONSENT_CHOICE_TRUE;
        }
        return vc5.c(bool, Boolean.FALSE) ? w43.DEVELOPER_CONSENT_CHOICE_FALSE : w43.DEVELOPER_CONSENT_CHOICE_UNSPECIFIED;
    }
}
