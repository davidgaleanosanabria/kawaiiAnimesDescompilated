/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.local;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/local/PrepopulatedDestination;", "", "file", "Ljava/io/File;", "useAndroidKey", "", "<init>", "(Ljava/io/File;Z)V", "getFile", "()Ljava/io/File;", "getUseAndroidKey", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp"})
final class PrepopulatedDestination {
    private final File file;
    private final boolean useAndroidKey;

    /*
     * WARNING - void declaration
     */
    private PrepopulatedDestination(File file, boolean useAndroidKey) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)file, (String)"file");
        this.file = var1_1;
        this.useAndroidKey = var2_2;
    }

    private File getFile() {
        return this.file;
    }

    private boolean getUseAndroidKey() {
        return this.useAndroidKey;
    }

    private File component1() {
        return this.file;
    }

    private boolean component2() {
        return this.useAndroidKey;
    }

    /*
     * WARNING - void declaration
     */
    private static PrepopulatedDestination copy(File file, boolean useAndroidKey) {
        void var1_1;
        File file2;
        Intrinsics.checkNotNullParameter((Object)file, (String)"file");
        return new PrepopulatedDestination(file2, (boolean)var1_1);
    }

    private static /* synthetic */ PrepopulatedDestination copy$default$6b30d10b(PrepopulatedDestination object, File file, boolean bl, int n) {
        if ((n & 1) != 0) {
            file = ((PrepopulatedDestination)object).file;
        }
        if ((n & 2) != 0) {
            bl = ((PrepopulatedDestination)object).useAndroidKey;
        }
        boolean bl2 = bl;
        object = file;
        Intrinsics.checkNotNullParameter((Object)object, (String)"file");
        return new PrepopulatedDestination((File)object, bl2);
    }

    public final String toString() {
        return "PrepopulatedDestination(file=" + this.file + ", useAndroidKey=" + this.useAndroidKey + ")";
    }

    public final int hashCode() {
        int n = this.file.hashCode();
        n = n * 31 + Boolean.hashCode(this.useAndroidKey);
        return n;
    }

    public final boolean equals(Object other) {
        PrepopulatedDestination prepopulatedDestination;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepopulatedDestination)) {
            return false;
        }
        prepopulatedDestination = prepopulatedDestination;
        if (!Intrinsics.areEqual((Object)this.file, (Object)prepopulatedDestination.file)) {
            return false;
        }
        return this.useAndroidKey == prepopulatedDestination.useAndroidKey;
    }
}

