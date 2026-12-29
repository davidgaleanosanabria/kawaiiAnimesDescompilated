package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import okio.Path;

/* JADX INFO: compiled from: RemoteProfileFrames.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/LocalProfileFrame.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fÊ\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/LocalProfileFrame;", "", "file", "Lokio/Path;", "effects", "", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect;", "<init>", "(Lokio/Path;Ljava/util/List;)V", "getFile", "()Lokio/Path;", "getEffects", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class LocalProfileFrame {
    private final Path file;
    private final List<RemoteFrameEffect> effects;

    @JvmField
    public static final int $stable = 8;

    private Path component1() {
        return this.file;
    }

    private List<RemoteFrameEffect> component2() {
        return this.effects;
    }

    private static LocalProfileFrame copy(Path file, List<RemoteFrameEffect> effects) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(effects, "effects");
        return new LocalProfileFrame(file, effects);
    }

    public final String toString() {
        return "LocalProfileFrame(file=" + this.file + ", effects=" + this.effects + ")";
    }

    public final int hashCode() {
        return (this.file.hashCode() * 31) + this.effects.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalProfileFrame)) {
            return false;
        }
        LocalProfileFrame localProfileFrame = (LocalProfileFrame) other;
        return Intrinsics.areEqual(this.file, localProfileFrame.file) && Intrinsics.areEqual(this.effects, localProfileFrame.effects);
    }

    public LocalProfileFrame(Path file, List<RemoteFrameEffect> list) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(list, "effects");
        this.file = file;
        this.effects = list;
    }

    public final Path getFile() {
        return this.file;
    }

    public final List<RemoteFrameEffect> getEffects() {
        return this.effects;
    }

    private static /* synthetic */ LocalProfileFrame copy$default$31412e22(LocalProfileFrame localProfileFrame, Path path, List list, int i) {
        if ((i & 1) != 0) {
            path = localProfileFrame.file;
        }
        if ((i & 2) != 0) {
            list = localProfileFrame.effects;
        }
        Path path2 = path;
        List list2 = list;
        Intrinsics.checkNotNullParameter(path2, "file");
        Intrinsics.checkNotNullParameter(list2, "effects");
        return new LocalProfileFrame(path2, list2);
    }
}
