package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m5b implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ neb E;
    public final /* synthetic */ odb F;
    public final /* synthetic */ h37 G;

    public /* synthetic */ m5b(neb nebVar, odb odbVar, h37 h37Var, byte b) {
        this.D = b;
        this.E = nebVar;
        this.F = odbVar;
        this.G = h37Var;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        Object tw8Var;
        Object tw8Var2;
        byte b = this.D;
        oab oabVar = oab.a;
        h37 h37Var = this.G;
        odb odbVar = this.F;
        neb nebVar = this.E;
        switch (b) {
            case 0:
                String str = odbVar.d;
                try {
                    ((y20) nebVar).a(str);
                    tw8Var = oabVar;
                } catch (Throwable th) {
                    tw8Var = new tw8(th);
                }
                h37Var.setValue(uw8.a(tw8Var) != null ? dl4.n("No se pudo abrir la web. Visita ", str, " desde otro dispositivo.") : null);
                break;
            default:
                String str2 = odbVar.d;
                try {
                    ((y20) nebVar).a(str2);
                    tw8Var2 = oabVar;
                } catch (Throwable th2) {
                    tw8Var2 = new tw8(th2);
                }
                h37Var.setValue(uw8.a(tw8Var2) != null ? dl4.n("No se pudo abrir la web. Usa un navegador para visitar ", str2, ".") : null);
                break;
        }
        return oabVar;
    }
}
