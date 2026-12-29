/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  okio.Path
 */
package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameEffect;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import okio.Path;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00ca\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/LocalProfileFrame;", "", "file", "Lokio/Path;", "effects", "", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect;", "<init>", "(Lokio/Path;Ljava/util/List;)V", "getFile", "()Lokio/Path;", "getEffects", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class LocalProfileFrame {
    private final Path file;
    private final List<RemoteFrameEffect> effects;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public LocalProfileFrame(Path file, List<RemoteFrameEffect> effects) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)file, (String)"file");
        Intrinsics.checkNotNullParameter(effects, (String)"effects");
        this.file = var1_1;
        this.effects = var2_2;
    }

    public final Path getFile() {
        return this.file;
    }

    public final List<RemoteFrameEffect> getEffects() {
        return this.effects;
    }

    private Path component1() {
        return this.file;
    }

    private List<RemoteFrameEffect> component2() {
        return this.effects;
    }

    /*
     * WARNING - void declaration
     */
    private static LocalProfileFrame copy(Path file, List<RemoteFrameEffect> effects) {
        void var1_1;
        Path path;
        Intrinsics.checkNotNullParameter((Object)file, (String)"file");
        Intrinsics.checkNotNullParameter(effects, (String)"effects");
        return new LocalProfileFrame(path, (List<RemoteFrameEffect>)var1_1);
    }

    private static /* synthetic */ LocalProfileFrame copy$default$31412e22(LocalProfileFrame localProfileFrame, Path object, List list, int n) {
        if ((n & 1) != 0) {
            object = localProfileFrame.file;
        }
        if ((n & 2) != 0) {
            list = localProfileFrame.effects;
        }
        Path path = object;
        object = list;
        localProfileFrame = path;
        Intrinsics.checkNotNullParameter((Object)path, (String)"file");
        Intrinsics.checkNotNullParameter((Object)object, (String)"effects");
        return new LocalProfileFrame((Path)localProfileFrame, (List<RemoteFrameEffect>)object);
    }

    public final String toString() {
        return "LocalProfileFrame(file=" + this.file + ", effects=" + this.effects + ")";
    }

    public final int hashCode() {
        int n = this.file.hashCode();
        n = n * 31 + ((Object)this.effects).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        LocalProfileFrame localProfileFrame;
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalProfileFrame)) {
            return false;
        }
        localProfileFrame = localProfileFrame;
        if (!Intrinsics.areEqual((Object)this.file, (Object)localProfileFrame.file)) {
            return false;
        }
        return Intrinsics.areEqual(this.effects, localProfileFrame.effects);
    }
}

