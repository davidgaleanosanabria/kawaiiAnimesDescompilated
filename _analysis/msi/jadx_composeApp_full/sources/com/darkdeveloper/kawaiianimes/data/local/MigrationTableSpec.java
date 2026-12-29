package com.darkdeveloper.kawaiianimes.data.local;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DatabaseMigrationManifest.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/MigrationTableSpec.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u001a\u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003JW\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0011\u0010\u001d\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000fÊ\u0001\f\b-\u0012\b\b.\u0012\u0004\b\u0003\u0010\u0002¨\u0006,"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/local/MigrationTableSpec;", "", "name", "", "requiredColumns", "", "copyColumns", "identityColumns", "copyPolicy", "Lcom/darkdeveloper/kawaiianimes/data/local/MigrationCopyPolicy;", "restoredRowsPolicy", "Lcom/darkdeveloper/kawaiianimes/data/local/RestoredRowsPolicy;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/data/local/MigrationCopyPolicy;Lcom/darkdeveloper/kawaiianimes/data/local/RestoredRowsPolicy;)V", "getName", "()Ljava/lang/String;", "getRequiredColumns", "()Ljava/util/List;", "getCopyColumns", "getIdentityColumns", "getCopyPolicy", "()Lcom/darkdeveloper/kawaiianimes/data/local/MigrationCopyPolicy;", "getRestoredRowsPolicy", "()Lcom/darkdeveloper/kawaiianimes/data/local/RestoredRowsPolicy;", "copySql", "getCopySql", "copySqlForSourceColumns", "sourceColumns", "", "missingRestoredRowsSql", "getMissingRestoredRowsSql", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDatabaseMigrationManifest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseMigrationManifest.kt\ncom/darkdeveloper/kawaiianimes/data/local/MigrationTableSpec\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,234:1\n1#2:235\n1945#3,3:236\n1945#3,3:239\n1945#3,3:242\n832#3:245\n862#3,2:246\n777#3:248\n873#3,2:249\n*S KotlinDebug\n*F\n+ 1 DatabaseMigrationManifest.kt\ncom/darkdeveloper/kawaiianimes/data/local/MigrationTableSpec\n*L\n28#1:236,3\n31#1:239,3\n34#1:242,3\n54#1:245\n54#1:246,2\n56#1:248\n56#1:249,2\n*E\n"})
public final /* data */ class MigrationTableSpec {
    private final String name;
    private final List<String> requiredColumns;
    private final List<String> copyColumns;
    private final List<String> identityColumns;
    private final MigrationCopyPolicy copyPolicy;
    private final RestoredRowsPolicy restoredRowsPolicy;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.name;
    }

    private List<String> component2() {
        return this.requiredColumns;
    }

    private List<String> component3() {
        return this.copyColumns;
    }

    private List<String> component4() {
        return this.identityColumns;
    }

    private MigrationCopyPolicy component5() {
        return this.copyPolicy;
    }

    private RestoredRowsPolicy component6() {
        return this.restoredRowsPolicy;
    }

    private static MigrationTableSpec copy(String name, List<String> requiredColumns, List<String> copyColumns, List<String> identityColumns, MigrationCopyPolicy copyPolicy, RestoredRowsPolicy restoredRowsPolicy) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(requiredColumns, "requiredColumns");
        Intrinsics.checkNotNullParameter(copyColumns, "copyColumns");
        Intrinsics.checkNotNullParameter(identityColumns, "identityColumns");
        Intrinsics.checkNotNullParameter(copyPolicy, "copyPolicy");
        Intrinsics.checkNotNullParameter(restoredRowsPolicy, "restoredRowsPolicy");
        return new MigrationTableSpec(name, requiredColumns, copyColumns, identityColumns, copyPolicy, restoredRowsPolicy);
    }

    public final String toString() {
        return "MigrationTableSpec(name=" + this.name + ", requiredColumns=" + this.requiredColumns + ", copyColumns=" + this.copyColumns + ", identityColumns=" + this.identityColumns + ", copyPolicy=" + this.copyPolicy + ", restoredRowsPolicy=" + this.restoredRowsPolicy + ")";
    }

    public final int hashCode() {
        return (((((((((this.name.hashCode() * 31) + this.requiredColumns.hashCode()) * 31) + this.copyColumns.hashCode()) * 31) + this.identityColumns.hashCode()) * 31) + this.copyPolicy.hashCode()) * 31) + this.restoredRowsPolicy.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MigrationTableSpec)) {
            return false;
        }
        MigrationTableSpec migrationTableSpec = (MigrationTableSpec) other;
        return Intrinsics.areEqual(this.name, migrationTableSpec.name) && Intrinsics.areEqual(this.requiredColumns, migrationTableSpec.requiredColumns) && Intrinsics.areEqual(this.copyColumns, migrationTableSpec.copyColumns) && Intrinsics.areEqual(this.identityColumns, migrationTableSpec.identityColumns) && this.copyPolicy == migrationTableSpec.copyPolicy && this.restoredRowsPolicy == migrationTableSpec.restoredRowsPolicy;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x01c6  */
    public MigrationTableSpec(String name, List<String> list, List<String> list2, List<String> list3, MigrationCopyPolicy copyPolicy, RestoredRowsPolicy restoredRowsPolicy) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(list, "requiredColumns");
        Intrinsics.checkNotNullParameter(list2, "copyColumns");
        Intrinsics.checkNotNullParameter(list3, "identityColumns");
        Intrinsics.checkNotNullParameter(copyPolicy, "copyPolicy");
        Intrinsics.checkNotNullParameter(restoredRowsPolicy, "restoredRowsPolicy");
        this.name = name;
        this.requiredColumns = list;
        this.copyColumns = list2;
        this.identityColumns = list3;
        this.copyPolicy = copyPolicy;
        this.restoredRowsPolicy = restoredRowsPolicy;
        if (!(!this.requiredColumns.isEmpty())) {
            throw new IllegalArgumentException((this.name + " debe declarar sus columnas").toString());
        }
        Iterable $this$all$iv = this.identityColumns;
        List<String> list4 = this.requiredColumns;
        if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
            Iterator it = $this$all$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                String p0 = (String) it.next();
                if (!list4.contains(p0)) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
            break;
        }
        if (!z) {
            throw new IllegalArgumentException((this.name + " contiene columnas de identidad que no están en requiredColumns").toString());
        }
        Iterable $this$all$iv2 = this.copyColumns;
        List<String> list5 = this.requiredColumns;
        if (!($this$all$iv2 instanceof Collection) || !((Collection) $this$all$iv2).isEmpty()) {
            Iterator it2 = $this$all$iv2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = true;
                    break;
                }
                String p1 = (String) it2.next();
                if (!list5.contains(p1)) {
                    z2 = false;
                    break;
                }
            }
        } else {
            z2 = true;
            break;
        }
        if (!z2) {
            throw new IllegalArgumentException((this.name + " contiene columnas de copia que no están en requiredColumns").toString());
        }
        Iterable $this$all$iv3 = this.identityColumns;
        List<String> list6 = this.copyColumns;
        if (!($this$all$iv3 instanceof Collection) || !((Collection) $this$all$iv3).isEmpty()) {
            Iterator it3 = $this$all$iv3.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z3 = true;
                    break;
                }
                String p2 = (String) it3.next();
                if (!list6.contains(p2)) {
                    z3 = false;
                    break;
                }
            }
        } else {
            z3 = true;
            break;
        }
        if (!z3) {
            throw new IllegalArgumentException((this.name + " debe copiar sus columnas de identidad").toString());
        }
        if (this.restoredRowsPolicy == RestoredRowsPolicy.NOT_APPLICABLE) {
            z4 = true;
        } else {
            if (!this.identityColumns.isEmpty()) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        if (!z4) {
            throw new IllegalArgumentException((this.name + " necesita columnas de identidad para validar sus filas").toString());
        }
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getRequiredColumns() {
        return this.requiredColumns;
    }

    public /* synthetic */ MigrationTableSpec(String str, List list, List list2, List list3, MigrationCopyPolicy migrationCopyPolicy, RestoredRowsPolicy restoredRowsPolicy, int i) {
        this(str, list, list, CollectionsKt.emptyList(), migrationCopyPolicy, RestoredRowsPolicy.NOT_APPLICABLE);
    }

    private List<String> getCopyColumns() {
        return this.copyColumns;
    }

    private List<String> getIdentityColumns() {
        return this.identityColumns;
    }

    public final MigrationCopyPolicy getCopyPolicy() {
        return this.copyPolicy;
    }

    public final RestoredRowsPolicy getRestoredRowsPolicy() {
        return this.restoredRowsPolicy;
    }

    private String getCopySql() {
        if (!(this.copyPolicy != MigrationCopyPolicy.DO_NOT_COPY)) {
            throw new IllegalStateException((this.name + " no debe copiarse").toString());
        }
        String columns = CollectionsKt.joinToString$default(this.copyColumns, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        return "INSERT OR IGNORE INTO " + this.name + "(" + columns + ") SELECT " + columns + " FROM bk." + this.name;
    }

    public final String copySqlForSourceColumns(Set<String> sourceColumns) {
        Intrinsics.checkNotNullParameter(sourceColumns, "sourceColumns");
        if (!(this.copyPolicy != MigrationCopyPolicy.DO_NOT_COPY)) {
            throw new IllegalStateException((this.name + " no debe copiarse").toString());
        }
        Iterable $this$filterNotTo$iv$iv = this.copyColumns;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
            String p0 = (String) element$iv$iv;
            if (!sourceColumns.contains(p0)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List missing = (List) destination$iv$iv;
        if (!missing.isEmpty()) {
            throw new IllegalStateException(("El respaldo de " + this.name + " no contiene columnas obligatorias: " + missing).toString());
        }
        Iterable $this$filterTo$iv$iv = this.requiredColumns;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterTo$iv$iv) {
            String p1 = (String) element$iv$iv2;
            if (sourceColumns.contains(p1)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        String columns = CollectionsKt.joinToString$default((List) destination$iv$iv2, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        return "INSERT OR IGNORE INTO " + this.name + "(" + columns + ") SELECT " + columns + " FROM bk." + this.name;
    }

    public final String getMissingRestoredRowsSql() {
        if (!(this.restoredRowsPolicy == RestoredRowsPolicy.SOURCE_ROWS_MUST_EXIST)) {
            throw new IllegalStateException("Check failed.");
        }
        String join = CollectionsKt.joinToString$default(this.identityColumns, " AND ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, MigrationTableSpec::_get_missingRestoredRowsSql_$lambda$0, 30, (Object) null);
        return StringsKt.trimIndent("\n                SELECT COUNT(*)\n                FROM bk." + this.name + " AS source\n                WHERE NOT EXISTS (\n                    SELECT 1 FROM main." + this.name + " AS target WHERE " + join + "\n                )\n            ");
    }

    private static final CharSequence _get_missingRestoredRowsSql_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "target." + it + " = source." + it;
    }

    private static /* synthetic */ MigrationTableSpec copy$default$7494d8a1(MigrationTableSpec migrationTableSpec, String str, List list, List list2, List list3, MigrationCopyPolicy migrationCopyPolicy, RestoredRowsPolicy restoredRowsPolicy, int i) {
        if ((i & 1) != 0) {
            str = migrationTableSpec.name;
        }
        if ((i & 2) != 0) {
            list = migrationTableSpec.requiredColumns;
        }
        if ((i & 4) != 0) {
            list2 = migrationTableSpec.copyColumns;
        }
        if ((i & 8) != 0) {
            list3 = migrationTableSpec.identityColumns;
        }
        if ((i & 16) != 0) {
            migrationCopyPolicy = migrationTableSpec.copyPolicy;
        }
        if ((i & 32) != 0) {
            restoredRowsPolicy = migrationTableSpec.restoredRowsPolicy;
        }
        String str2 = str;
        List list4 = list;
        List list5 = list2;
        List list6 = list3;
        MigrationCopyPolicy migrationCopyPolicy2 = migrationCopyPolicy;
        RestoredRowsPolicy restoredRowsPolicy2 = restoredRowsPolicy;
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(list4, "requiredColumns");
        Intrinsics.checkNotNullParameter(list5, "copyColumns");
        Intrinsics.checkNotNullParameter(list6, "identityColumns");
        Intrinsics.checkNotNullParameter(migrationCopyPolicy2, "copyPolicy");
        Intrinsics.checkNotNullParameter(restoredRowsPolicy2, "restoredRowsPolicy");
        return new MigrationTableSpec(str2, list4, list5, list6, migrationCopyPolicy2, restoredRowsPolicy2);
    }
}
