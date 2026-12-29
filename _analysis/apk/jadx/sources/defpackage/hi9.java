package defpackage;

import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hi9 {
    public final ina a;
    public final bjb b;

    public hi9(ina inaVar, bjb bjbVar) {
        inaVar.getClass();
        bjbVar.getClass();
        this.a = inaVar;
        this.b = bjbVar;
    }

    public final bi9 a(bi9 bi9Var) {
        String str;
        this.b.getClass();
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        String string = uuidRandomUUID.toString();
        string.getClass();
        String lowerCase = y5a.A0(string, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (bi9Var == null || (str = bi9Var.b) == null) ? lowerCase : str;
        int i = bi9Var != null ? bi9Var.c + 1 : 0;
        this.a.getClass();
        return new bi9(i, lowerCase, str2, ina.a().b);
    }
}
