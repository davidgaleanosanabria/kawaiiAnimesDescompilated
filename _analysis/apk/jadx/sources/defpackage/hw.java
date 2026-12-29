package defpackage;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hw implements je4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ Object E;

    public /* synthetic */ hw(Object obj, byte b) {
        this.D = b;
        this.E = obj;
    }

    @Override // defpackage.je4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.D;
        Object obj5 = this.E;
        switch (b) {
            case 0:
                iw iwVar = (iw) obj5;
                i8b i8bVarB = ((pa4) iwVar.H).b((oa4) obj, (lb4) obj2, ((fb4) obj3).a, ((gb4) obj4).a);
                if (i8bVarB instanceof h8b) {
                    Object obj6 = ((h8b) i8bVarB).D;
                    obj6.getClass();
                    return (Typeface) obj6;
                }
                b68 b68Var = new b68(i8bVarB, iwVar.O);
                iwVar.O = b68Var;
                Object obj7 = b68Var.E;
                obj7.getClass();
                return (Typeface) obj7;
            case 1:
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                sQLiteQuery.getClass();
                ((d9a) obj5).bindTo(new cd4(sQLiteQuery));
                return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
            case 2:
                return o06.item$lambda$3((o82) obj5, (r06) obj, ((Integer) obj2).intValue(), (ae2) obj3, ((Integer) obj4).intValue());
            default:
                return s46.item$lambda$2((ie4) obj5, (x16) obj, ((Integer) obj2).intValue(), (ae2) obj3, ((Integer) obj4).intValue());
        }
    }
}
