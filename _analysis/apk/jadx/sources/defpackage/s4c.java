package defpackage;

import java.util.Calendar;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class s4c extends oz1 {
    public final r4c F;

    public s4c(v2c v2cVar, int i, r4c r4cVar) {
        super(v2cVar, i);
        this.F = r4cVar;
        StringBuilder sb = new StringBuilder("%");
        v2cVar.d(sb);
        sb.append(true != v2cVar.c() ? 't' : 'T');
        sb.append(r4cVar.D);
    }

    @Override // defpackage.oz1
    public final void K(s2c s2cVar, Object obj) {
        char c = this.F.D;
        v2c v2cVar = (v2c) this.E;
        StringBuilder sb = (StringBuilder) s2cVar.g;
        if (!(obj instanceof Date) && !(obj instanceof Calendar) && !(obj instanceof Long)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(c).length() + 2);
            sb2.append("%t");
            sb2.append(c);
            s2c.f(sb, obj, sb2.toString());
            return;
        }
        StringBuilder sb3 = new StringBuilder("%");
        v2cVar.d(sb3);
        sb3.append(true != v2cVar.c() ? 't' : 'T');
        sb3.append(c);
        sb.append(String.format(a3c.a, sb3.toString(), obj));
    }
}
