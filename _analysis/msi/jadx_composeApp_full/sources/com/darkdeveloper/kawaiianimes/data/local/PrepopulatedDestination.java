package com.darkdeveloper.kawaiianimes.data.local;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverFactory.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/PrepopulatedDestination.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/local/PrepopulatedDestination;", "", "file", "Ljava/io/File;", "useAndroidKey", "", "<init>", "(Ljava/io/File;Z)V", "getFile", "()Ljava/io/File;", "getUseAndroidKey", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp"})
final /* data */ class PrepopulatedDestination {
    private final File file;
    private final boolean useAndroidKey;

    private File component1() {
        return this.file;
    }

    private boolean component2() {
        return this.useAndroidKey;
    }

    private static PrepopulatedDestination copy(File file, boolean useAndroidKey) {
        Intrinsics.checkNotNullParameter(file, "file");
        return new PrepopulatedDestination(file, useAndroidKey);
    }

    public final String toString() {
        return "PrepopulatedDestination(file=" + this.file + ", useAndroidKey=" + this.useAndroidKey + ")";
    }

    public final int hashCode() {
        return (this.file.hashCode() * 31) + Boolean.hashCode(this.useAndroidKey);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepopulatedDestination)) {
            return false;
        }
        PrepopulatedDestination prepopulatedDestination = (PrepopulatedDestination) other;
        return Intrinsics.areEqual(this.file, prepopulatedDestination.file) && this.useAndroidKey == prepopulatedDestination.useAndroidKey;
    }

    private PrepopulatedDestination(File file, boolean useAndroidKey) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.useAndroidKey = useAndroidKey;
    }

    private File getFile() {
        return this.file;
    }

    private boolean getUseAndroidKey() {
        return this.useAndroidKey;
    }

    private static /* synthetic */ PrepopulatedDestination copy$default$6b30d10b(PrepopulatedDestination prepopulatedDestination, File file, boolean z, int i) {
        if ((i & 1) != 0) {
            file = prepopulatedDestination.file;
        }
        if ((i & 2) != 0) {
            z = prepopulatedDestination.useAndroidKey;
        }
        File file2 = file;
        Intrinsics.checkNotNullParameter(file2, "file");
        return new PrepopulatedDestination(file2, z);
    }
}
