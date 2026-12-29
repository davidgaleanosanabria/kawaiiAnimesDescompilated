package androidx.room.util;

import defpackage.di6;
import defpackage.ij0;
import defpackage.vd4;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"androidx/room/util/RelationUtil__RelationUtilKt", "androidx/room/util/RelationUtil__RelationUtil_androidKt"}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class RelationUtil {
    public static final int MAX_BIND_PARAMETER_CNT = 999;

    public static final <K, V> void recursiveFetchArrayMap(ij0 ij0Var, boolean z, vd4 vd4Var) {
        RelationUtil__RelationUtil_androidKt.recursiveFetchArrayMap(ij0Var, z, vd4Var);
    }

    public static final <K, V> void recursiveFetchHashMap(HashMap<K, V> map, boolean z, vd4 vd4Var) {
        RelationUtil__RelationUtil_androidKt.recursiveFetchHashMap(map, z, vd4Var);
    }

    public static final <V> void recursiveFetchLongSparseArray(di6 di6Var, boolean z, vd4 vd4Var) {
        RelationUtil__RelationUtilKt.recursiveFetchLongSparseArray(di6Var, z, vd4Var);
    }

    public static final <K, V> void recursiveFetchMap(Map<K, V> map, boolean z, vd4 vd4Var) {
        RelationUtil__RelationUtilKt.recursiveFetchMap(map, z, vd4Var);
    }
}
