package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sg5 implements of7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ sg5(byte b) {
        this.a = b;
    }

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new wm3("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                pf7 pf7Var = (pf7) obj2;
                pf7Var.a(zh8.f, entry.getKey());
                pf7Var.a(zh8.g, entry.getValue());
                return;
            default:
                throw new wm3("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
