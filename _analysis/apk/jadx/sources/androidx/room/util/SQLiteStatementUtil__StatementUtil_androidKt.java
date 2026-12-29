package androidx.room.util;

import android.os.Build;
import com.unity3d.ads.metadata.MediationMetaData;
import defpackage.k29;
import defpackage.ll7;
import defpackage.y5a;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\b"}, d2 = {"Lk29;", "", MediationMetaData.KEY_NAME, "", "columnIndexOf", "(Lk29;Ljava/lang/String;)I", "findColumnIndexBySuffix$SQLiteStatementUtil__StatementUtil_androidKt", "findColumnIndexBySuffix", "room-runtime_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/room/util/SQLiteStatementUtil")
final /* synthetic */ class SQLiteStatementUtil__StatementUtil_androidKt {
    public static final int columnIndexOf(k29 k29Var, String str) {
        k29Var.getClass();
        str.getClass();
        int iColumnIndexOfCommon = SQLiteStatementUtil.columnIndexOfCommon(k29Var, str);
        if (iColumnIndexOfCommon >= 0) {
            return iColumnIndexOfCommon;
        }
        int iColumnIndexOfCommon2 = SQLiteStatementUtil.columnIndexOfCommon(k29Var, "`" + str + '`');
        return iColumnIndexOfCommon2 >= 0 ? iColumnIndexOfCommon2 : findColumnIndexBySuffix$SQLiteStatementUtil__StatementUtil_androidKt(k29Var, str);
    }

    private static final int findColumnIndexBySuffix$SQLiteStatementUtil__StatementUtil_androidKt(k29 k29Var, String str) {
        if (Build.VERSION.SDK_INT > 25 || str.length() == 0) {
            return -1;
        }
        int columnCount = k29Var.getColumnCount();
        String strConcat = ".".concat(str);
        String strO = ll7.o(".", str, '`');
        for (int i = 0; i < columnCount; i++) {
            String columnName = k29Var.getColumnName(i);
            if (columnName.length() >= str.length() + 2 && (y5a.t0(columnName, strConcat, false) || (columnName.charAt(0) == '`' && y5a.t0(columnName, strO, false)))) {
                return i;
            }
        }
        return -1;
    }
}
