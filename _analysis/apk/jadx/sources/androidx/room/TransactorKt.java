package androidx.room;

import defpackage.ge4;
import defpackage.il2;
import defpackage.k29;
import defpackage.lha;
import defpackage.mj2;
import defpackage.oab;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005\u001aD\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006*\u00020\u00072(\u0010\f\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bH\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001aD\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006*\u00020\u00072(\u0010\f\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bH\u0086@¢\u0006\u0004\b\u000f\u0010\u000e\u001aD\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006*\u00020\u00072(\u0010\f\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bH\u0086@¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Landroidx/room/PooledConnection;", "", "sql", "Loab;", "execSQL", "(Landroidx/room/PooledConnection;Ljava/lang/String;Lmj2;)Ljava/lang/Object;", "R", "Landroidx/room/Transactor;", "Lkotlin/Function2;", "Landroidx/room/TransactionScope;", "Lmj2;", "", "block", "deferredTransaction", "(Landroidx/room/Transactor;Lge4;Lmj2;)Ljava/lang/Object;", "immediateTransaction", "exclusiveTransaction", "room-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TransactorKt {
    public static final <R> Object deferredTransaction(Transactor transactor, ge4 ge4Var, mj2 mj2Var) {
        return transactor.withTransaction(Transactor.SQLiteTransactionType.DEFERRED, ge4Var, mj2Var);
    }

    public static final <R> Object exclusiveTransaction(Transactor transactor, ge4 ge4Var, mj2 mj2Var) {
        return transactor.withTransaction(Transactor.SQLiteTransactionType.EXCLUSIVE, ge4Var, mj2Var);
    }

    public static final Object execSQL(PooledConnection pooledConnection, String str, mj2 mj2Var) {
        Object objUsePrepared = pooledConnection.usePrepared(str, new lha((byte) 27), mj2Var);
        return objUsePrepared == il2.D ? objUsePrepared : oab.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean execSQL$lambda$0(k29 k29Var) {
        k29Var.getClass();
        return k29Var.step();
    }

    public static final <R> Object immediateTransaction(Transactor transactor, ge4 ge4Var, mj2 mj2Var) {
        return transactor.withTransaction(Transactor.SQLiteTransactionType.IMMEDIATE, ge4Var, mj2Var);
    }
}
