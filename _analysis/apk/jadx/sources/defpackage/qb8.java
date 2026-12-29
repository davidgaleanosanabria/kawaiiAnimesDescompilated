package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qb8 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ f35 E;
    public final /* synthetic */ long F;
    public final /* synthetic */ String G;

    public /* synthetic */ qb8(f35 f35Var, long j, String str, byte b) {
        this.D = b;
        this.E = f35Var;
        this.F = j;
        this.G = str;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return lc8.DesktopProfileAction_T042LqI$lambda$0(this.E, this.F, this.G, (h12) obj, (ae2) obj2, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj3).intValue();
                return u0b.TvHeaderActionButton_FNF3uiM$lambda$0(this.E, this.F, this.G, (l71) obj, (ae2) obj2, iIntValue2);
            case 2:
                int iIntValue3 = ((Integer) obj3).intValue();
                f35 f35Var = this.E;
                long j = this.F;
                return u0b.ActionIconButton_T042LqI$lambda$1(f35Var, this.G, j, (l71) obj, (ae2) obj2, iIntValue3);
            case 3:
                int iIntValue4 = ((Integer) obj3).intValue();
                f35 f35Var2 = this.E;
                long j2 = this.F;
                return f4b.TvLabelButton_V_9fs2A$lambda$6(f35Var2, this.G, j2, (l71) obj, (ae2) obj2, iIntValue4);
            default:
                int iIntValue5 = ((Integer) obj3).intValue();
                f35 f35Var3 = this.E;
                long j3 = this.F;
                return j5b.TvIconButton$lambda$5(f35Var3, this.G, j3, (l71) obj, (ae2) obj2, iIntValue5);
        }
    }

    public /* synthetic */ qb8(f35 f35Var, String str, long j, byte b) {
        this.D = b;
        this.E = f35Var;
        this.G = str;
        this.F = j;
    }
}
