/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.local;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.local.MigrationCopyPolicy;
import com.darkdeveloper.kawaiianimes.data.local.RestoredRowsPolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u001a\u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cJ\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\t\u0010#\u001a\u00020\tH\u00c6\u0003J\t\u0010$\u001a\u00020\u000bH\u00c6\u0003JW\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010)\u001a\u00020*H\u00d6\u0081\u0004J\n\u0010+\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0011\u0010\u001d\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u000f\u00ca\u0001\f\b-\u0012\b\b.\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006,"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/local/MigrationTableSpec;", "", "name", "", "requiredColumns", "", "copyColumns", "identityColumns", "copyPolicy", "Lcom/darkdeveloper/kawaiianimes/data/local/MigrationCopyPolicy;", "restoredRowsPolicy", "Lcom/darkdeveloper/kawaiianimes/data/local/RestoredRowsPolicy;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/data/local/MigrationCopyPolicy;Lcom/darkdeveloper/kawaiianimes/data/local/RestoredRowsPolicy;)V", "getName", "()Ljava/lang/String;", "getRequiredColumns", "()Ljava/util/List;", "getCopyColumns", "getIdentityColumns", "getCopyPolicy", "()Lcom/darkdeveloper/kawaiianimes/data/local/MigrationCopyPolicy;", "getRestoredRowsPolicy", "()Lcom/darkdeveloper/kawaiianimes/data/local/RestoredRowsPolicy;", "copySql", "getCopySql", "copySqlForSourceColumns", "sourceColumns", "", "missingRestoredRowsSql", "getMissingRestoredRowsSql", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nDatabaseMigrationManifest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseMigrationManifest.kt\ncom/darkdeveloper/kawaiianimes/data/local/MigrationTableSpec\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,234:1\n1#2:235\n1945#3,3:236\n1945#3,3:239\n1945#3,3:242\n832#3:245\n862#3,2:246\n777#3:248\n873#3,2:249\n*S KotlinDebug\n*F\n+ 1 DatabaseMigrationManifest.kt\ncom/darkdeveloper/kawaiianimes/data/local/MigrationTableSpec\n*L\n28#1:236,3\n31#1:239,3\n34#1:242,3\n54#1:245\n54#1:246,2\n56#1:248\n56#1:249,2\n*E\n"})
public final class MigrationTableSpec {
    private final String name;
    private final List<String> requiredColumns;
    private final List<String> copyColumns;
    private final List<String> identityColumns;
    private final MigrationCopyPolicy copyPolicy;
    private final RestoredRowsPolicy restoredRowsPolicy;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public MigrationTableSpec(String name, List<String> requiredColumns, List<String> copyColumns, List<String> identityColumns, MigrationCopyPolicy copyPolicy, RestoredRowsPolicy restoredRowsPolicy) {
        boolean bl;
        boolean bl2;
        boolean bl3;
        String p0;
        Object $this$all$iv;
        Object object;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(requiredColumns, (String)"requiredColumns");
        Intrinsics.checkNotNullParameter(copyColumns, (String)"copyColumns");
        Intrinsics.checkNotNullParameter(identityColumns, (String)"identityColumns");
        Intrinsics.checkNotNullParameter((Object)((Object)copyPolicy), (String)"copyPolicy");
        Intrinsics.checkNotNullParameter((Object)((Object)restoredRowsPolicy), (String)"restoredRowsPolicy");
        this.name = name;
        this.requiredColumns = object;
        this.copyColumns = copyColumns;
        this.identityColumns = identityColumns;
        this.copyPolicy = copyPolicy;
        this.restoredRowsPolicy = restoredRowsPolicy;
        if (!(!((Collection)this.requiredColumns).isEmpty())) {
            object = this.name + " debe declarar sus columnas";
            throw new IllegalArgumentException(object.toString());
        }
        name = this.identityColumns;
        object = this.requiredColumns;
        if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) {
            $this$all$iv = $this$all$iv.iterator();
            while ($this$all$iv.hasNext()) {
                copyColumns = $this$all$iv.next();
                p0 = (String)((Object)copyColumns);
                if (object.contains(p0)) continue;
                bl3 = false;
                break;
            }
        } else {
            bl3 = true;
        }
        if (!bl3) {
            object = this.name + " contiene columnas de identidad que no est\u00e1n en requiredColumns";
            throw new IllegalArgumentException(object.toString());
        }
        $this$all$iv = this.copyColumns;
        object = this.requiredColumns;
        if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) {
            $this$all$iv = $this$all$iv.iterator();
            while ($this$all$iv.hasNext()) {
                p0 = $this$all$iv.next();
                if (object.contains(p0 = (String)p0)) continue;
                bl2 = false;
                break;
            }
        } else {
            bl2 = true;
        }
        if (!bl2) {
            object = this.name + " contiene columnas de copia que no est\u00e1n en requiredColumns";
            throw new IllegalArgumentException(object.toString());
        }
        $this$all$iv = this.identityColumns;
        object = this.copyColumns;
        if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) {
            Iterator iterator;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                void var3_3;
                p0 = iterator.next();
                p0 = p0;
                if (object.contains(var3_3)) continue;
                bl = false;
                break;
            }
        } else {
            bl = true;
        }
        if (!bl) {
            object = this.name + " debe copiar sus columnas de identidad";
            throw new IllegalArgumentException(object.toString());
        }
        if (!(this.restoredRowsPolicy == RestoredRowsPolicy.NOT_APPLICABLE || !((Collection)this.identityColumns).isEmpty())) {
            object = this.name + " necesita columnas de identidad para validar sus filas";
            throw new IllegalArgumentException(object.toString());
        }
    }

    public /* synthetic */ MigrationTableSpec(String string2, List list, List list2, List list3, MigrationCopyPolicy migrationCopyPolicy, RestoredRowsPolicy restoredRowsPolicy, int n) {
        list2 = list;
        list3 = CollectionsKt.emptyList();
        restoredRowsPolicy = RestoredRowsPolicy.NOT_APPLICABLE;
        this(string2, list, list2, list3, migrationCopyPolicy, restoredRowsPolicy);
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getRequiredColumns() {
        return this.requiredColumns;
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

    /*
     * WARNING - void declaration
     */
    private String getCopySql() {
        void var1_2;
        if (!(this.copyPolicy != MigrationCopyPolicy.DO_NOT_COPY)) {
            String string2 = this.name + " no debe copiarse";
            throw new IllegalStateException(string2.toString());
        }
        String columns = CollectionsKt.joinToString$default((Iterable)this.copyColumns, (CharSequence)", ", null, null, (int)0, null, null, (int)62, null);
        void v0 = var1_2;
        return "INSERT OR IGNORE INTO " + this.name + "(" + (String)v0 + ") SELECT " + (String)v0 + " FROM bk." + this.name;
    }

    /*
     * WARNING - void declaration
     */
    public final String copySqlForSourceColumns(Set<String> sourceColumns) {
        void $this$filterTo$iv$iv;
        Iterator $this$filterNotTo$iv$iv;
        Intrinsics.checkNotNullParameter(sourceColumns, (String)"sourceColumns");
        if (!(this.copyPolicy != MigrationCopyPolicy.DO_NOT_COPY)) {
            String string2 = this.name + " no debe copiarse";
            throw new IllegalStateException(string2.toString());
        }
        Iterable iterable = this.copyColumns;
        Iterable destination$iv$iv = new ArrayList();
        $this$filterNotTo$iv$iv = $this$filterNotTo$iv$iv.iterator();
        while ($this$filterNotTo$iv$iv.hasNext()) {
            Object element$iv$iv = $this$filterNotTo$iv$iv.next();
            String p0 = (String)element$iv$iv;
            if (sourceColumns.contains(p0)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Object missing = (List)destination$iv$iv;
        if (!missing.isEmpty()) {
            missing = "El respaldo de " + this.name + " no contiene columnas obligatorias: " + (List)missing;
            throw new IllegalStateException(missing.toString());
        }
        missing = this.requiredColumns;
        destination$iv$iv = missing;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            void var3_4;
            String p0 = (String)element$iv$iv;
            if (!sourceColumns.contains(var3_4)) continue;
            destination$iv$iv2.add(element$iv$iv);
        }
        String columns = CollectionsKt.joinToString$default((Iterable)((List)destination$iv$iv2), (CharSequence)", ", null, null, (int)0, null, null, (int)62, null);
        Iterable iterable2 = iterable;
        return "INSERT OR IGNORE INTO " + this.name + "(" + (String)((Object)iterable2) + ") SELECT " + (String)((Object)iterable2) + " FROM bk." + this.name;
    }

    /*
     * WARNING - void declaration
     */
    public final String getMissingRestoredRowsSql() {
        void var1_1;
        if (!(this.restoredRowsPolicy == RestoredRowsPolicy.SOURCE_ROWS_MUST_EXIST)) {
            throw new IllegalStateException("Check failed.");
        }
        String join = CollectionsKt.joinToString$default((Iterable)this.identityColumns, (CharSequence)" AND ", null, null, (int)0, null, MigrationTableSpec::_get_missingRestoredRowsSql_$lambda$0, (int)30, null);
        return StringsKt.trimIndent((String)("\n                SELECT COUNT(*)\n                FROM bk." + this.name + " AS source\n                WHERE NOT EXISTS (\n                    SELECT 1 FROM main." + this.name + " AS target WHERE " + (String)var1_1 + "\n                )\n            "));
    }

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

    /*
     * WARNING - void declaration
     */
    private static MigrationTableSpec copy(String name, List<String> requiredColumns, List<String> copyColumns, List<String> identityColumns, MigrationCopyPolicy copyPolicy, RestoredRowsPolicy restoredRowsPolicy) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(requiredColumns, (String)"requiredColumns");
        Intrinsics.checkNotNullParameter(copyColumns, (String)"copyColumns");
        Intrinsics.checkNotNullParameter(identityColumns, (String)"identityColumns");
        Intrinsics.checkNotNullParameter((Object)((Object)copyPolicy), (String)"copyPolicy");
        Intrinsics.checkNotNullParameter((Object)((Object)restoredRowsPolicy), (String)"restoredRowsPolicy");
        return new MigrationTableSpec(string2, (List<String>)var1_1, (List<String>)var2_2, (List<String>)var3_3, copyPolicy, restoredRowsPolicy);
    }

    private static /* synthetic */ MigrationTableSpec copy$default$7494d8a1(MigrationTableSpec object, String object2, List list, List list2, List object3, MigrationCopyPolicy enum_, RestoredRowsPolicy restoredRowsPolicy, int n) {
        if ((n & 1) != 0) {
            object2 = ((MigrationTableSpec)object).name;
        }
        if ((n & 2) != 0) {
            list = ((MigrationTableSpec)object).requiredColumns;
        }
        if ((n & 4) != 0) {
            list2 = ((MigrationTableSpec)object).copyColumns;
        }
        if ((n & 8) != 0) {
            object3 = ((MigrationTableSpec)object).identityColumns;
        }
        if ((n & 0x10) != 0) {
            enum_ = ((MigrationTableSpec)object).copyPolicy;
        }
        if ((n & 0x20) != 0) {
            restoredRowsPolicy = ((MigrationTableSpec)object).restoredRowsPolicy;
        }
        String string2 = object2;
        List<String> list3 = list;
        List<String> list4 = list2;
        List<String> list5 = object3;
        MigrationCopyPolicy migrationCopyPolicy = enum_;
        enum_ = restoredRowsPolicy;
        object3 = migrationCopyPolicy;
        list2 = list5;
        list = list4;
        object2 = list3;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)string2, (String)"name");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"requiredColumns");
        Intrinsics.checkNotNullParameter(list, (String)"copyColumns");
        Intrinsics.checkNotNullParameter(list2, (String)"identityColumns");
        Intrinsics.checkNotNullParameter(object3, (String)"copyPolicy");
        Intrinsics.checkNotNullParameter((Object)enum_, (String)"restoredRowsPolicy");
        return new MigrationTableSpec((String)object, (List<String>)object2, list, list2, (MigrationCopyPolicy)((Object)object3), (RestoredRowsPolicy)enum_);
    }

    public final String toString() {
        return "MigrationTableSpec(name=" + this.name + ", requiredColumns=" + this.requiredColumns + ", copyColumns=" + this.copyColumns + ", identityColumns=" + this.identityColumns + ", copyPolicy=" + this.copyPolicy + ", restoredRowsPolicy=" + this.restoredRowsPolicy + ")";
    }

    public final int hashCode() {
        int n = this.name.hashCode();
        n = n * 31 + ((Object)this.requiredColumns).hashCode();
        n = n * 31 + ((Object)this.copyColumns).hashCode();
        n = n * 31 + ((Object)this.identityColumns).hashCode();
        n = n * 31 + this.copyPolicy.hashCode();
        n = n * 31 + this.restoredRowsPolicy.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        MigrationTableSpec migrationTableSpec;
        if (this == other) {
            return true;
        }
        if (!(other instanceof MigrationTableSpec)) {
            return false;
        }
        migrationTableSpec = migrationTableSpec;
        if (!Intrinsics.areEqual((Object)this.name, (Object)migrationTableSpec.name)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.requiredColumns, migrationTableSpec.requiredColumns)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.copyColumns, migrationTableSpec.copyColumns)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.identityColumns, migrationTableSpec.identityColumns)) {
            return false;
        }
        if (this.copyPolicy != migrationTableSpec.copyPolicy) {
            return false;
        }
        return this.restoredRowsPolicy == migrationTableSpec.restoredRowsPolicy;
    }

    private static final CharSequence _get_missingRestoredRowsSql_$lambda$0(String it) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        String string3 = string2;
        return "target." + string3 + " = source." + string3;
    }
}

