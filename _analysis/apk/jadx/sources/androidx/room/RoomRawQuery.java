package androidx.room;

import defpackage.c10;
import defpackage.fu2;
import defpackage.k29;
import defpackage.oab;
import defpackage.qa8;
import defpackage.vd4;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/room/RoomRawQuery;", "", "", "sql", "Lkotlin/Function1;", "Lk29;", "Loab;", "onBindStatement", "<init>", "(Ljava/lang/String;Lvd4;)V", "getBindingFunction", "()Lvd4;", "Ljava/lang/String;", "getSql", "()Ljava/lang/String;", "bindingFunction", "Lvd4;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RoomRawQuery {
    private final vd4 bindingFunction;
    private final String sql;

    public RoomRawQuery(String str, vd4 vd4Var) {
        str.getClass();
        vd4Var.getClass();
        this.sql = str;
        this.bindingFunction = new c10(vd4Var, (byte) 13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oab _init_$lambda$0(k29 k29Var) {
        k29Var.getClass();
        return oab.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oab bindingFunction$lambda$1(vd4 vd4Var, k29 k29Var) {
        k29Var.getClass();
        vd4Var.invoke(new BindOnlySQLiteStatement(k29Var));
        return oab.a;
    }

    public final vd4 getBindingFunction() {
        return this.bindingFunction;
    }

    public final String getSql() {
        return this.sql;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RoomRawQuery(String str) {
        this(str, null, 2, 0 == true ? 1 : 0);
        str.getClass();
    }

    public /* synthetic */ RoomRawQuery(String str, vd4 vd4Var, int i, fu2 fu2Var) {
        this(str, (i & 2) != 0 ? new qa8((byte) 24) : vd4Var);
    }
}
