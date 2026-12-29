package com.darkdeveloper.kawaiianimes.db.composeapp;

import app.cash.sqldelight.db.AfterVersion;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.composeapp.KawaiiDatabaseImpl$Schema$migrate-zeHU3Mk$$inlined$sortedBy$1, reason: invalid class name */
/* JADX INFO: compiled from: Comparisons.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/composeapp/KawaiiDatabaseImpl$Schema$migrate-zeHU3Mk$$inlined$sortedBy$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 KawaiiDatabaseImpl.kt\ncom/darkdeveloper/kawaiianimes/db/composeapp/KawaiiDatabaseImpl$Schema\n*L\n1#1,325:1\n344#2:326\n*E\n"})
public final class KawaiiDatabaseImpl$Schema$migratezeHU3Mk$$inlined$sortedBy$1<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        AfterVersion it = (AfterVersion) t2;
        return ComparisonsKt.compareValues(Long.valueOf(((AfterVersion) t).getAfterVersion()), Long.valueOf(it.getAfterVersion()));
    }
}
