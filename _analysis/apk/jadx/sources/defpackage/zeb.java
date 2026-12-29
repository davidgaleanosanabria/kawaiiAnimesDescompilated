package defpackage;

import com.darkdeveloper.kawaiianimes.db.UserDataQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zeb implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ int F;
    public final /* synthetic */ int G;
    public final /* synthetic */ Object H;

    public /* synthetic */ zeb(yz6 yz6Var, tg1 tg1Var, int i, int i2) {
        this.D = (byte) 5;
        this.E = yz6Var;
        this.H = tg1Var;
        this.F = i;
        this.G = i2;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        int i = this.G;
        int i2 = this.F;
        Object obj2 = this.H;
        Object obj3 = this.E;
        switch (b) {
            case 0:
                return UserDataQueries.deleteAnimeProgressBefore$lambda$0((UserDataQueries) obj3, i2, i, (String) obj2, (nz9) obj);
            case 1:
                return UserDataQueries.insertWatching$lambda$0((UserDataQueries) obj3, i2, i, (String) obj2, (nz9) obj);
            case 2:
                return UserDataQueries.insertWatchLater$lambda$0((UserDataQueries) obj3, i2, i, (String) obj2, (nz9) obj);
            case 3:
                return UserDataQueries.insertFavorite$lambda$0((UserDataQueries) obj3, i2, i, (String) obj2, (nz9) obj);
            case 4:
                return UserDataQueries.insertView$lambda$0((UserDataQueries) obj3, i2, i, (String) obj2, (nz9) obj);
            default:
                ((yz6) obj3).h((tg1) obj2, i2, i, ((Integer) obj).intValue());
                return oab.a;
        }
    }

    public /* synthetic */ zeb(UserDataQueries userDataQueries, int i, int i2, String str, byte b) {
        this.D = b;
        this.E = userDataQueries;
        this.F = i;
        this.G = i2;
        this.H = str;
    }
}
