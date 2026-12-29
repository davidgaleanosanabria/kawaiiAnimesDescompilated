package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class we implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ge4 E;

    public /* synthetic */ we(ge4 ge4Var, byte b) {
        this.D = b;
        this.E = ge4Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        t39 t39Var;
        byte b = this.D;
        ge4 ge4Var = this.E;
        switch (b) {
            case 0:
                return gf.AlertDialogContent_4hvqGtA$lambda$0$0$2$0(i12.b, ge4Var, (ae2) obj, ((Integer) obj2).intValue());
            case 1:
                return gf.AlertDialogContent_4hvqGtA$lambda$0$0$0$0(i12.b, ge4Var, (ae2) obj, ((Integer) obj2).intValue());
            case 2:
                return v05.SurfaceIconToggleButton$lambda$1(ge4Var, (ae2) obj, ((Integer) obj2).intValue());
            case 3:
                return v05.SurfaceIconButton$lambda$1(ge4Var, (ae2) obj, ((Integer) obj2).intValue());
            case 4:
                return fu5.OnKoinScope$lambda$0(ge4Var, (ae2) obj, ((Integer) obj2).intValue());
            case 5:
                m39 m39Var = (m39) obj;
                List list = (List) ge4Var.invoke(m39Var, obj2);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Object obj3 = list.get(i);
                    if (obj3 != null && (t39Var = m39Var.E) != null && !t39Var.c(obj3)) {
                        throw new IllegalArgumentException(("item at index " + i + " can't be saved: " + obj3).toString());
                    }
                }
                if (list.isEmpty()) {
                    return null;
                }
                return new ArrayList(list);
            case 6:
                return vt6.DropdownMenuItemContent$lambda$2$0$0(ge4Var, (ae2) obj, ((Integer) obj2).intValue());
            case 7:
                return vt6.DropdownMenuItemContent$lambda$2$0$2(ge4Var, (ae2) obj, ((Integer) obj2).intValue());
            case 8:
                return vt6.DropdownMenuItemContent_58L0YLE$lambda$2$0$0$2(ge4Var, (ae2) obj, ((Integer) obj2).intValue());
            case 9:
                return s97.NavigationSuiteItem_zZmCHrY$lambda$4(ge4Var, (ae2) obj, ((Integer) obj2).intValue());
            case 10:
                return hz7.PanelTile_Iv8Zu3U$lambda$0(ge4Var, (ae2) obj, ((Integer) obj2).intValue());
            default:
                return kha.CommonDecorationBox$lambda$17(ge4Var, (ae2) obj, ((Integer) obj2).intValue());
        }
    }
}
